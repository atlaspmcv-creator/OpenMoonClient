import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;

/**
 * Scaffold's Hypixel rotations the way Adjust does them, ported from Adapt's AdjustScaffoldRotation:
 * a yaw-only linear step model with a mouse-sensitivity snap, a nearest-first 8x8 face grid, stable
 * yaw solving on the ground and the takeoff flick toward the movement direction.
 */
final class ScaffoldAdjustRotation {
   private static final Minecraft mc = Minecraft.getMinecraft();
   private static final double SESSION_OFFSET = Math.random();

   private Float yawOffset;
   private float jitter;
   private boolean rotated = true;
   int groundTicks;
   int placeDelay;

   static final class Result {
      final float yaw;
      final float pitch;
      final Vec3 hit;
      final BlockPos support;
      final EnumFacing face;
      final boolean now;

      Result(float yaw, float pitch, Vec3 hit, BlockPos support, EnumFacing face, boolean now) {
         this.yaw = yaw;
         this.pitch = pitch;
         this.hit = hit;
         this.support = support;
         this.face = face;
         this.now = now;
      }
   }

   void reset() {
      this.yawOffset = null;
      this.jitter = 0.0F;
      this.rotated = true;
      this.groundTicks = 0;
      this.placeDelay = 0;
   }

   void forgetStableYaw() {
      this.yawOffset = null;
   }

   /** This tick's speed. Updates the jitter like Adjust's k(). */
   double speed(boolean onGround, float previousYaw, float targetYaw) {
      if (onGround) {
         this.rotated = false;
      }
      boolean firstTurn = !this.rotated;
      float limit = firstTurn ? 73.0F : 43.0F;
      boolean off = Math.abs(MathHelper.wrapAngleTo180_float(previousYaw - targetYaw)) >= 1.0F;
      if (!firstTurn && off) {
         limit -= this.jitter;
      }
      double speed = limit - ScaffoldPlacement.randomFloat(0.1F, (float)SESSION_OFFSET + 1.0F) + ScaffoldPlacement.randomFloat(0.01F, 0.05F);
      if (this.rotated) {
         if (off) {
            if (this.jitter < 10.0F) {
               this.jitter += ScaffoldPlacement.randomFloat(3.0F, 4.0F);
            }
         } else {
            this.jitter = 0.0F;
         }
      } else {
         this.jitter = 0.0F;
         this.rotated = true;
      }
      return speed;
   }

   /** Adjust's ScaffoldLinearRotationModel plus applyModel's sensitivity snap. speed <= 0 is the Instant model. */
   static float[] step(float fromYaw, float fromPitch, float toYaw, float toPitch, double speed) {
      float dx = MathHelper.wrapAngleTo180_float(toYaw - fromYaw);
      float dy = toPitch - fromPitch;
      float yawStep = dx;
      if (speed > 0.0) {
         double length = Math.sqrt(dx * dx + dy * dy);
         if (length != 0.0) {
            double max = Math.abs(dx / length) * speed;
            yawStep = (float)Math.max(-max, Math.min(max, dx));
         }
      }
      float sensitivity = mc.gameSettings.mouseSensitivity * 0.6F + 0.2F;
      double gcd = (double)sensitivity * sensitivity * sensitivity * 8.0 * 0.15F;
      float yaw = (float)((int)Math.round(yawStep / gcd) * gcd + fromYaw);
      float pitch = (float)((int)Math.round(dy / gcd) * gcd + fromPitch);
      return new float[]{yaw, MathHelper.clamp_float(pitch, -90.0F, 90.0F)};
   }

   /** Adjust's rotateTowardsMovement: the look the telly takeoff turns to. */
   static float[] towardsMovement(float targetPitch) {
      float yaw = mc.thePlayer.rotationYaw;
      boolean back = mc.gameSettings.keyBindBack.isKeyDown();
      if (mc.gameSettings.keyBindForward.isKeyDown() || back) {
         if (back) {
            yaw += 180.0F;
         }
      } else {
         if (mc.gameSettings.keyBindLeft.isKeyDown()) {
            yaw -= 90.0F;
         }
         if (mc.gameSettings.keyBindRight.isKeyDown()) {
            yaw += 90.0F;
         }
      }
      yaw += 0.3F * (ScaffoldPlacement.randomFloat(0.0F, 1.0F) - 0.5F);
      return new float[]{yaw, targetPitch + (ScaffoldPlacement.randomFloat(0.0F, 1.0F) - 0.5F) * 0.03F};
   }

