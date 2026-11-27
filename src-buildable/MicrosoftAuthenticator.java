import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import net.minecraft.client.Minecraft;
import net.minecraft.util.Session;

public class MicrosoftAuthenticator implements Authenticator {
   private final ExecutorService service = Executors.newSingleThreadExecutor();

   @Override
   public void authenticate(Account account) {
      if (account.getData() instanceof MicrosoftAccountData microsoftAccountData) {
         this.service
            .submit(
               () -> {
                  boolean flag = this.loginWithAccessToken(account, microsoftAccountData.getAccessToken());
                  boolean flag2 = false;
                  if (!flag) {
                     flag2 = this.loginWithRefreshToken(account, microsoftAccountData);
                  }

                  if (!flag2 && !flag) {
                     AccountLoginManager.microsoftAuthGateway
                        .login(
                           false,
                           "",
                           var2xx -> {
                              if (var2xx != null) {
                                 String text = var2xx.getAccessToken();
                                 String text2 = var2xx.getRefreshToken();
                                 microsoftAccountData.setRefreshToken(text2);
                                 microsoftAccountData.setAccessToken(text);
                                 Session session = Minecraft.getMinecraft().JS();
                                 microsoftAccountData.setName(session.getUsername());
                                 MoonClient.getInstance().setAccount(account);
                                 MoonClient.getInstance()
                                    .getNotifications()
                                    .add(
                                       Notification.builder()
                                          .title("Account Manager")
                                          .message("Successfully logged into account with name " + account.getData().name())
                                          .type(NotificationType.SUCCESS)
                                          .duration(3000L)
                                          .build()
                                    );
                              } else {
                                 MoonClient.getInstance()
                                    .getNotifications()
                                    .add(
                                       Notification.builder()
                                          .title("Account Manager")
                                          .message("Failed logging into account with name " + account.getData().name())
                                          .type(NotificationType.SUCCESS)
                                          .duration(3000L)
                                          .build()
                                    );
                              }
                           }
                        );
                  }
               }
            );
      }
   }

   private boolean loginWithAccessToken(Account account, String text) {
      try {
         MinecraftAccountProfile minecraftAccountProfile = MicrosoftAuth.requestMinecraftProfile(new AccountTokens("", text, ""));
         Session session = new Session(minecraftAccountProfile.getUsername(), minecraftAccountProfile.getUuid().toString(), minecraftAccountProfile.getTokens().getAccessToken(), "mojang");
         Minecraft.getMinecraft().a(session);
         MoonClient.getInstance().getLogger().info("Successfully logged in to account " + session.getUsername() + " from access token");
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
         return true;
      } catch (Exception exception) {
         exception.printStackTrace();
         return false;
      }
   }

   private boolean loginWithRefreshToken(Account account, MicrosoftAccountData microsoftAccountData) {
      try {
         OAuthTokenResponse oAuthTokenResponse = MicrosoftAuth.refreshAccessToken(microsoftAccountData.getRefreshToken());
         XboxUserTokenResponse xboxUserTokenResponse = MicrosoftAuth.requestXboxUserToken(oAuthTokenResponse, false);
         XstsTokenResponse xstsTokenResponse = MicrosoftAuth.requestXstsToken(xboxUserTokenResponse);
         MinecraftAccessTokenResponse minecraftAccessTokenResponse = MicrosoftAuth.requestMinecraftAccessToken(xstsTokenResponse.getDisplayClaims().getXui()[0].getUhs(), xstsTokenResponse.getToken());
         MinecraftAccountProfile minecraftAccountProfile = MicrosoftAuth.requestMinecraftProfile(new AccountTokens(oAuthTokenResponse.getAccessToken(), minecraftAccessTokenResponse.getAccessToken(), oAuthTokenResponse.getRefreshToken()));
         Session session = new Session(minecraftAccountProfile.getUsername(), minecraftAccountProfile.getUuid().toString(), minecraftAccountProfile.getTokens().getAccessToken(), "mojang");
         MoonClient.getInstance().setAccount(account);
         Minecraft.getMinecraft().a(session);
         MoonClient.getInstance().getLogger().info("Successfully logged in to account " + session.getUsername() + " from refresh token");
         microsoftAccountData.setRefreshToken(oAuthTokenResponse.getRefreshToken());
         microsoftAccountData.setAccessToken(minecraftAccessTokenResponse.getAccessToken());
         MoonClient.getInstance()
            .getNotifications()
            .add(
               Notification.builder()
                  .title("Account Manager")
                  .message("Successfully logged into account with name " + microsoftAccountData.name())
                  .type(NotificationType.SUCCESS)
                  .duration(3000L)
                  .build()
            );
         return true;
      } catch (Exception exception) {
         exception.printStackTrace();
         return false;
      }
   }
}
