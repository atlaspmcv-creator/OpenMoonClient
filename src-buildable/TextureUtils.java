import java.awt.Dimension;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.IntBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.imageio.ImageIO;
import javax.imageio.ImageReader;
import javax.imageio.stream.ImageInputStream;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GLAllocation;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.layers.LayerMooshroomMushroom;
import net.minecraft.client.renderer.texture.ITextureObject;
import net.minecraft.client.renderer.texture.ITickableTextureObject;
import net.minecraft.client.renderer.texture.SimpleTexture;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.resources.IReloadableResourceManager;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.client.resources.IResourceManagerReloadListener;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.p;

public class TextureUtils {
   public static final String texGrassTop = "grass_top";
   public static final String texStone = "stone";
   public static final String texDirt = "dirt";
   public static final String texCoarseDirt = "coarse_dirt";
   public static final String texGrassSide = "grass_side";
   public static final String texStoneslabSide = "stone_slab_side";
   public static final String texStoneslabTop = "stone_slab_top";
   public static final String bta = "bedrock";
   public static final String btb = "sand";
   public static final String btc = "gravel";
   public static final String btd = "log_oak";
   public static final String bte = "log_big_oak";
   public static final String btf = "log_acacia";
   public static final String btg = "log_spruce";
   public static final String bth = "log_birch";
   public static final String bti = "log_jungle";
   public static final String btj = "log_oak_top";
   public static final String btk = "log_big_oak_top";
   public static final String btl = "log_acacia_top";
   public static final String btm = "log_spruce_top";
   public static final String btn = "log_birch_top";
   public static final String bto = "log_jungle_top";
   public static final String btp = "leaves_oak";
   public static final String btq = "leaves_big_oak";
   public static final String btr = "leaves_acacia";
   public static final String bts = "leaves_birch";
   public static final String btt = "leaves_spruce";
   public static final String btu = "leaves_jungle";
   public static final String btv = "gold_ore";
   public static final String btw = "iron_ore";
   public static final String btx = "coal_ore";
   public static final String bty = "obsidian";
   public static final String btz = "grass_side_overlay";
   public static final String texSnow = "snow";
   public static final String texGrassSideSnowed = "grass_side_snowed";
   public static final String texMyceliumSide = "mycelium_side";
   public static final String texMyceliumTop = "mycelium_top";
   public static final String texDiamondOre = "diamond_ore";
   public static final String texRedstoneOre = "redstone_ore";
   public static final String texLapisOre = "lapis_ore";
   public static final String texCactusSide = "cactus_side";
   public static final String texClay = "clay";
   public static final String texFarmlandWet = "farmland_wet";
   public static final String texFarmlandDry = "farmland_dry";
   public static final String texNetherrack = "netherrack";
   public static final String texSoulSand = "soul_sand";
   public static final String texGlowstone = "glowstone";
   public static final String texLeavesSpruce = "leaves_spruce";
   public static final String texLeavesSpruceOpaque = "leaves_spruce_opaque";
   public static final String texEndStone = "end_stone";
   public static final String texSandstoneTop = "sandstone_top";
   public static final String texSandstoneBottom = "sandstone_bottom";
   public static final String texRedstoneLampOff = "redstone_lamp_off";
   public static final String texRedstoneLampOn = "redstone_lamp_on";
   public static final String texWaterStill = "water_still";
   public static final String texWaterFlow = "water_flow";
   public static final String texLavaStill = "lava_still";
   public static final String texLavaFlow = "lava_flow";
   public static final String texFireLayer0 = "fire_layer_0";
   public static final String bua = "fire_layer_1";
   public static final String bub = "portal";
   public static final String buc = "glass";
   public static final String bud = "glass_pane_top";
   public static final String bue = "compass";
   public static final String bug = "clock";
   public static TextureAtlasSprite buh;
   public static TextureAtlasSprite bui;
   public static TextureAtlasSprite buj;
   public static TextureAtlasSprite buk;
   public static TextureAtlasSprite bul;
   public static TextureAtlasSprite bum;
   public static TextureAtlasSprite bun;
   public static TextureAtlasSprite buo;
   public static TextureAtlasSprite bup;
   public static TextureAtlasSprite buq;
   public static TextureAtlasSprite bur;
   public static TextureAtlasSprite bus;
   public static TextureAtlasSprite but;
   public static TextureAtlasSprite buu;
   public static TextureAtlasSprite buv;
   public static TextureAtlasSprite buw;
   public static TextureAtlasSprite bux;
   public static TextureAtlasSprite buy;
   public static final String buz = "minecraft:blocks/";
   public static final String SPRITE_PREFIX_ITEMS = "minecraft:items/";
   private static final IntBuffer staticBuffer = GLAllocation.createDirectIntBuffer(256);

