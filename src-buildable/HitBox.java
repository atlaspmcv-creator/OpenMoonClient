import com.moon.events.subscription.Subscribe;
import net.minecraft.network.play.client.C02PacketUseEntity;
import net.minecraft.util.MathHelper;

public class HitBox extends Module {
   private final FloatSetting expansion = FloatSetting.builder("expansion").range("Expansion", 0.0F, 0.0F, 1.0F, 0.01F).build();
   public final BooleanSetting spoofVector = BooleanSetting.builder("spoof-vector").defaultValue("Spoof hit-vector", true).build();

   public HitBox(String text, String text2, String text3, ModuleCategory moduleCategory) {
      super(text, text2, text3, moduleCategory);
   }

   @Subscribe
   public void onHitBox(HitBoxEvent hitBoxEvent) {
      hitBoxEvent.setExpansion(hitBoxEvent.getExpansion() + this.expansion.getValue());
   }

   @Subscribe
   public void onPacket(PacketEvent packetEvent) {
      if (packetEvent.isOutgoing() && packetEvent.getPacket() instanceof C02PacketUseEntity c02PacketUseEntity) {
         if (!this.spoofVector.getValue() || c02PacketUseEntity.ank() != C02PacketUseEntity.Action.INTERACT_AT) {
            return;
         }

         c02PacketUseEntity.getHitVec().xCoord = MathHelper.P(c02PacketUseEntity.getHitVec().xCoord, -0.4F, 0.4F);
         c02PacketUseEntity.getHitVec().yCoord = MathHelper.P(c02PacketUseEntity.getHitVec().yCoord, 0.01F, 1.9F);
         c02PacketUseEntity.getHitVec().zCoord = MathHelper.P(c02PacketUseEntity.getHitVec().zCoord, -0.4F, 0.4F);
      }
   }
}
