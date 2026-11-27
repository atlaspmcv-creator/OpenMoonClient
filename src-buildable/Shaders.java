import com.google.common.base.Charsets;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.ActiveRenderInfo;
import net.minecraft.client.renderer.EntityRenderer;
import net.minecraft.client.renderer.GLAllocation;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.texture.ITextureObject;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.resources.data.TextureMetadataSection;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.Potion;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.EnumWorldBlockLayer;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;
import org.apache.commons.io.IOUtils;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.ARBGeometryShader4;
import org.lwjgl.opengl.ARBShaderObjects;
import org.lwjgl.opengl.ARBVertexShader;
import org.lwjgl.opengl.EXTFramebufferObject;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL30;
import org.lwjgl.opengl.e;
import org.lwjgl.opengl.p;
import org.lwjgl.util.glu.c;
import org.lwjgl.util.vector.m;

public class Shaders {
   static Minecraft minecraft;
   static EntityRenderer entityRenderer;
   public static boolean isInitializedOnce = false;
   public static boolean isShaderPackInitialized = false;
   public static e capabilities;
   public static String glVersionString;
   public static String bha;
   public static String bhb;
   public static boolean bhc = false;
   public static int bhd = 0;
   private static int bhe = 0;
   private static int bhf = 0;
   public static int bhg = 0;
   public static int bhh = 0;
   public static boolean bhi = false;
   public static boolean bhj = false;
   public static boolean bhk = false;
   public static boolean bhl = false;
   public static boolean bhm = false;
   public static boolean bhn = false;
   public static boolean bho;
   private static boolean bhp;
   private static boolean bhq;
   private static boolean bhr;
   private static boolean bhs;
   private static boolean bht;
   public static boolean bhu = false;
   public static boolean bhv = false;
   public static boolean bhw = false;
   static float[] bhx = new float[4];
   static float[] bhy = new float[4];
   static float[] bhz = new float[4];
   static float[] upPosition = new float[4];
   static float[] shadowLightPositionVector = new float[4];
   static float[] upPosModelView = new float[]{0.0F, 100.0F, 0.0F, 0.0F};
   static float[] sunPosModelView = new float[]{0.0F, 100.0F, 0.0F, 0.0F};
   static float[] moonPosModelView = new float[]{0.0F, -100.0F, 0.0F, 0.0F};
   private static final float[] tempMat = new float[16];
   static float clearColorR;
   static float clearColorG;
   static float clearColorB;
   static float skyColorR;
   static float skyColorG;
   static float skyColorB;
   static long worldTime = 0L;
   static long lastWorldTime = 0L;
   static long diffWorldTime = 0L;
   static float celestialAngle = 0.0F;
   static float sunAngle = 0.0F;
   static float shadowAngle = 0.0F;
   static int moonPhase = 0;
   static long systemTime = 0L;
   static long lastSystemTime = 0L;
   static long diffSystemTime = 0L;
   static int frameCounter = 0;
   static float frameTime = 0.0F;
   static float frameTimeCounter = 0.0F;
   static int systemTimeInt32 = 0;
   static float rainStrength = 0.0F;
   static float wetness = 0.0F;
   public static float wetnessHalfLife = 600.0F;
   public static float drynessHalfLife = 200.0F;
   public static float bia = 10.0F;
   static boolean bib = false;
   static int bic = 0;
   static int bid = 0;
   static float bie = 0.0F;
   static float bif = 0.0F;
   static float big = 0.0F;
   static float bih = 0.0F;
   static float bii = 0.0F;
   static float bij = 1.0F;
   static boolean bik = false;
   static int bil = 1;
   static float bim = 0.0F;
   static float bin = 0.0F;
   static boolean bio = false;
   static boolean bip = true;
   public static int biq = 10;
   public static int bir = 11;
   public static int bis = 12;
   public static boolean bit = false;
   public static boolean biu = false;
   public static boolean biv = false;
   public static boolean biw = false;
   public static boolean bix = false;
   public static boolean biy = false;
   private static boolean biz = false;
   private static int progMaxVerticesOut = 3;
   private static boolean hasGeometryShaders = false;
   public static int atlasSizeX = 0;
   public static int atlasSizeY = 0;
   private static final ShaderUniforms shaderUniforms = new ShaderUniforms();
   public static ShaderUniform4f uniform_entityColor = shaderUniforms.make4f("entityColor");
   public static ShaderUniform1i uniform_entityId = shaderUniforms.make1i("entityId");
   public static ShaderUniform1i uniform_blockEntityId = shaderUniforms.make1i("blockEntityId");
   public static ShaderUniform1i uniform_texture = shaderUniforms.make1i("texture");
   public static ShaderUniform1i uniform_lightmap = shaderUniforms.make1i("lightmap");
   public static ShaderUniform1i uniform_normals = shaderUniforms.make1i("normals");
   public static ShaderUniform1i uniform_specular = shaderUniforms.make1i("specular");
   public static ShaderUniform1i uniform_shadow = shaderUniforms.make1i("shadow");
   public static ShaderUniform1i uniform_watershadow = shaderUniforms.make1i("watershadow");
   public static ShaderUniform1i uniform_shadowtex0 = shaderUniforms.make1i("shadowtex0");
   public static ShaderUniform1i uniform_shadowtex1 = shaderUniforms.make1i("shadowtex1");
   public static ShaderUniform1i uniform_depthtex0 = shaderUniforms.make1i("depthtex0");
   public static ShaderUniform1i uniform_depthtex1 = shaderUniforms.make1i("depthtex1");
   public static ShaderUniform1i uniform_shadowcolor = shaderUniforms.make1i("shadowcolor");
   public static ShaderUniform1i uniform_shadowcolor0 = shaderUniforms.make1i("shadowcolor0");
   public static ShaderUniform1i uniform_shadowcolor1 = shaderUniforms.make1i("shadowcolor1");
   public static ShaderUniform1i uniform_noisetex = shaderUniforms.make1i("noisetex");
   public static ShaderUniform1i uniform_gcolor = shaderUniforms.make1i("gcolor");
   public static ShaderUniform1i uniform_gdepth = shaderUniforms.make1i("gdepth");
   public static ShaderUniform1i uniform_gnormal = shaderUniforms.make1i("gnormal");
   public static ShaderUniform1i uniform_composite = shaderUniforms.make1i("composite");
   public static ShaderUniform1i bja = shaderUniforms.make1i("gaux1");
   public static ShaderUniform1i bjb = shaderUniforms.make1i("gaux2");
   public static ShaderUniform1i bjc = shaderUniforms.make1i("gaux3");
   public static ShaderUniform1i bjd = shaderUniforms.make1i("gaux4");
   public static ShaderUniform1i bje = shaderUniforms.make1i("colortex0");
   public static ShaderUniform1i bjf = shaderUniforms.make1i("colortex1");
   public static ShaderUniform1i bjg = shaderUniforms.make1i("colortex2");
   public static ShaderUniform1i bjh = shaderUniforms.make1i("colortex3");
   public static ShaderUniform1i bji = shaderUniforms.make1i("colortex4");
   public static ShaderUniform1i bjj = shaderUniforms.make1i("colortex5");
   public static ShaderUniform1i bjk = shaderUniforms.make1i("colortex6");
   public static ShaderUniform1i bjl = shaderUniforms.make1i("colortex7");
   public static ShaderUniform1i bjm = shaderUniforms.make1i("gdepthtex");
   public static ShaderUniform1i bjn = shaderUniforms.make1i("depthtex2");
   public static ShaderUniform1i bjo = shaderUniforms.make1i("tex");
   public static ShaderUniform1i bjp = shaderUniforms.make1i("heldItemId");
   public static ShaderUniform1i bjq = shaderUniforms.make1i("heldBlockLightValue");
   public static ShaderUniform1i bjr = shaderUniforms.make1i("heldItemId2");
   public static ShaderUniform1i bjs = shaderUniforms.make1i("heldBlockLightValue2");
   public static ShaderUniform1i bjt = shaderUniforms.make1i("fogMode");
   public static ShaderUniform1f bju = shaderUniforms.make1f("fogDensity");
   public static ShaderUniform3f bjv = shaderUniforms.make3f("fogColor");
   public static ShaderUniform3f bjw = shaderUniforms.make3f("skyColor");
   public static ShaderUniform1i bjx = shaderUniforms.make1i("worldTime");
   public static ShaderUniform1i bjy = shaderUniforms.make1i("worldDay");
   public static ShaderUniform1i bjz = shaderUniforms.make1i("moonPhase");
   public static ShaderUniform1i uniform_frameCounter = shaderUniforms.make1i("frameCounter");
   public static ShaderUniform1f uniform_frameTime = shaderUniforms.make1f("frameTime");
   public static ShaderUniform1f uniform_frameTimeCounter = shaderUniforms.make1f("frameTimeCounter");
   public static ShaderUniform1f uniform_sunAngle = shaderUniforms.make1f("sunAngle");
   public static ShaderUniform1f uniform_shadowAngle = shaderUniforms.make1f("shadowAngle");
   public static ShaderUniform1f uniform_rainStrength = shaderUniforms.make1f("rainStrength");
   public static ShaderUniform1f uniform_aspectRatio = shaderUniforms.make1f("aspectRatio");
   public static ShaderUniform1f uniform_viewWidth = shaderUniforms.make1f("viewWidth");
   public static ShaderUniform1f uniform_viewHeight = shaderUniforms.make1f("viewHeight");
   public static ShaderUniform1f uniform_near = shaderUniforms.make1f("near");
   public static ShaderUniform1f uniform_far = shaderUniforms.make1f("far");
   public static ShaderUniform3f uniform_sunPosition = shaderUniforms.make3f("sunPosition");
   public static ShaderUniform3f uniform_moonPosition = shaderUniforms.make3f("moonPosition");
   public static ShaderUniform3f uniform_shadowLightPosition = shaderUniforms.make3f("shadowLightPosition");
   public static ShaderUniform3f uniform_upPosition = shaderUniforms.make3f("upPosition");
   public static ShaderUniform3f uniform_previousCameraPosition = shaderUniforms.make3f("previousCameraPosition");
   public static ShaderUniform3f uniform_cameraPosition = shaderUniforms.make3f("cameraPosition");
   public static ShaderUniformM4 uniform_gbufferModelView = shaderUniforms.makeM4("gbufferModelView");
   public static ShaderUniformM4 uniform_gbufferModelViewInverse = shaderUniforms.makeM4("gbufferModelViewInverse");
   public static ShaderUniformM4 uniform_gbufferPreviousProjection = shaderUniforms.makeM4("gbufferPreviousProjection");
   public static ShaderUniformM4 uniform_gbufferProjection = shaderUniforms.makeM4("gbufferProjection");
   public static ShaderUniformM4 uniform_gbufferProjectionInverse = shaderUniforms.makeM4("gbufferProjectionInverse");
   public static ShaderUniformM4 uniform_gbufferPreviousModelView = shaderUniforms.makeM4("gbufferPreviousModelView");
   public static ShaderUniformM4 uniform_shadowProjection = shaderUniforms.makeM4("shadowProjection");
   public static ShaderUniformM4 uniform_shadowProjectionInverse = shaderUniforms.makeM4("shadowProjectionInverse");
   public static ShaderUniformM4 uniform_shadowModelView = shaderUniforms.makeM4("shadowModelView");
   public static ShaderUniformM4 bka = shaderUniforms.makeM4("shadowModelViewInverse");
   public static ShaderUniform1f bkb = shaderUniforms.make1f("wetness");
   public static ShaderUniform1f bkc = shaderUniforms.make1f("eyeAltitude");
   public static ShaderUniform2i bkd = shaderUniforms.make2i("eyeBrightness");
   public static ShaderUniform2i bke = shaderUniforms.make2i("eyeBrightnessSmooth");
   public static ShaderUniform2i bkf = shaderUniforms.make2i("terrainTextureSize");
   public static ShaderUniform1i bkg = shaderUniforms.make1i("terrainIconSize");
   public static ShaderUniform1i bkh = shaderUniforms.make1i("isEyeInWater");
   public static ShaderUniform1f bki = shaderUniforms.make1f("nightVision");
   public static ShaderUniform1f bkj = shaderUniforms.make1f("blindness");
   public static ShaderUniform1f bkk = shaderUniforms.make1f("screenBrightness");
   public static ShaderUniform1i bkl = shaderUniforms.make1i("hideGUI");
   public static ShaderUniform1f bkm = shaderUniforms.make1f("centerDepthSmooth");
   public static ShaderUniform2i bkn = shaderUniforms.make2i("atlasSize");
   public static ShaderUniform4i bko = shaderUniforms.make4i("blendFunc");
   public static ShaderUniform1i bkp = shaderUniforms.make1i("instanceId");
   static double bkq;
   static double bkr;
   static double bks;
   static double bkt;
   static double bku;
   static double bkv;
   static int bkw;
   static int bkx;
   static int bky = 0;
   public static boolean bkz = false;
   static int shadowMapWidth = 1024;
   static int shadowMapHeight = 1024;
   static int spShadowMapWidth = 1024;
   static int spShadowMapHeight = 1024;
   static float shadowMapFOV = 90.0F;
   static float shadowMapHalfPlane = 160.0F;
   static boolean shadowMapIsOrtho = true;
   static float shadowDistanceRenderMul = -1.0F;
   static int shadowPassCounter = 0;
   static int preShadowPassThirdPersonView;
   public static boolean shouldSkipDefaultShadow = false;
   static boolean waterShadowEnabled = false;
   static final int MaxDrawBuffers = 8;
   static final int MaxColorBuffers = 8;
   static final int MaxDepthBuffers = 3;
   static final int MaxShadowColorBuffers = 8;
   static final int MaxShadowDepthBuffers = 2;
   static int usedColorBuffers = 0;
   static int usedDepthBuffers = 0;
   static int usedShadowColorBuffers = 0;
   static int usedShadowDepthBuffers = 0;
   static int usedColorAttachs = 0;
   static int usedDrawBuffers = 0;
   static int dfb = 0;
   static int sfb = 0;
   private static final int[] gbuffersFormat = new int[8];
   public static boolean[] bla = new boolean[8];
   public static m[] blb = new m[8];
   private static final Programs blc = new Programs();
   public static final Program bld = blc.getProgramNone();
   public static final Program ble = blc.makeShadow("shadow", bld);
   public static final Program blf = blc.makeShadow("shadow_solid", ble);
   public static final Program blg = blc.makeShadow("shadow_cutout", ble);
   public static final Program blh = blc.makeGbuffers("gbuffers_basic", bld);
   public static final Program bli = blc.makeGbuffers("gbuffers_textured", blh);
   public static final Program blj = blc.makeGbuffers("gbuffers_textured_lit", bli);
   public static final Program blk = blc.makeGbuffers("gbuffers_skybasic", blh);
   public static final Program bll = blc.makeGbuffers("gbuffers_skytextured", bli);
   public static final Program blm = blc.makeGbuffers("gbuffers_clouds", bli);
   public static final Program bln = blc.makeGbuffers("gbuffers_terrain", blj);
   public static final Program blo = blc.makeGbuffers("gbuffers_terrain_solid", bln);
   public static final Program blp = blc.makeGbuffers("gbuffers_terrain_cutout_mip", bln);
   public static final Program blq = blc.makeGbuffers("gbuffers_terrain_cutout", bln);
   public static final Program blr = blc.makeGbuffers("gbuffers_damagedblock", bln);
   public static final Program bls = blc.makeGbuffers("gbuffers_block", bln);
   public static final Program blt = blc.makeGbuffers("gbuffers_beaconbeam", bli);
   public static final Program blu = blc.makeGbuffers("gbuffers_item", blj);
   public static final Program blv = blc.makeGbuffers("gbuffers_entities", blj);
   public static final Program blw = blc.makeGbuffers("gbuffers_entities_glowing", blv);
   public static final Program blx = blc.makeGbuffers("gbuffers_armor_glint", bli);
   public static final Program bly = blc.makeGbuffers("gbuffers_spidereyes", bli);
   public static final Program blz = blc.makeGbuffers("gbuffers_hand", blj);
   public static final Program ProgramWeather = blc.makeGbuffers("gbuffers_weather", blj);
   public static final Program ProgramDeferredPre = blc.makeVirtual("deferred_pre");
   public static final Program[] ProgramsDeferred = blc.makeDeferreds("deferred", 16);
   public static final Program ProgramDeferred = ProgramsDeferred[0];
   public static final Program ProgramWater = blc.makeGbuffers("gbuffers_water", bln);
   public static final Program ProgramHandWater = blc.makeGbuffers("gbuffers_hand_water", blz);
   public static final Program ProgramCompositePre = blc.makeVirtual("composite_pre");
   public static final Program[] ProgramsComposite = blc.makeComposites("composite", 16);
   public static final Program ProgramComposite = ProgramsComposite[0];
   public static final Program ProgramFinal = blc.makeComposite("final");
   public static final int ProgramCount = blc.getCount();
   public static final Program[] ProgramsAll = blc.getPrograms();
   public static Program activeProgram = bld;
   public static int activeProgramID = 0;
   private static final ProgramStack programStack = new ProgramStack();
   private static boolean hasDeferredPrograms = false;
   static IntBuffer activeDrawBuffers = null;
   private static int activeCompositeMipmapSetting = 0;
   public static Properties loadedShaders = null;
   public static Properties shadersConfig = null;
   public static ITextureObject defaultTexture = null;
   public static boolean[] shadowHardwareFilteringEnabled = new boolean[2];
   public static boolean[] shadowMipmapEnabled = new boolean[2];
   public static boolean[] shadowFilterNearest = new boolean[2];
   public static boolean[] shadowColorMipmapEnabled = new boolean[8];
   public static boolean[] shadowColorFilterNearest = new boolean[8];
   public static boolean bma = false;
   public static boolean bmb = false;
   public static float bmc = 0.125F;
   public static float bmd = 1.0F;
   public static float bme = 1.0F;
   public static int bmf = 0;
   public static int bmg = 0;
   public static int bmh = 0;
   public static int bmi = 0;
   public static int bmj = 0;
   public static int bmk = 0;
   public static boolean bml = true;
   public static boolean bmm = true;
   public static boolean bmn = true;
   public static PropertyDefaultTrueFalse bmo = new PropertyDefaultTrueFalse("oldLighting", "Classic Lighting", 0);
   public static PropertyDefaultTrueFalse bmp = new PropertyDefaultTrueFalse("oldHandLight", "Old Hand Light", 0);
   public static int bmq = 0;
   public static final int bmr = 3;
   public static final int bms = 2;
   public static final String[] bmt = new String[]{"Nearest", "Nearest-Nearest", "Nearest-Linear"};
   public static final String[] bmu = new String[]{"Nearest", "Linear"};
   public static final int[] bmv = new int[]{9728, 9984, 9986};
   public static final int[] bmw = new int[]{9728, 9729};
   private static IShaderPack bmx = null;
   public static boolean bmy = false;
   public static String bmz;
   public static final String SHADER_PACK_NAME_NONE = "OFF";
   public static final String SHADER_PACK_NAME_DEFAULT = "(internal)";
   public static final String SHADER_PACKS_DIR_NAME = "shaderpacks";
   public static final String OPTIONS_FILE_NAME = "optionsshaders.txt";
   public static final File shaderPacksDir = new File(Minecraft.getMinecraft().mcDataDir, "shaderpacks");
   static File configFile = new File(Minecraft.getMinecraft().mcDataDir, "optionsshaders.txt");
   private static ShaderOption[] shaderPackOptions = null;
   private static Set<String> shaderPackOptionSliders = null;
   static ShaderProfile[] shaderPackProfiles = null;
   static Map<String, ShaderScreen> shaderPackGuiScreens = null;
   static Map<String, IExpressionBool> shaderPackProgramConditions = new HashMap<>();
   public static final String PATH_SHADERS_PROPERTIES = "/shaders/shaders.properties";
   public static PropertyDefaultFastFancyOff shaderPackClouds = new PropertyDefaultFastFancyOff("clouds", "Clouds", 0);
   public static PropertyDefaultTrueFalse shaderPackOldLighting = new PropertyDefaultTrueFalse("oldLighting", "Classic Lighting", 0);
   public static PropertyDefaultTrueFalse shaderPackOldHandLight = new PropertyDefaultTrueFalse("oldHandLight", "Old Hand Light", 0);
   public static PropertyDefaultTrueFalse shaderPackDynamicHandLight = new PropertyDefaultTrueFalse("dynamicHandLight", "Dynamic Hand Light", 0);
   public static PropertyDefaultTrueFalse shaderPackShadowTranslucent = new PropertyDefaultTrueFalse("shadowTranslucent", "Shadow Translucent", 0);
   public static PropertyDefaultTrueFalse shaderPackUnderwaterOverlay = new PropertyDefaultTrueFalse("underwaterOverlay", "Underwater Overlay", 0);
   public static PropertyDefaultTrueFalse shaderPackSun = new PropertyDefaultTrueFalse("sun", "Sun", 0);
   public static PropertyDefaultTrueFalse shaderPackMoon = new PropertyDefaultTrueFalse("moon", "Moon", 0);
   public static PropertyDefaultTrueFalse shaderPackVignette = new PropertyDefaultTrueFalse("vignette", "Vignette", 0);
   public static PropertyDefaultTrueFalse shaderPackBackFaceSolid = new PropertyDefaultTrueFalse("backFace.solid", "Back-face Solid", 0);
   public static PropertyDefaultTrueFalse shaderPackBackFaceCutout = new PropertyDefaultTrueFalse("backFace.cutout", "Back-face Cutout", 0);
   public static PropertyDefaultTrueFalse shaderPackBackFaceCutoutMipped = new PropertyDefaultTrueFalse("backFace.cutoutMipped", "Back-face Cutout Mipped", 0);
   public static PropertyDefaultTrueFalse shaderPackBackFaceTranslucent = new PropertyDefaultTrueFalse("backFace.translucent", "Back-face Translucent", 0);
   public static PropertyDefaultTrueFalse shaderPackRainDepth = new PropertyDefaultTrueFalse("rain.depth", "Rain Depth", 0);
   public static PropertyDefaultTrueFalse bna = new PropertyDefaultTrueFalse("beacon.beam.depth", "Rain Depth", 0);
   public static PropertyDefaultTrueFalse bnb = new PropertyDefaultTrueFalse("separateAo", "Separate AO", 0);
   public static PropertyDefaultTrueFalse bnc = new PropertyDefaultTrueFalse("frustum.culling", "Frustum Culling", 0);
   private static Map<String, String> bnd = new HashMap<>();
   private static World currentWorld = null;
   private static final List<Integer> bne = new ArrayList<>();
   private static ICustomTexture[] bnf = null;
   private static ICustomTexture[] bng = null;
   private static ICustomTexture[] bnh = null;
   private static String bni = null;
   private static CustomUniforms bnj = null;
   private static final int bnk = 0;
   private static final int bnl = 1;
   private static final int bnm = 2;
   private static final String[] bnn = new String[]{"gbuffers", "composite", "deferred"};
   public static final boolean bno = true;
   private static final boolean bnp = true;
   public static final boolean bnq = System.getProperty("shaders.debug.save", "false").equals("true");
   public static float bnr = 0.5F;
   public static float bns = 0.6F;
   public static float bnt = 0.8F;
   public static float bnu = -1.0F;
   public static float bnv = 0.0F;
   public static float bnw = 0.0F;
   public static int bnx = 0;
   public static float bny = 0.0F;
   public static float bnz;
   public static float fogColorG;
   public static float fogColorB;
   public static float shadowIntervalSize = 2.0F;
   public static int terrainIconSize = 16;
   public static int[] terrainTextureSize = new int[2];
   private static ICustomTexture noiseTexture;
   private static boolean noiseTextureEnabled = false;
   private static int noiseTextureResolution = 256;
   static final int[] colorTextureImageUnit = new int[]{0, 1, 2, 3, 7, 8, 9, 10};
   private static final int bigBufferSize = (285 + 8 * ProgramCount) * 4;
   private static final ByteBuffer bigBuffer = BufferUtils.createByteBuffer(bigBufferSize).limit(0);
   static final float[] faProjection = new float[16];
   static final float[] faProjectionInverse = new float[16];
   static final float[] faModelView = new float[16];
   static final float[] faModelViewInverse = new float[16];
   static final float[] faShadowProjection = new float[16];
   static final float[] faShadowProjectionInverse = new float[16];
   static final float[] faShadowModelView = new float[16];
   static final float[] faShadowModelViewInverse = new float[16];
   static final FloatBuffer projection = nextFloatBuffer(16);
   static final FloatBuffer projectionInverse = nextFloatBuffer(16);
   static final FloatBuffer modelView = nextFloatBuffer(16);
   static final FloatBuffer modelViewInverse = nextFloatBuffer(16);
   static final FloatBuffer shadowProjection = nextFloatBuffer(16);
   static final FloatBuffer shadowProjectionInverse = nextFloatBuffer(16);
   static final FloatBuffer shadowModelView = nextFloatBuffer(16);
   static final FloatBuffer boa = nextFloatBuffer(16);
   static final FloatBuffer bob = nextFloatBuffer(16);
   static final FloatBuffer boc = nextFloatBuffer(16);
   static final FloatBuffer bod = nextFloatBuffer(16);
   static final FloatBuffer boe = nextFloatBuffer(16);
   static final IntBuffer bof = nextIntBuffer(16);
   static final IntBuffer bog = nextIntBuffer(3);
   static final IntBuffer boh = nextIntBuffer(8);
   static final IntBuffer boi = nextIntBuffer(2);
   static final IntBuffer boj = nextIntBuffer(8);
   static final IntBuffer bok = nextIntBuffer(8);
   static final IntBuffer bol = nextIntBuffer(8).limit(0);
   static final IntBuffer bom = nextIntBuffer(8).put(36064).position(0).limit(1);
   static final FlipTextures bon = new FlipTextures(bof, 8);
   static Map<Block, Integer> boo;
   private static final String[] bop = new String[]{
      "R8",
      "RG8",
      "RGB8",
      "RGBA8",
      "R8_SNORM",
      "RG8_SNORM",
      "RGB8_SNORM",
      "RGBA8_SNORM",
      "R16",
      "RG16",
      "RGB16",
      "RGBA16",
      "R16_SNORM",
      "RG16_SNORM",
      "RGB16_SNORM",
      "RGBA16_SNORM",
      "R16F",
      "RG16F",
      "RGB16F",
      "RGBA16F",
      "R32F",
      "RG32F",
      "RGB32F",
      "RGBA32F",
      "R32I",
      "RG32I",
      "RGB32I",
      "RGBA32I",
      "R32UI",
      "RG32UI",
      "RGB32UI",
      "RGBA32UI",
      "R3_G3_B2",
      "RGB5_A1",
      "RGB10_A2",
      "R11F_G11F_B10F",
      "RGB9_E5"
   };
   private static final int[] boq = new int[]{
      33321,
      33323,
      32849,
      32856,
      36756,
      36757,
      36758,
      36759,
      33322,
      33324,
      32852,
      32859,
      36760,
      36761,
      36762,
      36763,
      33325,
      33327,
      34843,
      34842,
      33326,
      33328,
      34837,
      34836,
      33333,
      33339,
      36227,
      36226,
      33334,
      33340,
      36209,
      36208,
      10768,
      32855,
      32857,
      35898,
      35901
   };
   private static final Pattern bor = Pattern.compile("\\s*([\\w:]+)\\s*=\\s*(-?\\d+)\\s*");
   public static int[] bos = new int[32];
   public static int bfq = 0;

