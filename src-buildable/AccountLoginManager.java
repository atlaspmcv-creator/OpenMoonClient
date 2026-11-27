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
   public static final MicrosoftAuthGateway bl = new MicrosoftAuthGateway();
   private static final Minecraft bm = Minecraft.getMinecraft();
   private static final String bn = "https://api.mojang.com/users/profiles/minecraft/%s";

   private AccountLoginManager() {
   }

   public static void a(String text, boolean flag) {
      Account account = AccountFactory.i(text);
      if (flag) {
         MoonClient.getInstance().getAccountList().b(account);
         MoonClient.getInstance().setAccount(account);
         a("Successfully added account with name " + text, NotificationType.SUCCESS);
      } else {
         account.aN();
         MoonClient.getInstance().setAccount(null);
      }
   }

   public static void a(String text, boolean flag, Runnable runnable, Runnable runnable2) {
      MoonClient.getInstance().getExecutor().submit(() -> {
         if (!text.isEmpty() && !m(text)) {
            runnable.run();
         } else {
            bl.a(!text.isEmpty(), text, var2xx -> {
               a(var2xx, flag, "microsoft");
               runnable2.run();
            });
         }
      });
   }

   public static void a(boolean flag, Runnable runnable) {
      if (g.aSI()) {
         bm.toggleFullscreen();
      }

      Thread thread = new Thread(() -> {
         File[] fileArray = FileDialogUtils.chooseFiles("Select cookie file", flag);
         if (fileArray != null && fileArray.length != 0) {
            for (File file : flag ? fileArray : new File[]{fileArray[0]}) {
               try {
                  CookieData cookieData = CookieFileParser.b(file);
                  if (cookieData == null) {
                     runnable.run();
                     return;
                  }

                  bl.a(var2xx -> {
                     a(var2xx, flag, "account");
                     runnable.run();
                  });
                  MicrosoftAuth.a(cookieData);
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

   private static void a(AccountTokens accountTokens, boolean flag, String text) {
      if (accountTokens == null) {
         a(flag ? "Failed to add account (invalid credentials)" : "Failed to log into account (invalid credentials)", NotificationType.ERROR);
      } else {
         Session session = bm.getSession();
         if (flag) {
            Account account = AccountFactory.a(session.getUsername(), accountTokens.aX(), accountTokens.aW());
            MoonClient.getInstance().setAccount(account);
            MoonClient.getInstance().getAccountList().b(account);
         } else {
            MoonClient.getInstance().setAccount(null);
         }

         a(
            flag ? "Successfully added " + text + " with name " + session.getUsername() : "Successfully logged into account with name " + session.getUsername(),
            NotificationType.SUCCESS
         );
      }
   }

   private static boolean m(String text) {
      try {
         HttpRequest httpRequest = HttpRequest.newBuilder()
            .uri(URI.create(String.format("https://api.mojang.com/users/profiles/minecraft/%s", text)))
            .headers("Content-Type", "application/json", "Accept", "application/json")
            .timeout(Duration.ofSeconds(15L))
            .build();
         HttpResponse httpResponse = MicrosoftAuth.bJ.send(httpRequest, BodyHandlers.ofString());
         int value = httpResponse.statusCode();
         return value != 400 && value != 200;
      } catch (Exception exception) {
         return false;
      }
   }

   private static void a(String text, NotificationType notificationType) {
      MoonClient.getInstance().getNotifications().a(Notification.rK().ar("Account Manager").as(text).a(notificationType).j(3000L).rT());
   }

   static {
      bl.bm();
   }
}
