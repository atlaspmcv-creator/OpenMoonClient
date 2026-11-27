import com.moon.events.subscription.Subscribe;
import net.minecraft.entity.player.EntityPlayer;

public class MiddleClickFriends extends Module {
   public MiddleClickFriends(String text, String text2, String text3, ModuleCategory moduleCategory) {
      super(text, text2, text3, moduleCategory);
   }

   @Subscribe
   public void onMouse(MouseEvent mouseEvent) {
      if (mouseEvent.getButton() == 2 && mouseEvent.isPressed() && minecraft.objectMouseOver != null && minecraft.objectMouseOver.entityHit instanceof EntityPlayer player) {
         String text = player.getName();
         FriendManager friendManager = MoonClient.getInstance().getFriendManager();
         if (friendManager.isFriend(player)) {
            friendManager.remove(text);
            ChatUtils.sendMessage("<red>Removed " + text + " as a friend!");
         } else {
            friendManager.add(text, "");
            ChatUtils.sendMessage("<green>Added " + text + " as a friend.");
         }
      }
   }
}
