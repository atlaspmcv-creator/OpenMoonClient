package net.minecraft.client.gui;

import com.ibm.icu.text.ArabicShaping;
import com.ibm.icu.text.ArabicShapingException;
import com.ibm.icu.text.Bidi;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GLAllocation;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.renderer.texture.TextureUtil;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.client.resources.IResourceManagerReloadListener;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.util.ResourceLocation;
import org.apache.commons.io.IOUtils;
import org.lwjgl.opengl.GL11;

public class FontRenderer implements IResourceManagerReloadListener {
   private static final String ahM = "ÀÁÂÈÊËÍÓÔÕÚßãõğİıŒœŞşŴŵžȇ\u0000\u0000\u0000\u0000\u0000\u0000\u0000 !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwxyz{|}~\u0000ÇüéâäàåçêëèïîìÄÅÉæÆôöòûùÿÖÜø£Ø×ƒáíóúñÑªº¿®¬½¼¡«»░▒▓│┤╡╢╖╕╣║╗╝╜╛┐└┴┬├─┼╞╟╚╔╩╦╠═╬╧╨╤╥╙╘╒╓╫╪┘┌█▄▌▐▀αβΓπΣσμτΦΘΩδ∞∅∈∩≡±≥≤⌠⌡÷≈°∙·√ⁿ²■\u0000";
   private static final short[] ahN = new short[65536];
   private static final byte[] ahO = new byte[65536];
   private static final ResourceLocation[] unicodePageLocations;
   private final int[] charWidth = new int[256];
   public int FONT_HEIGHT = 9;
   public Random fontRandom = new Random();
   private final byte[] glyphWidth = new byte[65536];
   private final int[] colorCode = new int[32];
   private ResourceLocation locationFontTexture;
   private final TextureManager renderEngine;
   private float posX;
   private float posY;
   private boolean unicodeFlag;
   private boolean bidiFlag;
   private float red;
   private float blue;
   private float green;
   private float alpha;
   private int textColor;
   private boolean randomStyle;
   private boolean boldStyle;
   private boolean italicStyle;
   private boolean underlineStyle;
   private boolean strikethroughStyle;
   public GameSettings gameSettings;
   public ResourceLocation locationFontTextureBase;
   public float offsetBold = 1.0F;
   private final float[] charWidthFloat = new float[256];
   private boolean blend = false;
   private final BlendState oldBlendState = new BlendState();
   private final HashMap<String, Integer> stringWidthCache = new HashMap<>();
   private boolean forceTextureBind;
   private static final int ahQ = 16;
   private static final int ahR = 512;
   private final ByteBuffer glyphBuffer = GLAllocation.createDirectByteBuffer(32768);
   private int glyphCount;
   private ResourceLocation glyphTexture;

   private static int c(char var0) {
      return ahN[var0];
   }

   public FontRenderer(GameSettings var1, ResourceLocation var2, TextureManager var3, boolean var4) {
      this.gameSettings = var1;
      this.locationFontTextureBase = var2;
      this.locationFontTexture = var2;
      this.renderEngine = var3;
      this.unicodeFlag = var4;
      this.locationFontTexture = czd.R(this.locationFontTextureBase);
      this.f(this.locationFontTexture);

      for (int var5 = 0; var5 < 32; var5++) {
         int var6 = (var5 >> 3 & 1) * 85;
         int var7 = (var5 >> 2 & 1) * 170 + var6;
         int var8 = (var5 >> 1 & 1) * 170 + var6;
         int var9 = (var5 & 1) * 170 + var6;
         if (var5 == 6) {
            var7 += 85;
         }

         if (var1.anaglyph) {
            int var10 = (var7 * 30 + var8 * 59 + var9 * 11) / 100;
            int var11 = (var7 * 30 + var8 * 70) / 100;
            int var12 = (var7 * 30 + var9 * 70) / 100;
            var7 = var10;
            var8 = var11;
            var9 = var12;
         }

         if (var5 >= 16) {
            var7 /= 4;
            var8 /= 4;
            var9 /= 4;
         }

         this.colorCode[var5] = (var7 & 0xFF) << 16 | (var8 & 0xFF) << 8 | var9 & 0xFF;
      }

      this.readGlyphSizes();
   }

   @Override
   public void onResourceManagerReload(IResourceManager var1) {
      this.locationFontTexture = czd.R(this.locationFontTextureBase);
      Arrays.fill(unicodePageLocations, null);
      this.readFontTexture();
      this.readGlyphSizes();
   }

