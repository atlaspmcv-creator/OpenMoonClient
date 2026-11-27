import lombok.Generated;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;

public class RotationManager {
   public static float piConstant = (float) Math.PI;
   public static float DEG_TO_RAD = piConstant / 180.0F;
   public static float radToDeg = 180.0F / piConstant;
   private static final Minecraft minecraft = Minecraft.getMinecraft();
   private final KillAura killAura;
   private org.lwjgl.util.vector.k lastRotation;
   private org.lwjgl.util.vector.k targetRotation;
   private final float[][] circleOffsets = new float[360][2];
   private int circleIndex;
   private boolean aiming = false;

   public void reset() {
      EntityPlayerSP entityPlayerSP = minecraft.thePlayer;
      float floatValue = entityPlayerSP == null ? 0.0F : entityPlayerSP.rotationYaw;
      float floatValue2 = entityPlayerSP == null ? 0.0F : entityPlayerSP.rotationPitch;
      float floatValue3 = entityPlayerSP == null ? 0.0F : entityPlayerSP.lastRenderYaw;
      float floatValue4 = entityPlayerSP == null ? 0.0F : entityPlayerSP.lastRenderPitch;
      this.lastRotation = new org.lwjgl.util.vector.k(floatValue3, floatValue4);
      this.targetRotation = new org.lwjgl.util.vector.k(floatValue, floatValue2);

      for (int value = 0; value < 360; value++) {
         float floatValue5 = (float)Math.sin(Math.toRadians(value)) * MathUtil.randomFloat(1.25F, 6.0F);
         float floatValue6 = (float)Math.cos(Math.toRadians(value)) * MathUtil.randomFloat(1.25F, 6.0F);
         this.circleOffsets[value] = new float[]{floatValue5, floatValue6};
      }
   }

   public void disable() {
   }

   public void updateRotation(EntityLivingBase entity) {
      if (entity == null) {
         if (this.killAura.getPreventBackSnap().getValue() && this.targetRotation != null && this.lastRotation != null) {
            org.lwjgl.util.vector.k k = new org.lwjgl.util.vector.k(
               this.stepAngle(this.lastRotation.x, minecraft.thePlayer.rotationYaw, this.killAura.getRotationSpeed().getValue()), this.stepAngle(this.lastRotation.y, minecraft.thePlayer.rotationPitch, this.killAura.getRotationSpeed().getValue())
            );
            if (this.aiming) {
               if (k.aBz() == minecraft.thePlayer.rotationYaw && minecraft.thePlayer.rotationPitch == minecraft.thePlayer.rotationPitch) {
                  this.aiming = false;
               }
            } else {
               k.E(minecraft.thePlayer.rotationYaw, minecraft.thePlayer.rotationPitch);
            }

            this.lastRotation = this.targetRotation;
            this.targetRotation = k;
         } else {
            this.lastRotation = new org.lwjgl.util.vector.k(minecraft.thePlayer.rotationYaw, minecraft.thePlayer.rotationPitch);
            this.targetRotation = new org.lwjgl.util.vector.k(minecraft.thePlayer.rotationYaw, minecraft.thePlayer.rotationPitch);
         }
      } else {
         if (this.killAura.getOnlyRotateWhenNeeded().getValue()) {
            MovingObjectPosition movingObjectPosition = RayTraceUtils.rayTraceFromEyes(this.targetRotation.aBz(), this.targetRotation.aBA(), 6.0F, 1.0F);
            if (movingObjectPosition != null && movingObjectPosition.typeOfHit == MovingObjectPosition.MovingObjectType.ENTITY && movingObjectPosition.entityHit == entity) {
               this.lastRotation = new org.lwjgl.util.vector.k(this.targetRotation.x, this.targetRotation.y);
               return;
            }
         }

         if (this.killAura.getDontRotateInHitbox().getValue()) {
            Vec3 vec = minecraft.thePlayer.getPositionEyes(1.0F);
            AxisAlignedBB box = entity.getEntityBoundingBox();
            if (box.isVecInside(vec)) {
               this.lastRotation = new org.lwjgl.util.vector.k(this.targetRotation.x, this.targetRotation.y);
               return;
            }
         }

         EntityPlayerSP entityPlayerSP = minecraft.thePlayer;
         Vector3f vector3f = new Vector3f((float)entityPlayerSP.posX, (float)entityPlayerSP.posY + entityPlayerSP.getEyeHeight(), (float)entityPlayerSP.posZ);
         Vec3 vec2 = minecraft.thePlayer.getPositionEyes(1.0F);
         AxisAlignedBB box2 = new AxisAlignedBB(entity.posX - 0.4F, entity.posY, entity.posZ - 0.4F, entity.posX + 0.4F, entity.posY + entity.height, entity.posZ + 0.4F);
         if (vec2.xCoord > box2.maxX) {
            vec2.xCoord = box2.maxX;
         } else {
            vec2.xCoord = Math.max(vec2.xCoord, box2.minX);
         }

         if (vec2.yCoord > box2.maxY) {
            vec2.yCoord = box2.maxY;
         } else {
            vec2.yCoord = Math.max(vec2.yCoord, box2.minY);
         }

         if (vec2.zCoord > box2.maxZ) {
            vec2.zCoord = box2.maxZ;
         } else {
            vec2.zCoord = Math.max(vec2.zCoord, box2.minZ);
         }

         this.lastRotation = this.targetRotation;
         this.targetRotation = this.calculateRotation(vector3f, new Vector3f((float)vec2.xCoord, (float)vec2.yCoord, (float)vec2.zCoord));
         this.aiming = true;
      }
   }

