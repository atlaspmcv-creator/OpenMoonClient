import com.google.gson.annotations.SerializedName;
import lombok.Generated;

public class XstsTokenResponse {
   @SerializedName("Token")
   private String token;
   @SerializedName("DisplayClaims")
   private XstsTokenResponse.DisplayClaims displayClaims;

   @Generated
   public String getToken() {
      return this.token;
   }

   @Generated
   public XstsTokenResponse.DisplayClaims getDisplayClaims() {
      return this.displayClaims;
   }

   @Generated
   public XstsTokenResponse K(String text) {
      this.token = text;
      return this;
   }

   @Generated
   public XstsTokenResponse setDisplayClaims(XstsTokenResponse.DisplayClaims displayClaims2) {
      this.displayClaims = displayClaims2;
      return this;
   }

   @Generated
   public XstsTokenResponse(String text, XstsTokenResponse.DisplayClaims displayClaims2) {
      this.token = text;
      this.displayClaims = displayClaims2;
   }

   @Generated
   public XstsTokenResponse() {
   }

   public static class DisplayClaims {
      @SerializedName("xui")
      private XstsTokenResponse.DisplayClaims.Xui[] xui;

      @Generated
      public XstsTokenResponse.DisplayClaims.Xui[] getXui() {
         return this.xui;
      }

      @Generated
      public XstsTokenResponse.DisplayClaims xui(XstsTokenResponse.DisplayClaims.Xui[] xuiArray) {
         this.xui = xuiArray;
         return this;
      }

      @Generated
      public DisplayClaims(XstsTokenResponse.DisplayClaims.Xui[] xuiArray) {
         this.xui = xuiArray;
      }

      @Generated
      public DisplayClaims() {
      }

      public static class Xui {
         @SerializedName("uhs")
         private String uhs;

         @Generated
         public String getUhs() {
            return this.uhs;
         }

         @Generated
         public XstsTokenResponse.DisplayClaims.Xui L(String text) {
            this.uhs = text;
            return this;
         }

         @Generated
         public Xui(String text) {
            this.uhs = text;
         }

         @Generated
         public Xui() {
         }
      }
   }
}