   private void readFontTexture() {
      BufferedImage var1;
      try {
         var1 = TextureUtil.readBufferedImage(this.getResourceInputStream(this.locationFontTexture));
      } catch (IOException var21) {
         throw new RuntimeException(var21);
      }

      Properties var2 = czd.Q(this.locationFontTexture);
      this.blend = czd.b(var2, "blend", false);
      int var3 = var1.getWidth();
      int var4 = var1.getHeight();
      int var5 = var3 / 16;
      int var6 = var4 / 16;
      float var7 = var3 / 128.0F;
      float var8 = cak.C(var7, 1.0F, 2.0F);
      this.offsetBold = 1.0F / var8;
      float var9 = czd.a(var2, "offsetBold", -1.0F);
      if (var9 >= 0.0F) {
         this.offsetBold = var9;
      }

      int[] var10 = new int[var3 * var4];
      var1.getRGB(0, 0, var3, var4, var10, 0, var3);

      for (int var11 = 0; var11 < 256; var11++) {
         int var12 = var11 % 16;
         int var13 = var11 / 16;
         int var14 = 0;

         for (var14 = var5 - 1; var14 >= 0; var14--) {
            int var15 = var12 * var5 + var14;
            boolean var16 = true;

            for (int var17 = 0; var17 < var6 && var16; var17++) {
               int var18 = (var13 * var6 + var17) * var3;
               int var19 = var10[var15 + var18];
               int var20 = var19 >> 24 & 0xFF;
               if (var20 > 16) {
                  var16 = false;
                  break;
               }
            }

            if (!var16) {
               break;
            }
         }

         if (var11 == 65) {
         }

         if (var11 == 32) {
            if (var5 <= 8) {
               var14 = (int)(2.0F * var7);
            } else {
               var14 = (int)(1.5F * var7);
            }
         }

         this.charWidthFloat[var11] = (var14 + 1) / var7 + 1.0F;
      }

      czd.a(var2, this.charWidthFloat);

      for (int var22 = 0; var22 < this.charWidth.length; var22++) {
         this.charWidth[var22] = Math.round(this.charWidthFloat[var22]);
      }
   }

   private void readGlyphSizes() {
      InputStream var1 = null;

      try {
         var1 = this.getResourceInputStream(new ResourceLocation("font/glyph_sizes.bin"));
         var1.read(this.glyphWidth);
      } catch (IOException var6) {
         throw new RuntimeException(var6);
      } finally {
         IOUtils.closeQuietly(var1);
      }
   }

   private float a(char var1, boolean var2) {
      if (var1 != ' ' && var1 != 160) {
         int var3 = c(var1);
         return var3 != -1 && !this.unicodeFlag ? this.renderDefaultChar(var3, var2) : this.renderUnicodeChar(var1, var2);
      } else {
         return !this.unicodeFlag ? this.charWidthFloat[var1] : 4.0F;
      }
   }

   private float renderDefaultChar(int var1, boolean var2) {
      int var3 = var1 % 16 * 8;
      int var4 = var1 / 16 * 8;
      int var5 = var2 ? 1 : 0;
      this.bindTexture(this.locationFontTexture);
      float var6 = this.charWidthFloat[var1];
      float var7 = 7.99F;
      this.a(var3 / 128.0F, var4 / 128.0F, (var3 + var7 - 1.0F) / 128.0F, (var4 + 7.99F) / 128.0F, this.posX, this.posY, var7 - 1.0F, 7.99F, var5);
      return var6;
   }

   private ResourceLocation getUnicodePageLocation(int var1) {
      if (unicodePageLocations[var1] == null) {
         unicodePageLocations[var1] = new ResourceLocation(String.format("textures/font/unicode_page_%02x.png", var1));
         unicodePageLocations[var1] = czd.R(unicodePageLocations[var1]);
      }

      return unicodePageLocations[var1];
   }

   private void loadGlyphTexture(int var1) {
      this.bindTexture(this.getUnicodePageLocation(var1));
   }

   private void bindTexture(ResourceLocation var1) {
      if (this.glyphCount > 0 && var1 != this.glyphTexture) {
         this.LD();
      }

      this.f(var1);
      this.glyphTexture = var1;
   }

