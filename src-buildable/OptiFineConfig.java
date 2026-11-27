import java.awt.Dimension;
import java.awt.image.BufferedImage;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Array;
import java.net.URI;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.StringTokenizer;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.imageio.ImageIO;
import net.minecraft.client.LoadingScreenRenderer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GLAllocation;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.RenderGlobal;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.resources.DefaultResourcePack;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.resources.IResource;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.client.resources.IResourcePack;
import net.minecraft.client.resources.ResourcePackRepository;
import net.minecraft.client.resources.model.ModelManager;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.FrameTimer;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.b;
import org.lwjgl.f;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL30;
import org.lwjgl.opengl.g;
import org.lwjgl.opengl.i;
import org.lwjgl.opengl.p;

public class OptiFineConfig {
   public static final String OF_NAME = "OptiFine";
   public static final String MC_VERSION = "1.8.9";
   public static final String OF_EDITION = "HD_U";
   public static final String OF_RELEASE = "M5";
   public static final String VERSION = "OptiFine_1.8.9_HD_U_M5";
   private static String build = null;
   private static String newRelease = null;
   private static boolean notify64BitJava = false;
   public static String openGlVersion = null;
   public static String openGlRenderer = null;
   public static String openGlVendor = null;
   public static String[] openGlExtensions = null;
   public static GlVersion glVersion = null;
   public static GlVersion glslVersion = null;
   public static int minecraftVersionInt = -1;
   public static boolean fancyFogAvailable = false;
   public static boolean occlusionAvailable = false;
   private static GameSettings gameSettings = null;
   private static final Minecraft minecraft = Minecraft.getMinecraft();
   private static boolean initialized = false;
   private static Thread minecraftThread = null;
   private static i desktopDisplayMode = null;
   private static i[] displayModes = null;
   private static int antialiasingLevel = 0;
   private static int availableProcessors = 0;
   public static boolean zoomMode = false;
   public static boolean zoomSmoothCamera = false;
   private static int texturePackClouds = 0;
   public static boolean waterOpacityChanged = false;
   private static boolean fullscreenModeChecked = false;
   private static boolean desktopModeChecked = false;
   private static DefaultResourcePack defaultResourcePackLazy = null;
   public static final Float DEF_ALPHA_FUNC_LEVEL = 0.1F;
   private static final Logger LOGGER = LogManager.getLogger();
   public static final boolean logDetail = System.getProperty("log.detail", "false").equals("true");
   private static String mcDebugLast = null;
   private static int fpsMinLast = 0;
   public static float renderPartialTicks;

   public static String getVersion() {
      return "OptiFine_1.8.9_HD_U_M5";
   }

   public static String avw() {
      StringBuilder stringBuilder = new StringBuilder(32);
      if (isDynamicLights()) {
         stringBuilder.append("DL: ");
         stringBuilder.append(DynamicLights.getCount());
         stringBuilder.append(", ");
      }

      stringBuilder.append("OptiFine_1.8.9_HD_U_M5");
      String text = Shaders.getShaderPackName();
      if (text != null) {
         stringBuilder.append(", ");
         stringBuilder.append(text);
      }

      return stringBuilder.toString();
   }

   public static void initGameSettings(GameSettings gameSettings2) {
      if (gameSettings == null) {
         gameSettings = gameSettings2;
         desktopDisplayMode = g.awX();
         axt();
      }
   }

   public static void avx() {
      avy();
      checkDisplayMode();
      minecraftThread = Thread.currentThread();
      updateThreadPriorities();
      Shaders.startup(Minecraft.getMinecraft());
   }

   public static void avy() {
      if (!initialized && g.isCreated()) {
         initialized = true;
         avz();
         startVersionCheckThread();
      }
   }

   private static void avz() {
      log("");
      log(getVersion());
      log("Build: " + getBuild());
      log("OS: " + System.getProperty("os.name") + " (" + System.getProperty("os.arch") + ") version " + System.getProperty("os.version"));
      log("Java: " + System.getProperty("java.version") + ", " + System.getProperty("java.vendor"));
      log("VM: " + System.getProperty("java.vm.name") + " (" + System.getProperty("java.vm.info") + "), " + System.getProperty("java.vm.vendor"));
      log("LWJGL: " + f.IK());
      openGlVersion = GL11.glGetString(7938);
      openGlRenderer = GL11.glGetString(7937);
      openGlVendor = GL11.glGetString(7936);
      log("OpenGL: " + openGlRenderer + ", version " + openGlVersion + ", " + openGlVendor);
      log("OpenGL Version: " + getOpenGlVersionString());
      if (!p.aTf().OpenGL12) {
         log("OpenGL Mipmap levels: Not available (GL12.GL_TEXTURE_MAX_LEVEL)");
      }

      fancyFogAvailable = p.aTf().GL_NV_fog_distance;
      if (!fancyFogAvailable) {
         log("OpenGL Fancy fog: Not available (GL_NV_fog_distance)");
      }

      occlusionAvailable = p.aTf().GL_ARB_occlusion_query;
      if (!occlusionAvailable) {
         log("OpenGL Occlussion culling: Not available (GL_ARB_occlusion_query)");
      }
   }

   public static String getBuild() {
      if (build == null) {
         try {
            InputStream inputStream = OptiFineConfig.class.getResourceAsStream("/buildof.txt");
            if (inputStream == null) {
               return null;
            }

            build = readLines(inputStream)[0];
         } catch (Exception exception) {
            warn(exception.getClass().getName() + ": " + exception.getMessage());
            build = "";
         }
      }

      return build;
   }

   public static boolean isFancyFogAvailable() {
      return fancyFogAvailable;
   }

   public static boolean isOcclusionAvailable() {
      return occlusionAvailable;
   }

   public static int getMinecraftVersionInt() {
      if (minecraftVersionInt < 0) {
         String[] textArray = z("1.8.9", ".");
         int value = 0;
         if (textArray.length > 0) {
            value += 10000 * parseInt(textArray[0], 0);
         }

         if (textArray.length > 1) {
            value += 100 * parseInt(textArray[1], 0);
         }

         if (textArray.length > 2) {
            value += parseInt(textArray[2], 0);
         }

         minecraftVersionInt = value;
      }

      return minecraftVersionInt;
   }

   public static String getOpenGlVersionString() {
      GlVersion glVersion2 = getGlVersion();
      return glVersion2.getMajor() + "." + glVersion2.getMinor() + "." + glVersion2.getRelease();
   }

