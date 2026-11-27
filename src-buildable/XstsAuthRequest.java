import com.google.gson.annotations.SerializedName;
import lombok.Generated;

public class XstsAuthRequest {
   @SerializedName("Properties")
   private XstsAuthRequest.Properties properties;
   @SerializedName("RelyingParty")
   private String relyingParty;
   @SerializedName("TokenType")
   private String tokenType;

   @Generated
   public XstsAuthRequest.Properties getProperties() {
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
   public XstsAuthRequest setProperties(XstsAuthRequest.Properties properties2) {
      this.properties = properties2;
      return this;
   }

   @Generated
   public XstsAuthRequest z(String text) {
      this.relyingParty = text;
      return this;
   }

   @Generated
   public XstsAuthRequest A(String text) {
      this.tokenType = text;
      return this;
   }

   @Generated
   public XstsAuthRequest(XstsAuthRequest.Properties properties2, String text, String text2) {
      this.properties = properties2;
      this.relyingParty = text;
      this.tokenType = text2;
   }

   public static class Properties {
      @SerializedName("UserTokens")
      private String[] userTokens;
      @SerializedName("SandboxId")
      private String sandboxId;

      @Generated
      public String[] getUserTokens() {
         return this.userTokens;
      }

      @Generated
      public String getSandboxId() {
         return this.sandboxId;
      }

      @Generated
      public XstsAuthRequest.Properties userTokens(String[] textArray) {
         this.userTokens = textArray;
         return this;
      }

      @Generated
      public XstsAuthRequest.Properties B(String text) {
         this.sandboxId = text;
         return this;
      }

      @Generated
      public Properties(String[] textArray, String text) {
         this.userTokens = textArray;
         this.sandboxId = text;
      }
   }
}
