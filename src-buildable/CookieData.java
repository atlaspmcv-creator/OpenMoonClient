import java.util.HashMap;
import java.util.Map;
import lombok.Generated;

public class CookieData {
   private final Map<String, String> cookies = new HashMap<>();

   public String toCookieHeader() {
      StringBuilder stringBuilder = new StringBuilder();
      this.cookies.forEach((text, text2) -> stringBuilder.append(text).append("=").append(text2).append("; "));
      return stringBuilder.toString().trim();
   }

   @Generated
   public Map<String, String> getCookies() {
      return this.cookies;
   }
}
