import lombok.Generated;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

public class MsdfFont extends Font {
   private final TextMetrics Jj;
   private final MsdfFontProvider Jk = new MsdfFontProvider();
   private final float Jl;
   private final float Jm;
   private final float Jn;
   public boolean Jo;

   public MsdfFont(String text, float floatValue, float floatValue2, float floatValue3) {
      this.Jl = floatValue;
      this.Jm = floatValue2;
      this.Jn = floatValue3;
      this.Jk.aR(text);
      this.Jj = new CachedTextMetrics(this.Jk.xn());
   }

   public void a(RenderTask task, String text, float floatValue, float floatValue2, float floatValue3, int value, boolean flag, boolean flag2, float floatValue4, float floatValue5) {
      char[] characterArray = text.toCharArray();
      GlyphProvider glyphProvider = this.Jk.xn();
      FontRenderContext fontRenderContext = FontRenderContext.wv().a(characterArray).an(value).ah(flag).wB();
      FontData fontData = this.Jk.xp();
      float floatValue6 = fontData.wJ().wR() * floatValue;
      float floatValue7 = 0.0F;
      char character = 0;

      for (int value2 = 0; value2 < characterArray.length; value2++) {
         char character2 = characterArray[value2];
         boolean flag3 = character != 0;
         if (character2 != '\n' && character2 != '\r' && character2 != '\t') {
            if (fontRenderContext.am(value2)) {
               value2++;
            } else {
               FontColorState fontColorState = fontRenderContext.ww();
               Glyph glyph = glyphProvider.b(character2);
               if (glyph != null) {
                  glyph.aO(floatValue);
                  float floatValue8 = flag3 ? glyphProvider.a(character, character2) : 0.0F;
                  if (fontColorState.ws() && glyph.wI().xd() != null) {
                     Glyph glyph2 = glyph;
                     glyph = glyphProvider.a(glyph2);

                     while (glyph == null) {
                        glyph = glyphProvider.a(glyph2);
                     }

                     floatValue8 = flag3 ? glyphProvider.a(character, (char)glyph.wI().xc()) : 0.0F;
                     glyph.aO(floatValue);
                  }

                  if (flag2 && fontRenderContext.wA()) {
                     fontRenderContext.ag(false);
                     task.a(glyph.a(floatValue2 + floatValue7 + floatValue8 * floatValue + 0.5F, floatValue3 + 0.5F, this.Jl + floatValue5, this.Jm, floatValue4, this.Jn, true, fontRenderContext));
                     fontRenderContext.ag(true);
                  }

                  task.a(glyph.a(floatValue2 + floatValue7 + floatValue8 * floatValue, floatValue3, this.Jl + floatValue5, this.Jm, floatValue4, this.Jn, false, fontRenderContext));
                  boolean flag4 = glyph.wI().xd() == null;
                  float floatValue9 = value2 == characterArray.length - 1 ? glyph.wO() * floatValue : (glyph.wO() + floatValue8) * floatValue;
                  if (!flag4) {
                     float floatValue10 = fontData.wJ().xm() * floatValue;
                     float floatValue11 = floatValue2 + floatValue7;
                     if (fontColorState.wt()) {
                        float floatValue12 = floatValue3 + floatValue6 / 2.0F;
                        if (flag2 && fontRenderContext.wA()) {
                           fontRenderContext.ag(false);
                           task.a(TextDecorationRect.create(floatValue11 + 0.5F, floatValue12 + 0.5F, floatValue11 + floatValue9, floatValue12 + floatValue10, Integer.MIN_VALUE));
                           fontRenderContext.ag(true);
                        }

                        task.a(TextDecorationRect.create(floatValue11, floatValue12, floatValue11 + floatValue9, floatValue12 + floatValue10, fontRenderContext.wz()));
                     } else if (fontColorState.wu()) {
                        float floatValue13 = fontData.wJ().xl() * floatValue;
                        float floatValue14 = floatValue3 + floatValue6 + floatValue13 * 2.0F;
                        if (flag2 && fontRenderContext.wA()) {
                           fontRenderContext.ag(false);
                           task.a(TextDecorationRect.create(floatValue11 + 0.5F, floatValue14 + 0.5F, floatValue11 + floatValue9, floatValue14 + floatValue10, Integer.MIN_VALUE));
                           fontRenderContext.ag(true);
                        }

                        task.a(TextDecorationRect.create(floatValue11, floatValue14, floatValue11 + floatValue9, floatValue14 + floatValue10, fontRenderContext.wz()));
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
   public void a(RenderTask task, String text, float floatValue, float floatValue2, float floatValue3, int value, boolean flag, boolean flag2, float floatValue4) {
      this.a(task, text, floatValue, floatValue2, floatValue3, value, flag, flag2, floatValue4, 0.0F);
   }

   @Override
   public void wC() {
      ResourceLocation location = this.Jk.xo();
      Minecraft.getMinecraft().getTextureManager().f(location);
      if (this.Jo) {
         GL11.glTexParameterf(3553, 10240, 9729.0F);
         GL11.glTexParameterf(3553, 10241, 9729.0F);
         this.Jo = false;
      }
   }

   @Override
   public float a(String text, float floatValue) {
      return this.Jj.aN(text) * floatValue;
   }

   @Override
   public float b(String text, float floatValue) {
      return this.wS().aO(text) * floatValue;
   }

   @Override
   public float M(float floatValue) {
      return this.Jj.wp() * floatValue;
   }

   @Generated
   public TextMetrics wS() {
      return this.Jj;
   }

   @Generated
   public MsdfFontProvider wT() {
      return this.Jk;
   }

   @Generated
   public float smoothness() {
      return this.Jl;
   }

   @Generated
   public float wU() {
      return this.Jm;
   }

   @Generated
   public float baseWeight() {
      return this.Jn;
   }

   @Generated
   public boolean wV() {
      return this.Jo;
   }
}
