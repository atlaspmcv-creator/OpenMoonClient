import java.util.function.Supplier;

public class DiscordBackdropTextSupplier implements Supplier<String> {
   public String get() {
      return "Playing with Moon 4.0/" + "9e5f43429c1b7b5f6d732c36ec31bf5c24b940f2".substring(0, 7);
   }
}