   private static GlVersion getGlVersionLwjgl() {
      return p.aTf().OpenGL44
         ? new GlVersion(4, 4)
         : (
            p.aTf().OpenGL43
               ? new GlVersion(4, 3)
               : (
                  p.aTf().OpenGL42
                     ? new GlVersion(4, 2)
                     : (
                        p.aTf().OpenGL41
                           ? new GlVersion(4, 1)
                           : (
                              p.aTf().OpenGL40
                                 ? new GlVersion(4, 0)
                                 : (
                                    p.aTf().OpenGL33
                                       ? new GlVersion(3, 3)
                                       : (
                                          p.aTf().OpenGL32
                                             ? new GlVersion(3, 2)
                                             : (
                                                p.aTf().OpenGL31
                                                   ? new GlVersion(3, 1)
                                                   : (
                                                      p.aTf().OpenGL30
                                                         ? new GlVersion(3, 0)
                                                         : (
                                                            p.aTf().OpenGL21
                                                               ? new GlVersion(2, 1)
                                                               : (
                                                                  p.aTf().OpenGL20
                                                                     ? new GlVersion(2, 0)
                                                                     : (
                                                                        p.aTf().OpenGL15
                                                                           ? new GlVersion(1, 5)
                                                                           : (
                                                                              p.aTf().OpenGL14
                                                                                 ? new GlVersion(1, 4)
                                                                                 : (
                                                                                    p.aTf().OpenGL13
                                                                                       ? new GlVersion(1, 3)
                                                                                       : (
                                                                                          p.aTf().OpenGL12
                                                                                             ? new GlVersion(1, 2)
                                                                                             : (p.aTf().OpenGL11 ? new GlVersion(1, 1) : new GlVersion(1, 0))
                                                                                       )
                                                                                 )
                                                                           )
                                                                     )
                                                               )
                                                         )
                                                   )
                                             )
                                       )
                                 )
                           )
                     )
               )
         );
   }

   public static GlVersion getGlVersion() {
      if (glVersion == null) {
         String text = GL11.glGetString(7938);
         glVersion = parseGlVersion(text, (GlVersion)null);
         if (glVersion == null) {
            glVersion = getGlVersionLwjgl();
         }

         if (glVersion == null) {
            glVersion = new GlVersion(1, 0);
         }
      }

      return glVersion;
   }

   public static GlVersion getGlslVersion() {
      if (glslVersion == null) {
         String text = GL11.glGetString(35724);
         glslVersion = parseGlVersion(text, (GlVersion)null);
         if (glslVersion == null) {
            glslVersion = new GlVersion(1, 10);
         }
      }

      return glslVersion;
   }

   public static GlVersion parseGlVersion(String text, GlVersion glVersion2) {
      try {
         if (text == null) {
            return glVersion2;
         }

         Pattern pattern = Pattern.compile("([0-9]+)\\.([0-9]+)(\\.([0-9]+))?(.+)?");
         Matcher matcher = pattern.matcher(text);
         if (!matcher.matches()) {
            return glVersion2;
         }

         int value = Integer.parseInt(matcher.group(1));
         int value2 = Integer.parseInt(matcher.group(2));
         int value3 = matcher.group(4) != null ? Integer.parseInt(matcher.group(4)) : 0;
         String text2 = matcher.group(5);
         return new GlVersion(value, value2, value3, text2);
      } catch (Exception exception) {
         exception.printStackTrace();
         return glVersion2;
      }
   }

   public static String[] getOpenGlExtensions() {
      if (openGlExtensions == null) {
         openGlExtensions = detectOpenGlExtensions();
      }

      return openGlExtensions;
   }

   private static String[] detectOpenGlExtensions() {
      try {
         GlVersion glVersion2 = getGlVersion();
         if (glVersion2.getMajor() >= 3) {
            int value = GL11.glGetInteger(33309);
            if (value > 0) {
               String[] textArray = new String[value];

               for (int value2 = 0; value2 < value; value2++) {
                  textArray[value2] = GL30.glGetStringi(7939, value2);
               }

               return textArray;
            }
         }
      } catch (Exception exception) {
         exception.printStackTrace();
      }

      try {
         String text = GL11.glGetString(7939);
         return text.split(" ");
      } catch (Exception exception2) {
         exception2.printStackTrace();
         return new String[0];
      }
   }

   public static void updateThreadPriorities() {
      axt();
      byte byteValue = 8;
      if (axu()) {
         if (axv()) {
            minecraftThread.setPriority(10);
            setThreadPriority("Server thread", 1);
         } else {
            minecraftThread.setPriority(5);
            setThreadPriority("Server thread", 5);
         }
      } else {
         minecraftThread.setPriority(10);
         setThreadPriority("Server thread", 5);
      }
   }

   private static void setThreadPriority(String text, int value) {
      try {
         ThreadGroup threadGroup = Thread.currentThread().getThreadGroup();
         if (threadGroup == null) {
            return;
         }

         int value2 = (threadGroup.activeCount() + 10) * 2;
         Thread[] threadArray = new Thread[value2];
         threadGroup.enumerate(threadArray, false);

         for (Thread thread : threadArray) {
            if (thread != null && thread.getName().startsWith(text)) {
               thread.setPriority(value);
            }
         }
      } catch (Throwable throwable) {
         warn(throwable.getClass().getName() + ": " + throwable.getMessage());
      }
   }

   public static boolean isMinecraftThread() {
      return Thread.currentThread() == minecraftThread;
   }

   private static void startVersionCheckThread() {
      VersionCheckThread versionCheckThread = new VersionCheckThread();
      versionCheckThread.start();
   }

   public static boolean isMipmaps() {
      return gameSettings.mipmapLevels > 0;
   }

   public static int getMipmapLevels() {
      return gameSettings.mipmapLevels;
   }

   public static int getMipmapType() {
      switch (gameSettings.ofMipmapType) {
         case 2:
            if (isMultiTexture()) {
               return 9985;
            }

            return 9986;
         case 3:
            if (isMultiTexture()) {
               return 9987;
            }

            return 9986;
         default:
            return 9986;
      }
   }

   public static boolean isUseAlphaFunc() {
      float floatValue = getAlphaFuncLevel();
      return floatValue > DEF_ALPHA_FUNC_LEVEL + 1.0E-5F;
   }

   public static float getAlphaFuncLevel() {
      return DEF_ALPHA_FUNC_LEVEL;
   }

   public static boolean isFogFancy() {
      return isFancyFogAvailable() && gameSettings.ofFogType == 2;
   }

   public static boolean isFogFast() {
      return gameSettings.ofFogType == 1;
   }