   /** Takeoff speed: instant, or 55-69 a tick when this jump comes within the place delay of landing. */
   double takeoffSpeed() {
      return this.placeDelay >= this.groundTicks ? ScaffoldPlacement.randomFloat(55.133701F, 69.419998F) : 0.0;
   }

   /**
    * Where to look for placing the block at {@code air}. {@code speed} limits this tick's step from the last look;
    * {@code stable} runs the stable-yaw solver first. Null when no point of any face works at all.
    */
   Result find(BlockPos air, float previousYaw, float previousPitch, double speed, boolean stable) {
      if (!stable) {
         this.yawOffset = null;
      } else {
         Result r = this.solve(air, previousYaw, previousPitch, false, speed);
         if (r == null) {
            r = this.solve(air, previousYaw, previousPitch, true, speed);
         }
         if (r != null) {
            return r;
         }
      }
      List<float[]> candidates = new ArrayList<>();
      this.collect(air, candidates);
      if (candidates.isEmpty()) {
         return null;
      }
      Integer[] order = new Integer[candidates.size()];
      for (int i = 0; i < order.length; i++) {
         order[i] = i;
      }
      final List<float[]> c = candidates;
      final float py = previousYaw;
      final float pp = previousPitch;
      java.util.Arrays.sort(order, new Comparator<Integer>() {
         public int compare(Integer a, Integer b) {
            return Double.compare(cost(c.get(a), py, pp), cost(c.get(b), py, pp));
         }
      });
      Result fallback = null;
      for (Integer i : order) {
         float[] rot = candidates.get(i);
         float[] stepped = step(previousYaw, previousPitch, rot[0], rot[1], speed);
         MovingObjectPosition hit = ray(stepped[0], stepped[1], air);
         if (hit != null) {
            return new Result(stepped[0], stepped[1], hit.hitVec, hit.getBlockPos(), hit.sideHit, true);
         }
         if (fallback == null) {
            float[] full = step(previousYaw, previousPitch, rot[0], rot[1], 0.0);
            MovingObjectPosition fullHit = ray(full[0], full[1], air);
            if (fullHit != null) {
               fallback = new Result(full[0], full[1], fullHit.hitVec, fullHit.getBlockPos(), fullHit.sideHit, false);
            }
         }
      }
      return fallback;
   }

   private static double cost(float[] rot, float yaw, float pitch) {
      float dy = Math.abs(MathHelper.wrapAngleTo180_float(yaw - rot[0]));
      float dp = Math.abs(pitch - rot[1]);
      return dp * dp + dy * dy;
   }

   /** findPlacementCandidates + sampleFace: grid rotations on every solid neighbour face of the air block. */
   private void collect(BlockPos air, List<float[]> out) {
      AxisAlignedBB cell = new AxisAlignedBB(air, air.add(1, 1, 1));
      if (!mc.theWorld.getEntitiesWithinAABBExcludingEntity(mc.thePlayer, cell).isEmpty()) {
         return;
      }
      Vec3 eyes = mc.thePlayer.getPositionEyes(1.0F);
      for (EnumFacing facing : EnumFacing.VALUES) {
         BlockPos neighbour = air.offset(facing);
         IBlockState state = mc.theWorld.getBlockState(neighbour);
         Block block = state.getBlock();
         if (replaceable(block, neighbour)) {
            continue;
         }
         AxisAlignedBB box = block.getCollisionBoundingBox(mc.theWorld, neighbour, state);
         if (box == null) {
            box = block.getSelectedBoundingBox(mc.theWorld, neighbour);
         }
         if (box == null) {
            continue;
         }
         sampleFace(eyes, box, facing.getOpposite(), out);
      }
   }