   private static ByteBuffer nextByteBuffer(int value) {
      ByteBuffer byteBuffer = bigBuffer;
      int value2 = byteBuffer.limit();
      byteBuffer.position(value2).limit(value2 + value);
      return byteBuffer.slice();
   }

   public static IntBuffer nextIntBuffer(int value) {
      ByteBuffer byteBuffer = bigBuffer;
      int value2 = byteBuffer.limit();
      byteBuffer.position(value2).limit(value2 + value * 4);
      return byteBuffer.asIntBuffer();
   }

   private static FloatBuffer nextFloatBuffer(int value) {
      ByteBuffer byteBuffer = bigBuffer;
      int value2 = byteBuffer.limit();
      byteBuffer.position(value2).limit(value2 + value * 4);
      return byteBuffer.asFloatBuffer();
   }

   private static IntBuffer[] nextIntBufferArray(int value, int value2) {
      IntBuffer[] intBufferArray = new IntBuffer[value];

      for (int value3 = 0; value3 < value; value3++) {
         intBufferArray[value3] = nextIntBuffer(value2);
      }

      return intBufferArray;
   }

   public static void loadConfig() {
      SMCLog.is("Load shaders configuration.");

      try {
         if (!shaderPacksDir.exists()) {
            shaderPacksDir.mkdir();
         }
      } catch (Exception exception) {
         SMCLog.severe("Failed to open the shaderpacks directory: " + shaderPacksDir);
      }

      shadersConfig = new PropertiesOrdered();
      shadersConfig.setProperty(EnumShaderOption.SHADER_PACK.getPropertyKey(), "");
      if (configFile.exists()) {
         try {
            FileReader fileReader = new FileReader(configFile);
            shadersConfig.load(fileReader);
            fileReader.close();
         } catch (Exception exception2) {
         }
      }

      if (!configFile.exists()) {
         try {
            storeConfig();
         } catch (Exception exception3) {
         }
      }

      EnumShaderOption[] enumShaderOptionArray = EnumShaderOption.values();

      for (EnumShaderOption enumShaderOption : enumShaderOptionArray) {
         String text = enumShaderOption.getPropertyKey();
         String text2 = enumShaderOption.getValueDefault();
         String text3 = shadersConfig.getProperty(text, text2);
         setEnumShaderOption(enumShaderOption, text3);
      }

      loadShaderPack();
   }

   private static void setEnumShaderOption(EnumShaderOption enumShaderOption, String text) {
      if (text == null) {
         text = enumShaderOption.getValueDefault();
      }

      switch (enumShaderOption) {
         case ANTIALIASING:
            bmq = OptiFineConfig.parseInt(text, 0);
            break;
         case NORMAL_MAP:
            bmm = OptiFineConfig.parseBoolean(text, true);
            break;
         case SPECULAR_MAP:
            bmn = OptiFineConfig.parseBoolean(text, true);
            break;
         case RENDER_RES_MUL:
            bmd = OptiFineConfig.parseFloat(text, 1.0F);
            break;
         case SHADOW_RES_MUL:
            bme = OptiFineConfig.parseFloat(text, 1.0F);
            break;
         case HAND_DEPTH_MUL:
            bmc = OptiFineConfig.parseFloat(text, 0.125F);
            break;
         case CLOUD_SHADOW:
            bmb = OptiFineConfig.parseBoolean(text, true);
            break;
         case OLD_HAND_LIGHT:
            bmp.setPropertyValue(text);
            break;
         case OLD_LIGHTING:
            bmo.setPropertyValue(text);
            break;
         case SHADER_PACK:
            bmz = text;
            break;
         case TWEAK_BLOCK_DAMAGE:
            bma = OptiFineConfig.parseBoolean(text, true);
            break;
         case SHADOW_CLIP_FRUSTRUM:
            bml = OptiFineConfig.parseBoolean(text, true);
            break;
         case TEX_MIN_FIL_B:
            bmf = OptiFineConfig.parseInt(text, 0);
            break;
         case TEX_MIN_FIL_N:
            bmg = OptiFineConfig.parseInt(text, 0);
            break;
         case TEX_MIN_FIL_S:
            bmh = OptiFineConfig.parseInt(text, 0);
            break;
         case TEX_MAG_FIL_B:
         case TEX_MAG_FIL_S:
         case TEX_MAG_FIL_N:
            bmi = OptiFineConfig.parseInt(text, 0);
            break;
         default:
            throw new IllegalArgumentException("Unknown option: " + enumShaderOption);
      }
   }

   public static void storeConfig() {
      SMCLog.is("Save shaders configuration.");
      if (shadersConfig == null) {
         shadersConfig = new PropertiesOrdered();
      }

      EnumShaderOption[] enumShaderOptionArray = EnumShaderOption.values();

      for (EnumShaderOption enumShaderOption : enumShaderOptionArray) {
         String text = enumShaderOption.getPropertyKey();
         String text2 = getEnumShaderOption(enumShaderOption);
         shadersConfig.setProperty(text, text2);
      }

      try {
         FileWriter fileWriter = new FileWriter(configFile);
         shadersConfig.store(fileWriter, null);
         fileWriter.close();
      } catch (Exception exception) {
         SMCLog.severe("Error saving configuration: " + exception.getClass().getName() + ": " + exception.getMessage());
      }
   }

   public static String getEnumShaderOption(EnumShaderOption enumShaderOption) {
      switch (enumShaderOption) {
         case ANTIALIASING:
            return Integer.toString(bmq);
         case NORMAL_MAP:
            return Boolean.toString(bmm);
         case SPECULAR_MAP:
            return Boolean.toString(bmn);
         case RENDER_RES_MUL:
            return Float.toString(bmd);
         case SHADOW_RES_MUL:
            return Float.toString(bme);
         case HAND_DEPTH_MUL:
            return Float.toString(bmc);
         case CLOUD_SHADOW:
            return Boolean.toString(bmb);
         case OLD_HAND_LIGHT:
            return bmp.getPropertyValue();
         case OLD_LIGHTING:
            return bmo.getPropertyValue();
         case SHADER_PACK:
            return bmz;
         case TWEAK_BLOCK_DAMAGE:
            return Boolean.toString(bma);
         case SHADOW_CLIP_FRUSTRUM:
            return Boolean.toString(bml);
         case TEX_MIN_FIL_B:
            return Integer.toString(bmf);
         case TEX_MIN_FIL_N:
            return Integer.toString(bmg);
         case TEX_MIN_FIL_S:
            return Integer.toString(bmh);
         case TEX_MAG_FIL_B:
         case TEX_MAG_FIL_S:
         case TEX_MAG_FIL_N:
            return Integer.toString(bmi);
         default:
            throw new IllegalArgumentException("Unknown option: " + enumShaderOption);
      }
   }

   public static void setShaderPack(String text) {
      bmz = text;
      shadersConfig.setProperty(EnumShaderOption.SHADER_PACK.getPropertyKey(), text);
      loadShaderPack();
   }

   public static void loadShaderPack() {
      boolean flag = bmy;
      boolean flag2 = isOldLighting();
      if (minecraft.renderGlobal != null) {
         minecraft.renderGlobal.Te();
      }

      bmy = false;
      if (bmx != null) {
         bmx.close();
         bmx = null;
         bnd.clear();
         bne.clear();
         shaderPackOptions = null;
         shaderPackOptionSliders = null;
         shaderPackProfiles = null;
         shaderPackGuiScreens = null;
         shaderPackProgramConditions.clear();
         shaderPackClouds.resetValue();
         shaderPackOldHandLight.resetValue();
         shaderPackDynamicHandLight.resetValue();
         shaderPackOldLighting.resetValue();
         resetCustomTextures();
         bni = null;
      }

      boolean flag3 = false;
      if (OptiFineConfig.isAntialiasing()) {
         SMCLog.is("Shaders can not be loaded, Antialiasing is enabled: " + OptiFineConfig.getAntialiasingLevel() + "x");
         flag3 = true;
      }

      if (OptiFineConfig.isAnisotropicFiltering()) {
         SMCLog.is("Shaders can not be loaded, Anisotropic Filtering is enabled: " + OptiFineConfig.getAnisotropicFilterLevel() + "x");
         flag3 = true;
      }

      String text = shadersConfig.getProperty(EnumShaderOption.SHADER_PACK.getPropertyKey(), "(internal)");
      if (!flag3) {
         bmx = getShaderPack(text);
         bmy = bmx != null;
      }

      if (bmy) {
         SMCLog.is("Loaded shaderpack: " + getShaderPackName());
      } else {
         SMCLog.is("No shaderpack loaded.");
         bmx = new ShaderPackNone();
      }

      if (bnq) {
         clearDirectory(new File(shaderPacksDir, "debug"));
      }

      loadShaderPackResources();
      loadShaderPackDimensions();
      shaderPackOptions = loadShaderPackOptions();
      loadShaderPackProperties();
      boolean flag4 = bmy != flag;
      boolean flag5 = isOldLighting() != flag2;
      if (flag4 || flag5) {
         DefaultVertexFormats.WK();
         updateBlockLightLevel();
      }

      if (minecraft.getResourcePackRepository() != null) {
         CustomBlockLayers.update();
      }

      if (minecraft.renderGlobal != null) {
         minecraft.renderGlobal.Tf();
      }

      if ((flag4 || flag5) && minecraft.getResourceManager() != null) {
         minecraft.scheduleResourcesRefresh();
      }
   }

   public static IShaderPack getShaderPack(String text) {
      if (text == null) {
         return null;
      }

      text = text.trim();
      if (text.isEmpty() || text.equals("OFF")) {
         return null;
      }

      if (text.equals("(internal)")) {
         return new ShaderPackDefault();
      }

      try {
         File file = new File(shaderPacksDir, text);
         return file.isDirectory() ? new ShaderPackFolder(text, file) : (file.isFile() && text.toLowerCase().endsWith(".zip") ? new ShaderPackZip(text, file) : null);
      } catch (Exception exception) {
         exception.printStackTrace();
         return null;
      }
   }

   public static IShaderPack getShaderPack() {
      return bmx;
   }

   private static void loadShaderPackDimensions() {
      bne.clear();

      for (int value = -128; value <= 128; value++) {
         String text = "/shaders/world" + value;
         if (bmx.hasDirectory(text)) {
            bne.add(value);
         }
      }

      if (bne.size() > 0) {
         Integer[] integerValueArray = bne.toArray(new Integer[0]);
         OptiFineConfig.dbg("[Shaders] Worlds: " + OptiFineConfig.arrayToString(integerValueArray));
      }
   }

   private static void loadShaderPackProperties() {
      shaderPackClouds.resetValue();
      shaderPackOldHandLight.resetValue();
      shaderPackDynamicHandLight.resetValue();
      shaderPackOldLighting.resetValue();
      shaderPackShadowTranslucent.resetValue();
      shaderPackUnderwaterOverlay.resetValue();
      shaderPackSun.resetValue();
      shaderPackMoon.resetValue();
      shaderPackVignette.resetValue();
      shaderPackBackFaceSolid.resetValue();
      shaderPackBackFaceCutout.resetValue();
      shaderPackBackFaceCutoutMipped.resetValue();
      shaderPackBackFaceTranslucent.resetValue();
      shaderPackRainDepth.resetValue();
      bna.resetValue();
      bnb.resetValue();
      bnc.resetValue();
      BlockAliases.reset();
      ItemAliases.reset();
      EntityAliases.reset();
      bnj = null;

      for (Program program : ProgramsAll) {
         program.resetProperties();
      }

      if (bmx != null) {
         ItemAliases.update(bmx);
         EntityAliases.update(bmx);
         String text = "/shaders/shaders.properties";

         try {
            InputStream inputStream = bmx.getResourceAsStream(text);
            if (inputStream == null) {
               return;
            }

            inputStream = MacroProcessor.process(inputStream, text);
            PropertiesOrdered propertiesOrdered = new PropertiesOrdered();
            propertiesOrdered.load(inputStream);
            inputStream.close();
            shaderPackClouds.loadFrom(propertiesOrdered);
            shaderPackOldHandLight.loadFrom(propertiesOrdered);
            shaderPackDynamicHandLight.loadFrom(propertiesOrdered);
            shaderPackOldLighting.loadFrom(propertiesOrdered);
            shaderPackShadowTranslucent.loadFrom(propertiesOrdered);
            shaderPackUnderwaterOverlay.loadFrom(propertiesOrdered);
            shaderPackSun.loadFrom(propertiesOrdered);
            shaderPackVignette.loadFrom(propertiesOrdered);
            shaderPackMoon.loadFrom(propertiesOrdered);
            shaderPackBackFaceSolid.loadFrom(propertiesOrdered);
            shaderPackBackFaceCutout.loadFrom(propertiesOrdered);
            shaderPackBackFaceCutoutMipped.loadFrom(propertiesOrdered);
            shaderPackBackFaceTranslucent.loadFrom(propertiesOrdered);
            shaderPackRainDepth.loadFrom(propertiesOrdered);
            bna.loadFrom(propertiesOrdered);
            bnb.loadFrom(propertiesOrdered);
            bnc.loadFrom(propertiesOrdered);
            shaderPackOptionSliders = ShaderPackParser.parseOptionSliders(propertiesOrdered, shaderPackOptions);
            shaderPackProfiles = ShaderPackParser.parseProfiles(propertiesOrdered, shaderPackOptions);
            shaderPackGuiScreens = ShaderPackParser.parseGuiScreens(propertiesOrdered, shaderPackProfiles, shaderPackOptions);
            shaderPackProgramConditions = ShaderPackParser.parseProgramConditions(propertiesOrdered, shaderPackOptions);
            bnf = loadCustomTextures(propertiesOrdered, 0);
            bng = loadCustomTextures(propertiesOrdered, 1);
            bnh = loadCustomTextures(propertiesOrdered, 2);
            bni = propertiesOrdered.getProperty("texture.noise");
            if (bni != null) {
               noiseTextureEnabled = true;
            }

            bnj = ShaderPackParser.parseCustomUniforms(propertiesOrdered);
            ShaderPackParser.parseAlphaStates(propertiesOrdered);
            ShaderPackParser.parseBlendStates(propertiesOrdered);
            ShaderPackParser.parseRenderScales(propertiesOrdered);
            ShaderPackParser.parseBuffersFlip(propertiesOrdered);
         } catch (IOException iOException) {
            OptiFineConfig.warn("[Shaders] Error reading: " + text);
         }
      }
   }

   private static ICustomTexture[] loadCustomTextures(Properties properties, int value) {
      String text = "texture." + bnn[value] + ".";
      Set set = properties.keySet();
      ArrayList list = new ArrayList();

      for (String text2 : (Iterable<String>)set) {
         if (text2.startsWith(text)) {
            String text3 = StrUtils.removePrefix(text2, text);
            text3 = StrUtils.removeSuffix(text3, new String[]{".0", ".1", ".2", ".3", ".4", ".5", ".6", ".7", ".8", ".9"});
            String text4 = properties.getProperty(text2).trim();
            int value2 = getTextureIndex(value, text3);
            if (value2 < 0) {
               SMCLog.warning("Invalid texture name: " + text2);
            } else {
               ICustomTexture iCustomTexture = loadCustomTexture(value2, text4);
               if (iCustomTexture != null) {
                  SMCLog.is("Custom texture: " + text2 + " = " + text4);
                  list.add(iCustomTexture);
               }
            }
         }
      }

      return list.size() == 0 ? null : (ICustomTexture[])list.toArray(new ICustomTexture[0]);
   }

   private static ICustomTexture loadCustomTexture(int value, String text) {
      if (text == null) {
         return null;
      }

      text = text.trim();
      return text.indexOf(58) >= 0 ? loadCustomTextureLocation(value, text) : (text.indexOf(32) >= 0 ? loadCustomTextureRaw(value, text) : loadCustomTextureShaders(value, text));
   }

