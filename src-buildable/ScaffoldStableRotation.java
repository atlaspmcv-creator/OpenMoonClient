import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;

/** Raycast2's cached-yaw, ordered ray search and bounded turn, adapted to 1.8.9 and Moon's API. */
final class ScaffoldStableRotation {
   private static final Minecraft mc = Minecraft.getMinecraft();
   private static final float[] YAW_OFFSETS = offsets(180);
   private static final float[] PITCH_OFFSETS = offsets(90);
   private boolean initialized;
   private float cachedYaw;
   private float cachedPitch;
   private float yaw;
   private float pitch;
   private boolean found;
   private boolean ready;

   private static float[] offsets(int limit) {
      float[] result = new float[1 + 40 + (limit - 20)];
      int index = 1;
      for (int angle = 1; angle <= limit; angle += angle < 20 ? 1 : 2) {
         if (index + 1 < result.length) {
            result[index++] = -angle;
            result[index++] = angle;
         }
      }
      return result;
   }

   void reset() {
      this.initialized = false;
      this.found = false;
      this.ready = false;
   }

   void initialize(float previousYaw, float movementYaw) {
      if (this.initialized) {
         return;
      }
      this.yaw = previousYaw;
      this.pitch = 83.0F;
      this.cachedPitch = 83.0F;
      this.cachedYaw = movementYaw - 180.0F;
      this.initialized = true;
   }

   ScaffoldPlacement.Aim find(ScaffoldPlacement.Target target, float previousYaw, float previousPitch) {
      this.found = false;
      this.ready = false;
      if (target == null) {
         return null;
      }
      BlockPos position = target.position();
      EnumFacing face = target.face();
      double reach = Math.min(4.5, mc.playerController.getBlockReachDistance());
      Vec3 eyes = mc.thePlayer.getPositionEyes(1.0F);
      IBlockState state = mc.theWorld.getBlockState(position);
      Block block = state.getBlock();
      block.setBlockBoundsBasedOnState(mc.theWorld, position);
      AxisAlignedBB bounds = block.getSelectedBoundingBox(mc.theWorld, position);
      if (bounds == null) {
         bounds = block.getCollisionBoundingBox(mc.theWorld, position, state);
      }
      if (bounds != null) {
         bounds = bounds.expand(1.0E-5, 1.0E-5, 1.0E-5);
      }
      for (float yawOffset : YAW_OFFSETS) {
         float candidateYaw = ScaffoldPlacement.snapToMouseSensitivity(this.cachedYaw + yawOffset, previousYaw);
         for (float pitchOffset : PITCH_OFFSETS) {
            float candidatePitch = MathHelper.clamp_float(ScaffoldPlacement.snapToMouseSensitivity(pitchOffset, previousPitch), -90.0F, 90.0F);
            if (bounds != null
               && !bounds.isVecInside(eyes)
               && ScaffoldPlacement.intersectBoundsFrom(bounds, eyes, candidateYaw, candidatePitch, reach) == null) {
               continue;
            }
            MovingObjectPosition hit = ScaffoldPlacement.traceBlocksFrom(eyes, candidateYaw, candidatePitch, reach);
            if (hit == null
               || hit.typeOfHit != MovingObjectPosition.MovingObjectType.BLOCK
               || !position.equals(hit.getBlockPos())
               || hit.sideHit != face) {
               continue;
            }
            this.cachedYaw = candidateYaw;
            this.cachedPitch = candidatePitch;
            this.found = true;
            return new ScaffoldPlacement.Aim(this.cachedYaw, this.cachedPitch, hit.hitVec);
         }
      }
      return null;
   }

   float[] turn(float previousYaw, float previousPitch, float speed) {
      if (this.found) {
         float step = speed * 20.0F - (float)Math.random();
         this.yaw += MathHelper.clamp_float(MathHelper.wrapAngleTo180_float(this.cachedYaw - this.yaw), -step, step);
         this.yaw = mc.thePlayer.rotationYaw + MathHelper.wrapAngleTo180_float(this.yaw - mc.thePlayer.rotationYaw);
         this.pitch += MathHelper.clamp_float(MathHelper.wrapAngleTo180_float(this.cachedPitch - this.pitch), -step, step);
      }
      this.yaw = ScaffoldPlacement.snapToMouseSensitivity(this.yaw, previousYaw);
      this.pitch = MathHelper.clamp_float(ScaffoldPlacement.snapToMouseSensitivity(this.pitch, previousPitch), -90.0F, 90.0F);
      this.ready = this.found
         && Math.abs(MathHelper.wrapAngleTo180_float(this.yaw - this.cachedYaw)) <= 0.1F
         && Math.abs(this.pitch - this.cachedPitch) <= 0.1F;
      return new float[]{this.yaw, this.pitch};
   }

   boolean ready() {
      return this.ready;
   }
}
