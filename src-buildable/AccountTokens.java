import lombok.Generated;

public class AccountTokens {
   private String xAccessToken;
   private String accessToken;
   private String refreshToken;

   @Generated
   public String getXAccessToken() {
      return this.xAccessToken;
   }

   @Generated
   public String getAccessToken() {
      return this.accessToken;
   }

   @Generated
   public String getRefreshToken() {
      return this.refreshToken;
   }

   @Generated
   public AccountTokens M(String text) {
      this.xAccessToken = text;
      return this;
   }

   @Generated
   public AccountTokens N(String text) {
      this.accessToken = text;
      return this;
   }

   @Generated
   public AccountTokens O(String text) {
      this.refreshToken = text;
      return this;
   }

   @Generated
   public AccountTokens(String text, String text2, String text3) {
      this.xAccessToken = text;
      this.accessToken = text2;
      this.refreshToken = text3;
   }
}
