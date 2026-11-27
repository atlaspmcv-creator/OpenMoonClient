import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.CookieManager;
import java.net.CookiePolicy;
import java.net.URI;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpClient.Version;
import java.net.http.HttpRequest.BodyPublishers;
import java.net.http.HttpRequest.Builder;
import java.net.http.HttpResponse.BodyHandlers;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.util.Tuple;
import org.htmlunit.BrowserVersion;
import org.htmlunit.WebClient;
import org.htmlunit.html.DomElement;
import org.htmlunit.html.HtmlPage;
import org.htmlunit.http.Cookie;
import org.jetbrains.annotations.NotNull;

public class MicrosoftAuth {
   private static final String bF = "54fd49e4-2103-4044-9603-2b028c814ec3";
   private static final String bG = "http://localhost:42000";
   private static final Gson bH = new GsonBuilder().create();
   private static final CookieManager bI = new CookieManager(null, CookiePolicy.ACCEPT_ALL);
   public static final HttpClient bJ = HttpClient.newBuilder().version(Version.HTTP_1_1).build();
   private static final String bK = "Mozilla/5.0 (XboxReplay; XboxLiveAuth/3.0) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/71.0.3578.98 Safari/537.36";
   private static final String bL = "https://login.live.com/oauth20_authorize.srf?redirect_uri=https://sisu.xboxlive.com/connect/oauth/XboxLive&response_type=code&state=LAAAAAEB2OQKA4AphougPWXz6j8KrT_KxS1BLPFjAd7VgjpBw60PmPFt0diwZWZkMzMwZmY5ZjgzNDU2YWEzZTdiMWYyYmQ4NWNkMWMx&client_id=000000004420578E&scope=XboxLive.Signin&lw=1&fl=dob,easi2&xsup=1&cobrandid=8058f65d-ce06-4c30-9559-473c9275a65d";
   private static final String bM = "https://login.microsoftonline.com/consumers/oauth2/v2.0/authorize";
   public static final String bN = "https://login.live.com/oauth20_desktop.srf";
   public static final String bO = "000000004C12AE6F";
   public static final String bP = "service::user.auth.xboxlive.com::MBI_SSL";

   public static void a(CookieData cookieData) throws IOException, InterruptedException {
      o(cookieData.bo());
      b(cookieData);
   }

   public static void o(String text) throws IOException, InterruptedException {
      Builder builder = HttpRequest.newBuilder(
         URI.create(
            "https://login.live.com/oauth20_authorize.srf?redirect_uri=https://sisu.xboxlive.com/connect/oauth/XboxLive&response_type=code&state=LAAAAAEB2OQKA4AphougPWXz6j8KrT_KxS1BLPFjAd7VgjpBw60PmPFt0diwZWZkMzMwZmY5ZjgzNDU2YWEzZTdiMWYyYmQ4NWNkMWMx&client_id=000000004420578E&scope=XboxLive.Signin&lw=1&fl=dob,easi2&xsup=1&cobrandid=8058f65d-ce06-4c30-9559-473c9275a65d"
         )
      );
      builder.setHeader("Accept", "text/html,application/xhtml+xml,application/xml;q=0.9,image/avif,image/webp,*/*;q=0.8");
      builder.setHeader("Accept-Encoding", "gzip, deflate, br");
      builder.setHeader("Accept-Language", "en-US,en;q=0.5");
      builder.setHeader("Cache-Control", "no-cache");
      builder.setHeader("Cookie", text);
      builder.setHeader("Pragma", "no-cache");
      builder.setHeader("Sec-Fetch-Dest", "document");
      builder.setHeader("Sec-Fetch-Mode", "navigate");
      builder.setHeader("Sec-Fetch-Site", "none");
      builder.setHeader("Sec-Fetch-User", "?1");
      builder.setHeader("Upgrade-Insecure-Requests", "1");
      builder.setHeader("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64; rv:105.0) Gecko/20100101 Firefox/105.0");
      HttpResponse httpResponse = bJ.send(builder.build(), BodyHandlers.ofString());
      Optional optional = httpResponse.headers().firstValue("location");
      if (optional.isPresent() && httpResponse.statusCode() == 302) {
         a((String)optional.get(), httpResponse, text);
      }
   }

