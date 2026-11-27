import lombok.Generated;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

public class MsdfFont extends Font {
   private final TextMetrics metrics;
   private final MsdfFontProvider provider = new MsdfFontProvider();
   private final float smoothness;
   private final float boldModifier;
   private final float baseWeight;
   public boolean reloadRequested;

   public MsdfFont(String text, float floatValue, float floatValue2, float floatValue3) {
      this.smoothness = floatValue;
      this.boldModifier = floatValue2;
      this.baseWeight = floatValue3;
      this.provider.load(text);
      this.metrics = new CachedTextMetrics(this.provider.getGlyphProvider());
   }

   public void renderText(RenderTask task, String text, float floatValue, float floatValue2, float floatValue3, int value, boolean flag, boolean flag2, float floatValue4, float floatValue5) {
      char[] characterArray = text.toCharArray();
      GlyphProvider glyphProvider = this.provider.getGlyphProvider();
      FontRenderContext fontRenderContext = FontRenderContext.builder().characters(characterArray).initialColor(value).applyColorCodes(flag).build();
      FontData fontData = this.provider.getFontData();
      float floatValue6 = fontData.getMetrics().getLineHeight() * floatValue;
      float floatValue7 = 0.0F;
      char character = 0;

      for (int value2 = 0; value2 < characterArray.length; value2++) {
         char character2 = characterArray[value2];
         boolean flag3 = character != 0;
         if (character2 != '\n' && character2 != '\r' && character2 != '\t') {
            if (fontRenderContext.isColorCode(value2)) {
               value2++;
            } else {
               FontColorState fontColorState = fontRenderContext.getColorState();
               Glyph glyph = glyphProvider.getGlyph(character2);
               if (glyph != null) {
                  glyph.setSize(floatValue);
                  float floatValue8 = flag3 ? glyphProvider.getKerning(character, character2) : 0.0F;
                  if (fontColorState.isObfuscated() && glyph.getGlyphData().getPlaneBounds() != null) {
                     Glyph glyph2 = glyph;
                     glyph = glyphProvider.randomVariant(glyph2);

                     while (glyph == null) {
                        glyph = glyphProvider.randomVariant(glyph2);
                     }

                     floatValue8 = flag3 ? glyphProvider.getKerning(character, (char)glyph.getGlyphData().getUnicode()) : 0.0F;
                     glyph.setSize(floatValue);
                  }

                  if (flag2 && fontRenderContext.isApplyColorCodes()) {
                     fontRenderContext.setApplyColorCodes(false);
                     task.addDrawCommand(glyph.createQuad(floatValue2 + floatValue7 + floatValue8 * floatValue + 0.5F, floatValue3 + 0.5F, this.smoothness + floatValue5, this.boldModifier, floatValue4, this.baseWeight, true, fontRenderContext));
                     fontRenderContext.setApplyColorCodes(true);
                  }

                  task.addDrawCommand(glyph.createQuad(floatValue2 + floatValue7 + floatValue8 * floatValue, floatValue3, this.smoothness + floatValue5, this.boldModifier, floatValue4, this.baseWeight, false, fontRenderContext));
                  boolean flag4 = glyph.getGlyphData().getPlaneBounds() == null;
                  float floatValue9 = value2 == characterArray.length - 1 ? glyph.getAdvance() * floatValue : (glyph.getAdvance() + floatValue8) * floatValue;
                  if (!flag4) {
                     float floatValue10 = fontData.getMetrics().getUnderlineThickness() * floatValue;
                     float floatValue11 = floatValue2 + floatValue7;
                     if (fontColorState.isStrikethrough()) {
                        float floatValue12 = floatValue3 + floatValue6 / 2.0F;
                        if (flag2 && fontRenderContext.isApplyColorCodes()) {
                           fontRenderContext.setApplyColorCodes(false);
                           task.addDrawCommand(TextDecorationRect.create(floatValue11 + 0.5F, floatValue12 + 0.5F, floatValue11 + floatValue9, floatValue12 + floatValue10, Integer.MIN_VALUE));
                           fontRenderContext.setApplyColorCodes(true);
                        }

                        task.addDrawCommand(TextDecorationRect.create(floatValue11, floatValue12, floatValue11 + floatValue9, floatValue12 + floatValue10, fontRenderContext.getRenderedColor()));
                     } else if (fontColorState.isUnderlined()) {
                        float floatValue13 = fontData.getMetrics().getUnderlineY() * floatValue;
                        float floatValue14 = floatValue3 + floatValue6 + floatValue13 * 2.0F;
                        if (flag2 && fontRenderContext.isApplyColorCodes()) {
                           fontRenderContext.setApplyColorCodes(false);
                           task.addDrawCommand(TextDecorationRect.create(floatValue11 + 0.5F, floatValue14 + 0.5F, floatValue11 + floatValue9, floatValue14 + floatValue10, Integer.MIN_VALUE));
                           fontRenderContext.setApplyColorCodes(true);
                        }

                        task.addDrawCommand(TextDecorationRect.create(floatValue11, floatValue14, floatValue11 + floatValue9, floatValue14 + floatValue10, fontRenderContext.getRenderedColor()));
                     }
                  }

                  floatValue7 += floatValue9;
                  character = character2;
               }
            }
         }
      }
   }

   @Override
   public void renderText(RenderTask task, String text, float floatValue, float floatValue2, float floatValue3, int value, boolean flag, boolean flag2, float floatValue4) {
      this.renderText(task, text, floatValue, floatValue2, floatValue3, value, flag, flag2, floatValue4, 0.0F);
   }

   @Override
   public void reloadTexture() {
      ResourceLocation location = this.provider.getTexture();
      Minecraft.getMinecraft().getTextureManager().f(location);
      if (this.reloadRequested) {
         GL11.glTexParameterf(3553, 10240, 9729.0F);
         GL11.glTexParameterf(3553, 10241, 9729.0F);
         this.reloadRequested = false;
      }
   }

   @Override
   public float getStringWidth(String text, float floatValue) {
      return this.metrics.width(text) * floatValue;
   }

   @Override
   public float getStringHeight(String text, float floatValue) {
      return this.getMetrics().height(text) * floatValue;
   }

   @Override
   public float M(float floatValue) {
      return this.metrics.lineHeight() * floatValue;
   }

   @Generated
   public TextMetrics getMetrics() {
      return this.metrics;
   }

   @Generated
   public MsdfFontProvider getProvider() {
      return this.provider;
   }

   @Generated
   public float smoothness() {
      return this.smoothness;
   }

   @Generated
   public float getBoldModifier() {
      return this.boldModifier;
   }

   @Generated
   public float baseWeight() {
      return this.baseWeight;
   }

   @Generated
   public boolean isReloadRequested() {
      return this.reloadRequested;
   }
}
