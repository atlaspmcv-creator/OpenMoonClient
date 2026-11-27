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
   private static final String clientId = "54fd49e4-2103-4044-9603-2b028c814ec3";
   private static final String redirectUri = "http://localhost:42000";
   private static final Gson gson = new GsonBuilder().create();
   private static final CookieManager cookieManager = new CookieManager(null, CookiePolicy.ACCEPT_ALL);
   public static final HttpClient httpClient = HttpClient.newBuilder().version(Version.HTTP_1_1).build();
   private static final String userAgent = "Mozilla/5.0 (XboxReplay; XboxLiveAuth/3.0) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/71.0.3578.98 Safari/537.36";
   private static final String liveAuthorizeUrl = "https://login.live.com/oauth20_authorize.srf?redirect_uri=https://sisu.xboxlive.com/connect/oauth/XboxLive&response_type=code&state=LAAAAAEB2OQKA4AphougPWXz6j8KrT_KxS1BLPFjAd7VgjpBw60PmPFt0diwZWZkMzMwZmY5ZjgzNDU2YWEzZTdiMWYyYmQ4NWNkMWMx&client_id=000000004420578E&scope=XboxLive.Signin&lw=1&fl=dob,easi2&xsup=1&cobrandid=8058f65d-ce06-4c30-9559-473c9275a65d";
   private static final String microsoftAuthorizeUrl = "https://login.microsoftonline.com/consumers/oauth2/v2.0/authorize";
   public static final String liveDesktopUrl = "https://login.live.com/oauth20_desktop.srf";
   public static final String liveClientId = "000000004C12AE6F";
   public static final String liveScope = "service::user.auth.xboxlive.com::MBI_SSL";

   public static void loginWithCookie(CookieData cookieData) throws IOException, InterruptedException {
      requestLiveLogin(cookieData.toCookieHeader());
      browserCookieLogin(cookieData);
   }

   public static void requestLiveLogin(String text) throws IOException, InterruptedException {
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
      HttpResponse httpResponse = httpClient.send(builder.build(), BodyHandlers.ofString());
      Optional optional = httpResponse.headers().firstValue("location");
      if (optional.isPresent() && httpResponse.statusCode() == 302) {
         followRedirects((String)optional.get(), httpResponse, text);
      }
   }

   public static void browserCookieLogin(CookieData cookieData) {
      String text = "https://login.live.com/oauth20_authorize.srf?client_id=54fd49e4-2103-4044-9603-2b028c814ec3&response_type=code&scope=XboxLive.signin%20XboxLive.offline_access&redirect_uri=http://localhost:42000";

      try {
         WebClient webClient = new WebClient(BrowserVersion.FIREFOX);

         label40: {
            try {
               org.htmlunit.CookieManager cookieManager = new org.htmlunit.CookieManager();
               cookieData.getCookies().forEach((text2, text3) -> cookieManager.addCookie(new Cookie(".live.com", text2, text3)));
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
                  .add(
                     Notification.builder()
                        .title("Account Manager")
                        .message("The account you provided might be locked, cannot log in")
                        .type(NotificationType.ERROR)
                        .duration(4000L)
                        .build()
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
            .add(
               Notification.builder()
                  .title("Account Manager")
                  .message("Unable to create cookie login auth flow, please create a ticket")
                  .type(NotificationType.ERROR)
                  .duration(4000L)
                  .build()
            );
      }
   }

   public static OAuthTokenResponse exchangeCode(String text) throws IOException, InterruptedException {
      return requestOAuthToken(text, "authorization_code");
   }

   public static OAuthTokenResponse refreshAccessToken(String text) throws IOException, InterruptedException {
      return requestOAuthToken(text, "refresh_token");
   }

   private static OAuthTokenResponse requestOAuthToken(String text, String text2) throws IOException, InterruptedException {
      cookieManager.getCookieStore().removeAll();
      HttpRequest httpRequest = HttpRequest.newBuilder()
         .uri(URI.create("https://login.live.com/oauth20_token.srf"))
         .headers("Content-Type", "application/x-www-form-urlencoded")
         .timeout(Duration.ofSeconds(15L))
         .POST(
            BodyPublishers.ofString(
               new OAuthTokenRequest("54fd49e4-2103-4044-9603-2b028c814ec3", text, text2, "http://localhost:42000", "XboxLive.signin%20XboxLive.offline_access")
                  .toFormUrlEncoded()
            )
         )
         .build();
      HttpResponse httpResponse = httpClient.send(httpRequest, BodyHandlers.ofString());
      if (isErrorStatus(httpResponse.statusCode())) {
         throw new IllegalStateException("OAuth token request for Microsoft failed (" + httpResponse.statusCode() + " / " + (String)httpResponse.body() + ")");
      }

      String text3 = (String)httpResponse.body();
      return (OAuthTokenResponse)gson.fromJson(text3, OAuthTokenResponse.class);
   }

   public static XboxUserTokenResponse requestXboxUserToken(OAuthTokenResponse oAuthTokenResponse, boolean flag) throws IOException, InterruptedException {
      cookieManager.getCookieStore().removeAll();
      HttpRequest httpRequest = HttpRequest.newBuilder()
         .uri(URI.create("https://user.auth.xboxlive.com/user/authenticate"))
         .headers("Content-Type", "application/json", "Accept", "application/json")
         .timeout(Duration.ofSeconds(15L))
         .POST(
            BodyPublishers.ofString(
               gson.toJson(
                  new XboxAuthRequest(
                     new XboxAuthRequest.Properties("RPS", "user.auth.xboxlive.com", (flag ? "" : "d=") + oAuthTokenResponse.getAccessToken()), "http://auth.xboxlive.com", "JWT"
                  )
               )
            )
         )
         .build();
      HttpResponse httpResponse = httpClient.send(httpRequest, BodyHandlers.ofString());
      if (isErrorStatus(httpResponse.statusCode())) {
         throw new IllegalStateException("Xbl token request for Microsoft failed (" + httpResponse.statusCode() + " / " + (String)httpResponse.body() + ")");
      }

      String text = (String)httpResponse.body();
      return (XboxUserTokenResponse)gson.fromJson(text, XboxUserTokenResponse.class);
   }

   public static XstsTokenResponse requestXstsToken(@NotNull XboxUserTokenResponse xboxUserTokenResponse) throws IOException, InterruptedException {
      cookieManager.getCookieStore().removeAll();
      HttpRequest httpRequest = HttpRequest.newBuilder()
         .uri(URI.create("https://xsts.auth.xboxlive.com/xsts/authorize"))
         .headers("Content-Type", "application/json", "Accept", "application/json")
         .timeout(Duration.ofSeconds(15L))
         .POST(
            BodyPublishers.ofString(
               gson.toJson(new XstsAuthRequest(new XstsAuthRequest.Properties(new String[]{xboxUserTokenResponse.getToken()}, "RETAIL"), "rp://api.minecraftservices.com/", "JWT"))
            )
         )
         .build();
      HttpResponse httpResponse = httpClient.send(httpRequest, BodyHandlers.ofString());
      if (isErrorStatus(httpResponse.statusCode())) {
         throw new IllegalStateException("XstsXuiUhs token request for Microsoft failed (" + httpResponse.statusCode() + " / " + (String)httpResponse.body() + ")");
      }

      String text = (String)httpResponse.body();
      return (XstsTokenResponse)gson.fromJson(text, XstsTokenResponse.class);
   }

   public static MinecraftAccessTokenResponse requestMinecraftAccessToken(String text, String text2) throws IOException, InterruptedException {
      cookieManager.getCookieStore().removeAll();
      HttpRequest httpRequest = HttpRequest.newBuilder()
         .uri(URI.create("https://api.minecraftservices.com/authentication/login_with_xbox"))
         .headers("Content-Type", "application/json", "Accept", "application/json")
         .timeout(Duration.ofSeconds(15L))
         .POST(BodyPublishers.ofString(gson.toJson(new MinecraftLoginRequest("XBL3.0 x=" + text + ";" + text2))))
         .build();
      HttpResponse httpResponse = httpClient.send(httpRequest, BodyHandlers.ofString());
      if (isErrorStatus(httpResponse.statusCode())) {
         throw new IllegalStateException("Access token request for Minecraft failed (" + httpResponse.statusCode() + " / " + (String)httpResponse.body() + ")");
      }

      String text3 = (String)httpResponse.body();
      return (MinecraftAccessTokenResponse)gson.fromJson(text3, MinecraftAccessTokenResponse.class);
   }

   public static MinecraftAccountProfile requestMinecraftProfile(@NotNull AccountTokens accountTokens) throws IOException, InterruptedException {
      cookieManager.getCookieStore().removeAll();
      HttpRequest httpRequest = HttpRequest.newBuilder()
         .uri(URI.create("https://api.minecraftservices.com/minecraft/profile"))
         .header("Authorization", "Bearer " + accountTokens.getAccessToken())
         .timeout(Duration.ofSeconds(15L))
         .GET()
         .build();
      HttpResponse httpResponse = httpClient.send(httpRequest, BodyHandlers.ofString());
      if (isErrorStatus(httpResponse.statusCode())) {
         throw new IllegalStateException("Profile request to Minecraft failed (" + httpResponse.statusCode() + " / " + (String)httpResponse.body() + ")");
      }

      String text = (String)httpResponse.body();
      MinecraftProfile minecraftProfile = (MinecraftProfile)gson.fromJson(text, MinecraftProfile.class);
      return new MinecraftAccountProfile(parseUuid(minecraftProfile.getId()), minecraftProfile.name(), accountTokens);
   }

   public static void setProfileName(@NotNull AccountTokens accountTokens, String text) throws IOException, InterruptedException {
      cookieManager.getCookieStore().removeAll();

      try {
         HttpRequest httpRequest = HttpRequest.newBuilder()
            .uri(URI.create("https://api.minecraftservices.com/entitlements/mcstore"))
            .header("Authorization", "Bearer " + accountTokens.getAccessToken())
            .header("User-Agent", "Mozilla/5.0 (XboxReplay; XboxLiveAuth/3.0) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/71.0.3578.98 Safari/537.36")
            .header("Accept", "*/*")
            .header("Accept-Encoding", "gzip, deflate")
            .GET()
            .build();
         HttpResponse httpResponse = httpClient.send(httpRequest, BodyHandlers.ofString());
         if (isErrorStatus(httpResponse.statusCode())) {
            throw new IllegalStateException("Profile set request to Minecraft failed (" + httpResponse.statusCode() + " / " + (String)httpResponse.body() + ")");
         }

         HttpRequest httpRequest2 = HttpRequest.newBuilder()
            .uri(URI.create("https://api.minecraftservices.com/minecraft/profile/name/" + text + "/available"))
            .header("Authorization", "Bearer " + accountTokens.getAccessToken())
            .header("User-Agent", "Mozilla/5.0 (XboxReplay; XboxLiveAuth/3.0) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/71.0.3578.98 Safari/537.36")
            .header("Accept", "*/*")
            .header("Accept-Encoding", "gzip, deflate")
            .GET()
            .build();
         HttpResponse httpResponse2 = httpClient.send(httpRequest2, BodyHandlers.ofString());
         if (isErrorStatus(httpResponse2.statusCode())) {
            throw new IllegalStateException("Profile set request to Minecraft failed (" + httpResponse2.statusCode() + " / " + (String)httpResponse2.body() + ")");
         }

         HttpRequest httpRequest3 = HttpRequest.newBuilder()
            .uri(URI.create("https://api.minecraftservices.com/minecraft/profile"))
            .header("Authorization", "Bearer " + accountTokens.getAccessToken())
            .header("User-Agent", "Mozilla/5.0 (XboxReplay; XboxLiveAuth/3.0) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/71.0.3578.98 Safari/537.36")
            .header("Accept", "*/*")
            .header("Accept-Encoding", "gzip, deflate")
            .POST(BodyPublishers.ofString(gson.toJson(new ProfileNameRequest(text))))
            .build();
         HttpResponse httpResponse3 = httpClient.send(httpRequest3, BodyHandlers.ofString());
         if (isErrorStatus(httpResponse3.statusCode())) {
            throw new IllegalStateException("Profile set request to Minecraft failed (" + httpResponse3.statusCode() + " / " + (String)httpResponse3.body() + ")");
         }
      } catch (Exception exception) {
         exception.printStackTrace();
      }
   }

   private static boolean isErrorStatus(int value) {
      return value < 200 || value > 299;
   }

   private static UUID parseUuid(String text) {
      return UUID.fromString(text.replaceFirst("(\\w{8})(\\w{4})(\\w{4})(\\w{4})(\\w{12})", "$1-$2-$3-$4-$5"));
   }

   private static Tuple<String, HttpResponse<String>> followRedirects(String text, HttpResponse<String> httpResponse, String text2) throws IOException, InterruptedException {
      Optional optional = httpResponse.headers().firstValue("Location");
      if (optional.isPresent()) {
         String text3 = (String)optional.get();
         HttpRequest httpRequest = HttpRequest.newBuilder()
            .uri(URI.create(text3))
            .header("User-Agent", "Mozilla/5.0 (XboxReplay; XboxLiveAuth/3.0) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/71.0.3578.98 Safari/537.36")
            .header("Cookie", text2)
            .build();
         HttpResponse httpResponse2 = httpClient.send(httpRequest, BodyHandlers.ofString());
         return followRedirects(text3, httpResponse2, text2);
      } else {
         return new Tuple<>(text, httpResponse);
      }
   }

   private static String extractGroup(String text, String text2) {
      Matcher matcher = Pattern.compile(text).matcher(text2);
      return !matcher.find() ? null : matcher.group(1);
   }

   private static String encodeForm(Map<String, String> map) {
      StringBuilder stringBuilder = new StringBuilder();
      map.forEach((text, text2) -> {
         if (stringBuilder.length() > 0) {
            stringBuilder.append('&');
         }

         stringBuilder.append(text).append('=').append(URLEncoder.encode(text2, StandardCharsets.UTF_8));
      });
      return stringBuilder.toString();
   }

   private static String extractParameter(String text, String text2) throws IllegalStateException {
      String text3 = extractGroup(text2 + "=([^&]*)", text);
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
