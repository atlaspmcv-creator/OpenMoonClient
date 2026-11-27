import java.util.ArrayList;
import java.util.List;
import lombok.Generated;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.util.Vec3;

public class PredictedEntity {
   private static final Minecraft minecraft = Minecraft.getMinecraft();
   private final ArrayList<Vec3> trackedPositions = new ArrayList<>();
   private static final float airDrag = 0.02F;
   private static final float liquidDrag = 0.1F;
   private final EntityLivingBase entity;
   private float yaw;
   private float pitch;
   private float posX;
   private float posY;
   private float posZ;
   private float velX;
   private float velY;
   private float velZ;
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

   public PredictedEntity(EntityLivingBase entity2) {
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

      float[] floatValueArray = MovementInputUtils.getBestMotion(this.yaw * MathUtil.DEG_TO_RAD, this.velX, this.velZ, 0.754F, floatValue);
      float floatValue2 = MathUtil.magnitude(floatValueArray);
      this.forward = floatValue * floatValueArray[0] / floatValue2;
      this.strafe = floatValue * floatValueArray[1] / floatValue2;
      this.onGround = this.posY % 0.015625 == 0.0;
   }

   public PredictedEntity(EntityLivingBase entity2, float floatValue, float floatValue2) {
      this.entity = entity2;
      this.posX = (float)entity2.posX;
      this.posY = (float)entity2.getEntityBoundingBox().minY;
      this.posZ = (float)entity2.posZ;
      this.velX = (float)(entity2.posX - entity2.lastTickPosX);
      this.velY = (float)(entity2.posY - entity2.lastTickPosY);
      this.velZ = (float)(entity2.posZ - entity2.lastTickPosZ);
      this.width = entity2.width;
      this.height = entity2.height;
      this.yaw = entity2.rotationYaw;
      this.sprinting = entity2.isSprinting();
      this.sneaking = entity2.isSneaking();
      this.forward = floatValue;
      this.strafe = floatValue2;
      if (this.forward < 0.0F) {
         this.sprinting = false;
      }

      this.stepHeight = 0.6F;
   }

   public void tick() {
      this.trackedPositions.add(new Vec3(this.posX, this.posY, this.posZ));
      if (this.sprinting && this.collidedHorizontally) {
         this.sprinting = false;
      }

      if (!this.sprinting && !this.collidedHorizontally && this.forward > 0.0F) {
         this.sprinting = true;
      }

      this.applyFriction();
   }

   private void applyFriction() {
      if (Math.abs(this.velX) < 0.005F) {
         this.velX = 0.0F;
      }

      if (Math.abs(this.velY) < 0.005F) {
         this.velY = 0.0F;
      }

      if (Math.abs(this.velZ) < 0.005F) {
         this.velZ = 0.0F;
      }

      this.jumpMovementFactor = 0.02F;
      if (this.sprinting) {
         this.jumpMovementFactor += 0.006F;
      }

      float floatValue = this.strafe * 0.98F;
      float floatValue2 = this.forward * 0.98F;
      if (this.sneaking) {
         floatValue2 *= 0.2F;
         floatValue *= 0.2F;
      }

      this.y(floatValue, floatValue2);
   }

   private void accelerate(float floatValue, float floatValue2, float floatValue3) {
      float floatValue4 = floatValue * floatValue + floatValue2 * floatValue2;
      if (floatValue4 >= 1.0E-4F) {
         floatValue4 = Math.max(1.0F, MathHelper.sqrt_float(floatValue4));
         floatValue4 = floatValue3 / floatValue4;
         floatValue *= floatValue4;
         floatValue2 *= floatValue4;
         float floatValue5 = MathHelper.eS(this.yaw * MathUtil.DEG_TO_RAD);
         float floatValue6 = MathHelper.cos(this.yaw * MathUtil.DEG_TO_RAD);
         this.velX += floatValue * floatValue6 - floatValue2 * floatValue5;
         this.velZ += floatValue2 * floatValue6 + floatValue * floatValue5;
      }
   }

