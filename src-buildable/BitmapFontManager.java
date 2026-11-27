import java.util.HashMap;
import java.util.Map;

public class BitmapFontManager {
   private final Map<Integer, BitmapFont> fonts = new HashMap<>();

   public BitmapFont getDefaultFont() {
      this.registerFont(this.fonts, "skeet", 5, BitmapFontType.BITMAP);
      return this.fonts.get(5);
   }

   private void registerFont(Map<Integer, BitmapFont> map, String text, int value, BitmapFontType bitmapFontType) {
      if (!map.containsKey(value)) {
         map.put(value, new BitmapFont(text, value, bitmapFontType));
      }
   }
}
