import com.google.common.base.Predicates;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.Entity;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EntitySelectors;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;

public class RayTraceUtils {
   private static final Minecraft aad = Minecraft.getMinecraft();
   public static float DEG_TO_RAD = (float) (Math.PI / 180.0);

   public static boolean isLookingAtBlock(Vector2f vector2f, EnumFacing facing, BlockPos pos) {
      MovingObjectPosition movingObjectPosition = rayTraceFromEyes(vector2f.x(), vector2f.y(), 4.5F, 1.0F);
      if (movingObjectPosition == null) {
         return false;
      }

      Vec3 vec = movingObjectPosition.hitVec;
      if (vec == null) {
         return false;
      }

      BlockPos pos2 = movingObjectPosition.getBlockPos();
      if (pos2 == null) {
         return false;
      }

      boolean flag = pos2.equals(pos);
      boolean flag2 = movingObjectPosition.sideHit == facing;
      return flag && flag2;
   }

   public static boolean isLookingAtBlockFrom(Vec3 vec, Vector2f vector2f, EnumFacing facing, BlockPos pos) {
      MovingObjectPosition movingObjectPosition = rayTraceEntities(vec, vector2f.x(), vector2f.y(), 4.5F, 1.0F);
      if (movingObjectPosition == null) {
         return false;
      }

      Vec3 vec2 = movingObjectPosition.hitVec;
      if (vec2 == null) {
         return false;
      }

      BlockPos pos2 = movingObjectPosition.getBlockPos();
      if (pos2 == null) {
         return false;
      }

      boolean flag = pos2.equals(pos);
      boolean flag2 = movingObjectPosition.sideHit == facing;
      return flag && flag2;
   }

   public static Vec3 getLookVector(float floatValue, float floatValue2) {
      float floatValue3 = MathHelper.cos(-floatValue * DEG_TO_RAD - (float) Math.PI);
      float floatValue4 = MathHelper.eS(-floatValue * DEG_TO_RAD - (float) Math.PI);
      float floatValue5 = -MathHelper.cos(-floatValue2 * DEG_TO_RAD);
      float floatValue6 = MathHelper.eS(-floatValue2 * DEG_TO_RAD);
      return new Vec3(floatValue4 * floatValue5, floatValue6, floatValue3 * floatValue5);
   }

   public static MovingObjectPosition rayTrace(Vec3 vec, float floatValue, float floatValue2, float floatValue3) {
      Vec3 vec2 = getLookVector(floatValue, floatValue2);
      return rayTraceDirection(vec, vec2, floatValue3);
   }

   public static MovingObjectPosition rayTraceDirection(Vec3 vec, Vec3 vec2, float floatValue) {
      return rayTraceBlocks(vec, vec.add(vec2.normalize().fb(floatValue)));
   }

   public static MovingObjectPosition rayTraceBlocks(Vec3 vec, Vec3 vec2) {
      return aad.theWorld.rayTraceBlocks(vec, vec2, false);
   }