   private static void sampleFace(Vec3 eyes, AxisAlignedBB box, EnumFacing side, List<float[]> out) {
      double minX = box.minX;
      double minY = box.minY;
      double minZ = box.minZ;
      double maxX = box.maxX;
      double maxY = box.maxY;
      double maxZ = box.maxZ;
      double r1 = Math.random() * 0.045 + 0.9;
      double r2 = Math.random() * 0.045 + 0.9;
      double xHi = (maxX - minX) * r1 + minX;
      double xLo = 1.0 - r1 + minX;
      boolean xFixed = false;
      if (side == EnumFacing.EAST) {
         xFixed = true;
         xHi = xLo = maxX;
      }
      if (side == EnumFacing.WEST) {
         xFixed = true;
         xHi = xLo = minX;
      }
      double yHi = (maxY - minY) * r2 + minY;
      double yLo = 1.0 - r2 + minY;
      boolean yFixed = false;
      if (side == EnumFacing.UP) {
         yFixed = true;
         yHi = yLo = maxY;
      }
      if (side == EnumFacing.DOWN) {
         yFixed = true;
         yHi = yLo = minY;
      }
      double zHi = r1 * (maxZ - minZ) + minZ;
      double zLo = 1.0 - r1 + minZ;
      boolean zFixed = false;
      if (side == EnumFacing.SOUTH) {
         zFixed = true;
         zHi = zLo = maxZ;
      }
      if (side == EnumFacing.NORTH) {
         zFixed = true;
         zHi = zLo = minZ;
      }
      int xs = xFixed ? 1 : 8;
      int ys = yFixed ? 1 : 8;
      int zs = zFixed ? 1 : 8;
      double cx = (maxX + minX) / 2.0;
      double cy = (maxY + minY) / 2.0;
      double cz = (maxZ + minZ) / 2.0;
      for (int i = 0; i < xs; i++) {
         double x = xFixed ? xLo : i * (xHi - xLo) / (xs - 1) + xLo;
         for (int j = 0; j < ys; j++) {
            double y = yFixed ? yLo : j * (yHi - yLo) / (ys - 1) + yLo;
            for (int k = 0; k < zs; k++) {
               double z = zFixed ? zLo : (zHi - zLo) * k / (zs - 1) + zLo;
               boolean centre = true;
               if (!xFixed) {
                  centre = Math.abs(x - cx) < 0.2;
               }
               if (!yFixed) {
                  centre &= Math.abs(y - cy) < 0.2;
               }
               if (!zFixed) {
                  centre &= Math.abs(z - cz) < 0.2;
               }
               if (centre) {
                  continue;
               }
               double dx = x - eyes.xCoord;
               double dy = y - eyes.yCoord;
               double dz = z - eyes.zCoord;
               double h = Math.sqrt(dx * dx + dz * dz);
               out.add(new float[]{
                  (float)(Math.atan2(dz, dx) * 180.0 / Math.PI) - 90.0F,
                  (float)(-(Math.atan2(dy, h) * 180.0 / Math.PI))
               });
            }
         }
      }
   }

   /** raycastPlacement: the ray hits a solid block whose clicked side borders the air block. */
   private static MovingObjectPosition ray(float yaw, float pitch, BlockPos air) {
      MovingObjectPosition mop = ScaffoldPlacement.traceBlocks(yaw, MathHelper.clamp_float(pitch, -90.0F, 90.0F), (float)mc.playerController.getBlockReachDistance(), 1.0F);
      if (mop == null || mop.typeOfHit != MovingObjectPosition.MovingObjectType.BLOCK) {
         return null;
      }
      BlockPos pos = mop.getBlockPos();
      if (!air.equals(pos.offset(mop.sideHit))) {
         return null;
      }
      IBlockState state = mc.theWorld.getBlockState(pos);
      if (replaceable(state.getBlock(), pos) || state.getBlock().getCollisionBoundingBox(mc.theWorld, pos, state) == null) {
         return null;
      }
      Vec3 rel = mop.hitVec.subtract(pos.getX(), pos.getY(), pos.getZ());
      double x = rel.xCoord;
      double y = rel.yCoord;
      double z = rel.zCoord;
      if (x < 0.0 || x > 1.0 || y < 0.0 || y > 1.0 || z < 0.0 || z > 1.0) {
         return null;
      }
      switch (mop.sideHit) {
         case NORTH:
            if (z != 0.0) return null;
            break;
         case EAST:
            if (x != 1.0) return null;
            break;
         case SOUTH:
            if (z != 1.0) return null;
            break;
         case WEST:
            if (x != 0.0) return null;
            break;
         case UP:
            if (y != 1.0) return null;
            break;
         default:
            if (y != 0.0) return null;
            break;
      }
      return mop;
   }

