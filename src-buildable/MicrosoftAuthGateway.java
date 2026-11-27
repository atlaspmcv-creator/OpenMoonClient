import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.util.function.Consumer;
import net.minecraft.client.Minecraft;
import net.minecraft.util.Session;

public class MicrosoftAuthGateway {
   public static final String bQ = "https://login.live.com/oauth20_authorize.srf?client_id=54fd49e4-2103-4044-9603-2b028c814ec3&response_type=code&scope=XboxLive.signin%20XboxLive.offline_access&redirect_uri=http://localhost:42000&prompt=select_account";
   private static final String bR = "error=access_denied&error_description=The user has denied access to the scope requested by the client application.";
   private HttpServer gateway;
   private boolean setUsername;
   private String username;
   private Consumer<AccountTokens> consumer;

   public void bm() {
      try {
         this.gateway = HttpServer.create(new InetSocketAddress("localhost", 42000), 0);
         this.bn();
         this.gateway.start();
      } catch (java.io.IOException iOException) {
         throw new RuntimeException(iOException);
      }
   }

   private void bn() {
      this.gateway.createContext("/", httpExchange -> {
         MoonClient.getInstance().getLogger().info("Trying to log in to account received through gateway");
         byte[] byteValueArray = "Successfully authenticated! You can now close this window".getBytes();

         try {
            AccountTokens accountTokens = this.s(httpExchange.getRequestURI().getQuery());
            if (this.setUsername) {
               System.out.println("Setting username to " + this.username);
               this.b(accountTokens, this.username);
               this.setUsername = false;
               this.username = "";
            }

            MinecraftAccountProfile minecraftAccountProfile = this.b(accountTokens);
            Session session = new Session(minecraftAccountProfile.aD(), minecraftAccountProfile.bL().toString(), minecraftAccountProfile.bM().aX(), "mojang");
            Minecraft.getMinecraft().a(session);
            MoonClient.getInstance().getLogger().info("Successfully logged in to account " + session.getUsername());
            this.consumer.accept(accountTokens);
         } catch (Exception exception) {
            exception.printStackTrace();
            byteValueArray = "An error occurred while trying to authenticate you, please try again later or check your credentials".getBytes();
            MoonClient.getInstance().getLogger().error("Failed to log in to account with token " + httpExchange.getRequestURI().getQuery(), new Object[]{exception});
            this.consumer.accept(null);
         }

         httpExchange.sendResponseHeaders(200, byteValueArray.length);
         httpExchange.getResponseBody().write(byteValueArray);
      });
   }

   private AccountTokens s(String text) {
      try {
         if (text != null && text.startsWith("code=")) {
            OAuthTokenResponse oAuthTokenResponse = MicrosoftAuth.p(text.replace("code=", ""));
            XboxUserTokenResponse xboxUserTokenResponse = MicrosoftAuth.a(oAuthTokenResponse, false);
            XstsTokenResponse xstsTokenResponse = MicrosoftAuth.a(xboxUserTokenResponse);
            MinecraftAccessTokenResponse minecraftAccessTokenResponse = MicrosoftAuth.b(xstsTokenResponse.bI().bJ()[0].bK(), xstsTokenResponse.bH());
            return new AccountTokens(oAuthTokenResponse.aX(), minecraftAccessTokenResponse.aX(), oAuthTokenResponse.aW());
         } else {
            throw new IllegalStateException("query=" + text);
         }
      } catch (Exception exception) {
         exception.printStackTrace();
         throw new RuntimeException(exception);
      }
   }

   private MinecraftAccountProfile b(AccountTokens accountTokens) {
      try {
         return MicrosoftAuth.a(accountTokens);
      } catch (IOException | InterruptedException exception) {
         exception.printStackTrace();
         return null;
      }
   }

   private void b(AccountTokens accountTokens, String text) {
      try {
         MicrosoftAuth.a(accountTokens, text);
      } catch (IOException | InterruptedException exception) {
         exception.printStackTrace();
      }
   }

   public void a(boolean flag, String text, Consumer<AccountTokens> consumer2) {
      if (!BrowserUtils.openUrl(
         "https://login.live.com/oauth20_authorize.srf?client_id=54fd49e4-2103-4044-9603-2b028c814ec3&response_type=code&scope=XboxLive.signin%20XboxLive.offline_access&redirect_uri=http://localhost:42000&prompt=select_account"
      )) {
         MoonClient.getInstance()
            .getLogger()
            .error(
               "Failed to open a browser, open this url manually: https://login.live.com/oauth20_authorize.srf?client_id=54fd49e4-2103-4044-9603-2b028c814ec3&response_type=code&scope=XboxLive.signin%20XboxLive.offline_access&redirect_uri=http://localhost:42000&prompt=select_account"
            );
      }

      this.setUsername = flag;
      this.username = text;
      this.consumer = consumer2;
   }

   public void a(Consumer<AccountTokens> consumer2) {
      this.setUsername = false;
      this.username = "";
      this.consumer = consumer2;
   }
}
