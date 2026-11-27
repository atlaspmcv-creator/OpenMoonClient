import java.util.ArrayList;
import java.util.List;
import lombok.Generated;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.util.Vec3;

public class MovementPredictor {
   private static final Minecraft minecraft = Minecraft.getMinecraft();
   private final ArrayList<Vec3> positions = new ArrayList<>();
   private static final float aaT = 0.02F;
   private static final float aaU = 0.1F;
   private final EntityLivingBase entity;
   private float yaw;
   private float pitch;
   private double posX;
   private double posY;
   private double posZ;
   private double motionX;
   private double motionY;
   private double motionZ;
   private float width;
   private float height;
   private final float stepHeight;
   private float jumpMovementFactor;
   private float forward;
   private float strafe;
   private boolean collidedVertically;
   private boolean collidedHorizontally;
   private boolean onGround;
   private boolean sprinting;
   private boolean sneaking;
   private boolean jumping;

   public MovementPredictor(EntityLivingBase entity2) {
      this(entity2, 0.0F, 0.0F);
      float floatValue = 0.98F;
      if (this.sneaking) {
         floatValue *= 0.3F;
      }

      if (entity2 instanceof EntityPlayer && ((EntityPlayer)entity2).isUsingItem()) {
         floatValue *= 0.2F;
      }

      if (!this.sneaking && this.sprinting) {
         this.jumping = true;
      }

      float[] floatValueArray = MovementInputUtils.getBestMotion(this.yaw * MathUtil.DEG_TO_RAD, (float)this.motionX, (float)this.motionZ, 0.754F, floatValue);
      float floatValue2 = MathUtil.magnitude(floatValueArray);
      this.forward = (float)MathUtil.round(floatValue * floatValueArray[0] / floatValue2, 2);
      this.strafe = (float)MathUtil.round(floatValue * floatValueArray[1] / floatValue2, 2);
      if (Math.abs(this.forward) < 0.1) {
         this.forward = 0.0F;
      }

      if (Math.abs(this.strafe) < 0.1) {
         this.strafe = 0.0F;
      }

      this.onGround = this.posY % 0.015625 == 0.0;
      if (this.onGround) {
         this.motionY = (this.motionY - 0.08F) * 0.98F;
      }
   }

   public MovementPredictor(EntityLivingBase entity2, float floatValue, float floatValue2) {
      this.entity = entity2;
      if (entity2 instanceof EntityPlayerSP) {
         this.posX = entity2.posX;
         this.posY = entity2.getEntityBoundingBox().minY;
         this.posZ = entity2.posZ;
      } else {
         this.posX = entity2.posX;
         this.posY = entity2.posY;
         this.posZ = entity2.posZ;
      }

      if (entity2 instanceof EntityPlayerSP) {
         this.motionX = entity2.motionX;
         this.motionY = entity2.motionY;
         this.motionZ = entity2.motionZ;
      } else {
         this.motionX = entity2.posX - entity2.lastTickPosX;
         this.motionY = entity2.posY - entity2.lastTickPosY;
         this.motionZ = entity2.posZ - entity2.lastTickPosZ;
      }

      this.width = entity2.width;
      this.height = entity2.height;
      if (entity2 instanceof EntityPlayerSP) {
         this.yaw = ((EntityPlayerSP)entity2).lastReportedYaw;
      } else {
         this.yaw = entity2.rotationYaw;
      }

      this.sprinting = entity2.isSprinting();
      this.sneaking = entity2.isSneaking();
      this.forward = floatValue;
      this.strafe = floatValue2;
      this.onGround = entity2.onGround;
      if (this.forward < 0.0F) {
         this.sprinting = false;
      }

      this.stepHeight = 0.6F;
   }

   public void tick() {
      this.positions.add(new Vec3(this.posX, this.posY, this.posZ));
      this.applyMovement();
   }

   private void applyMovement() {
      if (Math.abs(this.motionX) < 0.005F) {
         this.motionX = 0.0;
      }

      if (Math.abs(this.motionY) < 0.005F) {
         this.motionY = 0.0;
      }

      if (Math.abs(this.motionZ) < 0.005F) {
         this.motionZ = 0.0;
      }

      this.jumpMovementFactor = 0.02F;
      if (this.sprinting) {
         this.jumpMovementFactor += 0.006F;
      }

      float floatValue = this.strafe;
      float floatValue2 = this.forward;
      if (this.sneaking) {
         floatValue2 *= 0.2F;
         floatValue *= 0.2F;
      }

      this.y(floatValue, floatValue2);
   }

