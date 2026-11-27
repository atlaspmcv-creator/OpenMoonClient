import com.moon.events.subscription.Subscribe;
import lombok.Generated;
import net.minecraft.block.Block;
import net.minecraft.block.BlockAir;
import net.minecraft.block.BlockBed;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.item.ItemStack;
import net.minecraft.network.play.client.C07PacketPlayerDigging;
import net.minecraft.network.play.client.C0APacketAnimation;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MathHelper;
import net.minecraft.util.Tuple;

public class BedBreaker extends Module {
   private final IntegerSetting radius = IntegerSetting.builder("radius").range("Search Radius", 4, 1, 6, 1).build();
   private final BooleanSetting onlyRotateOnPacket = BooleanSetting.builder("only-rotate-on-packet").defaultValue("Only rotate on action", true).build();
   private final BooleanSetting showSwing = BooleanSetting.builder("show-swing").defaultValue("Show swing", false).build();
   private final BooleanSetting packetBreak = BooleanSetting.builder("packet-break").defaultValue("Packet break", true).build();
   private final BooleanSetting breakBlockAbove = BooleanSetting.builder("break-block-above").defaultValue("Break surrounding (Hypixel)", true).build();
   private final BooleanSetting maintainGroundSpeed = BooleanSetting.builder("maintain-ground-speed").defaultValue("Maintain ground speed", true).build();
   private final BooleanSetting markBreakingBlock = BooleanSetting.builder("mark-breaking-block").defaultValue("Mark breaking block", true).build();
   private final BooleanSetting colorByProgress = BooleanSetting.builder("color-by-progress")
      .defaultValue("Color by progress", true)
      .visibility(this.markBreakingBlock::getValue)
      .build();
   private final ColorSetting progressColor = ColorSetting.builder("progress-color")
      .defaultValue("Progress color", -1)
      .visibility(() -> !this.colorByProgress.getValue() && this.markBreakingBlock.getValue())
      .build();
   private BlockPos bedPos;
   private BlockPos blockAbovePos;
   private boolean hasBlockAbove;
   private boolean breakingAbove;
   private double breakProgress;
   private BlockPos breakingPos;
   private boolean rotatePending;
   private BlockPos rotationTarget;
   private int digTicks = 0;
   private boolean startedDigging;
   private boolean packetBreaking;
   private int packetTicks;
   private final SmoothAnimation barAnimation = new SmoothAnimation();
   private final SmoothAnimation progressAnimation = new SmoothAnimation();

   public BedBreaker(String text, String text2, String text3, ModuleCategory moduleCategory) {
      super(text, text2, text3, moduleCategory);
   }

   @Override
   public void onEnable() {
      if (!MoonClient.getInstance().getModuleManager().<Module>getByClass(AutoTool.class).isEnabled()) {
         ChatUtils.sendMessage("It is not recommended to use Bed Breaker without AutoTool enabled! Use at your own risk.");
      }

      this.bedPos = null;
      this.blockAbovePos = null;
      this.hasBlockAbove = false;
      this.breakingPos = null;
      this.breakingAbove = false;
      this.packetBreaking = false;
      super.onEnable();
   }

   @Override
   public void onDisable() {
      if (minecraft.thePlayer != null && minecraft.theWorld != null) {
         if (this.breakingAbove && this.breakingPos != null) {
            this.stopBreaking(this.breakingPos, true);
         }

         if (this.packetBreaking && this.packetTicks <= 2) {
            AutoTool autoTool = MoonClient.getInstance().getModuleManager().getByClass(AutoTool.class);
            autoTool.restoreSlot();
         }

         this.breakProgress = 0.0;
         this.bedPos = null;
         this.blockAbovePos = null;
         this.hasBlockAbove = false;
         this.breakingPos = null;
         this.breakingAbove = false;
         this.packetBreaking = false;
      }
   }

   @Subscribe
   public void onAuraCheck(AuraCheckEvent auraCheckEvent) {
      if (this.packetBreaking) {
         if (this.bedPos != null && this.packetTicks <= 1) {
            auraCheckEvent.setCancelled(true);
         }
      } else {
         if (this.bedPos != null) {
            auraCheckEvent.setCancelled(true);
         }
      }
   }

