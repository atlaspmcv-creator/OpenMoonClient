import java.util.function.Supplier;
import lombok.Generated;

public class DiscordRpcImage {
   private final String abn;
   private final Supplier<String> abo;

   @Generated
   public String getImageKey() {
      return this.abn;
   }

   @Generated
   public Supplier<String> getTextSupplier() {
      return this.abo;
   }

   @Generated
   private DiscordRpcImage(String text, Supplier<String> supplier) {
      this.abn = text;
      this.abo = supplier;
   }

   @Generated
   public static DiscordRpcImage create(String text, Supplier<String> supplier) {
      return new DiscordRpcImage(text, supplier);
   }
}