   private void a(float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9) {
      if (this.glyphCount >= 512) {
         this.LD();
      }

      ByteBuffer var10 = this.glyphBuffer;
      int var11 = this.glyphCount * 4 * 16;
      var10.putFloat(var11, var5 + var9).putFloat(var11 + 4, var6).putFloat(var11 + 8, var1).putFloat(var11 + 12, var2);
      var10.putFloat(var11 + 16, var5 - var9).putFloat(var11 + 20, var6 + var8).putFloat(var11 + 24, var1).putFloat(var11 + 28, var4);
      var10.putFloat(var11 + 32, var5 + var7 - var9).putFloat(var11 + 36, var6 + var8).putFloat(var11 + 40, var3).putFloat(var11 + 44, var4);
      var10.putFloat(var11 + 48, var5 + var7 + var9).putFloat(var11 + 52, var6).putFloat(var11 + 56, var3).putFloat(var11 + 60, var2);
      this.glyphCount++;
   }

   private void LD() {
      if (this.glyphCount != 0) {
         ByteBuffer var1 = this.glyphBuffer;
         var1.position(0);
         GL11.glVertexPointer(2, 5126, 16, var1);
         var1.position(8);
         GL11.glTexCoordPointer(2, 5126, 16, var1);
         var1.position(0);
         GL11.glEnableClientState(32884);
         GL11.glEnableClientState(32888);
         GL11.glDrawArrays(7, 0, this.glyphCount * 4);
         GL11.glDisableClientState(32888);
         GL11.glDisableClientState(32884);
         this.glyphCount = 0;
      }
   }

   private float renderUnicodeChar(char var1, boolean var2) {
      if (this.glyphWidth[var1] == 0) {
         return 0.0F;
      }

      int var3 = var1 / 256;
      this.loadGlyphTexture(var3);
      int var4 = this.glyphWidth[var1] >>> 4;
      int var5 = this.glyphWidth[var1] & 15;
      float var6 = var4;
      float var7 = var5 + 1;
      float var8 = var1 % 16 * 16 + var6;
      float var9 = (var1 & 255) / 16 * 16;
      float var10 = var7 - var6 - 0.02F;
      float var11 = var2 ? 1.0F : 0.0F;
      this.a(var8 / 256.0F, var9 / 256.0F, (var8 + var10) / 256.0F, (var9 + 15.98F) / 256.0F, this.posX, this.posY, var10 / 2.0F, 7.99F, var11);
      return (var7 - var6) / 2.0F + 1.0F;
   }

   public int drawStringWithShadow(String var1, float var2, float var3, int var4) {
      return this.drawString(var1, var2, var3, var4, true);
   }

   public int b(String var1, float var2, float var3, int var4) {
      return this.drawString(var1, var2, var3, var4, false);
   }

   public int drawString(String var1, float var2, float var3, int var4, boolean var5) {
      this.forceTextureBind = true;
      this.enableAlpha();
      if (this.blend) {
         GlStateManager.c(this.oldBlendState);
         GlStateManager.RH();
         GlStateManager.blendFunc(770, 771);
      }

      this.resetStyles();
      int var7;
      if (var5) {
         var7 = this.renderString(var1, var2 + 1.0F, var3 + 1.0F, var4, true);
         var7 = Math.max(var7, this.renderString(var1, var2, var3, var4, false));
      } else {
         var7 = this.renderString(var1, var2, var3, var4, false);
      }

      if (this.blend) {
         GlStateManager.d(this.oldBlendState);
      }

      return var7;
   }

   private String bidiReorder(String var1) {
      try {
         Bidi var2 = new Bidi(new ArabicShaping(8).shape(var1), 127);
         var2.setReorderingMode(0);
         return var2.writeReordered(2);
      } catch (ArabicShapingException var3) {
         return var1;
      }
   }

   private void resetStyles() {
      this.randomStyle = false;
      this.boldStyle = false;
      this.italicStyle = false;
      this.underlineStyle = false;
      this.strikethroughStyle = false;
   }