   public static void b(CookieData cookieData) {
      String text = "https://login.live.com/oauth20_authorize.srf?client_id=54fd49e4-2103-4044-9603-2b028c814ec3&response_type=code&scope=XboxLive.signin%20XboxLive.offline_access&redirect_uri=http://localhost:42000";

      try {
         WebClient webClient = new WebClient(BrowserVersion.FIREFOX);

         label40: {
            try {
               org.htmlunit.CookieManager cookieManager = new org.htmlunit.CookieManager();
               cookieData.bp().forEach((text2, text3) -> cookieManager.addCookie(new Cookie(".live.com", text2, text3)));
               webClient.setCookieManager(cookieManager);
               HtmlPage htmlPage = (HtmlPage)webClient.getPage(text);
               DomElement domElement = htmlPage.getElementById("idBtn_Accept");
               if (domElement != null) {
                  domElement.click();
                  break label40;
               }

               MoonClient.getInstance().getLogger().info("Got page title while logging into cookie account: " + htmlPage.getTitleText());
               MoonClient.getInstance()
                  .getNotifications()
                  .a(
                     Notification.rK()
                        .ar("Account Manager")
                        .as("The account you provided might be locked, cannot log in")
                        .a(NotificationType.ERROR)
                        .j(4000L)
                        .rT()
                  );
            } catch (Throwable throwable) {
               try {
                  webClient.close();
               } catch (Throwable throwable2) {
                  throwable.addSuppressed(throwable2);
               }

               throw throwable;
            }

            webClient.close();
            return;
         }

         webClient.close();
      } catch (ClassCastException classCastException) {
      } catch (Exception exception) {
         MoonClient.getInstance().getLogger().error("Failed to create cookie auth-flow!");
         MoonClient.getInstance().getLogger().error(exception);
         MoonClient.getInstance()
            .getNotifications()
            .a(
               Notification.rK()
                  .ar("Account Manager")
                  .as("Unable to create cookie login auth flow, please create a ticket")
                  .a(NotificationType.ERROR)
                  .j(4000L)
                  .rT()
            );
      }
   }

   public static OAuthTokenResponse p(String text) throws IOException, InterruptedException {
      return a(text, "authorization_code");
   }

   public static OAuthTokenResponse q(String text) throws IOException, InterruptedException {
      return a(text, "refresh_token");
   }

   private static OAuthTokenResponse a(String text, String text2) throws IOException, InterruptedException {
      bI.getCookieStore().removeAll();
      HttpRequest httpRequest = HttpRequest.newBuilder()
         .uri(URI.create("https://login.live.com/oauth20_token.srf"))
         .headers("Content-Type", "application/x-www-form-urlencoded")
         .timeout(Duration.ofSeconds(15L))
         .POST(
            BodyPublishers.ofString(
               new OAuthTokenRequest("54fd49e4-2103-4044-9603-2b028c814ec3", text, text2, "http://localhost:42000", "XboxLive.signin%20XboxLive.offline_access")
                  .bB()
            )
         )
         .build();
      HttpResponse httpResponse = bJ.send(httpRequest, BodyHandlers.ofString());
      if (h(httpResponse.statusCode())) {
         throw new IllegalStateException("OAuth token request for Microsoft failed (" + httpResponse.statusCode() + " / " + (String)httpResponse.body() + ")");
      }

      String text3 = (String)httpResponse.body();
      return (OAuthTokenResponse)bH.fromJson(text3, OAuthTokenResponse.class);
   }

   public static XboxUserTokenResponse a(OAuthTokenResponse oAuthTokenResponse, boolean flag) throws IOException, InterruptedException {
      bI.getCookieStore().removeAll();
      HttpRequest httpRequest = HttpRequest.newBuilder()
         .uri(URI.create("https://user.auth.xboxlive.com/user/authenticate"))
         .headers("Content-Type", "application/json", "Accept", "application/json")
         .timeout(Duration.ofSeconds(15L))
         .POST(
            BodyPublishers.ofString(
               bH.toJson(
                  new XboxAuthRequest(
                     new XboxAuthRequest.Properties("RPS", "user.auth.xboxlive.com", (flag ? "" : "d=") + oAuthTokenResponse.aX()), "http://auth.xboxlive.com", "JWT"
                  )
               )
            )
         )
         .build();
      HttpResponse httpResponse = bJ.send(httpRequest, BodyHandlers.ofString());
      if (h(httpResponse.statusCode())) {
         throw new IllegalStateException("Xbl token request for Microsoft failed (" + httpResponse.statusCode() + " / " + (String)httpResponse.body() + ")");
      }

      String text = (String)httpResponse.body();
      return (XboxUserTokenResponse)bH.fromJson(text, XboxUserTokenResponse.class);
   }

