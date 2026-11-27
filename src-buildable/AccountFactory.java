import java.util.HashMap;

public class AccountFactory {
   public static Account createMicrosoftAccount(String text, String text2, String text3) {
      MicrosoftAccountData microsoftAccountData = new MicrosoftAccountData(text3, text2);
      microsoftAccountData.setName(text);
      return new Account(microsoftAccountData, AccountType.MICROSOFT);
   }

   public static Account createCrackedAccount(String text) {
      return new Account(new AccountData(text, new HashMap<>()), AccountType.CRACKED);
   }
}