   private void renderStringAtPos(String var1, boolean var2) {
      for (int var3 = 0; var3 < var1.length(); var3++) {
         char var4 = var1.charAt(var3);
         if (var4 == 167 && var3 + 1 < var1.length()) {
            byte var9 = ahO[var1.charAt(var3 + 1)];
            if (var9 < 16) {
               this.randomStyle = false;
               this.boldStyle = false;
               this.strikethroughStyle = false;
               this.underlineStyle = false;
               this.italicStyle = false;
               if (var9 < 0 || var9 > 15) {
                  var9 = 15;
               }

               if (var2) {
                  var9 += 16;
               }

               int var11 = this.colorCode[var9];
               if (cak.axg()) {
                  var11 = cnj.bX(var9, var11);
               }

               this.textColor = var11;
               this.LD();
               this.setColor((var11 >> 16) / 255.0F, (var11 >> 8 & 0xFF) / 255.0F, (var11 & 0xFF) / 255.0F, this.alpha);
            } else if (var9 == 16) {
               this.randomStyle = true;
            } else if (var9 == 17) {
               this.boldStyle = true;
            } else if (var9 == 18) {
               this.strikethroughStyle = true;
            } else if (var9 == 19) {
               this.underlineStyle = true;
            } else if (var9 == 20) {
               this.italicStyle = true;
            } else if (var9 == 21) {
               this.randomStyle = false;
               this.boldStyle = false;
               this.strikethroughStyle = false;
               this.underlineStyle = false;
               this.italicStyle = false;
               this.LD();
               this.setColor(this.red, this.blue, this.green, this.alpha);
            }

            var3++;
         } else {
            int var5 = c(var4);
            if (this.randomStyle && var5 != -1) {
               int var6 = this.d(var4);

               char var7;
               do {
                  var5 = this.fontRandom
                     .nextInt(
                        "ÀÁÂÈÊËÍÓÔÕÚßãõğİıŒœŞşŴŵžȇ\u0000\u0000\u0000\u0000\u0000\u0000\u0000 !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwxyz{|}~\u0000ÇüéâäàåçêëèïîìÄÅÉæÆôöòûùÿÖÜø£Ø×ƒáíóúñÑªº¿®¬½¼¡«»░▒▓│┤╡╢╖╕╣║╗╝╜╛┐└┴┬├─┼╞╟╚╔╩╦╠═╬╧╨╤╥╙╘╒╓╫╪┘┌█▄▌▐▀αβΓπΣσμτΦΘΩδ∞∅∈∩≡±≥≤⌠⌡÷≈°∙·√ⁿ²■\u0000"
                           .length()
                     );
                  var7 = "ÀÁÂÈÊËÍÓÔÕÚßãõğİıŒœŞşŴŵžȇ\u0000\u0000\u0000\u0000\u0000\u0000\u0000 !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwxyz{|}~\u0000ÇüéâäàåçêëèïîìÄÅÉæÆôöòûùÿÖÜø£Ø×ƒáíóúñÑªº¿®¬½¼¡«»░▒▓│┤╡╢╖╕╣║╗╝╜╛┐└┴┬├─┼╞╟╚╔╩╦╠═╬╧╨╤╥╙╘╒╓╫╪┘┌█▄▌▐▀αβΓπΣσμτΦΘΩδ∞∅∈∩≡±≥≤⌠⌡÷≈°∙·√ⁿ²■\u0000"
                     .charAt(var5);
               } while (var6 != this.d(var7));

               var4 = var7;
            }

            float var10 = var5 != -1 && !this.unicodeFlag ? this.offsetBold : 0.5F;
            boolean var12 = (var4 == 0 || var5 == -1 || this.unicodeFlag) && var2;
            if (var12) {
               this.posX -= var10;
               this.posY -= var10;
            }

            float var8 = this.a(var4, this.italicStyle);
            if (var12) {
               this.posX += var10;
               this.posY += var10;
            }

            if (this.boldStyle) {
               this.posX += var10;
               if (var12) {
                  this.posX -= var10;
                  this.posY -= var10;
               }

               this.a(var4, this.italicStyle);
               this.posX -= var10;
               if (var12) {
                  this.posX += var10;
                  this.posY += var10;
               }

               var8 += var10;
            }

            this.doDraw(var8);
         }
      }

      this.LD();
   }