   public static XstsTokenResponse a(@NotNull XboxUserTokenResponse xboxUserTokenResponse) throws IOException, InterruptedException {
      bI.getCookieStore().removeAll();
      HttpRequest httpRequest = HttpRequest.newBuilder()
         .uri(URI.create("https://xsts.auth.xboxlive.com/xsts/authorize"))
         .headers("Content-Type", "application/json", "Accept", "application/json")
         .timeout(Duration.ofSeconds(15L))
         .POST(
            BodyPublishers.ofString(
               bH.toJson(new XstsAuthRequest(new XstsAuthRequest.Properties(new String[]{xboxUserTokenResponse.bH()}, "RETAIL"), "rp://api.minecraftservices.com/", "JWT"))
            )
         )
         .build();
      HttpResponse httpResponse = bJ.send(httpRequest, BodyHandlers.ofString());
      if (h(httpResponse.statusCode())) {
         throw new IllegalStateException("XstsXuiUhs token request for Microsoft failed (" + httpResponse.statusCode() + " / " + (String)httpResponse.body() + ")");
      }

      String text = (String)httpResponse.body();
      return (XstsTokenResponse)bH.fromJson(text, XstsTokenResponse.class);
   }

   public static MinecraftAccessTokenResponse b(String text, String text2) throws IOException, InterruptedException {
      bI.getCookieStore().removeAll();
      HttpRequest httpRequest = HttpRequest.newBuilder()
         .uri(URI.create("https://api.minecraftservices.com/authentication/login_with_xbox"))
         .headers("Content-Type", "application/json", "Accept", "application/json")
         .timeout(Duration.ofSeconds(15L))
         .POST(BodyPublishers.ofString(bH.toJson(new MinecraftLoginRequest("XBL3.0 x=" + text + ";" + text2))))
         .build();
      HttpResponse httpResponse = bJ.send(httpRequest, BodyHandlers.ofString());
      if (h(httpResponse.statusCode())) {
         throw new IllegalStateException("Access token request for Minecraft failed (" + httpResponse.statusCode() + " / " + (String)httpResponse.body() + ")");
      }

      String text3 = (String)httpResponse.body();
      return (MinecraftAccessTokenResponse)bH.fromJson(text3, MinecraftAccessTokenResponse.class);
   }

   public static MinecraftAccountProfile a(@NotNull AccountTokens accountTokens) throws IOException, InterruptedException {
      bI.getCookieStore().removeAll();
      HttpRequest httpRequest = HttpRequest.newBuilder()
         .uri(URI.create("https://api.minecraftservices.com/minecraft/profile"))
         .header("Authorization", "Bearer " + accountTokens.aX())
         .timeout(Duration.ofSeconds(15L))
         .GET()
         .build();
      HttpResponse httpResponse = bJ.send(httpRequest, BodyHandlers.ofString());
      if (h(httpResponse.statusCode())) {
         throw new IllegalStateException("Profile request to Minecraft failed (" + httpResponse.statusCode() + " / " + (String)httpResponse.body() + ")");
      }

      String text = (String)httpResponse.body();
      MinecraftProfile minecraftProfile = (MinecraftProfile)bH.fromJson(text, MinecraftProfile.class);
      return new MinecraftAccountProfile(r(minecraftProfile.bG()), minecraftProfile.name(), accountTokens);
   }

