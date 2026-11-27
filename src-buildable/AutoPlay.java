import com.moon.events.subscription.Subscribe;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import net.minecraft.event.ClickEvent;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.S02PacketChat;
import net.minecraft.util.IChatComponent;

public class AutoPlay extends Module {
   private final Queue<String> chatQueue = new ConcurrentLinkedQueue<>();

   public AutoPlay(String text, String text2, String text3, ModuleCategory moduleCategory) {
      super(text, text2, text3, moduleCategory);
   }

   @Subscribe
   public void onPacket(PacketEvent packetEvent) {
      Packet packet = packetEvent.getPacket();
      if (!this.chatQueue.isEmpty()) {
         String text = this.chatQueue.poll();
         if (text != null) {
            NetworkUtils.sendChatMessage(text);
         }
      }

      if (!packetEvent.isOutgoing() && packet instanceof S02PacketChat) {
         IChatComponent iChatComponent = ((S02PacketChat)packet).getChatComponent();
         if (iChatComponent != null && iChatComponent.azV().toLowerCase().contains("click") && iChatComponent.azV().toLowerCase().contains("play")) {
            for (IChatComponent iChatComponent2 : iChatComponent) {
               if (iChatComponent2.getChatStyle() != null) {
                  ClickEvent clickEvent = iChatComponent2.getChatStyle().getChatClickEvent();
                  if (clickEvent != null && clickEvent.getAction() == ClickEvent.Action.RUN_COMMAND && clickEvent.getValue() != null) {
                     String text2 = clickEvent.getValue().trim();
                     if (text2.toLowerCase().startsWith("/play ")) {
                        if (!this.chatQueue.contains(text2)) {
                           MoonClient.getInstance()
                              .getNotifications()
                              .add(Notification.builder().title("Auto Play").message("Sending you to a new game.").type(NotificationType.INFO).duration(5000L).build());
                           this.chatQueue.add(text2);
                        }
                        break;
                     }
                  }
               }
            }
         }
      }
   }
}