   @Subscribe
   public void onHeldItemSlot(HeldItemSlotEvent heldItemSlotEvent) {
      if (this.packetBreaking && this.breakingPos != null) {
         int value = this.findBestToolSlot(this.breakingPos);
         heldItemSlotEvent.setCurrentItem(value);
      }
   }

   @Subscribe
   public void onUpdate(UpdateEvent updateEvent) {
      if (updateEvent.getPhase() == UpdateEvent.Phase.BEFORE) {
         this.searchForBed();
         if (this.bedPos != null) {
            if (this.packetBreak.getValue()) {
               if (!this.packetBreaking) {
                  BlockPos pos = this.hasBlockAbove ? this.blockAbovePos : this.bedPos;
                  IBlockState state = minecraft.theWorld.getBlockState(pos);
                  Block block = state.getBlock();
                  if (block instanceof BlockAir) {
                     if (this.hasBlockAbove) {
                        this.blockAbovePos = null;
                        this.hasBlockAbove = false;
                     } else {
                        this.bedPos = null;
                     }

                     return;
                  }

                  minecraft.thePlayer.sendQueue.addToSendQueue(new C07PacketPlayerDigging(C07PacketPlayerDigging.Action.START_DESTROY_BLOCK, pos, EnumFacing.UP));
                  if (this.showSwing.getValue()) {
                     minecraft.thePlayer.swingItem();
                  } else {
                     minecraft.thePlayer.sendQueue.addToSendQueue(new C0APacketAnimation());
                  }

                  minecraft.thePlayer.sendQueue.m(new C07PacketPlayerDigging(C07PacketPlayerDigging.Action.STOP_DESTROY_BLOCK, pos, EnumFacing.UP));
                  this.rotatePending = true;
                  this.breakingPos = pos;
                  this.rotationTarget = pos;
                  this.digTicks = 10;
                  this.packetBreaking = true;
                  this.packetTicks = 0;
               } else if (this.breakingPos != null) {
                  IBlockState state2 = minecraft.theWorld.getBlockState(this.breakingPos);
                  Block block2 = state2.getBlock();
                  this.breakProgress = this.breakProgress + block2.a(minecraft.thePlayer, minecraft.thePlayer.worldObj, this.breakingPos, this.maintainGroundSpeed.getValue());
                  if (this.breakProgress >= 1.0) {
                     if (block2 instanceof BlockAir) {
                        this.breakProgress = 0.0;
                        this.breakingPos = null;
                        this.packetBreaking = false;
                        if (this.hasBlockAbove) {
                           this.blockAbovePos = null;
                           this.hasBlockAbove = false;
                        } else {
                           this.bedPos = null;
                        }

                        AutoTool autoTool = MoonClient.getInstance().getModuleManager().getByClass(AutoTool.class);
                        autoTool.restoreSlot();
                     } else if (++this.digTicks >= 10) {
                        minecraft.thePlayer
                           .sendQueue
                           .addToSendQueue(new C07PacketPlayerDigging(C07PacketPlayerDigging.Action.START_DESTROY_BLOCK, this.breakingPos, EnumFacing.UP));
                        if (this.showSwing.getValue()) {
                           minecraft.thePlayer.swingItem();
                        } else {
                           minecraft.thePlayer.sendQueue.addToSendQueue(new C0APacketAnimation());
                        }

                        minecraft.thePlayer.sendQueue.m(new C07PacketPlayerDigging(C07PacketPlayerDigging.Action.STOP_DESTROY_BLOCK, this.breakingPos, EnumFacing.UP));
                        this.rotatePending = true;
                        this.digTicks = 0;
                        this.packetTicks = 0;
                     }
                  }

                  if (this.packetTicks == 1) {
                     AutoTool autoTool2 = MoonClient.getInstance().getModuleManager().getByClass(AutoTool.class);
                     autoTool2.restoreSlot();
                  }

                  this.packetTicks++;
               }
            } else if (!this.breakingAbove) {
               BlockPos pos2 = this.hasBlockAbove ? this.blockAbovePos : this.bedPos;
               IBlockState state3 = minecraft.theWorld.getBlockState(pos2);
               Block block3 = state3.getBlock();
               if (block3 instanceof BlockAir) {
                  if (this.hasBlockAbove) {
                     this.blockAbovePos = null;
                     this.hasBlockAbove = false;
                  } else {
                     this.bedPos = null;
                  }

                  return;
               }

               this.startBreaking(pos2);
               this.digTicks = 15;
               this.startedDigging = false;
            } else if (this.breakingPos != null) {
               IBlockState state4 = minecraft.theWorld.getBlockState(this.breakingPos);
               Block block4 = state4.getBlock();
               this.breakProgress = this.breakProgress + block4.a(minecraft.thePlayer, minecraft.thePlayer.worldObj, this.breakingPos, this.maintainGroundSpeed.getValue());
               if (this.breakProgress >= 1.0) {
                  if (block4 instanceof BlockAir) {
                     this.breakProgress = 0.0;
                     this.breakingPos = null;
                     this.breakingAbove = false;
                     if (this.hasBlockAbove) {
                        this.blockAbovePos = null;
                        this.hasBlockAbove = false;
                     } else {
                        this.bedPos = null;
                     }

                     AutoTool autoTool3 = MoonClient.getInstance().getModuleManager().getByClass(AutoTool.class);
                     autoTool3.restoreSlot();
                     this.startedDigging = false;
                     this.digTicks = 15;
                  } else {
                     if (++this.digTicks >= 15 && this.startedDigging) {
                        minecraft.thePlayer.sendQueue.m(new C07PacketPlayerDigging(C07PacketPlayerDigging.Action.START_DESTROY_BLOCK, this.breakingPos, EnumFacing.UP));
                        this.breakProgress = 0.0;
                        this.digTicks = 0;
                        this.startedDigging = false;
                        return;
                     }

                     if (!this.startedDigging) {
                        this.stopBreaking(this.breakingPos, false);
                        this.startedDigging = true;
                     }
                  }
               }
            }
         }
      } else if (updateEvent.getPhase() == UpdateEvent.Phase.PRE && (this.breakingAbove && !this.onlyRotateOnPacket.getValue() || this.rotatePending) && this.rotationTarget != null) {
         Vector3f vector3f = new Vector3f((float)minecraft.thePlayer.posX, (float)minecraft.thePlayer.posY + minecraft.thePlayer.getEyeHeight(), (float)minecraft.thePlayer.posZ);
         Vector3f vector3f2 = new Vector3f(this.rotationTarget.getX() + 0.5F, this.rotationTarget.getY() + 0.5F, this.rotationTarget.getZ() + 0.5F);
         org.lwjgl.util.vector.k k = this.calculateRotation(vector3f, vector3f2);
         updateEvent.setYaw(k.x);
         updateEvent.setPitch(MathHelper.clamp_float(k.y, -90.0F, 90.0F));
         this.rotatePending = false;
      }
   }