   protected void doDraw(float var1) {
      if (this.strikethroughStyle || this.underlineStyle) {
         this.LD();
      }

      if (this.strikethroughStyle) {
         Tessellator var2 = Tessellator.getInstance();
         WorldRenderer var3 = var2.getWorldRenderer();
         GlStateManager.disableTexture2D();
         var3.begin(7, DefaultVertexFormats.aqD);
         var3.pos(this.posX, this.posY + this.FONT_HEIGHT / 2, 0.0).endVertex();
         var3.pos(this.posX + var1, this.posY + this.FONT_HEIGHT / 2, 0.0).endVertex();
         var3.pos(this.posX + var1, this.posY + this.FONT_HEIGHT / 2 - 1.0F, 0.0).endVertex();
         var3.pos(this.posX, this.posY + this.FONT_HEIGHT / 2 - 1.0F, 0.0).endVertex();
         var2.draw();
         GlStateManager.enableTexture2D();
      }

      if (this.underlineStyle) {
         Tessellator var5 = Tessellator.getInstance();
         WorldRenderer var6 = var5.getWorldRenderer();
         GlStateManager.disableTexture2D();
         var6.begin(7, DefaultVertexFormats.aqD);
         int var4 = this.underlineStyle ? -1 : 0;
         var6.pos(this.posX + var4, this.posY + this.FONT_HEIGHT, 0.0).endVertex();
         var6.pos(this.posX + var1, this.posY + this.FONT_HEIGHT, 0.0).endVertex();
         var6.pos(this.posX + var1, this.posY + this.FONT_HEIGHT - 1.0F, 0.0).endVertex();
         var6.pos(this.posX + var4, this.posY + this.FONT_HEIGHT - 1.0F, 0.0).endVertex();
         var5.draw();
         GlStateManager.enableTexture2D();
      }

      this.posX += var1;
   }

   private int renderStringAligned(String var1, int var2, int var3, int var4, int var5, boolean var6) {
      if (this.bidiFlag) {
         int var7 = this.getStringWidth(this.bidiReorder(var1));
         var2 = var2 + var4 - var7;
      }

      return this.renderString(var1, var2, var3, var5, var6);
   }

   private int renderString(String var1, float var2, float var3, int var4, boolean var5) {
      if (var1 == null) {
         return 0;
      }

      if (this.bidiFlag) {
         var1 = this.bidiReorder(var1);
      }

      if ((var4 & -67108864) == 0) {
         var4 |= -16777216;
      }

      if (var5) {
         var4 = (var4 & 16579836) >> 2 | var4 & 0xFF000000;
      }

      this.red = (var4 >> 16 & 0xFF) / 255.0F;
      this.blue = (var4 >> 8 & 0xFF) / 255.0F;
      this.green = (var4 & 0xFF) / 255.0F;
      this.alpha = (var4 >> 24 & 0xFF) / 255.0F;
      this.setColor(this.red, this.blue, this.green, this.alpha);
      this.posX = var2;
      this.posY = var3;
      this.renderStringAtPos(var1, var5);
      return (int)this.posX;
   }

   public int getStringWidth(String var1) {
      if (this.stringWidthCache.containsKey(var1)) {
         return this.stringWidthCache.get(var1);
      }

      if (var1 == null) {
         return 0;
      }

      float var2 = 0.0F;
      boolean var3 = false;

      for (int var4 = 0; var4 < var1.length(); var4++) {
         char var5 = var1.charAt(var4);
         float var6 = this.e(var5);
         if (var6 < 0.0F && var4 < var1.length() - 1) {
            var5 = var1.charAt(++var4);
            if (var5 == 'l' || var5 == 'L') {
               var3 = true;
            } else if (var5 == 'r' || var5 == 'R') {
               var3 = false;
            }

            var6 = 0.0F;
         }

         var2 += var6;
         if (var3 && var6 > 0.0F) {
            var2 += this.unicodeFlag ? 1.0F : this.offsetBold;
         }
      }

      this.stringWidthCache.put(var1, Math.round(var2));
      return Math.round(var2);
   }

   public int d(char var1) {
      return Math.round(this.e(var1));
   }

   private float e(char var1) {
      if (var1 == 167) {
         return -1.0F;
      }

      if (var1 != ' ' && var1 != 160) {
         int var2 = c(var1);
         if (var1 > 0 && var2 != -1 && !this.unicodeFlag) {
            return this.charWidthFloat[var2];
         }

         if (this.glyphWidth[var1] != 0) {
            int var3 = this.glyphWidth[var1] >>> 4;
            int var4 = this.glyphWidth[var1] & 15;
            if (var4 > 7) {
               var4 = 15;
               var3 = 0;
            }

            var4++;
            return (var4 - var3) / 2 + 1;
         } else {
            return 0.0F;
         }
      } else {
         return this.charWidthFloat[32];
      }
   }

   public String trimStringToWidth(String var1, int var2) {
      return this.trimStringToWidth(var1, var2, false);
   }

