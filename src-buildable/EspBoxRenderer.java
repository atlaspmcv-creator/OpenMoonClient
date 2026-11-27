import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityChest;
import net.minecraft.tileentity.TileEntityEnderChest;
import net.minecraft.util.AxisAlignedBB;
import org.lwjgl.opengl.GL11;

public class EspBoxRenderer extends EspElementRenderer {
   private RenderTask entityBoxTask;
   private RenderTask storageBoxTask;
   private KillAura killAura;
   private StorageEsp storageEsp;

   public EspBoxRenderer(ESP eSP, StorageEsp storageEsp2) {
      super(eSP);
      this.storageEsp = storageEsp2;
   }

   @Override
   public void render() {
      GlStateManager.enableCull();
      GlStateManager.disableDepth();
      GlStateManager.RH();
      GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
      GL11.glLineWidth(0.5F);
      if (this.entityBoxTask != null) {
         this.entityBoxTask.render();
      }

      if ((this.getEsp().getBoxOutline().getValue() || this.storageEsp.getBoxOutline().getValue()) && this.storageBoxTask != null) {
         this.storageBoxTask.render();
      }

      GlStateManager.enableDepth();
   }

   @Override
   public void buildRenderTasks() {
      this.entityBoxTask = this.buildBoxTask(this.entityBoxTask, false);
      if (this.getEsp().getBoxOutline().getValue() || this.storageEsp.getBoxOutline().getValue()) {
         this.storageBoxTask = this.buildBoxTask(this.storageBoxTask, true);
      }
   }

   @Override
   public void clearRenderTasks() {
   }

   @Override
   public boolean isVisible() {
      return true;
   }

   private RenderTask buildBoxTask(RenderTask task, boolean flag) {
      this.resolveKillAura();
      if (task != null) {
         task.getState().release();
      }

      task = RenderTask.builder().J(flag ? 1 : 7).shader(ShaderType.WORLD).matrices().pipelineOption().vertexBuffer().build();
      if (this.storageEsp.isEnabled() && this.storageEsp.getBox().getValue() && (!flag || this.storageEsp.getBoxOutline().getValue())) {
         for (TileEntity tileEntity : minecraft.theWorld.loadedTileEntityList) {
            if ((tileEntity instanceof TileEntityChest || tileEntity instanceof TileEntityEnderChest) && FrustumUtils.isBoundingBoxVisible(tileEntity.getRenderBoundingBox())) {
               double doubleValue = minecraft.getRenderManager().Vu();
               double doubleValue2 = minecraft.getRenderManager().Vv();
               double doubleValue3 = minecraft.getRenderManager().Vw();
               double doubleValue4 = tileEntity.getPos().getX() - doubleValue;
               double doubleValue5 = tileEntity.getPos().getY() - doubleValue2;
               double doubleValue6 = tileEntity.getPos().getZ() - doubleValue3;
               AxisAlignedBB box = new AxisAlignedBB(0.0625, 0.0, 0.0625, 0.94, 0.875, 0.94).offset(doubleValue4, doubleValue5, doubleValue6);
               if (tileEntity instanceof TileEntityChest tileEntityChest) {
                  TileEntityChest tileEntityChest2 = null;
                  if (tileEntityChest.adjacentChestXNeg != null) {
                     tileEntityChest2 = tileEntityChest.adjacentChestXNeg;
                  } else if (tileEntityChest.adjacentChestXPos != null) {
                     tileEntityChest2 = tileEntityChest.adjacentChestXPos;
                  } else if (tileEntityChest.adjacentChestZNeg != null) {
                     tileEntityChest2 = tileEntityChest.adjacentChestZNeg;
                  } else if (tileEntityChest.adjacentChestZPos != null) {
                     tileEntityChest2 = tileEntityChest.adjacentChestZPos;
                  }

                  if (tileEntityChest2 != null) {
                     box = box.union(
                        new AxisAlignedBB(0.0625, 0.0, 0.0625, 0.94, 0.875, 0.94)
                           .offset(tileEntityChest2.getPos().getX() - doubleValue, tileEntityChest2.getPos().getY() - doubleValue2, tileEntityChest2.getPos().getZ() - doubleValue3)
                     );
                  }
               }

               task.addDrawCommand(BoxOutline.create(box, new Color(this.getStorageColor(tileEntity)).withAlphaFloat(flag ? 1.0F : this.storageEsp.getBoxOpacity().getValue()).getRGB()));
            }
         }
      }

      if (this.getEsp().isEnabled() && this.getEsp().getBox().getValue() && (!flag || this.getEsp().getBoxOutline().getValue())) {
         Color color = new Color(this.getEsp().getBoxNormalColor().getValue()).withAlphaFloat(flag ? 1.0F : this.getEsp().getBoxOpacity().getValue());
         Color color2 = new Color(this.getEsp().getBoxTargetColor().getValue()).withAlphaFloat(flag ? 1.0F : this.getEsp().getBoxOpacity().getValue());

         for (Entity entity : minecraft.theWorld.loadedEntityList) {
            if (this.isTarget(entity) && FrustumUtils.isEntityVisible(entity)) {
               float floatValue = minecraft.timer.renderPartialTicks;
               double doubleValue7 = Render2DUtils.lerp(entity.posX, entity.lastTickPosX, floatValue);
               double doubleValue8 = Render2DUtils.lerp(entity.posY, entity.lastTickPosY, floatValue);
               double doubleValue9 = Render2DUtils.lerp(entity.posZ, entity.lastTickPosZ, floatValue);
               float floatValue2 = entity.width;
               float floatValue3 = entity.height + 0.1F;
               double doubleValue10 = minecraft.getRenderManager().Vu();
               double doubleValue11 = minecraft.getRenderManager().Vv();
               double doubleValue12 = minecraft.getRenderManager().Vw();
               FloatSetting floatSetting = this.getEsp().getBoxWidthExpansion();
               FloatSetting floatSetting2 = this.getEsp().getBoxHeightExpansion();
               AxisAlignedBB box2 = new AxisAlignedBB(
                  doubleValue7 - doubleValue10 - floatValue2 + 0.25 - floatSetting.getValue().floatValue(),
                  doubleValue8 - doubleValue11 - floatSetting2.getValue().floatValue(),
                  doubleValue9 - doubleValue12 - floatValue2 + 0.25 - floatSetting.getValue().floatValue(),
                  doubleValue7 - doubleValue10 + floatValue2 - 0.25 + floatSetting.getValue().floatValue(),
                  doubleValue8 - doubleValue11 + floatValue3 + floatSetting2.getValue().floatValue(),
                  doubleValue9 - doubleValue12 + floatValue2 - 0.25 + floatSetting.getValue().floatValue()
               );
               task.addDrawCommand(BoxOutline.create(box2, (this.killAura.isEnabled() && this.killAura.getTargetSelector().getTarget() == entity ? color2 : color).getRGB()));
            }
         }
      }

      return task;
   }

   private void resolveKillAura() {
      if (this.killAura == null) {
         this.killAura = MoonClient.getInstance().getModuleManager().getByClass(KillAura.class);
      }
   }

   public int getStorageColor(TileEntity tileEntity) {
      if (tileEntity instanceof TileEntityChest tileEntityChest) {
         return tileEntityChest.getChestType() == 1 ? this.storageEsp.getBoxRedColor().getValue() : this.storageEsp.getBoxNormColor().getValue();
      } else {
         return tileEntity instanceof TileEntityEnderChest ? this.storageEsp.getBoxEndColor().getValue() : -1;
      }
   }
}