   @Subscribe
   public void onEffectRender(EffectRenderEvent effectRenderEvent) {
      float floatValue = this.barAnimation.getValue();
      ScaledResolution scaledResolution = ScaledResolutionManager.getScaledResolution();
      float floatValue2 = 150.0F;
      float floatValue3 = scaledResolution.getScaledWidth() / 2.0F - floatValue2 / 2.0F;
      float floatValue4 = scaledResolution.getScaledHeight() - 60 - 10.0F * floatValue;
      float floatValue5 = 10.0F;
      RenderTask task = RenderTask.builder().shader(ShaderType.ROUNDED_RECTANGLE).build();
      task.addDrawCommand(RoundedRect.of(floatValue3, floatValue4, floatValue2, floatValue5, 4.0F, new Color(java.awt.Color.BLACK.getRGB()).withAlphaFloat(1.0F * floatValue).getRGB()));
      task.addDrawCommand(RoundedRect.of(floatValue3, floatValue4, Math.max(floatValue2 * this.progressAnimation.getValue(), 12.0F), floatValue5, 4.0F, new Color(-7196417).withAlphaFloat(floatValue).getRGB()));
      task.render();
   }

   @Subscribe
   public void onOverlayRender(OverlayRenderEvent overlayRenderEvent) {
      if (overlayRenderEvent.getPhase() == OverlayRenderEvent.Phase.POST) {
         if (this.markBreakingBlock.getValue() && this.breakingPos != null) {
            GlStateManager.disableDepth();
            GlStateManager.RH();
            int value = java.awt.Color.HSBtoRGB((float)(Math.max(0.0, this.breakProgress) / 3.0), 1.0F, 1.0F) | 0xFF000000;
            double doubleValue = minecraft.getRenderManager().Vu();
            double doubleValue2 = minecraft.getRenderManager().Vv();
            double doubleValue3 = minecraft.getRenderManager().Vw();
            double doubleValue4 = this.breakingPos.getX() - doubleValue;
            double doubleValue5 = this.breakingPos.getY() - doubleValue2;
            double doubleValue6 = this.breakingPos.getZ() - doubleValue3;
            AxisAlignedBB box = new AxisAlignedBB(doubleValue4, doubleValue5, doubleValue6, doubleValue4 + 1.0, doubleValue5 + 1.0, doubleValue6 + 1.0);
            RenderTask task = RenderTask.builder().shader(ShaderType.WORLD).matrices().build();
            RenderTask task2 = RenderTask.builder().shader(ShaderType.WORLD).J(1).matrices().build();
            int value2 = new Color(this.colorByProgress.getValue() ? value : this.progressColor.getValue()).withAlphaFloat(0.25F).getRGB();
            task.addDrawCommand(BoxOutline.create(box, value2));
            task2.addDrawCommand(BoxOutline.create(box, value2));
            task.render();
            task2.render();
         }

         float floatValue = this.barAnimation.getValue();
         if (floatValue > 0.01) {
            GlStateManager.RH();
            Font font = MoonClient.getInstance().getMsdfFonts().getFont(FontType.INTER_MEDIUM);
            ScaledResolution scaledResolution = ScaledResolutionManager.getScaledResolution();
            float floatValue2 = 150.0F;
            float floatValue3 = scaledResolution.getScaledWidth() / 2.0F - floatValue2 / 2.0F;
            float floatValue4 = scaledResolution.getScaledHeight() - 60 - 10.0F * floatValue;
            float floatValue5 = 10.0F;
            float floatValue6 = MathHelper.clamp_float((float)this.breakProgress, 0.0F, 1.0F);
            String text = String.format("%.2f%%", floatValue6 * 100.0F);
            float floatValue7 = font.getStringWidth(text, 7.25F);
            if (this.bedPos != null) {
               this.progressAnimation.update(floatValue6, 0.4F);
            }

            RenderTask task3 = RenderTask.builder().shader(ShaderType.ROUNDED_RECTANGLE).build();
            RenderTask task4 = RenderTask.builder().shader(ShaderType.MSDF).font(font).build();
            task3.addDrawCommand(RoundedRect.of(floatValue3, floatValue4, floatValue2, floatValue5, 4.0F, new Color(java.awt.Color.BLACK.getRGB()).withAlphaFloat(0.4F * floatValue).getRGB()));
            task3.addDrawCommand(RoundedRect.of(floatValue3, floatValue4, Math.max(floatValue2 * this.progressAnimation.getValue(), 12.0F), floatValue5, 4.0F, new Color(-7196417).withAlphaFloat(floatValue).getRGB()));
            font.drawText(
               task4,
               text,
               7.25F,
               floatValue3 + floatValue2 / 2.0F - floatValue7 / 2.0F,
               floatValue4 + floatValue5 / 2.0F - font.M(7.25F) / 2.0F + 0.5F,
               new Color(java.awt.Color.WHITE.getRGB()).withAlphaFloat(floatValue).getRGB()
            );
            task3.render();
            task4.render();
         }

         this.barAnimation.update(this.bedPos != null ? 1.0F : 0.0F, 0.3F);
         GlStateManager.enableDepth();
      }
   }