   public String trimStringToWidth(String var1, int var2, boolean var3) {
      StringBuilder var4 = new StringBuilder();
      float var5 = 0.0F;
      int var6 = var3 ? var1.length() - 1 : 0;
      int var7 = var3 ? -1 : 1;
      boolean var8 = false;
      boolean var9 = false;

      for (int var10 = var6; var10 >= 0 && var10 < var1.length() && var5 < var2; var10 += var7) {
         char var11 = var1.charAt(var10);
         float var12 = this.e(var11);
         if (var8) {
            var8 = false;
            if (var11 == 'l' || var11 == 'L') {
               var9 = true;
            } else if (var11 == 'r' || var11 == 'R') {
               var9 = false;
            }
         } else if (var12 < 0.0F) {
            var8 = true;
         } else {
            var5 += var12;
            if (var9) {
               var5++;
            }
         }

         if (var5 > var2) {
            break;
         }

         if (var3) {
            var4.insert(0, var11);
         } else {
            var4.append(var11);
         }
      }

      return var4.toString();
   }

   private String trimStringNewline(String var1) {
      while (var1 != null && var1.endsWith("\n")) {
         var1 = var1.substring(0, var1.length() - 1);
      }

      return var1;
   }

   public void drawSplitString(String var1, int var2, int var3, int var4, int var5) {
      if (this.blend) {
         GlStateManager.c(this.oldBlendState);
         GlStateManager.RH();
         GlStateManager.blendFunc(770, 771);
      }

      this.resetStyles();
      this.textColor = var5;
      var1 = this.trimStringNewline(var1);
      this.renderSplitString(var1, var2, var3, var4, false);
      if (this.blend) {
         GlStateManager.d(this.oldBlendState);
      }
   }

   private void renderSplitString(String var1, int var2, int var3, int var4, boolean var5) {
      for (String var7 : this.listFormattedStringToWidth(var1, var4)) {
         this.renderStringAligned(var7, var2, var3, var4, this.textColor, var5);
         var3 += this.FONT_HEIGHT;
      }
   }

   public int splitStringWidth(String var1, int var2) {
      return this.FONT_HEIGHT * this.listFormattedStringToWidth(var1, var2).size();
   }

   public void setUnicodeFlag(boolean var1) {
      this.unicodeFlag = var1;
   }

   public boolean getUnicodeFlag() {
      return this.unicodeFlag;
   }

   public void setBidiFlag(boolean var1) {
      this.bidiFlag = var1;
   }

   public List<String> listFormattedStringToWidth(String var1, int var2) {
      return Arrays.asList(this.b(var1, var2, 0).split("\n"));
   }

   String b(String var1, int var2, int var3) {
      if (var3 > 100) {
         return var1;
      }

      if (var1.length() <= 1) {
         return var1;
      }

      int var4 = this.sizeStringToWidth(var1, var2);
      if (var1.length() <= var4) {
         return var1;
      }

      String var5 = var1.substring(0, var4);
      char var6 = var1.charAt(var4);
      boolean var7 = var6 == ' ' || var6 == '\n';
      String var8 = getFormatFromString(var5) + var1.substring(var4 + (var7 ? 1 : 0));
      return var5 + "\n" + this.b(var8, var2, var3 + 1);
   }

   private int sizeStringToWidth(String var1, int var2) {
      int var3 = var1.length();
      float var4 = 0.0F;
      int var5 = 0;
      int var6 = -1;
      boolean var7 = false;

      while (var5 < var3) {
         char var8 = var1.charAt(var5);
         switch (var8) {
            case '\n':
               var5--;
               break;
            case ' ':
               var6 = var5;
            default:
               var4 += this.d(var8);
               if (var7) {
                  var4++;
               }
               break;
            case '§':
               if (var5 < var3 - 1) {
                  char var9 = var1.charAt(++var5);
                  if (var9 == 'l' || var9 == 'L') {
                     var7 = true;
                  } else if (var9 == 'r' || var9 == 'R' || isFormatColor(var9)) {
                     var7 = false;
                  }
               }
         }

         if (var8 == '\n') {
            var6 = ++var5;
            break;
         }

         if (Math.round(var4) > var2) {
            break;
         }

         var5++;
      }

      return var5 != var3 && var6 != -1 && var6 < var5 ? var6 : var5;
   }