   private static ICustomTexture loadCustomTextureLocation(int value, String text) {
      String text2 = text.trim();
      byte byteValue = 0;
      if (text2.startsWith("minecraft:textures/")) {
         text2 = StrUtils.addSuffixCheck(text2, ".png");
         if (text2.endsWith("_n.png")) {
            text2 = StrUtils.replaceSuffix(text2, "_n.png", ".png");
            byteValue = 1;
         } else if (text2.endsWith("_s.png")) {
            text2 = StrUtils.replaceSuffix(text2, "_s.png", ".png");
            byteValue = 2;
         }
      }

      ResourceLocation location = new ResourceLocation(text2);
      return new CustomTextureLocation(value, location, byteValue);
   }

   private static ICustomTexture loadCustomTextureRaw(int value, String text) {
      ConnectedParser connectedParser = new ConnectedParser("Shaders");
      String[] textArray = OptiFineConfig.z(text, " ");
      ArrayDeque arrayDeque = new ArrayDeque<>(Arrays.asList(textArray));
      String text2 = (String)arrayDeque.poll();
      TextureType textureType = (TextureType)connectedParser.parseEnum((String)arrayDeque.poll(), TextureType.values(), "texture type");
      if (textureType == null) {
         SMCLog.warning("Invalid raw texture type: " + text);
         return null;
      }

      InternalFormat internalFormat = (InternalFormat)connectedParser.parseEnum((String)arrayDeque.poll(), InternalFormat.values(), "internal format");
      if (internalFormat == null) {
         SMCLog.warning("Invalid raw texture internal format: " + text);
         return null;
      }

      int value2 = 0;
      int value3 = 0;
      int value4 = 0;
      switch (textureType) {
         case TEXTURE_1D:
            value2 = connectedParser.parseInt((String)arrayDeque.poll(), -1);
            break;
         case TEXTURE_2D:
         case TEXTURE_RECTANGLE:
            value2 = connectedParser.parseInt((String)arrayDeque.poll(), -1);
            value3 = connectedParser.parseInt((String)arrayDeque.poll(), -1);
            break;
         case TEXTURE_3D:
            value2 = connectedParser.parseInt((String)arrayDeque.poll(), -1);
            value3 = connectedParser.parseInt((String)arrayDeque.poll(), -1);
            value4 = connectedParser.parseInt((String)arrayDeque.poll(), -1);
            break;
         default:
            SMCLog.warning("Invalid raw texture type: " + textureType);
            return null;
      }

      if (value2 >= 0 && value3 >= 0 && value4 >= 0) {
         PixelFormat pixelFormat = (PixelFormat)connectedParser.parseEnum((String)arrayDeque.poll(), PixelFormat.values(), "pixel format");
         if (pixelFormat == null) {
            SMCLog.warning("Invalid raw texture pixel format: " + text);
            return null;
         } else {
            PixelType pixelType = (PixelType)connectedParser.parseEnum((String)arrayDeque.poll(), PixelType.values(), "pixel type");
            if (pixelType == null) {
               SMCLog.warning("Invalid raw texture pixel type: " + text);
               return null;
            } else if (!arrayDeque.isEmpty()) {
               SMCLog.warning("Invalid raw texture, too many parameters: " + text);
               return null;
            } else {
               return loadCustomTextureRaw(value, text, text2, textureType, internalFormat, value2, value3, value4, pixelFormat, pixelType);
            }
         }
      } else {
         SMCLog.warning("Invalid raw texture size: " + text);
         return null;
      }
   }

   private static ICustomTexture loadCustomTextureRaw(int value, String text, String text2, TextureType textureType, InternalFormat internalFormat, int value2, int value3, int value4, PixelFormat pixelFormat, PixelType pixelType) {
      try {
         String text3 = "shaders/" + StrUtils.removePrefix(text2, "/");
         InputStream inputStream = bmx.getResourceAsStream(text3);
         if (inputStream == null) {
            SMCLog.warning("Raw texture not found: " + text2);
            return null;
         } else {
            byte[] byteValueArray = OptiFineConfig.readAll(inputStream);
            IOUtils.closeQuietly(inputStream);
            ByteBuffer byteBuffer = GLAllocation.createDirectByteBuffer(byteValueArray.length);
            byteBuffer.put(byteValueArray);
            byteBuffer.flip();
            TextureMetadataSection textureMetadataSection = SimpleShaderTexture.loadTextureMetadataSection(text3, new TextureMetadataSection(true, true, new ArrayList<>()));
            return new CustomTextureRaw(textureType, internalFormat, value2, value3, value4, pixelFormat, pixelType, byteBuffer, value, textureMetadataSection.getTextureBlur(), textureMetadataSection.getTextureClamp());
         }
      } catch (IOException iOException) {
         SMCLog.warning("Error loading raw texture: " + text2);
         SMCLog.warning(iOException.getClass().getName() + ": " + iOException.getMessage());
         return null;
      }
   }

   private static ICustomTexture loadCustomTextureShaders(int value, String text) {
      text = text.trim();
      if (text.indexOf(46) < 0) {
         text = text + ".png";
      }

      try {
         String text2 = "shaders/" + StrUtils.removePrefix(text, "/");
         InputStream inputStream = bmx.getResourceAsStream(text2);
         if (inputStream == null) {
            SMCLog.warning("Texture not found: " + text);
            return null;
         } else {
            IOUtils.closeQuietly(inputStream);
            SimpleShaderTexture simpleShaderTexture = new SimpleShaderTexture(text2);
            simpleShaderTexture.loadTexture(minecraft.getResourceManager());
            return new CustomTexture(value, text2, simpleShaderTexture);
         }
      } catch (IOException iOException) {
         SMCLog.warning("Error loading texture: " + text);
         SMCLog.warning(iOException.getClass().getName() + ": " + iOException.getMessage());
         return null;
      }
   }

   private static int getTextureIndex(int value, String text) {
      if (value == 0) {
         if (text.equals("texture")) {
            return 0;
         }

         if (text.equals("lightmap")) {
            return 1;
         }

         if (text.equals("normals")) {
            return 2;
         }

         if (text.equals("specular")) {
            return 3;
         }

         if (text.equals("shadowtex0") || text.equals("watershadow")) {
            return 4;
         }

         if (text.equals("shadow")) {
            return waterShadowEnabled ? 5 : 4;
         }

         if (text.equals("shadowtex1")) {
            return 5;
         }

         if (text.equals("depthtex0")) {
            return 6;
         }

         if (text.equals("gaux1")) {
            return 7;
         }

         if (text.equals("gaux2")) {
            return 8;
         }

         if (text.equals("gaux3")) {
            return 9;
         }

         if (text.equals("gaux4")) {
            return 10;
         }

         if (text.equals("depthtex1")) {
            return 12;
         }

         if (text.equals("shadowcolor0") || text.equals("shadowcolor")) {
            return 13;
         }

         if (text.equals("shadowcolor1")) {
            return 14;
         }

         if (text.equals("noisetex")) {
            return 15;
         }
      }

      if (value == 1 || value == 2) {
         if (text.equals("colortex0")) {
            return 0;
         }

         if (text.equals("colortex1") || text.equals("gdepth")) {
            return 1;
         }

         if (text.equals("colortex2") || text.equals("gnormal")) {
            return 2;
         }

         if (text.equals("colortex3") || text.equals("composite")) {
            return 3;
         }

         if (text.equals("shadowtex0") || text.equals("watershadow")) {
            return 4;
         }

         if (text.equals("shadow")) {
            return waterShadowEnabled ? 5 : 4;
         }

         if (text.equals("shadowtex1")) {
            return 5;
         }

         if (text.equals("depthtex0") || text.equals("gdepthtex")) {
            return 6;
         }

         if (text.equals("colortex4") || text.equals("gaux1")) {
            return 7;
         }

         if (text.equals("colortex5") || text.equals("gaux2")) {
            return 8;
         }

         if (text.equals("colortex6") || text.equals("gaux3")) {
            return 9;
         }

         if (text.equals("colortex7") || text.equals("gaux4")) {
            return 10;
         }

         if (text.equals("depthtex1")) {
            return 11;
         }

         if (text.equals("depthtex2")) {
            return 12;
         }

         if (text.equals("shadowcolor0") || text.equals("shadowcolor")) {
            return 13;
         }

         if (text.equals("shadowcolor1")) {
            return 14;
         }

         if (text.equals("noisetex")) {
            return 15;
         }
      }

      return -1;
   }

   private static void bindCustomTextures(ICustomTexture[] iCustomTextureArray) {
      if (iCustomTextureArray != null) {
         for (ICustomTexture iCustomTexture : iCustomTextureArray) {
            GlStateManager.setActiveTexture(33984 + iCustomTexture.getTextureUnit());
            int value = iCustomTexture.getTextureId();
            int value2 = iCustomTexture.getTarget();
            if (value2 == 3553) {
               GlStateManager.bindTexture(value);
            } else {
               GL11.glBindTexture(value2, value);
            }
         }
      }
   }

   private static void resetCustomTextures() {
      deleteCustomTextures(bnf);
      deleteCustomTextures(bng);
      deleteCustomTextures(bnh);
      bnf = null;
      bng = null;
      bnh = null;
   }

   private static void deleteCustomTextures(ICustomTexture[] iCustomTextureArray) {
      if (iCustomTextureArray != null) {
         for (ICustomTexture iCustomTexture : iCustomTextureArray) {
            iCustomTexture.deleteTexture();
         }
      }
   }

   public static ShaderOption[] getShaderPackOptions(String text) {
      ShaderOption[] shaderOptionArray = (ShaderOption[])shaderPackOptions.clone();
      if (shaderPackGuiScreens == null) {
         if (shaderPackProfiles != null) {
            ShaderOptionProfile shaderOptionProfile = new ShaderOptionProfile(shaderPackProfiles, shaderOptionArray);
            shaderOptionArray = (ShaderOption[])OptiFineConfig.addObjectToArray(shaderOptionArray, shaderOptionProfile, 0);
         }

         return getVisibleOptions(shaderOptionArray);
      } else {
         String text2 = text != null ? "screen." + text : "screen";
         ShaderScreen shaderScreen = shaderPackGuiScreens.get(text2);
         if (shaderScreen == null) {
            return new ShaderOption[0];
         }

         ShaderOption[] shaderOptionArray2 = shaderScreen.getOptions();
         ArrayList list = new ArrayList();

         for (ShaderOption shaderOption : shaderOptionArray2) {
            if (shaderOption == null) {
               list.add(null);
            } else if (shaderOption instanceof ShaderOptionRest) {
               ShaderOption[] shaderOptionArray3 = getShaderOptionsRest(shaderPackGuiScreens, shaderOptionArray);
               list.addAll(Arrays.asList(shaderOptionArray3));
            } else {
               list.add(shaderOption);
            }
         }

         return (ShaderOption[])list.toArray(new ShaderOption[0]);
      }
   }

   public static int getShaderPackColumns(String text, int value) {
      String text2 = text != null ? "screen." + text : "screen";
      if (shaderPackGuiScreens == null) {
         return value;
      }

      ShaderScreen shaderScreen = shaderPackGuiScreens.get(text2);
      return shaderScreen == null ? value : shaderScreen.getColumns();
   }

   private static ShaderOption[] getShaderOptionsRest(Map<String, ShaderScreen> map, ShaderOption[] shaderOptionArray) {
      HashSet set = new HashSet();

      for (String text : map.keySet()) {
         ShaderScreen shaderScreen = (ShaderScreen)map.get(text);
         ShaderOption[] shaderOptionArray2 = shaderScreen.getOptions();

         for (ShaderOption shaderOption : shaderOptionArray2) {
            if (shaderOption != null) {
               set.add(shaderOption.getName());
            }
         }
      }

      ArrayList list = new ArrayList();

      for (ShaderOption shaderOption2 : shaderOptionArray) {
         if (shaderOption2.isVisible()) {
            String text2 = shaderOption2.getName();
            if (!set.contains(text2)) {
               list.add(shaderOption2);
            }
         }
      }

      return (ShaderOption[])list.toArray(new ShaderOption[0]);
   }

   public static ShaderOption getShaderOption(String text) {
      return ShaderUtils.getShaderOption(text, shaderPackOptions);
   }

   public static ShaderOption[] getShaderPackOptions() {
      return shaderPackOptions;
   }

   public static boolean isShaderPackOptionSlider(String text) {
      return shaderPackOptionSliders != null && shaderPackOptionSliders.contains(text);
   }

   private static ShaderOption[] getVisibleOptions(ShaderOption[] shaderOptionArray) {
      ArrayList list = new ArrayList();

      for (ShaderOption shaderOption : shaderOptionArray) {
         if (shaderOption.isVisible()) {
            list.add(shaderOption);
         }
      }

      return (ShaderOption[])list.toArray(new ShaderOption[0]);
   }

   public static void saveShaderPackOptions() {
      saveShaderPackOptions(shaderPackOptions, bmx);
   }

   private static void saveShaderPackOptions(ShaderOption[] shaderOptionArray, IShaderPack iShaderPack) {
      PropertiesOrdered propertiesOrdered = new PropertiesOrdered();
      if (shaderPackOptions != null) {
         for (ShaderOption shaderOption : shaderOptionArray) {
            if (shaderOption.isChanged() && shaderOption.isEnabled()) {
               propertiesOrdered.setProperty(shaderOption.getName(), shaderOption.getValue());
            }
         }
      }

      try {
         saveShaderPackProperties(iShaderPack, propertiesOrdered);
      } catch (IOException iOException) {
         OptiFineConfig.warn("[Shaders] Error saving configuration for " + bmx.getName());
         iOException.printStackTrace();
      }
   }

   private static void saveShaderPackProperties(IShaderPack iShaderPack, Properties properties) throws IOException {
      String text = "shaderpacks/" + iShaderPack.getName() + ".txt";
      File file = new File(Minecraft.getMinecraft().mcDataDir, text);
      if (properties.isEmpty()) {
         file.delete();
      } else {
         FileOutputStream fileOutputStream = new FileOutputStream(file);
         properties.store(fileOutputStream, null);
         fileOutputStream.flush();
         fileOutputStream.close();
      }
   }

   private static ShaderOption[] loadShaderPackOptions() {
      try {
         String[] textArray = blc.getProgramNames();
         ShaderOption[] shaderOptionArray = ShaderPackParser.parseShaderPackOptions(bmx, textArray, bne);
         Properties properties = readShaderPackProperties(bmx);

         for (ShaderOption shaderOption : shaderOptionArray) {
            String text = properties.getProperty(shaderOption.getName());
            if (text != null) {
               shaderOption.resetValue();
               if (!shaderOption.setValue(text)) {
                  OptiFineConfig.warn("[Shaders] Invalid value, option: " + shaderOption.getName() + ", value: " + text);
               }
            }
         }

         return shaderOptionArray;
      } catch (IOException iOException) {
         OptiFineConfig.warn("[Shaders] Error reading configuration for " + bmx.getName());
         iOException.printStackTrace();
         return null;
      }
   }

   private static Properties readShaderPackProperties(IShaderPack iShaderPack) throws IOException {
      PropertiesOrdered propertiesOrdered = new PropertiesOrdered();
      String text = "shaderpacks/" + iShaderPack.getName() + ".txt";
      File file = new File(Minecraft.getMinecraft().mcDataDir, text);
      if (file.exists() && file.isFile() && file.canRead()) {
         FileInputStream fileInputStream = new FileInputStream(file);
         propertiesOrdered.load(fileInputStream);
         fileInputStream.close();
         return propertiesOrdered;
      } else {
         return propertiesOrdered;
      }
   }

   public static ShaderOption[] getChangedOptions(ShaderOption[] shaderOptionArray) {
      ArrayList list = new ArrayList();

      for (ShaderOption shaderOption : shaderOptionArray) {
         if (shaderOption.isEnabled() && shaderOption.isChanged()) {
            list.add(shaderOption);
         }
      }

      return (ShaderOption[])list.toArray(new ShaderOption[0]);
   }

   private static String applyOptions(String text, ShaderOption[] shaderOptionArray) {
      if (shaderOptionArray != null && shaderOptionArray.length > 0) {
         for (ShaderOption shaderOption : shaderOptionArray) {
            if (shaderOption.matchesLine(text)) {
               text = shaderOption.getSourceLine();
               break;
            }
         }
      }

      return text;
   }

   public static ArrayList listOfShaders() {
      ArrayList list = new ArrayList();
      list.add("OFF");
      list.add("(internal)");
      int value = list.size();

      try {
         if (!shaderPacksDir.exists()) {
            shaderPacksDir.mkdir();
         }

         File[] fileArray = shaderPacksDir.listFiles();

         for (File file : fileArray) {
            String text = file.getName();
            if (file.isDirectory()) {
               if (!text.equals("debug")) {
                  File file2 = new File(file, "shaders");
                  if (file2.exists() && file2.isDirectory()) {
                     list.add(text);
                  }
               }
            } else if (file.isFile() && text.toLowerCase().endsWith(".zip")) {
               list.add(text);
            }
         }
      } catch (Exception exception) {
      }

      List list2 = list.subList(value, list.size());
      list2.sort(String.CASE_INSENSITIVE_ORDER);
      return list;
   }

   public static int checkFramebufferStatus(String text) {
      int value = EXTFramebufferObject.glCheckFramebufferStatusEXT(36160);
      if (value != 36053) {
         System.err.format("FramebufferStatus 0x%04X at %s\n", value, text);
      }

      return value;
   }

   public static int checkGLError(String text) {
      int value = GlStateManager.glGetError();
      if (value != 0 && GlErrors.isEnabled(value)) {
         String text2 = OptiFineConfig.getGlErrorString(value);
         String text3 = getErrorInfo(value, text);
         String text4 = String.format("OpenGL error: %s (%s)%s, at: %s", value, text2, text3, text);
         SMCLog.severe(text4);
         if (OptiFineConfig.isShowGlErrors() && TimedEvent.isActive("ShowGlErrorShaders", 10000L)) {
            String text5 = I18n.format("of.message.openglError", value, text2);
            printChat(text5);
         }
      }

      return value;
   }

   private static String getErrorInfo(int value, String text) {
      StringBuilder stringBuilder = new StringBuilder();
      if (value == 1286) {
         int value2 = EXTFramebufferObject.glCheckFramebufferStatusEXT(36160);
         String text2 = getFramebufferStatusText(value2);
         String text3 = ", fbStatus: " + value2 + " (" + text2 + ")";
         stringBuilder.append(text3);
      }

      String text4 = activeProgram.getName();
      if (text4.isEmpty()) {
         text4 = "none";
      }

      stringBuilder.append(", program: ").append(text4);
      Program program = getProgramById(activeProgramID);
      if (program != activeProgram) {
         String text5 = program.getName();
         if (text5.isEmpty()) {
            text5 = "none";
         }

         stringBuilder.append(" (").append(text5).append(")");
      }

      if (text.equals("setDrawBuffers")) {
         stringBuilder.append(", drawBuffers: ").append(activeProgram.getDrawBufSettings());
      }

      return stringBuilder.toString();
   }

   private static Program getProgramById(int value) {
      for (Program program : ProgramsAll) {
         if (program.getId() == value) {
            return program;
         }
      }

      return bld;
   }

   private static String getFramebufferStatusText(int value) {
      switch (value) {
         case 33305:
            return "Undefined";
         case 36053:
            return "Complete";
         case 36054:
            return "Incomplete attachment";
         case 36055:
            return "Incomplete missing attachment";
         case 36059:
            return "Incomplete draw buffer";
         case 36060:
            return "Incomplete read buffer";
         case 36061:
            return "Unsupported";
         case 36182:
            return "Incomplete multisample";
         case 36264:
            return "Incomplete layer targets";
         default:
            return "Unknown";
      }
   }

   private static void printChat(String text) {
      minecraft.ingameGUI.getChatGUI().printChatMessage(new ChatComponentText(text));
   }

   private static void printChatAndLogError(String text) {
      SMCLog.severe(text);
      minecraft.ingameGUI.getChatGUI().printChatMessage(new ChatComponentText(text));
   }

   public static void logIntBuffer(String text, IntBuffer intBuffer) {
      StringBuilder stringBuilder = new StringBuilder(128);
      stringBuilder.append(text).append(" [pos ").append(intBuffer.position()).append(" lim ").append(intBuffer.limit()).append(" cap ").append(intBuffer.capacity()).append(" :");
      int value = intBuffer.limit();

      for (int value2 = 0; value2 < value; value2++) {
         stringBuilder.append(" ").append(intBuffer.get(value2));
      }

      stringBuilder.append("]");
      SMCLog.is(stringBuilder.toString());
   }

   public static void startup(Minecraft mc) {
      checkShadersModInstalled();
      minecraft = mc;
      capabilities = p.aTf();
      glVersionString = GL11.glGetString(7938);
      bha = GL11.glGetString(7936);
      bhb = GL11.glGetString(7937);
      SMCLog.is("OpenGL Version: " + glVersionString);
      SMCLog.is("Vendor:  " + bha);
      SMCLog.is("Renderer: " + bhb);
      SMCLog.is(
         "Capabilities: "
            + (capabilities.OpenGL20 ? " 2.0 " : " - ")
            + (capabilities.OpenGL21 ? " 2.1 " : " - ")
            + (capabilities.OpenGL30 ? " 3.0 " : " - ")
            + (capabilities.OpenGL32 ? " 3.2 " : " - ")
            + (capabilities.OpenGL40 ? " 4.0 " : " - ")
      );
      SMCLog.is("GL_MAX_DRAW_BUFFERS: " + GL11.glGetInteger(34852));
      SMCLog.is("GL_MAX_COLOR_ATTACHMENTS_EXT: " + GL11.glGetInteger(36063));
      SMCLog.is("GL_MAX_TEXTURE_IMAGE_UNITS: " + GL11.glGetInteger(34930));
      bhc = capabilities.OpenGL30;
      loadConfig();
   }

