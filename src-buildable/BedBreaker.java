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
   private BlockPos lq;
   private BlockPos lr;
   private boolean ls;
   private boolean lt;
   private double lu;
   private BlockPos lv;
   private boolean lw;
   private BlockPos lx;
   private int jS = 0;
   private boolean ly;
   private boolean lz;
   private int lA;
   private final SmoothAnimation lB = new SmoothAnimation();
   private final SmoothAnimation lC = new SmoothAnimation();

   public BedBreaker(String text, String text2, String text3, ModuleCategory moduleCategory) {
      super(text, text2, text3, moduleCategory);
   }

   @Override
   public void onEnable() {
      if (!MoonClient.getInstance().getModuleManager().<Module>getByClass(AutoTool.class).isEnabled()) {
         ChatUtils.sendMessage("It is not recommended to use Bed Breaker without AutoTool enabled! Use at your own risk.");
      }

      this.lq = null;
      this.lr = null;
      this.ls = false;
      this.lv = null;
      this.lt = false;
      this.lz = false;
      super.onEnable();
   }

   @Override
   public void onDisable() {
      if (mc.thePlayer != null && mc.theWorld != null) {
         if (this.lt && this.lv != null) {
            this.a(this.lv, true);
         }

         if (this.lz && this.lA <= 2) {
            AutoTool autoTool = MoonClient.getInstance().getModuleManager().getByClass(AutoTool.class);
            autoTool.hE();
         }

         this.lu = 0.0;
         this.lq = null;
         this.lr = null;
         this.ls = false;
         this.lv = null;
         this.lt = false;
         this.lz = false;
      }
   }

   @Subscribe
   public void b(AuraCheckEvent auraCheckEvent) {
      if (this.lz) {
         if (this.lq != null && this.lA <= 1) {
            auraCheckEvent.setCancelled(true);
         }
      } else {
         if (this.lq != null) {
            auraCheckEvent.setCancelled(true);
         }
      }
   }

   @Subscribe
   public void a(HeldItemSlotEvent heldItemSlotEvent) {
      if (this.lz && this.lv != null) {
         int value = this.a(this.lv);
         heldItemSlotEvent.setCurrentItem(value);
      }
   }

   @Subscribe
   public void onUpdate(UpdateEvent updateEvent) {
      if (updateEvent.getPhase() == UpdateEvent.Phase.BEFORE) {
         this.hF();
         if (this.lq != null) {
            if (this.packetBreak.getValue()) {
               if (!this.lz) {
                  BlockPos pos = this.ls ? this.lr : this.lq;
                  IBlockState state = mc.theWorld.getBlockState(pos);
                  Block block = state.getBlock();
                  if (block instanceof BlockAir) {
                     if (this.ls) {
                        this.lr = null;
                        this.ls = false;
                     } else {
                        this.lq = null;
                     }

                     return;
                  }

                  mc.thePlayer.sendQueue.addToSendQueue(new C07PacketPlayerDigging(C07PacketPlayerDigging.Action.START_DESTROY_BLOCK, pos, EnumFacing.UP));
                  if (this.showSwing.getValue()) {
                     mc.thePlayer.swingItem();
                  } else {
                     mc.thePlayer.sendQueue.addToSendQueue(new C0APacketAnimation());
                  }

                  mc.thePlayer.sendQueue.m(new C07PacketPlayerDigging(C07PacketPlayerDigging.Action.STOP_DESTROY_BLOCK, pos, EnumFacing.UP));
                  this.lw = true;
                  this.lv = pos;
                  this.lx = pos;
                  this.jS = 10;
                  this.lz = true;
                  this.lA = 0;
               } else if (this.lv != null) {
                  IBlockState state2 = mc.theWorld.getBlockState(this.lv);
                  Block block2 = state2.getBlock();
                  this.lu = this.lu + block2.a(mc.thePlayer, mc.thePlayer.worldObj, this.lv, this.maintainGroundSpeed.getValue());
                  if (this.lu >= 1.0) {
                     if (block2 instanceof BlockAir) {
                        this.lu = 0.0;
                        this.lv = null;
                        this.lz = false;
                        if (this.ls) {
                           this.lr = null;
                           this.ls = false;
                        } else {
                           this.lq = null;
                        }

                        AutoTool autoTool = MoonClient.getInstance().getModuleManager().getByClass(AutoTool.class);
                        autoTool.hE();
                     } else if (++this.jS >= 10) {
                        mc.thePlayer
                           .sendQueue
                           .addToSendQueue(new C07PacketPlayerDigging(C07PacketPlayerDigging.Action.START_DESTROY_BLOCK, this.lv, EnumFacing.UP));
                        if (this.showSwing.getValue()) {
                           mc.thePlayer.swingItem();
                        } else {
                           mc.thePlayer.sendQueue.addToSendQueue(new C0APacketAnimation());
                        }

                        mc.thePlayer.sendQueue.m(new C07PacketPlayerDigging(C07PacketPlayerDigging.Action.STOP_DESTROY_BLOCK, this.lv, EnumFacing.UP));
                        this.lw = true;
                        this.jS = 0;
                        this.lA = 0;
                     }
                  }

                  if (this.lA == 1) {
                     AutoTool autoTool2 = MoonClient.getInstance().getModuleManager().getByClass(AutoTool.class);
                     autoTool2.hE();
                  }

                  this.lA++;
               }
            } else if (!this.lt) {
               BlockPos pos2 = this.ls ? this.lr : this.lq;
               IBlockState state3 = mc.theWorld.getBlockState(pos2);
               Block block3 = state3.getBlock();
               if (block3 instanceof BlockAir) {
                  if (this.ls) {
                     this.lr = null;
                     this.ls = false;
                  } else {
                     this.lq = null;
                  }

                  return;
               }

               this.b(pos2);
               this.jS = 15;
               this.ly = false;
            } else if (this.lv != null) {
               IBlockState state4 = mc.theWorld.getBlockState(this.lv);
               Block block4 = state4.getBlock();
               this.lu = this.lu + block4.a(mc.thePlayer, mc.thePlayer.worldObj, this.lv, this.maintainGroundSpeed.getValue());
               if (this.lu >= 1.0) {
                  if (block4 instanceof BlockAir) {
                     this.lu = 0.0;
                     this.lv = null;
                     this.lt = false;
                     if (this.ls) {
                        this.lr = null;
                        this.ls = false;
                     } else {
                        this.lq = null;
                     }

                     AutoTool autoTool3 = MoonClient.getInstance().getModuleManager().getByClass(AutoTool.class);
                     autoTool3.hE();
                     this.ly = false;
                     this.jS = 15;
                  } else {
                     if (++this.jS >= 15 && this.ly) {
                        mc.thePlayer.sendQueue.m(new C07PacketPlayerDigging(C07PacketPlayerDigging.Action.START_DESTROY_BLOCK, this.lv, EnumFacing.UP));
                        this.lu = 0.0;
                        this.jS = 0;
                        this.ly = false;
                        return;
                     }

                     if (!this.ly) {
                        this.a(this.lv, false);
                        this.ly = true;
                     }
                  }
               }
            }
         }
      } else if (updateEvent.getPhase() == UpdateEvent.Phase.PRE && (this.lt && !this.onlyRotateOnPacket.getValue() || this.lw) && this.lx != null) {
         Vector3f vector3f = new Vector3f((float)mc.thePlayer.posX, (float)mc.thePlayer.posY + mc.thePlayer.getEyeHeight(), (float)mc.thePlayer.posZ);
         Vector3f vector3f2 = new Vector3f(this.lx.getX() + 0.5F, this.lx.getY() + 0.5F, this.lx.getZ() + 0.5F);
         org.lwjgl.util.vector.k k = this.a(vector3f, vector3f2);
         updateEvent.setYaw(k.x);
         updateEvent.setPitch(MathHelper.clamp_float(k.y, -90.0F, 90.0F));
         this.lw = false;
      }
   }

   @Subscribe
   public void onEffectRender(EffectRenderEvent effectRenderEvent) {
      float floatValue = this.lB.Ey();
      ScaledResolution scaledResolution = ScaledResolutionManager.getScaledResolution();
      float floatValue2 = 150.0F;
      float floatValue3 = scaledResolution.getScaledWidth() / 2.0F - floatValue2 / 2.0F;
      float floatValue4 = scaledResolution.getScaledHeight() - 60 - 10.0F * floatValue;
      float floatValue5 = 10.0F;
      RenderTask task = RenderTask.tf().b(ShaderType.ROUNDED_RECTANGLE).tm();
      task.a(RoundedRect.a(floatValue3, floatValue4, floatValue2, floatValue5, 4.0F, new Color(java.awt.Color.BLACK.getRGB()).cs(1.0F * floatValue).getRGB()));
      task.a(RoundedRect.a(floatValue3, floatValue4, Math.max(floatValue2 * this.lC.Ey(), 12.0F), floatValue5, 4.0F, new Color(-7196417).cs(floatValue).getRGB()));
      task.render();
   }

   @Subscribe
   public void onOverlayRender(OverlayRenderEvent overlayRenderEvent) {
      if (overlayRenderEvent.dE() == OverlayRenderEvent.Phase.POST) {
         if (this.markBreakingBlock.getValue() && this.lv != null) {
            GlStateManager.disableDepth();
            GlStateManager.RH();
            int value = java.awt.Color.HSBtoRGB((float)(Math.max(0.0, this.lu) / 3.0), 1.0F, 1.0F) | 0xFF000000;
            double doubleValue = mc.getRenderManager().Vu();
            double doubleValue2 = mc.getRenderManager().Vv();
            double doubleValue3 = mc.getRenderManager().Vw();
            double doubleValue4 = this.lv.getX() - doubleValue;
            double doubleValue5 = this.lv.getY() - doubleValue2;
            double doubleValue6 = this.lv.getZ() - doubleValue3;
            AxisAlignedBB box = new AxisAlignedBB(doubleValue4, doubleValue5, doubleValue6, doubleValue4 + 1.0, doubleValue5 + 1.0, doubleValue6 + 1.0);
            RenderTask task = RenderTask.tf().b(ShaderType.WORLD).tk().tm();
            RenderTask task2 = RenderTask.tf().b(ShaderType.WORLD).J(1).tk().tm();
            int value2 = new Color(this.colorByProgress.getValue() ? value : this.progressColor.getValue()).cs(0.25F).getRGB();
            task.a(BoxOutline.create(box, value2));
            task2.a(BoxOutline.create(box, value2));
            task.render();
            task2.render();
         }

         float floatValue = this.lB.Ey();
         if (floatValue > 0.01) {
            GlStateManager.RH();
            Font font = MoonClient.getInstance().getMsdfFonts().a(FontType.INTER_MEDIUM);
            ScaledResolution scaledResolution = ScaledResolutionManager.getScaledResolution();
            float floatValue2 = 150.0F;
            float floatValue3 = scaledResolution.getScaledWidth() / 2.0F - floatValue2 / 2.0F;
            float floatValue4 = scaledResolution.getScaledHeight() - 60 - 10.0F * floatValue;
            float floatValue5 = 10.0F;
            float floatValue6 = MathHelper.clamp_float((float)this.lu, 0.0F, 1.0F);
            String text = String.format("%.2f%%", floatValue6 * 100.0F);
            float floatValue7 = font.a(text, 7.25F);
            if (this.lq != null) {
               this.lC.d(floatValue6, 0.4F);
            }

            RenderTask task3 = RenderTask.tf().b(ShaderType.ROUNDED_RECTANGLE).tm();
            RenderTask task4 = RenderTask.tf().b(ShaderType.MSDF).b(font).tm();
            task3.a(RoundedRect.a(floatValue3, floatValue4, floatValue2, floatValue5, 4.0F, new Color(java.awt.Color.BLACK.getRGB()).cs(0.4F * floatValue).getRGB()));
            task3.a(RoundedRect.a(floatValue3, floatValue4, Math.max(floatValue2 * this.lC.Ey(), 12.0F), floatValue5, 4.0F, new Color(-7196417).cs(floatValue).getRGB()));
            font.c(
               task4,
               text,
               7.25F,
               floatValue3 + floatValue2 / 2.0F - floatValue7 / 2.0F,
               floatValue4 + floatValue5 / 2.0F - font.M(7.25F) / 2.0F + 0.5F,
               new Color(java.awt.Color.WHITE.getRGB()).cs(floatValue).getRGB()
            );
            task3.render();
            task4.render();
         }

         this.lB.d(this.lq != null ? 1.0F : 0.0F, 0.3F);
         GlStateManager.enableDepth();
      }
   }

   private void b(BlockPos pos) {
      mc.thePlayer.sendQueue.addToSendQueue(new C07PacketPlayerDigging(C07PacketPlayerDigging.Action.START_DESTROY_BLOCK, pos, EnumFacing.UP));
      if (this.showSwing.getValue()) {
         mc.thePlayer.swingItem();
      } else {
         mc.thePlayer.sendQueue.addToSendQueue(new C0APacketAnimation());
      }

      Block block = mc.theWorld.getBlockState(pos).getBlock();
      boolean flag = block.getMaterial() != Material.air;
      if (flag && block.getPlayerRelativeBlockHardness(mc.thePlayer, mc.thePlayer.worldObj, pos) >= 1.0F) {
         mc.thePlayer.sendQueue.addToSendQueue(new C07PacketPlayerDigging(C07PacketPlayerDigging.Action.STOP_DESTROY_BLOCK, pos, EnumFacing.UP));
      } else {
         this.lv = pos;
         this.lx = pos;
         this.lt = true;
      }

      this.lu = 0.0;
      this.lw = true;
   }

   private void a(BlockPos pos, boolean flag) {
      C07PacketPlayerDigging c07PacketPlayerDigging = new C07PacketPlayerDigging(
         flag ? C07PacketPlayerDigging.Action.ABORT_DESTROY_BLOCK : C07PacketPlayerDigging.Action.STOP_DESTROY_BLOCK, pos, EnumFacing.UP
      );
      if (flag) {
         mc.thePlayer.sendQueue.addToSendQueue(c07PacketPlayerDigging);
      } else {
         mc.thePlayer.sendQueue.m(c07PacketPlayerDigging);
         this.lw = true;
      }
   }

   private void hF() {
      if (this.lq != null) {
         double doubleValue = mc.thePlayer.getDistance(this.lq.getX(), this.lq.getY(), this.lq.getZ());
         if (doubleValue > this.radius.getValue().intValue()) {
            if (this.lt && this.lv != null) {
               this.a(this.lv, true);
            }

            this.lu = 0.0;
            this.lq = null;
            this.lr = null;
            this.ls = false;
            this.lv = null;
            this.lt = false;
            this.lz = false;
         }
      } else {
         int value = this.radius.getValue();
         double doubleValue2 = mc.thePlayer.posX;
         double doubleValue3 = mc.thePlayer.posY;
         double doubleValue4 = mc.thePlayer.posZ;

         for (int value2 = -value; value2 < value; value2++) {
            for (int value3 = -value; value3 < value; value3++) {
               for (int value4 = -value; value4 < value; value4++) {
                  int value5 = (int)doubleValue2 + value2;
                  int value6 = (int)doubleValue3 + value3;
                  int value7 = (int)doubleValue4 + value4;
                  BlockPos pos = new BlockPos(value5, value6, value7);
                  IBlockState state = mc.theWorld.getBlockState(pos);
                  Block block = state.getBlock();
                  double doubleValue5 = mc.thePlayer.getDistance(pos.getX(), pos.getY(), pos.getZ());
                  if (doubleValue5 < value && block instanceof BlockBed) {
                     if (this.breakBlockAbove.getValue() && !this.a(pos, pos)) {
                        this.ls = true;
                        this.lr = this.b(pos, pos).getFirst();
                     }

                     this.lq = pos;
                     return;
                  }
               }
            }
         }
      }
   }

   private boolean a(BlockPos pos, BlockPos pos2) {
      BlockPos[] posArray = new BlockPos[]{new BlockPos(0, 1, 0), new BlockPos(1, 0, 0), new BlockPos(-1, 0, 0), new BlockPos(0, 0, 1), new BlockPos(0, 0, -1)};

      for (BlockPos pos3 : posArray) {
         BlockPos pos4 = pos.add(pos3);
         if (!pos4.equals(pos2)) {
            IBlockState state = mc.theWorld.getBlockState(pos4);
            Block block = state.getBlock();
            if (block instanceof BlockBed) {
               boolean flag = this.a(pos4, pos2);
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

   private Tuple<BlockPos, Double> b(BlockPos pos, BlockPos pos2) {
      BlockPos[] posArray = new BlockPos[]{new BlockPos(0, 1, 0), new BlockPos(1, 0, 0), new BlockPos(-1, 0, 0), new BlockPos(0, 0, 1), new BlockPos(0, 0, -1)};
      BlockPos pos3 = null;
      double doubleValue = 0.0;

      for (BlockPos pos4 : posArray) {
         BlockPos pos5 = pos.add(pos4);
         if (!pos5.equals(pos2)) {
            IBlockState state = mc.theWorld.getBlockState(pos5);
            Block block = state.getBlock();
            if (block instanceof BlockBed) {
               Tuple tuple = this.b(pos5, pos2);
               Double doubleValue2 = (Double)tuple.getSecond();
               if (doubleValue2 > doubleValue) {
                  pos3 = (BlockPos)tuple.getFirst();
                  doubleValue = doubleValue2;
               }
            } else {
               int value = this.a(pos5);
               float floatValue = block.a(mc.thePlayer, mc.theWorld, pos5, this.maintainGroundSpeed.getValue(), value);
               if (floatValue > doubleValue) {
                  pos3 = pos5;
                  doubleValue = floatValue;
               }
            }
         }
      }

      return new Tuple<>(pos3, doubleValue);
   }

   private int a(BlockPos pos) {
      int value = mc.thePlayer.inventory.currentItem;
      Block block = mc.theWorld.getBlockState(pos).getBlock();
      if (block == null) {
         return value;
      }

      float floatValue = 1.0F;

      for (int value2 = 36; value2 < 45; value2++) {
         ItemStack stack = mc.thePlayer.inventoryContainer.getSlot(value2).getStack();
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

   private org.lwjgl.util.vector.k a(Vector3f vector3f, Vector3f vector3f2) {
      Vector3f vector3f3 = vector3f2.sub(vector3f);
      float floatValue = MathHelper.sqrt_float(vector3f3.x() * vector3f3.x() + vector3f3.z() * vector3f3.z());
      float floatValue2 = MathHelper.O(vector3f3.z(), vector3f3.x()) * AntiFireball.gz - 90.0F;
      float floatValue3 = -MathHelper.O(vector3f3.y(), floatValue) * AntiFireball.gz;
      return new org.lwjgl.util.vector.k(floatValue2, floatValue3);
   }

   @Generated
   public double hG() {
      return this.lu;
   }

   @Generated
   public BedBreaker p(double doubleValue) {
      this.lu = doubleValue;
      return this;
   }

   @Generated
   public BlockPos hH() {
      return this.lv;
   }

   @Generated
   public BedBreaker c(BlockPos pos) {
      this.lv = pos;
      return this;
   }
}
