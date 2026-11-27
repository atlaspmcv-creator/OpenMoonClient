import com.moon.events.subscription.Subscribe;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;
import lombok.Generated;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.network.play.server.S0BPacketAnimation;
import net.minecraft.network.play.server.S0CPacketSpawnPlayer;
import net.minecraft.network.play.server.S14PacketEntity;
import net.minecraft.network.play.server.S29PacketSoundEffect;

public class AntiBot extends Module {
   public final MultiSelectSetting<AntiBot.Verification> verifications = MultiSelectSetting.builder("verifications", AntiBot.Verification.class)
      .defaults("Verifications", AntiBot.Verification.SOUND, AntiBot.Verification.TICKS_EXISTED)
      .build();
   public final EnumSetting<AntiBot.PingMode> pingMode = EnumSetting.builder("ping-mode", AntiBot.PingMode.class)
      .defaultValue("Ping mode", AntiBot.PingMode.NORMAL)
      .visibility(() -> this.verifications.isSelected(AntiBot.Verification.PING))
      .build();
   private static final long eu = TimeUnit.SECONDS.toMillis(5L);
   private final Map<Integer, BotCheckData> ev = new HashMap<>();
   private final Map<UUID, Integer> ew = new HashMap<>();
   private final Stopwatch ex = new Stopwatch();

   public AntiBot(String text, String text2, String text3, ModuleCategory moduleCategory) {
      super(text, text2, text3, moduleCategory);
   }

   public boolean r(int value) {
      BotCheckData botCheckData = this.a(null, value, false);
      if (botCheckData == null) {
         return false;
      }

      long longValue = System.currentTimeMillis() - botCheckData.getFirstSeen();
      if (this.verifications.isSelected(AntiBot.Verification.PING)) {
         boolean flag = botCheckData.getPing() != 0L;
         if (!flag && this.pingMode.getValue() == AntiBot.PingMode.NORMAL) {
            return true;
         }

         if (flag && this.pingMode.getValue() == AntiBot.PingMode.INVERTED) {
            return true;
         }
      }

      if (this.verifications.isSelected(AntiBot.Verification.ARMOR) && mc.theWorld.getEntityByID(value) instanceof EntityLivingBase entity) {
         return entity.getTotalArmorValue() == 0;
      } else if (this.verifications.isSelected(AntiBot.Verification.SOUND) && !botCheckData.hasHeardSound()) {
         return true;
      } else if (this.verifications.isSelected(AntiBot.Verification.SWING) && botCheckData.getSwingCount() == 0) {
         return true;
      } else {
         return this.verifications.isSelected(AntiBot.Verification.TICKS_EXISTED) && longValue < eu
            ? true
            : this.verifications.isSelected(AntiBot.Verification.MOVEMENT) && !botCheckData.hasMoved();
      }
   }

   private void a(UUID uUID, int value, double doubleValue) {
      long longValue = System.currentTimeMillis();
      BotCheckData botCheckData = new BotCheckData(longValue, value, doubleValue);
      this.ev.put(value, botCheckData);
      if (uUID != null) {
         this.ew.put(uUID, value);
      }
   }

   private BotCheckData a(@Nullable UUID uUID, int value, boolean flag) {
      if (flag && !this.ev.containsKey(value)) {
         this.a(uUID, value, 100.0);
      }

      return this.ev.get(value);
   }

   private BotCheckData a(@Nullable UUID uUID, int value) {
      return this.a(uUID, value, true);
   }

   @Nullable
   private BotCheckData b(UUID uUID) {
      if (!this.ew.containsKey(uUID)) {
         return null;
      }

      int value = this.ew.get(uUID);
      return this.a(null, value);
   }

   @Override
   public void onDisable() {
      this.ev.clear();
      this.ew.clear();
   }

   @Subscribe
   public void onTick(TickEvent tickEvent) {
      if (tickEvent.getPhase() == TickEvent.a.PRE && mc.thePlayer != null && mc.theWorld != null) {
         if (this.ex.checkAndReset(250L)) {
            ;
         }
      }
   }

   @Subscribe
   public void a(PlayerInfoEvent playerInfoEvent) {
      BotCheckData botCheckData = this.b(playerInfoEvent.getGameProfile().getId());
      if (botCheckData != null) {
         botCheckData.setPing(playerInfoEvent.getTimestamp());
      }
   }

   @Subscribe
   public void onPacket(PacketEvent packetEvent) {
      if (!packetEvent.isOutgoing()) {
         if (packetEvent.getPacket() instanceof S0CPacketSpawnPlayer s0CPacketSpawnPlayer) {
            double doubleValue = mc.thePlayer.getDistance(s0CPacketSpawnPlayer.getX(), s0CPacketSpawnPlayer.getY(), s0CPacketSpawnPlayer.getZ());
            this.a(s0CPacketSpawnPlayer.getPlayer(), s0CPacketSpawnPlayer.getEntityID(), doubleValue);
         } else if (packetEvent.getPacket() instanceof S0BPacketAnimation s0BPacketAnimation) {
            BotCheckData botCheckData = this.a(null, s0BPacketAnimation.getEntityID());
            botCheckData.recordSwing();
         } else if (packetEvent.getPacket() instanceof S29PacketSoundEffect s29PacketSoundEffect) {
            mc.addScheduledTask(() -> {
               String text = s29PacketSoundEffect.getSoundName();
               if (text.startsWith("step.")) {
                  for (EntityPlayer player : mc.theWorld.playerEntities) {
                     BotCheckData botCheckData2 = this.a(player.getUniqueID(), player.getEntityId());
                     if (player.getEntityId() != mc.thePlayer.getEntityId() && !botCheckData2.hasHeardSound()) {
                        double doubleValue2 = player.getDistance(s29PacketSoundEffect.getX(), s29PacketSoundEffect.getY(), s29PacketSoundEffect.getZ());
                        if (doubleValue2 <= 1.0) {
                           botCheckData2.recordSound();
                        }
                     }
                  }
               }
            });
         } else if (packetEvent.getPacket() instanceof S14PacketEntity.S15PacketEntityRelMove s15PacketEntityRelMove) {
            BotCheckData botCheckData3 = this.a(null, s15PacketEntityRelMove.fx());
            botCheckData3.recordMovement();
         }
      }
   }

   public enum PingMode implements DisplayNameProvider {
      NORMAL("Normal"),
      INVERTED("Inverted");

      private final String name;

      @Override
      public String displayName() {
         return this.name;
      }

      @Generated
      PingMode(String text) {
         this.name = text;
      }
   }

   public enum Verification implements DisplayNameProvider {
      PING("Ping check"),
      SOUND("Sound check"),
      SWING("Require Swing"),
      MOVEMENT("Check Movements"),
      TICKS_EXISTED("Ticks existed"),
      ARMOR("Armor");

      private final String name;

      @Override
      public String displayName() {
         return this.name;
      }

      @Generated
      Verification(String text) {
         this.name = text;
      }
   }
}