   public static boolean isFogOff() {
      return gameSettings.ofFogType == 3;
   }

   public static boolean isFogOn() {
      return gameSettings.ofFogType != 3;
   }

   public static float getFogStart() {
      return gameSettings.ofFogStart;
   }

   public static void detail(String text) {
      if (logDetail) {
         LOGGER.info("[OptiFine] " + text);
      }
   }

   public static void dbg(String text) {
      LOGGER.info("[OptiFine] " + text);
   }

   public static void warn(String text) {
      LOGGER.warn("[OptiFine] " + text);
   }

   public static void error(String text) {
      LOGGER.error("[OptiFine] " + text);
   }

   public static void log(String text) {
      dbg(text);
   }

   public static int getUpdatesPerFrame() {
      return gameSettings.ofChunkUpdates;
   }

   public static boolean isDynamicUpdates() {
      return gameSettings.ofChunkUpdatesDynamic;
   }

   public static boolean isRainFancy() {
      return gameSettings.ofRain == 0 ? gameSettings.fancyGraphics : gameSettings.ofRain == 2;
   }

   public static boolean isRainOff() {
      return gameSettings.ofRain == 3;
   }

   public static boolean awa() {
      return gameSettings.ofClouds != 0
         ? gameSettings.ofClouds == 2
         : (axp() && !Shaders.shaderPackClouds.isDefault() ? Shaders.shaderPackClouds.isFancy() : (texturePackClouds != 0 ? texturePackClouds == 2 : gameSettings.fancyGraphics));
   }

   public static boolean awb() {
      return gameSettings.ofClouds != 0 ? gameSettings.ofClouds == 3 : (axp() && !Shaders.shaderPackClouds.isDefault() ? Shaders.shaderPackClouds.isOff() : texturePackClouds == 3);
   }

   public static void awc() {
      texturePackClouds = 0;
      IResourceManager iResourceManager = getResourceManager();
      if (iResourceManager != null) {
         try {
            InputStream inputStream = iResourceManager.getResource(new ResourceLocation("mcpatcher/color.properties")).getInputStream();
            if (inputStream == null) {
               return;
            }

            PropertiesOrdered propertiesOrdered = new PropertiesOrdered();
            propertiesOrdered.load(inputStream);
            inputStream.close();
            String text = propertiesOrdered.getProperty("clouds");
            if (text == null) {
               return;
            }

            dbg("Texture pack clouds: " + text);
            text = text.toLowerCase();
            if (text.equals("fast")) {
               texturePackClouds = 1;
            }

            if (text.equals("fancy")) {
               texturePackClouds = 2;
            }

            if (text.equals("off")) {
               texturePackClouds = 3;
            }
         } catch (Exception exception) {
         }
      }
   }

   public static ModelManager getModelManager() {
      return minecraft.getRenderItem().modelManager;
   }

   public static boolean awd() {
      return gameSettings.ofTrees == 0 ? gameSettings.fancyGraphics : gameSettings.ofTrees != 1;
   }

   public static boolean awe() {
      return gameSettings.ofTrees == 4;
   }

   public static boolean awf() {
      return gameSettings.ofTrees == 0 ? !gameSettings.fancyGraphics : gameSettings.ofTrees == 4;
   }

   public static boolean awg() {
      return gameSettings.ofDroppedItems == 0 ? gameSettings.fancyGraphics : gameSettings.ofDroppedItems == 2;
   }

   public static int limit(int value, int value2, int value3) {
      return value < value2 ? value2 : Math.min(value, value3);
   }

   public static float limit(float floatValue, float floatValue2, float floatValue3) {
      return floatValue < floatValue2 ? floatValue2 : Math.min(floatValue, floatValue3);
   }

   public static double limit(double doubleValue, double doubleValue2, double doubleValue3) {
      return doubleValue < doubleValue2 ? doubleValue2 : Math.min(doubleValue, doubleValue3);
   }

   public static float limitTo1(float floatValue) {
      return floatValue < 0.0F ? 0.0F : Math.min(floatValue, 1.0F);
   }

   public static boolean awh() {
      return gameSettings.ofAnimatedWater != 2;
   }

   public static boolean awi() {
      return gameSettings.ofAnimatedWater == 1;
   }

   public static boolean awj() {
      return gameSettings.ofAnimatedPortal;
   }

   public static boolean awk() {
      return gameSettings.ofAnimatedLava != 2;
   }

   public static boolean awl() {
      return gameSettings.ofAnimatedLava == 1;
   }

   public static boolean awm() {
      return gameSettings.ofAnimatedFire;
   }

   public static boolean awn() {
      return gameSettings.ofAnimatedRedstone;
   }

   public static boolean awo() {
      return gameSettings.ofAnimatedExplosion;
   }

   public static boolean awp() {
      return gameSettings.ofAnimatedFlame;
   }

   public static boolean awq() {
      return gameSettings.ofAnimatedSmoke;
   }

   public static boolean awr() {
      return gameSettings.ofVoidParticles;
   }

   public static boolean aws() {
      return gameSettings.ofWaterParticles;
   }

   public static boolean awt() {
      return gameSettings.ofRainSplash;
   }

   public static boolean awu() {
      return gameSettings.ofPortalParticles;
   }

   public static boolean awv() {
      return gameSettings.ofPotionParticles;
   }

   public static boolean aww() {
      return gameSettings.ofFireworkParticles;
   }

   public static float awx() {
      return axp() && Shaders.bnu >= 0.0F ? Shaders.bnu : gameSettings.ofAoLevel;
   }

   public static String listToString(List list) {
      return joinList(list, ", ");
   }

   public static String joinList(List list, String text) {
      if (list == null) {
         return "";
      }

      StringBuilder stringBuilder = new StringBuilder(list.size() * 5);

      for (int value = 0; value < list.size(); value++) {
         Object object = list.get(value);
         if (value > 0) {
            stringBuilder.append(text);
         }

         stringBuilder.append(object);
      }

      return stringBuilder.toString();
   }

   public static String arrayToString(Object[] objectArray) {
      return arrayToString(objectArray, ", ");
   }

   public static String arrayToString(Object[] objectArray, String text) {
      if (objectArray == null) {
         return "";
      }

      StringBuilder stringBuilder = new StringBuilder(objectArray.length * 5);

      for (int value = 0; value < objectArray.length; value++) {
         Object object = objectArray[value];
         if (value > 0) {
            stringBuilder.append(text);
         }

         stringBuilder.append(object);
      }

      return stringBuilder.toString();
   }