   public static void update() {
      TextureMap textureMap = getTextureMapBlocks();
      if (textureMap != null) {
         String text = "minecraft:blocks/";
         buh = textureMap.dw(text + "grass_top");
         bui = textureMap.dw(text + "grass_side");
         buj = textureMap.dw(text + "grass_side_overlay");
         buk = textureMap.dw(text + "snow");
         bul = textureMap.dw(text + "grass_side_snowed");
         bum = textureMap.dw(text + "mycelium_side");
         bun = textureMap.dw(text + "mycelium_top");
         buo = textureMap.dw(text + "water_still");
         bup = textureMap.dw(text + "water_flow");
         buq = textureMap.dw(text + "lava_still");
         bur = textureMap.dw(text + "lava_flow");
         but = textureMap.dw(text + "fire_layer_0");
         buu = textureMap.dw(text + "fire_layer_1");
         bus = textureMap.dw(text + "portal");
         buv = textureMap.dw(text + "glass");
         buw = textureMap.dw(text + "glass_pane_top");
         String text2 = "minecraft:items/";
         bux = textureMap.dw(text2 + "compass");
         buy = textureMap.dw(text2 + "clock");
      }
   }

   public static BufferedImage fixTextureDimensions(String text, BufferedImage bufferedImage) {
      if (text.startsWith("/mob/zombie") || text.startsWith("/mob/pigzombie")) {
         int value = bufferedImage.getWidth();
         int value2 = bufferedImage.getHeight();
         if (value == value2 * 2) {
            BufferedImage bufferedImage2 = new BufferedImage(value, value2 * 2, 2);
            Graphics2D graphics2D = bufferedImage2.createGraphics();
            graphics2D.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
            graphics2D.drawImage(bufferedImage, 0, 0, value, value2, null);
            return bufferedImage2;
         }
      }

      return bufferedImage;
   }

   public static int ceilPowerOfTwo(int value) {
      byte byteValue = 1;

      while (byteValue < value) {
         byteValue *= 2;
      }

      return byteValue;
   }

   public static int getPowerOfTwo(int value) {
      byte byteValue = 1;

      int value2;
      for (value2 = 0; byteValue < value; value2++) {
         byteValue *= 2;
      }

      return value2;
   }

   public static int twoToPower(int value) {
      byte byteValue = 1;

      for (int value2 = 0; value2 < value; value2++) {
         byteValue *= 2;
      }

      return byteValue;
   }

   public static ITextureObject getTexture(ResourceLocation location) {
      ITextureObject iTextureObject = OptiFineConfig.getTextureManager().getTexture(location);
      if (iTextureObject != null) {
         return iTextureObject;
      }

      if (!OptiFineConfig.hasResource(location)) {
         return null;
      }

      SimpleTexture simpleTexture = new SimpleTexture(location);
      OptiFineConfig.getTextureManager().loadTexture(location, simpleTexture);
      return simpleTexture;
   }

   public static void resourcesReloaded(IResourceManager iResourceManager) {
      if (getTextureMapBlocks() != null) {
         OptiFineConfig.dbg("*** Reloading custom textures ***");
         CustomSky.reset();
         TextureAnimations.reset();
         update();
         NaturalTextures.update();
         BetterGrass.update();
         BetterSnow.update();
         TextureAnimations.update();
         CustomColors.update();
         CustomSky.update();
         RandomEntities.update();
         CustomItems.updateModels();
         CustomEntityModels.update();
         Shaders.resourcesReloaded();
         Lang.resourcesReloaded();
         OptiFineConfig.awc();
         SmartLeaves.updateLeavesModels();
         CustomPanorama.update();
         CustomGuis.update();
         LayerMooshroomMushroom.jy();
         CustomLoadingScreens.update();
         CustomBlockLayers.update();
         OptiFineConfig.getTextureManager().tick();
      }
   }

   public static TextureMap getTextureMapBlocks() {
      return Minecraft.getMinecraft().getTextureMapBlocks();
   }