   private void move(double doubleValue, double doubleValue2, double doubleValue3) {
      AxisAlignedBB box = this.getBoundingBox();
      double doubleValue4 = doubleValue;
      double doubleValue5 = doubleValue2;
      double doubleValue6 = doubleValue3;
      boolean flag = this.onGround && this.sneaking;
      if (flag) {
         double doubleValue7 = 0.05;

         while (doubleValue != 0.0 && collectCollisionBoxes(box.offset(doubleValue, -1.0, 0.0)).isEmpty()) {
            if (doubleValue < doubleValue7 && doubleValue >= -doubleValue7) {
               doubleValue = 0.0;
            } else if (doubleValue > 0.0) {
               doubleValue -= doubleValue7;
            } else {
               doubleValue += doubleValue7;
            }

            doubleValue4 = doubleValue;
         }

         for (; doubleValue3 != 0.0 && collectCollisionBoxes(box.offset(0.0, -1.0, doubleValue3)).isEmpty(); doubleValue6 = doubleValue3) {
            if (doubleValue3 < doubleValue7 && doubleValue3 >= -doubleValue7) {
               doubleValue3 = 0.0;
            } else if (doubleValue3 > 0.0) {
               doubleValue3 -= doubleValue7;
            } else {
               doubleValue3 += doubleValue7;
            }
         }

         for (; doubleValue != 0.0 && doubleValue3 != 0.0 && collectCollisionBoxes(box.offset(doubleValue, -1.0, doubleValue3)).isEmpty(); doubleValue6 = doubleValue3) {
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

      List list = collectCollisionBoxes(box.addCoord(doubleValue, doubleValue2, doubleValue3));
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
         List list2 = collectCollisionBoxes(box.addCoord(doubleValue4, doubleValue2, doubleValue6));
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
      this.onGround = this.collidedVertically && this.velY < 0.0;
      if (doubleValue4 != doubleValue) {
         this.velX = 0.0F;
      }

      if (doubleValue5 != doubleValue2) {
         this.velY = 0.0F;
      }

      if (doubleValue6 != doubleValue3) {
         this.velZ = 0.0F;
      }

      this.posX = (float)(box.minX + box.maxX) / 2.0F;
      this.posY = (float)box.minY;
      this.posZ = (float)(box.minZ + box.maxZ) / 2.0F;
   }

   private void y(float floatValue, float floatValue2) {
      if (this.isInWater() && !this.isInWeb()) {
         this.accelerate(floatValue, floatValue2, 0.02F);
         this.move(this.velX, this.velY, this.velZ);
         this.velX *= 0.8F;
         this.velZ *= 0.8F;
         this.velY = (this.velY - 0.02F) * 0.8F;
      } else if (this.isInLava() && !this.isInWeb()) {
         this.accelerate(floatValue, floatValue2, 0.02F);
         this.move(this.velX, this.velY, this.velZ);
         this.velX *= 0.5F;
         this.velZ *= 0.5F;
         this.velY = (this.velY - 0.02F) * 0.5F;
      } else {
         float floatValue3 = 0.91F;
         if (this.onGround) {
            BlockPos pos = new BlockPos(MathHelper.floor_double(this.posX), MathHelper.floor_double(this.posY - 1.0F), MathHelper.floor_double(this.posZ));
            IBlockState state = minecraft.theWorld.getBlockState(pos);
            floatValue3 *= state.getBlock().slipperiness;
         }

         float floatValue4 = (float)this.entity.getEntityAttribute(SharedMonsterAttributes.movementSpeed).getAttributeValue();
         float floatValue5 = this.onGround ? floatValue4 * 0.16277136F / (floatValue3 * floatValue3 * floatValue3) : this.jumpMovementFactor;
         this.accelerate(floatValue, floatValue2, floatValue5);
         if (this.isOnLadder()) {
            float floatValue6 = 0.15F;
            this.velX = MathHelper.clamp_float(this.velX, -0.15F, 0.15F);
            this.velZ = MathHelper.clamp_float(this.velZ, -0.15F, 0.15F);
            if (this.sneaking) {
               this.velY = 0.0F;
            } else if (this.velY < -0.15F) {
               this.velY = 0.15F;
            }
         }

         this.move(this.velX, this.velY, this.velZ);
         if (this.isOnLadder() && this.collidedHorizontally) {
            this.velY = 0.2F;
         }

         this.velY = (this.velY - 0.08F) * 0.98F;
         this.velX *= floatValue3;
         this.velZ *= floatValue3;
      }
   }

   private void jump() {
      float floatValue = 0.42F;
      if (this.sprinting) {
         float floatValue2 = this.yaw * MathUtil.DEG_TO_RAD;
         float floatValue3 = -MathHelper.eS(floatValue2) * 0.2F;
         float floatValue4 = MathHelper.cos(floatValue2) * 0.2F;
         this.velX += floatValue3;
         this.velZ += floatValue4;
      }

      this.velY = 0.42F;
   }

   private static List<AxisAlignedBB> collectCollisionBoxes(AxisAlignedBB box) {
      ArrayList list = new ArrayList();
      int value = MathHelper.floor_double(box.minX);
      int value2 = MathHelper.floor_double(box.minY);
      int value3 = MathHelper.floor_double(box.minZ);
      int value4 = MathHelper.floor_double(box.maxX + 1.0);
      int value5 = MathHelper.floor_double(box.maxY + 1.0);
      int value6 = MathHelper.floor_double(box.maxZ + 1.0);
      BlockPosM blockPosM = new BlockPosM(0, 0, 0);

      for (int value7 = value; value7 < value4; value7++) {
         for (int value8 = value3; value8 < value6; value8++) {
            for (int value9 = value2 - 1; value9 < value5; value9++) {
               blockPosM.set(value7, value9, value8);
               IBlockState state = minecraft.theWorld.getBlockState(blockPosM);
               state.getBlock().addCollisionBoxesToList(minecraft.theWorld, blockPosM, state, box, list, minecraft.thePlayer);
            }
         }
      }

      return list;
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
      BlockPos pos = new BlockPos(MathHelper.floor_float(this.posX), MathHelper.floor_float(this.posY), MathHelper.floor_float(this.posZ));
      Block block = minecraft.theWorld.getBlockState(pos).getBlock();
      return block == Blocks.ladder || block == Blocks.vine;
   }

   private boolean isInWeb() {
      return false;
   }

   public Vec3 getTrackedPosition(int value) {
      for (int value2 = this.getTrackedPositions().size(); value2 <= value + 1; value2++) {
         this.tick();
      }

      return this.trackedPositions.get(value);
   }

   private AxisAlignedBB getBoundingBox() {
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
   public ArrayList<Vec3> getTrackedPositions() {
      return this.trackedPositions;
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
   public float getPosX() {
      return this.posX;
   }

   @Generated
   public float getPosY() {
      return this.posY;
   }

   @Generated
   public float getPosZ() {
      return this.posZ;
   }

   @Generated
   public float getVelX() {
      return this.velX;
   }

   @Generated
   public float getVelY() {
      return this.velY;
   }

   @Generated
   public float getVelZ() {
      return this.velZ;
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

   @Generated
   public PredictedEntity setYaw(float floatValue) {
      this.yaw = floatValue;
      return this;
   }

   @Generated
   public PredictedEntity setPitch(float floatValue) {
      this.pitch = floatValue;
      return this;
   }

   @Generated
   public PredictedEntity setPosX(float floatValue) {
      this.posX = floatValue;
      return this;
   }

   @Generated
   public PredictedEntity setPosY(float floatValue) {
      this.posY = floatValue;
      return this;
   }

   @Generated
   public PredictedEntity setPosZ(float floatValue) {
      this.posZ = floatValue;
      return this;
   }

   @Generated
   public PredictedEntity setVelX(float floatValue) {
      this.velX = floatValue;
      return this;
   }

   @Generated
   public PredictedEntity setVelY(float floatValue) {
      this.velY = floatValue;
      return this;
   }

   @Generated
   public PredictedEntity setVelZ(float floatValue) {
      this.velZ = floatValue;
      return this;
   }

   @Generated
   public PredictedEntity setWidth(float floatValue) {
      this.width = floatValue;
      return this;
   }

   @Generated
   public PredictedEntity setHeight(float floatValue) {
      this.height = floatValue;
      return this;
   }

   @Generated
   public PredictedEntity setJumpMovementFactor(float floatValue) {
      this.jumpMovementFactor = floatValue;
      return this;
   }

   @Generated
   public PredictedEntity setForward(float floatValue) {
      this.forward = floatValue;
      return this;
   }

   @Generated
   public PredictedEntity setStrafe(float floatValue) {
      this.strafe = floatValue;
      return this;
   }

   @Generated
   public PredictedEntity setCollidedVertically(boolean flag) {
      this.collidedVertically = flag;
      return this;
   }

   @Generated
   public PredictedEntity setCollidedHorizontally(boolean flag) {
      this.collidedHorizontally = flag;
      return this;
   }

   @Generated
   public PredictedEntity setOnGround(boolean flag) {
      this.onGround = flag;
      return this;
   }

   @Generated
   public PredictedEntity setSprinting(boolean flag) {
      this.sprinting = flag;
      return this;
   }

   @Generated
   public PredictedEntity setSneaking(boolean flag) {
      this.sneaking = flag;
      return this;
   }

   @Generated
   public PredictedEntity setJumping(boolean flag) {
      this.jumping = flag;
      return this;
   }

   @Generated
   @Override
   public boolean equals(Object object) {
      if (object == this) {
         return true;
      } else if (!(object instanceof PredictedEntity predictedEntity)) {
         return false;
      } else if (!predictedEntity.canEqual(this)) {
         return false;
      } else if (Float.compare(this.getYaw(), predictedEntity.getYaw()) != 0) {
         return false;
      } else if (Float.compare(this.getPitch(), predictedEntity.getPitch()) != 0) {
         return false;
      } else if (Float.compare(this.getPosX(), predictedEntity.getPosX()) != 0) {
         return false;
      } else if (Float.compare(this.getPosY(), predictedEntity.getPosY()) != 0) {
         return false;
      } else if (Float.compare(this.getPosZ(), predictedEntity.getPosZ()) != 0) {
         return false;
      } else if (Float.compare(this.getVelX(), predictedEntity.getVelX()) != 0) {
         return false;
      } else if (Float.compare(this.getVelY(), predictedEntity.getVelY()) != 0) {
         return false;
      } else if (Float.compare(this.getVelZ(), predictedEntity.getVelZ()) != 0) {
         return false;
      } else if (Float.compare(this.width(), predictedEntity.width()) != 0) {
         return false;
      } else if (Float.compare(this.height(), predictedEntity.height()) != 0) {
         return false;
      } else if (Float.compare(this.getStepHeight(), predictedEntity.getStepHeight()) != 0) {
         return false;
      } else if (Float.compare(this.getJumpMovementFactor(), predictedEntity.getJumpMovementFactor()) != 0) {
         return false;
      } else if (Float.compare(this.getForward(), predictedEntity.getForward()) != 0) {
         return false;
      } else if (Float.compare(this.getStrafe(), predictedEntity.getStrafe()) != 0) {
         return false;
      } else if (this.isCollidedVertically() != predictedEntity.isCollidedVertically()) {
         return false;
      } else if (this.isCollidedHorizontally() != predictedEntity.isCollidedHorizontally()) {
         return false;
      } else if (this.isOnGround() != predictedEntity.isOnGround()) {
         return false;
      } else if (this.isSprinting() != predictedEntity.isSprinting()) {
         return false;
      } else if (this.isSneaking() != predictedEntity.isSneaking()) {
         return false;
      } else if (this.isJumping() != predictedEntity.isJumping()) {
         return false;
      } else {
         ArrayList list = this.getTrackedPositions();
         ArrayList list2 = predictedEntity.getTrackedPositions();
         if (list == null ? list2 == null : list.equals(list2)) {
            EntityLivingBase entity2 = this.getEntity();
            EntityLivingBase entity3 = predictedEntity.getEntity();
            return entity2 == null ? entity3 == null : entity2.equals(entity3);
         } else {
            return false;
         }
      }
   }

   @Generated
   protected boolean canEqual(Object object) {
      return object instanceof PredictedEntity;
   }

   @Generated
   @Override
   public int hashCode() {
      byte byteValue = 59;
      int value = 1;
      value = value * 59 + Float.floatToIntBits(this.getYaw());
      value = value * 59 + Float.floatToIntBits(this.getPitch());
      value = value * 59 + Float.floatToIntBits(this.getPosX());
      value = value * 59 + Float.floatToIntBits(this.getPosY());
      value = value * 59 + Float.floatToIntBits(this.getPosZ());
      value = value * 59 + Float.floatToIntBits(this.getVelX());
      value = value * 59 + Float.floatToIntBits(this.getVelY());
      value = value * 59 + Float.floatToIntBits(this.getVelZ());
      value = value * 59 + Float.floatToIntBits(this.width());
      value = value * 59 + Float.floatToIntBits(this.height());
      value = value * 59 + Float.floatToIntBits(this.getStepHeight());
      value = value * 59 + Float.floatToIntBits(this.getJumpMovementFactor());
      value = value * 59 + Float.floatToIntBits(this.getForward());
      value = value * 59 + Float.floatToIntBits(this.getStrafe());
      value = value * 59 + (this.isCollidedVertically() ? 79 : 97);
      value = value * 59 + (this.isCollidedHorizontally() ? 79 : 97);
      value = value * 59 + (this.isOnGround() ? 79 : 97);
      value = value * 59 + (this.isSprinting() ? 79 : 97);
      value = value * 59 + (this.isSneaking() ? 79 : 97);
      value = value * 59 + (this.isJumping() ? 79 : 97);
      ArrayList list = this.getTrackedPositions();
      value = value * 59 + (list == null ? 43 : list.hashCode());
      EntityLivingBase entity2 = this.getEntity();
      return value * 59 + (entity2 == null ? 43 : entity2.hashCode());
   }

   @Generated
   @Override
   public String toString() {
      return "PredictedEntity(trackedPositions="
         + this.getTrackedPositions()
         + ", entity="
         + this.getEntity()
         + ", yaw="
         + this.getYaw()
         + ", pitch="
         + this.getPitch()
         + ", posX="
         + this.getPosX()
         + ", posY="
         + this.getPosY()
         + ", posZ="
         + this.getPosZ()
         + ", velX="
         + this.getVelX()
         + ", velY="
         + this.getVelY()
         + ", velZ="
         + this.getVelZ()
         + ", width="
         + this.width()
         + ", height="
         + this.height()
         + ", stepHeight="
         + this.getStepHeight()
         + ", jumpMovementFactor="
         + this.getJumpMovementFactor()
         + ", forward="
         + this.getForward()
         + ", strafe="
         + this.getStrafe()
         + ", collidedVertically="
         + this.isCollidedVertically()
         + ", collidedHorizontally="
         + this.isCollidedHorizontally()
         + ", onGround="
         + this.isOnGround()
         + ", sprinting="
         + this.isSprinting()
         + ", sneaking="
         + this.isSneaking()
         + ", jumping="
         + this.isJumping()
         + ")";
   }
}