   public static String arrayToString(int[] valueArray) {
      return arrayToString(valueArray, ", ");
   }

   public static String arrayToString(int[] valueArray, String text) {
      if (valueArray == null) {
         return "";
      }

      StringBuilder stringBuilder = new StringBuilder(valueArray.length * 5);

      for (int value = 0; value < valueArray.length; value++) {
         int value2 = valueArray[value];
         if (value > 0) {
            stringBuilder.append(text);
         }

         stringBuilder.append(value2);
      }

      return stringBuilder.toString();
   }

   public static String arrayToString(float[] floatValueArray) {
      return arrayToString(floatValueArray, ", ");
   }

   public static String arrayToString(float[] floatValueArray, String text) {
      if (floatValueArray == null) {
         return "";
      }

      StringBuilder stringBuilder = new StringBuilder(floatValueArray.length * 5);

      for (int value = 0; value < floatValueArray.length; value++) {
         float floatValue = floatValueArray[value];
         if (value > 0) {
            stringBuilder.append(text);
         }

         stringBuilder.append(floatValue);
      }

      return stringBuilder.toString();
   }

   public static Minecraft getMinecraft() {
      return minecraft;
   }

   public static TextureManager getTextureManager() {
      return minecraft.getTextureManager();
   }

   public static IResourceManager getResourceManager() {
      return minecraft.getResourceManager();
   }

   public static InputStream getResourceStream(ResourceLocation location) throws IOException {
      return getResourceStream(minecraft.getResourceManager(), location);
   }

   public static InputStream getResourceStream(IResourceManager iResourceManager, ResourceLocation location) throws IOException {
      IResource iResource = iResourceManager.getResource(location);
      return iResource == null ? null : iResource.getInputStream();
   }

   public static IResource getResource(ResourceLocation location) throws IOException {
      return minecraft.getResourceManager().getResource(location);
   }

   public static boolean hasResource(ResourceLocation location) {
      if (location == null) {
         return false;
      }

      IResourcePack iResourcePack = getDefiningResourcePack(location);
      return iResourcePack != null;
   }

   public static boolean hasResource(IResourceManager iResourceManager, ResourceLocation location) {
      try {
         IResource iResource = iResourceManager.getResource(location);
         return iResource != null;
      } catch (IOException iOException) {
         return false;
      }
   }

   public static IResourcePack[] awy() {
      ResourcePackRepository resourcePackRepository = minecraft.getResourcePackRepository();
      List list = resourcePackRepository.getRepositoryEntries();
      ArrayList list2 = new ArrayList();

      for (ResourcePackRepository.Entry entry : (Iterable<ResourcePackRepository.Entry>)list) {
         list2.add(entry.getResourcePack());
      }

      if (resourcePackRepository.getResourcePackInstance() != null) {
         list2.add(resourcePackRepository.getResourcePackInstance());
      }

      return (IResourcePack[])list2.toArray(new IResourcePack[0]);
   }

   public static String awz() {
      if (minecraft.getResourcePackRepository() == null) {
         return "";
      }

      IResourcePack[] iResourcePackArray = awy();
      if (iResourcePackArray.length == 0) {
         return getDefaultResourcePack().getPackName();
      }

      String[] textArray = new String[iResourcePackArray.length];

      for (int value = 0; value < iResourcePackArray.length; value++) {
         textArray[value] = iResourcePackArray[value].getPackName();
      }

      return arrayToString(textArray);
   }

   public static DefaultResourcePack getDefaultResourcePack() {
      if (defaultResourcePackLazy == null) {
         Minecraft mc = Minecraft.getMinecraft();
         defaultResourcePackLazy = mc.mcDefaultResourcePack;
         if (defaultResourcePackLazy == null) {
            ResourcePackRepository resourcePackRepository = mc.getResourcePackRepository();
            if (resourcePackRepository != null) {
               defaultResourcePackLazy = (DefaultResourcePack)resourcePackRepository.rprDefaultResourcePack;
            }
         }
      }

      return defaultResourcePackLazy;
   }

   public static boolean isFromDefaultResourcePack(ResourceLocation location) {
      IResourcePack iResourcePack = getDefiningResourcePack(location);
      return iResourcePack == getDefaultResourcePack();
   }

   public static IResourcePack getDefiningResourcePack(ResourceLocation location) {
      ResourcePackRepository resourcePackRepository = minecraft.getResourcePackRepository();
      IResourcePack iResourcePack = resourcePackRepository.getResourcePackInstance();
      if (iResourcePack != null && iResourcePack.resourceExists(location)) {
         return iResourcePack;
      }

      List list = resourcePackRepository.repositoryEntries;

      for (int value = list.size() - 1; value >= 0; value--) {
         ResourcePackRepository.Entry entry = (ResourcePackRepository.Entry)list.get(value);
         IResourcePack iResourcePack2 = entry.getResourcePack();
         if (iResourcePack2.resourceExists(location)) {
            return iResourcePack2;
         }
      }

      return getDefaultResourcePack().resourceExists(location) ? getDefaultResourcePack() : null;
   }

   public static RenderGlobal getRenderGlobal() {
      return minecraft.renderGlobal;
   }

   public static boolean isBetterGrass() {
      return gameSettings.ofBetterGrass != 3;
   }

   public static boolean isBetterGrassFancy() {
      return gameSettings.ofBetterGrass == 2;
   }

   public static boolean isWeatherEnabled() {
      return gameSettings.ofWeather;
   }

   public static boolean isSkyEnabled() {
      return gameSettings.ofSky;
   }

   public static boolean isSunMoonEnabled() {
      return gameSettings.ofSunMoon;
   }

   public static boolean isSunTexture() {
      return isSunMoonEnabled() && (!axp() || Shaders.isSun());
   }

   public static boolean isMoonTexture() {
      return isSunMoonEnabled() && (!axp() || Shaders.isMoon());
   }

   public static boolean isVignetteEnabled() {
      return (!axp() || Shaders.isVignette()) && (gameSettings.ofVignette == 0 ? gameSettings.fancyGraphics : gameSettings.ofVignette == 2);
   }

   public static boolean isStarsEnabled() {
      return gameSettings.ofStars;
   }

   public static void sleep(long longValue) {
      try {
         Thread.sleep(longValue);
      } catch (InterruptedException interruptedException) {
         interruptedException.printStackTrace();
      }
   }

   public static boolean isTimeDayOnly() {
      return gameSettings.ofTime == 1;
   }

