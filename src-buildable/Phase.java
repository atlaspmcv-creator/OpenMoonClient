import com.moon.events.subscription.Subscribe;
import lombok.Generated;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.network.play.client.C03PacketPlayer.C04PacketPlayerPosition;
import net.minecraft.network.play.server.S08PacketPlayerPosLook;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.world.World;
import org.lwjgl.input.d;
import org.lwjgl.input.e;

/**
 * Bounded two-update cage escape ported from Adapt Advanced's PhaseModule.
 *
 * <p>The first update clips the player slightly into the cage wall; the next
 * update re-checks the destination block range and commits the clip only when
 * the destination is clear — one update apart, the way Adapt spaces them, so
 * the server sees both positions as separate moves. This is an experiment, not
 * a verified NCP bypass.</p>
 */
public class Phase extends Module {
   private final ModeSetting<Phase.Mode> mode = ModeSetting.builder("mode", Phase.Mode.class, this)
      .defaultValue("Mode", Phase.Mode.NCP_APR_2017)
      .onChange((oldMode, newMode) -> this.resetInteraction())
      .build();

   public final FloatSetting distance = FloatSetting.builder("distance")
      .range("Distance", 2.5F, 0.4F, 3.0F, 0.05F)
      .onChange((oldDistance, newDistance) -> this.resetInteraction())
      .build();

   public final BooleanSetting requireFloor = BooleanSetting.builder("require-floor")
      .defaultValue("Require floor", false)
      .onChange((oldValue, newValue) -> this.resetInteraction())
      .build();

   private double targetX;
   private double targetY;
   private double targetZ;
   private boolean exiting;
   private volatile boolean corrected;
   private String status = "Ready";
   private World lastWorld;
   /** Speed is disabled while Phase is on; it is restored only if it was on before. */
   private boolean reenableSpeedOnPhaseOff;
   /** Set when Phase turned off while the player was still inside the wall; Speed waits until they are out. */
   private boolean pendingSpeedRestore;

   public Phase(String text, String text2, String text3, ModuleCategory moduleCategory) {
      super(text, text2, text3, moduleCategory);
   }

   @Override
   public void onEnable() {
      MoonClient client = MoonClient.getInstance();
      if (client != null && client.getModuleManager() != null) {
         Speed speed = client.getModuleManager().getByClass(Speed.class);
         this.reenableSpeedOnPhaseOff = speed != null && speed.isEnabled();
         if (this.reenableSpeedOnPhaseOff) {
            speed.setEnabled(false);
         }
      }

      this.exiting = false;
      this.corrected = false;
      this.status = "Ready";
      this.lastWorld = minecraft.theWorld;
      this.pendingSpeedRestore = false;
      this.updateSuffix();
   }

   @Override
   public void onDisable() {
      if (this.reenableSpeedOnPhaseOff) {
         this.reenableSpeedOnPhaseOff = false;
         if (this.isFullyOutOfBlocks()) {
            this.restoreSpeed();
         } else {
            // Still inside the wall from the entry clip: hold the restore until
            // the player is fully out of the block.
            this.pendingSpeedRestore = true;
         }
      }

      this.exiting = false;
   }

   /** Turns Speed back on (no-op when it is already on). */
   private void restoreSpeed() {
      MoonClient client = MoonClient.getInstance();
      if (client == null || client.getModuleManager() == null) return;
      Speed speed = client.getModuleManager().getByClass(Speed.class);
      if (speed != null && !speed.isEnabled()) {
         speed.setEnabled(true);
      }
   }

   /** True when no block intersects the player's bounding box, i.e. the player is not embedded in a wall. */
   private boolean isFullyOutOfBlocks() {
      if (minecraft.thePlayer == null || minecraft.theWorld == null) {
         return true;
      }

      return minecraft.theWorld.getCollidingBoundingBoxes(minecraft.thePlayer, minecraft.thePlayer.getEntityBoundingBox()).isEmpty();
   }

   private void resetInteraction() {
      this.exiting = false;
      this.status = "Ready";
   }

   @Subscribe
   public void onTick(TickEvent event) {
      if (event.getPhase() == TickEvent.a.PRE && this.pendingSpeedRestore && this.isFullyOutOfBlocks()) {
         this.pendingSpeedRestore = false;
         this.restoreSpeed();
      }

      if (event.getPhase() == TickEvent.a.PRE && this.isEnabled()) {
         EntityPlayerSP player = minecraft.thePlayer;
         if (player != null && minecraft.theWorld != null && !this.corrected) {
            if (this.lastWorld != minecraft.theWorld) {
               // World change behaves like Adapt's WorldLoadEvent handler.
               this.lastWorld = minecraft.theWorld;
               this.setEnabled(false);
            } else {
               // Adapt disables Phase while Fly is active; Moon's Flight is the equivalent.
               Flight flight = this.getFlight();
               if (flight != null && flight.isEnabled()) {
                  this.setEnabled(false);
               } else if (this.exiting) {
                  // Second update of the escape: the update AFTER the entry clip,
                  // so the server accepts both positions one tick apart.
                  this.finishEscape();
               } else if (minecraft.currentScreen != null) {
                  this.status = "Close menu";
               } else if (!player.onGround) {
                  this.status = "Stand on ground";
               } else if (!this.isSneakKeyDown()
                  || player.movementInput == null
                  || player.movementInput.moveForward <= 0.0F) {
                  this.status = "Sneak + forward";
               } else {
                  this.updateExit(player);
               }
            }
         } else {
            this.setEnabled(false);
         }

         this.updateSuffix();
      }
   }