   public static void updateBlockLightLevel() {
      if (isOldLighting()) {
         bnr = 0.5F;
         bns = 0.6F;
         bnt = 0.8F;
      } else {
         bnr = 1.0F;
         bns = 1.0F;
         bnt = 1.0F;
      }
   }

   public static boolean isOldHandLight() {
      return !bmp.isDefault() ? bmp.isTrue() : shaderPackOldHandLight.isDefault() || shaderPackOldHandLight.isTrue();
   }

   public static boolean isDynamicHandLight() {
      return shaderPackDynamicHandLight.isDefault() || shaderPackDynamicHandLight.isTrue();
   }

   public static boolean isOldLighting() {
      return !bmo.isDefault() ? bmo.isTrue() : shaderPackOldLighting.isDefault() || shaderPackOldLighting.isTrue();
   }

   public static boolean isRenderShadowTranslucent() {
      return !shaderPackShadowTranslucent.isFalse();
   }

   public static boolean isUnderwaterOverlay() {
      return !shaderPackUnderwaterOverlay.isFalse();
   }

   public static boolean isSun() {
      return !shaderPackSun.isFalse();
   }

   public static boolean isMoon() {
      return !shaderPackMoon.isFalse();
   }

   public static boolean isVignette() {
      return !shaderPackVignette.isFalse();
   }

   public static boolean isRenderBackFace(EnumWorldBlockLayer enumWorldBlockLayer) {
      switch (enumWorldBlockLayer) {
         case SOLID:
            return shaderPackBackFaceSolid.isTrue();
         case CUTOUT:
            return shaderPackBackFaceCutout.isTrue();
         case CUTOUT_MIPPED:
            return shaderPackBackFaceCutoutMipped.isTrue();
         case TRANSLUCENT:
            return shaderPackBackFaceTranslucent.isTrue();
         default:
            return false;
      }
   }

   public static boolean isRainDepth() {
      return shaderPackRainDepth.isTrue();
   }

   public static boolean isBeaconBeamDepth() {
      return bna.isTrue();
   }

   public static boolean isSeparateAo() {
      return bnb.isTrue();
   }

   public static boolean isFrustumCulling() {
      return !bnc.isFalse();
   }

   public static void init() {
      boolean flag;
      if (!isInitializedOnce) {
         isInitializedOnce = true;
         flag = true;
      } else {
         flag = false;
      }

      if (!isShaderPackInitialized) {
         checkGLError("Shaders.init pre");
         if (getShaderPackName() != null) {
         }

         if (!capabilities.OpenGL20) {
            printChatAndLogError("No OpenGL 2.0");
         }

         if (!capabilities.GL_EXT_framebuffer_object) {
            printChatAndLogError("No EXT_framebuffer_object");
         }

         boj.position(0).limit(8);
         bof.position(0).limit(16);
         bog.position(0).limit(3);
         bok.position(0).limit(8);
         boi.position(0).limit(2);
         boh.position(0).limit(8);
         usedColorBuffers = 4;
         usedDepthBuffers = 1;
         usedShadowColorBuffers = 0;
         usedShadowDepthBuffers = 0;
         usedColorAttachs = 1;
         usedDrawBuffers = 1;
         Arrays.fill(gbuffersFormat, 6408);
         Arrays.fill(bla, true);
         Arrays.fill(blb, null);
         Arrays.fill(shadowHardwareFilteringEnabled, false);
         Arrays.fill(shadowMipmapEnabled, false);
         Arrays.fill(shadowFilterNearest, false);
         Arrays.fill(shadowColorMipmapEnabled, false);
         Arrays.fill(shadowColorFilterNearest, false);
         bik = false;
         noiseTextureEnabled = false;
         bnv = 0.0F;
         shadowIntervalSize = 2.0F;
         shadowMapWidth = 1024;
         shadowMapHeight = 1024;
         spShadowMapWidth = 1024;
         spShadowMapHeight = 1024;
         shadowMapFOV = 90.0F;
         shadowMapHalfPlane = 160.0F;
         shadowMapIsOrtho = true;
         shadowDistanceRenderMul = -1.0F;
         bnu = -1.0F;
         bit = false;
         biu = false;
         biv = false;
         waterShadowEnabled = false;
         hasGeometryShaders = false;
         updateBlockLightLevel();
         Smoother.resetValues();
         shaderUniforms.reset();
         if (bnj != null) {
            bnj.reset();
         }

         ShaderProfile shaderProfile = ShaderUtils.detectProfile(shaderPackProfiles, shaderPackOptions, false);
         String text = "";
         if (currentWorld != null) {
            int value = currentWorld.provider.getDimensionId();
            if (bne.contains(value)) {
               text = "world" + value + "/";
            }
         }

         for (Program program : ProgramsAll) {
            program.resetId();
            program.resetConfiguration();
            if (program.getProgramStage() != ProgramType.NONE) {
               String text2 = program.getName();
               String text3 = text + text2;
               boolean flag2 = true;
               if (shaderPackProgramConditions.containsKey(text3)) {
                  flag2 = flag2 && shaderPackProgramConditions.get(text3).eval();
               }

               if (shaderProfile != null) {
                  flag2 = flag2 && !shaderProfile.isProgramDisabled(text3);
               }

               if (!flag2) {
                  SMCLog.is("Program disabled: " + text3);
                  text2 = "<disabled>";
                  text3 = text + text2;
               }

               String text4 = "/shaders/" + text3;
               String text5 = text4 + ".vsh";
               String text6 = text4 + ".gsh";
               String text7 = text4 + ".fsh";
               setupProgram(program, text5, text6, text7);
               int value2 = program.getId();
               if (value2 > 0) {
                  SMCLog.is("Program loaded: " + text3);
               }

               initDrawBuffers(program);
               updateToggleBuffers(program);
            }
         }

         hasDeferredPrograms = false;

         for (Program program2 : ProgramsDeferred) {
            if (program2.getId() != 0) {
               hasDeferredPrograms = true;
               break;
            }
         }

         usedColorAttachs = usedColorBuffers;
         bky = usedShadowDepthBuffers > 0 ? 1 : 0;
         shouldSkipDefaultShadow = usedShadowDepthBuffers > 0;
         SMCLog.is("usedColorBuffers: " + usedColorBuffers);
         SMCLog.is("usedDepthBuffers: " + usedDepthBuffers);
         SMCLog.is("usedShadowColorBuffers: " + usedShadowColorBuffers);
         SMCLog.is("usedShadowDepthBuffers: " + usedShadowDepthBuffers);
         SMCLog.is("usedColorAttachs: " + usedColorAttachs);
         SMCLog.is("usedDrawBuffers: " + usedDrawBuffers);
         boj.position(0).limit(usedDrawBuffers);
         bof.position(0).limit(usedColorBuffers * 2);
         bon.reset();

         for (int value3 = 0; value3 < usedDrawBuffers; value3++) {
            boj.put(value3, 36064 + value3);
         }

         int value4 = GL11.glGetInteger(34852);
         if (usedDrawBuffers > value4) {
            printChatAndLogError("[Shaders] Error: Not enough draw buffers, needed: " + usedDrawBuffers + ", available: " + value4);
         }

         bok.position(0).limit(usedShadowColorBuffers);

         for (int value5 = 0; value5 < usedShadowColorBuffers; value5++) {
            bok.put(value5, 36064 + value5);
         }

         for (Program program3 : ProgramsAll) {
            Program program4 = program3;

            while (program4.getId() == 0 && program4.getProgramBackup() != program4) {
               program4 = program4.getProgramBackup();
            }

            if (program4 != program3 && program3 != ble) {
               program3.copyFrom(program4);
            }
         }

         resize();
         resizeShadow();
         if (noiseTextureEnabled) {
            setupNoiseTexture();
         }

         if (defaultTexture == null) {
            defaultTexture = ShadersTex.createDefaultTexture();
         }

         GlStateManager.pushMatrix();
         GlStateManager.rotate(-90.0F, 0.0F, 1.0F, 0.0F);
         preCelestialRotate();
         postCelestialRotate();
         GlStateManager.popMatrix();
         isShaderPackInitialized = true;
         loadEntityDataMap();
         resetDisplayLists();
         if (!flag) {
         }

         checkGLError("Shaders.init");
      }
   }

   private static void initDrawBuffers(Program program) {
      int value = GL11.glGetInteger(34852);
      Arrays.fill(program.getToggleColorTextures(), false);
      if (program == ProgramFinal) {
         program.setDrawBuffers((IntBuffer)null);
      } else if (program.getId() == 0) {
         if (program == ble) {
            program.setDrawBuffers(bol);
         } else {
            program.setDrawBuffers(bom);
         }
      } else {
         String text = program.getDrawBufSettings();
         if (text == null) {
            if (program != ble && program != blf && program != blg) {
               program.setDrawBuffers(boj);
               usedDrawBuffers = usedColorBuffers;
               Arrays.fill(program.getToggleColorTextures(), 0, usedColorBuffers, true);
            } else {
               program.setDrawBuffers(bok);
            }
         } else {
            IntBuffer intBuffer = program.getDrawBuffersBuffer();
            int value2 = text.length();
            usedDrawBuffers = Math.max(usedDrawBuffers, value2);
            value2 = Math.min(value2, value);
            program.setDrawBuffers(intBuffer);
            intBuffer.limit(value2);

            for (int value3 = 0; value3 < value2; value3++) {
               int value4 = getDrawBuffer(program, text, value3);
               intBuffer.put(value3, value4);
            }
         }
      }
   }

   private static int getDrawBuffer(Program program, String text, int value) {
      int value2 = 0;
      if (value < text.length()) {
         int value3 = text.charAt(value) - '0';
         if (program == ble) {
            if (value3 >= 0 && value3 <= 1) {
               value2 = value3 + 36064;
               usedShadowColorBuffers = Math.max(usedShadowColorBuffers, value3);
            }
         } else if (value3 >= 0 && value3 <= 7) {
            program.getToggleColorTextures()[value3] = true;
            value2 = value3 + 36064;
            usedColorAttachs = Math.max(usedColorAttachs, value3);
            usedColorBuffers = Math.max(usedColorBuffers, value3);
         }
      }

      return value2;
   }

   private static void updateToggleBuffers(Program program) {
      boolean[] flagArray = program.getToggleColorTextures();
      Boolean[] booleanValueArray = program.getBuffersFlip();

      for (int value = 0; value < booleanValueArray.length; value++) {
         Boolean booleanValue = booleanValueArray[value];
         if (booleanValue != null) {
            flagArray[value] = booleanValue;
         }
      }
   }

   public static void resetDisplayLists() {
      SMCLog.is("Reset model renderers");
      bhd++;
      SMCLog.is("Reset world renderers");
      minecraft.renderGlobal.loadRenderers();
   }

   private static void setupProgram(Program program, String text, String text2, String text3) {
      checkGLError("pre setupProgram");
      int value = ARBShaderObjects.glCreateProgramObjectARB();
      checkGLError("create");
      if (value != 0) {
         biw = false;
         bix = false;
         biy = false;
         int value2 = createVertShader(program, text);
         int value3 = createGeomShader(program, text2);
         int value4 = createFragShader(program, text3);
         checkGLError("create");
         if (value2 == 0 && value3 == 0 && value4 == 0) {
            ARBShaderObjects.glDeleteObjectARB(value);
            boolean flag = false;
            program.resetId();
         } else {
            if (value2 != 0) {
               ARBShaderObjects.glAttachObjectARB(value, value2);
               checkGLError("attach");
            }

            if (value3 != 0) {
               ARBShaderObjects.glAttachObjectARB(value, value3);
               checkGLError("attach");
               if (biz) {
                  ARBGeometryShader4.glProgramParameteriARB(value, 36315, 4);
                  ARBGeometryShader4.glProgramParameteriARB(value, 36316, 5);
                  ARBGeometryShader4.glProgramParameteriARB(value, 36314, progMaxVerticesOut);
                  checkGLError("arbGeometryShader4");
               }

               hasGeometryShaders = true;
            }

            if (value4 != 0) {
               ARBShaderObjects.glAttachObjectARB(value, value4);
               checkGLError("attach");
            }

            if (biw) {
               ARBVertexShader.glBindAttribLocationARB(value, biq, "mc_Entity");
               checkGLError("mc_Entity");
            }

            if (bix) {
               ARBVertexShader.glBindAttribLocationARB(value, bir, "mc_midTexCoord");
               checkGLError("mc_midTexCoord");
            }

            if (biy) {
               ARBVertexShader.glBindAttribLocationARB(value, bis, "at_tangent");
               checkGLError("at_tangent");
            }

            ARBShaderObjects.glLinkProgramARB(value);
            if (GL20.glGetProgrami(value, 35714) != 1) {
               SMCLog.severe("Error linking program: " + value + " (" + program.getName() + ")");
            }

            printLogInfo(value, program.getName());
            if (value2 != 0) {
               ARBShaderObjects.glDetachObjectARB(value, value2);
               ARBShaderObjects.glDeleteObjectARB(value2);
            }

            if (value3 != 0) {
               ARBShaderObjects.glDetachObjectARB(value, value3);
               ARBShaderObjects.glDeleteObjectARB(value3);
            }

            if (value4 != 0) {
               ARBShaderObjects.glDetachObjectARB(value, value4);
               ARBShaderObjects.glDeleteObjectARB(value4);
            }

            program.setId(value);
            program.setRef(value);
            useProgram(program);
            ARBShaderObjects.glValidateProgramARB(value);
            useProgram(bld);
            printLogInfo(value, program.getName());
            int value5 = GL20.glGetProgrami(value, 35715);
            if (value5 != 1) {
               String text4 = "\"";
               printChatAndLogError("[Shaders] Error: Invalid program " + text4 + program.getName() + text4);
               ARBShaderObjects.glDeleteObjectARB(value);
               boolean flag2 = false;
               program.resetId();
            }
         }
      }
   }

   private static int createVertShader(Program program, String text) {
      int value = ARBShaderObjects.glCreateShaderObjectARB(35633);
      if (value == 0) {
         return 0;
      }

      StringBuilder stringBuilder = new StringBuilder(131072);
      BufferedReader bufferedReader = null;

      try {
         bufferedReader = new BufferedReader(getShaderReader(text));
      } catch (Exception exception) {
         ARBShaderObjects.glDeleteObjectARB(value);
         return 0;
      }

      ShaderOption[] shaderOptionArray = getChangedOptions(shaderPackOptions);
      ArrayList list = new ArrayList();
      if (bufferedReader != null) {
         try {
            bufferedReader = ShaderPackParser.resolveIncludes(bufferedReader, text, bmx, 0, list, 0);
            MacroState macroState = new MacroState();

            while (true) {
               String text2 = bufferedReader.readLine();
               if (text2 == null) {
                  bufferedReader.close();
                  break;
               }

               text2 = applyOptions(text2, shaderOptionArray);
               stringBuilder.append(text2).append('\n');
               if (macroState.processLine(text2)) {
                  ShaderLine shaderLine = ShaderParser.parseLine(text2);
                  if (shaderLine != null) {
                     if (shaderLine.isAttribute("mc_Entity")) {
                        bit = true;
                        biw = true;
                     } else if (shaderLine.isAttribute("mc_midTexCoord")) {
                        biu = true;
                        bix = true;
                     } else if (shaderLine.isAttribute("at_tangent")) {
                        biv = true;
                        biy = true;
                     }

                     if (shaderLine.isConstInt("countInstances")) {
                        program.setCountInstances(shaderLine.getValueInt());
                        SMCLog.is("countInstances: " + program.getCountInstances());
                     }
                  }
               }
            }
         } catch (Exception exception2) {
            SMCLog.severe("Couldn't read " + text + "!");
            exception2.printStackTrace();
            ARBShaderObjects.glDeleteObjectARB(value);
            return 0;
         }
      }

      if (bnq) {
         saveShader(text, stringBuilder.toString());
      }

      ARBShaderObjects.a(value, stringBuilder);
      ARBShaderObjects.glCompileShaderARB(value);
      if (GL20.glGetShaderi(value, 35713) != 1) {
         SMCLog.severe("Error compiling vertex shader: " + text);
      }

      printShaderLogInfo(value, text, list);
      return value;
   }

   private static int createGeomShader(Program program, String text) {
      int value = ARBShaderObjects.glCreateShaderObjectARB(36313);
      if (value == 0) {
         return 0;
      }

      StringBuilder stringBuilder = new StringBuilder(131072);
      BufferedReader bufferedReader = null;

      try {
         bufferedReader = new BufferedReader(getShaderReader(text));
      } catch (Exception exception) {
         ARBShaderObjects.glDeleteObjectARB(value);
         return 0;
      }

      ShaderOption[] shaderOptionArray = getChangedOptions(shaderPackOptions);
      ArrayList list = new ArrayList();
      biz = false;
      progMaxVerticesOut = 3;
      if (bufferedReader != null) {
         try {
            bufferedReader = ShaderPackParser.resolveIncludes(bufferedReader, text, bmx, 0, list, 0);
            MacroState macroState = new MacroState();

            while (true) {
               String text2 = bufferedReader.readLine();
               if (text2 == null) {
                  bufferedReader.close();
                  break;
               }

               text2 = applyOptions(text2, shaderOptionArray);
               stringBuilder.append(text2).append('\n');
               if (macroState.processLine(text2)) {
                  ShaderLine shaderLine = ShaderParser.parseLine(text2);
                  if (shaderLine != null) {
                     if (shaderLine.isExtension("GL_ARB_geometry_shader4")) {
                        String text3 = OptiFineConfig.normalize(shaderLine.getValue());
                        if (text3.equals("enable") || text3.equals("require") || text3.equals("warn")) {
                           biz = true;
                        }
                     }

                     if (shaderLine.isConstInt("maxVerticesOut")) {
                        progMaxVerticesOut = shaderLine.getValueInt();
                     }
                  }
               }
            }
         } catch (Exception exception2) {
            SMCLog.severe("Couldn't read " + text + "!");
            exception2.printStackTrace();
            ARBShaderObjects.glDeleteObjectARB(value);
            return 0;
         }
      }

      if (bnq) {
         saveShader(text, stringBuilder.toString());
      }

      ARBShaderObjects.a(value, stringBuilder);
      ARBShaderObjects.glCompileShaderARB(value);
      if (GL20.glGetShaderi(value, 35713) != 1) {
         SMCLog.severe("Error compiling geometry shader: " + text);
      }

      printShaderLogInfo(value, text, list);
      return value;
   }