   public static boolean isTimeDefault() {
      return gameSettings.ofTime == 0;
   }

   public static boolean isTimeNightOnly() {
      return gameSettings.ofTime == 2;
   }

   public static boolean isClearWater() {
      return gameSettings.ofClearWater;
   }

   public static int getAnisotropicFilterLevel() {
      return gameSettings.ofAfLevel;
   }

   public static boolean isAnisotropicFiltering() {
      return getAnisotropicFilterLevel() > 1;
   }

   public static int getAntialiasingLevel() {
      return antialiasingLevel;
   }

   public static boolean isAntialiasing() {
      return getAntialiasingLevel() > 0;
   }

   public static boolean isAntialiasingConfigured() {
      return axq().ofAaLevel > 0;
   }

   public static boolean isMultiTexture() {
      return getAnisotropicFilterLevel() > 1 || getAntialiasingLevel() > 0;
   }

   public static boolean between(int value, int value2, int value3) {
      return value >= value2 && value <= value3;
   }

   public static boolean between(float floatValue, float floatValue2, float floatValue3) {
      return floatValue >= floatValue2 && floatValue <= floatValue3;
   }

   public static boolean isDrippingWaterLava() {
      return gameSettings.ofDrippingWaterLava;
   }

   public static boolean isBetterSnow() {
      return gameSettings.ofBetterSnow;
   }

   public static Dimension getFullscreenDimension() {
      if (desktopDisplayMode == null) {
         return null;
      }

      if (gameSettings == null) {
         return new Dimension(desktopDisplayMode.Ef(), desktopDisplayMode.Ee());
      }

      String text = gameSettings.ofFullscreenMode;
      if (text.equals("Default")) {
         return new Dimension(desktopDisplayMode.Ef(), desktopDisplayMode.Ee());
      }

      String[] textArray = z(text, " x");
      return textArray.length < 2 ? new Dimension(desktopDisplayMode.Ef(), desktopDisplayMode.Ee()) : new Dimension(parseInt(textArray[0], -1), parseInt(textArray[1], -1));
   }

   public static int parseInt(String text, int value) {
      try {
         if (text == null) {
            return value;
         }

         text = text.trim();
         return Integer.parseInt(text);
      } catch (NumberFormatException numberFormatException) {
         return value;
      }
   }

   public static float parseFloat(String text, float floatValue) {
      try {
         if (text == null) {
            return floatValue;
         }

         text = text.trim();
         return Float.parseFloat(text);
      } catch (NumberFormatException numberFormatException) {
         return floatValue;
      }
   }

   public static boolean parseBoolean(String text, boolean flag) {
      try {
         if (text == null) {
            return flag;
         }

         text = text.trim();
         return Boolean.parseBoolean(text);
      } catch (NumberFormatException numberFormatException) {
         return flag;
      }
   }

   public static Boolean parseBooleanObject(String text, Boolean booleanValue) {
      try {
         if (text == null) {
            return booleanValue;
         }

         text = text.trim().toLowerCase();
         return text.equals("true") ? Boolean.TRUE : (text.equals("false") ? Boolean.FALSE : booleanValue);
      } catch (NumberFormatException numberFormatException) {
         return booleanValue;
      }
   }

   public static String[] z(String text, String text2) {
      StringTokenizer stringTokenizer = new StringTokenizer(text, text2);
      ArrayList list = new ArrayList();

      while (stringTokenizer.hasMoreTokens()) {
         String text3 = stringTokenizer.nextToken();
         list.add(text3);
      }

      return (String[])list.toArray(new String[0]);
   }

   public static i getDesktopDisplayMode() {
      return desktopDisplayMode;
   }

   public static i[] getDisplayModes() {
      if (displayModes == null) {
         try {
            i[] iArray = g.aSC();
            Set set = getDisplayModeDimensions(iArray);
            ArrayList list = new ArrayList();

            for (Dimension dimension : (Iterable<Dimension>)set) {
               i[] iArray2 = getDisplayModes(iArray, dimension);
               i i = findDisplayMode(iArray2, desktopDisplayMode);
               if (i != null) {
                  list.add(i);
               }
            }

            i[] iArray3 = (i[])list.toArray(new i[0]);
            Arrays.sort(iArray3, new DisplayModeComparator());
            return iArray3;
         } catch (Exception exception) {
            exception.printStackTrace();
            displayModes = new i[]{desktopDisplayMode};
         }
      }

      return displayModes;
   }

   public static i getLargestDisplayMode() {
      i[] iArray = getDisplayModes();
      if (iArray != null && iArray.length >= 1) {
         i i = iArray[iArray.length - 1];
         return desktopDisplayMode.Ef() > i.Ef() ? desktopDisplayMode : (desktopDisplayMode.Ef() == i.Ef() && desktopDisplayMode.Ee() > i.Ee() ? desktopDisplayMode : i);
      } else {
         return desktopDisplayMode;
      }
   }

   private static Set<Dimension> getDisplayModeDimensions(i[] iArray) {
      HashSet set = new HashSet();

      for (i i : iArray) {
         Dimension dimension = new Dimension(i.Ef(), i.Ee());
         set.add(dimension);
      }

      return set;
   }

   private static i[] getDisplayModes(i[] iArray, Dimension dimension) {
      ArrayList list = new ArrayList();

      for (i i : iArray) {
         if (i.Ef() == dimension.getWidth() && i.Ee() == dimension.getHeight()) {
            list.add(i);
         }
      }

      return (i[])list.toArray(new i[0]);
   }

   private static i findDisplayMode(i[] iArray, i i) {
      if (i != null) {
         for (i i2 : iArray) {
            if (i2.aSZ() == i.aSZ() && i2.aTa() == i.aTa()) {
               return i2;
            }
         }
      }

      if (iArray.length == 0) {
         return null;
      }

      Arrays.sort(iArray, new DisplayModeComparator());
      return iArray[iArray.length - 1];
   }

   public static String[] axa() {
      i[] iArray = getDisplayModes();
      String[] textArray = new String[iArray.length];

      for (int value = 0; value < iArray.length; value++) {
         i i = iArray[value];
         String text = i.Ef() + "x" + i.Ee();
         textArray[value] = text;
      }

      return textArray;
   }

   public static i getDisplayMode(Dimension dimension) throws b {
      i[] iArray = getDisplayModes();

      for (i i : iArray) {
         if (i.Ef() == dimension.width && i.Ee() == dimension.height) {
            return i;
         }
      }

      return desktopDisplayMode;
   }

   public static boolean axb() {
      return gameSettings.ofAnimatedTerrain;
   }

