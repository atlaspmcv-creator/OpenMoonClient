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
   public XboxAuthRequest.Properties bs() {
      return this.properties;
   }

   @Generated
   public String bt() {
      return this.relyingParty;
   }

   @Generated
   public String bu() {
      return this.tokenType;
   }

   @Generated
   public XboxAuthRequest a(XboxAuthRequest.Properties properties2) {
      this.properties = properties2;
      return this;
   }

   @Generated
   public XboxAuthRequest u(String text) {
      this.relyingParty = text;
      return this;
   }

   @Generated
   public XboxAuthRequest v(String text) {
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
      public String bv() {
         return this.authMethod;
      }

      @Generated
      public String bw() {
         return this.siteName;
      }

      @Generated
      public String bx() {
         return this.rpsTicket;
      }

      @Generated
      public XboxAuthRequest.Properties w(String text) {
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
