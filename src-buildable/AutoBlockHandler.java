import lombok.Generated;
import net.minecraft.client.Minecraft;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.item.ItemSword;

public abstract class AutoBlockHandler {
   protected static final Minecraft minecraft = Minecraft.getMinecraft();
   protected KillAura killAura;

   public abstract void onPacket(PacketEvent packetEvent);

   public abstract void onUpdate(UpdateEvent updateEvent);

   public abstract void reset();

   public abstract void disable();

   public abstract void unblock();

   public abstract void reblock();

   public boolean isHoldingSword() {
      return minecraft.thePlayer != null && minecraft.thePlayer.getHeldItem() != null && minecraft.thePlayer.getHeldItem().getItem() instanceof ItemSword;
   }

   protected void pressUseKey() {
      int value = minecraft.gameSettings.keyBindUseItem.getKeyCode();
      KeyBinding.setKeyBindState(value, true);
   }

   protected void releaseUseKey() {
      int value = minecraft.gameSettings.keyBindUseItem.getKeyCode();
      KeyBinding.setKeyBindState(value, false);
   }

   @Generated
   public KillAura getKillAura() {
      return this.killAura;
   }

   @Generated
   public AutoBlockHandler setKillAura(KillAura killAura2) {
      this.killAura = killAura2;
      return this;
   }
}