   public static boolean axc() {
      return gameSettings.ofAnimatedTextures;
   }

   public static boolean axd() {
      return gameSettings.ofSwampColors;
   }

   public static boolean axe() {
      return gameSettings.ofRandomEntities;
   }

   public static void checkGlError(String text) {
      int value = GlStateManager.glGetError();
      if (value != 0 && GlErrors.isEnabled(value)) {
         String text2 = getGlErrorString(value);
         String text3 = String.format("OpenGL error: %s (%s), at: %s", value, text2, text);
         error(text3);
         if (isShowGlErrors() && TimedEvent.isActive("ShowGlError", 10000L)) {
            String text4 = I18n.format("of.message.openglError", value, text2);
            minecraft.ingameGUI.getChatGUI().printChatMessage(new ChatComponentText(text4));
         }
      }
   }

   public static boolean axf() {
      return gameSettings.ofSmoothBiomes;
   }

   public static boolean axg() {
      return gameSettings.ofCustomColors;
   }

   public static boolean axh() {
      return gameSettings.ofCustomSky;
   }

   public static boolean axi() {
      return gameSettings.ofCustomFonts;
   }

   public static boolean axj() {
      return gameSettings.ofShowCapes;
   }

   public static boolean axk() {
      return gameSettings.ofConnectedTextures != 3;
   }

   public static boolean axl() {
      return gameSettings.ofNaturalTextures;
   }

   public static boolean axm() {
      return gameSettings.ofEmissiveTextures;
   }

   public static boolean axn() {
      return gameSettings.ofConnectedTextures == 2;
   }

   public static boolean axo() {
      return gameSettings.ofTranslucentBlocks == 0 ? gameSettings.fancyGraphics : gameSettings.ofTranslucentBlocks == 2;
   }

   public static boolean axp() {
      return Shaders.bmy;
   }

   public static String[] readLines(File file) throws IOException {
      FileInputStream fileInputStream = new FileInputStream(file);
      return readLines(fileInputStream);
   }

   public static String[] readLines(InputStream inputStream) throws IOException {
      ArrayList list = new ArrayList();
      InputStreamReader inputStreamReader = new InputStreamReader(inputStream, StandardCharsets.US_ASCII);
      BufferedReader bufferedReader = new BufferedReader(inputStreamReader);

      while (true) {
         String text = bufferedReader.readLine();
         if (text == null) {
            return (String[])list.toArray(new String[0]);
         }

         list.add(text);
      }
   }

   public static String readFile(File file) throws IOException {
      FileInputStream fileInputStream = new FileInputStream(file);
      return readTextFromStream(fileInputStream, "ASCII");
   }

   public static String readInputStream(InputStream inputStream) throws IOException {
      return readTextFromStream(inputStream, "ASCII");
   }

   public static String readTextFromStream(InputStream inputStream, String text) throws IOException {
      InputStreamReader inputStreamReader = new InputStreamReader(inputStream, text);
      BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
      StringBuilder stringBuilder = new StringBuilder();

      while (true) {
         String text2 = bufferedReader.readLine();
         if (text2 == null) {
            return stringBuilder.toString();
         }

         stringBuilder.append(text2);
         stringBuilder.append("\n");
      }
   }

   public static byte[] readAll(InputStream inputStream) throws IOException {
      ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
      byte[] byteValueArray = new byte[1024];

      while (true) {
         int value = inputStream.read(byteValueArray);
         if (value < 0) {
            inputStream.close();
            return byteArrayOutputStream.toByteArray();
         }

         byteArrayOutputStream.write(byteValueArray, 0, value);
      }
   }

   public static GameSettings axq() {
      return gameSettings;
   }

   public static String axr() {
      return newRelease;
   }

   public static void setNewRelease(String text) {
      newRelease = text;
   }

   public static int compareRelease(String text, String text2) {
      String[] textArray = splitRelease(text);
      String[] textArray2 = splitRelease(text2);
      String text3 = textArray[0];
      String text4 = textArray2[0];
      if (!text3.equals(text4)) {
         return text3.compareTo(text4);
      }

      int value = parseInt(textArray[1], -1);
      int value2 = parseInt(textArray2[1], -1);
      if (value != value2) {
         return value - value2;
      }

      String text5 = textArray[2];
      String text6 = textArray2[2];
      if (!text5.equals(text6)) {
         if (text5.isEmpty()) {
            return 1;
         }

         if (text6.isEmpty()) {
            return -1;
         }
      }

      return text5.compareTo(text6);
   }

   private static String[] splitRelease(String text) {
      if (text != null && text.length() > 0) {
         Pattern pattern = Pattern.compile("([A-Z])([0-9]+)(.*)");
         Matcher matcher = pattern.matcher(text);
         if (!matcher.matches()) {
            return new String[]{"", "", ""};
         }

         String text2 = normalize(matcher.group(1));
         String text3 = normalize(matcher.group(2));
         String text4 = normalize(matcher.group(3));
         return new String[]{text2, text3, text4};
      } else {
         return new String[]{"", "", ""};
      }
   }

   public static int intHash(int value) {
      value = value ^ 61 ^ value >> 16;
      value += value << 3;
      value ^= value >> 4;
      value *= 668265261;
      return value ^ value >> 15;
   }

   public static int getRandom(BlockPos pos, int value) {
      int value2 = intHash(value + 37);
      value2 = intHash(value2 + pos.getX());
      value2 = intHash(value2 + pos.getZ());
      return intHash(value2 + pos.getY());
   }

   public static int axs() {
      return availableProcessors;
   }

   public static void axt() {
      availableProcessors = Runtime.getRuntime().availableProcessors();
   }

   public static boolean axu() {
      return axs() <= 1;
   }

   public static boolean axv() {
      return gameSettings.ofSmoothWorld;
   }

   public static boolean axw() {
      return gameSettings.ofLazyChunkLoading;
   }

   public static boolean axx() {
      return gameSettings.ofDynamicFov;
   }

   public static boolean axy() {
      return gameSettings.ofAlternateBlocks;
   }

   public static int axz() {
      return gameSettings == null ? 10 : gameSettings.renderDistanceChunks;
   }

   public static boolean equals(Object object, Object object2) {
      return Objects.equals(object, object2);
   }

   public static boolean equalsOne(Object object, Object[] objectArray) {
      if (objectArray != null) {
         for (Object object2 : objectArray) {
            if (equals(object, object2)) {
               return true;
            }
         }
      }

      return false;
   }