   private static int createFragShader(Program program, String text) {
      int value = ARBShaderObjects.glCreateShaderObjectARB(35632);
      if (value == 0) {
         return 0;
      }

      StringBuilder stringBuilder = new StringBuilder(131072);
      BufferedReader bufferedReader = null;

      try {
         bufferedReader = new BufferedReader(getShaderReader(text));
      } catch (Exception exception) {
         ARBShaderObjects.glDeleteObjectARB(value);
         return 0;
      }

      ShaderOption[] shaderOptionArray = getChangedOptions(shaderPackOptions);
      ArrayList list = new ArrayList();
      if (bufferedReader != null) {
         try {
            bufferedReader = ShaderPackParser.resolveIncludes(bufferedReader, text, bmx, 0, list, 0);
            MacroState macroState = new MacroState();

            while (true) {
               String text2 = bufferedReader.readLine();
               if (text2 == null) {
                  bufferedReader.close();
                  break;
               }

               text2 = applyOptions(text2, shaderOptionArray);
               stringBuilder.append(text2).append('\n');
               if (macroState.processLine(text2)) {
                  ShaderLine shaderLine = ShaderParser.parseLine(text2);
                  if (shaderLine != null) {
                     if (shaderLine.isUniform()) {
                        String text3 = shaderLine.getName();
                        int value2;
                        if ((value2 = ShaderParser.getShadowDepthIndex(text3)) >= 0) {
                           usedShadowDepthBuffers = Math.max(usedShadowDepthBuffers, value2 + 1);
                        } else if ((value2 = ShaderParser.getShadowColorIndex(text3)) >= 0) {
                           usedShadowColorBuffers = Math.max(usedShadowColorBuffers, value2 + 1);
                        } else if ((value2 = ShaderParser.getDepthIndex(text3)) >= 0) {
                           usedDepthBuffers = Math.max(usedDepthBuffers, value2 + 1);
                        } else if (text3.equals("gdepth") && gbuffersFormat[1] == 6408) {
                           gbuffersFormat[1] = 34836;
                        } else if ((value2 = ShaderParser.getColorIndex(text3)) >= 0) {
                           usedColorBuffers = Math.max(usedColorBuffers, value2 + 1);
                        } else if (text3.equals("centerDepthSmooth")) {
                           bik = true;
                        }
                     } else if (shaderLine.isConstInt("shadowMapResolution") || shaderLine.isProperty("SHADOWRES")) {
                        spShadowMapWidth = spShadowMapHeight = shaderLine.getValueInt();
                        shadowMapWidth = shadowMapHeight = Math.round(spShadowMapWidth * bme);
                        SMCLog.is("Shadow map resolution: " + spShadowMapWidth);
                     } else if (shaderLine.isConstFloat("shadowMapFov") || shaderLine.isProperty("SHADOWFOV")) {
                        shadowMapFOV = shaderLine.getValueFloat();
                        shadowMapIsOrtho = false;
                        SMCLog.is("Shadow map field of view: " + shadowMapFOV);
                     } else if (shaderLine.isConstFloat("shadowDistance") || shaderLine.isProperty("SHADOWHPL")) {
                        shadowMapHalfPlane = shaderLine.getValueFloat();
                        shadowMapIsOrtho = true;
                        SMCLog.is("Shadow map distance: " + shadowMapHalfPlane);
                     } else if (shaderLine.isConstFloat("shadowDistanceRenderMul")) {
                        shadowDistanceRenderMul = shaderLine.getValueFloat();
                        SMCLog.is("Shadow distance render mul: " + shadowDistanceRenderMul);
                     } else if (shaderLine.isConstFloat("shadowIntervalSize")) {
                        shadowIntervalSize = shaderLine.getValueFloat();
                        SMCLog.is("Shadow map interval size: " + shadowIntervalSize);
                     } else if (shaderLine.isConstBool("generateShadowMipmap", true)) {
                        Arrays.fill(shadowMipmapEnabled, true);
                        SMCLog.is("Generate shadow mipmap");
                     } else if (shaderLine.isConstBool("generateShadowColorMipmap", true)) {
                        Arrays.fill(shadowColorMipmapEnabled, true);
                        SMCLog.is("Generate shadow color mipmap");
                     } else if (shaderLine.isConstBool("shadowHardwareFiltering", true)) {
                        Arrays.fill(shadowHardwareFilteringEnabled, true);
                        SMCLog.is("Hardware shadow filtering enabled.");
                     } else if (shaderLine.isConstBool("shadowHardwareFiltering0", true)) {
                        shadowHardwareFilteringEnabled[0] = true;
                        SMCLog.is("shadowHardwareFiltering0");
                     } else if (shaderLine.isConstBool("shadowHardwareFiltering1", true)) {
                        shadowHardwareFilteringEnabled[1] = true;
                        SMCLog.is("shadowHardwareFiltering1");
                     } else if (shaderLine.isConstBool("shadowtex0Mipmap", "shadowtexMipmap", true)) {
                        shadowMipmapEnabled[0] = true;
                        SMCLog.is("shadowtex0Mipmap");
                     } else if (shaderLine.isConstBool("shadowtex1Mipmap", true)) {
                        shadowMipmapEnabled[1] = true;
                        SMCLog.is("shadowtex1Mipmap");
                     } else if (shaderLine.isConstBool("shadowcolor0Mipmap", "shadowColor0Mipmap", true)) {
                        shadowColorMipmapEnabled[0] = true;
                        SMCLog.is("shadowcolor0Mipmap");
                     } else if (shaderLine.isConstBool("shadowcolor1Mipmap", "shadowColor1Mipmap", true)) {
                        shadowColorMipmapEnabled[1] = true;
                        SMCLog.is("shadowcolor1Mipmap");
                     } else if (shaderLine.isConstBool("shadowtex0Nearest", "shadowtexNearest", "shadow0MinMagNearest", true)) {
                        shadowFilterNearest[0] = true;
                        SMCLog.is("shadowtex0Nearest");
                     } else if (shaderLine.isConstBool("shadowtex1Nearest", "shadow1MinMagNearest", true)) {
                        shadowFilterNearest[1] = true;
                        SMCLog.is("shadowtex1Nearest");
                     } else if (shaderLine.isConstBool("shadowcolor0Nearest", "shadowColor0Nearest", "shadowColor0MinMagNearest", true)) {
                        shadowColorFilterNearest[0] = true;
                        SMCLog.is("shadowcolor0Nearest");
                     } else if (shaderLine.isConstBool("shadowcolor1Nearest", "shadowColor1Nearest", "shadowColor1MinMagNearest", true)) {
                        shadowColorFilterNearest[1] = true;
                        SMCLog.is("shadowcolor1Nearest");
                     } else if (shaderLine.isConstFloat("wetnessHalflife") || shaderLine.isProperty("WETNESSHL")) {
                        wetnessHalfLife = shaderLine.getValueFloat();
                        SMCLog.is("Wetness halflife: " + wetnessHalfLife);
                     } else if (shaderLine.isConstFloat("drynessHalflife") || shaderLine.isProperty("DRYNESSHL")) {
                        drynessHalfLife = shaderLine.getValueFloat();
                        SMCLog.is("Dryness halflife: " + drynessHalfLife);
                     } else if (shaderLine.isConstFloat("eyeBrightnessHalflife")) {
                        bia = shaderLine.getValueFloat();
                        SMCLog.is("Eye brightness halflife: " + bia);
                     } else if (shaderLine.isConstFloat("centerDepthHalflife")) {
                        bij = shaderLine.getValueFloat();
                        SMCLog.is("Center depth halflife: " + bij);
                     } else if (shaderLine.isConstFloat("sunPathRotation")) {
                        bnv = shaderLine.getValueFloat();
                        SMCLog.is("Sun path rotation: " + bnv);
                     } else if (shaderLine.isConstFloat("ambientOcclusionLevel")) {
                        bnu = OptiFineConfig.limit(shaderLine.getValueFloat(), 0.0F, 1.0F);
                        SMCLog.is("AO Level: " + bnu);
                     } else if (shaderLine.isConstInt("superSamplingLevel")) {
                        int value3 = shaderLine.getValueInt();
                        if (value3 > 1) {
                           SMCLog.is("Super sampling level: " + value3 + "x");
                           bil = value3;
                        } else {
                           bil = 1;
                        }
                     } else if (shaderLine.isConstInt("noiseTextureResolution")) {
                        noiseTextureResolution = shaderLine.getValueInt();
                        noiseTextureEnabled = true;
                        SMCLog.is("Noise texture enabled");
                        SMCLog.is("Noise texture resolution: " + noiseTextureResolution);
                     } else if (shaderLine.isConstIntSuffix("Format")) {
                        String text4 = StrUtils.removeSuffix(shaderLine.getName(), "Format");
                        String text5 = shaderLine.getValue();
                        int value4 = getBufferIndexFromString(text4);
                        int value5 = getTextureFormatFromString(text5);
                        if (value4 >= 0 && value5 != 0) {
                           gbuffersFormat[value4] = value5;
                           SMCLog.info("%s format: %s", text4, text5);
                        }
                     } else if (shaderLine.isConstBoolSuffix("Clear", false)) {
                        if (ShaderParser.isComposite(text) || ShaderParser.isDeferred(text)) {
                           String text6 = StrUtils.removeSuffix(shaderLine.getName(), "Clear");
                           int value6 = getBufferIndexFromString(text6);
                           if (value6 >= 0) {
                              bla[value6] = false;
                              SMCLog.info("%s clear disabled", text6);
                           }
                        }
                     } else if (shaderLine.isConstVec4Suffix("ClearColor")) {
                        if (ShaderParser.isComposite(text) || ShaderParser.isDeferred(text)) {
                           String text7 = StrUtils.removeSuffix(shaderLine.getName(), "ClearColor");
                           int value7 = getBufferIndexFromString(text7);
                           if (value7 >= 0) {
                              m m = shaderLine.getValueVec4();
                              if (m != null) {
                                 blb[value7] = m;
                                 SMCLog.info("%s clear color: %s %s %s %s", text7, m.aBz(), m.aBA(), m.aBB(), m.aUn());
                              } else {
                                 SMCLog.warning("Invalid color value: " + shaderLine.getValue());
                              }
                           }
                        }
                     } else if (shaderLine.isProperty("GAUX4FORMAT", "RGBA32F")) {
                        gbuffersFormat[7] = 34836;
                        SMCLog.is("gaux4 format : RGB32AF");
                     } else if (shaderLine.isProperty("GAUX4FORMAT", "RGB32F")) {
                        gbuffersFormat[7] = 34837;
                        SMCLog.is("gaux4 format : RGB32F");
                     } else if (shaderLine.isProperty("GAUX4FORMAT", "RGB16")) {
                        gbuffersFormat[7] = 32852;
                        SMCLog.is("gaux4 format : RGB16");
                     } else if (shaderLine.isConstBoolSuffix("MipmapEnabled", true)) {
                        if (ShaderParser.isComposite(text) || ShaderParser.isDeferred(text) || ShaderParser.isFinal(text)) {
                           String text8 = StrUtils.removeSuffix(shaderLine.getName(), "MipmapEnabled");
                           int value8 = getBufferIndexFromString(text8);
                           if (value8 >= 0) {
                              int value9 = program.getCompositeMipmapSetting();
                              value9 |= 1 << value8;
                              program.setCompositeMipmapSetting(value9);
                              SMCLog.info("%s mipmap enabled", text8);
                           }
                        }
                     } else if (shaderLine.isProperty("DRAWBUFFERS")) {
                        String text9 = shaderLine.getValue();
                        if (ShaderParser.isValidDrawBuffers(text9)) {
                           program.setDrawBufSettings(text9);
                        } else {
                           SMCLog.warning("Invalid draw buffers: " + text9);
                        }
                     }
                  }
               }
            }
         } catch (Exception exception2) {
            SMCLog.severe("Couldn't read " + text + "!");
            exception2.printStackTrace();
            ARBShaderObjects.glDeleteObjectARB(value);
            return 0;
         }
      }

      if (bnq) {
         saveShader(text, stringBuilder.toString());
      }

      ARBShaderObjects.a(value, stringBuilder);
      ARBShaderObjects.glCompileShaderARB(value);
      if (GL20.glGetShaderi(value, 35713) != 1) {
         SMCLog.severe("Error compiling fragment shader: " + text);
      }

      printShaderLogInfo(value, text, list);
      return value;
   }

   private static Reader getShaderReader(String text) {
      return new InputStreamReader(bmx.getResourceAsStream(text));
   }

   public static void saveShader(String text, String text2) {
      try {
         File file = new File(shaderPacksDir, "debug/" + text);
         file.getParentFile().mkdirs();
         OptiFineConfig.writeFile(file, text2);
      } catch (IOException iOException) {
         OptiFineConfig.warn("Error saving: " + text);
         iOException.printStackTrace();
      }
   }

   private static void clearDirectory(File file) {
      if (file.exists() && file.isDirectory()) {
         File[] fileArray = file.listFiles();
         if (fileArray != null) {
            for (File file2 : fileArray) {
               if (file2.isDirectory()) {
                  clearDirectory(file2);
               }

               file2.delete();
            }
         }
      }
   }

   private static boolean printLogInfo(int value, String text) {
      IntBuffer intBuffer = BufferUtils.createIntBuffer(1);
      ARBShaderObjects.c(value, 35716, intBuffer);
      int value2 = intBuffer.get();
      if (value2 > 1) {
         ByteBuffer byteBuffer = BufferUtils.createByteBuffer(value2);
         intBuffer.flip();
         ARBShaderObjects.a(value, intBuffer, byteBuffer);
         byte[] byteValueArray = new byte[value2];
         byteBuffer.get(byteValueArray);
         if (byteValueArray[value2 - 1] == 0) {
            byteValueArray[value2 - 1] = 10;
         }

         String text2 = new String(byteValueArray, Charsets.US_ASCII);
         text2 = StrUtils.trim(text2, " \n\r\t");
         SMCLog.is("Info log: " + text + "\n" + text2);
         return false;
      } else {
         return true;
      }
   }

   private static boolean printShaderLogInfo(int value, String text, List<String> list) {
      IntBuffer intBuffer = BufferUtils.createIntBuffer(1);
      int value2 = GL20.glGetShaderi(value, 35716);
      if (value2 <= 1) {
         return true;
      }

      for (int value3 = 0; value3 < list.size(); value3++) {
         String text2 = (String)list.get(value3);
         SMCLog.is("File: " + (value3 + 1) + " = " + text2);
      }

      String text3 = GL20.glGetShaderInfoLog(value, value2);
      text3 = StrUtils.trim(text3, " \n\r\t");
      SMCLog.is("Shader info log: " + text + "\n" + text3);
      return false;
   }

   public static void setDrawBuffers(IntBuffer intBuffer) {
      if (intBuffer == null) {
         intBuffer = bol;
      }

      if (activeDrawBuffers != intBuffer) {
         activeDrawBuffers = intBuffer;
         GL20.glDrawBuffers(intBuffer);
         checkGLError("setDrawBuffers");
      }
   }

   public static void useProgram(Program program) {
      checkGLError("pre-useProgram");
      if (bhm) {
         program = ble;
      } else if (bhn) {
         program = blw;
      }

      if (activeProgram != program) {
         updateAlphaBlend(activeProgram, program);
         activeProgram = program;
         int value = program.getId();
         activeProgramID = value;
         ARBShaderObjects.glUseProgramObjectARB(value);
         if (checkGLError("useProgram") != 0) {
            program.setId(0);
            value = program.getId();
            activeProgramID = value;
            ARBShaderObjects.glUseProgramObjectARB(value);
         }

         shaderUniforms.setProgram(value);
         if (bnj != null) {
            bnj.setProgram(value);
         }

         if (value != 0) {
            IntBuffer intBuffer = program.getDrawBuffers();
            if (bhl) {
               setDrawBuffers(intBuffer);
            }

            activeCompositeMipmapSetting = program.getCompositeMipmapSetting();
            switch (program.getProgramStage()) {
               case GBUFFERS:
                  setProgramUniform1i(uniform_texture, 0);
                  setProgramUniform1i(uniform_lightmap, 1);
                  setProgramUniform1i(uniform_normals, 2);
                  setProgramUniform1i(uniform_specular, 3);
                  setProgramUniform1i(uniform_shadow, waterShadowEnabled ? 5 : 4);
                  setProgramUniform1i(uniform_watershadow, 4);
                  setProgramUniform1i(uniform_shadowtex0, 4);
                  setProgramUniform1i(uniform_shadowtex1, 5);
                  setProgramUniform1i(uniform_depthtex0, 6);
                  if (bnf != null || hasDeferredPrograms) {
                     setProgramUniform1i(bja, 7);
                     setProgramUniform1i(bjb, 8);
                     setProgramUniform1i(bjc, 9);
                     setProgramUniform1i(bjd, 10);
                  }

                  setProgramUniform1i(uniform_depthtex1, 11);
                  setProgramUniform1i(uniform_shadowcolor, 13);
                  setProgramUniform1i(uniform_shadowcolor0, 13);
                  setProgramUniform1i(uniform_shadowcolor1, 14);
                  setProgramUniform1i(uniform_noisetex, 15);
                  break;
               case DEFERRED:
               case COMPOSITE:
                  setProgramUniform1i(uniform_gcolor, 0);
                  setProgramUniform1i(uniform_gdepth, 1);
                  setProgramUniform1i(uniform_gnormal, 2);
                  setProgramUniform1i(uniform_composite, 3);
                  setProgramUniform1i(bja, 7);
                  setProgramUniform1i(bjb, 8);
                  setProgramUniform1i(bjc, 9);
                  setProgramUniform1i(bjd, 10);
                  setProgramUniform1i(bje, 0);
                  setProgramUniform1i(bjf, 1);
                  setProgramUniform1i(bjg, 2);
                  setProgramUniform1i(bjh, 3);
                  setProgramUniform1i(bji, 7);
                  setProgramUniform1i(bjj, 8);
                  setProgramUniform1i(bjk, 9);
                  setProgramUniform1i(bjl, 10);
                  setProgramUniform1i(uniform_shadow, waterShadowEnabled ? 5 : 4);
                  setProgramUniform1i(uniform_watershadow, 4);
                  setProgramUniform1i(uniform_shadowtex0, 4);
                  setProgramUniform1i(uniform_shadowtex1, 5);
                  setProgramUniform1i(bjm, 6);
                  setProgramUniform1i(uniform_depthtex0, 6);
                  setProgramUniform1i(uniform_depthtex1, 11);
                  setProgramUniform1i(bjn, 12);
                  setProgramUniform1i(uniform_shadowcolor, 13);
                  setProgramUniform1i(uniform_shadowcolor0, 13);
                  setProgramUniform1i(uniform_shadowcolor1, 14);
                  setProgramUniform1i(uniform_noisetex, 15);
                  break;
               case SHADOW:
                  setProgramUniform1i(bjo, 0);
                  setProgramUniform1i(uniform_texture, 0);
                  setProgramUniform1i(uniform_lightmap, 1);
                  setProgramUniform1i(uniform_normals, 2);
                  setProgramUniform1i(uniform_specular, 3);
                  setProgramUniform1i(uniform_shadow, waterShadowEnabled ? 5 : 4);
                  setProgramUniform1i(uniform_watershadow, 4);
                  setProgramUniform1i(uniform_shadowtex0, 4);
                  setProgramUniform1i(uniform_shadowtex1, 5);
                  if (bnf != null) {
                     setProgramUniform1i(bja, 7);
                     setProgramUniform1i(bjb, 8);
                     setProgramUniform1i(bjc, 9);
                     setProgramUniform1i(bjd, 10);
                  }

                  setProgramUniform1i(uniform_shadowcolor, 13);
                  setProgramUniform1i(uniform_shadowcolor0, 13);
                  setProgramUniform1i(uniform_shadowcolor1, 14);
                  setProgramUniform1i(uniform_noisetex, 15);
            }

            ItemStack stack = minecraft.thePlayer != null ? minecraft.thePlayer.getHeldItem() : null;
            Item item = stack != null ? stack.getItem() : null;
            int value2 = -1;
            Block block = null;
            if (item != null) {
               value2 = Item.itemRegistry.getIDForObject(item);
               block = Block.blockRegistry.getObjectById(value2);
               value2 = ItemAliases.getItemAliasId(value2);
            }

            int value3 = block != null ? block.getLightValue() : 0;
            setProgramUniform1i(bjp, value2);
            setProgramUniform1i(bjq, value3);
            setProgramUniform1i(bjt, bip ? bnx : 0);
            setProgramUniform1f(bju, bip ? bny : 0.0F);
            setProgramUniform3f(bjv, bnz, fogColorG, fogColorB);
            setProgramUniform3f(bjw, skyColorR, skyColorG, skyColorB);
            setProgramUniform1i(bjx, (int)(worldTime % 24000L));
            setProgramUniform1i(bjy, (int)(worldTime / 24000L));
            setProgramUniform1i(bjz, moonPhase);
            setProgramUniform1i(uniform_frameCounter, frameCounter);
            setProgramUniform1f(uniform_frameTime, frameTime);
            setProgramUniform1f(uniform_frameTimeCounter, frameTimeCounter);
            setProgramUniform1f(uniform_sunAngle, sunAngle);
            setProgramUniform1f(uniform_shadowAngle, shadowAngle);
            setProgramUniform1f(uniform_rainStrength, rainStrength);
            setProgramUniform1f(uniform_aspectRatio, (float)bhg / bhh);
            setProgramUniform1f(uniform_viewWidth, bhg);
            setProgramUniform1f(uniform_viewHeight, bhh);
            setProgramUniform1f(uniform_near, 0.05F);
            setProgramUniform1f(uniform_far, minecraft.gameSettings.renderDistanceChunks * 16);
            setProgramUniform3f(uniform_sunPosition, bhx[0], bhx[1], bhx[2]);
            setProgramUniform3f(uniform_moonPosition, bhy[0], bhy[1], bhy[2]);
            setProgramUniform3f(uniform_shadowLightPosition, bhz[0], bhz[1], bhz[2]);
            setProgramUniform3f(uniform_upPosition, upPosition[0], upPosition[1], upPosition[2]);
            setProgramUniform3f(uniform_previousCameraPosition, (float)bkq, (float)bkr, (float)bks);
            setProgramUniform3f(uniform_cameraPosition, (float)bkt, (float)bku, (float)bkv);
            setProgramUniformMatrix4ARB(uniform_gbufferModelView, false, modelView);
            setProgramUniformMatrix4ARB(uniform_gbufferModelViewInverse, false, modelViewInverse);
            setProgramUniformMatrix4ARB(uniform_gbufferPreviousProjection, false, bob);
            setProgramUniformMatrix4ARB(uniform_gbufferProjection, false, projection);
            setProgramUniformMatrix4ARB(uniform_gbufferProjectionInverse, false, projectionInverse);
            setProgramUniformMatrix4ARB(uniform_gbufferPreviousModelView, false, boc);
            if (usedShadowDepthBuffers > 0) {
               setProgramUniformMatrix4ARB(uniform_shadowProjection, false, shadowProjection);
               setProgramUniformMatrix4ARB(uniform_shadowProjectionInverse, false, shadowProjectionInverse);
               setProgramUniformMatrix4ARB(uniform_shadowModelView, false, shadowModelView);
               setProgramUniformMatrix4ARB(bka, false, boa);
            }

            setProgramUniform1f(bkb, wetness);
            setProgramUniform1f(bkc, big);
            setProgramUniform2i(bkd, bid & 65535, bid >> 16);
            setProgramUniform2i(bke, Math.round(bie), Math.round(bif));
            setProgramUniform2i(bkf, terrainTextureSize[0], terrainTextureSize[1]);
            setProgramUniform1i(bkg, terrainIconSize);
            setProgramUniform1i(bkh, bic);
            setProgramUniform1f(bki, bim);
            setProgramUniform1f(bkj, bin);
            setProgramUniform1f(bkk, minecraft.gameSettings.gammaSetting);
            setProgramUniform1i(bkl, minecraft.gameSettings.hideGUI ? 1 : 0);
            setProgramUniform1f(bkm, bii);
            setProgramUniform2i(bkn, atlasSizeX, atlasSizeY);
            if (bnj != null) {
               bnj.update();
            }

            checkGLError("end useProgram");
         }
      }
   }

