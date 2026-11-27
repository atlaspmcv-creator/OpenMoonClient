import java.util.HashMap;
import java.util.Map;
import org.lwjgl.util.vector.d;

public class BitmapFont {
   private final Map<Integer, AbstractFont> fonts = new HashMap<>();

   public BitmapFont(String text, float floatValue, BitmapFontType bitmapFontType) {
      this.createFonts(text, floatValue, bitmapFontType);
   }

   private void createFonts(String text, float floatValue, BitmapFontType bitmapFontType) {
      for (int value = 1; value < 6; value++) {
         this.fonts.put(value, FontBuilder.create(text, floatValue, value).build(bitmapFontType));
      }
   }

   public void draw(RenderTask task, String text, float floatValue, float floatValue2, int value) {
      this.getFont(this.getScaleFactor()).drawString(task, text, floatValue, floatValue2, value, false);
   }

   public void drawWithShadow(RenderTask task, String text, float floatValue, float floatValue2, int value) {
      this.getFont(this.getScaleFactor()).drawString(task, text, floatValue + 0.5F, floatValue2 + 0.5F, Integer.MIN_VALUE, true);
      this.getFont(this.getScaleFactor()).drawString(task, text, floatValue, floatValue2, value, false);
   }

   public void drawOutline(RenderTask task, String text, float floatValue, float floatValue2, float floatValue3, int value) {
      floatValue3 /= this.getScaleFactor();
      AbstractFont abstractFont = this.getFont(this.getScaleFactor());
      abstractFont.drawString(task, text, floatValue - floatValue3, floatValue2 - floatValue3, java.awt.Color.BLACK.getRGB(), true);
      abstractFont.drawString(task, text, floatValue + floatValue3, floatValue2 + floatValue3, java.awt.Color.BLACK.getRGB(), true);
      abstractFont.drawString(task, text, floatValue + floatValue3, floatValue2 - floatValue3, java.awt.Color.BLACK.getRGB(), true);
      abstractFont.drawString(task, text, floatValue - floatValue3, floatValue2 + floatValue3, java.awt.Color.BLACK.getRGB(), true);
      abstractFont.drawString(task, text, floatValue, floatValue2 - floatValue3, java.awt.Color.BLACK.getRGB(), true);
      abstractFont.drawString(task, text, floatValue, floatValue2 + floatValue3, java.awt.Color.BLACK.getRGB(), true);
      abstractFont.drawString(task, text, floatValue - floatValue3, floatValue2, java.awt.Color.BLACK.getRGB(), true);
      abstractFont.drawString(task, text, floatValue + floatValue3, floatValue2, java.awt.Color.BLACK.getRGB(), true);
      abstractFont.drawString(task, text, floatValue, floatValue2, value, false);
   }

   public void begin(d d) {
      this.getFont(this.getScaleFactor()).bindTexture(d);
   }

   public void end(d d) {
      this.getFont(this.getScaleFactor()).unbindTexture(d);
   }

   public float getWidth(String text) {
      return this.getFont(this.getScaleFactor()).getStringWidth(text) / this.getScaleFactor();
   }

   public float height() {
      return this.getFont(this.getScaleFactor()).height() / this.getScaleFactor();
   }

   private int getScaleFactor() {
      return ScaledResolutionManager.getScaledResolution().getScaleFactor();
   }

   private AbstractFont getFont(int value) {
      return this.fonts.get(value);
   }
}
