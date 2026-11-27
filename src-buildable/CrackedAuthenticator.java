import net.minecraft.client.Minecraft;
import net.minecraft.util.Session;

public class CrackedAuthenticator implements Authenticator {
   @Override
   public void authenticate(Account account) {
      Session session = new Session(account.getData().name(), "", "", "mojang");
      Minecraft.getMinecraft().a(session);
      MoonClient.getInstance().setAccount(account);
      MoonClient.getInstance()
         .getNotifications()
         .add(
            Notification.builder()
               .title("Account Manager")
               .message("Successfully logged into account with name " + session.getUsername())
               .type(NotificationType.SUCCESS)
               .duration(3000L)
               .build()
         );
   }
}
