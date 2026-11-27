import java.util.ConcurrentModificationException;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityArmorStand;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;

public class OcclusionCuller implements Runnable {
   private static final Minecraft minecraft = Minecraft.getMinecraft();
   private final OcclusionTracer tracer = new OcclusionTracer(128);

   @Override
   public void run() {
      try {
         Thread.sleep(10L);
         if (minecraft.theWorld != null && minecraft.thePlayer != null) {
            this.tracer.reset();
            this.updateEntities();
            this.updateTileEntities();
         }
      } catch (InterruptedException interruptedException) {
         interruptedException.printStackTrace();
      }
   }

   private void updateEntities() {
      boolean flag = minecraft.thePlayer.isSpectator();
      Object object = null;

      for (Entity entity : minecraft.theWorld.loadedEntityList) {
         try {
            ;
         } catch (NullPointerException | ConcurrentModificationException runtimeException) {
            break;
         }

         if (entity != null) {
            if (!flag && !(entity instanceof EntityArmorStand)) {
               if (entity.getDistanceToEntity(minecraft.thePlayer) > 128.0F) {
                  entity.occluded = false;
               } else {
                  AxisAlignedBB box = entity.getEntityBoundingBox();
                  if (!(box.maxX - box.minX > 50.0) && !(box.maxY - box.minY > 50.0) && !(box.maxZ - box.minZ > 50.0)) {
                     MutableVector3d mutableVector3d = new MutableVector3d(box.minX, box.minY, box.minZ);
                     MutableVector3d mutableVector3d2 = new MutableVector3d(box.maxX, box.maxY, box.maxZ);
                     boolean flag2 = this.tracer
                        .isVisible(
                           mutableVector3d,
                           mutableVector3d2,
                           new MutableVector3d(minecraft.getRenderManager().Vu(), minecraft.getRenderManager().Vv() + minecraft.thePlayer.getEyeHeight(), minecraft.getRenderManager().Vw())
                        );
                     entity.occluded = !flag2;
                  } else {
                     entity.occluded = false;
                  }
               }
            } else {
               entity.occluded = false;
            }
         }
      }
   }

   private void updateTileEntities() {
      boolean flag = minecraft.thePlayer.isSpectator();
      Object object = null;

      for (TileEntity tileEntity : minecraft.theWorld.loadedTileEntityList) {
         try {
            ;
         } catch (NullPointerException | ConcurrentModificationException runtimeException) {
            break;
         }

         if (tileEntity != null && tileEntity != null) {
            if (flag) {
               tileEntity.occluded = false;
            } else if (tileEntity.getDistanceSq(minecraft.thePlayer.posX, minecraft.thePlayer.posY, minecraft.thePlayer.posZ) > 128.0) {
               tileEntity.occluded = false;
            } else {
               BlockPos pos = tileEntity.getPos();
               AxisAlignedBB box = new AxisAlignedBB(pos.getX(), pos.getY(), pos.getZ());
               if (!(box.maxX - box.minX > 50.0) && !(box.maxY - box.minY > 50.0) && !(box.maxZ - box.minZ > 50.0)) {
                  MutableVector3d mutableVector3d = new MutableVector3d(box.minX, box.minY, box.minZ);
                  MutableVector3d mutableVector3d2 = new MutableVector3d(box.maxX, box.maxY, box.maxZ);
                  boolean flag2 = this.tracer
                     .isVisible(mutableVector3d, mutableVector3d2, new MutableVector3d(minecraft.getRenderManager().Vu(), minecraft.getRenderManager().Vv() + minecraft.thePlayer.getEyeHeight(), minecraft.getRenderManager().Vw()));
                  tileEntity.occluded = !flag2;
               } else {
                  tileEntity.occluded = false;
               }
            }
         }
      }
   }
}
