import net.kyori.adventure.text.minimessage.MiniMessage;
import net.kyori.adventure.text.serializer.gson.GsonComponentSerializer;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.IChatComponent;

public class ChatUtils {
   private static final Minecraft minecraft = Minecraft.getMinecraft();
   private static final MiniMessage miniMessage = MiniMessage.miniMessage();
   private static final GsonComponentSerializer gsonSerializer = GsonComponentSerializer.colorDownsamplingGson();

   public static void sendMessage(String text) {
      String text2 = "<aqua><bold>Moon Client</bold><aqua> <gray><bold>»</bold> <white>" + text;
      Minecraft.getMinecraft().h(() -> {
         if (minecraft.thePlayer != null) {
            minecraft.thePlayer.addChatMessage(IChatComponent.Serializer.jsonToComponent((String)gsonSerializer.serialize(miniMessage.deserialize(text2))));
         }
      });
   }

   public static void sendIrcMessage(String text) {
      String text2 = "<aqua><bold>IRC</bold><aqua> <gray><bold>»</bold> <white>" + text;
      Minecraft.getMinecraft().h(() -> {
         if (minecraft.thePlayer != null) {
            minecraft.thePlayer.addChatMessage(IChatComponent.Serializer.jsonToComponent((String)gsonSerializer.serialize(miniMessage.deserialize(text2))));
         }
      });
   }

   public static void sendRawMessage(String text) {
      String text2 = "§b§lMoon Client §7§l» §f" + text;
      Minecraft.getMinecraft().h(() -> {
         if (minecraft.thePlayer != null) {
            minecraft.thePlayer.addChatMessage(new ChatComponentText(text2));
         }
      });
   }
}