   public static boolean equalsOne(int value, int[] valueArray) {
      for (int value2 : valueArray) {
         if (value2 == value) {
            return true;
         }
      }

      return false;
   }

   public static boolean isSameOne(Object object, Object[] objectArray) {
      if (objectArray != null) {
         for (Object object2 : objectArray) {
            if (object == object2) {
               return true;
            }
         }
      }

      return false;
   }

   public static String normalize(String text) {
      return text == null ? "" : text;
   }

   private static ByteBuffer readIconImage(InputStream inputStream) throws IOException {
      BufferedImage bufferedImage = ImageIO.read(inputStream);
      int[] valueArray = bufferedImage.getRGB(0, 0, bufferedImage.getWidth(), bufferedImage.getHeight(), null, 0, bufferedImage.getWidth());
      ByteBuffer byteBuffer = ByteBuffer.allocate(4 * valueArray.length);

      for (int value : valueArray) {
         byteBuffer.putInt(value << 8 | value >> 24 & 0xFF);
      }

      byteBuffer.flip();
      return byteBuffer;
   }

   public static void checkDisplayMode() {
      try {
         if (minecraft.isFullScreen()) {
            if (fullscreenModeChecked) {
               return;
            }

            fullscreenModeChecked = true;
            desktopModeChecked = false;
            i i = g.aSB();
            Dimension dimension = getFullscreenDimension();
            if (dimension == null) {
               return;
            }

            if (i.Ef() == dimension.width && i.Ee() == dimension.height) {
               return;
            }

            i i2 = getDisplayMode(dimension);
            if (i2 == null) {
               return;
            }

            g.a(i2);
            minecraft.displayWidth = g.aSB().Ef();
            minecraft.displayHeight = g.aSB().Ee();
            if (minecraft.displayWidth <= 0) {
               minecraft.displayWidth = 1;
            }

            if (minecraft.displayHeight <= 0) {
               minecraft.displayHeight = 1;
            }

            if (minecraft.currentScreen != null) {
               ScaledResolution scaledResolution = new ScaledResolution(minecraft);
               int value = scaledResolution.getScaledWidth();
               int value2 = scaledResolution.getScaledHeight();
               minecraft.currentScreen.setWorldAndResolution(minecraft, value, value2);
            }

            updateFramebufferSize();
            g.eH(true);
            minecraft.gameSettings.YQ();
            GlStateManager.enableTexture2D();
         } else {
            if (desktopModeChecked) {
               return;
            }

            desktopModeChecked = true;
            fullscreenModeChecked = false;
            minecraft.gameSettings.YQ();
            g.jy();
            GlStateManager.enableTexture2D();
            g.eG(false);
            g.eG(true);
         }
      } catch (Exception exception) {
         exception.printStackTrace();
         gameSettings.ofFullscreenMode = "Default";
         gameSettings.YN();
      }
   }

   public static void updateFramebufferSize() {
      minecraft.getFramebuffer().createBindFramebuffer(minecraft.displayWidth, minecraft.displayHeight);
      if (minecraft.entityRenderer != null) {
         minecraft.entityRenderer.updateShaderGroupSize(minecraft.displayWidth, minecraft.displayHeight);
      }

      minecraft.loadingScreen = new LoadingScreenRenderer(minecraft);
   }

   public static Object[] addObjectToArray(Object[] objectArray, Object object) {
      if (objectArray == null) {
         throw new NullPointerException("The given array is NULL");
      }

      int value = objectArray.length;
      int value2 = value + 1;
      Object[] objectArray2 = (Object[])Array.newInstance(objectArray.getClass().getComponentType(), value2);
      System.arraycopy(objectArray, 0, objectArray2, 0, value);
      objectArray2[value] = object;
      return objectArray2;
   }

   public static Object[] addObjectToArray(Object[] objectArray, Object object, int value) {
      ArrayList list = new ArrayList<>(Arrays.asList(objectArray));
      list.add(value, object);
      Object[] objectArray2 = (Object[])Array.newInstance(objectArray.getClass().getComponentType(), list.size());
      return list.toArray(objectArray2);
   }

   public static Object[] addObjectsToArray(Object[] objectArray, Object[] objectArray2) {
      if (objectArray == null) {
         throw new NullPointerException("The given array is NULL");
      }

      if (objectArray2.length == 0) {
         return objectArray;
      }

      int value = objectArray.length;
      int value2 = value + objectArray2.length;
      Object[] objectArray3 = (Object[])Array.newInstance(objectArray.getClass().getComponentType(), value2);
      System.arraycopy(objectArray, 0, objectArray3, 0, value);
      System.arraycopy(objectArray2, 0, objectArray3, value, objectArray2.length);
      return objectArray3;
   }

   public static Object[] removeObjectFromArray(Object[] objectArray, Object object) {
      ArrayList list = new ArrayList<>(Arrays.asList(objectArray));
      list.remove(object);
      return collectionToArray(list, objectArray.getClass().getComponentType());
   }

   public static Object[] collectionToArray(Collection collection, Class clazz) {
      if (collection == null) {
         return null;
      }

      if (clazz == null) {
         return null;
      }

      if (clazz.isPrimitive()) {
         throw new IllegalArgumentException("Can not make arrays with primitive elements (int, double), element class: " + clazz);
      }

      Object[] objectArray = (Object[])Array.newInstance(clazz, collection.size());
      return collection.toArray(objectArray);
   }

   public static boolean isCustomItems() {
      return gameSettings.ofCustomItems;
   }

   public static void drawFps() {
      int value = Minecraft.IC();
      String text = getUpdates(minecraft.debug);
      int value2 = minecraft.renderGlobal.SW();
      int value3 = minecraft.renderGlobal.SX();
      int value4 = minecraft.renderGlobal.SY();
      String text2 = value + "/" + getFpsMin() + " fps, C: " + value2 + ", E: " + value3 + "+" + value4 + ", U: " + text;
      minecraft.fontRendererObj.b(text2, 2.0F, 2.0F, -2039584);
   }