   private static boolean replaceable(Block block, BlockPos pos) {
      return block instanceof net.minecraft.block.BlockLiquid || block.isReplaceable(mc.theWorld, pos);
   }

   private static boolean diagonal(float yaw) {
      float n = yaw % 360.0F;
      if (n < 0.0F) {
         n += 360.0F;
      }
      for (float d : new float[]{45.0F, 135.0F, 225.0F, 315.0F}) {
         float delta = Math.abs(n - d);
         if (Math.min(delta, 360.0F - delta) <= 22.5F) {
            return true;
         }
      }
      return false;
   }

   private static float angularDistance(float a, float b) {
      float d = Math.abs(a - b);
      return Math.min(d, 360.0F - d);
   }

   private static float movementDirection() {
      float yaw = mc.thePlayer.rotationYaw;
      float forward = (mc.gameSettings.keyBindForward.isKeyDown() ? 1 : 0) - (mc.gameSettings.keyBindBack.isKeyDown() ? 1 : 0);
      float strafe = (mc.gameSettings.keyBindLeft.isKeyDown() ? 1 : 0) - (mc.gameSettings.keyBindRight.isKeyDown() ? 1 : 0);
      if (forward < 0.0F) {
         yaw += 180.0F;
      }
      float offset = forward < 0.0F ? -45.0F : (forward > 0.0F ? 45.0F : 90.0F);
      if (strafe > 0.0F) {
         yaw -= offset;
      }
      if (strafe < 0.0F) {
         yaw += offset;
      }
      return yaw;
   }

