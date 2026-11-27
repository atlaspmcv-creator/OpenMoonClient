import java.util.ArrayList;
import java.util.List;
import lombok.Generated;
import net.minecraft.client.Minecraft;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;

public class ScaffoldRotationController {
   private static final List<float[]> rotationOffsets = new ArrayList<>();
   private static final Minecraft minecraft = Minecraft.getMinecraft();
   private static final double goldenRatio = 1.61803398875;
   private final ScaffoldWalk scaffold;
   private final ScaffoldRotationState rotationState = new ScaffoldRotationState();

   public void reset() {
      this.rotationState.setRotation(minecraft.thePlayer.rotationYaw, minecraft.thePlayer.rotationPitch);
      boolean flag = this.scaffold.getBackOnStart().getValue();
      this.rotationState.resetRotation(flag ? minecraft.thePlayer.rotationYaw - 180.0F : minecraft.thePlayer.rotationYaw, flag ? 84.0F : minecraft.thePlayer.rotationPitch);
   }

   public void disable() {
   }

   public boolean canPlace(BlockPos pos, EnumFacing facing) {
      return this.canPlaceFrom(pos, facing, this.rotationState.getRotation().x(), this.rotationState.getRotation().y(), 4.5F);
   }

   private boolean canPlaceFrom(BlockPos pos, EnumFacing facing, float floatValue, float floatValue2, float floatValue3) {
      MovingObjectPosition movingObjectPosition = RayTraceUtils.rayTraceFromEyes(floatValue, floatValue2, floatValue3, 1.0F);
      return movingObjectPosition != null && movingObjectPosition.getBlockPos() != null && movingObjectPosition.sideHit != null && movingObjectPosition.getBlockPos().equals(pos) && movingObjectPosition.sideHit == facing;
   }

   private void alignHitVec(EnumFacing facing, Vec3 vec, Vector3f vector3f) {
      if (Math.abs(vector3f.z() - vec.zCoord) <= 0.5 && facing.getAxis() == EnumFacing.Axis.X) {
         vec.zCoord = vector3f.z();
      }

      if (Math.abs(vector3f.x() - vec.xCoord) <= 0.5 && facing.getAxis() == EnumFacing.Axis.Z) {
         vec.xCoord = vector3f.x();
      }
   }