   private static void updateAlphaBlend(Program program, Program program2) {
      if (program.getAlphaState() != null) {
         GlStateManager.Sh();
      }

      if (program.getBlendState() != null) {
         GlStateManager.Sj();
      }

      GlAlphaState glAlphaState = program2.getAlphaState();
      if (glAlphaState != null) {
         GlStateManager.a(glAlphaState);
      }

      BlendState blendState = program2.getBlendState();
      if (blendState != null) {
         GlStateManager.a(blendState);
      }
   }

   private static void setProgramUniform1i(ShaderUniform1i shaderUniform1i, int value) {
      shaderUniform1i.setValue(value);
   }

   private static void setProgramUniform2i(ShaderUniform2i shaderUniform2i, int value, int value2) {
      shaderUniform2i.setValue(value, value2);
   }

   private static void setProgramUniform1f(ShaderUniform1f shaderUniform1f, float floatValue) {
      shaderUniform1f.setValue(floatValue);
   }

   private static void setProgramUniform3f(ShaderUniform3f shaderUniform3f, float floatValue, float floatValue2, float floatValue3) {
      shaderUniform3f.setValue(floatValue, floatValue2, floatValue3);
   }

   private static void setProgramUniformMatrix4ARB(ShaderUniformM4 shaderUniformM4, boolean flag, FloatBuffer floatBuffer) {
      shaderUniformM4.setValue(flag, floatBuffer);
   }

   public static int getBufferIndexFromString(String text) {
      return text.equals("colortex0") || text.equals("gcolor")
         ? 0
         : (
            text.equals("colortex1") || text.equals("gdepth")
               ? 1
               : (
                  text.equals("colortex2") || text.equals("gnormal")
                     ? 2
                     : (
                        text.equals("colortex3") || text.equals("composite")
                           ? 3
                           : (
                              text.equals("colortex4") || text.equals("gaux1")
                                 ? 4
                                 : (
                                    text.equals("colortex5") || text.equals("gaux2")
                                       ? 5
                                       : (
                                          !text.equals("colortex6") && !text.equals("gaux3")
                                             ? (!text.equals("colortex7") && !text.equals("gaux4") ? -1 : 7)
                                             : 6
                                       )
                                 )
                           )
                     )
               )
         );
   }

   private static int getTextureFormatFromString(String text) {
      text = text.trim();

      for (int value = 0; value < bop.length; value++) {
         String text2 = bop[value];
         if (text.equals(text2)) {
            return boq[value];
         }
      }

      return 0;
   }

   private static void setupNoiseTexture() {
      if (noiseTexture == null && bni != null) {
         noiseTexture = loadCustomTexture(15, bni);
      }

      if (noiseTexture == null) {
         noiseTexture = new HFNoiseTexture(noiseTextureResolution, noiseTextureResolution);
      }
   }

   private static void loadEntityDataMap() {
      boo = new IdentityHashMap<>(300);
      if (boo.isEmpty()) {
         for (ResourceLocation location : Block.blockRegistry.getKeys()) {
            Block block = Block.blockRegistry.getObject(location);
            int value = Block.blockRegistry.getIDForObject(block);
            boo.put(block, value);
         }
      }

      BufferedReader bufferedReader = null;

      try {
         bufferedReader = new BufferedReader(new InputStreamReader(bmx.getResourceAsStream("/mc_Entity_x.txt")));
      } catch (Exception exception) {
      }

      if (bufferedReader != null) {
         String text;
         try {
            while ((text = bufferedReader.readLine()) != null) {
               Matcher matcher = bor.matcher(text);
               if (matcher.matches()) {
                  String text2 = matcher.group(1);
                  String text3 = matcher.group(2);
                  int value2 = Integer.parseInt(text3);
                  Block block2 = Block.getBlockFromName(text2);
                  if (block2 != null) {
                     boo.put(block2, value2);
                  } else {
                     SMCLog.warning("Unknown block name %s", text2);
                  }
               } else {
                  SMCLog.warning("unmatched %s\n", text);
               }
            }
         } catch (Exception exception2) {
            SMCLog.warning("Error parsing mc_Entity_x.txt");
         }
      }

      if (bufferedReader != null) {
         try {
            bufferedReader.close();
         } catch (Exception exception3) {
         }
      }
   }

   private static IntBuffer fillIntBufferZero(IntBuffer intBuffer) {
      int value = intBuffer.limit();

      for (int value2 = intBuffer.position(); value2 < value; value2++) {
         intBuffer.put(value2, 0);
      }

      return intBuffer;
   }

   public static void uninit() {
      if (isShaderPackInitialized) {
         checkGLError("Shaders.uninit pre");

         for (Program program : ProgramsAll) {
            if (program.getRef() != 0) {
               ARBShaderObjects.glDeleteObjectARB(program.getRef());
               checkGLError("del programRef");
            }

            program.setRef(0);
            program.setId(0);
            program.setDrawBufSettings(null);
            program.setDrawBuffers((IntBuffer)null);
            program.setCompositeMipmapSetting(0);
         }

         hasDeferredPrograms = false;
         if (dfb != 0) {
            EXTFramebufferObject.glDeleteFramebuffersEXT(dfb);
            dfb = 0;
            checkGLError("del dfb");
         }

         if (sfb != 0) {
            EXTFramebufferObject.glDeleteFramebuffersEXT(sfb);
            sfb = 0;
            checkGLError("del sfb");
         }

         if (bog != null) {
            GlStateManager.b(bog);
            fillIntBufferZero(bog);
            checkGLError("del dfbDepthTextures");
         }

         if (bof != null) {
            GlStateManager.b(bof);
            fillIntBufferZero(bof);
            checkGLError("del dfbTextures");
         }

         if (boi != null) {
            GlStateManager.b(boi);
            fillIntBufferZero(boi);
            checkGLError("del shadow depth");
         }

         if (boh != null) {
            GlStateManager.b(boh);
            fillIntBufferZero(boh);
            checkGLError("del shadow color");
         }

         if (boj != null) {
            fillIntBufferZero(boj);
         }

         if (noiseTexture != null) {
            noiseTexture.deleteTexture();
            noiseTexture = null;
         }

         SMCLog.is("Uninit");
         bky = 0;
         shouldSkipDefaultShadow = false;
         isShaderPackInitialized = false;
         checkGLError("Shaders.uninit");
      }
   }

   public static void scheduleResize() {
      bhf = 0;
   }

   public static void scheduleResizeShadow() {
      bkz = true;
   }

   private static void resize() {
      bhe = minecraft.displayWidth;
      bhf = minecraft.displayHeight;
      bhg = Math.round(bhe * bmd);
      bhh = Math.round(bhf * bmd);
      setupFrameBuffer();
   }

   private static void resizeShadow() {
      bkz = false;
      shadowMapWidth = Math.round(spShadowMapWidth * bme);
      shadowMapHeight = Math.round(spShadowMapHeight * bme);
      setupShadowFrameBuffer();
   }

   private static void setupFrameBuffer() {
      if (dfb != 0) {
         EXTFramebufferObject.glDeleteFramebuffersEXT(dfb);
         GlStateManager.b(bog);
         GlStateManager.b(bof);
      }

      dfb = EXTFramebufferObject.glGenFramebuffersEXT();
      GL11.glGenTextures(bog.clear().limit(usedDepthBuffers));
      GL11.glGenTextures(bof.clear().limit(16));
      bog.position(0);
      bof.position(0);
      EXTFramebufferObject.glBindFramebufferEXT(36160, dfb);
      GL20.glDrawBuffers(0);
      GL11.glReadBuffer(0);

      for (int value = 0; value < usedDepthBuffers; value++) {
         GlStateManager.bindTexture(bog.get(value));
         GL11.glTexParameteri(3553, 10242, 33071);
         GL11.glTexParameteri(3553, 10243, 33071);
         GL11.glTexParameteri(3553, 10241, 9728);
         GL11.glTexParameteri(3553, 10240, 9728);
         GL11.glTexParameteri(3553, 34891, 6409);
         GL11.glTexImage2D(3553, 0, 6402, bhg, bhh, 0, 6402, 5126, (ByteBuffer)null);
      }

      EXTFramebufferObject.glFramebufferTexture2DEXT(36160, 36096, 3553, bog.get(0), 0);
      GL20.glDrawBuffers(boj);
      GL11.glReadBuffer(0);
      checkGLError("FT d");

      for (int value2 = 0; value2 < usedColorBuffers; value2++) {
         GlStateManager.bindTexture(bon.getA(value2));
         GL11.glTexParameteri(3553, 10242, 33071);
         GL11.glTexParameteri(3553, 10243, 33071);
         GL11.glTexParameteri(3553, 10241, 9729);
         GL11.glTexParameteri(3553, 10240, 9729);
         GL11.glTexImage2D(3553, 0, gbuffersFormat[value2], bhg, bhh, 0, getPixelFormat(gbuffersFormat[value2]), 33639, (ByteBuffer)null);
         EXTFramebufferObject.glFramebufferTexture2DEXT(36160, 36064 + value2, 3553, bon.getA(value2), 0);
         checkGLError("FT c");
      }

      for (int value3 = 0; value3 < usedColorBuffers; value3++) {
         GlStateManager.bindTexture(bon.getB(value3));
         GL11.glTexParameteri(3553, 10242, 33071);
         GL11.glTexParameteri(3553, 10243, 33071);
         GL11.glTexParameteri(3553, 10241, 9729);
         GL11.glTexParameteri(3553, 10240, 9729);
         GL11.glTexImage2D(3553, 0, gbuffersFormat[value3], bhg, bhh, 0, getPixelFormat(gbuffersFormat[value3]), 33639, (ByteBuffer)null);
         checkGLError("FT ca");
      }

      int value4 = EXTFramebufferObject.glCheckFramebufferStatusEXT(36160);
      if (value4 == 36058) {
         printChatAndLogError("[Shaders] Error: Failed framebuffer incomplete formats");

         for (int value5 = 0; value5 < usedColorBuffers; value5++) {
            GlStateManager.bindTexture(bon.getA(value5));
            GL11.glTexImage2D(3553, 0, 6408, bhg, bhh, 0, 32993, 33639, (ByteBuffer)null);
            EXTFramebufferObject.glFramebufferTexture2DEXT(36160, 36064 + value5, 3553, bon.getA(value5), 0);
            checkGLError("FT c");
         }

         value4 = EXTFramebufferObject.glCheckFramebufferStatusEXT(36160);
         if (value4 == 36053) {
            SMCLog.is("complete");
         }
      }

      GlStateManager.bindTexture(0);
      if (value4 != 36053) {
         printChatAndLogError("[Shaders] Error: Failed creating framebuffer! (Status " + value4 + ")");
      } else {
         SMCLog.is("Framebuffer created.");
      }
   }

   private static int getPixelFormat(int value) {
      switch (value) {
         case 33333:
         case 33334:
         case 33339:
         case 33340:
         case 36208:
         case 36209:
         case 36226:
         case 36227:
            return 36251;
         default:
            return 32993;
      }
   }

   private static void setupShadowFrameBuffer() {
      if (usedShadowDepthBuffers != 0) {
         if (sfb != 0) {
            EXTFramebufferObject.glDeleteFramebuffersEXT(sfb);
            GlStateManager.b(boi);
            GlStateManager.b(boh);
         }

         sfb = EXTFramebufferObject.glGenFramebuffersEXT();
         EXTFramebufferObject.glBindFramebufferEXT(36160, sfb);
         GL11.glDrawBuffer(0);
         GL11.glReadBuffer(0);
         GL11.glGenTextures(boi.clear().limit(usedShadowDepthBuffers));
         GL11.glGenTextures(boh.clear().limit(usedShadowColorBuffers));
         boi.position(0);
         boh.position(0);

         for (int value = 0; value < usedShadowDepthBuffers; value++) {
            GlStateManager.bindTexture(boi.get(value));
            GL11.glTexParameterf(3553, 10242, 33071.0F);
            GL11.glTexParameterf(3553, 10243, 33071.0F);
            int value2 = shadowFilterNearest[value] ? 9728 : 9729;
            GL11.glTexParameteri(3553, 10241, value2);
            GL11.glTexParameteri(3553, 10240, value2);
            if (shadowHardwareFilteringEnabled[value]) {
               GL11.glTexParameteri(3553, 34892, 34894);
            }

            GL11.glTexImage2D(3553, 0, 6402, shadowMapWidth, shadowMapHeight, 0, 6402, 5126, (ByteBuffer)null);
         }

         EXTFramebufferObject.glFramebufferTexture2DEXT(36160, 36096, 3553, boi.get(0), 0);
         checkGLError("FT sd");

         for (int value3 = 0; value3 < usedShadowColorBuffers; value3++) {
            GlStateManager.bindTexture(boh.get(value3));
            GL11.glTexParameterf(3553, 10242, 33071.0F);
            GL11.glTexParameterf(3553, 10243, 33071.0F);
            int value4 = shadowColorFilterNearest[value3] ? 9728 : 9729;
            GL11.glTexParameteri(3553, 10241, value4);
            GL11.glTexParameteri(3553, 10240, value4);
            GL11.glTexImage2D(3553, 0, 6408, shadowMapWidth, shadowMapHeight, 0, 32993, 33639, (ByteBuffer)null);
            EXTFramebufferObject.glFramebufferTexture2DEXT(36160, 36064 + value3, 3553, boh.get(value3), 0);
            checkGLError("FT sc");
         }

         GlStateManager.bindTexture(0);
         if (usedShadowColorBuffers > 0) {
            GL20.glDrawBuffers(bok);
         }

         int value5 = EXTFramebufferObject.glCheckFramebufferStatusEXT(36160);
         if (value5 != 36053) {
            printChatAndLogError("[Shaders] Error: Failed creating shadow framebuffer! (Status " + value5 + ")");
         } else {
            SMCLog.is("Shadow framebuffer created.");
         }
      }
   }

   public static void beginRender(Minecraft mc, float floatValue, long longValue) {
      checkGLError("pre beginRender");
      checkWorldChanged(minecraft.theWorld);
      minecraft = mc;
      minecraft.mcProfiler.ff("init");
      entityRenderer = minecraft.entityRenderer;
      if (!isShaderPackInitialized) {
         try {
            init();
         } catch (IllegalStateException illegalStateException) {
            if (OptiFineConfig.normalize(illegalStateException.getMessage()).equals("Function is not supported")) {
               printChatAndLogError("[Shaders] Error: " + illegalStateException.getMessage());
               illegalStateException.printStackTrace();
               setShaderPack("OFF");
               return;
            }
         }
      }

      if (minecraft.displayWidth != bhe || minecraft.displayHeight != bhf) {
         resize();
      }

      if (bkz) {
         resizeShadow();
      }

      worldTime = minecraft.theWorld.getWorldTime();
      diffWorldTime = (worldTime - lastWorldTime) % 24000L;
      if (diffWorldTime < 0L) {
         diffWorldTime += 24000L;
      }

      lastWorldTime = worldTime;
      moonPhase = minecraft.theWorld.getMoonPhase();
      frameCounter++;
      if (frameCounter >= 720720) {
         frameCounter = 0;
      }

      systemTime = System.currentTimeMillis();
      if (lastSystemTime == 0L) {
         lastSystemTime = systemTime;
      }

      diffSystemTime = systemTime - lastSystemTime;
      lastSystemTime = systemTime;
      frameTime = (float)diffSystemTime / 1000.0F;
      frameTimeCounter = frameTimeCounter + frameTime;
      frameTimeCounter %= 3600.0F;
      rainStrength = mc.theWorld.getRainStrength(floatValue);
      float floatValue2 = (float)diffSystemTime * 0.01F;
      float floatValue3 = (float)Math.exp(Math.log(0.5) * floatValue2 / (wetness < rainStrength ? drynessHalfLife : wetnessHalfLife));
      wetness = wetness * floatValue3 + rainStrength * (1.0F - floatValue3);
      Entity entity = minecraft.getRenderViewEntity();
      if (entity != null) {
         bho = entity instanceof EntityLivingBase && ((EntityLivingBase)entity).isPlayerSleeping();
         big = (float)entity.posY * floatValue + (float)entity.lastTickPosY * (1.0F - floatValue);
         bid = entity.getBrightnessForRender(floatValue);
         floatValue3 = (float)diffSystemTime * 0.01F;
         float floatValue4 = (float)Math.exp(Math.log(0.5) * floatValue3 / bia);
         bie = bie * floatValue4 + (bid & 65535) * (1.0F - floatValue4);
         bif = bif * floatValue4 + (bid >> 16) * (1.0F - floatValue4);
         Block block = ActiveRenderInfo.getBlockAtEntityViewpoint(minecraft.theWorld, entity, floatValue);
         Material material = block.getMaterial();
         if (material == Material.water) {
            bic = 1;
         } else if (material == Material.lava) {
            bic = 2;
         } else {
            bic = 0;
         }

         if (minecraft.thePlayer != null) {
            bim = 0.0F;
            if (minecraft.thePlayer.isPotionActive(Potion.nightVision)) {
               bim = OptiFineConfig.getMinecraft().entityRenderer.getNightVisionBrightness(minecraft.thePlayer, floatValue);
            }

            bin = 0.0F;
            if (minecraft.thePlayer.isPotionActive(Potion.blindness)) {
               int value = minecraft.thePlayer.getActivePotionEffect(Potion.blindness).getDuration();
               bin = OptiFineConfig.limit(value / 20.0F, 0.0F, 1.0F);
            }
         }

         Vec3 vec = minecraft.theWorld.h(entity, floatValue);
         vec = CustomColors.getWorldSkyColor(vec, currentWorld, entity, floatValue);
         skyColorR = (float)vec.xCoord;
         skyColorG = (float)vec.yCoord;
         skyColorB = (float)vec.zCoord;
      }

      bhi = true;
      bhk = false;
      bhm = false;
      bhq = false;
      bhr = false;
      bhs = false;
      bht = false;
      bindGbuffersTextures();
      bkq = bkt;
      bkr = bku;
      bks = bkv;
      bob.position(0);
      projection.position(0);
      bob.put(projection);
      bob.position(0);
      projection.position(0);
      boc.position(0);
      modelView.position(0);
      boc.put(modelView);
      boc.position(0);
      modelView.position(0);
      checkGLError("beginRender");
      ShadersRender.renderShadowMap(entityRenderer, 0, floatValue, longValue);
      minecraft.mcProfiler.endSection();
      EXTFramebufferObject.glBindFramebufferEXT(36160, dfb);

      for (int value2 = 0; value2 < usedColorBuffers; value2++) {
         EXTFramebufferObject.glFramebufferTexture2DEXT(36160, 36064 + value2, 3553, bon.getA(value2), 0);
      }

      checkGLError("end beginRender");
   }

   private static void bindGbuffersTextures() {
      if (usedShadowDepthBuffers >= 1) {
         GlStateManager.setActiveTexture(33988);
         GlStateManager.bindTexture(boi.get(0));
         if (usedShadowDepthBuffers >= 2) {
            GlStateManager.setActiveTexture(33989);
            GlStateManager.bindTexture(boi.get(1));
         }
      }

      GlStateManager.setActiveTexture(33984);

      for (int value = 0; value < usedColorBuffers; value++) {
         GlStateManager.bindTexture(bon.getA(value));
         GL11.glTexParameteri(3553, 10240, 9729);
         GL11.glTexParameteri(3553, 10241, 9729);
         GlStateManager.bindTexture(bon.getB(value));
         GL11.glTexParameteri(3553, 10240, 9729);
         GL11.glTexParameteri(3553, 10241, 9729);
      }

      GlStateManager.bindTexture(0);

      for (int value2 = 0; value2 < 4 && 4 + value2 < usedColorBuffers; value2++) {
         GlStateManager.setActiveTexture(33991 + value2);
         GlStateManager.bindTexture(bon.getA(4 + value2));
      }

      GlStateManager.setActiveTexture(33990);
      GlStateManager.bindTexture(bog.get(0));
      if (usedDepthBuffers >= 2) {
         GlStateManager.setActiveTexture(33995);
         GlStateManager.bindTexture(bog.get(1));
         if (usedDepthBuffers >= 3) {
            GlStateManager.setActiveTexture(33996);
            GlStateManager.bindTexture(bog.get(2));
         }
      }

      for (int value3 = 0; value3 < usedShadowColorBuffers; value3++) {
         GlStateManager.setActiveTexture(33997 + value3);
         GlStateManager.bindTexture(boh.get(value3));
      }

      if (noiseTextureEnabled) {
         GlStateManager.setActiveTexture(33984 + noiseTexture.getTextureUnit());
         GlStateManager.bindTexture(noiseTexture.getTextureId());
      }

      bindCustomTextures(bnf);
      GlStateManager.setActiveTexture(33984);
   }

   public static void checkWorldChanged(World world) {
      if (currentWorld != world) {
         World world2 = currentWorld;
         currentWorld = world;
         setCameraOffset(minecraft.getRenderViewEntity());
         int value = getDimensionId(world2);
         int value2 = getDimensionId(world);
         if (value2 != value) {
            boolean flag = bne.contains(value);
            boolean flag2 = bne.contains(value2);
            if (flag || flag2) {
               uninit();
            }
         }

         Smoother.resetValues();
      }
   }

   private static int getDimensionId(World world) {
      return world == null ? Integer.MIN_VALUE : world.provider.getDimensionId();
   }

   public static void beginRenderPass(int value, float floatValue, long longValue) {
      if (!bhm) {
         EXTFramebufferObject.glBindFramebufferEXT(36160, dfb);
         GL11.glViewport(0, 0, bhg, bhh);
         activeDrawBuffers = null;
         ShadersTex.bindNSTextures(defaultTexture.VL());
         useProgram(bli);
         checkGLError("end beginRenderPass");
      }
   }