   private org.lwjgl.util.vector.k calculateRotation(Vector3f vector3f, Vector3f vector3f2) {
      MultiSelectSetting multiSelectSetting = this.killAura.getRandomizationTypes();
      if (multiSelectSetting.isSelected(KillAura.RandomizationType.ATTACK_POINT)) {
         vector3f2 = vector3f2.add(new Vector3f((float)MathUtil.randomDouble(-0.1, 0.1), (float)MathUtil.randomDouble(-0.25, 0.25), (float)MathUtil.randomDouble(-0.1, 0.1)));
      }

      Vector3f vector3f3 = vector3f2.sub(vector3f);
      float floatValue = MathHelper.sqrt_float(vector3f3.x() * vector3f3.x() + vector3f3.z() * vector3f3.z());
      float floatValue2 = MathHelper.O(vector3f3.z(), vector3f3.x()) * radToDeg - 90.0F;
      float floatValue3 = -MathHelper.O(vector3f3.y(), floatValue) * radToDeg;
      floatValue2 = this.stepAngle(this.lastRotation.x, floatValue2, this.killAura.getRotationSpeed().getValue());
      floatValue3 = this.stepAngle(this.lastRotation.y, floatValue3, this.killAura.getRotationSpeed().getValue());
      if (multiSelectSetting.isSelected(KillAura.RandomizationType.NORMAL)) {
         FloatSetting floatSetting = this.killAura.getRandomizationAmount();
         floatValue2 += MathUtil.randomFloat(-floatSetting.getValue(), floatSetting.getValue());
         floatValue3 += MathUtil.randomFloat(-floatSetting.getValue(), floatSetting.getValue());
      }

      if (multiSelectSetting.isSelected(KillAura.RandomizationType.CIRCULAR)) {
         this.circleIndex = (int)(this.circleIndex + 36.0F * this.killAura.getCircularSpeed().getValue());
         int value = this.circleIndex % 360;
         if (this.circleIndex > 2147483287) {
            this.circleIndex = 0;
         }

         float[] floatValueArray = this.circleOffsets[value];
         floatValue2 += floatValueArray[0];
         floatValue3 += floatValueArray[1];
      }

      float floatValue4 = this.lastRotation.aBz();
      float floatValue5 = this.lastRotation.aBA();
      float floatValue6 = MathHelper.wrapAngleTo180_float(floatValue2 - floatValue4);
      float floatValue7 = MathHelper.wrapAngleTo180_float(floatValue3 - floatValue5);
      float floatValue8 = RotationUtils.getMouseSensitivity();
      int value2 = (int)(floatValue6 / 0.15);
      int value3 = (int)(floatValue7 / 0.15);
      float floatValue9 = value2 * floatValue8;
      float floatValue10 = value3 * floatValue8;
      floatValue2 = (float)(floatValue4 + floatValue9 * 0.15 / floatValue8);
      floatValue3 = (float)(floatValue5 + floatValue10 * 0.15 / floatValue8);
      floatValue3 = MathHelper.clamp_float(floatValue3, -90.0F, 90.0F);
      return new org.lwjgl.util.vector.k(floatValue2, floatValue3);
   }

   private float stepAngle(float floatValue, float floatValue2, float floatValue3) {
      float floatValue4 = MathHelper.wrapAngleTo180_float(floatValue2 - floatValue);
      if (floatValue4 > floatValue3) {
         floatValue4 = floatValue3;
      }

      if (floatValue4 < -floatValue3) {
         floatValue4 = -floatValue3;
      }

      return floatValue + floatValue4;
   }

   public boolean hasTargetRotation() {
      return this.targetRotation != null;
   }

   public boolean hasCurrentRotation() {
      return this.lastRotation != null;
   }

   @Generated
   public KillAura getKillAura() {
      return this.killAura;
   }

   @Generated
   public org.lwjgl.util.vector.k getCurrentRotation() {
      return this.lastRotation;
   }

   @Generated
   public org.lwjgl.util.vector.k getTargetRotation() {
      return this.targetRotation;
   }

   @Generated
   public float[][] getCircularOffsets() {
      return this.circleOffsets;
   }

   @Generated
   public int getCircularIndex() {
      return this.circleIndex;
   }

   @Generated
   public boolean isAiming() {
      return this.aiming;
   }

   @Generated
   public RotationManager(KillAura killAura2) {
      this.killAura = killAura2;
   }
}
