import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpResponse.BodyHandlers;
import java.time.Duration;
import net.minecraft.client.Minecraft;
import net.minecraft.util.Session;
import org.lwjgl.opengl.g;

public final class AccountLoginManager {
   public static final MicrosoftAuthGateway microsoftAuthGateway = new MicrosoftAuthGateway();
   private static final Minecraft minecraft = Minecraft.getMinecraft();
   private static final String profileUrl = "https://api.mojang.com/users/profiles/minecraft/%s";

   private AccountLoginManager() {
   }

   public static void setAccount(String text, boolean flag) {
      Account account = AccountFactory.createCrackedAccount(text);
      if (flag) {
         MoonClient.getInstance().getAccountList().add(account);
         MoonClient.getInstance().setAccount(account);
         notify("Successfully added account with name " + text, NotificationType.SUCCESS);
      } else {
         account.authenticate();
         MoonClient.getInstance().setAccount(null);
      }
   }

   public static void loginAccount(String text, boolean flag, Runnable runnable, Runnable runnable2) {
      MoonClient.getInstance().getExecutor().submit(() -> {
         if (!text.isEmpty() && !isNameAvailable(text)) {
            runnable.run();
         } else {
            microsoftAuthGateway.login(!text.isEmpty(), text, var2xx -> {
               handleLoginResult(var2xx, flag, "microsoft");
               runnable2.run();
            });
         }
      });
   }

   public static void loginWithCookies(boolean flag, Runnable runnable) {
      if (g.aSI()) {
         minecraft.toggleFullscreen();
      }

      Thread thread = new Thread(() -> {
         File[] fileArray = FileDialogUtils.chooseFiles("Select cookie file", flag);
         if (fileArray != null && fileArray.length != 0) {
            for (File file : flag ? fileArray : new File[]{fileArray[0]}) {
               try {
                  CookieData cookieData = CookieFileParser.parse(file);
                  if (cookieData == null) {
                     runnable.run();
                     return;
                  }

                  microsoftAuthGateway.loginSilently(var2xx -> {
                     handleLoginResult(var2xx, flag, "account");
                     runnable.run();
                  });
                  MicrosoftAuth.loginWithCookie(cookieData);
               } catch (IOException | InterruptedException exception) {
                  exception.printStackTrace();
                  runnable.run();
               }
            }
         } else {
            runnable.run();
         }
      }, "Moon x Adapt Cookie File Chooser");
      thread.setDaemon(true);
      thread.start();
   }

   private static void handleLoginResult(AccountTokens accountTokens, boolean flag, String text) {
      if (accountTokens == null) {
         notify(flag ? "Failed to add account (invalid credentials)" : "Failed to log into account (invalid credentials)", NotificationType.ERROR);
      } else {
         Session session = minecraft.getSession();
         if (flag) {
            Account account = AccountFactory.createMicrosoftAccount(session.getUsername(), accountTokens.getAccessToken(), accountTokens.getRefreshToken());
            MoonClient.getInstance().setAccount(account);
            MoonClient.getInstance().getAccountList().add(account);
         } else {
            MoonClient.getInstance().setAccount(null);
         }

         notify(
            flag ? "Successfully added " + text + " with name " + session.getUsername() : "Successfully logged into account with name " + session.getUsername(),
            NotificationType.SUCCESS
         );
      }
   }

   private static boolean isNameAvailable(String text) {
      try {
         HttpRequest httpRequest = HttpRequest.newBuilder()
            .uri(URI.create(String.format("https://api.mojang.com/users/profiles/minecraft/%s", text)))
            .headers("Content-Type", "application/json", "Accept", "application/json")
            .timeout(Duration.ofSeconds(15L))
            .build();
         HttpResponse httpResponse = MicrosoftAuth.httpClient.send(httpRequest, BodyHandlers.ofString());
         int value = httpResponse.statusCode();
         return value != 400 && value != 200;
      } catch (Exception exception) {
         return false;
      }
   }

   private static void notify(String text, NotificationType notificationType) {
      MoonClient.getInstance().getNotifications().add(Notification.builder().title("Account Manager").message(text).type(notificationType).duration(3000L).build());
   }

   static {
      microsoftAuthGateway.startGateway();
   }
}