   public static void setViewport(int value, int value2, int value3, int value4) {
      GlStateManager.colorMask(true, true, true, true);
      if (bhm) {
         GL11.glViewport(0, 0, shadowMapWidth, shadowMapHeight);
      } else {
         GL11.glViewport(0, 0, bhg, bhh);
         EXTFramebufferObject.glBindFramebufferEXT(36160, dfb);
         bhl = true;
         GlStateManager.enableCull();
         GlStateManager.enableDepth();
         setDrawBuffers(bol);
         useProgram(bli);
         checkGLError("beginRenderPass");
      }
   }

   public static void setFogMode(int value) {
      bnx = value;
      if (bip) {
         setProgramUniform1i(bjt, value);
      }
   }

   public static void setFogColor(float floatValue, float floatValue2, float floatValue3) {
      bnz = floatValue;
      fogColorG = floatValue2;
      fogColorB = floatValue3;
      setProgramUniform3f(bjv, bnz, fogColorG, fogColorB);
   }

   public static void setClearColor(float floatValue, float floatValue2, float floatValue3, float floatValue4) {
      GlStateManager.clearColor(floatValue, floatValue2, floatValue3, floatValue4);
      clearColorR = floatValue;
      clearColorG = floatValue2;
      clearColorB = floatValue3;
   }

   public static void clearRenderBuffer() {
      if (bhm) {
         checkGLError("shadow clear pre");
         EXTFramebufferObject.glFramebufferTexture2DEXT(36160, 36096, 3553, boi.get(0), 0);
         GL11.glClearColor(1.0F, 1.0F, 1.0F, 1.0F);
         GL20.glDrawBuffers(ble.getDrawBuffers());
         checkFramebufferStatus("shadow clear");
         GL11.glClear(16640);
         checkGLError("shadow clear");
      } else {
         checkGLError("clear pre");
         if (bla[0]) {
            m m = blb[0];
            if (m != null) {
               GL11.glClearColor(m.aBz(), m.aBA(), m.aBB(), m.aUn());
            }

            if (bon.isChanged(0)) {
               EXTFramebufferObject.glFramebufferTexture2DEXT(36160, 36064, 3553, bon.getB(0), 0);
               GL20.glDrawBuffers(36064);
               GL11.glClear(16384);
               EXTFramebufferObject.glFramebufferTexture2DEXT(36160, 36064, 3553, bon.getA(0), 0);
            }

            GL20.glDrawBuffers(36064);
            GL11.glClear(16384);
         }

         if (bla[1]) {
            GL11.glClearColor(1.0F, 1.0F, 1.0F, 1.0F);
            m m2 = blb[1];
            if (m2 != null) {
               GL11.glClearColor(m2.aBz(), m2.aBA(), m2.aBB(), m2.aUn());
            }

            if (bon.isChanged(1)) {
               EXTFramebufferObject.glFramebufferTexture2DEXT(36160, 36065, 3553, bon.getB(1), 0);
               GL20.glDrawBuffers(36065);
               GL11.glClear(16384);
               EXTFramebufferObject.glFramebufferTexture2DEXT(36160, 36065, 3553, bon.getA(1), 0);
            }

            GL20.glDrawBuffers(36065);
            GL11.glClear(16384);
         }

         for (int value = 2; value < usedColorBuffers; value++) {
            if (bla[value]) {
               GL11.glClearColor(0.0F, 0.0F, 0.0F, 0.0F);
               m m3 = blb[value];
               if (m3 != null) {
                  GL11.glClearColor(m3.aBz(), m3.aBA(), m3.aBB(), m3.aUn());
               }

               if (bon.isChanged(value)) {
                  EXTFramebufferObject.glFramebufferTexture2DEXT(36160, 36064 + value, 3553, bon.getB(value), 0);
                  GL20.glDrawBuffers(36064 + value);
                  GL11.glClear(16384);
                  EXTFramebufferObject.glFramebufferTexture2DEXT(36160, 36064 + value, 3553, bon.getA(value), 0);
               }

               GL20.glDrawBuffers(36064 + value);
               GL11.glClear(16384);
            }
         }

         setDrawBuffers(boj);
         checkFramebufferStatus("clear");
         checkGLError("clear");
      }
   }

   public static void setCamera(float floatValue) {
      Entity entity = minecraft.getRenderViewEntity();
      double doubleValue = entity.lastTickPosX + (entity.posX - entity.lastTickPosX) * floatValue;
      double doubleValue2 = entity.lastTickPosY + (entity.posY - entity.lastTickPosY) * floatValue;
      double doubleValue3 = entity.lastTickPosZ + (entity.posZ - entity.lastTickPosZ) * floatValue;
      updateCameraOffset(entity);
      bkt = doubleValue - bkw;
      bku = doubleValue2;
      bkv = doubleValue3 - bkx;
      GL11.glGetFloat(2983, projection.position(0));
      SMath.invertMat4FBFA(projectionInverse.position(0), projection.position(0), faProjectionInverse, faProjection);
      projection.position(0);
      projectionInverse.position(0);
      GL11.glGetFloat(2982, modelView.position(0));
      SMath.invertMat4FBFA(modelViewInverse.position(0), modelView.position(0), faModelViewInverse, faModelView);
      modelView.position(0);
      modelViewInverse.position(0);
      checkGLError("setCamera");
   }

   private static void updateCameraOffset(Entity entity) {
      double doubleValue = Math.abs(bkt - bkq);
      double doubleValue2 = Math.abs(bkv - bks);
      double doubleValue3 = Math.abs(bkt);
      double doubleValue4 = Math.abs(bkv);
      if (doubleValue > 1000.0 || doubleValue2 > 1000.0 || doubleValue3 > 1000000.0 || doubleValue4 > 1000000.0) {
         setCameraOffset(entity);
      }
   }

   private static void setCameraOffset(Entity entity) {
      if (entity == null) {
         bkw = 0;
         bkx = 0;
      } else {
         bkw = (int)entity.posX / 1000 * 1000;
         bkx = (int)entity.posZ / 1000 * 1000;
      }
   }

   public static void setCameraShadow(float floatValue) {
      Entity entity = minecraft.getRenderViewEntity();
      double doubleValue = entity.lastTickPosX + (entity.posX - entity.lastTickPosX) * floatValue;
      double doubleValue2 = entity.lastTickPosY + (entity.posY - entity.lastTickPosY) * floatValue;
      double doubleValue3 = entity.lastTickPosZ + (entity.posZ - entity.lastTickPosZ) * floatValue;
      updateCameraOffset(entity);
      bkt = doubleValue - bkw;
      bku = doubleValue2;
      bkv = doubleValue3 - bkx;
      GL11.glGetFloat(2983, projection.position(0));
      SMath.invertMat4FBFA(projectionInverse.position(0), projection.position(0), faProjectionInverse, faProjection);
      projection.position(0);
      projectionInverse.position(0);
      GL11.glGetFloat(2982, modelView.position(0));
      SMath.invertMat4FBFA(modelViewInverse.position(0), modelView.position(0), faModelViewInverse, faModelView);
      modelView.position(0);
      modelViewInverse.position(0);
      GL11.glViewport(0, 0, shadowMapWidth, shadowMapHeight);
      GL11.glMatrixMode(5889);
      GL11.glLoadIdentity();
      if (shadowMapIsOrtho) {
         GL11.glOrtho(-shadowMapHalfPlane, shadowMapHalfPlane, -shadowMapHalfPlane, shadowMapHalfPlane, 0.05F, 256.0);
      } else {
         c.y(shadowMapFOV, (float)shadowMapWidth / shadowMapHeight, 0.05F, 256.0F);
      }

      GL11.glMatrixMode(5888);
      GL11.glLoadIdentity();
      GL11.glTranslatef(0.0F, 0.0F, -100.0F);
      GL11.glRotatef(90.0F, 1.0F, 0.0F, 0.0F);
      celestialAngle = minecraft.theWorld.getCelestialAngle(floatValue);
      sunAngle = celestialAngle < 0.75F ? celestialAngle + 0.25F : celestialAngle - 0.75F;
      float floatValue2 = celestialAngle * -360.0F;
      float floatValue3 = bnw > 0.0F ? floatValue2 % bnw - bnw * 0.5F : 0.0F;
      if (sunAngle <= 0.5) {
         GL11.glRotatef(floatValue2 - floatValue3, 0.0F, 0.0F, 1.0F);
         GL11.glRotatef(bnv, 1.0F, 0.0F, 0.0F);
         shadowAngle = sunAngle;
      } else {
         GL11.glRotatef(floatValue2 + 180.0F - floatValue3, 0.0F, 0.0F, 1.0F);
         GL11.glRotatef(bnv, 1.0F, 0.0F, 0.0F);
         shadowAngle = sunAngle - 0.5F;
      }

      if (shadowMapIsOrtho) {
         float floatValue4 = shadowIntervalSize;
         float floatValue5 = floatValue4 / 2.0F;
         GL11.glTranslatef((float)doubleValue % floatValue4 - floatValue5, (float)doubleValue2 % floatValue4 - floatValue5, (float)doubleValue3 % floatValue4 - floatValue5);
      }

      float floatValue6 = sunAngle * (float) (Math.PI * 2);
      float floatValue7 = (float)Math.cos(floatValue6);
      float floatValue8 = (float)Math.sin(floatValue6);
      float floatValue9 = bnv * (float) (Math.PI * 2);
      float floatValue10 = floatValue7;
      float floatValue11 = floatValue8 * (float)Math.cos(floatValue9);
      float floatValue12 = floatValue8 * (float)Math.sin(floatValue9);
      if (sunAngle > 0.5) {
         floatValue10 = -floatValue7;
         floatValue11 = -floatValue11;
         floatValue12 = -floatValue12;
      }

      shadowLightPositionVector[0] = floatValue10;
      shadowLightPositionVector[1] = floatValue11;
      shadowLightPositionVector[2] = floatValue12;
      shadowLightPositionVector[3] = 0.0F;
      GL11.glGetFloat(2983, shadowProjection.position(0));
      SMath.invertMat4FBFA(shadowProjectionInverse.position(0), shadowProjection.position(0), faShadowProjectionInverse, faShadowProjection);
      shadowProjection.position(0);
      shadowProjectionInverse.position(0);
      GL11.glGetFloat(2982, shadowModelView.position(0));
      SMath.invertMat4FBFA(boa.position(0), shadowModelView.position(0), faShadowModelViewInverse, faShadowModelView);
      shadowModelView.position(0);
      boa.position(0);
      setProgramUniformMatrix4ARB(uniform_gbufferProjection, false, projection);
      setProgramUniformMatrix4ARB(uniform_gbufferProjectionInverse, false, projectionInverse);
      setProgramUniformMatrix4ARB(uniform_gbufferPreviousProjection, false, bob);
      setProgramUniformMatrix4ARB(uniform_gbufferModelView, false, modelView);
      setProgramUniformMatrix4ARB(uniform_gbufferModelViewInverse, false, modelViewInverse);
      setProgramUniformMatrix4ARB(uniform_gbufferPreviousModelView, false, boc);
      setProgramUniformMatrix4ARB(uniform_shadowProjection, false, shadowProjection);
      setProgramUniformMatrix4ARB(uniform_shadowProjectionInverse, false, shadowProjectionInverse);
      setProgramUniformMatrix4ARB(uniform_shadowModelView, false, shadowModelView);
      setProgramUniformMatrix4ARB(bka, false, boa);
      minecraft.gameSettings.thirdPersonView = 1;
      checkGLError("setCamera");
   }

   public static void preCelestialRotate() {
      GL11.glRotatef(bnv, 0.0F, 0.0F, 1.0F);
      checkGLError("preCelestialRotate");
   }

   public static void postCelestialRotate() {
      FloatBuffer floatBuffer = bod;
      floatBuffer.clear();
      GL11.glGetFloat(2982, floatBuffer);
      floatBuffer.get(tempMat, 0, 16);
      SMath.multiplyMat4xVec4(bhx, tempMat, sunPosModelView);
      SMath.multiplyMat4xVec4(bhy, tempMat, moonPosModelView);
      System.arraycopy(shadowAngle == sunAngle ? bhx : bhy, 0, bhz, 0, 3);
      setProgramUniform3f(uniform_sunPosition, bhx[0], bhx[1], bhx[2]);
      setProgramUniform3f(uniform_moonPosition, bhy[0], bhy[1], bhy[2]);
      setProgramUniform3f(uniform_shadowLightPosition, bhz[0], bhz[1], bhz[2]);
      if (bnj != null) {
         bnj.update();
      }

      checkGLError("postCelestialRotate");
   }

   public static void setUpPosition() {
      FloatBuffer floatBuffer = bod;
      floatBuffer.clear();
      GL11.glGetFloat(2982, floatBuffer);
      floatBuffer.get(tempMat, 0, 16);
      SMath.multiplyMat4xVec4(upPosition, tempMat, upPosModelView);
      setProgramUniform3f(uniform_upPosition, upPosition[0], upPosition[1], upPosition[2]);
      if (bnj != null) {
         bnj.update();
      }
   }

   public static void genCompositeMipmap() {
      if (bhc) {
         for (int value = 0; value < usedColorBuffers; value++) {
            if ((activeCompositeMipmapSetting & 1 << value) != 0) {
               GlStateManager.setActiveTexture(33984 + colorTextureImageUnit[value]);
               GL11.glTexParameteri(3553, 10241, 9987);
               GL30.glGenerateMipmap(3553);
            }
         }

         GlStateManager.setActiveTexture(33984);
      }
   }

   public static void drawComposite() {
      GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
      drawCompositeQuad();
      int value = activeProgram.getCountInstances();
      if (value > 1) {
         for (int value2 = 1; value2 < value; value2++) {
            bkp.setValue(value2);
            drawCompositeQuad();
         }

         bkp.setValue(0);
      }
   }

   private static void drawCompositeQuad() {
      if (!canRenderQuads()) {
         GL11.glBegin(5);
         GL11.glTexCoord2f(0.0F, 0.0F);
         GL11.glVertex3f(0.0F, 0.0F, 0.0F);
         GL11.glTexCoord2f(1.0F, 0.0F);
         GL11.glVertex3f(1.0F, 0.0F, 0.0F);
         GL11.glTexCoord2f(0.0F, 1.0F);
         GL11.glVertex3f(0.0F, 1.0F, 0.0F);
         GL11.glTexCoord2f(1.0F, 1.0F);
         GL11.glVertex3f(1.0F, 1.0F, 0.0F);
         GL11.glEnd();
      } else {
         GL11.glBegin(7);
         GL11.glTexCoord2f(0.0F, 0.0F);
         GL11.glVertex3f(0.0F, 0.0F, 0.0F);
         GL11.glTexCoord2f(1.0F, 0.0F);
         GL11.glVertex3f(1.0F, 0.0F, 0.0F);
         GL11.glTexCoord2f(1.0F, 1.0F);
         GL11.glVertex3f(1.0F, 1.0F, 0.0F);
         GL11.glTexCoord2f(0.0F, 1.0F);
         GL11.glVertex3f(0.0F, 1.0F, 0.0F);
         GL11.glEnd();
      }
   }

   public static void renderDeferred() {
      if (!bhm) {
         boolean flag = checkBufferFlip(ProgramDeferredPre);
         if (hasDeferredPrograms) {
            checkGLError("pre-render Deferred");
            renderComposites(ProgramsDeferred, false);
            flag = true;
         }

         if (flag) {
            bindGbuffersTextures();

            for (int value = 0; value < usedColorBuffers; value++) {
               EXTFramebufferObject.glFramebufferTexture2DEXT(36160, 36064 + value, 3553, bon.getA(value), 0);
            }

            if (ProgramWater.getDrawBuffers() != null) {
               setDrawBuffers(ProgramWater.getDrawBuffers());
            } else {
               setDrawBuffers(boj);
            }

            GlStateManager.setActiveTexture(33984);
            minecraft.getTextureManager().f(TextureMap.locationBlocksTexture);
         }
      }
   }

   public static void renderCompositeFinal() {
      if (!bhm) {
         checkBufferFlip(ProgramCompositePre);
         checkGLError("pre-render CompositeFinal");
         renderComposites(ProgramsComposite, true);
      }
   }

   private static boolean checkBufferFlip(Program program) {
      boolean flag = false;
      Boolean[] booleanValueArray = program.getBuffersFlip();

      for (int value = 0; value < usedColorBuffers; value++) {
         if (OptiFineConfig.isTrue(booleanValueArray[value])) {
            bon.flip(value);
            flag = true;
         }
      }

      return flag;
   }

   private static void renderComposites(Program[] programArray, boolean flag) {
      if (!bhm) {
         GL11.glPushMatrix();
         GL11.glLoadIdentity();
         GL11.glMatrixMode(5889);
         GL11.glPushMatrix();
         GL11.glLoadIdentity();
         GL11.glOrtho(0.0, 1.0, 0.0, 1.0, 0.0, 1.0);
         GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
         GlStateManager.enableTexture2D();
         GlStateManager.Rz();
         GlStateManager.RG();
         GlStateManager.enableDepth();
         GlStateManager.depthFunc(519);
         GlStateManager.depthMask(false);
         GlStateManager.disableLighting();
         if (usedShadowDepthBuffers >= 1) {
            GlStateManager.setActiveTexture(33988);
            GlStateManager.bindTexture(boi.get(0));
            if (usedShadowDepthBuffers >= 2) {
               GlStateManager.setActiveTexture(33989);
               GlStateManager.bindTexture(boi.get(1));
            }
         }

         for (int value = 0; value < usedColorBuffers; value++) {
            GlStateManager.setActiveTexture(33984 + colorTextureImageUnit[value]);
            GlStateManager.bindTexture(bon.getA(value));
         }

         GlStateManager.setActiveTexture(33990);
         GlStateManager.bindTexture(bog.get(0));
         if (usedDepthBuffers >= 2) {
            GlStateManager.setActiveTexture(33995);
            GlStateManager.bindTexture(bog.get(1));
            if (usedDepthBuffers >= 3) {
               GlStateManager.setActiveTexture(33996);
               GlStateManager.bindTexture(bog.get(2));
            }
         }

         for (int value2 = 0; value2 < usedShadowColorBuffers; value2++) {
            GlStateManager.setActiveTexture(33997 + value2);
            GlStateManager.bindTexture(boh.get(value2));
         }

         if (noiseTextureEnabled) {
            GlStateManager.setActiveTexture(33984 + noiseTexture.getTextureUnit());
            GlStateManager.bindTexture(noiseTexture.getTextureId());
         }

         if (flag) {
            bindCustomTextures(bng);
         } else {
            bindCustomTextures(bnh);
         }

         GlStateManager.setActiveTexture(33984);

         for (int value3 = 0; value3 < usedColorBuffers; value3++) {
            EXTFramebufferObject.glFramebufferTexture2DEXT(36160, 36064 + value3, 3553, bon.getB(value3), 0);
         }

         EXTFramebufferObject.glFramebufferTexture2DEXT(36160, 36096, 3553, bog.get(0), 0);
         GL20.glDrawBuffers(boj);
         checkGLError("pre-composite");

         for (Program program : programArray) {
            if (program.getId() != 0) {
               useProgram(program);
               checkGLError(program.getName());
               if (activeCompositeMipmapSetting != 0) {
                  genCompositeMipmap();
               }

               preDrawComposite();
               drawComposite();
               postDrawComposite();

               for (int value4 = 0; value4 < usedColorBuffers; value4++) {
                  if (program.getToggleColorTextures()[value4]) {
                     bon.flip(value4);
                     GlStateManager.setActiveTexture(33984 + colorTextureImageUnit[value4]);
                     GlStateManager.bindTexture(bon.getA(value4));
                     EXTFramebufferObject.glFramebufferTexture2DEXT(36160, 36064 + value4, 3553, bon.getB(value4), 0);
                  }
               }

               GlStateManager.setActiveTexture(33984);
            }
         }

         checkGLError("composite");
         if (flag) {
            renderFinal();
            bhk = true;
         }

         GlStateManager.enableLighting();
         GlStateManager.enableTexture2D();
         GlStateManager.LH();
         GlStateManager.RH();
         GlStateManager.depthFunc(515);
         GlStateManager.depthMask(true);
         GL11.glPopMatrix();
         GL11.glMatrixMode(5888);
         GL11.glPopMatrix();
         useProgram(bld);
      }
   }

   private static void preDrawComposite() {
      RenderScale renderScale = activeProgram.getRenderScale();
      if (renderScale != null) {
         int value = (int)(bhg * renderScale.getOffsetX());
         int value2 = (int)(bhh * renderScale.getOffsetY());
         int value3 = (int)(bhg * renderScale.getScale());
         int value4 = (int)(bhh * renderScale.getScale());
         GL11.glViewport(value, value2, value3, value4);
      }
   }

   private static void postDrawComposite() {
      RenderScale renderScale = activeProgram.getRenderScale();
      if (renderScale != null) {
         GL11.glViewport(0, 0, bhg, bhh);
      }
   }

   private static void renderFinal() {
      bhl = false;
      minecraft.getFramebuffer().bindFramebuffer(true);
      OpenGlHelper.glFramebufferTexture2D(OpenGlHelper.aln, OpenGlHelper.alp, 3553, minecraft.getFramebuffer().framebufferTexture, 0);
      GL11.glViewport(0, 0, minecraft.displayWidth, minecraft.displayHeight);
      if (EntityRenderer.anaglyphEnable) {
         boolean flag = EntityRenderer.akx != 0;
         GlStateManager.colorMask(flag, !flag, !flag, true);
      }

      GlStateManager.depthMask(true);
      GL11.glClearColor(clearColorR, clearColorG, clearColorB, 1.0F);
      GL11.glClear(16640);
      GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
      GlStateManager.enableTexture2D();
      GlStateManager.Rz();
      GlStateManager.RG();
      GlStateManager.enableDepth();
      GlStateManager.depthFunc(519);
      GlStateManager.depthMask(false);
      checkGLError("pre-final");
      useProgram(ProgramFinal);
      checkGLError("final");
      if (activeCompositeMipmapSetting != 0) {
         genCompositeMipmap();
      }

      drawComposite();
      checkGLError("renderCompositeFinal");
   }

