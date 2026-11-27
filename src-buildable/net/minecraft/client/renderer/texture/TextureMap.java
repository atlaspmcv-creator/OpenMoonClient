package net.minecraft.client.renderer.texture;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.awt.Dimension;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.Map.Entry;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.StitcherException;
import net.minecraft.client.resources.IResource;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.client.resources.data.AnimationMetadataSection;
import net.minecraft.client.resources.data.TextureMetadataSection;
import net.minecraft.crash.CrashReport;
import net.minecraft.crash.CrashReportCategory;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ReportedException;
import net.minecraft.util.ResourceLocation;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class TextureMap extends AbstractTexture implements ITickableTextureObject {
   private static final boolean ENABLE_SKIP = Boolean.parseBoolean(System.getProperty("fml.skipFirstTextureLoad", "true"));
   private static final Logger logger = LogManager.getLogger();
   public static final ResourceLocation LOCATION_MISSING_TEXTURE = new ResourceLocation("missingno");
   public static final ResourceLocation locationBlocksTexture = new ResourceLocation("textures/atlas/blocks.png");
   private final List<TextureAtlasSprite> listAnimatedSprites;
   private final Map<String, TextureAtlasSprite> mapRegisteredSprites;
   private final Map<String, TextureAtlasSprite> mapUploadedSprites;
   private final String basePath;
   private final IIconCreator iconCreator;
   private int mipmapLevels;
   private final TextureAtlasSprite missingImage;
   private boolean skipFirst = false;
   private TextureAtlasSprite[] iconGrid = null;
   private int iconGridSize = -1;
   private int iconGridCountX = -1;
   private int iconGridCountY = -1;
   private double iconGridSizeU = -1.0;
   private double iconGridSizeV = -1.0;
   private final cza counterIndexInMap = new cza(0);
   public int atlasWidth = 0;
   public int atlasHeight = 0;
   private int countAnimationsActive;
   private int frameCountAnimations;

   public TextureMap(String var1) {
      this(var1, null);
   }

   public TextureMap(String var1, boolean var2) {
      this(var1, null, var2);
   }

   public TextureMap(String var1, IIconCreator var2) {
      this(var1, var2, false);
   }

   public TextureMap(String var1, IIconCreator var2, boolean var3) {
      this.listAnimatedSprites = Lists.newArrayList();
      this.mapRegisteredSprites = Maps.newHashMap();
      this.mapUploadedSprites = Maps.newHashMap();
      this.missingImage = new TextureAtlasSprite("missingno");
      this.basePath = var1;
      this.iconCreator = var2;
      this.skipFirst = var3 && ENABLE_SKIP;
   }

   private void initMissingImage() {
      int var1 = this.WC();
      int[] var2 = this.dR(var1);
      this.missingImage.dK(var1);
      this.missingImage.dL(var1);
      int[][] var3 = new int[this.mipmapLevels + 1][];
      var3[0] = var2;
      this.missingImage.setFramesTextureData(Lists.newArrayList(new int[][][]{var3}));
      this.missingImage.dO(this.counterIndexInMap.aQw());
   }

   @Override
   public void loadTexture(IResourceManager var1) throws IOException {
      if (this.iconCreator != null) {
         this.loadSprites(var1, this.iconCreator);
      }
   }

   public void loadSprites(IResourceManager var1, IIconCreator var2) {
      this.mapRegisteredSprites.clear();
      this.counterIndexInMap.si();
      var2.registerSprites(this);
      if (this.mipmapLevels >= 4) {
         this.mipmapLevels = this.a(this.mapRegisteredSprites, var1);
         cak.fP("Mipmap levels: " + this.mipmapLevels);
      }

      this.initMissingImage();
      this.deleteGlTexture();
      this.loadTextureAtlas(var1);
   }

   public void loadTextureAtlas(IResourceManager var1) {
      cak.fM("Multitexture: " + cak.TF());
      if (cak.TF()) {
         for (TextureAtlasSprite var3 : this.mapUploadedSprites.values()) {
            var3.Wp();
         }
      }

      cnd.a(this);
      cnn.a(this);
      cmw.a(this);
      int var31 = czy.Iz();
      Stitcher var32 = new Stitcher(var31, var31, true, 0, this.mipmapLevels);
      this.mapUploadedSprites.clear();
      this.listAnimatedSprites.clear();
      int var4 = Integer.MAX_VALUE;
      int var5 = this.WC();
      this.iconGridSize = var5;
      int var6 = 1 << this.mipmapLevels;
      int var7 = 0;
      int var8 = 0;

      for (Entry var10 : this.mapRegisteredSprites.entrySet()) {
         if (!this.skipFirst) {
            TextureAtlasSprite var34 = (TextureAtlasSprite)var10.getValue();
            ResourceLocation var36 = new ResourceLocation(var34.getIconName());
            ResourceLocation var40 = this.completeResourceLocation(var36, 0);
            var34.a(this.counterIndexInMap);
            if (var34.hasCustomLoader(var1, var36)) {
               if (!var34.load(var1, var36)) {
                  var4 = Math.min(var4, Math.min(var34.getIconWidth(), var34.getIconHeight()));
                  var32.addSprite(var34);
                  cak.fL("Custom loader (skipped): " + var34);
                  var8++;
               }

               cak.fL("Custom loader: " + var34);
               var7++;
            } else {
               try {
                  IResource var43 = var1.getResource(var40);
                  BufferedImage[] var47 = new BufferedImage[1 + this.mipmapLevels];
                  var47[0] = TextureUtil.readBufferedImage(var43.getInputStream());
                  int var49 = var47[0].getWidth();
                  int var51 = var47[0].getHeight();
                  if (var49 < 1 || var51 < 1) {
                     cak.fN("Invalid sprite size: " + var34);
                     continue;
                  }

                  if (var49 < var5 || this.mipmapLevels > 0) {
                     int var54 = this.mipmapLevels > 0 ? czy.cv(var49, var5) : czy.cw(var49, var5);
                     if (var54 != var49) {
                        if (!czy.ic(var49)) {
                           cak.fP("Scaled non power of 2: " + var34.getIconName() + ", " + var49 + " -> " + var54);
                        } else {
                           cak.fP("Scaled too small texture: " + var34.getIconName() + ", " + var49 + " -> " + var54);
                        }

                        int var56 = var51 * var54 / var49;
                        var47[0] = czy.a(var47[0], var54);
                     }
                  }

                  TextureMetadataSection var55 = var43.getMetadata("texture");
                  if (var55 != null) {
                     List var57 = var55.getListMipmaps();
                     if (!var57.isEmpty()) {
                        int var20 = var47[0].getWidth();
                        int var21 = var47[0].getHeight();
                        if (MathHelper.roundUpToPowerOfTwo(var20) != var20 || MathHelper.roundUpToPowerOfTwo(var21) != var21) {
                           throw new RuntimeException("Unable to load extra miplevels, source-texture is not power of two");
                        }
                     }

                     for (int var60 : var57) {
                        if (var60 > 0 && var60 < var47.length - 1 && var47[var60] == null) {
                           ResourceLocation var22 = this.completeResourceLocation(var36, var60);

                           try {
                              var47[var60] = TextureUtil.readBufferedImage(var1.getResource(var22).getInputStream());
                           } catch (IOException var28) {
                              logger.error("Unable to load miplevel {} from: {}", new Object[]{var60, var22, var28});
                           }
                        }
                     }
                  }

                  AnimationMetadataSection var58 = var43.getMetadata("animation");
                  var34.loadSprite(var47, var58);
               } catch (RuntimeException var29) {
                  logger.error("Unable to parse metadata from " + var40, var29);
                  continue;
               } catch (IOException var30) {
                  logger.error("Using missing texture, unable to load " + var40 + ", " + var30.getClass().getName());
                  continue;
               }

               var4 = Math.min(var4, Math.min(var34.getIconWidth(), var34.getIconHeight()));
               int var44 = Math.min(Integer.lowestOneBit(var34.getIconWidth()), Integer.lowestOneBit(var34.getIconHeight()));
               if (var44 < var6) {
                  logger.warn(
                     "Texture {} with size {}x{} limits mip level from {} to {}",
                     new Object[]{
                        var40, var34.getIconWidth(), var34.getIconHeight(), MathHelper.calculateLogBaseTwo(var6), MathHelper.calculateLogBaseTwo(var44)
                     }
                  );
                  var6 = var44;
               }

               var32.addSprite(var34);
            }
            continue;
         }
         break;
      }

      if (var7 > 0) {
         cak.fM("Custom loader sprites: " + var7);
      }

      if (var8 > 0) {
         cak.fM("Custom loader sprites (skipped): " + var8);
      }

      int var33 = Math.min(var4, var6);
      int var11 = MathHelper.calculateLogBaseTwo(var33);
      if (var11 < 0) {
         var11 = 0;
      }

      if (var11 < this.mipmapLevels) {
         logger.warn("{}: dropping miplevel from {} to {}, because of minimum power of two: {}", new Object[]{this.basePath, this.mipmapLevels, var11, var33});
         this.mipmapLevels = var11;
      }

      for (TextureAtlasSprite var13 : this.mapRegisteredSprites.values()) {
         if (this.skipFirst) {
            break;
         }

         try {
            var13.generateMipmaps(this.mipmapLevels);
         } catch (Throwable var27) {
            CrashReport var15 = CrashReport.makeCrashReport(var27, "Applying mipmap");
            CrashReportCategory var16 = var15.makeCategory("Sprite being mipmapped");
            var16.addCrashSectionCallable("Sprite name", () -> var13.getIconName());
            var16.addCrashSectionCallable("Sprite size", () -> var13.getIconWidth() + " x " + var13.getIconHeight());
            var16.addCrashSectionCallable("Sprite frames", () -> var13.getFrameCount() + " frames");
            var16.addCrashSection("Mipmap levels", this.mipmapLevels);
            throw new ReportedException(var15);
         }
      }

      this.missingImage.generateMipmaps(this.mipmapLevels);
      var32.addSprite(this.missingImage);
      this.skipFirst = false;

      try {
         var32.doStitch();
      } catch (StitcherException var26) {
         throw var26;
      }

      logger.info("Created: {}x{} {}-atlas", new Object[]{var32.getCurrentWidth(), var32.getCurrentHeight(), this.basePath});
      if (cak.axp()) {
         cwn.a(this.getGlTextureId(), this.mipmapLevels, var32.getCurrentWidth(), var32.getCurrentHeight(), var32, this);
      } else {
         TextureUtil.allocateTextureImpl(this.getGlTextureId(), this.mipmapLevels, var32.getCurrentWidth(), var32.getCurrentHeight());
      }

      HashMap var35 = Maps.newHashMap(this.mapRegisteredSprites);

      for (TextureAtlasSprite var14 : var32.getStichSlots()) {
         String var45 = var14.getIconName();
         var35.remove(var45);
         this.mapUploadedSprites.put(var45, var14);

         try {
            if (cak.axp()) {
               cwn.a(
                  this,
                  var14.getIconName(),
                  var14.getFrameTextureData(0),
                  var14.getIconWidth(),
                  var14.getIconHeight(),
                  var14.getOriginX(),
                  var14.getOriginY(),
                  false,
                  false
               );
            } else {
               TextureUtil.uploadTextureMipmap(
                  var14.getFrameTextureData(0), var14.getIconWidth(), var14.getIconHeight(), var14.getOriginX(), var14.getOriginY(), false, false
               );
            }
         } catch (Throwable var25) {
            CrashReport var17 = CrashReport.makeCrashReport(var25, "Stitching texture atlas");
            CrashReportCategory var18 = var17.makeCategory("Texture being stitched together");
            var18.addCrashSection("Atlas path", this.basePath);
            var18.addCrashSection("Sprite", var14);
            throw new ReportedException(var17);
         }

         if (var14.hasAnimationMetadata()) {
            var14.dP(this.listAnimatedSprites.size());
            this.listAnimatedSprites.add(var14);
         }
      }

      for (TextureAtlasSprite var41 : var35.values()) {
         var41.copyFrom(this.missingImage);
      }

      cak.fP("Animated sprites: " + this.listAnimatedSprites.size());
      if (cak.TF()) {
         int var39 = var32.getCurrentWidth();
         int var42 = var32.getCurrentHeight();

         for (TextureAtlasSprite var48 : var32.getStichSlots()) {
            var48.sheetWidth = var39;
            var48.sheetHeight = var42;
            var48.mipmapLevels = this.mipmapLevels;
            TextureAtlasSprite var50 = var48.spriteSingle;
            if (var50 != null) {
               if (var50.getIconWidth() <= 0) {
                  var50.dK(var48.getIconWidth());
                  var50.dL(var48.getIconHeight());
                  var50.initSprite(var48.getIconWidth(), var48.getIconHeight(), 0, 0, false);
                  var50.clearFramesTextureData();
                  List var52 = var48.Wq();
                  var50.setFramesTextureData(var52);
                  var50.a(var48.Wr());
               }

               var50.sheetWidth = var39;
               var50.sheetHeight = var42;
               var50.mipmapLevels = this.mipmapLevels;
               var50.dP(var48.Wm());
               var48.Wo();
               boolean var53 = false;
               boolean var19 = true;

               try {
                  TextureUtil.uploadTextureMipmap(
                     var50.getFrameTextureData(0), var50.getIconWidth(), var50.getIconHeight(), var50.getOriginX(), var50.getOriginY(), var53, var19
                  );
               } catch (Exception var24) {
                  cak.fM("Error uploading sprite single: " + var50 + ", parent: " + var48);
                  var24.printStackTrace();
               }
            }
         }

         cak.Iy().getTextureManager().f(locationBlocksTexture);
      }

      this.aE(var32.getCurrentWidth(), var32.getCurrentHeight());
      if (cak.a(System.getProperty("saveTextureMap"), "true")) {
         cak.fM("Exporting texture map: " + this.basePath);
         czy.c("debug/" + this.basePath.replaceAll("/", "_"), this.getGlTextureId(), this.mipmapLevels, var32.getCurrentWidth(), var32.getCurrentHeight());
      }
   }

   public ResourceLocation n(ResourceLocation var1) {
      return this.completeResourceLocation(var1, 0);
   }

   public ResourceLocation completeResourceLocation(ResourceLocation var1, int var2) {
      return this.p(var1)
         ? new ResourceLocation(var1.getResourceDomain(), var1.getResourcePath() + ".png")
         : (
            var2 == 0
               ? new ResourceLocation(var1.getResourceDomain(), String.format("%s/%s%s", this.basePath, var1.getResourcePath(), ".png"))
               : new ResourceLocation(var1.getResourceDomain(), String.format("%s/mipmaps/%s.%d%s", this.basePath, var1.getResourcePath(), var2, ".png"))
         );
   }

   public TextureAtlasSprite getAtlasSprite(String var1) {
      TextureAtlasSprite var2 = this.mapUploadedSprites.get(var1);
      if (var2 == null) {
         var2 = this.missingImage;
      }

      return var2;
   }

   public void Wx() {
      boolean var1 = false;
      boolean var2 = false;
      TextureUtil.bindTexture(this.getGlTextureId());
      int var3 = 0;

      for (TextureAtlasSprite var5 : this.listAnimatedSprites) {
         if (this.h(var5)) {
            var5.updateAnimation();
            if (var5.Wn()) {
               var3++;
            }

            if (var5.spriteNormal != null) {
               var1 = true;
            }

            if (var5.spriteSpecular != null) {
               var2 = true;
            }
         }
      }

      if (cak.TF()) {
         for (TextureAtlasSprite var11 : this.listAnimatedSprites) {
            if (this.h(var11)) {
               TextureAtlasSprite var6 = var11.spriteSingle;
               if (var6 != null) {
                  if (var11 == czy.buy || var11 == czy.bux) {
                     var6.frameCounter = var11.frameCounter;
                  }

                  var11.Wo();
                  var6.updateAnimation();
                  if (var6.Wn()) {
                     var3++;
                  }
               }
            }
         }

         TextureUtil.bindTexture(this.getGlTextureId());
      }

      if (cak.axp()) {
         if (var1) {
            TextureUtil.bindTexture(this.VL().beL);

            for (TextureAtlasSprite var12 : this.listAnimatedSprites) {
               if (var12.spriteNormal != null && this.h(var12)) {
                  if (var12 == czy.buy || var12 == czy.bux) {
                     var12.spriteNormal.frameCounter = var12.frameCounter;
                  }

                  var12.spriteNormal.updateAnimation();
                  if (var12.spriteNormal.Wn()) {
                     var3++;
                  }
               }
            }
         }

         if (var2) {
            TextureUtil.bindTexture(this.VL().beM);

            for (TextureAtlasSprite var13 : this.listAnimatedSprites) {
               if (var13.spriteSpecular != null && this.h(var13)) {
                  if (var13 == czy.buy || var13 == czy.bux) {
                     var13.spriteNormal.frameCounter = var13.frameCounter;
                  }

                  var13.spriteSpecular.updateAnimation();
                  if (var13.spriteSpecular.Wn()) {
                     var3++;
                  }
               }
            }
         }

         if (var1 || var2) {
            TextureUtil.bindTexture(this.getGlTextureId());
         }
      }

      int var10 = cak.Iy().entityRenderer.frameCount;
      if (var10 != this.frameCountAnimations) {
         this.countAnimationsActive = var3;
         this.frameCountAnimations = var10;
      }

      if (cop.aIt()) {
         cop.aJK();
      }
   }

   public TextureAtlasSprite registerSprite(ResourceLocation var1) {
      if (var1 == null) {
         throw new IllegalArgumentException("Location cannot be null!");
      }

      TextureAtlasSprite var2 = this.mapRegisteredSprites.get(var1.toString());
      if (var2 == null) {
         var2 = TextureAtlasSprite.makeAtlasSprite(var1);
         this.mapRegisteredSprites.put(var1.toString(), var2);
         var2.a(this.counterIndexInMap);
         if (cak.axm()) {
            this.a(var1, var2);
         }
      }

      return var2;
   }

   @Override
   public void tick() {
      this.Wx();
   }

   public void setMipmapLevels(int var1) {
      this.mipmapLevels = var1;
   }

   public TextureAtlasSprite getMissingSprite() {
      return this.missingImage;
   }

   public TextureAtlasSprite getTextureExtry(String var1) {
      return this.mapRegisteredSprites.get(var1);
   }

   public boolean setTextureEntry(String var1, TextureAtlasSprite var2) {
      if (!this.mapRegisteredSprites.containsKey(var1)) {
         this.mapRegisteredSprites.put(var1, var2);
         var2.a(this.counterIndexInMap);
         return true;
      } else {
         return false;
      }
   }

   public boolean g(TextureAtlasSprite var1) {
      return this.setTextureEntry(var1.getIconName(), var1);
   }

   public String Wz() {
      return this.basePath;
   }

   public int WA() {
      return this.mipmapLevels;
   }

   private boolean p(ResourceLocation var1) {
      String var2 = var1.getResourcePath();
      return this.dv(var2);
   }

   private boolean dv(String var1) {
      String var2 = var1.toLowerCase();
      return var2.startsWith("mcpatcher/") || var2.startsWith("optifine/");
   }

   public TextureAtlasSprite dw(String var1) {
      ResourceLocation var2 = new ResourceLocation(var1);
      return this.mapRegisteredSprites.get(var2.toString());
   }

   public TextureAtlasSprite q(ResourceLocation var1) {
      return this.mapRegisteredSprites.get(var1.toString());
   }

   private boolean h(TextureAtlasSprite var1) {
      return var1 == czy.buo || var1 == czy.bup
         ? cak.awh()
         : (
            var1 == czy.buq || var1 == czy.bur
               ? cak.awk()
               : (var1 == czy.but || var1 == czy.buu ? cak.awm() : (var1 == czy.bus ? cak.awj() : var1 == czy.buy || var1 == czy.bux || cak.axb()))
         );
   }

   public int WB() {
      return this.counterIndexInMap.aOU();
   }

   private int a(Map var1, IResourceManager var2) {
      int var3 = this.a(var1, var2, 20);
      if (var3 < 16) {
         var3 = 16;
      }

      var3 = MathHelper.roundUpToPowerOfTwo(var3);
      if (var3 > 16) {
         cak.fP("Sprite size: " + var3);
      }

      int var4 = MathHelper.calculateLogBaseTwo(var3);
      if (var4 < 4) {
         var4 = 4;
      }

      return var4;
   }

   private int a(Map<Object, Object> var1, IResourceManager var2, int var3) {
      HashMap var4 = new HashMap();

      for (Entry var6 : var1.entrySet()) {
         TextureAtlasSprite var7 = (TextureAtlasSprite)var6.getValue();
         ResourceLocation var8 = new ResourceLocation(var7.getIconName());
         ResourceLocation var9 = this.n(var8);
         if (!var7.hasCustomLoader(var2, var8)) {
            try {
               IResource var10 = var2.getResource(var9);
               if (var10 != null) {
                  InputStream var11 = var10.getInputStream();
                  if (var11 != null) {
                     Dimension var12 = czy.d(var11, "png");
                     var11.close();
                     if (var12 != null) {
                        int var13 = var12.width;
                        int var14 = MathHelper.roundUpToPowerOfTwo(var13);
                        if (!var4.containsKey(var14)) {
                           var4.put(var14, 1);
                        } else {
                           int var15 = (Integer)var4.get(var14);
                           var4.put(var14, var15 + 1);
                        }
                     }
                  }
               }
            } catch (Exception var16) {
            }
         }
      }

      int var17 = 0;
      Set var18 = var4.keySet();
      TreeSet var19 = new TreeSet(var18);

      for (int var24 : var19) {
         int var20 = (Integer)var4.get(var24);
         var17 += var20;
      }

      int var23 = 16;
      int var25 = 0;
      int var21 = var17 * var3 / 100;

      for (Object var27 : var19) {
         int var28 = (Integer)var27;
         int var29 = (Integer)var4.get(var28);
         var25 += var29;
         if (var28 > var23) {
            var23 = var28;
         }

         if (var25 > var21) {
            return var23;
         }
      }

      return var23;
   }

   private int WC() {
      int var1 = 1 << this.mipmapLevels;
      if (var1 < 8) {
         var1 = 8;
      }

      return var1;
   }

   private int[] dR(int var1) {
      BufferedImage var2 = new BufferedImage(16, 16, 2);
      var2.setRGB(0, 0, 16, 16, TextureUtil.apN, 0, 16);
      BufferedImage var3 = czy.a(var2, var1);
      int[] var4 = new int[var1 * var1];
      var3.getRGB(0, 0, var1, var1, var4, 0, var1);
      return var4;
   }

   public boolean WD() {
      int var1 = GlStateManager.Se();
      int var2 = this.getGlTextureId();
      return var1 == var2;
   }

   private void aE(int var1, int var2) {
      this.iconGridCountX = -1;
      this.iconGridCountY = -1;
      this.iconGrid = null;
      if (this.iconGridSize > 0) {
         this.iconGridCountX = var1 / this.iconGridSize;
         this.iconGridCountY = var2 / this.iconGridSize;
         this.iconGrid = new TextureAtlasSprite[this.iconGridCountX * this.iconGridCountY];
         this.iconGridSizeU = 1.0 / this.iconGridCountX;
         this.iconGridSizeV = 1.0 / this.iconGridCountY;

         for (TextureAtlasSprite var4 : this.mapUploadedSprites.values()) {
            double var5 = 0.5 / var1;
            double var7 = 0.5 / var2;
            double var9 = Math.min(var4.getMinU(), var4.getMaxU()) + var5;
            double var11 = Math.min(var4.getMinV(), var4.getMaxV()) + var7;
            double var13 = Math.max(var4.getMinU(), var4.getMaxU()) - var5;
            double var15 = Math.max(var4.getMinV(), var4.getMaxV()) - var7;
            int var17 = (int)(var9 / this.iconGridSizeU);
            int var18 = (int)(var11 / this.iconGridSizeV);
            int var19 = (int)(var13 / this.iconGridSizeU);
            int var20 = (int)(var15 / this.iconGridSizeV);

            for (int var21 = var17; var21 <= var19; var21++) {
               if (var21 >= 0 && var21 < this.iconGridCountX) {
                  for (int var22 = var18; var22 <= var20; var22++) {
                     if (var22 >= 0 && var22 < this.iconGridCountX) {
                        int var23 = var22 * this.iconGridCountX + var21;
                        this.iconGrid[var23] = var4;
                     } else {
                        cak.fN("Invalid grid V: " + var22 + ", icon: " + var4.getIconName());
                     }
                  }
               } else {
                  cak.fN("Invalid grid U: " + var21 + ", icon: " + var4.getIconName());
               }
            }
         }
      }
   }

   public TextureAtlasSprite g(double var1, double var3) {
      if (this.iconGrid == null) {
         return null;
      }

      int var5 = (int)(var1 / this.iconGridSizeU);
      int var6 = (int)(var3 / this.iconGridSizeV);
      int var7 = var6 * this.iconGridCountX + var5;
      return var7 >= 0 && var7 <= this.iconGrid.length ? this.iconGrid[var7] : null;
   }

   private void a(ResourceLocation var1, TextureAtlasSprite var2) {
      String var3 = cnz.aJm();
      if (var3 != null && !var1.getResourcePath().endsWith(var3)) {
         ResourceLocation var4 = new ResourceLocation(var1.getResourceDomain(), var1.getResourcePath() + var3);
         ResourceLocation var5 = this.n(var4);
         if (cak.G(var5)) {
            TextureAtlasSprite var6 = this.registerSprite(var4);
            var6.isEmissive = true;
            var2.spriteEmissive = var6;
         }
      }
   }

   public int WE() {
      return this.listAnimatedSprites.size();
   }

   public int WF() {
      return this.countAnimationsActive;
   }
}