   private void moveFlying(float floatValue, float floatValue2, float floatValue3) {
      float floatValue4 = floatValue * floatValue + floatValue2 * floatValue2;
      if (floatValue4 >= 1.0E-4F) {
         floatValue4 = MathHelper.sqrt_float(floatValue4);
         if (floatValue4 < 1.0F) {
            floatValue4 = 1.0F;
         }

         floatValue4 = floatValue3 / floatValue4;
         floatValue *= floatValue4;
         floatValue2 *= floatValue4;
         float floatValue5 = MathHelper.eS(this.yaw * (float) Math.PI / 180.0F);
         float floatValue6 = MathHelper.cos(this.yaw * (float) Math.PI / 180.0F);
         this.motionX += floatValue * floatValue6 - floatValue2 * floatValue5;
         this.motionZ += floatValue2 * floatValue6 + floatValue * floatValue5;
      }
   }

   private void y(float floatValue, float floatValue2) {
      if (this.isInWater() && !this.isInWeb()) {
         this.moveFlying(floatValue, floatValue2, 0.02F);
         this.moveEntity(this.motionX, this.motionY, this.motionZ);
         this.motionX *= 0.8F;
         this.motionZ *= 0.8F;
         this.motionY = (this.motionY - 0.02F) * 0.8F;
      } else if (this.isInLava() && !this.isInWeb()) {
         this.moveFlying(floatValue, floatValue2, 0.02F);
         this.moveEntity(this.motionX, this.motionY, this.motionZ);
         this.motionX *= 0.5;
         this.motionZ *= 0.5;
         this.motionY = (this.motionY - 0.02F) * 0.5;
      } else {
         float floatValue3 = 0.91F;
         if (this.onGround) {
            floatValue3 = minecraft.theWorld
                  .getBlockState(new BlockPos(MathHelper.floor_double(this.posX), MathHelper.floor_double(this.posY) - 1, MathHelper.floor_double(this.posZ)))
                  .getBlock()
                  .slipperiness
               * 0.91F;
         }

         float floatValue4 = 0.1F;
         if (floatValue2 > 0.1 && this.sprinting) {
            floatValue4 = 0.13F;
         }

         float floatValue5 = floatValue4;
         float floatValue6 = this.onGround ? floatValue5 * 0.16277136F / (floatValue3 * floatValue3 * floatValue3) : this.jumpMovementFactor;
         this.moveFlying(floatValue, floatValue2, floatValue6);
         if (this.isOnLadder()) {
            float floatValue7 = 0.15F;
            this.motionX = MathHelper.P(this.motionX, -0.15F, 0.15F);
            this.motionZ = MathHelper.P(this.motionZ, -0.15F, 0.15F);
            if (this.sneaking) {
               this.motionY = 0.0;
            } else if (this.motionY < -0.15F) {
               this.motionY = 0.15F;
            }
         }

         this.moveEntity(this.motionX, this.motionY, this.motionZ);
         if (this.isOnLadder() && this.collidedHorizontally) {
            this.motionY = 0.2F;
         }

         this.motionY = (this.motionY - 0.08F) * 0.98F;
         this.motionX *= floatValue3;
         this.motionZ *= floatValue3;
      }
   }

