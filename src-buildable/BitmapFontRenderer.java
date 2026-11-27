import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.util.vector.d;
import org.lwjgl.util.vector.l;

public class BitmapFontRenderer extends AbstractFont {
   private static final int atlasWidth = 128;
   private static final int atlasHeight = 128;
   private static final int maxGlyphHeight = 100;
   private static final char formatCode = '§';
   private final Map<String, Float> widthCache = new HashMap<>();
   private final int[] colorPalette = new int[32];
   private final float scaledLineHeight;
   private final float fontScale;
   private final ResourceLocation texture;
   private final GlyphMetrics[] glyphs = new GlyphMetrics[256];

   public BitmapFontRenderer(String text, float floatValue, float floatValue2) {
      this.texture = new ResourceLocation("bit/" + text + ".png");
      this.scaledLineHeight = floatValue * floatValue2;
      this.fontScale = floatValue2;
      BitmapFontData bitmapFontData = FontLoader.loadFontData(text);

      for (GlyphMetrics glyphMetrics : bitmapFontData.getChars()) {
         this.glyphs[glyphMetrics.getId()] = glyphMetrics;
      }

      this.buildColorTable();
   }

   private void buildColorTable() {
      for (int value = 0; value < 32; value++) {
         int value2 = (value >> 3 & 1) * 85;
         int value3 = (value >> 2 & 1) * 170 + value2;
         int value4 = (value >> 1 & 1) * 170 + value2;
         int value5 = (value & 1) * 170 + value2;
         if (value == 6) {
            value3 += 85;
         }

         if (value >= 16) {
            value3 /= 4;
            value4 /= 4;
            value5 /= 4;
         }

         this.colorPalette[value] = (value3 & 0xFF) << 16 | (value4 & 0xFF) << 8 | value5 & 0xFF;
      }
   }

   @Override
   public void drawString(RenderTask task, String text, float floatValue, float floatValue2, int value, boolean flag) {
      float floatValue3 = this.fontScale;
      floatValue *= floatValue3;
      floatValue2 *= floatValue3;
      float floatValue4 = floatValue;
      float[] floatValueArray = ColorUtils.toFloats(value);
      char[] characterArray = text.toCharArray();

      for (int value2 = 0; value2 < characterArray.length; value2++) {
         char character = text.charAt(value2);
         if (character < 256) {
            if (character == ' ') {
               floatValue4 += 3.0F;
            } else if (character == 167 && value2 + 1 < text.length()) {
               if (!flag) {
                  int value3 = "0123456789abcdefklmnor".indexOf(text.charAt(value2 + 1));
                  if (value3 < 16) {
                     if (value3 < 0) {
                        value3 = 15;
                     }

                     int value4 = this.colorPalette[value3];
                     value = new java.awt.Color(value4 >> 16 & 0xFF, value4 >> 8 & 0xFF, value4 & 0xFF, (int)(floatValueArray[3] * 255.0F)).getRGB();
                  } else if (value3 == 21) {
                     value = new java.awt.Color((int)(floatValueArray[0] * 255.0F), (int)(floatValueArray[1] * 255.0F), (int)(floatValueArray[2] * 255.0F), (int)(floatValueArray[3] * 255.0F)).getRGB();
                  }
               }

               value2++;
            } else {
               GlyphMetrics glyphMetrics = this.glyphs[character];
               if (glyphMetrics != null) {
                  float floatValue5 = floatValue4 + glyphMetrics.getWidth();
                  float floatValue6 = floatValue2 + glyphMetrics.getHeight();
                  float floatValue7 = glyphMetrics.getX() / 128.0F;
                  float floatValue8 = glyphMetrics.getY() / 128.0F;
                  float floatValue9 = (glyphMetrics.getX() + glyphMetrics.getWidth()) / 128.0F;
                  float floatValue10 = (glyphMetrics.getY() + glyphMetrics.getHeight()) / 128.0F;
                  task.addDrawCommand(TintedTextureRect.create(floatValue4, floatValue2, floatValue5, floatValue6, floatValue7, floatValue8, floatValue9, floatValue10, value));
                  floatValue4 += glyphMetrics.getWidth() + 1;
               }
            }
         }
      }
   }

   @Override
   public void bindTexture(d d) {
      GlStateManager.enableTexture2D();
      GlStateManager.RH();
      Minecraft.getMinecraft().getTextureManager().f(this.texture);
      float floatValue = this.fontScale;
      d.h(new l(1.0F / floatValue, 1.0F / floatValue, 1.0F));
   }

   @Override
   public void unbindTexture(d d) {
      GlStateManager.bindTexture(0);
      d.h(new l(this.fontScale, this.fontScale, 1.0F));
   }

   @Override
   public float getStringWidth(String text) {
      if (this.widthCache.containsKey(text)) {
         return this.widthCache.get(text);
      }

      float floatValue = 0.0F;
      int value = text.toCharArray().length;

      for (int value2 = 0; value2 < value; value2++) {
         char character = text.charAt(value2);
         if (character < 256) {
            if (character == ' ') {
               floatValue += 3.0F;
            } else if (character == 167 && value2 + 1 < text.length()) {
               value2++;
            } else {
               GlyphMetrics glyphMetrics = this.glyphs[character];
               if (glyphMetrics != null) {
                  floatValue += glyphMetrics.getWidth() + 1;
               }
            }
         }
      }

      this.widthCache.put(text, floatValue - 1.0F);
      return floatValue - 1.0F;
   }

   @Override
   public float height() {
      return this.scaledLineHeight / this.fontScale;
   }
}