   public static void registerResourceListener() {
      if (OptiFineConfig.getResourceManager() instanceof IReloadableResourceManager iReloadableResourceManager) {
         IResourceManagerReloadListener iResourceManagerReloadListener = TextureUtils::resourcesReloaded;
         iReloadableResourceManager.registerReloadListener(iResourceManagerReloadListener);
      }

      ITickableTextureObject iTickableTextureObject = new ITickableTextureObject() {
         public void tick() {
            TextureAnimations.updateAnimations();
         }

         public void loadTexture(IResourceManager iResourceManager) throws IOException {
         }

         public int getGlTextureId() {
            return 0;
         }

         public void setBlurMipmap(boolean flag, boolean flag2) {
         }

         public void restoreLastBlurMipmap() {
         }

         @Override
         public MultiTexID VL() {
            return null;
         }
      };
      ResourceLocation location = new ResourceLocation("optifine/TickableTextures");
      OptiFineConfig.getTextureManager().loadTickableTexture(location, iTickableTextureObject);
   }

   public static ResourceLocation fixResourceLocation(ResourceLocation location, String text) {
      if (location.getResourceDomain().equals("minecraft")) {
         String text2 = location.getResourcePath();
         String text3 = fixResourcePath(text2, text);
         if (text3 != text2) {
            location = new ResourceLocation(location.getResourceDomain(), text3);
         }
      }

      return location;
   }

   public static String fixResourcePath(String text, String text2) {
      String text3 = "assets/minecraft/";
      if (text.startsWith(text3)) {
         return text.substring(text3.length());
      }

      if (text.startsWith("./")) {
         text = text.substring(2);
         if (!text2.endsWith("/")) {
            text2 = text2 + "/";
         }

         return text2 + text;
      } else {
         if (text.startsWith("/~")) {
            text = text.substring(1);
         }

         String text4 = "mcpatcher/";
         if (text.startsWith("~/")) {
            text = text.substring(2);
            return text4 + text;
         } else {
            return text.startsWith("/") ? text4 + text.substring(1) : text;
         }
      }
   }

   public static String getBasePath(String text) {
      int value = text.lastIndexOf(47);
      return value < 0 ? "" : text.substring(0, value);
   }

   public static void applyAnisotropicLevel() {
      if (p.aTf().GL_EXT_texture_filter_anisotropic) {
         float floatValue = GL11.glGetFloat(34047);
         float floatValue2 = OptiFineConfig.getAnisotropicFilterLevel();
         floatValue2 = Math.min(floatValue2, floatValue);
         GL11.glTexParameterf(3553, 34046, floatValue2);
      }
   }

   public static void bindTexture(int value) {
      GlStateManager.bindTexture(value);
   }

   public static boolean isPowerOfTwo(int value) {
      int value2 = MathHelper.roundUpToPowerOfTwo(value);
      return value2 == value;
   }

   public static BufferedImage scaleImage(BufferedImage bufferedImage, int value) {
      int value2 = bufferedImage.getWidth();
      int value3 = bufferedImage.getHeight();
      int value4 = value3 * value / value2;
      BufferedImage bufferedImage2 = new BufferedImage(value, value4, 2);
      Graphics2D graphics2D = bufferedImage2.createGraphics();
      Object object = RenderingHints.VALUE_INTERPOLATION_NEAREST_NEIGHBOR;
      if (value < value2 || value % value2 != 0) {
         object = RenderingHints.VALUE_INTERPOLATION_BILINEAR;
      }

      graphics2D.setRenderingHint(RenderingHints.KEY_INTERPOLATION, object);
      graphics2D.drawImage(bufferedImage, 0, 0, value, value4, null);
      return bufferedImage2;
   }

   public static int scaleToGrid(int value, int value2) {
      if (value == value2) {
         return value;
      }

      int value3 = value / value2 * value2;

      while (value3 < value) {
         value3 += value2;
      }

      return value3;
   }

   public static int scaleToMin(int value, int value2) {
      if (value >= value2) {
         return value;
      }

      int value3 = value2 / value * value;

      while (value3 < value2) {
         value3 += value;
      }

      return value3;
   }

   public static Dimension getImageSize(InputStream inputStream, String text) {
      Iterator iterator = ImageIO.getImageReadersBySuffix(text);

      while (iterator.hasNext()) {
         ImageReader imageReader = (ImageReader)iterator.next();

         Dimension dimension;
         try {
            ImageInputStream imageInputStream = ImageIO.createImageInputStream(inputStream);
            imageReader.setInput(imageInputStream);
            int value = imageReader.getWidth(imageReader.getMinIndex());
            int value2 = imageReader.getHeight(imageReader.getMinIndex());
            dimension = new Dimension(value, value2);
         } catch (IOException iOException) {
            continue;
         } finally {
            imageReader.dispose();
         }

         return dimension;
      }

      return null;
   }

