import lombok.Generated;

public enum AccountType {
   MICROSOFT(MicrosoftAccountData.class, new MicrosoftAuthenticator()),
   CRACKED(AccountData.class, new CrackedAuthenticator());

   private final Class<? extends AccountData> dataType;
   private final Authenticator authenticator;

   @Generated
   public Class<? extends AccountData> dataType() {
      return this.dataType;
   }

   @Generated
   public Authenticator authenticator() {
      return this.authenticator;
   }

   @Generated
   AccountType(Class<? extends AccountData> clazz, Authenticator authenticator2) {
      this.dataType = clazz;
      this.authenticator = authenticator2;
   }
}
