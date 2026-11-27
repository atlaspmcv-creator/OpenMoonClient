import net.minecraft.client.Minecraft;
import net.minecraft.util.Session;

public class CrackedAuthenticator implements Authenticator {
   @Override
   public void c(Account account) {
      Session session = new Session(account.aP().name(), "", "", "mojang");
      Minecraft.getMinecraft().a(session);
      MoonClient.getInstance().setAccount(account);
      MoonClient.getInstance()
         .getNotifications()
         .a(
            Notification.rK()
               .ar("Account Manager")
               .as("Successfully logged into account with name " + session.getUsername())
               .a(NotificationType.SUCCESS)
               .j(3000L)
               .rT()
         );
   }
}