   private void startBreaking(BlockPos pos) {
      minecraft.thePlayer.sendQueue.addToSendQueue(new C07PacketPlayerDigging(C07PacketPlayerDigging.Action.START_DESTROY_BLOCK, pos, EnumFacing.UP));
      if (this.showSwing.getValue()) {
         minecraft.thePlayer.swingItem();
      } else {
         minecraft.thePlayer.sendQueue.addToSendQueue(new C0APacketAnimation());
      }

      Block block = minecraft.theWorld.getBlockState(pos).getBlock();
      boolean flag = block.getMaterial() != Material.air;
      if (flag && block.getPlayerRelativeBlockHardness(minecraft.thePlayer, minecraft.thePlayer.worldObj, pos) >= 1.0F) {
         minecraft.thePlayer.sendQueue.addToSendQueue(new C07PacketPlayerDigging(C07PacketPlayerDigging.Action.STOP_DESTROY_BLOCK, pos, EnumFacing.UP));
      } else {
         this.breakingPos = pos;
         this.rotationTarget = pos;
         this.breakingAbove = true;
      }

      this.breakProgress = 0.0;
      this.rotatePending = true;
   }

   private void stopBreaking(BlockPos pos, boolean flag) {
      C07PacketPlayerDigging c07PacketPlayerDigging = new C07PacketPlayerDigging(
         flag ? C07PacketPlayerDigging.Action.ABORT_DESTROY_BLOCK : C07PacketPlayerDigging.Action.STOP_DESTROY_BLOCK, pos, EnumFacing.UP
      );
      if (flag) {
         minecraft.thePlayer.sendQueue.addToSendQueue(c07PacketPlayerDigging);
      } else {
         minecraft.thePlayer.sendQueue.m(c07PacketPlayerDigging);
         this.rotatePending = true;
      }
   }