   private void moveEntity(double doubleValue, double doubleValue2, double doubleValue3) {
      AxisAlignedBB box = this.getBoundingBox();
      double doubleValue4 = doubleValue;
      double doubleValue5 = doubleValue2;
      double doubleValue6 = doubleValue3;
      boolean flag = this.onGround && this.sneaking;
      if (flag) {
         double doubleValue7 = 0.05;

         while (doubleValue != 0.0 && this.getCollisionBoxes(box.offset(doubleValue, -1.0, 0.0)).isEmpty()) {
            if (doubleValue < doubleValue7 && doubleValue >= -doubleValue7) {
               doubleValue = 0.0;
            } else if (doubleValue > 0.0) {
               doubleValue -= doubleValue7;
            } else {
               doubleValue += doubleValue7;
            }

            doubleValue4 = doubleValue;
         }

         for (; doubleValue3 != 0.0 && this.getCollisionBoxes(box.offset(0.0, -1.0, doubleValue3)).isEmpty(); doubleValue6 = doubleValue3) {
            if (doubleValue3 < doubleValue7 && doubleValue3 >= -doubleValue7) {
               doubleValue3 = 0.0;
            } else if (doubleValue3 > 0.0) {
               doubleValue3 -= doubleValue7;
            } else {
               doubleValue3 += doubleValue7;
            }
         }

         for (; doubleValue != 0.0 && doubleValue3 != 0.0 && this.getCollisionBoxes(box.offset(doubleValue, -1.0, doubleValue3)).isEmpty(); doubleValue6 = doubleValue3) {
            if (doubleValue < doubleValue7 && doubleValue >= -doubleValue7) {
               doubleValue = 0.0;
            } else if (doubleValue > 0.0) {
               doubleValue -= doubleValue7;
            } else {
               doubleValue += doubleValue7;
            }

            doubleValue4 = doubleValue;
            if (doubleValue3 < doubleValue7 && doubleValue3 >= -doubleValue7) {
               doubleValue3 = 0.0;
            } else if (doubleValue3 > 0.0) {
               doubleValue3 -= doubleValue7;
            } else {
               doubleValue3 += doubleValue7;
            }
         }
      }

      List list = this.getCollisionBoxes(box.addCoord(doubleValue, doubleValue2, doubleValue3));
      AxisAlignedBB box2 = box;

      for (AxisAlignedBB box3 : (Iterable<AxisAlignedBB>)list) {
         doubleValue2 = box3.calculateYOffset(box, doubleValue2);
      }

      box = box.offset(0.0, doubleValue2, 0.0);
      boolean flag2 = this.onGround || doubleValue5 != doubleValue2 && doubleValue5 < 0.0;

      for (AxisAlignedBB box4 : (Iterable<AxisAlignedBB>)list) {
         doubleValue = box4.calculateXOffset(box, doubleValue);
      }

      box = box.offset(doubleValue, 0.0, 0.0);

      for (AxisAlignedBB box5 : (Iterable<AxisAlignedBB>)list) {
         doubleValue3 = box5.calculateZOffset(box, doubleValue3);
      }

      box = box.offset(0.0, 0.0, doubleValue3);
      if (this.stepHeight > 0.0F && flag2 && (doubleValue4 != doubleValue || doubleValue6 != doubleValue3)) {
         double doubleValue8 = doubleValue;
         double doubleValue9 = doubleValue2;
         double doubleValue10 = doubleValue3;
         AxisAlignedBB box6 = box;
         box = box2;
         doubleValue2 = this.stepHeight;
         List list2 = this.getCollisionBoxes(box.addCoord(doubleValue4, doubleValue2, doubleValue6));
         AxisAlignedBB box7 = box;
         AxisAlignedBB box8 = box7.addCoord(doubleValue4, 0.0, doubleValue6);
         double doubleValue11 = doubleValue2;

         for (AxisAlignedBB box9 : (Iterable<AxisAlignedBB>)list2) {
            doubleValue11 = box9.calculateYOffset(box8, doubleValue11);
         }

         box7 = box7.offset(0.0, doubleValue11, 0.0);
         double doubleValue12 = doubleValue4;

         for (AxisAlignedBB box10 : (Iterable<AxisAlignedBB>)list2) {
            doubleValue12 = box10.calculateXOffset(box7, doubleValue12);
         }

         box7 = box7.offset(doubleValue12, 0.0, 0.0);
         double doubleValue13 = doubleValue6;

         for (AxisAlignedBB box11 : (Iterable<AxisAlignedBB>)list2) {
            doubleValue13 = box11.calculateZOffset(box7, doubleValue13);
         }

         box7 = box7.offset(0.0, 0.0, doubleValue13);
         AxisAlignedBB box12 = box;
         double doubleValue14 = doubleValue2;

         for (AxisAlignedBB box13 : (Iterable<AxisAlignedBB>)list2) {
            doubleValue14 = box13.calculateYOffset(box12, doubleValue14);
         }

         box12 = box12.offset(0.0, doubleValue14, 0.0);
         double doubleValue15 = doubleValue4;

         for (AxisAlignedBB box14 : (Iterable<AxisAlignedBB>)list2) {
            doubleValue15 = box14.calculateXOffset(box12, doubleValue15);
         }

         box12 = box12.offset(doubleValue15, 0.0, 0.0);
         double doubleValue16 = doubleValue6;

         for (AxisAlignedBB box15 : (Iterable<AxisAlignedBB>)list2) {
            doubleValue16 = box15.calculateZOffset(box12, doubleValue16);
         }

         box12 = box12.offset(0.0, 0.0, doubleValue16);
         double doubleValue17 = doubleValue12 * doubleValue12 + doubleValue13 * doubleValue13;
         double doubleValue18 = doubleValue15 * doubleValue15 + doubleValue16 * doubleValue16;
         if (doubleValue17 > doubleValue18) {
            doubleValue = doubleValue12;
            doubleValue3 = doubleValue13;
            doubleValue2 = -doubleValue11;
            box = box7;
         } else {
            doubleValue = doubleValue15;
            doubleValue3 = doubleValue16;
            doubleValue2 = -doubleValue14;
            box = box12;
         }

         for (AxisAlignedBB box16 : (Iterable<AxisAlignedBB>)list2) {
            doubleValue2 = box16.calculateYOffset(box, doubleValue2);
         }

         box = box.offset(0.0, doubleValue2, 0.0);
         if (doubleValue8 * doubleValue8 + doubleValue10 * doubleValue10 >= doubleValue * doubleValue + doubleValue3 * doubleValue3) {
            doubleValue = doubleValue8;
            doubleValue2 = doubleValue9;
            doubleValue3 = doubleValue10;
            box = box6;
         }
      }

      this.collidedHorizontally = doubleValue4 != doubleValue || doubleValue6 != doubleValue3;
      this.collidedVertically = doubleValue5 != doubleValue2;
      this.onGround = this.collidedVertically && this.motionY < 0.0;
      if (doubleValue4 != doubleValue) {
         this.motionX = 0.0;
      }

      if (doubleValue5 != doubleValue2) {
         this.motionY = 0.0;
      }

      if (doubleValue6 != doubleValue3) {
         this.motionZ = 0.0;
      }

      this.posX = (box.minX + box.maxX) / 2.0;
      this.posY = box.minY;
      this.posZ = (box.minZ + box.maxZ) / 2.0;
   }

