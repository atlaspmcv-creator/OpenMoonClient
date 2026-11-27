import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.item.EntityArmorStand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityChest;
import net.minecraft.tileentity.TileEntityEnderChest;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import org.lwjgl.util.vector.m;

public class EspRenderBounds implements RenderBoundsProvider {
   private static final Minecraft minecraft = Minecraft.getMinecraft();
   private ESP esp;
   private StorageEsp storageEsp;
   private final double[] projectedCoords = new double[3];

   @Override
   public void renderBounds() {
      if (this.esp == null) {
         this.esp = (ESP)MoonClient.getInstance().getModuleManager().getByName("ESP");
         this.storageEsp = MoonClient.getInstance().getModuleManager().getByClass(StorageEsp.class);
      }

      boolean flag = this.esp.isEnabled();
      boolean flag2 = this.storageEsp.isEnabled() && this.storageEsp.getTwoD().getValue();
      if (flag || flag2) {
         RenderManager renderManager = minecraft.getRenderManager();
         if (minecraft.theWorld != null) {
            for (Entity entity : minecraft.theWorld.loadedEntityList) {
               if (!flag) {
                  break;
               }

               if (entity instanceof EntityLivingBase && !(entity instanceof EntityArmorStand)) {
                  float floatValue = minecraft.timer.renderPartialTicks;
                  double doubleValue = Render2DUtils.lerp(entity.posX, entity.lastTickPosX, floatValue);
                  double doubleValue2 = Render2DUtils.lerp(entity.posY, entity.lastTickPosY, floatValue);
                  double doubleValue3 = Render2DUtils.lerp(entity.posZ, entity.lastTickPosZ, floatValue);
                  float floatValue2 = entity.width / 1.5F;
                  double doubleValue4 = entity.height - (entity.isSneaking() ? 0.2 : 0.0);
                  if (entity instanceof EntityPlayer) {
                     LivingEntityRenderEvent livingEntityRenderEvent = new LivingEntityRenderEvent(entity, false, false);
                     MoonClient.getInstance().getEventBus().publish(livingEntityRenderEvent);
                     if (livingEntityRenderEvent.isBaby()) {
                        floatValue2 *= 0.5F;
                        doubleValue4 *= 0.6F;
                     }
                  }

                  AxisAlignedBB box = new AxisAlignedBB(doubleValue - floatValue2, doubleValue2, doubleValue3 - floatValue2, doubleValue + floatValue2, doubleValue2 + doubleValue4, doubleValue3 + floatValue2);
                  if (FrustumUtils.isBoundingBoxVisible(box)) {
                     entity.a(this.projectBounds(box, renderManager));
                  }
               }
            }

            for (TileEntity tileEntity : minecraft.theWorld.loadedTileEntityList) {
               if (!flag2) {
                  break;
               }

               if (tileEntity instanceof TileEntityChest || tileEntity instanceof TileEntityEnderChest) {
                  AxisAlignedBB box2;
                  if (tileEntity instanceof TileEntityChest) {
                     box2 = this.getChestBounds((TileEntityChest)tileEntity);
                  } else {
                     box2 = this.getEnderChestBounds((TileEntityEnderChest)tileEntity);
                  }

                  if (FrustumUtils.isBoundingBoxVisible(box2)) {
                     tileEntity.b(this.projectBounds(box2, renderManager));
                  }
               }
            }
         }
      }
   }

   private m projectBounds(AxisAlignedBB box, RenderManager renderManager) {
      double doubleValue = renderManager.Vu();
      double doubleValue2 = renderManager.Vv();
      double doubleValue3 = renderManager.Vw();
      double[] doubleValueArray = this.projectedCoords;
      m m = null;

      for (int value = 0; value < 8; value++) {
         double doubleValue4 = (value & 2) == 0 ? box.minX : box.maxX;
         double doubleValue5 = (value & 4) == 0 ? box.minY : box.maxY;
         double doubleValue6 = (value & 1) == 0 ? box.minZ : box.maxZ;
         if (ProjectionUtils.project((float)(doubleValue4 - doubleValue), (float)(doubleValue5 - doubleValue2), (float)(doubleValue6 - doubleValue3), doubleValueArray)) {
            double doubleValue7 = doubleValueArray[0];
            double doubleValue8 = doubleValueArray[1];
            double doubleValue9 = doubleValueArray[2];
            if (doubleValue9 >= 0.0 && doubleValue9 <= 1.0) {
               if (m == null) {
                  m = new m((float)doubleValue7, (float)doubleValue8, (float)doubleValue9, (float)doubleValue8);
               }

               m.x = (float)Math.min(doubleValue7, m.x);
               m.y = (float)Math.min(doubleValue8, m.y);
               m.z = (float)Math.max(doubleValue7, m.z);
               m.yG = (float)Math.max(doubleValue8, m.yG);
            }
         }
      }

      return m;
   }

   private AxisAlignedBB getChestBounds(TileEntityChest tileEntityChest) {
      BlockPos pos = tileEntityChest.getPos();
      double doubleValue = pos.getX();
      double doubleValue2 = pos.getY();
      double doubleValue3 = pos.getZ();
      AxisAlignedBB box = new AxisAlignedBB(0.0625, 0.0, 0.0625, 0.94, 0.875, 0.94).offset(doubleValue, doubleValue2, doubleValue3);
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
            new AxisAlignedBB(0.0625, 0.0, 0.0625, 0.94, 0.875, 0.94).offset(tileEntityChest2.getPos().getX(), tileEntityChest2.getPos().getY(), tileEntityChest2.getPos().getZ())
         );
      }

      return box;
   }

   private AxisAlignedBB getEnderChestBounds(TileEntityEnderChest tileEntityEnderChest) {
      double doubleValue = tileEntityEnderChest.getPos().getX();
      double doubleValue2 = tileEntityEnderChest.getPos().getY();
      double doubleValue3 = tileEntityEnderChest.getPos().getZ();
      return new AxisAlignedBB(0.0625, 0.0, 0.0625, 0.94, 0.875, 0.94).offset(doubleValue, doubleValue2, doubleValue3);
   }
}
