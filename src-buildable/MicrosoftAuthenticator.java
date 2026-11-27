import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import net.minecraft.client.Minecraft;
import net.minecraft.util.Session;

public class MicrosoftAuthenticator implements Authenticator {
   private final ExecutorService service = Executors.newSingleThreadExecutor();

   @Override
   public void c(Account account) {
      if (account.aP() instanceof MicrosoftAccountData microsoftAccountData) {
         this.service
            .submit(
               () -> {
                  boolean flag = this.a(account, microsoftAccountData.aX());
                  boolean flag2 = false;
                  if (!flag) {
                     flag2 = this.a(account, microsoftAccountData);
                  }

                  if (!flag2 && !flag) {
                     AccountLoginManager.bl
                        .a(
                           false,
                           "",
                           var2xx -> {
                              if (var2xx != null) {
                                 String text = var2xx.aX();
                                 String text2 = var2xx.aW();
                                 microsoftAccountData.k(text2);
                                 microsoftAccountData.l(text);
                                 Session session = Minecraft.getMinecraft().JS();
                                 microsoftAccountData.j(session.getUsername());
                                 MoonClient.getInstance().setAccount(account);
                                 MoonClient.getInstance()
                                    .getNotifications()
                                    .a(
                                       Notification.rK()
                                          .ar("Account Manager")
                                          .as("Successfully logged into account with name " + account.aP().name())
                                          .a(NotificationType.SUCCESS)
                                          .j(3000L)
                                          .rT()
                                    );
                              } else {
                                 MoonClient.getInstance()
                                    .getNotifications()
                                    .a(
                                       Notification.rK()
                                          .ar("Account Manager")
                                          .as("Failed logging into account with name " + account.aP().name())
                                          .a(NotificationType.SUCCESS)
                                          .j(3000L)
                                          .rT()
                                    );
                              }
                           }
                        );
                  }
               }
            );
      }
   }

   private boolean a(Account account, String text) {
      try {
         MinecraftAccountProfile minecraftAccountProfile = MicrosoftAuth.a(new AccountTokens("", text, ""));
         Session session = new Session(minecraftAccountProfile.aD(), minecraftAccountProfile.bL().toString(), minecraftAccountProfile.bM().aX(), "mojang");
         Minecraft.getMinecraft().a(session);
         MoonClient.getInstance().getLogger().info("Successfully logged in to account " + session.getUsername() + " from access token");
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
         return true;
      } catch (Exception exception) {
         exception.printStackTrace();
         return false;
      }
   }

   private boolean a(Account account, MicrosoftAccountData microsoftAccountData) {
      try {
         OAuthTokenResponse oAuthTokenResponse = MicrosoftAuth.q(microsoftAccountData.aW());
         XboxUserTokenResponse xboxUserTokenResponse = MicrosoftAuth.a(oAuthTokenResponse, false);
         XstsTokenResponse xstsTokenResponse = MicrosoftAuth.a(xboxUserTokenResponse);
         MinecraftAccessTokenResponse minecraftAccessTokenResponse = MicrosoftAuth.b(xstsTokenResponse.bI().bJ()[0].bK(), xstsTokenResponse.bH());
         MinecraftAccountProfile minecraftAccountProfile = MicrosoftAuth.a(new AccountTokens(oAuthTokenResponse.aX(), minecraftAccessTokenResponse.aX(), oAuthTokenResponse.aW()));
         Session session = new Session(minecraftAccountProfile.aD(), minecraftAccountProfile.bL().toString(), minecraftAccountProfile.bM().aX(), "mojang");
         MoonClient.getInstance().setAccount(account);
         Minecraft.getMinecraft().a(session);
         MoonClient.getInstance().getLogger().info("Successfully logged in to account " + session.getUsername() + " from refresh token");
         microsoftAccountData.k(oAuthTokenResponse.aW());
         microsoftAccountData.l(minecraftAccessTokenResponse.aX());
         MoonClient.getInstance()
            .getNotifications()
            .a(
               Notification.rK()
                  .ar("Account Manager")
                  .as("Successfully logged into account with name " + microsoftAccountData.name())
                  .a(NotificationType.SUCCESS)
                  .j(3000L)
                  .rT()
            );
         return true;
      } catch (Exception exception) {
         exception.printStackTrace();
         return false;
      }
   }
}