   private void jump() {
      float floatValue = 0.42F;
      if (this.sprinting) {
         float floatValue2 = this.yaw * MathUtil.DEG_TO_RAD;
         float floatValue3 = -MathHelper.eS(floatValue2) * 0.2F;
         float floatValue4 = MathHelper.cos(floatValue2) * 0.2F;
         this.motionX += floatValue3;
         this.motionZ += floatValue4;
      }

      this.motionY = 0.42F;
   }

   private List<AxisAlignedBB> getCollisionBoxes(AxisAlignedBB box) {
      return minecraft.theWorld.getCollisionBoxes(box);
   }

   private boolean isInWater() {
      AxisAlignedBB box = this.getBoundingBox();
      return minecraft.theWorld.isMaterialInBB(box.expand(-0.1F, -0.4F, -0.1F), Material.water);
   }

   private boolean isInLava() {
      AxisAlignedBB box = this.getBoundingBox();
      return minecraft.theWorld.isMaterialInBB(box.expand(-0.1F, -0.4F, -0.1F), Material.lava);
   }

   private boolean isOnLadder() {
      BlockPos pos = new BlockPos(MathHelper.floor_double(this.posX), MathHelper.floor_double(this.posY), MathHelper.floor_double(this.posZ));
      Block block = minecraft.theWorld.getBlockState(pos).getBlock();
      return block == Blocks.ladder || block == Blocks.vine;
   }

   private boolean isInWeb() {
      return false;
   }

   public Vec3 predictPosition(int value) {
      for (int value2 = 0; value2 < value; value2++) {
         this.tick();
      }

      return new Vec3(this.posX, this.posY, this.posZ);
   }

   public Vec3 getPositionAt(int value) {
      for (int value2 = this.positions.size(); value2 <= value + 1; value2++) {
         this.tick();
      }

      return this.positions.get(value);
   }

   public AxisAlignedBB getBoundingBox() {
      return new AxisAlignedBB(
         this.posX - this.width / 2.0F,
         this.posY,
         this.posZ - this.width / 2.0F,
         this.posX + this.width / 2.0F,
         this.posY + this.height,
         this.posZ + this.width / 2.0F
      );
   }

   @Generated
   public ArrayList<Vec3> getPositions() {
      return this.positions;
   }

   @Generated
   public EntityLivingBase getEntity() {
      return this.entity;
   }

   @Generated
   public float getYaw() {
      return this.yaw;
   }

   @Generated
   public float getPitch() {
      return this.pitch;
   }

   @Generated
   public double getPosX() {
      return this.posX;
   }

   @Generated
   public double getPosY() {
      return this.posY;
   }

   @Generated
   public double getPosZ() {
      return this.posZ;
   }

   @Generated
   public double getMotionX() {
      return this.motionX;
   }

   @Generated
   public double getMotionY() {
      return this.motionY;
   }

   @Generated
   public double getMotionZ() {
      return this.motionZ;
   }

   @Generated
   public float width() {
      return this.width;
   }

   @Generated
   public float height() {
      return this.height;
   }

   @Generated
   public float getStepHeight() {
      return this.stepHeight;
   }

   @Generated
   public float getJumpMovementFactor() {
      return this.jumpMovementFactor;
   }

   @Generated
   public float getForward() {
      return this.forward;
   }

   @Generated
   public float getStrafe() {
      return this.strafe;
   }

   @Generated
   public boolean isCollidedVertically() {
      return this.collidedVertically;
   }

   @Generated
   public boolean isCollidedHorizontally() {
      return this.collidedHorizontally;
   }

   @Generated
   public boolean isOnGround() {
      return this.onGround;
   }

   @Generated
   public boolean isSprinting() {
      return this.sprinting;
   }

   @Generated
   public boolean isSneaking() {
      return this.sneaking;
   }

   @Generated
   public boolean isJumping() {
      return this.jumping;
   }
}