   private void searchForBed() {
      if (this.bedPos != null) {
         double doubleValue = minecraft.thePlayer.getDistance(this.bedPos.getX(), this.bedPos.getY(), this.bedPos.getZ());
         if (doubleValue > this.radius.getValue().intValue()) {
            if (this.breakingAbove && this.breakingPos != null) {
               this.stopBreaking(this.breakingPos, true);
            }

            this.breakProgress = 0.0;
            this.bedPos = null;
            this.blockAbovePos = null;
            this.hasBlockAbove = false;
            this.breakingPos = null;
            this.breakingAbove = false;
            this.packetBreaking = false;
         }
      } else {
         int value = this.radius.getValue();
         double doubleValue2 = minecraft.thePlayer.posX;
         double doubleValue3 = minecraft.thePlayer.posY;
         double doubleValue4 = minecraft.thePlayer.posZ;

         for (int value2 = -value; value2 < value; value2++) {
            for (int value3 = -value; value3 < value; value3++) {
               for (int value4 = -value; value4 < value; value4++) {
                  int value5 = (int)doubleValue2 + value2;
                  int value6 = (int)doubleValue3 + value3;
                  int value7 = (int)doubleValue4 + value4;
                  BlockPos pos = new BlockPos(value5, value6, value7);
                  IBlockState state = minecraft.theWorld.getBlockState(pos);
                  Block block = state.getBlock();
                  double doubleValue5 = minecraft.thePlayer.getDistance(pos.getX(), pos.getY(), pos.getZ());
                  if (doubleValue5 < value && block instanceof BlockBed) {
                     if (this.breakBlockAbove.getValue() && !this.isBedExposed(pos, pos)) {
                        this.hasBlockAbove = true;
                        this.blockAbovePos = this.findBestBreakPos(pos, pos).getFirst();
                     }

                     this.bedPos = pos;
                     return;
                  }
               }
            }
         }
      }
   }

