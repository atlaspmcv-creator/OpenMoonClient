import com.google.gson.annotations.SerializedName;
import lombok.Generated;

public class XboxAuthRequest {
   @SerializedName("Properties")
   private XboxAuthRequest.Properties properties;
   @SerializedName("RelyingParty")
   private String relyingParty;
   @SerializedName("TokenType")
   private String tokenType;

   @Generated
   public XboxAuthRequest.Properties getProperties() {
      return this.properties;
   }

   @Generated
   public String getRelyingParty() {
      return this.relyingParty;
   }

   @Generated
   public String getTokenType() {
      return this.tokenType;
   }

   @Generated
   public XboxAuthRequest setProperties(XboxAuthRequest.Properties properties2) {
      this.properties = properties2;
      return this;
   }

   @Generated
   public XboxAuthRequest setRelyingParty(String text) {
      this.relyingParty = text;
      return this;
   }

   @Generated
   public XboxAuthRequest setTokenType(String text) {
      this.tokenType = text;
      return this;
   }

   @Generated
   public XboxAuthRequest(XboxAuthRequest.Properties properties2, String text, String text2) {
      this.properties = properties2;
      this.relyingParty = text;
      this.tokenType = text2;
   }

   public static class Properties {
      @SerializedName("AuthMethod")
      private String authMethod;
      @SerializedName("SiteName")
      private String siteName;
      @SerializedName("RpsTicket")
      private String rpsTicket;

      @Generated
      public String getAuthMethod() {
         return this.authMethod;
      }

      @Generated
      public String getSiteName() {
         return this.siteName;
      }

      @Generated
      public String getRpsTicket() {
         return this.rpsTicket;
      }

      @Generated
      public XboxAuthRequest.Properties setAuthMethod(String text) {
         this.authMethod = text;
         return this;
      }

      @Generated
      public XboxAuthRequest.Properties x(String text) {
         this.siteName = text;
         return this;
      }

      @Generated
      public XboxAuthRequest.Properties y(String text) {
         this.rpsTicket = text;
         return this;
      }

      @Generated
      public Properties(String text, String text2, String text3) {
         this.authMethod = text;
         this.siteName = text2;
         this.rpsTicket = text3;
      }
   }
}
