import lombok.Generated;

public class FontBuilder {
   private final String name;
   private final float size;
   private final float scale;

   public AbstractFont build(BitmapFontType bitmapFontType) {
      switch (bitmapFontType) {
         case BITMAP:
            return new BitmapFontRenderer(this.name, this.size, this.scale);
         default:
            throw new MatchException(null, null);
      }
   }

   @Generated
   private FontBuilder(String text, float floatValue, float floatValue2) {
      this.name = text;
      this.size = floatValue;
      this.scale = floatValue2;
   }

   @Generated
   public static FontBuilder create(String text, float floatValue, float floatValue2) {
      return new FontBuilder(text, floatValue, floatValue2);
   }
}