   public static void dbgMipmaps(TextureAtlasSprite textureAtlasSprite) {
      int[][] valueArray = textureAtlasSprite.getFrameTextureData(0);

      for (int value = 0; value < valueArray.length; value++) {
         int[] valueArray2 = valueArray[value];
         if (valueArray2 == null) {
            OptiFineConfig.dbg(value + ": " + valueArray2);
         } else {
            OptiFineConfig.dbg(value + ": " + valueArray2.length);
         }
      }
   }

   public static void saveGlTexture(String text, int value, int value2, int value3, int value4) {
      bindTexture(value);
      GL11.glPixelStorei(3333, 1);
      GL11.glPixelStorei(3317, 1);
      File file = new File(text);
      File file2 = file.getParentFile();
      if (file2 != null) {
         file2.mkdirs();
      }

      for (int value5 = 0; value5 < 16; value5++) {
         File file3 = new File(text + "_" + value5 + ".png");
         file3.delete();
      }

      for (int value6 = 0; value6 <= value2; value6++) {
         File file4 = new File(text + "_" + value6 + ".png");
         int value7 = value3 >> value6;
         int value8 = value4 >> value6;
         int value9 = value7 * value8;
         IntBuffer intBuffer = BufferUtils.createIntBuffer(value9);
         int[] valueArray = new int[value9];
         GL11.glGetTexImage(3553, value6, 32993, 33639, intBuffer);
         intBuffer.get(valueArray);
         BufferedImage bufferedImage = new BufferedImage(value7, value8, 2);
         bufferedImage.setRGB(0, 0, value7, value8, valueArray, 0, value7);

         try {
            ImageIO.write(bufferedImage, "png", file4);
            OptiFineConfig.dbg("Exported: " + file4);
         } catch (Exception exception) {
            OptiFineConfig.warn("Error writing: " + file4);
            OptiFineConfig.warn(exception.getClass().getName() + ": " + exception.getMessage());
         }
      }
   }

   public static void generateCustomMipmaps(TextureAtlasSprite textureAtlasSprite, int value) {
      int value2 = textureAtlasSprite.getIconWidth();
      int value3 = textureAtlasSprite.getIconHeight();
      if (textureAtlasSprite.getFrameCount() < 1) {
         ArrayList list = new ArrayList();
         int[][] valueArray = new int[value + 1][];
         int[] valueArray2 = new int[value2 * value3];
         valueArray[0] = valueArray2;
         list.add(valueArray);
         textureAtlasSprite.setFramesTextureData(list);
      }

      ArrayList list2 = new ArrayList();
      int value4 = textureAtlasSprite.getFrameCount();

      for (int value5 = 0; value5 < value4; value5++) {
         int[] valueArray3 = getFrameData(textureAtlasSprite, value5, 0);
         if (valueArray3 == null || valueArray3.length < 1) {
            valueArray3 = new int[value2 * value3];
         }

         if (valueArray3.length != value2 * value3) {
            int value6 = (int)Math.round(Math.sqrt(valueArray3.length));
            if (value6 * value6 != valueArray3.length) {
               valueArray3 = new int[1];
               value6 = 1;
            }

            BufferedImage bufferedImage = new BufferedImage(value6, value6, 2);
            bufferedImage.setRGB(0, 0, value6, value6, valueArray3, 0, value6);
            BufferedImage bufferedImage2 = scaleImage(bufferedImage, value2);
            int[] valueArray4 = new int[value2 * value3];
            bufferedImage2.getRGB(0, 0, value2, value3, valueArray4, 0, value2);
            valueArray3 = valueArray4;
         }

         int[][] valueArray5 = new int[value + 1][];
         valueArray5[0] = valueArray3;
         list2.add(valueArray5);
      }

      textureAtlasSprite.setFramesTextureData(list2);
      textureAtlasSprite.generateMipmaps(value);
   }

   public static int[] getFrameData(TextureAtlasSprite textureAtlasSprite, int value, int value2) {
      List list = textureAtlasSprite.Wq();
      if (list.size() <= value) {
         return null;
      }

      int[][] valueArray = (int[][])list.get(value);
      return valueArray != null && valueArray.length > value2 ? valueArray[value2] : null;
   }

   public static int getGLMaximumTextureSize() {
      for (int value = 65536; value > 0; value >>= 1) {
         GlStateManager.glTexImage2D(32868, 0, 6408, value, value, 0, 6408, 5121, null);
         int value2 = GL11.glGetError();
         int value3 = GlStateManager.glGetTexLevelParameteri(32868, 0, 4096);
         if (value3 != 0) {
            return value;
         }
      }

      return -1;
   }
}