   /** RotationSolver.solve for one air block, with this tick's step as the rotation function. */
   private Result solve(BlockPos air, float currentYaw, float currentPitch, final boolean strict, double speed) {
      IBlockState airState = mc.theWorld.getBlockState(air);
      if (airState.getBlock().getCollisionBoundingBox(mc.theWorld, air, airState) != null) {
         return null;
      }
      if (!replaceable(airState.getBlock(), air)) {
         return null;
      }
      if (!mc.theWorld.getEntitiesWithinAABBExcludingEntity(mc.thePlayer, new AxisAlignedBB(air, air.add(1, 1, 1))).isEmpty()) {
         return null;
      }
      final float f1 = currentYaw;
      List<Float> yaws = new ArrayList<>(8);
      for (int i = 0; i < 8; i++) {
         yaws.add(f1 + 45.0F * i);
      }
      float moveYaw = movementDirection();
      final boolean moveDiagonal = diagonal(moveYaw);
      boolean f1Diagonal = diagonal(f1);
      final float preferredYaw = this.yawOffset != null ? f1 + this.yawOffset : currentYaw;
      float axisDeviation = MathHelper.wrapAngleTo180_float(moveYaw - Math.round(moveYaw / 90.0F) * 90.0F);
      float backward = moveYaw + 180.0F;
      float backwardDelta = MathHelper.wrapAngleTo180_float(backward - f1);
      float absDeviation = Math.abs(axisDeviation);
      final float diagonalTarget = absDeviation <= 1.0F ? preferredYaw : Math.round((backward - 45.0F) / 90.0F) * 90.0F + 45.0F;
      final float nearest45 = Math.round(backwardDelta / 45.0F) * 45.0F + f1;
      final boolean notF1Diagonal = !f1Diagonal;
      final boolean keep = strict && this.yawOffset != null;
      Collections.sort(yaws, new Comparator<Float>() {
         public int compare(Float a, Float b) {
            int c = Double.compare(k1(a), k1(b));
            if (c != 0) {
               return c;
            }
            c = Integer.compare(k2(a), k2(b));
            if (c != 0) {
               return c;
            }
            c = Float.compare(
               Math.abs(MathHelper.wrapAngleTo180_float(diagonalTarget - a)),
               Math.abs(MathHelper.wrapAngleTo180_float(diagonalTarget - b))
            );
            if (c != 0) {
               return c;
            }
            return Float.compare(
               Math.abs(MathHelper.wrapAngleTo180_float(preferredYaw - a)),
               Math.abs(MathHelper.wrapAngleTo180_float(preferredYaw - b))
            );
         }

         double k1(float yaw) {
            return keep ? Math.abs(MathHelper.wrapAngleTo180_float(preferredYaw - yaw)) : 0.0;
         }

         int k2(float yaw) {
            if (moveDiagonal && Math.abs(MathHelper.wrapAngleTo180_float(yaw - nearest45)) < 0.01F) {
               return -1;
            }
            float rel = (yaw - f1) % 360.0F;
            if (rel < 0.0F) {
               rel += 360.0F;
            }
            boolean odd = angularDistance(rel, 45.0F) <= 22.5F
               || angularDistance(rel, 135.0F) <= 22.5F
               || angularDistance(rel, 225.0F) <= 22.5F
               || angularDistance(rel, 315.0F) <= 22.5F;
            return odd == notF1Diagonal ? 0 : 1;
         }
      });
      List<Object[]> faces = new ArrayList<>();
      for (EnumFacing facing : new EnumFacing[]{EnumFacing.NORTH, EnumFacing.SOUTH, EnumFacing.WEST, EnumFacing.EAST}) {
         BlockPos neighbour = air.offset(facing);
         IBlockState state = mc.theWorld.getBlockState(neighbour);
         AxisAlignedBB box = state.getBlock().getCollisionBoundingBox(mc.theWorld, neighbour, state);
         if (box == null) {
            box = state.getBlock().getSelectedBoundingBox(mc.theWorld, neighbour);
         }
         if (box != null) {
            faces.add(new Object[]{box, facing.getOpposite()});
         }
      }
      if (absDeviation > 7.5F) {
         if (keep) {
            removeNear(yaws, nearest45);
            yaws.add(0, nearest45);
         }
      } else {
         removeNear(yaws, nearest45);
      }
      if (this.yawOffset != null && !strict) {
         float yawDelta = MathHelper.wrapAngleTo180_float(preferredYaw - f1);
         float chosen;
         if (!moveDiagonal) {
            float snapped = Math.round(yawDelta / 45.0F) * 45.0F + f1;
            boolean useSnapped = false;
            if (absDeviation > 7.5F || Math.abs(MathHelper.wrapAngleTo180_float(snapped - nearest45)) >= 0.01F) {
               useSnapped = diagonal(snapped - f1) == notF1Diagonal;
            }
            chosen = useSnapped || yaws.isEmpty() ? snapped : yaws.get(0);
         } else {
            chosen = nearest45;
         }
         yaws.clear();
         yaws.add(chosen);
      }
      Result result = null;
      float chosenYaw = 0.0F;
      boolean fromCurrent = false;
      boolean tryCandidates = false;
      if (keep) {
         if (Math.abs(MathHelper.wrapAngleTo180_float(preferredYaw - currentYaw)) < 45.0F) {
            result = this.solvePitch(air, faces, currentYaw, currentPitch, currentYaw, speed);
            if (result != null) {
               fromCurrent = true;
               chosenYaw = currentYaw;
            } else {
               tryCandidates = true;
            }
         } else {
            tryCandidates = true;
         }
      }
      if (result == null && tryCandidates) {
         List<float[]> rotations = new ArrayList<>();
         this.collect(air, rotations);
         final float cy = currentYaw;
         final float cp = currentPitch;
         List<float[]> kept = new ArrayList<>();
         for (float[] r : rotations) {
            if (Math.abs(MathHelper.wrapAngleTo180_float(preferredYaw - r[0])) < 45.0F) {
               kept.add(r);
            }
         }
         Collections.sort(kept, new Comparator<float[]>() {
            public int compare(float[] a, float[] b) {
               int c = Float.compare(Math.abs(MathHelper.wrapAngleTo180_float(cy - a[0])), Math.abs(MathHelper.wrapAngleTo180_float(cy - b[0])));
               return c != 0 ? c : Float.compare(Math.abs(cp - a[1]), Math.abs(cp - b[1]));
            }
         });
         for (float[] r : kept) {
            float[] s = step(currentYaw, currentPitch, r[0], r[1], speed);
            MovingObjectPosition hit = ray(s[0], s[1], air);
            if (hit != null && hit.sideHit != EnumFacing.UP && hit.sideHit != EnumFacing.DOWN) {
               result = new Result(s[0], s[1], hit.hitVec, hit.getBlockPos(), hit.sideHit, true);
               fromCurrent = true;
               chosenYaw = r[0];
               break;
            }
         }
      }
      if (result == null) {
         for (Float yaw : yaws) {
            result = this.solvePitch(air, faces, currentYaw, currentPitch, yaw, speed);
            if (result != null) {
               fromCurrent = false;
               chosenYaw = yaw;
               break;
            }
         }
      }
      if (result == null) {
         return null;
      }
      float difference = MathHelper.wrapAngleTo180_float(preferredYaw - chosenYaw);
      boolean farFromPreferred = this.yawOffset != null && Math.abs(difference) > 0.01F && Math.abs(difference) < 45.0F;
      if (farFromPreferred || fromCurrent) {
         return result;
      }
      if (!moveDiagonal && this.yawOffset != null && Math.abs(MathHelper.wrapAngleTo180_float(chosenYaw - nearest45)) < 0.01F) {
         return result;
      }
      this.yawOffset = MathHelper.wrapAngleTo180_float(chosenYaw - f1);
      return result;
   }

