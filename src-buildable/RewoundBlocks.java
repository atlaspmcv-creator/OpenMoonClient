import com.moon.events.subscription.Subscribe;
import java.util.ArrayDeque;
import java.util.Deque;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C0APacketAnimation;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;

/**
 * Rewound Blocks — paces Scaffold's placements into NoCheatPlus 3.15.x's
 * fastplace envelope so bridging runs at up to ~2x the vanilla rate.
 *
 * <p>NCP 3.15.x defaults (verified against the June-2016 source line this
 * snapshot belongs to): fastplace allows 22 blocks per rolling two-second
 * bucket window and 6 per 500 ms short-term, with {@code cancel} active from
 * violation level 0. Only server-accepted block placements feed those
 * buckets, and cancelled placements still count, so the whole trick is to
 * stay inside the window rather than to blind it. Vanilla right-click
 * bridging is ~5 blocks per second (200 ms cooldown); 2x = ~10/s, which fits
 * the default envelope with margin.</p>
 *
 * <p>Every held placement is replayed with a silent swing right before it,
 * so NCP's NoSwing check always sees a swing preceding the place. Pair this
 * with vanilla sprint and no move fix on Scaffold (the auto-setup does
 * exactly that while this module is on).</p>
 */
public class RewoundBlocks extends Module {
   /** NCP fastplace: 22 per rolling two-second window; kept with a margin. */
   private static final int SUSTAINED_LIMIT = 20;
   private static final long SUSTAINED_WINDOW = 2000L;
   /** NCP fastplace short-term: 6 per 500 ms; kept exact. */
   private static final int SHORT_TERM_LIMIT = 6;
   private static final long SHORT_TERM_WINDOW = 500L;
   private static final int MAX_QUEUE = 16;

   public final FloatSetting speed = FloatSetting.builder("speed")
      .range("Speed multiplier", 2.0F, 1.0F, 2.5F, 0.1F)
      .tooltip("Placement rate as a multiple of vanilla bridging (200 ms per block). The NCP-safe windows cap the effective rate at ~10 blocks/s")
      .build();
   public final BooleanSetting onlyScaffold = BooleanSetting.builder("only-scaffold")
      .defaultValue("Only with Scaffold", true)
      .tooltip("Only pace block placements while Scaffold Walk is enabled")
      .build();
   public final BooleanSetting autoSetup = BooleanSetting.builder("auto-setup")
      .defaultValue("Auto setup Scaffold", true)
      .tooltip("While on: full vanilla sprint, no move fix, no sneak pulsing and no safe-walk on Scaffold; restored when this turns off")
      .build();

   private final Deque<Long> sent = new ArrayDeque<>();
   private final Deque<Packet> queue = new ArrayDeque<>();
   private Boolean prevAllowSprinting;
   private ScaffoldWalk.SprintMode prevSprintMode;
   private Boolean prevCorrectMovement;
   private ScaffoldWalk.SafeWalkMode prevSafeWalkMode;
   private boolean prevSneakEdge;
   private boolean prevSneakDelay;
   private boolean prevSneakDistance;
   private ScaffoldWalk scaffold;

   public RewoundBlocks(String text, String text2, String text3, ModuleCategory moduleCategory) {
      super(text, text2, text3, moduleCategory);
   }

   @Override
   public void onEnable() {
      this.sent.clear();
      this.queue.clear();
      if (this.autoSetup.getValue()) {
         this.applyScaffoldSetup();
      }
   }

   @Override
   public void onDisable() {
      this.restoreScaffoldSetup();
      this.sent.clear();
      this.queue.clear();
   }

   @Subscribe
   public void onTick(TickEvent tickEvent) {
      if (tickEvent.getPhase() != TickEvent.a.PRE) {
         return;
      }

      this.setSuffix(String.format("%.1fx", this.speed.getValue()));
      if (this.queue.isEmpty() || !this.pacingActive()) {
         return;
      }

      long longValue = System.currentTimeMillis();
      if (!this.allows(longValue)) {
         return;
      }

      this.sent.addLast(longValue);
      // Silent swing right before the replayed placement, so NCP's NoSwing
      // check sees a swing even though the original one is long gone.
      minecraft.thePlayer.sendQueue.m(new C0APacketAnimation());
      minecraft.thePlayer.sendQueue.m(this.queue.pollFirst());
   }

   @Subscribe
   public void onPacket(PacketEvent packetEvent) {
      if (!packetEvent.isOutgoing() || !(packetEvent.getPacket() instanceof C08PacketPlayerBlockPlacement)) {
         return;
      }

      C08PacketPlayerBlockPlacement c08PacketPlayerBlockPlacement = (C08PacketPlayerBlockPlacement)packetEvent.getPacket();
      // Only real placements carry a face of 0..5. Use-item-into-air and the
      // helper placements other modules send (face 255) never reach NCP's
      // BlockPlaceEvent, so they must not be paced.
      int value = c08PacketPlayerBlockPlacement.getPlacedBlockDirection();
      if (value < 0 || value > 5 || !this.pacingActive()) {
         return;
      }

      long longValue = System.currentTimeMillis();
      if (this.allows(longValue)) {
         this.sent.addLast(longValue);
         return;
      }

      packetEvent.setCancelled(true);
      if (this.queue.size() < MAX_QUEUE) {
         this.queue.addLast(c08PacketPlayerBlockPlacement);
      }
   }