   public static void endRender() {
      if (bhm) {
         checkGLError("shadow endRender");
      } else {
         if (!bhk) {
            renderCompositeFinal();
         }

         bhi = false;
         GlStateManager.colorMask(true, true, true, true);
         useProgram(bld);
         RenderHelper.disableStandardItemLighting();
         checkGLError("endRender end");
      }
   }

   public static void beginSky() {
      bhj = true;
      bip = true;
      setDrawBuffers(boj);
      useProgram(bll);
      pushEntity(-2, 0);
   }

   public static void y(Vec3 vec) {
      skyColorR = (float)vec.xCoord;
      skyColorG = (float)vec.yCoord;
      skyColorB = (float)vec.zCoord;
      setProgramUniform3f(bjw, skyColorR, skyColorG, skyColorB);
   }

   public static void drawHorizon() {
      WorldRenderer worldRenderer = Tessellator.getInstance().getWorldRenderer();
      float floatValue = minecraft.gameSettings.renderDistanceChunks * 16;
      double doubleValue = floatValue * 0.9238;
      double doubleValue2 = floatValue * 0.3826;
      double doubleValue3 = -doubleValue2;
      double doubleValue4 = -doubleValue;
      double doubleValue5 = 16.0;
      double doubleValue6 = -bku;
      worldRenderer.begin(7, DefaultVertexFormats.aqD);
      worldRenderer.pos(doubleValue3, doubleValue6, doubleValue4).endVertex();
      worldRenderer.pos(doubleValue3, doubleValue5, doubleValue4).endVertex();
      worldRenderer.pos(doubleValue4, doubleValue5, doubleValue3).endVertex();
      worldRenderer.pos(doubleValue4, doubleValue6, doubleValue3).endVertex();
      worldRenderer.pos(doubleValue4, doubleValue6, doubleValue3).endVertex();
      worldRenderer.pos(doubleValue4, doubleValue5, doubleValue3).endVertex();
      worldRenderer.pos(doubleValue4, doubleValue5, doubleValue2).endVertex();
      worldRenderer.pos(doubleValue4, doubleValue6, doubleValue2).endVertex();
      worldRenderer.pos(doubleValue4, doubleValue6, doubleValue2).endVertex();
      worldRenderer.pos(doubleValue4, doubleValue5, doubleValue2).endVertex();
      worldRenderer.pos(doubleValue3, doubleValue5, doubleValue).endVertex();
      worldRenderer.pos(doubleValue3, doubleValue6, doubleValue).endVertex();
      worldRenderer.pos(doubleValue3, doubleValue6, doubleValue).endVertex();
      worldRenderer.pos(doubleValue3, doubleValue5, doubleValue).endVertex();
      worldRenderer.pos(doubleValue2, doubleValue5, doubleValue).endVertex();
      worldRenderer.pos(doubleValue2, doubleValue6, doubleValue).endVertex();
      worldRenderer.pos(doubleValue2, doubleValue6, doubleValue).endVertex();
      worldRenderer.pos(doubleValue2, doubleValue5, doubleValue).endVertex();
      worldRenderer.pos(doubleValue, doubleValue5, doubleValue2).endVertex();
      worldRenderer.pos(doubleValue, doubleValue6, doubleValue2).endVertex();
      worldRenderer.pos(doubleValue, doubleValue6, doubleValue2).endVertex();
      worldRenderer.pos(doubleValue, doubleValue5, doubleValue2).endVertex();
      worldRenderer.pos(doubleValue, doubleValue5, doubleValue3).endVertex();
      worldRenderer.pos(doubleValue, doubleValue6, doubleValue3).endVertex();
      worldRenderer.pos(doubleValue, doubleValue6, doubleValue3).endVertex();
      worldRenderer.pos(doubleValue, doubleValue5, doubleValue3).endVertex();
      worldRenderer.pos(doubleValue2, doubleValue5, doubleValue4).endVertex();
      worldRenderer.pos(doubleValue2, doubleValue6, doubleValue4).endVertex();
      worldRenderer.pos(doubleValue2, doubleValue6, doubleValue4).endVertex();
      worldRenderer.pos(doubleValue2, doubleValue5, doubleValue4).endVertex();
      worldRenderer.pos(doubleValue3, doubleValue5, doubleValue4).endVertex();
      worldRenderer.pos(doubleValue3, doubleValue6, doubleValue4).endVertex();
      worldRenderer.pos(doubleValue4, doubleValue6, doubleValue4).endVertex();
      worldRenderer.pos(doubleValue4, doubleValue6, doubleValue).endVertex();
      worldRenderer.pos(doubleValue, doubleValue6, doubleValue).endVertex();
      worldRenderer.pos(doubleValue, doubleValue6, doubleValue4).endVertex();
      Tessellator.getInstance().draw();
   }

   public static void preSkyList() {
      setUpPosition();
      GL11.glColor3f(bnz, fogColorG, fogColorB);
      drawHorizon();
      GL11.glColor3f(skyColorR, skyColorG, skyColorB);
   }

   public static void endSky() {
      bhj = false;
      setDrawBuffers(boj);
      useProgram(bio ? blj : bli);
      popEntity();
   }

   public static void beginUpdateChunks() {
      checkGLError("beginUpdateChunks1");
      checkFramebufferStatus("beginUpdateChunks1");
      if (!bhm) {
         useProgram(bln);
      }

      checkGLError("beginUpdateChunks2");
      checkFramebufferStatus("beginUpdateChunks2");
   }

   public static void endUpdateChunks() {
      checkGLError("endUpdateChunks1");
      checkFramebufferStatus("endUpdateChunks1");
      if (!bhm) {
         useProgram(bln);
      }

      checkGLError("endUpdateChunks2");
      checkFramebufferStatus("endUpdateChunks2");
   }

   public static boolean shouldRenderClouds(GameSettings gameSettings) {
      if (!bmy) {
         return true;
      }

      checkGLError("shouldRenderClouds");
      return bhm ? bmb : gameSettings.clouds > 0;
   }

   public static void beginClouds() {
      bip = true;
      pushEntity(-3, 0);
      useProgram(blm);
   }

   public static void endClouds() {
      disableFog();
      popEntity();
      useProgram(bio ? blj : bli);
   }

   public static void beginEntities() {
      if (bhi) {
         useProgram(blv);
      }
   }

   public static void nextEntity(Entity entity) {
      if (bhi) {
         useProgram(blv);
         setEntityId(entity);
      }
   }

   public static void setEntityId(Entity entity) {
      if (uniform_entityId.isDefined()) {
         int value = EntityUtils.getEntityIdByClass(entity);
         int value2 = EntityAliases.getEntityAliasId(value);
         if (value2 >= 0) {
            value = value2;
         }

         uniform_entityId.setValue(value);
      }
   }

   public static void beginSpiderEyes() {
      if (bhi && bly.getId() != bld.getId()) {
         useProgram(bly);
         GlStateManager.LH();
         GlStateManager.alphaFunc(516, 0.0F);
         GlStateManager.blendFunc(770, 771);
      }
   }

   public static void endSpiderEyes() {
      if (bhi && bly.getId() != bld.getId()) {
         useProgram(blv);
         GlStateManager.Rz();
      }
   }

   public static void endEntities() {
      if (bhi) {
         setEntityId(null);
         useProgram(bio ? blj : bli);
      }
   }

   public static void beginEntitiesGlowing() {
      if (bhi) {
         bhn = true;
      }
   }

   public static void endEntitiesGlowing() {
      if (bhi) {
         bhn = false;
      }
   }

   public static void setEntityColor(float floatValue, float floatValue2, float floatValue3, float floatValue4) {
      if (bhi && !bhm) {
         uniform_entityColor.setValue(floatValue, floatValue2, floatValue3, floatValue4);
      }
   }

   public static void beginLivingDamage() {
      if (bhi) {
         ShadersTex.bindTextures(defaultTexture);
         if (!bhm) {
            setDrawBuffers(bom);
         }
      }
   }

   public static void endLivingDamage() {
      if (bhi && !bhm) {
         setDrawBuffers(blv.getDrawBuffers());
      }
   }

   public static void beginBlockEntities() {
      if (bhi) {
         checkGLError("beginBlockEntities");
         useProgram(bls);
      }
   }

   public static void nextBlockEntity(TileEntity tileEntity) {
      if (bhi) {
         checkGLError("nextBlockEntity");
         useProgram(bls);
         setBlockEntityId(tileEntity);
      }
   }

   public static void setBlockEntityId(TileEntity tileEntity) {
      if (uniform_blockEntityId.isDefined()) {
         int value = getBlockEntityId(tileEntity);
         uniform_blockEntityId.setValue(value);
      }
   }

   private static int getBlockEntityId(TileEntity tileEntity) {
      if (tileEntity == null) {
         return -1;
      }

      Block block = tileEntity.getBlockType();
      if (block == null) {
         return 0;
      }

      int value = Block.getIdFromBlock(block);
      int value2 = tileEntity.getBlockMetadata();
      int value3 = BlockAliases.getBlockAliasId(value, value2);
      if (value3 >= 0) {
         value = value3;
      }

      return value;
   }

   public static void endBlockEntities() {
      if (bhi) {
         checkGLError("endBlockEntities");
         setBlockEntityId((TileEntity)null);
         useProgram(bio ? blj : bli);
         ShadersTex.bindNSTextures(defaultTexture.VL());
      }
   }

   public static void beginLitParticles() {
      useProgram(blj);
   }

   public static void beginParticles() {
      useProgram(bli);
   }

   public static void endParticles() {
      useProgram(blj);
   }

   public static void readCenterDepth() {
      if (!bhm && bik) {
         boe.clear();
         GL11.glReadPixels(bhg / 2, bhh / 2, 1, 1, 6402, 5126, boe);
         bih = boe.get(0);
         float floatValue = (float)diffSystemTime * 0.01F;
         float floatValue2 = (float)Math.exp(Math.log(0.5) * floatValue / bij);
         bii = bii * floatValue2 + bih * (1.0F - floatValue2);
      }
   }

   public static void beginWeather() {
      if (!bhm) {
         if (usedDepthBuffers >= 3) {
            GlStateManager.setActiveTexture(33996);
            GL11.glCopyTexSubImage2D(3553, 0, 0, 0, 0, 0, bhg, bhh);
            GlStateManager.setActiveTexture(33984);
         }

         GlStateManager.enableDepth();
         GlStateManager.RH();
         GlStateManager.blendFunc(770, 771);
         GlStateManager.LH();
         useProgram(ProgramWeather);
      }
   }

   public static void endWeather() {
      GlStateManager.RG();
      useProgram(blj);
   }

   public static void preWater() {
      if (usedDepthBuffers >= 2) {
         GlStateManager.setActiveTexture(33995);
         checkGLError("pre copy depth");
         GL11.glCopyTexSubImage2D(3553, 0, 0, 0, 0, 0, bhg, bhh);
         checkGLError("copy depth");
         GlStateManager.setActiveTexture(33984);
      }

      ShadersTex.bindNSTextures(defaultTexture.VL());
   }

   public static void beginWater() {
      if (bhi) {
         if (!bhm) {
            renderDeferred();
            useProgram(ProgramWater);
            GlStateManager.RH();
            GlStateManager.depthMask(true);
         } else {
            GlStateManager.depthMask(true);
         }
      }
   }

   public static void endWater() {
      if (bhi) {
         if (bhm) {
         }

         useProgram(bio ? blj : bli);
      }
   }

   public static void applyHandDepth() {
      if (bmc != 1.0) {
         GL11.glScaled(1.0, 1.0, bmc);
      }
   }

   public static void beginHand(boolean flag) {
      GL11.glMatrixMode(5888);
      GL11.glPushMatrix();
      GL11.glMatrixMode(5889);
      GL11.glPushMatrix();
      GL11.glMatrixMode(5888);
      if (flag) {
         useProgram(ProgramHandWater);
      } else {
         useProgram(blz);
      }

      checkGLError("beginHand");
      checkFramebufferStatus("beginHand");
   }

   public static void endHand() {
      checkGLError("pre endHand");
      checkFramebufferStatus("pre endHand");
      GL11.glMatrixMode(5889);
      GL11.glPopMatrix();
      GL11.glMatrixMode(5888);
      GL11.glPopMatrix();
      GlStateManager.blendFunc(770, 771);
      checkGLError("endHand");
   }

   public static void beginFPOverlay() {
      GlStateManager.disableLighting();
      GlStateManager.RG();
   }

   public static void endFPOverlay() {
   }

   public static void glEnableWrapper(int value) {
      GL11.glEnable(value);
      if (value == 3553) {
         enableTexture2D();
      } else if (value == 2912) {
         enableFog();
      }
   }

   public static void glDisableWrapper(int value) {
      GL11.glDisable(value);
      if (value == 3553) {
         disableTexture2D();
      } else if (value == 2912) {
         disableFog();
      }
   }

   public static void sglEnableT2D(int value) {
      GL11.glEnable(value);
      enableTexture2D();
   }

   public static void sglDisableT2D(int value) {
      GL11.glDisable(value);
      disableTexture2D();
   }

   public static void sglEnableFog(int value) {
      GL11.glEnable(value);
      enableFog();
   }

   public static void sglDisableFog(int value) {
      GL11.glDisable(value);
      disableFog();
   }

   public static void enableTexture2D() {
      if (bhj) {
         useProgram(bll);
      } else if (activeProgram == blh) {
         useProgram(bio ? blj : bli);
      }
   }

   public static void disableTexture2D() {
      if (bhj) {
         useProgram(blk);
      } else if (activeProgram == bli || activeProgram == blj) {
         useProgram(blh);
      }
   }

   public static void pushProgram() {
      programStack.push(activeProgram);
   }

   public static void popProgram() {
      Program program = programStack.pop();
      useProgram(program);
   }

   public static void beginLeash() {
      pushProgram();
      useProgram(blh);
   }

   public static void endLeash() {
      popProgram();
   }

   public static void enableFog() {
      bip = true;
      setProgramUniform1i(bjt, bnx);
      setProgramUniform1f(bju, bny);
   }

   public static void disableFog() {
      bip = false;
      setProgramUniform1i(bjt, 0);
   }

   public static void setFogDensity(float floatValue) {
      bny = floatValue;
      if (bip) {
         setProgramUniform1f(bju, floatValue);
      }
   }

   public static void sglFogi(int value, int value2) {
      GL11.glFogi(value, value2);
      if (value == 2917) {
         bnx = value2;
         if (bip) {
            setProgramUniform1i(bjt, bnx);
         }
      }
   }

   public static void enableLightmap() {
      bio = true;
      if (activeProgram == bli) {
         useProgram(blj);
      }
   }

   public static void disableLightmap() {
      bio = false;
      if (activeProgram == blj) {
         useProgram(bli);
      }
   }

   public static int getEntityData() {
      return bos[bfq * 2];
   }

   public static int getEntityData2() {
      return bos[bfq * 2 + 1];
   }

   public static int setEntityData1(int value) {
      bos[bfq * 2] = bos[bfq * 2] & 65535 | value << 16;
      return value;
   }

   public static int setEntityData2(int value) {
      bos[bfq * 2 + 1] = bos[bfq * 2 + 1] & -65536 | value & 65535;
      return value;
   }

   public static void pushEntity(int value, int value2) {
      bfq++;
      bos[bfq * 2] = value & 65535 | value2 << 16;
      bos[bfq * 2 + 1] = 0;
   }

   public static void pushEntity(int value) {
      bfq++;
      bos[bfq * 2] = value & 65535;
      bos[bfq * 2 + 1] = 0;
   }

   public static void pushEntity(Block block) {
      bfq++;
      int value = block.getRenderType();
      bos[bfq * 2] = Block.blockRegistry.getIDForObject(block) & 65535 | value << 16;
      bos[bfq * 2 + 1] = 0;
   }

   public static void popEntity() {
      bos[bfq * 2] = 0;
      bos[bfq * 2 + 1] = 0;
      bfq--;
   }

   public static void mcProfilerEndSection() {
      minecraft.mcProfiler.endSection();
   }

   public static String getShaderPackName() {
      return bmx == null ? null : (bmx instanceof ShaderPackNone ? null : bmx.getName());
   }

   public static InputStream getShaderPackResourceStream(String text) {
      return bmx == null ? null : bmx.getResourceAsStream(text);
   }

   public static void nextAntialiasingLevel(boolean flag) {
      if (flag) {
         bmq += 2;
         if (bmq > 4) {
            bmq = 0;
         }
      } else {
         bmq -= 2;
         if (bmq < 0) {
            bmq = 4;
         }
      }

      bmq = bmq / 2 * 2;
      bmq = OptiFineConfig.limit(bmq, 0, 4);
   }

   public static void checkShadersModInstalled() {
      try {
         Class clazz = Class.forName("shadersmod.transform.SMCClassTransformer");
      } catch (Throwable throwable) {
         return;
      }

      throw new RuntimeException("Shaders Mod detected. Please remove it, OptiFine has built-in support for shaders.");
   }

   public static void resourcesReloaded() {
      loadShaderPackResources();
      if (bmy) {
         BlockAliases.resourcesReloaded();
         ItemAliases.resourcesReloaded();
         EntityAliases.resourcesReloaded();
      }
   }

   private static void loadShaderPackResources() {
      bnd = new HashMap<>();
      if (bmy) {
         ArrayList list = new ArrayList();
         String text = "/shaders/lang/";
         String text2 = "en_US";
         String text3 = ".lang";
         list.add(text + text2 + text3);
         if (!OptiFineConfig.axq().language.equals(text2)) {
            list.add(text + OptiFineConfig.axq().language + text3);
         }

         try {
            for (String text4 : (Iterable<String>)list) {
               InputStream inputStream = bmx.getResourceAsStream(text4);
               if (inputStream != null) {
                  PropertiesOrdered propertiesOrdered = new PropertiesOrdered();
                  Lang.loadLocaleData(inputStream, propertiesOrdered);
                  inputStream.close();

                  for (String text5 : (Iterable<String>)(Iterable)propertiesOrdered.keySet()) {
                     String text6 = propertiesOrdered.getProperty(text5);
                     bnd.put(text5, text6);
                  }
               }
            }
         } catch (IOException iOException) {
            iOException.printStackTrace();
         }
      }
   }

   public static String translate(String text, String text2) {
      String text3 = bnd.get(text);
      return text3 == null ? text2 : text3;
   }

   public static boolean isProgramPath(String text) {
      if (text == null) {
         return false;
      }

      if (text.length() == 0) {
         return false;
      }

      int value = text.lastIndexOf("/");
      if (value >= 0) {
         text = text.substring(value + 1);
      }

      Program program = getProgram(text);
      return program != null;
   }

   public static Program getProgram(String text) {
      return blc.getProgram(text);
   }

   public static void setItemToRenderMain(ItemStack stack) {
      bhv = isTranslucentBlock(stack);
   }

   public static void setItemToRenderOff(ItemStack stack) {
      bhw = isTranslucentBlock(stack);
   }

   public static boolean isItemToRenderMainTranslucent() {
      return bhv;
   }

   public static boolean isItemToRenderOffTranslucent() {
      return bhw;
   }

   public static boolean isBothHandsRendered() {
      return bhq && bhr;
   }

   private static boolean isTranslucentBlock(ItemStack stack) {
      if (stack == null) {
         return false;
      }

      Item item = stack.getItem();
      if (item == null) {
         return false;
      }

      if (item instanceof ItemBlock itemBlock) {
         Block block = itemBlock.getBlock();
         if (block == null) {
            return false;
         }

         EnumWorldBlockLayer enumWorldBlockLayer = block.getBlockLayer();
         return enumWorldBlockLayer == EnumWorldBlockLayer.TRANSLUCENT;
      } else {
         return false;
      }
   }

   public static boolean isSkipRenderHand() {
      return bhs;
   }

   public static boolean isRenderBothHands() {
      return !bhs && !bht;
   }

   public static void setSkipRenderHands(boolean flag, boolean flag2) {
      bhs = flag;
      bht = flag2;
   }

   public static void setHandsRendered(boolean flag, boolean flag2) {
      bhq = flag;
      bhr = flag2;
   }

   public static boolean isHandRenderedMain() {
      return bhq;
   }

   public static boolean isHandRenderedOff() {
      return bhr;
   }

   public static float getShadowRenderDistance() {
      return shadowDistanceRenderMul < 0.0F ? -1.0F : shadowMapHalfPlane * shadowDistanceRenderMul;
   }

   public static void setRenderingFirstPersonHand(boolean flag) {
      bhp = flag;
   }

   public static boolean isRenderingFirstPersonHand() {
      return bhp;
   }

   public static void beginBeacon() {
      if (bhi) {
         useProgram(blt);
      }
   }

   public static void endBeacon() {
      if (bhi) {
         useProgram(bls);
      }
   }

   public static World getCurrentWorld() {
      return currentWorld;
   }

   public static BlockPos getCameraPosition() {
      return new BlockPos(bkt, bku, bkv);
   }

   public static boolean isCustomUniforms() {
      return bnj != null;
   }

   public static boolean canRenderQuads() {
      return !hasGeometryShaders || capabilities.GL_NV_geometry_shader4;
   }
}
