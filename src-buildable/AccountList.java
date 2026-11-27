import java.util.ArrayList;
import java.util.List;
import lombok.Generated;

public class AccountList {
   private final List<Account> accounts = new ArrayList<>();

   public void add(Account account) {
      this.accounts.add(account);
   }

   @Generated
   public List<Account> getAccounts() {
      return this.accounts;
   }
}
