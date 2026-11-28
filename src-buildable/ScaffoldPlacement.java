import net.minecraft.client.Minecraft;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;

/**
 * The shared Scaffold face sampler, sensitivity snapping, turn smoothing and controller placement.
 * Ported from Adapt's ScaffoldPlacement; all rotation helpers Adapt takes from RotationUtils live here.
 */
public final class ScaffoldPlacement {
   private static final Minecraft mc = Minecraft.getMinecraft();
   private static final double[] SAMPLES = {
      .03125, .09375, .15625, .21875, .28125, .34375, .40625, .46875,
      .53125, .59375, .65625, .71875, .78125, .84375, .90625, .96875
   };

   private ScaffoldPlacement() {
   }

   public static final class Aim {
      public final float yaw;
      public final float pitch;
      public final Vec3 hit;

      Aim(float yaw, float pitch, Vec3 hit) {
         this.yaw = yaw;
         this.pitch = pitch;
         this.hit = hit;
      }
   }

   public static final class Target {
      private final BlockPos position;
      private final EnumFacing face;

      public Target(BlockPos position, EnumFacing face) {
         this.position = position;
         this.face = face;
      }

      public BlockPos position() {
         return this.position;
      }

      public EnumFacing face() {
         return this.face;
      }
   }

   static float partial() {
      return 1.0F;
   }

   public static MovingObjectPosition trace(BlockPos position, EnumFacing face, float yaw, float pitch) {
      return traceAt(position, face, yaw, pitch, partial());
   }

   static MovingObjectPosition traceAt(BlockPos position, EnumFacing face, float yaw, float pitch, float partial) {
      MovingObjectPosition hit = traceBlocks(yaw, pitch, (float)mc.playerController.getBlockReachDistance(), partial);
      return hit != null
            && hit.typeOfHit == MovingObjectPosition.MovingObjectType.BLOCK
            && position.equals(hit.getBlockPos())
            && hit.sideHit == face
         ? hit
         : null;
   }

   public static MovingObjectPosition traceBlocks(float yaw, float pitch, float reach) {
      return traceBlocks(yaw, pitch, reach, 1.0F);
   }

   public static MovingObjectPosition traceBlocks(float yaw, float pitch, float reach, float partial) {
      if (mc.thePlayer == null || mc.theWorld == null) {
         return null;
      }
      Vec3 eyes = mc.thePlayer.getPositionEyes(partial);
      return traceBlocksFrom(eyes, yaw, pitch, reach);
   }

   public static MovingObjectPosition traceBlocksFrom(Vec3 eyes, float yaw, float pitch, double reach) {
      Vec3 look = look(yaw, pitch);
      Vec3 end = eyes.addVector(look.xCoord * reach, look.yCoord * reach, look.zCoord * reach);
      return mc.theWorld.rayTraceBlocks(eyes, end, false);
   }

   /** Counters are disabled; kept so the port keeps Adapt's call structure. */
   public static void countGrim(BlockPos position, EnumFacing face, float lastYaw, float lastPitch, float yaw, float pitch) {
   }

   public static void checkPending() {
   }

   public static Vec3 look(float yaw, float pitch) {
      float c = MathHelper.cos(-yaw * 0.017453292F - (float)Math.PI);
      float s = MathHelper.eS(-yaw * 0.017453292F - (float)Math.PI);
      float cp = -MathHelper.cos(-pitch * 0.017453292F);
      float sp = MathHelper.eS(-pitch * 0.017453292F);
      return new Vec3(s * cp, sp, c * cp);
   }

   /** The ray against the block's full box only, the way Grim tests it; face null takes any face. */
   public static boolean hitsBox(BlockPos position, EnumFacing face, Vec3 eyes, float yaw, float pitch, double reach) {
      Vec3 l = look(yaw, pitch);
      Vec3 end = eyes.addVector(l.xCoord * reach, l.yCoord * reach, l.zCoord * reach);
      MovingObjectPosition m = new AxisAlignedBB(position, position.add(1, 1, 1)).calculateIntercept(eyes, end);
      return m != null && (face == null || m.sideHit == face);
   }

   public static Vec3 movedEyes(Vec3 eyes) {
      return mc.thePlayer == null ? eyes : eyes.addVector(mc.thePlayer.motionX, mc.thePlayer.motionY, mc.thePlayer.motionZ);
   }

   public static boolean click(BlockPos position, EnumFacing face, float yaw, float pitch) {
      if (!ScaffoldBlockUtil.isHoldingPlaceableBlock()) {
         return false;
      }
      MovingObjectPosition hit = trace(position, face, yaw, pitch);
      if (hit == null) {
         return false;
      }
      return mc.playerController.onPlayerRightClick(
         mc.thePlayer, mc.theWorld, mc.thePlayer.inventory.getCurrentItem(), position, face, hit.hitVec
      );
   }

   public static Aim aim(BlockPos position, EnumFacing face, float previousYaw, float previousPitch, float preferredYaw, float preferredPitch) {
      return aim(position, face, previousYaw, previousPitch, preferredYaw, preferredPitch, 1.0);
   }

   public static Aim aim(BlockPos position, EnumFacing face, float previousYaw, float previousPitch, float preferredYaw, float preferredPitch, double height) {
      return aim(position, face, previousYaw, previousPitch, preferredYaw, preferredPitch, height, mc.playerController.getBlockReachDistance());
   }

