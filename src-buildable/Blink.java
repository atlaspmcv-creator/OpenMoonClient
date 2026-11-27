import com.moon.events.priority.Priority;
import com.moon.events.subscription.Subscribe;
import java.util.LinkedList;
import lombok.Generated;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C02PacketUseEntity;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.network.play.client.C07PacketPlayerDigging;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;
import net.minecraft.network.play.server.S12PacketEntityVelocity;
import net.minecraft.util.Tuple;

public class Blink extends Module {
   private final EnumSetting<Blink.Mode> sortingType = EnumSetting.builder("sorting-type", Blink.Mode.class).defaultValue("Mode", Blink.Mode.NORMAL).build();
   private final IntegerSetting delay = IntegerSetting.builder("delay").range("Delay", 500, 10, 2000, 10).build();
   private final BooleanSetting smoothIncrease = BooleanSetting.builder("smooth-increase")
      .defaultValue("Smooth increase", true)
      .visibility(() -> this.sortingType.getValue() != Blink.Mode.NORMAL)
      .build();
   private final IntegerSetting smoothIncreasePercentage = IntegerSetting.builder("smooth-increase-percentage")
      .range("Smooth percentage", 100, 2, 100, 2)
      .visibility(this.smoothIncrease::getValue)
      .build();
   public final MultiSelectSetting<Blink.FlushAction> flushActions = MultiSelectSetting.builder("flush-actions", Blink.FlushAction.class)
      .defaults("Features")
      .build();
   private final BooleanSetting exitIgnoreWtap = BooleanSetting.builder("exit-ignore-wtap")
      .defaultValue("Ignore w-tap", true)
      .visibility(() -> this.flushActions.isSelected(Blink.FlushAction.EXIT_TARGET_RANGE))
      .build();
   private final ServerPlayerState serverState = new ServerPlayerState();
   private final BlinkTargetPlayer targetPlayer = new BlinkTargetPlayer();
   private final BlinkRangeTracker rangeTracker = new BlinkRangeTracker(this.serverState, this.targetPlayer);
   private final LinkedList<Tuple<Packet<?>, Long>> packetQueue = new LinkedList<>();
   private long lastFlushTime;
   private double currentDelay;

   public Blink(String text, String text2, String text3, ModuleCategory moduleCategory) {
      super(text, text2, text3, moduleCategory);
   }

   @Override
   public void onDisable() {
      this.flushPackets(0L);
   }

   @Override
   public void onEnable() {
      this.serverState.updateFromPlayer(minecraft.thePlayer);
      this.targetPlayer.clear();
   }

   private long getCurrentDelay() {
      return (long)this.currentDelay;
   }

   private void increaseDelay() {
      double doubleValue = this.delay.getValue().intValue() * (this.smoothIncreasePercentage.getValue().intValue() / 100.0);
      this.currentDelay = Math.min(this.delay.getValue().intValue(), this.currentDelay + doubleValue);
   }

   @Subscribe(priority = Priority.LOW)
   public void onPacket(PacketEvent packetEvent) {
      Packet packet = packetEvent.getPacket();
      if (!packetEvent.isOutgoing()) {
         if (packet instanceof S12PacketEntityVelocity s12PacketEntityVelocity) {
            if (s12PacketEntityVelocity.getEntityID() != minecraft.thePlayer.getEntityId()) {
               return;
            }

            this.rangeTracker.markKnockback();
         }
      } else if (!packetEvent.isCancelled()) {
         long longValue = System.currentTimeMillis();
         Tuple tuple = new Tuple<>(packet, longValue);
         this.packetQueue.add(tuple);
         packetEvent.setCancelled(true);
         if (packet instanceof C02PacketUseEntity c02PacketUseEntity && c02PacketUseEntity.getEntityFromWorld(minecraft.theWorld) instanceof EntityPlayer player) {
            this.targetPlayer.setTarget(player);
            this.rangeTracker.markAttack();
         }

         if (packet instanceof C07PacketPlayerDigging && this.flushActions.isSelected(Blink.FlushAction.DIGGING)
            || packet instanceof C08PacketPlayerBlockPlacement && this.flushActions.isSelected(Blink.FlushAction.RIGHT_CLICK)) {
            this.rangeTracker.markFlush();
         }

         if (packet instanceof C03PacketPlayer) {
            if (this.flushActions.isSelected(Blink.FlushAction.ATTACK_DAMAGE)) {
               this.rangeTracker.checkAttackDamage();
            }

            if (this.flushActions.isSelected(Blink.FlushAction.EXIT_TARGET_RANGE)) {
               this.rangeTracker.checkRange(minecraft.thePlayer, this.exitIgnoreWtap.getValue());
            }

            if (this.rangeTracker.consumeFlush()) {
               this.flushPackets(0L);
            }
         }
      }
   }

   @Subscribe
   public void onUpdate(UpdateEvent updateEvent) {
      if (updateEvent.getPhase() == UpdateEvent.Phase.PRE) {
         this.increaseDelay();
      }
   }

   @Subscribe
   public void onRenderTick(RenderTickEvent renderTickEvent) {
      if (renderTickEvent.getPhase() == RenderTickEvent.Phase.PRE) {
         this.setSuffix(this.sortingType.getValue().displayName());
         if (minecraft.thePlayer != null && !minecraft.thePlayer.isDead) {
            long longValue = System.currentTimeMillis();
            switch ((Blink.Mode)this.sortingType.getValue()) {
               case PULSE:
                  if (longValue - this.lastFlushTime > this.getCurrentDelay()) {
                     this.flushPackets(0L);
                  }
                  break;
               case DELAY:
                  this.flushPackets(this.getCurrentDelay());
            }
         } else {
            this.flushPackets(0L);
         }
      }
   }

   private void flushPackets(long longValue) {
      if (!this.packetQueue.isEmpty()) {
         long longValue2 = System.currentTimeMillis();

         Tuple tuple;
         while ((tuple = this.packetQueue.peek()) != null) {
            Packet packet = (Packet)tuple.getFirst();
            long longValue3 = (Long)tuple.getSecond();
            if (longValue2 - longValue3 < longValue) {
               break;
            }

            if (minecraft.getNetHandler() != null) {
               minecraft.getNetHandler().m(packet);
               this.serverState.handlePacket(packet);
            }

            this.packetQueue.poll();
         }

         this.lastFlushTime = longValue2;
      }
   }

   public enum FlushAction implements DisplayNameProvider {
      ATTACK_DAMAGE("Attack damage"),
      RIGHT_CLICK("Right click"),
      DIGGING("Digging"),
      EXIT_TARGET_RANGE("Exit target range");

      private final String name;

      @Override
      public String displayName() {
         return this.name;
      }

      @Generated
      FlushAction(String text) {
         this.name = text;
      }
   }

   public enum Mode implements DisplayNameProvider {
      NORMAL("Normal"),
      PULSE("Pulse"),
      DELAY("Delay");

      private final String displayName;

      @Generated
      @Override
      public String displayName() {
         return this.displayName;
      }

      @Generated
      Mode(String text) {
         this.displayName = text;
      }
   }
}