   private static boolean isFormatColor(char var0) {
      return var0 >= '0' && var0 <= '9' || var0 >= 'a' && var0 <= 'f' || var0 >= 'A' && var0 <= 'F';
   }

   private static boolean isFormatSpecial(char var0) {
      return var0 >= 'k' && var0 <= 'o' || var0 >= 'K' && var0 <= 'O' || var0 == 'r' || var0 == 'R';
   }

   public static String getFormatFromString(String var0) {
      StringBuilder var1 = new StringBuilder();
      int var2 = -1;
      int var3 = var0.length();

      while ((var2 = var0.indexOf(167, var2 + 1)) != -1) {
         if (var2 < var3 - 1) {
            char var4 = var0.charAt(var2 + 1);
            if (isFormatColor(var4)) {
               var1 = new StringBuilder("§" + var4);
            } else if (isFormatSpecial(var4)) {
               var1.append("§").append(var4);
            }
         }
      }

      return var1.toString();
   }

   public boolean getBidiFlag() {
      return this.bidiFlag;
   }

   public int h(char var1) {
      int var2 = "0123456789abcdef".indexOf(var1);
      if (var2 >= 0 && var2 < this.colorCode.length) {
         int var3 = this.colorCode[var2];
         if (cak.axg()) {
            var3 = cnj.bX(var2, var3);
         }

         return var3;
      } else {
         return 16777215;
      }
   }

   protected void setColor(float var1, float var2, float var3, float var4) {
      GlStateManager.color(var1, var2, var3, var4);
   }

   protected void enableAlpha() {
      GlStateManager.LH();
   }

   protected void f(ResourceLocation var1) {
      if (this.renderEngine.Wv() != var1 || this.forceTextureBind) {
         this.renderEngine.f(var1);
         this.forceTextureBind = false;
      }
   }

   public void LI() {
      this.stringWidthCache.clear();
   }

   protected InputStream getResourceInputStream(ResourceLocation var1) throws IOException {
      return Minecraft.getMinecraft().getResourceManager().getResource(var1).getInputStream();
   }

   static {
      Arrays.fill(ahN, (short)-1);

      for (int var0 = "ÀÁÂÈÊËÍÓÔÕÚßãõğİıŒœŞşŴŵžȇ\u0000\u0000\u0000\u0000\u0000\u0000\u0000 !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwxyz{|}~\u0000ÇüéâäàåçêëèïîìÄÅÉæÆôöòûùÿÖÜø£Ø×ƒáíóúñÑªº¿®¬½¼¡«»░▒▓│┤╡╢╖╕╣║╗╝╜╛┐└┴┬├─┼╞╟╚╔╩╦╠═╬╧╨╤╥╙╘╒╓╫╪┘┌█▄▌▐▀αβΓπΣσμτΦΘΩδ∞∅∈∩≡±≥≤⌠⌡÷≈°∙·√ⁿ²■\u0000"
               .length()
            - 1;
         var0 >= 0;
         var0--
      ) {
         ahN["ÀÁÂÈÊËÍÓÔÕÚßãõğİıŒœŞşŴŵžȇ\u0000\u0000\u0000\u0000\u0000\u0000\u0000 !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwxyz{|}~\u0000ÇüéâäàåçêëèïîìÄÅÉæÆôöòûùÿÖÜø£Ø×ƒáíóúñÑªº¿®¬½¼¡«»░▒▓│┤╡╢╖╕╣║╗╝╜╛┐└┴┬├─┼╞╟╚╔╩╦╠═╬╧╨╤╥╙╘╒╓╫╪┘┌█▄▌▐▀αβΓπΣσμτΦΘΩδ∞∅∈∩≡±≥≤⌠⌡÷≈°∙·√ⁿ²■\u0000"
            .charAt(var0)] = (short)var0;
      }

      Arrays.fill(ahO, (byte)-1);
      String var3 = "0123456789abcdefklmnor";

      for (int var1 = 0; var1 < var3.length(); var1++) {
         char var2 = var3.charAt(var1);
         ahO[var2] = (byte)var1;
         ahO[Character.toUpperCase(var2)] = (byte)var1;
      }

      for (int var4 = 128; var4 < 65536; var4++) {
         char var5 = Character.toLowerCase((char)var4);
         if (var5 < 128 && ahO[var5] >= 0) {
            ahO[var4] = ahO[var5];
         }
      }

      unicodePageLocations = new ResourceLocation[256];
   }
}