   private static void removeNear(List<Float> yaws, float yaw) {
      for (int i = yaws.size() - 1; i >= 0; i--) {
         if (Math.abs(MathHelper.wrapAngleTo180_float(yaws.get(i) - yaw)) < 0.01F) {
            yaws.remove(i);
         }
      }
   }

   /** RotationSolver.solvePitch: for a fixed yaw, the pitch intervals that hit each face, nearest to the current pitch first. */
   private Result solvePitch(BlockPos air, List<Object[]> faces, float currentYaw, float currentPitch, float yaw, double speed) {
      float lookYaw = MathHelper.wrapAngleTo180_float(yaw - mc.thePlayer.rotationYaw) + mc.thePlayer.rotationYaw;
      final float basePitch = MathHelper.clamp_float(currentPitch, 0.0F, 90.0F);
      double reach = mc.playerController.getBlockReachDistance();
      double px = mc.thePlayer.posX;
      double eyeY = mc.thePlayer.posY + mc.thePlayer.getEyeHeight();
      double pz = mc.thePlayer.posZ;
      Vec3 look = ScaffoldPlacement.look(lookYaw, 0.0F);
      double dx = reach * look.xCoord;
      double dy = reach * look.yCoord;
      double dz = reach * look.zCoord;
      List<Float> pitches = new ArrayList<>();
      pitches.add(basePitch);
      for (Object[] f : faces) {
         AxisAlignedBB box = (AxisAlignedBB)f[0];
         EnumFacing facing = (EnumFacing)f[1];
         double centreY = (box.minY + box.maxY) * 0.5;
         MovingObjectPosition hit = box.calculateIntercept(new Vec3(px, centreY, pz), new Vec3(px + dx, centreY + dy, pz + dz));
         if (hit == null || hit.sideHit != facing) {
            continue;
         }
         float dist = (float)Math.sqrt(
            (hit.hitVec.xCoord - px) * (hit.hitVec.xCoord - px) + (hit.hitVec.zCoord - pz) * (hit.hitVec.zCoord - pz)
         );
         if (dist <= 0.0F || dist >= (float)reach) {
            continue;
         }
         float lo = Math.max(0.0F, (float)(Math.atan2(eyeY - box.maxY, dist) * 57.29577951308232));
         float hi = Math.min((float)(Math.atan2(eyeY - box.minY, dist) * 57.29577951308232), (float)(Math.acos(dist / reach) * 57.29577951308232));
         if (lo >= hi) {
            continue;
         }
         float margin = Math.min((hi - lo) * 0.1F, 0.05F);
         float hiInner = hi - margin;
         float loInner = lo + margin;
         pitches.add(loInner > basePitch ? loInner : (basePitch > hiInner ? hiInner : basePitch));
         float span = hiInner - loInner;
         for (int i = 0; i <= 8; i++) {
            pitches.add(span * i / 8.0F + loInner);
         }
      }
      Collections.sort(pitches, new Comparator<Float>() {
         public int compare(Float a, Float b) {
            return Float.compare(Math.abs(a - basePitch), Math.abs(b - basePitch));
         }
      });
      for (Float pitch : pitches) {
         float[] s = step(currentYaw, currentPitch, lookYaw, pitch, speed);
         MovingObjectPosition hit = ray(s[0], s[1], air);
         if (hit != null && hit.sideHit != EnumFacing.UP && hit.sideHit != EnumFacing.DOWN) {
            return new Result(s[0], s[1], hit.hitVec, hit.getBlockPos(), hit.sideHit, true);
         }
      }
      return null;
   }
}