   public static int getFpsMin() {
      if (minecraft.debug != mcDebugLast) {
         mcDebugLast = minecraft.debug;
         FrameTimer frameTimer = minecraft.getFrameTimer();
         long[] longValueArray = frameTimer.getFrames();
         int value = frameTimer.getIndex();
         int value2 = frameTimer.getLastIndex();
         if (value != value2) {
            int value3 = Minecraft.IC();
            if (value3 <= 0) {
               value3 = 1;
            }

            long longValue = (long)(1.0 / value3 * 1.0E9);
            long longValue2 = 0L;

            for (int value4 = MathHelper.normalizeAngle(value - 1, longValueArray.length);
               value4 != value2 && longValue2 < 1.0E9;
               value4 = MathHelper.normalizeAngle(value4 - 1, longValueArray.length)
            ) {
               long longValue3 = longValueArray[value4];
               if (longValue3 > longValue) {
                  longValue = longValue3;
               }

               longValue2 += longValue3;
            }

            double doubleValue = longValue / 1.0E9;
            fpsMinLast = (int)(1.0 / doubleValue);
         }
      }

      return fpsMinLast;
   }

   private static String getUpdates(String text) {
      int value = text.indexOf(40);
      if (value < 0) {
         return "";
      }

      int value2 = text.indexOf(32, value);
      return value2 < 0 ? "" : text.substring(value + 1, value2);
   }

   public static int getBitsOs() {
      String text = System.getenv("ProgramFiles(X86)");
      return text != null ? 64 : 32;
   }

   public static int getBitsJre() {
      String[] textArray = new String[]{"sun.arch.data.model", "com.ibm.vm.bitmode", "os.arch"};

      for (String text : textArray) {
         String text2 = System.getProperty(text);
         if (text2 != null && text2.contains("64")) {
            return 64;
         }
      }

      return 32;
   }

   public static boolean isNotify64BitJava() {
      return notify64BitJava;
   }

   public static void setNotify64BitJava(boolean flag) {
      notify64BitJava = flag;
   }

   public static boolean isConnectedModels() {
      return false;
   }

   public static void showGuiMessage(String text, String text2) {
      GuiMessage guiMessage = new GuiMessage(minecraft.currentScreen, text, text2);
      minecraft.displayGuiScreen(guiMessage);
   }

   public static int[] addIntToArray(int[] valueArray, int value) {
      return addIntsToArray(valueArray, new int[]{value});
   }

   public static int[] addIntsToArray(int[] valueArray, int[] valueArray2) {
      if (valueArray != null && valueArray2 != null) {
         int value = valueArray.length;
         int value2 = value + valueArray2.length;
         int[] valueArray3 = new int[value2];
         System.arraycopy(valueArray, 0, valueArray3, 0, value);
         System.arraycopy(valueArray2, 0, valueArray3, value, valueArray2.length);
         return valueArray3;
      } else {
         throw new NullPointerException("The given array is NULL");
      }
   }

   public static DynamicTexture fixMojangLogo(DynamicTexture dynamicTexture) {
      try {
         ResourceLocation location = new ResourceLocation("textures/gui/title/mojang.png");
         InputStream inputStream = getResourceStream(location);
         if (inputStream == null) {
            return dynamicTexture;
         }

         BufferedImage bufferedImage = ImageIO.read(inputStream);
         return bufferedImage == null ? dynamicTexture : new DynamicTexture(bufferedImage);
      } catch (Exception exception) {
         warn(exception.getClass().getName() + ": " + exception.getMessage());
         return dynamicTexture;
      }
   }

   public static void writeFile(File file, String text) throws IOException {
      FileOutputStream fileOutputStream = new FileOutputStream(file);
      byte[] byteValueArray = text.getBytes(StandardCharsets.US_ASCII);
      fileOutputStream.write(byteValueArray);
      fileOutputStream.close();
   }

   public static TextureMap getTextureMap() {
      return getMinecraft().getTextureMapBlocks();
   }

   public static boolean isDynamicLights() {
      return gameSettings.ofDynamicLights != 3;
   }

   public static boolean isDynamicLightsFast() {
      return gameSettings.ofDynamicLights == 1;
   }

   public static boolean isDynamicHandLight() {
      return isDynamicLights() && (!axp() || Shaders.isDynamicHandLight());
   }

   public static boolean isCustomEntityModels() {
      return gameSettings.ofCustomEntityModels;
   }

   public static boolean isCustomGuis() {
      return gameSettings.ofCustomGuis;
   }

   public static int getScreenshotSize() {
      return gameSettings.ofScreenshotSize;
   }

   public static int[] toPrimitive(Integer[] integerValueArray) {
      if (integerValueArray == null) {
         return null;
      }

      if (integerValueArray.length == 0) {
         return new int[0];
      }

      int[] valueArray = new int[integerValueArray.length];

      for (int value = 0; value < valueArray.length; value++) {
         valueArray[value] = integerValueArray[value];
      }

      return valueArray;
   }

   public static boolean isRenderRegions() {
      return gameSettings.ofRenderRegions;
   }

   public static boolean isVbo() {
      return OpenGlHelper.useVbo();
   }

   public static boolean isSmoothFps() {
      return gameSettings.ofSmoothFps;
   }

   public static boolean openWebLink(URI uRI) {
      if (BrowserUtils.openUrl(uRI.toString())) {
         return true;
      }

      warn("Error opening link: " + uRI);
      return false;
   }

   public static boolean isShowGlErrors() {
      return gameSettings.ofShowGlErrors;
   }

   public static String arrayToString(boolean[] flagArray, String text) {
      if (flagArray == null) {
         return "";
      }

      StringBuilder stringBuilder = new StringBuilder(flagArray.length * 5);

      for (int value = 0; value < flagArray.length; value++) {
         boolean flag = flagArray[value];
         if (value > 0) {
            stringBuilder.append(text);
         }

         stringBuilder.append(flag);
      }

      return stringBuilder.toString();
   }

   public static boolean isIntegratedServerRunning() {
      return minecraft.getIntegratedServer() != null && minecraft.isIntegratedServerRunning();
   }

   public static IntBuffer createDirectIntBuffer(int value) {
      return GLAllocation.createDirectByteBuffer(value << 2).asIntBuffer();
   }

   public static String getGlErrorString(int value) {
      switch (value) {
         case 0:
            return "No error";
         case 1280:
            return "Invalid enum";
         case 1281:
            return "Invalid value";
         case 1282:
            return "Invalid operation";
         case 1283:
            return "Stack overflow";
         case 1284:
            return "Stack underflow";
         case 1285:
            return "Out of memory";
         case 1286:
            return "Invalid framebuffer operation";
         default:
            return "Unknown";
      }
   }

   public static boolean isTrue(Boolean booleanValue) {
      return booleanValue != null && booleanValue;
   }

   public static boolean isQuadsToTriangles() {
      return axp() && !Shaders.canRenderQuads();
   }

   public static void checkNull(Object object, String text) throws NullPointerException {
      if (object == null) {
         throw new NullPointerException(text);
      }
   }
}
