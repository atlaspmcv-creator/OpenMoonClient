import java.util.HashMap;
import java.util.Map;

public class FontManager {
   private final Map<FontType, Font> IU = new HashMap<>();

   public Font getFont(FontType fontType) {
      this.loadFont(fontType);
      return this.IU.get(fontType);
   }

   public void loadFont(FontType fontType) {
      this.IU.computeIfAbsent(fontType, fontType2 -> {
         return switch (fontType.renderingType()) {
            case MSDF -> new MsdfFont(fontType.path(), fontType.smoothness(), fontType.boldModifier(), fontType.baseWeight());
            case BITMAP -> null;
         };
      });
   }

   public void markDirty() {
      this.IU.values().stream().filter(font -> font instanceof MsdfFont).forEach(font2 -> {
         MsdfFont msdfFont = (MsdfFont)font2;
         msdfFont.reloadRequested = true;
      });
   }
}