   /** First update of the escape: find the first free spot behind the wall and clip just inside it. */
   private void updateExit(EntityPlayerSP player) {
      double yaw = Math.toRadians(player.rotationYaw);
      double dx = -Math.sin(yaw);
      double dz = Math.cos(yaw);
      AxisAlignedBB box = player.getEntityBoundingBox();

      // Test the intended path directly instead of relying on a collision flag
      // from the previous move, which can be false while standing at the wall.
      if (minecraft.theWorld.getCollidingBoundingBoxes(player, box.offset(dx * 0.1, 0.0, dz * 0.1)).isEmpty()) {
         this.status = "Move against wall";
         return;
      }

      boolean crossedWall = false;

      for (double step = 0.05; step <= this.distance.getValue() + 1.0E-6; step += 0.05) {
         AxisAlignedBB moved = box.offset(dx * step, 0.0, dz * step);
         if (!minecraft.theWorld.getCollidingBoundingBoxes(player, moved).isEmpty()) {
            crossedWall = true;
            continue;
         }

         if (!crossedWall) {
            continue;
         }

         if (this.requireFloor.getValue()
            && minecraft.theWorld.getCollidingBoundingBoxes(player, moved.offset(0.0, -0.1, 0.0)).isEmpty()) {
            this.status = "Floor required";
            return;
         }

         this.targetX = player.posX + dx * step;
         this.targetY = player.posY;
         this.targetZ = player.posZ + dz * step;
         this.clip(player.posX + dx * 0.02, this.targetY, player.posZ + dz * 0.02);
         this.exiting = true;
         this.status = "Attempting";
         return;
      }

      this.status = "No exit in range";
   }

   /** Physical state of the sneak bind; mouse binds are read through the mouse helper, not KeyBinding.pressed. */
   private boolean isSneakKeyDown() {
      int value = minecraft.gameSettings.keyBindSneak.getKeyCode();
      return value < 0 ? e.kU(value + 100) : d.kR(value);
   }

   /**
    * Second update of the escape. Re-check from the current (entry-clipped)
    * position; block changes must not embed the player in the destination.
    */
   private void finishEscape() {
      this.exiting = false;

      EntityPlayerSP player = minecraft.thePlayer;
      if (player == null || minecraft.theWorld == null) {
         this.setEnabled(false);
         return;
      }

      AxisAlignedBB destination = player.getEntityBoundingBox()
         .offset(this.targetX - player.posX, this.targetY - player.posY, this.targetZ - player.posZ);

      boolean destinationClear = minecraft.theWorld.getCollidingBoundingBoxes(player, destination).isEmpty();
      boolean floorPresent = !this.requireFloor.getValue()
         || !minecraft.theWorld.getCollidingBoundingBoxes(player, destination.offset(0.0, -0.1, 0.0)).isEmpty();
      boolean withinRange = player.getDistance(this.targetX, this.targetY, this.targetZ)
         <= this.distance.getValue() + 0.1;

      if (destinationClear && floorPresent && withinRange) {
         this.clip(this.targetX, this.targetY, this.targetZ);
      }

      this.setEnabled(false);
   }

   private void clip(double x, double y, double z) {
      EntityPlayerSP player = minecraft.thePlayer;
      if (player == null || player.sendQueue == null) {
         return;
      }

      player.sendQueue.addToSendQueue(new C04PacketPlayerPosition(x, y, z, false));
      player.setPosition(x, y, z);
      player.motionX = 0.0;
      player.motionZ = 0.0;
   }

   @Subscribe
   public void onPacket(PacketEvent event) {
      if (!event.isOutgoing() && event.getPacket() instanceof S08PacketPlayerPosLook) {
         this.corrected = true;
      }
   }

   private Flight getFlight() {
      MoonClient client = MoonClient.getInstance();
      if (client == null || client.getModuleManager() == null) {
         return null;
      }

      return client.getModuleManager().getByClass(Flight.class);
   }

   private void updateSuffix() {
      this.setSuffix(this.mode.getValue().displayName() + " " + this.status);
   }

   @Generated
   public ModeSetting<Phase.Mode> getModeSetting() {
      return this.mode;
   }

   @Generated
   public FloatSetting getDistanceSetting() {
      return this.distance;
   }

   @Generated
   public BooleanSetting getRequireFloorSetting() {
      return this.requireFloor;
   }

   public enum Mode implements ModuleMode<Phase>, DisplayNameProvider {
      NCP_APR_2017("NcpApr2017", new ModuleReference<>(Phase.class));

      final String displayName;
      final ModuleReference<Phase> mode;

      @Generated
      @Override
      public String displayName() {
         return this.displayName;
      }

      @Generated
      @Override
      public ModuleReference<Phase> mode() {
         return this.mode;
      }

      @Generated
      Mode(String text, ModuleReference<Phase> moduleReference) {
         this.displayName = text;
         this.mode = moduleReference;
      }
   }
}