   public static MovingObjectPosition rayTraceEntities(Vec3 vec, float floatValue, float floatValue2, float floatValue3, float floatValue4) {
      Entity entity = null;
      MovingObjectPosition movingObjectPosition = rayTrace(vec, floatValue, floatValue2, floatValue3);
      double doubleValue = floatValue3;
      if (movingObjectPosition != null) {
         doubleValue = movingObjectPosition.hitVec.distanceTo(vec);
      }

      Vec3 vec2 = getLookVector(floatValue, floatValue2);
      Vec3 vec3 = vec.addVector(vec2.xCoord * floatValue3, vec2.yCoord * floatValue3, vec2.zCoord * floatValue3);
      Vec3 vec4 = null;
      float floatValue5 = 1.0F;
      List list = aad.theWorld
         .getEntitiesInAABBexcluding(
            aad.thePlayer,
            aad.thePlayer.getEntityBoundingBox().addCoord(vec2.xCoord * floatValue3, vec2.yCoord * floatValue3, vec2.zCoord * floatValue3).expand(1.0, 1.0, 1.0),
            Predicates.and(EntitySelectors.NOT_SPECTATING, Entity::canBeCollidedWith)
         );
      double doubleValue2 = doubleValue;

      for (Entity entity2 : (Iterable<Entity>)list) {
         float floatValue6 = entity2.getCollisionBorderSize();
         AxisAlignedBB box = entity2.getEntityBoundingBox().expand(floatValue6, floatValue6, floatValue6);
         MovingObjectPosition movingObjectPosition2 = box.calculateIntercept(vec, vec3);
         if (box.isVecInside(vec)) {
            if (doubleValue2 >= 0.0) {
               entity = entity2;
               vec4 = movingObjectPosition2 == null ? vec : movingObjectPosition2.hitVec;
               doubleValue2 = 0.0;
            }
         } else if (movingObjectPosition2 != null) {
            double doubleValue3 = vec.distanceTo(movingObjectPosition2.hitVec);
            if (doubleValue3 < doubleValue2 || doubleValue2 == 0.0) {
               if (entity2 == entity2.ridingEntity) {
                  if (doubleValue2 == 0.0) {
                     entity = entity2;
                     vec4 = movingObjectPosition2.hitVec;
                  }
               } else {
                  entity = entity2;
                  vec4 = movingObjectPosition2.hitVec;
                  doubleValue2 = doubleValue3;
               }
            }
         }
      }

      if (entity != null && (doubleValue2 < doubleValue || movingObjectPosition == null)) {
         movingObjectPosition = new MovingObjectPosition(entity, vec4);
      }

      return movingObjectPosition;
   }

   public static MovingObjectPosition rayTraceFromEyes(float floatValue, float floatValue2, float floatValue3, float floatValue4) {
      Vec3 vec = aad.thePlayer.getPositionEyes(floatValue4);
      Entity entity = null;
      MovingObjectPosition movingObjectPosition = rayTrace(vec, floatValue, floatValue2, floatValue3);
      double doubleValue = floatValue3;
      if (movingObjectPosition != null) {
         doubleValue = movingObjectPosition.hitVec.distanceTo(vec);
      }

      Vec3 vec2 = getLookVector(floatValue, floatValue2);
      Vec3 vec3 = vec.addVector(vec2.xCoord * floatValue3, vec2.yCoord * floatValue3, vec2.zCoord * floatValue3);
      Vec3 vec4 = null;
      float floatValue5 = 1.0F;
      List list = aad.theWorld
         .getEntitiesInAABBexcluding(
            aad.thePlayer,
            aad.thePlayer.getEntityBoundingBox().addCoord(vec2.xCoord * floatValue3, vec2.yCoord * floatValue3, vec2.zCoord * floatValue3).expand(1.0, 1.0, 1.0),
            Predicates.and(EntitySelectors.NOT_SPECTATING, Entity::canBeCollidedWith)
         );
      double doubleValue2 = doubleValue;

      for (Entity entity2 : (Iterable<Entity>)list) {
         float floatValue6 = entity2.getCollisionBorderSize();
         AxisAlignedBB box = entity2.getEntityBoundingBox().expand(floatValue6, floatValue6, floatValue6);
         MovingObjectPosition movingObjectPosition2 = box.calculateIntercept(vec, vec3);
         if (box.isVecInside(vec)) {
            if (doubleValue2 >= 0.0) {
               entity = entity2;
               vec4 = movingObjectPosition2 == null ? vec : movingObjectPosition2.hitVec;
               doubleValue2 = 0.0;
            }
         } else if (movingObjectPosition2 != null) {
            double doubleValue3 = vec.distanceTo(movingObjectPosition2.hitVec);
            if (doubleValue3 < doubleValue2 || doubleValue2 == 0.0) {
               if (entity2 == entity2.ridingEntity) {
                  if (doubleValue2 == 0.0) {
                     entity = entity2;
                     vec4 = movingObjectPosition2.hitVec;
                  }
               } else {
                  entity = entity2;
                  vec4 = movingObjectPosition2.hitVec;
                  doubleValue2 = doubleValue3;
               }
            }
         }
      }

      if (entity != null && (doubleValue2 < doubleValue || movingObjectPosition == null)) {
         movingObjectPosition = new MovingObjectPosition(entity, vec4);
      }

      return movingObjectPosition;
   }
}