   public void updateRotation(BlockPos pos, EnumFacing facing) {
      Vector2f vector2f = this.rotationState.getTargetRotation().copy();
      Vec3 vec = minecraft.thePlayer.getPositionEyes(1.0F);
      float floatValue = facing.getFrontOffsetY() * 0.5F + 0.5F;
      Vector3f vector3f = Vector3f.center(pos).add(facing.getFrontOffsetX() * 0.5F, floatValue, facing.getFrontOffsetZ() * 0.5F);
      if (this.getScaffold().getMiddlePoint().getValue()) {
         this.alignHitVec(facing, vec, vector3f);
      }

      Vector3f vector3f2 = new Vector3f((float)vec.xCoord, (float)vec.yCoord, (float)vec.zCoord);
      float[] floatValueArray = MathUtil.getRotations(vector3f2, vector3f);
      this.rotationState.setTargetRotation(floatValueArray[0], floatValueArray[1]);
      float floatValue2 = this.rotationState.getSearchRotation().x();
      label150:
      switch ((ScaffoldWalk.RotationMode)this.scaffold.getRotationMode().getValue()) {
         case BRUTEFORCE:
            for (float[] floatValueArray2 : rotationOffsets) {
               float floatValue3 = floatValue2 + floatValueArray2[0];
               float floatValue4 = MathHelper.clamp_float(this.rotationState.getSearchRotation().y() + floatValueArray2[1], -90.0F, 90.0F);
               boolean flag = this.canPlaceFrom(pos, facing, floatValue3, floatValue4, 4.5F);
               if (flag) {
                  this.rotationState.setTargetRotation(floatValue3, floatValue4);
                  break;
               }
            }
            break;
         case BACKWARDS:
            this.rotationState.setTargetYaw(minecraft.thePlayer.rotationYaw - 180.0F);

            for (float floatValue5 = 65.0F; floatValue5 <= 84.0F; floatValue5 = (float)(floatValue5 + 0.005)) {
               boolean flag2 = this.canPlaceFrom(pos, facing, this.rotationState.getTargetRotation().x(), floatValue5, 4.5F);
               if (flag2) {
                  this.rotationState.setTargetPitch(floatValue5);
                  break label150;
               }
            }
            break;
         case STATIC:
            float floatValue6 = 0.0F;
            float floatValue7 = 0.0F;
            if (minecraft.gameSettings.keyBindForward.isKeyDown()) {
               floatValue7++;
            }

            if (minecraft.gameSettings.keyBindBack.isKeyDown()) {
               floatValue7--;
            }

            if (minecraft.gameSettings.keyBindLeft.isKeyDown()) {
               floatValue6++;
            }

            if (minecraft.gameSettings.keyBindRight.isKeyDown()) {
               floatValue6--;
            }

            float floatValue8 = minecraft.thePlayer.rotationYaw;
            float floatValue9 = floatValue8 - 180.0F * (floatValue7 == 0.0F ? 1.0F : Math.max(floatValue7, 0.0F)) + 90.0F * floatValue6 / (floatValue7 != 0.0F ? 2.0F * floatValue7 : 1.0F);
            float floatValue10 = minecraft.thePlayer.rotationYaw % 360.0F;
            float floatValue11 = MathHelper.wrapAngleTo180_float(floatValue10 - floatValue9);
            this.rotationState.setTargetYaw(minecraft.thePlayer.rotationYaw + floatValue11);

            for (float floatValue12 = 65.0F; floatValue12 <= 84.0F; floatValue12 = (float)(floatValue12 + 0.005)) {
               boolean flag3 = this.canPlaceFrom(pos, facing, this.rotationState.getTargetRotation().x(), floatValue12, 4.5F);
               if (flag3) {
                  this.rotationState.setTargetPitch(floatValue12);
                  break label150;
               }
            }
            break;
         case ECONOMIC:
            float floatValue13 = Float.MAX_VALUE;
            float floatValue14 = 0.0F;
            boolean flag4 = false;

            for (float[] floatValueArray3 : rotationOffsets) {
               float floatValue15 = floatValue2 + floatValueArray3[0];
               float floatValue16 = MathHelper.clamp_float(this.rotationState.getSearchRotation().y() + floatValueArray3[1], -90.0F, 90.0F);
               boolean flag5 = this.canPlaceFrom(pos, facing, floatValue15, floatValue16, 4.5F);
               if (flag5) {
                  float floatValue17 = Math.abs(MathHelper.wrapAngleTo180_float(floatValue15 - (minecraft.thePlayer.rotationYaw - 180.0F)));
                  if (floatValue17 < floatValue13) {
                     flag4 = true;
                     floatValue14 = floatValue15;
                     floatValue13 = floatValue17;
                     if (floatValue17 <= 1.0F) {
                        break;
                     }
                  }
               }
            }

            if (floatValue13 > 5.0F) {
               for (float[] floatValueArray4 : rotationOffsets) {
                  float floatValue18 = floatValue2 + floatValueArray4[0];
                  float floatValue19 = MathHelper.clamp_float(this.rotationState.getSearchRotation().y() + floatValueArray4[1], -90.0F, 90.0F);
                  boolean flag6 = this.canPlaceFrom(pos, facing, floatValue18, floatValue19, 4.5F);
                  if (flag6) {
                     float floatValue20 = Math.abs(MathHelper.wrapAngleTo180_float(floatValue18 - floatValue2));
                     if (floatValue20 < floatValue13) {
                        flag4 = true;
                        floatValue14 = floatValue18;
                        floatValue13 = floatValue20;
                        if (floatValue20 <= 1.0F) {
                           break;
                        }
                     }
                  }
               }
            }

            if (flag4) {
               floatValue13 = Float.MAX_VALUE;
               float floatValue21 = this.rotationState.getSearchRotation().y();
               boolean flag7 = false;

               for (float[] floatValueArray5 : rotationOffsets) {
                  float floatValue22 = MathHelper.clamp_float(this.rotationState.getSearchRotation().y() + floatValueArray5[1], -90.0F, 90.0F);
                  MovingObjectPosition movingObjectPosition = RayTraceUtils.rayTraceFromEyes(floatValue14, floatValue22, 4.5F, 1.0F);
                  if (movingObjectPosition != null
                     && movingObjectPosition.getBlockPos() != null
                     && movingObjectPosition.sideHit != null
                     && movingObjectPosition.getBlockPos().equals(pos)
                     && movingObjectPosition.sideHit == facing
                     && floatValue22 < floatValue13) {
                     flag7 = true;
                     floatValue21 = floatValue22;
                     floatValue13 = floatValue22;
                     if (floatValue22 <= 81.0F) {
                        break;
                     }
                  }
               }

               if (flag7) {
                  this.rotationState.setTargetRotation(floatValue14, floatValue21);
               }
            }
      }

      boolean flag8 = this.scaffold.getOnlyRotateIfRequired().getValue() && this.canPlaceFrom(pos, facing, this.rotationState.getRotation().x(), this.rotationState.getRotation().y(), 4.5F);
      if (flag8) {
         this.rotationState.setTargetRotation(this.rotationState.getRotation().x(), this.rotationState.getRotation().y());
      }
   }

   private float clampAngle(float floatValue, float floatValue2, float floatValue3) {
      float floatValue4 = MathHelper.wrapAngleTo180_float(floatValue2 - floatValue);
      if (floatValue4 > floatValue3) {
         floatValue4 = floatValue3;
      }

      if (floatValue4 < -floatValue3) {
         floatValue4 = -floatValue3;
      }

      return floatValue + floatValue4;
   }

   @Generated
   public ScaffoldWalk getScaffold() {
      return this.scaffold;
   }

   @Generated
   public ScaffoldRotationState getRotationState() {
      return this.rotationState;
   }

   @Generated
   public ScaffoldRotationController(ScaffoldWalk scaffoldWalk) {
      this.scaffold = scaffoldWalk;
   }

   static {
      float floatValue = 0.0F;

      for (float floatValue2 = 0.0F; floatValue2 < 90.0F; floatValue2 = MathHelper.sqrt_float(++floatValue)) {
         float floatValue3 = (float)(1.61803398875 * MathHelper.aJr * floatValue);
         float floatValue4 = MathHelper.eS(floatValue3) * floatValue2;
         float floatValue5 = MathHelper.cos(floatValue3) * floatValue2;
         rotationOffsets.add(new float[]{floatValue4, floatValue5});
      }
   }
}
