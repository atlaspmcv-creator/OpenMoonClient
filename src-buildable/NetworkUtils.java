import net.minecraft.client.Minecraft;
import net.minecraft.network.play.client.C03PacketPlayer;

public class NetworkUtils {
   private static final Minecraft aac = Minecraft.getMinecraft();

   public static void sendJumpBypass() {
      aac.thePlayer
         .sendQueue
         .addToSendQueue(new C03PacketPlayer.C04PacketPlayerPosition(aac.thePlayer.posX, aac.thePlayer.posY + 4.0, aac.thePlayer.posZ, false));
      aac.thePlayer.sendQueue.addToSendQueue(new C03PacketPlayer.C04PacketPlayerPosition(aac.thePlayer.posX, aac.thePlayer.posY, aac.thePlayer.posZ, false));
      aac.thePlayer.sendQueue.addToSendQueue(new C03PacketPlayer.C04PacketPlayerPosition(aac.thePlayer.posX, aac.thePlayer.posY, aac.thePlayer.posZ, true));
      aac.thePlayer
         .sendQueue
         .addToSendQueue(new C03PacketPlayer.C04PacketPlayerPosition(aac.thePlayer.posX, aac.thePlayer.posY + 0.42F, aac.thePlayer.posZ, true));
   }

   public static void sendChatMessage(String text) {
      Minecraft.getMinecraft().h(() -> {
         if (aac.thePlayer != null) {
            aac.thePlayer.sendChatMessage(text);
         }
      });
   }
}