   public static void a(@NotNull AccountTokens accountTokens, String text) throws IOException, InterruptedException {
      bI.getCookieStore().removeAll();

      try {
         HttpRequest httpRequest = HttpRequest.newBuilder()
            .uri(URI.create("https://api.minecraftservices.com/entitlements/mcstore"))
            .header("Authorization", "Bearer " + accountTokens.aX())
            .header("User-Agent", "Mozilla/5.0 (XboxReplay; XboxLiveAuth/3.0) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/71.0.3578.98 Safari/537.36")
            .header("Accept", "*/*")
            .header("Accept-Encoding", "gzip, deflate")
            .GET()
            .build();
         HttpResponse httpResponse = bJ.send(httpRequest, BodyHandlers.ofString());
         if (h(httpResponse.statusCode())) {
            throw new IllegalStateException("Profile set request to Minecraft failed (" + httpResponse.statusCode() + " / " + (String)httpResponse.body() + ")");
         }

         HttpRequest httpRequest2 = HttpRequest.newBuilder()
            .uri(URI.create("https://api.minecraftservices.com/minecraft/profile/name/" + text + "/available"))
            .header("Authorization", "Bearer " + accountTokens.aX())
            .header("User-Agent", "Mozilla/5.0 (XboxReplay; XboxLiveAuth/3.0) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/71.0.3578.98 Safari/537.36")
            .header("Accept", "*/*")
            .header("Accept-Encoding", "gzip, deflate")
            .GET()
            .build();
         HttpResponse httpResponse2 = bJ.send(httpRequest2, BodyHandlers.ofString());
         if (h(httpResponse2.statusCode())) {
            throw new IllegalStateException("Profile set request to Minecraft failed (" + httpResponse2.statusCode() + " / " + (String)httpResponse2.body() + ")");
         }

         HttpRequest httpRequest3 = HttpRequest.newBuilder()
            .uri(URI.create("https://api.minecraftservices.com/minecraft/profile"))
            .header("Authorization", "Bearer " + accountTokens.aX())
            .header("User-Agent", "Mozilla/5.0 (XboxReplay; XboxLiveAuth/3.0) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/71.0.3578.98 Safari/537.36")
            .header("Accept", "*/*")
            .header("Accept-Encoding", "gzip, deflate")
            .POST(BodyPublishers.ofString(bH.toJson(new ProfileNameRequest(text))))
            .build();
         HttpResponse httpResponse3 = bJ.send(httpRequest3, BodyHandlers.ofString());
         if (h(httpResponse3.statusCode())) {
            throw new IllegalStateException("Profile set request to Minecraft failed (" + httpResponse3.statusCode() + " / " + (String)httpResponse3.body() + ")");
         }
      } catch (Exception exception) {
         exception.printStackTrace();
      }
   }

   private static boolean h(int value) {
      return value < 200 || value > 299;
   }

   private static UUID r(String text) {
      return UUID.fromString(text.replaceFirst("(\\w{8})(\\w{4})(\\w{4})(\\w{4})(\\w{12})", "$1-$2-$3-$4-$5"));
   }

   private static Tuple<String, HttpResponse<String>> a(String text, HttpResponse<String> httpResponse, String text2) throws IOException, InterruptedException {
      Optional optional = httpResponse.headers().firstValue("Location");
      if (optional.isPresent()) {
         String text3 = (String)optional.get();
         HttpRequest httpRequest = HttpRequest.newBuilder()
            .uri(URI.create(text3))
            .header("User-Agent", "Mozilla/5.0 (XboxReplay; XboxLiveAuth/3.0) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/71.0.3578.98 Safari/537.36")
            .header("Cookie", text2)
            .build();
         HttpResponse httpResponse2 = bJ.send(httpRequest, BodyHandlers.ofString());
         return a(text3, httpResponse2, text2);
      } else {
         return new Tuple<>(text, httpResponse);
      }
   }

   private static String c(String text, String text2) {
      Matcher matcher = Pattern.compile(text).matcher(text2);
      return !matcher.find() ? null : matcher.group(1);
   }

   private static String b(Map<String, String> map) {
      StringBuilder stringBuilder = new StringBuilder();
      map.forEach((text, text2) -> {
         if (stringBuilder.length() > 0) {
            stringBuilder.append('&');
         }

         stringBuilder.append(text).append('=').append(URLEncoder.encode(text2, StandardCharsets.UTF_8));
      });
      return stringBuilder.toString();
   }

   private static String d(String text, String text2) throws IllegalStateException {
      String text3 = c(text2 + "=([^&]*)", text);
      if (text3 == null) {
         throw new IllegalStateException("Invalid credentials or tokens");
      }

      try {
         return URLDecoder.decode(text3, "UTF-8");
      } catch (UnsupportedEncodingException unsupportedEncodingException) {
         throw new IllegalStateException(unsupportedEncodingException);
      }
   }
}