   private boolean pacingActive() {
      return minecraft.thePlayer != null && (!this.onlyScaffold.getValue() || this.scaffoldEnabled());
   }

   private boolean scaffoldEnabled() {
      ScaffoldWalk scaffoldWalk = this.scaffold();
      return scaffoldWalk != null && scaffoldWalk.isEnabled();
   }

   private ScaffoldWalk scaffold() {
      if (this.scaffold == null) {
         MoonClient moonClient = MoonClient.getInstance();
         if (moonClient == null || moonClient.getModuleManager() == null) {
            return null;
         }

         this.scaffold = moonClient.getModuleManager().getByClass(ScaffoldWalk.class);
      }

      return this.scaffold;
   }

   /** NCP-shaped sliding windows: jittered per-block interval, 6 per 500 ms, 20 per 2 s. */
   private boolean allows(long longValue) {
      Long longValue2 = this.sent.peekLast();
      if (longValue2 != null && longValue - longValue2 < this.intervalMs()) {
         return false;
      }

      while (!this.sent.isEmpty() && longValue - this.sent.peekFirst() > SUSTAINED_WINDOW) {
         this.sent.pollFirst();
      }

      if (this.sent.size() >= SUSTAINED_LIMIT) {
         return false;
      }

      int value = 0;
      for (Long longValue3 : this.sent) {
         if (longValue - longValue3 <= SHORT_TERM_WINDOW && ++value >= SHORT_TERM_LIMIT) {
            return false;
         }
      }

      return true;
   }

   /** Vanilla right-click pacing is 200 ms per block; jittered so the stream is not metronomic. */
   private long intervalMs() {
      float floatValue = Math.max(1.0F, this.speed.getValue());
      long longValue = (long)(200.0F / floatValue);
      return (long)(longValue * (0.9F + Math.random() * 0.2F));
   }

   private void applyScaffoldSetup() {
      ScaffoldWalk scaffoldWalk = this.scaffold();
      if (scaffoldWalk == null || this.prevAllowSprinting != null) {
         return;
      }

      this.prevAllowSprinting = scaffoldWalk.getAllowSprinting().getValue();
      this.prevSprintMode = (ScaffoldWalk.SprintMode)scaffoldWalk.getSprintMode().getValue();
      this.prevCorrectMovement = scaffoldWalk.getCorrectMovement().getValue();
      this.prevSafeWalkMode = scaffoldWalk.getSafeWalkMode().getValue();
      this.prevSneakEdge = scaffoldWalk.getSneakFeatures().isSelected(ScaffoldWalk.SneakFeature.EDGE);
      this.prevSneakDelay = scaffoldWalk.getSneakFeatures().isSelected(ScaffoldWalk.SneakFeature.DELAY);
      this.prevSneakDistance = scaffoldWalk.getSneakFeatures().isSelected(ScaffoldWalk.SneakFeature.DISTANCE);
      scaffoldWalk.getAllowSprinting().setValue(true);
      scaffoldWalk.getSprintMode().setValue(ScaffoldWalk.SprintMode.NORMAL);
      scaffoldWalk.getCorrectMovement().setValue(false);
      // Remove the stock throttles that make sprint bridging feel slow: the
      // EDGE sneak pulses hold the sneak key for 1-10 ticks per placement and
      // safe-walk clamps movement at edges. The pacer keeps blocks under the
      // player (the client predicts them instantly), so neither guard is
      // needed while Rewound Blocks is on.
      scaffoldWalk.getSafeWalkMode().setValue(ScaffoldWalk.SafeWalkMode.NONE);
      scaffoldWalk.getSneakFeatures().setSelected(ScaffoldWalk.SneakFeature.EDGE, false);
      scaffoldWalk.getSneakFeatures().setSelected(ScaffoldWalk.SneakFeature.DELAY, false);
      scaffoldWalk.getSneakFeatures().setSelected(ScaffoldWalk.SneakFeature.DISTANCE, false);
   }

   private void restoreScaffoldSetup() {
      if (this.prevAllowSprinting == null) {
         return;
      }

      ScaffoldWalk scaffoldWalk = this.scaffold();
      if (scaffoldWalk != null) {
         scaffoldWalk.getAllowSprinting().setValue(this.prevAllowSprinting);
         scaffoldWalk.getSprintMode().setValue(this.prevSprintMode);
         scaffoldWalk.getCorrectMovement().setValue(this.prevCorrectMovement);
         scaffoldWalk.getSafeWalkMode().setValue(this.prevSafeWalkMode);
         scaffoldWalk.getSneakFeatures().setSelected(ScaffoldWalk.SneakFeature.EDGE, this.prevSneakEdge);
         scaffoldWalk.getSneakFeatures().setSelected(ScaffoldWalk.SneakFeature.DELAY, this.prevSneakDelay);
         scaffoldWalk.getSneakFeatures().setSelected(ScaffoldWalk.SneakFeature.DISTANCE, this.prevSneakDistance);
      }

      this.prevAllowSprinting = null;
      this.prevSprintMode = null;
      this.prevCorrectMovement = null;
      this.prevSafeWalkMode = null;
      this.prevSneakEdge = false;
      this.prevSneakDelay = false;
      this.prevSneakDistance = false;
   }
}