   private boolean isBedExposed(BlockPos pos, BlockPos pos2) {
      BlockPos[] posArray = new BlockPos[]{new BlockPos(0, 1, 0), new BlockPos(1, 0, 0), new BlockPos(-1, 0, 0), new BlockPos(0, 0, 1), new BlockPos(0, 0, -1)};

      for (BlockPos pos3 : posArray) {
         BlockPos pos4 = pos.add(pos3);
         if (!pos4.equals(pos2)) {
            IBlockState state = minecraft.theWorld.getBlockState(pos4);
            Block block = state.getBlock();
            if (block instanceof BlockBed) {
               boolean flag = this.isBedExposed(pos4, pos2);
               if (flag) {
                  return true;
               }
            } else if (block instanceof BlockAir) {
               return true;
            }
         }
      }

      return false;
   }

   private Tuple<BlockPos, Double> findBestBreakPos(BlockPos pos, BlockPos pos2) {
      BlockPos[] posArray = new BlockPos[]{new BlockPos(0, 1, 0), new BlockPos(1, 0, 0), new BlockPos(-1, 0, 0), new BlockPos(0, 0, 1), new BlockPos(0, 0, -1)};
      BlockPos pos3 = null;
      double doubleValue = 0.0;

      for (BlockPos pos4 : posArray) {
         BlockPos pos5 = pos.add(pos4);
         if (!pos5.equals(pos2)) {
            IBlockState state = minecraft.theWorld.getBlockState(pos5);
            Block block = state.getBlock();
            if (block instanceof BlockBed) {
               Tuple tuple = this.findBestBreakPos(pos5, pos2);
               Double doubleValue2 = (Double)tuple.getSecond();
               if (doubleValue2 > doubleValue) {
                  pos3 = (BlockPos)tuple.getFirst();
                  doubleValue = doubleValue2;
               }
            } else {
               int value = this.findBestToolSlot(pos5);
               float floatValue = block.a(minecraft.thePlayer, minecraft.theWorld, pos5, this.maintainGroundSpeed.getValue(), value);
               if (floatValue > doubleValue) {
                  pos3 = pos5;
                  doubleValue = floatValue;
               }
            }
         }
      }

      return new Tuple<>(pos3, doubleValue);
   }

   private int findBestToolSlot(BlockPos pos) {
      int value = minecraft.thePlayer.inventory.currentItem;
      Block block = minecraft.theWorld.getBlockState(pos).getBlock();
      if (block == null) {
         return value;
      }

      float floatValue = 1.0F;

      for (int value2 = 36; value2 < 45; value2++) {
         ItemStack stack = minecraft.thePlayer.inventoryContainer.getSlot(value2).getStack();
         if (stack != null) {
            float floatValue2 = stack.getItem().getStrVsBlock(stack, block);
            if (floatValue2 > floatValue) {
               value = value2 - 36;
               floatValue = floatValue2;
            }
         }
      }

      return value;
   }

   private org.lwjgl.util.vector.k calculateRotation(Vector3f vector3f, Vector3f vector3f2) {
      Vector3f vector3f3 = vector3f2.sub(vector3f);
      float floatValue = MathHelper.sqrt_float(vector3f3.x() * vector3f3.x() + vector3f3.z() * vector3f3.z());
      float floatValue2 = MathHelper.O(vector3f3.z(), vector3f3.x()) * AntiFireball.degreesPerRadian - 90.0F;
      float floatValue3 = -MathHelper.O(vector3f3.y(), floatValue) * AntiFireball.degreesPerRadian;
      return new org.lwjgl.util.vector.k(floatValue2, floatValue3);
   }

   @Generated
   public double getBreakProgress() {
      return this.breakProgress;
   }

   @Generated
   public BedBreaker setBreakProgress(double doubleValue) {
      this.breakProgress = doubleValue;
      return this;
   }

   @Generated
   public BlockPos getBreakingPos() {
      return this.breakingPos;
   }

   @Generated
   public BedBreaker setBreakingPos(BlockPos pos) {
      this.breakingPos = pos;
      return this;
   }
}