   public static Aim aim(
      BlockPos position,
      EnumFacing face,
      float previousYaw,
      float previousPitch,
      float preferredYaw,
      float preferredPitch,
      double height,
      double reach
   ) {
      float reuseYaw = snapToMouseSensitivity(preferredYaw, previousYaw);
      float reusePitch = MathHelper.clamp_float(snapToMouseSensitivity(preferredPitch, previousPitch), -90.0F, 90.0F);
      Vec3 eyes = mc.thePlayer.getPositionEyes(partial());
      MovingObjectPosition reuse = trace(position, face, reuseYaw, reusePitch);
      if (reuse != null && eyes.distanceTo(reuse.hitVec) <= reach) {
         return new Aim(reuseYaw, reusePitch, reuse.hitVec);
      }
      double[] xs = SAMPLES;
      double[] ys = SAMPLES;
      double[] zs = SAMPLES;
      switch (face) {
         case NORTH:
            zs = new double[]{0.0};
            break;
         case SOUTH:
            zs = new double[]{1.0};
            break;
         case EAST:
            xs = new double[]{1.0};
            break;
         case WEST:
            xs = new double[]{0.0};
            break;
         case DOWN:
            ys = new double[]{0.0};
            break;
         case UP:
            ys = new double[]{1.0};
            break;
         default:
            break;
      }
      Aim best = null;
      float cost = Float.MAX_VALUE;
      for (double x : xs) {
         for (double y : ys) {
            for (double z : zs) {
               float[] angle = rotationsFromDelta(
                  position.getX() + x - eyes.xCoord,
                  position.getY() + y * height - eyes.yCoord,
                  position.getZ() + z - eyes.zCoord
               );
               angle[0] = snapToMouseSensitivity(angle[0], previousYaw);
               angle[1] = MathHelper.clamp_float(snapToMouseSensitivity(angle[1], previousPitch), -90.0F, 90.0F);
               MovingObjectPosition hit = trace(position, face, angle[0], angle[1]);
               if (hit == null || eyes.distanceTo(hit.hitVec) > reach) {
                  continue;
               }
               float candidate = Math.abs(MathHelper.wrapAngleTo180_float(angle[0] - preferredYaw)) + Math.abs(angle[1] - preferredPitch);
               if (best == null || candidate < cost) {
                  best = new Aim(angle[0], angle[1], hit.hitVec);
                  cost = candidate;
               }
            }
         }
      }
      return best;
   }

   public static float[] smooth(
      float targetYaw, float targetPitch, float previousYaw, float previousPitch, float yawDifference, int percent, float maxYawChange
   ) {
      float yaw = targetYaw;
      float pitch = targetPitch;
      float smoothing = percent / 100.0F;
      float fraction = Math.max(0.45F, Math.min(1.0F, (1.0F - smoothing * 0.55F) * randomFloat(0.92F, 1.08F)));
      float pitchDifference = targetPitch - previousPitch;
      if (Math.abs(yawDifference) > 4.0F + smoothing * 10.0F) {
         float step = Math.min(
            Math.abs(yawDifference), Math.abs(yawDifference) * fraction + 10.0F + (1.0F - smoothing) * 10.0F
         );
         yaw = snapToMouseSensitivity(previousYaw + clampAngleChange(Math.signum(yawDifference) * step, maxYawChange), previousYaw);
      }
      if (Math.abs(pitchDifference) > 3.0F + smoothing * 5.0F) {
         float step = Math.min(Math.abs(pitchDifference), Math.abs(pitchDifference) * fraction + 5.0F + (1.0F - smoothing) * 5.0F);
         pitch = snapToMouseSensitivity(previousPitch + Math.signum(pitchDifference) * step, previousPitch);
      }
      return new float[]{yaw, pitch};
   }

   public static float[] rotationsFromDelta(double dx, double dy, double dz) {
      float yaw = (float)(Math.atan2(dz, dx) * 180.0 / Math.PI) - 90.0F;
      float horizontal = (float)Math.sqrt(dx * dx + dz * dz);
      float pitch = (float)(-(Math.atan2(dy, horizontal) * 180.0 / Math.PI));
      return new float[]{yaw, pitch};
   }

   public static float clampAngleChange(float change, float max) {
      if (change > max) {
         return max;
      }
      return change < -max ? -max : change;
   }

   public static float snapToMouseSensitivity(float angle, float previous) {
      float sensitivity = mc.gameSettings.mouseSensitivity * 0.6F + 0.2F;
      float gcd = sensitivity * sensitivity * sensitivity * 8.0F * 0.15F;
      if (gcd < 1.0E-6F) {
         return angle;
      }
      float delta = MathHelper.wrapAngleTo180_float(angle - previous);
      return previous + Math.round(delta / gcd) * gcd;
   }

   public static MovingObjectPosition intersectBoundsFrom(AxisAlignedBB bounds, Vec3 eyes, float yaw, float pitch, double reach) {
      Vec3 look = look(yaw, pitch);
      Vec3 end = eyes.addVector(look.xCoord * reach, look.yCoord * reach, look.zCoord * reach);
      return bounds.calculateIntercept(eyes, end);
   }

   public static float randomFloat(float min, float max) {
      return min + (float)Math.random() * (max - min);
   }

   public static double randomDouble(double min, double max) {
      return min + Math.random() * (max - min);
   }
}
