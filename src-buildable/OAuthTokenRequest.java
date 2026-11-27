import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import lombok.Generated;

public class OAuthTokenRequest extends FormBody {
   private String clientId;
   private String refreshToken;
   private String grantType;
   private String redirectUri;
   private String scope;

   @Override
   public String toFormUrlEncoded() {
      String text = this.grantType.equals("refresh_token") ? "refresh_token" : "code";
      return "client_id="
         + URLEncoder.encode(this.clientId, StandardCharsets.UTF_8)
         + "&"
         + text
         + "="
         + URLEncoder.encode(this.refreshToken, StandardCharsets.UTF_8)
         + "&grant_type="
         + this.grantType
         + "&redirect_uri="
         + URLEncoder.encode(this.redirectUri, StandardCharsets.UTF_8)
         + "&scope="
         + this.scope;
   }

   @Generated
   public String getClientId() {
      return this.clientId;
   }

   @Generated
   public String getRefreshToken() {
      return this.refreshToken;
   }

   @Generated
   public String getGrantType() {
      return this.grantType;
   }

   @Generated
   public String getRedirectUri() {
      return this.redirectUri;
   }

   @Generated
   public String getScope() {
      return this.scope;
   }

   @Generated
   public OAuthTokenRequest C(String text) {
      this.clientId = text;
      return this;
   }

   @Generated
   public OAuthTokenRequest D(String text) {
      this.refreshToken = text;
      return this;
   }

   @Generated
   public OAuthTokenRequest E(String text) {
      this.grantType = text;
      return this;
   }

   @Generated
   public OAuthTokenRequest F(String text) {
      this.redirectUri = text;
      return this;
   }

   @Generated
   public OAuthTokenRequest G(String text) {
      this.scope = text;
      return this;
   }

   @Generated
   public OAuthTokenRequest(String text, String text2, String text3, String text4, String text5) {
      this.clientId = text;
      this.refreshToken = text2;
      this.grantType = text3;
      this.redirectUri = text4;
      this.scope = text5;
   }
}
