package net.minecraft.client.renderer;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import com.google.gson.JsonSyntaxException;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Deque;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import net.minecraft.block.Block;
import net.minecraft.block.BlockChest;
import net.minecraft.block.BlockEnderChest;
import net.minecraft.block.BlockSign;
import net.minecraft.block.BlockSkull;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.audio.ISound;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.multiplayer.ChunkProviderClient;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.particle.EntityFX;
import net.minecraft.client.renderer.chunk.ChunkRenderDispatcher;
import net.minecraft.client.renderer.chunk.CompiledChunk;
import net.minecraft.client.renderer.chunk.IRenderChunkFactory;
import net.minecraft.client.renderer.chunk.ListChunkFactory;
import net.minecraft.client.renderer.chunk.RenderChunk;
import net.minecraft.client.renderer.chunk.VboChunkFactory;
import net.minecraft.client.renderer.chunk.VisGraph;
import net.minecraft.client.renderer.culling.ClippingHelper;
import net.minecraft.client.renderer.culling.ClippingHelperImpl;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.culling.ICamera;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.tileentity.RenderItemFrame;
import net.minecraft.client.renderer.tileentity.TileEntityRendererDispatcher;
import net.minecraft.client.renderer.tileentity.TileEntitySignRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraft.client.renderer.vertex.VertexFormatElement;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.client.resources.IResourceManagerReloadListener;
import net.minecraft.client.shader.Framebuffer;
import net.minecraft.client.shader.ShaderGroup;
import net.minecraft.client.shader.ShaderLinkHelper;
import net.minecraft.crash.CrashReport;
import net.minecraft.crash.CrashReportCategory;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.projectile.EntityWitherSkull;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemDye;
import net.minecraft.item.ItemRecord;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityChest;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ClassInheritanceMultiMap;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.EnumWorldBlockLayer;
import net.minecraft.util.LongHashMap;
import net.minecraft.util.MathHelper;
import net.minecraft.util.Matrix4f;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.ReportedException;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.Vec3;
import net.minecraft.util.Vector3d;
import net.minecraft.world.IWorldAccess;
import net.minecraft.world.border.WorldBorder;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.IChunkProvider;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.input.d;
import org.lwjgl.opengl.GL11;
import org.lwjgl.util.vector.l;
import org.lwjgl.util.vector.m;

public class RenderGlobal implements IResourceManagerReloadListener, IWorldAccess {
   private static final Logger logger = LogManager.getLogger();
   public static ResourceLocation amy = null;
   private static final ResourceLocation amz = new ResourceLocation("textures/environment/sun.png");
   public static ResourceLocation amA = null;
   public static ResourceLocation amB = null;
   private static final ResourceLocation amC = new ResourceLocation("textures/misc/forcefield.png");
   private static final Set amD = Set.of(EnumFacing.VALUES);
   private static int amE = 0;
   public final Minecraft mc;
   public final Map<Integer, DestroyBlockProgress> damagedBlocks = Maps.newHashMap();
   private final TextureManager renderEngine;
   private final RenderManager renderManager;
   private final Set<TileEntity> setTileEntities = Sets.newHashSet();
   private final VertexFormat vertexBufferFormat;
   private final Map<BlockPos, ISound> mapSoundPositions = Maps.newHashMap();
   private final TextureAtlasSprite[] destroyBlockIcons = new TextureAtlasSprite[10];
   private final ChunkRenderDispatcher renderDispatcher = new ChunkRenderDispatcher();
   private final m[] debugTerrainMatrix = new m[8];
   private final Vector3d debugTerrainFrustumPosition = new Vector3d();
   private final cuz cloudRenderer;
   private final Deque visibilityDeque = new ArrayDeque();
   private final List renderInfosNormal = new ArrayList(1024);
   private final List renderInfosEntitiesNormal = new ArrayList(1024);
   private final List renderInfosTileEntitiesNormal = new ArrayList(1024);
   private final List renderInfosShadow = new ArrayList(1024);
   private final List renderInfosEntitiesShadow = new ArrayList(1024);
   private final List renderInfosTileEntitiesShadow = new ArrayList(1024);
   private final cvc renderEnv = new cvc(Blocks.air.getDefaultState(), new BlockPos(0, 0, 0));
   public boolean displayListEntitiesDirty = true;
   public Entity renderedEntity;
   public Set chunksToResortTransparency = new LinkedHashSet();
   public Set chunksToUpdateForced = new LinkedHashSet();
   public boolean renderOverlayDamaged = false;
   public boolean renderOverlayEyes = false;
   IRenderChunkFactory renderChunkFactory;
   private WorldClient theWorld;
   private Set<RenderChunk> chunksToUpdate = Sets.newLinkedHashSet();
   private List<RenderGlobal.ContainerLocalRenderInformation> renderInfos = Lists.newArrayListWithCapacity(69696);
   private ViewFrustum viewFrustum;
   private int starGLCallList = -1;
   private int glSkyList = -1;
   private int glSkyList2 = -1;
   private net.minecraft.client.renderer.vertex.VertexBuffer starVBO;
   private net.minecraft.client.renderer.vertex.VertexBuffer skyVBO;
   private net.minecraft.client.renderer.vertex.VertexBuffer sky2VBO;
   private int cloudTickCounter;
   private Framebuffer entityOutlineFramebuffer;
   private ShaderGroup entityOutlineShader;
   private double frustumUpdatePosX = Double.MIN_VALUE;
   private double frustumUpdatePosY = Double.MIN_VALUE;
   private double frustumUpdatePosZ = Double.MIN_VALUE;
   private int frustumUpdatePosChunkX = Integer.MIN_VALUE;
   private int frustumUpdatePosChunkY = Integer.MIN_VALUE;
   private int frustumUpdatePosChunkZ = Integer.MIN_VALUE;
   private double lastViewEntityX = Double.MIN_VALUE;
   private double lastViewEntityY = Double.MIN_VALUE;
   private double lastViewEntityZ = Double.MIN_VALUE;
   private double lastViewEntityPitch = Double.MIN_VALUE;
   private double lastViewEntityYaw = Double.MIN_VALUE;
   private ChunkRenderContainer renderContainer;
   private int renderDistanceChunks = -1;
   private int renderEntitiesStartupCounter = 2;
   private final BlockPos.MutableBlockPos entityRenderBlockPos = new BlockPos.MutableBlockPos();
   private int countEntitiesTotal;
   private int countEntitiesRendered;
   private int countEntitiesHidden;
   private boolean debugFixTerrainFrustum = false;
   private ClippingHelper debugFixedClippingHelper;
   private boolean vboEnabled = false;
   private double prevRenderSortX;
   private double prevRenderSortY;
   private double prevRenderSortZ;
   private List<RenderGlobal.ContainerLocalRenderInformation> renderInfosEntities = new ArrayList<>(1024);
   private List renderInfosTileEntities = new ArrayList(1024);
   private int renderDistance = 0;
   private int renderDistanceSq = 0;
   private int countTileEntitiesRendered;
   private IChunkProvider worldChunkProvider = null;
   private LongHashMap worldChunkProviderMap = null;
   private int countLoadedChunksPrev = 0;
   private boolean firstWorldLoad = false;

   public RenderGlobal(Minecraft var1) {
      this.cloudRenderer = new cuz(var1);
      this.mc = var1;
      this.renderManager = var1.getRenderManager();
      this.renderEngine = var1.getTextureManager();
      this.renderEngine.f(amC);
      GL11.glTexParameteri(3553, 10242, 10497);
      GL11.glTexParameteri(3553, 10243, 10497);
      GlStateManager.bindTexture(0);
      this.updateDestroyBlockIcons();
      this.vboEnabled = OpenGlHelper.useVbo();
      if (this.vboEnabled) {
         this.renderContainer = new VboRenderList();
         this.renderChunkFactory = new VboChunkFactory();
      } else {
         this.renderContainer = new RenderList();
         this.renderChunkFactory = new ListChunkFactory();
      }

      this.vertexBufferFormat = new VertexFormat();
      this.vertexBufferFormat.addElement(new VertexFormatElement(0, VertexFormatElement.EnumType.FLOAT, VertexFormatElement.EnumUsage.POSITION, 3));
      this.generateStars();
      this.generateSky();
      this.generateSky2();
   }

   public static void drawSelectionBoundingBox(AxisAlignedBB var0) {
      Tessellator var1 = Tessellator.getInstance();
      WorldRenderer var2 = var1.getWorldRenderer();
      var2.begin(3, DefaultVertexFormats.aqD);
      var2.pos(var0.minX, var0.minY, var0.minZ).endVertex();
      var2.pos(var0.maxX, var0.minY, var0.minZ).endVertex();
      var2.pos(var0.maxX, var0.minY, var0.maxZ).endVertex();
      var2.pos(var0.minX, var0.minY, var0.maxZ).endVertex();
      var2.pos(var0.minX, var0.minY, var0.minZ).endVertex();
      var1.draw();
      var2.begin(3, DefaultVertexFormats.aqD);
      var2.pos(var0.minX, var0.maxY, var0.minZ).endVertex();
      var2.pos(var0.maxX, var0.maxY, var0.minZ).endVertex();
      var2.pos(var0.maxX, var0.maxY, var0.maxZ).endVertex();
      var2.pos(var0.minX, var0.maxY, var0.maxZ).endVertex();
      var2.pos(var0.minX, var0.maxY, var0.minZ).endVertex();
      var1.draw();
      var2.begin(1, DefaultVertexFormats.aqD);
      var2.pos(var0.minX, var0.minY, var0.minZ).endVertex();
      var2.pos(var0.minX, var0.maxY, var0.minZ).endVertex();
      var2.pos(var0.maxX, var0.minY, var0.minZ).endVertex();
      var2.pos(var0.maxX, var0.maxY, var0.minZ).endVertex();
      var2.pos(var0.maxX, var0.minY, var0.maxZ).endVertex();
      var2.pos(var0.maxX, var0.maxY, var0.maxZ).endVertex();
      var2.pos(var0.minX, var0.minY, var0.maxZ).endVertex();
      var2.pos(var0.minX, var0.maxY, var0.maxZ).endVertex();
      var1.draw();
   }

   public static void drawOutlinedBoundingBox(AxisAlignedBB var0, int var1, int var2, int var3, int var4) {
      Tessellator var5 = Tessellator.getInstance();
      WorldRenderer var6 = var5.getWorldRenderer();
      var6.begin(3, DefaultVertexFormats.aqE);
      var6.pos(var0.minX, var0.minY, var0.minZ).color(var1, var2, var3, var4).endVertex();
      var6.pos(var0.maxX, var0.minY, var0.minZ).color(var1, var2, var3, var4).endVertex();
      var6.pos(var0.maxX, var0.minY, var0.maxZ).color(var1, var2, var3, var4).endVertex();
      var6.pos(var0.minX, var0.minY, var0.maxZ).color(var1, var2, var3, var4).endVertex();
      var6.pos(var0.minX, var0.minY, var0.minZ).color(var1, var2, var3, var4).endVertex();
      var5.draw();
      var6.begin(3, DefaultVertexFormats.aqE);
      var6.pos(var0.minX, var0.maxY, var0.minZ).color(var1, var2, var3, var4).endVertex();
      var6.pos(var0.maxX, var0.maxY, var0.minZ).color(var1, var2, var3, var4).endVertex();
      var6.pos(var0.maxX, var0.maxY, var0.maxZ).color(var1, var2, var3, var4).endVertex();
      var6.pos(var0.minX, var0.maxY, var0.maxZ).color(var1, var2, var3, var4).endVertex();
      var6.pos(var0.minX, var0.maxY, var0.minZ).color(var1, var2, var3, var4).endVertex();
      var5.draw();
      var6.begin(1, DefaultVertexFormats.aqE);
      var6.pos(var0.minX, var0.minY, var0.minZ).color(var1, var2, var3, var4).endVertex();
      var6.pos(var0.minX, var0.maxY, var0.minZ).color(var1, var2, var3, var4).endVertex();
      var6.pos(var0.maxX, var0.minY, var0.minZ).color(var1, var2, var3, var4).endVertex();
      var6.pos(var0.maxX, var0.maxY, var0.minZ).color(var1, var2, var3, var4).endVertex();
      var6.pos(var0.maxX, var0.minY, var0.maxZ).color(var1, var2, var3, var4).endVertex();
      var6.pos(var0.maxX, var0.maxY, var0.maxZ).color(var1, var2, var3, var4).endVertex();
      var6.pos(var0.minX, var0.minY, var0.maxZ).color(var1, var2, var3, var4).endVertex();
      var6.pos(var0.minX, var0.maxY, var0.maxZ).color(var1, var2, var3, var4).endVertex();
      var5.draw();
   }

   @Override
   public void onResourceManagerReload(IResourceManager var1) {
      this.updateDestroyBlockIcons();
   }

   private void updateDestroyBlockIcons() {
      TextureMap var1 = this.mc.getTextureMapBlocks();

      for (int var2 = 0; var2 < this.destroyBlockIcons.length; var2++) {
         this.destroyBlockIcons[var2] = var1.getAtlasSprite("minecraft:blocks/destroy_stage_" + var2);
      }
   }

   public void makeEntityOutlineShader() {
      if (OpenGlHelper.alZ) {
         if (ShaderLinkHelper.getStaticShaderLinkHelper() == null) {
            ShaderLinkHelper.setNewStaticShaderLinkHelper();
         }

         ResourceLocation var1 = new ResourceLocation("shaders/post/entity_outline.json");

         try {
            this.entityOutlineShader = new ShaderGroup(this.mc.getTextureManager(), this.mc.getResourceManager(), this.mc.getFramebuffer(), var1);
            this.entityOutlineShader.createBindFramebuffers(this.mc.displayWidth, this.mc.displayHeight);
            this.entityOutlineFramebuffer = this.entityOutlineShader.getFramebufferRaw("final");
         } catch (IOException | JsonSyntaxException var3) {
            logger.warn("Failed to load shader: " + var1, var3);
            this.entityOutlineShader = null;
            this.entityOutlineFramebuffer = null;
         }
      } else {
         this.entityOutlineShader = null;
         this.entityOutlineFramebuffer = null;
      }
   }

   public void renderEntityOutlineFramebuffer() {
      if (this.isRenderEntityOutlines()) {
         GlStateManager.RH();
         GlStateManager.tryBlendFuncSeparate(770, 771, 0, 1);
         this.entityOutlineFramebuffer.framebufferRenderExt(this.mc.displayWidth, this.mc.displayHeight, false);
         GlStateManager.RG();
      }
   }

   protected boolean isRenderEntityOutlines() {
      return !cak.axp()
         && !cak.awS()
         && this.entityOutlineFramebuffer != null
         && this.entityOutlineShader != null
         && this.mc.thePlayer != null
         && this.mc.thePlayer.isSpectator()
         && this.mc.gameSettings.keyBindSpectatorOutlines.isKeyDown();
   }

   private void generateSky2() {
      Tessellator var1 = Tessellator.getInstance();
      WorldRenderer var2 = var1.getWorldRenderer();
      if (this.sky2VBO != null) {
         this.sky2VBO.deleteGlBuffers();
      }

      if (this.glSkyList2 >= 0) {
         GLAllocation.deleteDisplayLists(this.glSkyList2);
         this.glSkyList2 = -1;
      }

      if (this.vboEnabled) {
         this.sky2VBO = new net.minecraft.client.renderer.vertex.VertexBuffer(this.vertexBufferFormat);
         this.renderSky(var2, -16.0F, true);
         var2.finishDrawing();
         var2.reset();
         this.sky2VBO.bufferData(var2.getByteBuffer());
      } else {
         this.glSkyList2 = GLAllocation.generateDisplayLists(1);
         GL11.glNewList(this.glSkyList2, 4864);
         this.renderSky(var2, -16.0F, true);
         var1.draw();
         GL11.glEndList();
      }
   }

   private void generateSky() {
      Tessellator var1 = Tessellator.getInstance();
      WorldRenderer var2 = var1.getWorldRenderer();
      if (this.skyVBO != null) {
         this.skyVBO.deleteGlBuffers();
      }

      if (this.glSkyList >= 0) {
         GLAllocation.deleteDisplayLists(this.glSkyList);
         this.glSkyList = -1;
      }

      if (this.vboEnabled) {
         this.skyVBO = new net.minecraft.client.renderer.vertex.VertexBuffer(this.vertexBufferFormat);
         this.renderSky(var2, 16.0F, false);
         var2.finishDrawing();
         var2.reset();
         this.skyVBO.bufferData(var2.getByteBuffer());
      } else {
         this.glSkyList = GLAllocation.generateDisplayLists(1);
         GL11.glNewList(this.glSkyList, 4864);
         this.renderSky(var2, 16.0F, false);
         var1.draw();
         GL11.glEndList();
      }
   }

   private void renderSky(WorldRenderer var1, float var2, boolean var3) {
      byte var4 = 64;
      byte var5 = 6;
      var1.begin(7, DefaultVertexFormats.aqD);
      int var6 = (this.renderDistance / 64 + 1) * 64 + 64;

      for (int var7 = -var6; var7 <= var6; var7 += 64) {
         for (int var8 = -var6; var8 <= var6; var8 += 64) {
            float var9 = var7;
            float var10 = var7 + 64;
            if (var3) {
               var10 = var7;
               var9 = var7 + 64;
            }

            var1.pos(var9, var2, var8).endVertex();
            var1.pos(var10, var2, var8).endVertex();
            var1.pos(var10, var2, var8 + 64).endVertex();
            var1.pos(var9, var2, var8 + 64).endVertex();
         }
      }
   }

   private void generateStars() {
      Tessellator var1 = Tessellator.getInstance();
      WorldRenderer var2 = var1.getWorldRenderer();
      if (this.starVBO != null) {
         this.starVBO.deleteGlBuffers();
      }

      if (this.starGLCallList >= 0) {
         GLAllocation.deleteDisplayLists(this.starGLCallList);
         this.starGLCallList = -1;
      }

      if (this.vboEnabled) {
         this.starVBO = new net.minecraft.client.renderer.vertex.VertexBuffer(this.vertexBufferFormat);
         this.renderStars(var2);
         var2.finishDrawing();
         var2.reset();
         this.starVBO.bufferData(var2.getByteBuffer());
      } else {
         this.starGLCallList = GLAllocation.generateDisplayLists(1);
         GlStateManager.pushMatrix();
         GL11.glNewList(this.starGLCallList, 4864);
         this.renderStars(var2);
         var1.draw();
         GL11.glEndList();
         GlStateManager.popMatrix();
      }
   }

   private void renderStars(WorldRenderer var1) {
      Random var2 = new Random(10842L);
      var1.begin(7, DefaultVertexFormats.aqD);

      for (int var3 = 0; var3 < 1500; var3++) {
         double var4 = var2.nextFloat() * 2.0F - 1.0F;
         double var6 = var2.nextFloat() * 2.0F - 1.0F;
         double var8 = var2.nextFloat() * 2.0F - 1.0F;
         double var10 = 0.15F + var2.nextFloat() * 0.1F;
         double var12 = var4 * var4 + var6 * var6 + var8 * var8;
         if (var12 < 1.0 && var12 > 0.01) {
            var12 = 1.0 / Math.sqrt(var12);
            var4 *= var12;
            var6 *= var12;
            var8 *= var12;
            double var14 = var4 * 100.0;
            double var16 = var6 * 100.0;
            double var18 = var8 * 100.0;
            double var20 = Math.atan2(var4, var8);
            double var22 = Math.sin(var20);
            double var24 = Math.cos(var20);
            double var26 = Math.atan2(Math.sqrt(var4 * var4 + var8 * var8), var6);
            double var28 = Math.sin(var26);
            double var30 = Math.cos(var26);
            double var32 = var2.nextDouble() * Math.PI * 2.0;
            double var34 = Math.sin(var32);
            double var36 = Math.cos(var32);

            for (int var38 = 0; var38 < 4; var38++) {
               double var39 = 0.0;
               double var41 = ((var38 & 2) - 1) * var10;
               double var43 = ((var38 + 1 & 2) - 1) * var10;
               double var45 = 0.0;
               double var47 = var41 * var36 - var43 * var34;
               double var49 = var43 * var36 + var41 * var34;
               double var51 = var47 * var28 + 0.0 * var30;
               double var53 = 0.0 * var28 - var47 * var30;
               double var55 = var53 * var22 - var49 * var24;
               double var57 = var49 * var22 + var53 * var24;
               var1.pos(var14 + var55, var16 + var51, var18 + var57).endVertex();
            }
         }
      }
   }

   public void setWorldAndLoadRenderers(WorldClient var1) {
      if (this.theWorld != null) {
         this.theWorld.removeWorldAccess(this);
      }

      this.frustumUpdatePosX = Double.MIN_VALUE;
      this.frustumUpdatePosY = Double.MIN_VALUE;
      this.frustumUpdatePosZ = Double.MIN_VALUE;
      this.frustumUpdatePosChunkX = Integer.MIN_VALUE;
      this.frustumUpdatePosChunkY = Integer.MIN_VALUE;
      this.frustumUpdatePosChunkZ = Integer.MIN_VALUE;
      this.renderManager.set(var1);
      this.theWorld = var1;
      if (cak.axI()) {
         cnx.clear();
      }

      cuy.si();
      this.worldChunkProvider = null;
      this.worldChunkProviderMap = null;
      this.renderEnv.c(null, null);
      cwl.t(this.theWorld);
      if (var1 != null) {
         var1.addWorldAccess(this);
         this.loadRenderers();
      } else {
         this.chunksToUpdate.clear();
         this.Tc();
         if (this.viewFrustum != null) {
            this.viewFrustum.deleteGlResources();
         }

         this.viewFrustum = null;
      }
   }

   public void loadRenderers() {
      if (this.theWorld != null) {
         this.displayListEntitiesDirty = true;
         Blocks.leaves.setGraphicsLevel(cak.awd());
         Blocks.leaves2.setGraphicsLevel(cak.awd());
         BlockModelRenderer.QU();
         if (cak.axI()) {
            cnx.clear();
         }

         cop.jy();
         this.renderDistanceChunks = this.mc.gameSettings.renderDistanceChunks;
         this.renderDistance = this.renderDistanceChunks * 16;
         this.renderDistanceSq = this.renderDistance * this.renderDistance;
         boolean var1 = this.vboEnabled;
         this.vboEnabled = OpenGlHelper.useVbo();
         if (var1 && !this.vboEnabled) {
            this.renderContainer = new RenderList();
            this.renderChunkFactory = new ListChunkFactory();
         } else if (!var1 && this.vboEnabled) {
            this.renderContainer = new VboRenderList();
            this.renderChunkFactory = new VboChunkFactory();
         }

         this.generateStars();
         this.generateSky();
         this.generateSky2();
         if (this.viewFrustum != null) {
            this.viewFrustum.deleteGlResources();
         }

         this.stopChunkUpdates();
         synchronized (this.setTileEntities) {
            this.setTileEntities.clear();
         }

         this.viewFrustum = new ViewFrustum(this.theWorld, this.mc.gameSettings.renderDistanceChunks, this, this.renderChunkFactory);
         if (this.theWorld != null) {
            Entity var5 = this.mc.getRenderViewEntity();
            if (var5 != null) {
               this.viewFrustum.updateChunkPositions(var5.posX, var5.posZ);
            }
         }

         this.renderEntitiesStartupCounter = 2;
      }

      if (this.mc.thePlayer == null) {
         this.firstWorldLoad = true;
      }
   }

   protected void stopChunkUpdates() {
      this.chunksToUpdate.clear();
      this.renderDispatcher.stopChunkUpdates();
   }

   public void createBindEntityOutlineFbs(int var1, int var2) {
      if (OpenGlHelper.alZ && this.entityOutlineShader != null) {
         this.entityOutlineShader.createBindFramebuffers(var1, var2);
      }
   }

   public void renderEntities(Entity var1, ICamera var2, float var3) {
      byte var4 = 0;
      if (this.renderEntitiesStartupCounter > 0) {
         if (var4 > 0) {
            return;
         }

         this.renderEntitiesStartupCounter--;
      } else {
         double var5 = var1.prevPosX + (var1.posX - var1.prevPosX) * var3;
         double var7 = var1.prevPosY + (var1.posY - var1.prevPosY) * var3;
         double var9 = var1.prevPosZ + (var1.posZ - var1.prevPosZ) * var3;
         this.theWorld.theProfiler.ff("prepare");
         TileEntityRendererDispatcher.instance
            .cacheActiveRenderInfo(this.theWorld, this.mc.getTextureManager(), this.mc.fontRendererObj, this.mc.getRenderViewEntity(), var3);
         this.renderManager
            .cacheActiveRenderInfo(this.theWorld, this.mc.fontRendererObj, this.mc.getRenderViewEntity(), this.mc.pointedEntity, this.mc.gameSettings, var3);
         amE++;
         if (var4 == 0) {
            this.countEntitiesTotal = 0;
            this.countEntitiesRendered = 0;
            this.countEntitiesHidden = 0;
            this.countTileEntitiesRendered = 0;
         }

         Entity var11 = this.mc.getRenderViewEntity();
         double var12 = var11.lastTickPosX + (var11.posX - var11.lastTickPosX) * var3;
         double var14 = var11.lastTickPosY + (var11.posY - var11.lastTickPosY) * var3;
         double var16 = var11.lastTickPosZ + (var11.posZ - var11.lastTickPosZ) * var3;
         TileEntityRendererDispatcher.staticPlayerX = var12;
         TileEntityRendererDispatcher.staticPlayerY = var14;
         TileEntityRendererDispatcher.staticPlayerZ = var16;
         this.renderManager.setRenderPosition(var12, var14, var16);
         this.mc.entityRenderer.enableLightmap();
         this.theWorld.theProfiler.endStartSection("global");
         List var18 = this.theWorld.getLoadedEntityList();
         if (var4 == 0) {
            this.countEntitiesTotal = var18.size();
         }

         if (cak.avT() && this.mc.entityRenderer.fogStandard) {
            GlStateManager.disableFog();
         }

         for (int var19 = 0; var19 < this.theWorld.weatherEffects.size(); var19++) {
            Entity var20 = this.theWorld.weatherEffects.get(var19);
            this.countEntitiesRendered++;
            if (var20.isInRangeToRender3d(var5, var7, var9)) {
               this.renderManager.renderEntitySimple(var20, var3);
            }
         }

         if (this.isRenderEntityOutlines()) {
            GlStateManager.depthFunc(519);
            GlStateManager.disableFog();
            this.entityOutlineFramebuffer.framebufferClear();
            this.entityOutlineFramebuffer.bindFramebuffer(false);
            this.theWorld.theProfiler.endStartSection("entityOutlines");
            RenderHelper.disableStandardItemLighting();
            this.renderManager.setRenderOutlines(true);
            Entity var38 = this.mc.getRenderViewEntity();
            boolean var40 = this.mc.gameSettings.thirdPersonView != 0 || var38 instanceof EntityLivingBase && ((EntityLivingBase)var38).isPlayerSleeping();
            int var21 = 0;

            for (int var22 = var18.size(); var21 < var22; var21++) {
               Entity var23 = (Entity)var18.get(var21);
               if (var23 instanceof EntityPlayer
                  && (var23 != var38 || var40)
                  && var23.isInRangeToRender3d(var5, var7, var9)
                  && (var23.ignoreFrustumCheck || var23.riddenByEntity == this.mc.thePlayer || var2.isBoundingBoxInFrustum(var23.getEntityBoundingBox()))) {
                  this.renderManager.renderEntitySimple(var23, var3);
               }
            }

            this.renderManager.setRenderOutlines(false);
            RenderHelper.enableStandardItemLighting();
            GlStateManager.depthMask(false);
            this.entityOutlineShader.loadShaderGroup(var3);
            GlStateManager.enableLighting();
            GlStateManager.depthMask(true);
            this.mc.getFramebuffer().bindFramebuffer(false);
            GlStateManager.enableFog();
            GlStateManager.RH();
            GlStateManager.enableColorMaterial();
            GlStateManager.depthFunc(515);
            GlStateManager.enableDepth();
            GlStateManager.LH();
         }

         this.theWorld.theProfiler.endStartSection("entities");
         boolean var39 = cak.axp();
         if (var39) {
            cwl.aNE();
         }

         RenderItemFrame.WG();
         boolean var41 = this.mc.gameSettings.fancyGraphics;
         this.mc.gameSettings.fancyGraphics = cak.awg();
         boolean var42 = cwl.bhm && !this.mc.thePlayer.isSpectator();
         Entity var43 = this.mc.getRenderViewEntity();
         EntityPlayerSP var44 = this.mc.thePlayer;
         boolean var24 = var42
            || this.mc.gameSettings.thirdPersonView != 0
            || var43 instanceof EntityLivingBase && ((EntityLivingBase)var43).isPlayerSleeping();
         BlockPos.MutableBlockPos var25 = this.entityRenderBlockPos;

         for (RenderGlobal.ContainerLocalRenderInformation var27 : this.renderInfosEntities) {
            RenderChunk var28 = var27.renderChunk;
            ClassInheritanceMultiMap var29 = var28.UX().getEntityLists()[var28.getPosition().getY() >> 4];
            if (!var29.isEmpty()) {
               for (Entity var31 : var29) {
                  boolean var32 = var31.riddenByEntity == var44 || this.renderManager.shouldRender(var31, var2, var5, var7, var9);
                  if (!var32) {
                     if (var31 instanceof EntityWitherSkull) {
                        this.renderedEntity = var31;
                        if (var39) {
                           cwl.aD(var31);
                        }

                        this.renderManager.renderWitherSkull(var31, var3);
                        this.renderedEntity = null;
                     }
                  } else if (var31 != var43 || var24) {
                     double var33 = var31.posY;
                     boolean var35 = var33 >= 0.0
                        && var33 < 256.0
                        && !this.theWorld
                           .isBlockLoaded(var25.set(MathHelper.floor_double(var31.posX), MathHelper.floor_double(var33), MathHelper.floor_double(var31.posZ)));
                     if (!var35) {
                        this.countEntitiesRendered++;
                        this.renderedEntity = var31;
                        if (var39) {
                           cwl.aD(var31);
                        }

                        this.renderManager.renderEntitySimple(var31, var3);
                        this.renderedEntity = null;
                     }
                  }
               }
            }
         }

         this.mc.gameSettings.fancyGraphics = var41;
         if (var39) {
            cwl.aNH();
            cwl.aNM();
         }

         this.theWorld.theProfiler.endStartSection("blockentities");
         RenderHelper.enableStandardItemLighting();
         TileEntitySignRenderer.WJ();

         for (RenderGlobal.ContainerLocalRenderInformation var48 : this.renderInfos) {
            List var51 = var48.renderChunk.getCompiledChunk().getTileEntities();
            if (!var51.isEmpty()) {
               for (TileEntity var56 : var51) {
                  AxisAlignedBB var59 = var56.getRenderBoundingBox();
                  if (var59 == null || var2.isBoundingBoxInFrustum(var59)) {
                     if (var39) {
                        cwl.k(var56);
                     }

                     TileEntityRendererDispatcher.instance.renderTileEntity(var56, var3, -1);
                     this.countTileEntitiesRendered++;
                  }
               }
            }
         }

         synchronized (this.setTileEntities) {
            for (TileEntity var52 : this.setTileEntities) {
               if (var39) {
                  cwl.k(var52);
               }

               TileEntityRendererDispatcher.instance.renderTileEntity(var52, var3, -1);
            }
         }

         this.renderOverlayDamaged = true;
         this.SP();

         for (DestroyBlockProgress var50 : this.damagedBlocks.values()) {
            BlockPos var53 = var50.getPosition();
            TileEntity var55 = this.theWorld.getTileEntity(var53);
            if (var55 instanceof TileEntityChest var57) {
               if (var57.adjacentChestXNeg != null) {
                  var53 = var53.offset(EnumFacing.WEST);
                  var55 = this.theWorld.getTileEntity(var53);
               } else if (var57.adjacentChestZNeg != null) {
                  var53 = var53.offset(EnumFacing.NORTH);
                  var55 = this.theWorld.getTileEntity(var53);
               }
            }

            Block var58 = this.theWorld.getBlockState(var53).getBlock();
            boolean var60 = var55 != null
               && (var58 instanceof BlockChest || var58 instanceof BlockEnderChest || var58 instanceof BlockSign || var58 instanceof BlockSkull);
            if (var60) {
               if (var39) {
                  cwl.k(var55);
               }

               TileEntityRendererDispatcher.instance.renderTileEntity(var55, var3, var50.getPartialBlockDamage());
            }
         }

         this.postRenderDamagedBlocks();
         this.renderOverlayDamaged = false;
         if (var39) {
            cwl.aNN();
         }

         amE--;
         this.mc.entityRenderer.disableLightmap();
         this.mc.mcProfiler.endSection();
      }
   }

   public String getDebugInfoRenders() {
      int var1 = this.viewFrustum.renderChunks.length;
      int var2 = 0;

      for (RenderGlobal.ContainerLocalRenderInformation var4 : this.renderInfos) {
         CompiledChunk var5 = var4.renderChunk.compiledChunk;
         if (var5 != CompiledChunk.DUMMY && !var5.isEmpty()) {
            var2++;
         }
      }

      return String.format(
         "C: %d/%d %sD: %d, %s", var2, var1, this.mc.renderChunksMany ? "(s) " : "", this.renderDistanceChunks, this.renderDispatcher.getDebugInfo()
      );
   }

   public String SM() {
      return "E: "
         + this.countEntitiesRendered
         + "/"
         + this.countEntitiesTotal
         + ", B: "
         + this.countEntitiesHidden
         + ", I: "
         + (this.countEntitiesTotal - this.countEntitiesHidden - this.countEntitiesRendered)
         + ", "
         + cak.avw();
   }

   public void setupTerrain(Entity var1, double var2, ICamera var4, int var5, boolean var6) {
      if (this.mc.gameSettings.renderDistanceChunks != this.renderDistanceChunks) {
         this.loadRenderers();
      }

      this.theWorld.theProfiler.ff("camera");
      double var7 = var1.posX - this.frustumUpdatePosX;
      double var9 = var1.posY - this.frustumUpdatePosY;
      double var11 = var1.posZ - this.frustumUpdatePosZ;
      if (this.frustumUpdatePosChunkX != var1.chunkCoordX
         || this.frustumUpdatePosChunkY != var1.chunkCoordY
         || this.frustumUpdatePosChunkZ != var1.chunkCoordZ
         || var7 * var7 + var9 * var9 + var11 * var11 > 16.0) {
         this.frustumUpdatePosX = var1.posX;
         this.frustumUpdatePosY = var1.posY;
         this.frustumUpdatePosZ = var1.posZ;
         this.frustumUpdatePosChunkX = var1.chunkCoordX;
         this.frustumUpdatePosChunkY = var1.chunkCoordY;
         this.frustumUpdatePosChunkZ = var1.chunkCoordZ;
         this.viewFrustum.updateChunkPositions(var1.posX, var1.posZ);
      }

      if (cak.axI()) {
         cnx.a(this);
      }

      this.theWorld.theProfiler.endStartSection("renderlistcamera");
      double var13 = var1.lastTickPosX + (var1.posX - var1.lastTickPosX) * var2;
      double var15 = var1.lastTickPosY + (var1.posY - var1.lastTickPosY) * var2;
      double var17 = var1.lastTickPosZ + (var1.posZ - var1.lastTickPosZ) * var2;
      this.renderContainer.initialize(var13, var15, var17);
      this.theWorld.theProfiler.endStartSection("cull");
      if (this.debugFixedClippingHelper != null) {
         Frustum var19 = new Frustum(this.debugFixedClippingHelper);
         var19.setPosition(this.debugTerrainFrustumPosition.x, this.debugTerrainFrustumPosition.y, this.debugTerrainFrustumPosition.z);
         var4 = var19;
      }

      this.mc.mcProfiler.endStartSection("culling");
      BlockPos var39 = new BlockPos(var13, var15 + var1.getEyeHeight(), var17);
      RenderChunk var20 = this.viewFrustum.getRenderChunk(var39);
      new BlockPos(MathHelper.floor_double(var13 / 16.0) * 16, MathHelper.floor_double(var15 / 16.0) * 16, MathHelper.floor_double(var17 / 16.0) * 16);
      this.displayListEntitiesDirty = this.displayListEntitiesDirty
         || !this.chunksToUpdate.isEmpty()
         || var1.posX != this.lastViewEntityX
         || var1.posY != this.lastViewEntityY
         || var1.posZ != this.lastViewEntityZ
         || var1.rotationPitch != this.lastViewEntityPitch
         || var1.rotationYaw != this.lastViewEntityYaw;
      this.lastViewEntityX = var1.posX;
      this.lastViewEntityY = var1.posY;
      this.lastViewEntityZ = var1.posZ;
      this.lastViewEntityPitch = var1.rotationPitch;
      this.lastViewEntityYaw = var1.rotationYaw;
      boolean var21 = this.debugFixedClippingHelper != null;
      this.mc.mcProfiler.endStartSection("update");
      coc.aVa.aJy();
      int var22 = this.SZ();
      if (var22 != this.countLoadedChunksPrev) {
         this.countLoadedChunksPrev = var22;
         this.displayListEntitiesDirty = true;
      }

      int var23 = 256;
      if (!cuy.UG()) {
         this.displayListEntitiesDirty = true;
      }

      if (!var21 && this.displayListEntitiesDirty && cak.Jn()) {
         var23 = cuy.a(this.theWorld, var1, this.renderDistanceChunks);
      }

      RenderChunk var24 = this.viewFrustum.getRenderChunk(new BlockPos(var1.posX, var1.posY, var1.posZ));
      if (cwl.bhm) {
         this.renderInfos = this.renderInfosShadow;
         this.renderInfosEntities = this.renderInfosEntitiesShadow;
         this.renderInfosTileEntities = this.renderInfosTileEntitiesShadow;
         if (!var21 && this.displayListEntitiesDirty) {
            this.Tc();
            if (var24 != null && var24.getPosition().getY() > var23) {
               this.renderInfosEntities.add(var24.UZ());
            }

            Iterator var25 = cwo.a(this.theWorld, var2, var1, this.renderDistanceChunks, this.viewFrustum);

            while (var25.hasNext()) {
               RenderChunk var26 = (RenderChunk)var25.next();
               if (var26 != null && var26.getPosition().getY() <= var23) {
                  RenderGlobal.ContainerLocalRenderInformation var27 = var26.UZ();
                  if (!var26.compiledChunk.isEmpty() || var26.isNeedsUpdate()) {
                     this.renderInfos.add(var27);
                  }

                  if (cyx.d(var26.UX())) {
                     this.renderInfosEntities.add(var27);
                  }

                  if (var26.getCompiledChunk().getTileEntities().size() > 0) {
                     this.renderInfosTileEntities.add(var27);
                  }
               }
            }
         }
      } else {
         this.renderInfos = this.renderInfosNormal;
         this.renderInfosEntities = this.renderInfosEntitiesNormal;
         this.renderInfosTileEntities = this.renderInfosTileEntitiesNormal;
      }

      if (!var21 && this.displayListEntitiesDirty && !cwl.bhm) {
         this.displayListEntitiesDirty = false;
         this.Tc();
         this.visibilityDeque.clear();
         Deque var40 = this.visibilityDeque;
         boolean var42 = this.mc.renderChunksMany;
         if (var20 != null && var20.getPosition().getY() <= var23) {
            boolean var45 = false;
            RenderGlobal.ContainerLocalRenderInformation var48 = new RenderGlobal.ContainerLocalRenderInformation(var20, null, 0);
            Set var51 = amD;
            if (var51.size() == 1) {
               l var54 = this.b(var1, var2);
               EnumFacing var57 = EnumFacing.getFacingFromVector(var54.x, var54.y, var54.z).getOpposite();
               if (var57 == null) {
                  var57 = EnumFacing.NORTH;
               }

               var51.remove(var57);
            }

            if (var51.isEmpty()) {
               var45 = true;
            }

            if (var45 && !var6) {
               this.renderInfos.add(var48);
            } else {
               if (var6 && this.theWorld.getBlockState(var39).getBlock().isOpaqueCube()) {
                  var42 = false;
               }

               var20.setFrameIndex(var5);
               var40.add(var48);
            }
         } else {
            int var44 = var39.getY() > 0 ? Math.min(var23, 248) : 8;
            if (var24 != null) {
               this.renderInfosEntities.add(var24.UZ());
            }

            for (int var28 = -this.renderDistanceChunks; var28 <= this.renderDistanceChunks; var28++) {
               for (int var29 = -this.renderDistanceChunks; var29 <= this.renderDistanceChunks; var29++) {
                  RenderChunk var30 = this.viewFrustum.getRenderChunk(new BlockPos((var28 << 4) + 8, var44, (var29 << 4) + 8));
                  if (var30 != null && var30.a(var4, var5)) {
                     var30.setFrameIndex(var5);
                     RenderGlobal.ContainerLocalRenderInformation var31 = var30.UZ();
                     var31.a(null, 0);
                     var40.add(var31);
                  }
               }
            }
         }

         this.mc.mcProfiler.ff("iteration");
         boolean var46 = cak.avU();

         while (!var40.isEmpty()) {
            RenderGlobal.ContainerLocalRenderInformation var49 = (RenderGlobal.ContainerLocalRenderInformation)var40.poll();
            RenderChunk var52 = var49.renderChunk;
            EnumFacing var55 = var49.facing;
            CompiledChunk var58 = var52.compiledChunk;
            if (!var58.isEmpty() || var52.isNeedsUpdate()) {
               this.renderInfos.add(var49);
            }

            if (cyx.d(var52.UX())) {
               this.renderInfosEntities.add(var49);
            }

            if (var58.getTileEntities().size() > 0) {
               this.renderInfosTileEntities.add(var49);
            }

            for (EnumFacing var35 : var42 ? cuy.jJ(var49.setFacing) : EnumFacing.VALUES) {
               if (!var42 || var55 == null || var58.isVisible(var55.getOpposite(), var35)) {
                  RenderChunk var36 = this.a(var39, var52, var35, var46, var23);
                  if (var36 != null && var36.setFrameIndex(var5) && var36.a(var4, var5)) {
                     int var37 = var49.setFacing | 1 << var35.ordinal();
                     RenderGlobal.ContainerLocalRenderInformation var38 = var36.UZ();
                     var38.a(var35, var37);
                     var40.add(var38);
                  }
               }
            }
         }

         this.mc.mcProfiler.endSection();
      }

      this.mc.mcProfiler.endStartSection("captureFrustum");
      if (this.debugFixTerrainFrustum) {
         this.fixTerrainFrustum(var13, var15, var17);
         this.debugFixTerrainFrustum = false;
      }

      coc.aVa.aJz();
      if (cwl.bhm) {
         cwl.aOh();
      } else {
         this.mc.mcProfiler.endStartSection("rebuildNear");
         this.renderDispatcher.clearChunkUpdates();
         Set var41 = this.chunksToUpdate;
         this.chunksToUpdate = Sets.newLinkedHashSet();
         coc.aUZ.aJy();

         for (RenderGlobal.ContainerLocalRenderInformation var47 : this.renderInfos) {
            RenderChunk var50 = var47.renderChunk;
            if (var50.isNeedsUpdate() || var41.contains(var50)) {
               this.displayListEntitiesDirty = true;
               BlockPos var53 = var50.getPosition();
               boolean var56 = var39.distanceSq(var53.getX() + 8, var53.getY() + 8, var53.getZ() + 8) < 768.0;
               if (!var56) {
                  this.chunksToUpdate.add(var50);
               } else if (!var50.PQ()) {
                  this.chunksToUpdateForced.add(var50);
               } else {
                  this.mc.mcProfiler.ff("build near");
                  this.renderDispatcher.updateChunkNow(var50);
                  var50.setNeedsUpdate(false);
                  this.mc.mcProfiler.endSection();
               }
            }
         }

         coc.aUZ.aJz();
         this.chunksToUpdate.addAll(var41);
         this.mc.mcProfiler.endSection();
      }
   }

   private boolean isPositionInRenderChunk(BlockPos var1, RenderChunk var2) {
      BlockPos var3 = var2.getPosition();
      return MathHelper.abs_int(var1.getX() - var3.getX()) <= 16
         && MathHelper.abs_int(var1.getY() - var3.getY()) <= 16
         && MathHelper.abs_int(var1.getZ() - var3.getZ()) <= 16;
   }

   private Set<EnumFacing> getVisibleFacings(BlockPos var1) {
      VisGraph var2 = new VisGraph();
      BlockPos var3 = new BlockPos(var1.getX() >> 4 << 4, var1.getY() >> 4 << 4, var1.getZ() >> 4 << 4);
      Chunk var4 = this.theWorld.getChunkFromBlockCoords(var3);

      for (BlockPos.MutableBlockPos var6 : BlockPos.getAllInBoxMutable(var3, var3.add(15, 15, 15))) {
         if (var4.getBlock(var6).isOpaqueCube()) {
            var2.func_178606_a(var6);
         }
      }

      return var2.func_178609_b(var1);
   }

   private RenderChunk a(BlockPos var1, RenderChunk var2, EnumFacing var3, boolean var4, int var5) {
      RenderChunk var6 = var2.k(var3);
      if (var6 == null) {
         return null;
      }

      if (var6.getPosition().getY() > var5) {
         return null;
      }

      if (var4) {
         BlockPos var7 = var6.getPosition();
         int var8 = var1.getX() - var7.getX();
         int var9 = var1.getZ() - var7.getZ();
         int var10 = var8 * var8 + var9 * var9;
         if (var10 > this.renderDistanceSq) {
            return null;
         }
      }

      return var6;
   }

   private void fixTerrainFrustum(double var1, double var3, double var5) {
      this.debugFixedClippingHelper = new ClippingHelperImpl();
      ((ClippingHelperImpl)this.debugFixedClippingHelper).init();
      Matrix4f var7 = new Matrix4f(this.debugFixedClippingHelper.modelviewMatrix);
      var7.aUh();
      Matrix4f var8 = new Matrix4f(this.debugFixedClippingHelper.projectionMatrix);
      var8.aUh();
      Matrix4f var9 = new Matrix4f();
      Matrix4f.c(var8, var7, var9);
      var9.aUf();
      this.debugTerrainFrustumPosition.x = var1;
      this.debugTerrainFrustumPosition.y = var3;
      this.debugTerrainFrustumPosition.z = var5;
      this.debugTerrainMatrix[0] = new m(-1.0F, -1.0F, -1.0F, 1.0F);
      this.debugTerrainMatrix[1] = new m(1.0F, -1.0F, -1.0F, 1.0F);
      this.debugTerrainMatrix[2] = new m(1.0F, 1.0F, -1.0F, 1.0F);
      this.debugTerrainMatrix[3] = new m(-1.0F, 1.0F, -1.0F, 1.0F);
      this.debugTerrainMatrix[4] = new m(-1.0F, -1.0F, 1.0F, 1.0F);
      this.debugTerrainMatrix[5] = new m(1.0F, -1.0F, 1.0F, 1.0F);
      this.debugTerrainMatrix[6] = new m(1.0F, 1.0F, 1.0F, 1.0F);
      this.debugTerrainMatrix[7] = new m(-1.0F, 1.0F, 1.0F, 1.0F);

      for (int var10 = 0; var10 < 8; var10++) {
         Matrix4f.a(var9, this.debugTerrainMatrix[var10], this.debugTerrainMatrix[var10]);
         this.debugTerrainMatrix[var10].x = this.debugTerrainMatrix[var10].x / this.debugTerrainMatrix[var10].yG;
         this.debugTerrainMatrix[var10].y = this.debugTerrainMatrix[var10].y / this.debugTerrainMatrix[var10].yG;
         this.debugTerrainMatrix[var10].z = this.debugTerrainMatrix[var10].z / this.debugTerrainMatrix[var10].yG;
         this.debugTerrainMatrix[var10].yG = 1.0F;
      }
   }

   protected l b(Entity var1, double var2) {
      float var4 = (float)(var1.prevRotationPitch + (var1.rotationPitch - var1.prevRotationPitch) * var2);
      float var5 = (float)(var1.prevRotationYaw + (var1.rotationYaw - var1.prevRotationYaw) * var2);
      if (Minecraft.getMinecraft().gameSettings.thirdPersonView == 2) {
         var4 += 180.0F;
      }

      float var6 = MathHelper.cos(-var5 * (float) (Math.PI / 180.0) - (float) Math.PI);
      float var7 = MathHelper.eS(-var5 * (float) (Math.PI / 180.0) - (float) Math.PI);
      float var8 = -MathHelper.cos(-var4 * (float) (Math.PI / 180.0));
      float var9 = MathHelper.eS(-var4 * (float) (Math.PI / 180.0));
      return new l(var7 * var8, var9, var6 * var8);
   }

   public int renderBlockLayer(EnumWorldBlockLayer var1, double var2, int var4, Entity var5) {
      RenderHelper.disableStandardItemLighting();
      if (var1 == EnumWorldBlockLayer.TRANSLUCENT && !cwl.bhm) {
         this.mc.mcProfiler.ff("translucent_sort");
         double var6 = var5.posX - this.prevRenderSortX;
         double var8 = var5.posY - this.prevRenderSortY;
         double var10 = var5.posZ - this.prevRenderSortZ;
         if (var6 * var6 + var8 * var8 + var10 * var10 > 1.0) {
            this.prevRenderSortX = var5.posX;
            this.prevRenderSortY = var5.posY;
            this.prevRenderSortZ = var5.posZ;
            int var12 = 0;
            this.chunksToResortTransparency.clear();

            for (RenderGlobal.ContainerLocalRenderInformation var14 : this.renderInfos) {
               if (var14.renderChunk.compiledChunk.isLayerStarted(var1) && var12++ < 15) {
                  this.chunksToResortTransparency.add(var14.renderChunk);
               }
            }
         }

         this.mc.mcProfiler.endSection();
      }

      this.mc.mcProfiler.ff("filterempty");
      int var15 = 0;
      boolean var7 = var1 == EnumWorldBlockLayer.TRANSLUCENT;
      int var16 = var7 ? this.renderInfos.size() - 1 : 0;
      int var9 = var7 ? -1 : this.renderInfos.size();
      int var17 = var7 ? -1 : 1;

      for (int var11 = var16; var11 != var9; var11 += var17) {
         RenderChunk var18 = this.renderInfos.get(var11).renderChunk;
         if (!var18.getCompiledChunk().isLayerEmpty(var1)) {
            var15++;
            this.renderContainer.addRenderChunk(var18, var1);
         }
      }

      if (var15 != 0) {
         if (cak.avT() && this.mc.entityRenderer.fogStandard) {
            GlStateManager.disableFog();
         }

         this.mc.mcProfiler.endStartSection("render_" + var1);
         this.renderBlockLayer(var1);
      }

      this.mc.mcProfiler.endSection();
      return var15;
   }

   private void renderBlockLayer(EnumWorldBlockLayer var1) {
      this.mc.entityRenderer.enableLightmap();
      if (OpenGlHelper.useVbo()) {
         GL11.glEnableClientState(32884);
         OpenGlHelper.setClientActiveTexture(OpenGlHelper.alB);
         GL11.glEnableClientState(32888);
         OpenGlHelper.setClientActiveTexture(OpenGlHelper.alC);
         GL11.glEnableClientState(32888);
         OpenGlHelper.setClientActiveTexture(OpenGlHelper.alB);
         GL11.glEnableClientState(32886);
      }

      if (cak.axp()) {
         cwm.m(var1);
      }

      this.renderContainer.renderChunkLayer(var1);
      if (cak.axp()) {
         cwm.n(var1);
      }

      if (OpenGlHelper.useVbo()) {
         for (VertexFormatElement var3 : DefaultVertexFormats.aqx.getElements()) {
            VertexFormatElement.EnumUsage var4 = var3.getUsage();
            int var5 = var3.getIndex();
            switch (var4) {
               case POSITION:
                  GL11.glDisableClientState(32884);
                  break;
               case UV:
                  OpenGlHelper.setClientActiveTexture(OpenGlHelper.alB + var5);
                  GL11.glDisableClientState(32888);
                  OpenGlHelper.setClientActiveTexture(OpenGlHelper.alB);
                  break;
               case COLOR:
                  GL11.glDisableClientState(32886);
                  GlStateManager.resetColor();
            }
         }
      }

      this.mc.entityRenderer.disableLightmap();
   }

   private void cleanupDamagedBlocks(Iterator<DestroyBlockProgress> var1) {
      while (var1.hasNext()) {
         DestroyBlockProgress var2 = (DestroyBlockProgress)var1.next();
         int var3 = var2.getCreationCloudUpdateTick();
         if (this.cloudTickCounter - var3 > 400) {
            var1.remove();
         }
      }
   }

   public void SN() {
      if (cak.axp()) {
         if (d.kR(61) && d.kR(24)) {
            cxs var1 = new cxs(null, cak.axq());
            cak.Iy().displayGuiScreen(var1);
         }

         if (d.kR(61) && d.kR(19)) {
            cwl.aNc();
            cwl.aME();
         }
      }

      this.cloudTickCounter++;
      if (this.cloudTickCounter % 20 == 0) {
         this.cleanupDamagedBlocks(this.damagedBlocks.values().iterator());
      }
   }

   private void SO() {
      if (cak.awF()) {
         GlStateManager.disableFog();
         GlStateManager.Rz();
         GlStateManager.RH();
         GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
         RenderHelper.disableStandardItemLighting();
         GlStateManager.depthMask(false);
         this.renderEngine.f(amB);
         Tessellator var1 = Tessellator.getInstance();
         WorldRenderer var2 = var1.getWorldRenderer();

         for (int var3 = 0; var3 < 6; var3++) {
            GlStateManager.pushMatrix();
            if (var3 == 1) {
               GlStateManager.rotate(90.0F, 1.0F, 0.0F, 0.0F);
            }

            if (var3 == 2) {
               GlStateManager.rotate(-90.0F, 1.0F, 0.0F, 0.0F);
            }

            if (var3 == 3) {
               GlStateManager.rotate(180.0F, 1.0F, 0.0F, 0.0F);
            }

            if (var3 == 4) {
               GlStateManager.rotate(90.0F, 0.0F, 0.0F, 1.0F);
            }

            if (var3 == 5) {
               GlStateManager.rotate(-90.0F, 0.0F, 0.0F, 1.0F);
            }

            var2.begin(7, DefaultVertexFormats.aqH);
            int var4 = 40;
            int var5 = 40;
            int var6 = 40;
            if (cak.axg()) {
               Vec3 var7 = new Vec3(var4 / 255.0, var5 / 255.0, var6 / 255.0);
               var7 = cnj.b(var7, this.theWorld, this.mc.getRenderViewEntity(), 0.0F);
               var4 = (int)(var7.xCoord * 255.0);
               var5 = (int)(var7.yCoord * 255.0);
               var6 = (int)(var7.zCoord * 255.0);
            }

            var2.pos(-100.0, -100.0, -100.0).tex(0.0, 0.0).color(var4, var5, var6, 255).endVertex();
            var2.pos(-100.0, -100.0, 100.0).tex(0.0, 16.0).color(var4, var5, var6, 255).endVertex();
            var2.pos(100.0, -100.0, 100.0).tex(16.0, 16.0).color(var4, var5, var6, 255).endVertex();
            var2.pos(100.0, -100.0, -100.0).tex(16.0, 0.0).color(var4, var5, var6, 255).endVertex();
            var1.draw();
            GlStateManager.popMatrix();
         }

         GlStateManager.depthMask(true);
         GlStateManager.enableTexture2D();
         GlStateManager.LH();
         GlStateManager.RG();
      }
   }

   public void renderSky(float var1, int var2) {
      if (this.mc.theWorld.provider.getDimensionId() == 1) {
         this.SO();
      } else if (this.mc.theWorld.provider.isSurfaceWorld()) {
         GlStateManager.disableTexture2D();
         boolean var3 = cak.axp();
         if (var3) {
            cwl.RS();
         }

         Vec3 var4 = this.theWorld.h(this.mc.getRenderViewEntity(), var1);
         var4 = cnj.a(var4, this.mc.theWorld, this.mc.getRenderViewEntity().posX, this.mc.getRenderViewEntity().posY + 1.0, this.mc.getRenderViewEntity().posZ);
         if (var3) {
            cwl.y(var4);
         }

         float var5 = (float)var4.xCoord;
         float var6 = (float)var4.yCoord;
         float var7 = (float)var4.zCoord;
         if (var2 != 2) {
            float var8 = (var5 * 30.0F + var6 * 59.0F + var7 * 11.0F) / 100.0F;
            float var9 = (var5 * 30.0F + var6 * 70.0F) / 100.0F;
            float var10 = (var5 * 30.0F + var7 * 70.0F) / 100.0F;
            var5 = var8;
            var6 = var9;
            var7 = var10;
         }

         GlStateManager.color(var5, var6, var7);
         Tessellator var21 = Tessellator.getInstance();
         WorldRenderer var22 = var21.getWorldRenderer();
         GlStateManager.depthMask(false);
         GlStateManager.enableFog();
         if (var3) {
            cwl.RJ();
         }

         GlStateManager.color(var5, var6, var7);
         if (var3) {
            cwl.aNy();
         }

         if (cak.awF()) {
            if (this.vboEnabled) {
               this.skyVBO.bindBuffer();
               GL11.glEnableClientState(32884);
               GL11.glVertexPointer(3, 5126, 12, 0L);
               this.skyVBO.drawArrays(7);
               this.skyVBO.unbindBuffer();
               GL11.glDisableClientState(32884);
            } else {
               GlStateManager.di(this.glSkyList);
            }
         }

         GlStateManager.disableFog();
         if (var3) {
            cwl.RK();
         }

         GlStateManager.Rz();
         GlStateManager.RH();
         GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
         RenderHelper.disableStandardItemLighting();
         float[] var23 = this.theWorld.provider.calcSunriseSunsetColors(this.theWorld.getCelestialAngle(var1), var1);
         if (var23 != null && cak.awG()) {
            GlStateManager.disableTexture2D();
            if (var3) {
               cwl.RS();
            }

            GlStateManager.shadeModel(7425);
            GlStateManager.pushMatrix();
            GlStateManager.rotate(90.0F, 1.0F, 0.0F, 0.0F);
            GlStateManager.rotate(MathHelper.eS(this.theWorld.getCelestialAngleRadians(var1)) < 0.0F ? 180.0F : 0.0F, 0.0F, 0.0F, 1.0F);
            GlStateManager.rotate(90.0F, 0.0F, 0.0F, 1.0F);
            float var11 = var23[0];
            float var12 = var23[1];
            float var13 = var23[2];
            if (var2 != 2) {
               float var14 = (var11 * 30.0F + var12 * 59.0F + var13 * 11.0F) / 100.0F;
               float var15 = (var11 * 30.0F + var12 * 70.0F) / 100.0F;
               float var16 = (var11 * 30.0F + var13 * 70.0F) / 100.0F;
               var11 = var14;
               var12 = var15;
               var13 = var16;
            }

            var22.begin(6, DefaultVertexFormats.aqE);
            var22.pos(0.0, 100.0, 0.0).color(var11, var12, var13, var23[3]).endVertex();
            byte var29 = 16;

            for (int var32 = 0; var32 <= 16; var32++) {
               float var34 = var32 * (float) Math.PI * 2.0F / 16.0F;
               float var17 = MathHelper.eS(var34);
               float var18 = MathHelper.cos(var34);
               var22.pos(var17 * 120.0F, var18 * 120.0F, -var18 * 40.0F * var23[3]).color(var23[0], var23[1], var23[2], 0.0F).endVertex();
            }

            var21.draw();
            GlStateManager.popMatrix();
            GlStateManager.shadeModel(7424);
         }

         GlStateManager.enableTexture2D();
         if (var3) {
            cwl.RR();
         }

         GlStateManager.tryBlendFuncSeparate(770, 1, 1, 0);
         GlStateManager.pushMatrix();
         float var24 = 1.0F - this.theWorld.getRainStrength(var1);
         GlStateManager.color(1.0F, 1.0F, 1.0F, var24);
         GlStateManager.rotate(-90.0F, 0.0F, 1.0F, 0.0F);
         cnu.a(this.theWorld, this.renderEngine, var1);
         if (var3) {
            cwl.aNl();
         }

         GlStateManager.rotate(this.theWorld.getCelestialAngle(var1) * 360.0F, 1.0F, 0.0F, 0.0F);
         if (var3) {
            cwl.aNm();
         }

         float var25 = 30.0F;
         if (cak.awH()) {
            this.renderEngine.f(amz);
            var22.begin(7, DefaultVertexFormats.aqF);
            var22.pos(-var25, 100.0, -var25).tex(0.0, 0.0).endVertex();
            var22.pos(var25, 100.0, -var25).tex(1.0, 0.0).endVertex();
            var22.pos(var25, 100.0, var25).tex(1.0, 1.0).endVertex();
            var22.pos(-var25, 100.0, var25).tex(0.0, 1.0).endVertex();
            var21.draw();
         }

         var25 = 20.0F;
         if (cak.awI()) {
            this.renderEngine.f(amy);
            int var27 = this.theWorld.getMoonPhase();
            int var30 = var27 % 4;
            int var33 = var27 / 4 % 2;
            float var35 = var30 / 4.0F;
            float var37 = var33 / 2.0F;
            float var39 = (var30 + 1) / 4.0F;
            float var19 = (var33 + 1) / 2.0F;
            var22.begin(7, DefaultVertexFormats.aqF);
            var22.pos(-var25, -100.0, var25).tex(var39, var19).endVertex();
            var22.pos(var25, -100.0, var25).tex(var35, var19).endVertex();
            var22.pos(var25, -100.0, -var25).tex(var35, var37).endVertex();
            var22.pos(-var25, -100.0, -var25).tex(var39, var37).endVertex();
            var21.draw();
         }

         GlStateManager.disableTexture2D();
         if (var3) {
            cwl.RS();
         }

         float var28 = this.theWorld.fj(var1) * var24;
         if (var28 > 0.0F && cak.awK() && !cnu.q(this.theWorld)) {
            GlStateManager.color(var28, var28, var28, var28);
            if (this.vboEnabled) {
               this.starVBO.bindBuffer();
               GL11.glEnableClientState(32884);
               GL11.glVertexPointer(3, 5126, 12, 0L);
               this.starVBO.drawArrays(7);
               this.starVBO.unbindBuffer();
               GL11.glDisableClientState(32884);
            } else {
               GlStateManager.di(this.starGLCallList);
            }
         }

         GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
         GlStateManager.RG();
         GlStateManager.LH();
         GlStateManager.enableFog();
         if (var3) {
            cwl.RJ();
         }

         GlStateManager.popMatrix();
         GlStateManager.disableTexture2D();
         if (var3) {
            cwl.RS();
         }

         GlStateManager.color(0.0F, 0.0F, 0.0F);
         double var31 = this.mc.thePlayer.getPositionEyes(var1).yCoord - this.theWorld.getHorizon();
         if (var31 < 0.0) {
            GlStateManager.pushMatrix();
            GlStateManager.translate(0.0F, 12.0F, 0.0F);
            if (this.vboEnabled) {
               this.sky2VBO.bindBuffer();
               GL11.glEnableClientState(32884);
               GL11.glVertexPointer(3, 5126, 12, 0L);
               this.sky2VBO.drawArrays(7);
               this.sky2VBO.unbindBuffer();
               GL11.glDisableClientState(32884);
            } else {
               GlStateManager.di(this.glSkyList2);
            }

            GlStateManager.popMatrix();
            float var36 = 1.0F;
            float var38 = -((float)(var31 + 65.0));
            float var40 = -1.0F;
            var22.begin(7, DefaultVertexFormats.aqE);
            var22.pos(-1.0, var38, 1.0).color(0, 0, 0, 255).endVertex();
            var22.pos(1.0, var38, 1.0).color(0, 0, 0, 255).endVertex();
            var22.pos(1.0, -1.0, 1.0).color(0, 0, 0, 255).endVertex();
            var22.pos(-1.0, -1.0, 1.0).color(0, 0, 0, 255).endVertex();
            var22.pos(-1.0, -1.0, -1.0).color(0, 0, 0, 255).endVertex();
            var22.pos(1.0, -1.0, -1.0).color(0, 0, 0, 255).endVertex();
            var22.pos(1.0, var38, -1.0).color(0, 0, 0, 255).endVertex();
            var22.pos(-1.0, var38, -1.0).color(0, 0, 0, 255).endVertex();
            var22.pos(1.0, -1.0, -1.0).color(0, 0, 0, 255).endVertex();
            var22.pos(1.0, -1.0, 1.0).color(0, 0, 0, 255).endVertex();
            var22.pos(1.0, var38, 1.0).color(0, 0, 0, 255).endVertex();
            var22.pos(1.0, var38, -1.0).color(0, 0, 0, 255).endVertex();
            var22.pos(-1.0, var38, -1.0).color(0, 0, 0, 255).endVertex();
            var22.pos(-1.0, var38, 1.0).color(0, 0, 0, 255).endVertex();
            var22.pos(-1.0, -1.0, 1.0).color(0, 0, 0, 255).endVertex();
            var22.pos(-1.0, -1.0, -1.0).color(0, 0, 0, 255).endVertex();
            var22.pos(-1.0, -1.0, -1.0).color(0, 0, 0, 255).endVertex();
            var22.pos(-1.0, -1.0, 1.0).color(0, 0, 0, 255).endVertex();
            var22.pos(1.0, -1.0, 1.0).color(0, 0, 0, 255).endVertex();
            var22.pos(1.0, -1.0, -1.0).color(0, 0, 0, 255).endVertex();
            var21.draw();
         }

         if (this.theWorld.provider.isSkyColored()) {
            GlStateManager.color(var5 * 0.2F + 0.04F, var6 * 0.2F + 0.04F, var7 * 0.6F + 0.1F);
         } else {
            GlStateManager.color(var5, var6, var7);
         }

         if (this.mc.gameSettings.renderDistanceChunks <= 4) {
            GlStateManager.color(this.mc.entityRenderer.fogColorRed, this.mc.entityRenderer.fogColorGreen, this.mc.entityRenderer.fogColorBlue);
         }

         GlStateManager.pushMatrix();
         GlStateManager.translate(0.0F, -((float)(var31 - 16.0)), 0.0F);
         if (cak.awF()) {
            if (this.vboEnabled) {
               this.sky2VBO.bindBuffer();
               GlStateManager.glEnableClientState(32884);
               GlStateManager.q(3, 5126, 12, 0);
               this.sky2VBO.drawArrays(7);
               this.sky2VBO.unbindBuffer();
               GlStateManager.glDisableClientState(32884);
            } else {
               GlStateManager.di(this.glSkyList2);
            }
         }

         GlStateManager.popMatrix();
         GlStateManager.enableTexture2D();
         if (var3) {
            cwl.RR();
         }

         GlStateManager.depthMask(true);
      }
   }

   public void e(float var1, int var2) {
      if (!cak.awb() && this.mc.theWorld.provider.isSurfaceWorld()) {
         if (cak.axp()) {
            cwl.aNC();
         }

         if (cak.awa()) {
            this.f(var1, var2);
         } else {
            Vec3 var3 = this.theWorld.drawCloudsBody(var1);
            this.cloudRenderer.a(false, this.cloudTickCounter, var1, var3);
            var1 = 0.0F;
            GlStateManager.disableCull();
            float var4 = (float)(
               this.mc.getRenderViewEntity().lastTickPosY + (this.mc.getRenderViewEntity().posY - this.mc.getRenderViewEntity().lastTickPosY) * var1
            );
            Tessellator var5 = Tessellator.getInstance();
            WorldRenderer var6 = var5.getWorldRenderer();
            this.renderEngine.f(amA);
            GlStateManager.RH();
            GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
            if (this.cloudRenderer.aLn()) {
               this.cloudRenderer.aLo();
               float var7 = (float)var3.xCoord;
               float var8 = (float)var3.yCoord;
               float var9 = (float)var3.zCoord;
               if (var2 != 2) {
                  float var10 = (var7 * 30.0F + var8 * 59.0F + var9 * 11.0F) / 100.0F;
                  float var11 = (var7 * 30.0F + var8 * 70.0F) / 100.0F;
                  float var12 = (var7 * 30.0F + var9 * 70.0F) / 100.0F;
                  var7 = var10;
                  var8 = var11;
                  var9 = var12;
               }

               double var24 = this.cloudTickCounter + var1;
               double var25 = this.mc.getRenderViewEntity().prevPosX
                  + (this.mc.getRenderViewEntity().posX - this.mc.getRenderViewEntity().prevPosX) * var1
                  + var24 * 0.03F;
               double var14 = this.mc.getRenderViewEntity().prevPosZ + (this.mc.getRenderViewEntity().posZ - this.mc.getRenderViewEntity().prevPosZ) * var1;
               int var16 = MathHelper.floor_double(var25 / 2048.0);
               int var17 = MathHelper.floor_double(var14 / 2048.0);
               var25 -= var16 * 2048;
               var14 -= var17 * 2048;
               float var18 = this.theWorld.provider.getCloudHeight() - var4 + 0.33F;
               var18 += this.mc.gameSettings.ofCloudsHeight * 128.0F;
               float var19 = (float)(var25 * 4.8828125E-4);
               float var20 = (float)(var14 * 4.8828125E-4);
               var6.begin(7, DefaultVertexFormats.aqH);

               for (short var21 = -256; var21 < 256; var21 += 32) {
                  for (short var22 = -256; var22 < 256; var22 += 32) {
                     var6.pos(var21, var18, var22 + 32)
                        .tex(var21 * 4.8828125E-4F + var19, (var22 + 32) * 4.8828125E-4F + var20)
                        .color(var7, var8, var9, 0.8F)
                        .endVertex();
                     var6.pos(var21 + 32, var18, var22 + 32)
                        .tex((var21 + 32) * 4.8828125E-4F + var19, (var22 + 32) * 4.8828125E-4F + var20)
                        .color(var7, var8, var9, 0.8F)
                        .endVertex();
                     var6.pos(var21 + 32, var18, var22)
                        .tex((var21 + 32) * 4.8828125E-4F + var19, var22 * 4.8828125E-4F + var20)
                        .color(var7, var8, var9, 0.8F)
                        .endVertex();
                     var6.pos(var21, var18, var22).tex(var21 * 4.8828125E-4F + var19, var22 * 4.8828125E-4F + var20).color(var7, var8, var9, 0.8F).endVertex();
                  }
               }

               var5.draw();
               this.cloudRenderer.aLp();
            }

            this.cloudRenderer.aLq();
            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
            GlStateManager.RG();
            GlStateManager.enableCull();
         }

         if (cak.axp()) {
            cwl.aND();
         }
      }
   }

   public boolean hasCloudFog(double var1, double var3, double var5, float var7) {
      return false;
   }

   private void f(float var1, int var2) {
      Vec3 var3 = this.theWorld.drawCloudsBody(var1);
      this.cloudRenderer.a(true, this.cloudTickCounter, var1, var3);
      var1 = 0.0F;
      GlStateManager.disableCull();
      float var4 = (float)(
         this.mc.getRenderViewEntity().lastTickPosY + (this.mc.getRenderViewEntity().posY - this.mc.getRenderViewEntity().lastTickPosY) * var1
      );
      Tessellator var5 = Tessellator.getInstance();
      WorldRenderer var6 = var5.getWorldRenderer();
      double var7 = this.cloudTickCounter + var1;
      double var9 = (
            this.mc.getRenderViewEntity().prevPosX + (this.mc.getRenderViewEntity().posX - this.mc.getRenderViewEntity().prevPosX) * var1 + var7 * 0.03F
         )
         / 12.0;
      double var11 = (this.mc.getRenderViewEntity().prevPosZ + (this.mc.getRenderViewEntity().posZ - this.mc.getRenderViewEntity().prevPosZ) * var1) / 12.0
         + 0.33F;
      float var13 = this.theWorld.provider.getCloudHeight() - var4 + 0.33F;
      var13 += this.mc.gameSettings.ofCloudsHeight * 128.0F;
      int var14 = MathHelper.floor_double(var9 / 2048.0);
      int var15 = MathHelper.floor_double(var11 / 2048.0);
      var9 -= var14 * 2048;
      var11 -= var15 * 2048;
      this.renderEngine.f(amA);
      GlStateManager.RH();
      GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
      float var16 = (float)var3.xCoord;
      float var17 = (float)var3.yCoord;
      float var18 = (float)var3.zCoord;
      if (var2 != 2) {
         float var19 = (var16 * 30.0F + var17 * 59.0F + var18 * 11.0F) / 100.0F;
         float var20 = (var16 * 30.0F + var17 * 70.0F) / 100.0F;
         float var21 = (var16 * 30.0F + var18 * 70.0F) / 100.0F;
         var16 = var19;
         var17 = var20;
         var18 = var21;
      }

      float var47 = var16 * 0.9F;
      float var48 = var17 * 0.9F;
      float var49 = var18 * 0.9F;
      float var22 = var16 * 0.7F;
      float var23 = var17 * 0.7F;
      float var24 = var18 * 0.7F;
      float var25 = var16 * 0.8F;
      float var26 = var17 * 0.8F;
      float var27 = var18 * 0.8F;
      float var28 = 0.00390625F;
      float var29 = MathHelper.floor_double(var9) * 0.00390625F;
      float var30 = MathHelper.floor_double(var11) * 0.00390625F;
      float var31 = (float)(var9 - MathHelper.floor_double(var9));
      float var32 = (float)(var11 - MathHelper.floor_double(var11));
      boolean var33 = true;
      boolean var34 = true;
      float var35 = 9.765625E-4F;
      GlStateManager.scale(12.0F, 1.0F, 12.0F);

      for (int var36 = 0; var36 < 2; var36++) {
         if (var36 == 0) {
            GlStateManager.colorMask(false, false, false, false);
         } else {
            switch (var2) {
               case 0:
                  GlStateManager.colorMask(false, true, true, true);
                  break;
               case 1:
                  GlStateManager.colorMask(true, false, false, true);
                  break;
               case 2:
                  GlStateManager.colorMask(true, true, true, true);
            }
         }

         this.cloudRenderer.aLq();
      }

      if (this.cloudRenderer.aLn()) {
         this.cloudRenderer.aLo();

         for (int var50 = -3; var50 <= 4; var50++) {
            for (int var37 = -3; var37 <= 4; var37++) {
               var6.begin(7, DefaultVertexFormats.aqK);
               float var38 = var50 * 8;
               float var39 = var37 * 8;
               float var40 = var38 - var31;
               float var41 = var39 - var32;
               if (var13 > -5.0F) {
                  var6.pos(var40 + 0.0F, var13 + 0.0F, var41 + 8.0F)
                     .tex((var38 + 0.0F) * 0.00390625F + var29, (var39 + 8.0F) * 0.00390625F + var30)
                     .color(var22, var23, var24, 0.8F)
                     .normal(0.0F, -1.0F, 0.0F)
                     .endVertex();
                  var6.pos(var40 + 8.0F, var13 + 0.0F, var41 + 8.0F)
                     .tex((var38 + 8.0F) * 0.00390625F + var29, (var39 + 8.0F) * 0.00390625F + var30)
                     .color(var22, var23, var24, 0.8F)
                     .normal(0.0F, -1.0F, 0.0F)
                     .endVertex();
                  var6.pos(var40 + 8.0F, var13 + 0.0F, var41 + 0.0F)
                     .tex((var38 + 8.0F) * 0.00390625F + var29, (var39 + 0.0F) * 0.00390625F + var30)
                     .color(var22, var23, var24, 0.8F)
                     .normal(0.0F, -1.0F, 0.0F)
                     .endVertex();
                  var6.pos(var40 + 0.0F, var13 + 0.0F, var41 + 0.0F)
                     .tex((var38 + 0.0F) * 0.00390625F + var29, (var39 + 0.0F) * 0.00390625F + var30)
                     .color(var22, var23, var24, 0.8F)
                     .normal(0.0F, -1.0F, 0.0F)
                     .endVertex();
               }

               if (var13 <= 5.0F) {
                  var6.pos(var40 + 0.0F, var13 + 4.0F - 9.765625E-4F, var41 + 8.0F)
                     .tex((var38 + 0.0F) * 0.00390625F + var29, (var39 + 8.0F) * 0.00390625F + var30)
                     .color(var16, var17, var18, 0.8F)
                     .normal(0.0F, 1.0F, 0.0F)
                     .endVertex();
                  var6.pos(var40 + 8.0F, var13 + 4.0F - 9.765625E-4F, var41 + 8.0F)
                     .tex((var38 + 8.0F) * 0.00390625F + var29, (var39 + 8.0F) * 0.00390625F + var30)
                     .color(var16, var17, var18, 0.8F)
                     .normal(0.0F, 1.0F, 0.0F)
                     .endVertex();
                  var6.pos(var40 + 8.0F, var13 + 4.0F - 9.765625E-4F, var41 + 0.0F)
                     .tex((var38 + 8.0F) * 0.00390625F + var29, (var39 + 0.0F) * 0.00390625F + var30)
                     .color(var16, var17, var18, 0.8F)
                     .normal(0.0F, 1.0F, 0.0F)
                     .endVertex();
                  var6.pos(var40 + 0.0F, var13 + 4.0F - 9.765625E-4F, var41 + 0.0F)
                     .tex((var38 + 0.0F) * 0.00390625F + var29, (var39 + 0.0F) * 0.00390625F + var30)
                     .color(var16, var17, var18, 0.8F)
                     .normal(0.0F, 1.0F, 0.0F)
                     .endVertex();
               }

               if (var50 > -1) {
                  for (int var42 = 0; var42 < 8; var42++) {
                     var6.pos(var40 + var42 + 0.0F, var13 + 0.0F, var41 + 8.0F)
                        .tex((var38 + var42 + 0.5F) * 0.00390625F + var29, (var39 + 8.0F) * 0.00390625F + var30)
                        .color(var47, var48, var49, 0.8F)
                        .normal(-1.0F, 0.0F, 0.0F)
                        .endVertex();
                     var6.pos(var40 + var42 + 0.0F, var13 + 4.0F, var41 + 8.0F)
                        .tex((var38 + var42 + 0.5F) * 0.00390625F + var29, (var39 + 8.0F) * 0.00390625F + var30)
                        .color(var47, var48, var49, 0.8F)
                        .normal(-1.0F, 0.0F, 0.0F)
                        .endVertex();
                     var6.pos(var40 + var42 + 0.0F, var13 + 4.0F, var41 + 0.0F)
                        .tex((var38 + var42 + 0.5F) * 0.00390625F + var29, (var39 + 0.0F) * 0.00390625F + var30)
                        .color(var47, var48, var49, 0.8F)
                        .normal(-1.0F, 0.0F, 0.0F)
                        .endVertex();
                     var6.pos(var40 + var42 + 0.0F, var13 + 0.0F, var41 + 0.0F)
                        .tex((var38 + var42 + 0.5F) * 0.00390625F + var29, (var39 + 0.0F) * 0.00390625F + var30)
                        .color(var47, var48, var49, 0.8F)
                        .normal(-1.0F, 0.0F, 0.0F)
                        .endVertex();
                  }
               }

               if (var50 <= 1) {
                  for (int var51 = 0; var51 < 8; var51++) {
                     var6.pos(var40 + var51 + 1.0F - 9.765625E-4F, var13 + 0.0F, var41 + 8.0F)
                        .tex((var38 + var51 + 0.5F) * 0.00390625F + var29, (var39 + 8.0F) * 0.00390625F + var30)
                        .color(var47, var48, var49, 0.8F)
                        .normal(1.0F, 0.0F, 0.0F)
                        .endVertex();
                     var6.pos(var40 + var51 + 1.0F - 9.765625E-4F, var13 + 4.0F, var41 + 8.0F)
                        .tex((var38 + var51 + 0.5F) * 0.00390625F + var29, (var39 + 8.0F) * 0.00390625F + var30)
                        .color(var47, var48, var49, 0.8F)
                        .normal(1.0F, 0.0F, 0.0F)
                        .endVertex();
                     var6.pos(var40 + var51 + 1.0F - 9.765625E-4F, var13 + 4.0F, var41 + 0.0F)
                        .tex((var38 + var51 + 0.5F) * 0.00390625F + var29, (var39 + 0.0F) * 0.00390625F + var30)
                        .color(var47, var48, var49, 0.8F)
                        .normal(1.0F, 0.0F, 0.0F)
                        .endVertex();
                     var6.pos(var40 + var51 + 1.0F - 9.765625E-4F, var13 + 0.0F, var41 + 0.0F)
                        .tex((var38 + var51 + 0.5F) * 0.00390625F + var29, (var39 + 0.0F) * 0.00390625F + var30)
                        .color(var47, var48, var49, 0.8F)
                        .normal(1.0F, 0.0F, 0.0F)
                        .endVertex();
                  }
               }

               if (var37 > -1) {
                  for (int var52 = 0; var52 < 8; var52++) {
                     var6.pos(var40 + 0.0F, var13 + 4.0F, var41 + var52 + 0.0F)
                        .tex((var38 + 0.0F) * 0.00390625F + var29, (var39 + var52 + 0.5F) * 0.00390625F + var30)
                        .color(var25, var26, var27, 0.8F)
                        .normal(0.0F, 0.0F, -1.0F)
                        .endVertex();
                     var6.pos(var40 + 8.0F, var13 + 4.0F, var41 + var52 + 0.0F)
                        .tex((var38 + 8.0F) * 0.00390625F + var29, (var39 + var52 + 0.5F) * 0.00390625F + var30)
                        .color(var25, var26, var27, 0.8F)
                        .normal(0.0F, 0.0F, -1.0F)
                        .endVertex();
                     var6.pos(var40 + 8.0F, var13 + 0.0F, var41 + var52 + 0.0F)
                        .tex((var38 + 8.0F) * 0.00390625F + var29, (var39 + var52 + 0.5F) * 0.00390625F + var30)
                        .color(var25, var26, var27, 0.8F)
                        .normal(0.0F, 0.0F, -1.0F)
                        .endVertex();
                     var6.pos(var40 + 0.0F, var13 + 0.0F, var41 + var52 + 0.0F)
                        .tex((var38 + 0.0F) * 0.00390625F + var29, (var39 + var52 + 0.5F) * 0.00390625F + var30)
                        .color(var25, var26, var27, 0.8F)
                        .normal(0.0F, 0.0F, -1.0F)
                        .endVertex();
                  }
               }

               if (var37 <= 1) {
                  for (int var53 = 0; var53 < 8; var53++) {
                     var6.pos(var40 + 0.0F, var13 + 4.0F, var41 + var53 + 1.0F - 9.765625E-4F)
                        .tex((var38 + 0.0F) * 0.00390625F + var29, (var39 + var53 + 0.5F) * 0.00390625F + var30)
                        .color(var25, var26, var27, 0.8F)
                        .normal(0.0F, 0.0F, 1.0F)
                        .endVertex();
                     var6.pos(var40 + 8.0F, var13 + 4.0F, var41 + var53 + 1.0F - 9.765625E-4F)
                        .tex((var38 + 8.0F) * 0.00390625F + var29, (var39 + var53 + 0.5F) * 0.00390625F + var30)
                        .color(var25, var26, var27, 0.8F)
                        .normal(0.0F, 0.0F, 1.0F)
                        .endVertex();
                     var6.pos(var40 + 8.0F, var13 + 0.0F, var41 + var53 + 1.0F - 9.765625E-4F)
                        .tex((var38 + 8.0F) * 0.00390625F + var29, (var39 + var53 + 0.5F) * 0.00390625F + var30)
                        .color(var25, var26, var27, 0.8F)
                        .normal(0.0F, 0.0F, 1.0F)
                        .endVertex();
                     var6.pos(var40 + 0.0F, var13 + 0.0F, var41 + var53 + 1.0F - 9.765625E-4F)
                        .tex((var38 + 0.0F) * 0.00390625F + var29, (var39 + var53 + 0.5F) * 0.00390625F + var30)
                        .color(var25, var26, var27, 0.8F)
                        .normal(0.0F, 0.0F, 1.0F)
                        .endVertex();
                  }
               }

               var5.draw();
            }
         }

         this.cloudRenderer.aLp();
      }

      GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
      GlStateManager.RG();
      GlStateManager.enableCull();
   }

   public void updateChunks(long var1) {
      var1 = (long)(var1 + 1.0E8);
      this.displayListEntitiesDirty = this.displayListEntitiesDirty | this.renderDispatcher.runChunkUploads(var1);
      if (this.chunksToUpdateForced.size() > 0) {
         Iterator var3 = this.chunksToUpdateForced.iterator();

         while (var3.hasNext()) {
            RenderChunk var4 = (RenderChunk)var3.next();
            if (!this.renderDispatcher.updateChunkLater(var4)) {
               break;
            }

            var4.setNeedsUpdate(false);
            var3.remove();
            this.chunksToUpdate.remove(var4);
            this.chunksToResortTransparency.remove(var4);
         }
      }

      if (this.chunksToResortTransparency.size() > 0) {
         Iterator var13 = this.chunksToResortTransparency.iterator();
         if (var13.hasNext()) {
            RenderChunk var15 = (RenderChunk)var13.next();
            if (this.renderDispatcher.updateTransparencyLater(var15)) {
               var13.remove();
            }
         }
      }

      double var14 = 0.0;
      int var5 = cak.avW();
      if (!this.chunksToUpdate.isEmpty()) {
         Iterator var6 = this.chunksToUpdate.iterator();

         while (var6.hasNext()) {
            RenderChunk var7 = (RenderChunk)var6.next();
            boolean var8 = var7.UY();
            boolean var9;
            if (var8) {
               var9 = this.renderDispatcher.updateChunkNow(var7);
            } else {
               var9 = this.renderDispatcher.updateChunkLater(var7);
            }

            if (!var9) {
               break;
            }

            var7.setNeedsUpdate(false);
            var6.remove();
            if (!var8) {
               double var10 = 2.0 * czu.g(var7);
               var14 += var10;
               if (var14 > var5) {
                  break;
               }
            }
         }
      }
   }

   public void renderWorldBorder(Entity var1, float var2) {
      Tessellator var3 = Tessellator.getInstance();
      WorldRenderer var4 = var3.getWorldRenderer();
      WorldBorder var5 = this.theWorld.getWorldBorder();
      double var6 = this.mc.gameSettings.renderDistanceChunks * 16;
      if (var1.posX >= var5.maxX() - var6 || var1.posX <= var5.minX() + var6 || var1.posZ >= var5.maxZ() - var6 || var1.posZ <= var5.minZ() + var6) {
         if (cak.axp()) {
            cwl.aOb();
            cwl.e(cwl.blj);
         }

         double var8 = 1.0 - var5.getClosestDistance(var1) / var6;
         var8 = Math.pow(var8, 4.0);
         double var10 = var1.lastTickPosX + (var1.posX - var1.lastTickPosX) * var2;
         double var12 = var1.lastTickPosY + (var1.posY - var1.lastTickPosY) * var2;
         double var14 = var1.lastTickPosZ + (var1.posZ - var1.lastTickPosZ) * var2;
         GlStateManager.RH();
         GlStateManager.tryBlendFuncSeparate(770, 1, 1, 0);
         this.renderEngine.f(amC);
         GlStateManager.depthMask(false);
         GlStateManager.pushMatrix();
         int var16 = var5.getStatus().getID();
         float var17 = (var16 >> 16 & 0xFF) / 255.0F;
         float var18 = (var16 >> 8 & 0xFF) / 255.0F;
         float var19 = (var16 & 0xFF) / 255.0F;
         GlStateManager.color(var17, var18, var19, (float)var8);
         GlStateManager.doPolygonOffset(-3.0F, -3.0F);
         GlStateManager.enablePolygonOffset();
         GlStateManager.alphaFunc(516, 0.1F);
         GlStateManager.LH();
         GlStateManager.disableCull();
         float var20 = (float)(Minecraft.getSystemTime() % 3000L) / 3000.0F;
         float var21 = 0.0F;
         float var22 = 0.0F;
         float var23 = 128.0F;
         var4.begin(7, DefaultVertexFormats.aqF);
         var4.setTranslation(-var10, -var12, -var14);
         double var24 = Math.max(MathHelper.floor_double(var14 - var6), var5.minZ());
         double var26 = Math.min(MathHelper.ceiling_double_int(var14 + var6), var5.maxZ());
         if (var10 > var5.maxX() - var6) {
            float var28 = 0.0F;

            for (double var29 = var24; var29 < var26; var28 += 0.5F) {
               double var31 = Math.min(1.0, var26 - var29);
               float var33 = (float)var31 * 0.5F;
               var4.pos(var5.maxX(), 256.0, var29).tex(var20 + var28, var20 + 0.0F).endVertex();
               var4.pos(var5.maxX(), 256.0, var29 + var31).tex(var20 + var33 + var28, var20 + 0.0F).endVertex();
               var4.pos(var5.maxX(), 0.0, var29 + var31).tex(var20 + var33 + var28, var20 + 128.0F).endVertex();
               var4.pos(var5.maxX(), 0.0, var29).tex(var20 + var28, var20 + 128.0F).endVertex();
               var29++;
            }
         }

         if (var10 < var5.minX() + var6) {
            float var37 = 0.0F;

            for (double var40 = var24; var40 < var26; var37 += 0.5F) {
               double var43 = Math.min(1.0, var26 - var40);
               float var46 = (float)var43 * 0.5F;
               var4.pos(var5.minX(), 256.0, var40).tex(var20 + var37, var20 + 0.0F).endVertex();
               var4.pos(var5.minX(), 256.0, var40 + var43).tex(var20 + var46 + var37, var20 + 0.0F).endVertex();
               var4.pos(var5.minX(), 0.0, var40 + var43).tex(var20 + var46 + var37, var20 + 128.0F).endVertex();
               var4.pos(var5.minX(), 0.0, var40).tex(var20 + var37, var20 + 128.0F).endVertex();
               var40++;
            }
         }

         var24 = Math.max(MathHelper.floor_double(var10 - var6), var5.minX());
         var26 = Math.min(MathHelper.ceiling_double_int(var10 + var6), var5.maxX());
         if (var14 > var5.maxZ() - var6) {
            float var38 = 0.0F;

            for (double var41 = var24; var41 < var26; var38 += 0.5F) {
               double var44 = Math.min(1.0, var26 - var41);
               float var47 = (float)var44 * 0.5F;
               var4.pos(var41, 256.0, var5.maxZ()).tex(var20 + var38, var20 + 0.0F).endVertex();
               var4.pos(var41 + var44, 256.0, var5.maxZ()).tex(var20 + var47 + var38, var20 + 0.0F).endVertex();
               var4.pos(var41 + var44, 0.0, var5.maxZ()).tex(var20 + var47 + var38, var20 + 128.0F).endVertex();
               var4.pos(var41, 0.0, var5.maxZ()).tex(var20 + var38, var20 + 128.0F).endVertex();
               var41++;
            }
         }

         if (var14 < var5.minZ() + var6) {
            float var39 = 0.0F;

            for (double var42 = var24; var42 < var26; var39 += 0.5F) {
               double var45 = Math.min(1.0, var26 - var42);
               float var48 = (float)var45 * 0.5F;
               var4.pos(var42, 256.0, var5.minZ()).tex(var20 + var39, var20 + 0.0F).endVertex();
               var4.pos(var42 + var45, 256.0, var5.minZ()).tex(var20 + var48 + var39, var20 + 0.0F).endVertex();
               var4.pos(var42 + var45, 0.0, var5.minZ()).tex(var20 + var48 + var39, var20 + 128.0F).endVertex();
               var4.pos(var42, 0.0, var5.minZ()).tex(var20 + var39, var20 + 128.0F).endVertex();
               var42++;
            }
         }

         var3.draw();
         var4.setTranslation(0.0, 0.0, 0.0);
         GlStateManager.enableCull();
         GlStateManager.Rz();
         GlStateManager.doPolygonOffset(0.0F, 0.0F);
         GlStateManager.disablePolygonOffset();
         GlStateManager.LH();
         GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
         GlStateManager.RG();
         GlStateManager.popMatrix();
         GlStateManager.depthMask(true);
         if (cak.axp()) {
            cwl.aOc();
         }
      }
   }

   private void SP() {
      GlStateManager.tryBlendFuncSeparate(774, 768, 1, 0);
      GlStateManager.RH();
      GlStateManager.color(1.0F, 1.0F, 1.0F, 0.5F);
      GlStateManager.doPolygonOffset(-1.0F, -10.0F);
      GlStateManager.enablePolygonOffset();
      GlStateManager.alphaFunc(516, 0.1F);
      GlStateManager.LH();
      GlStateManager.pushMatrix();
      if (cak.axp()) {
         cwm.aOG();
      }
   }

   private void postRenderDamagedBlocks() {
      GlStateManager.Rz();
      GlStateManager.doPolygonOffset(0.0F, 0.0F);
      GlStateManager.disablePolygonOffset();
      GlStateManager.LH();
      GlStateManager.depthMask(true);
      GlStateManager.popMatrix();
      if (cak.axp()) {
         cwm.aOH();
      }
   }

   public void drawBlockDamageTexture(Tessellator var1, WorldRenderer var2, Entity var3, float var4) {
      double var5 = var3.lastTickPosX + (var3.posX - var3.lastTickPosX) * var4;
      double var7 = var3.lastTickPosY + (var3.posY - var3.lastTickPosY) * var4;
      double var9 = var3.lastTickPosZ + (var3.posZ - var3.lastTickPosZ) * var4;
      if (!this.damagedBlocks.isEmpty()) {
         this.renderEngine.f(TextureMap.locationBlocksTexture);
         this.SP();
         var2.begin(7, DefaultVertexFormats.aqx);
         var2.setTranslation(-var5, -var7, -var9);
         var2.noColor();
         Iterator var11 = this.damagedBlocks.values().iterator();

         while (var11.hasNext()) {
            DestroyBlockProgress var12 = (DestroyBlockProgress)var11.next();
            BlockPos var13 = var12.getPosition();
            double var14 = var13.getX() - var5;
            double var16 = var13.getY() - var7;
            double var18 = var13.getZ() - var9;
            Block var20 = this.theWorld.getBlockState(var13).getBlock();
            boolean var21 = !(var20 instanceof BlockChest)
               && !(var20 instanceof BlockEnderChest)
               && !(var20 instanceof BlockSign)
               && !(var20 instanceof BlockSkull);
            if (var21) {
               if (var14 * var14 + var16 * var16 + var18 * var18 > 1024.0) {
                  var11.remove();
               } else {
                  IBlockState var22 = this.theWorld.getBlockState(var13);
                  if (var22.getBlock().getMaterial() != Material.air) {
                     int var23 = var12.getPartialBlockDamage();
                     TextureAtlasSprite var24 = this.destroyBlockIcons[var23];
                     BlockRendererDispatcher var25 = this.mc.getBlockRendererDispatcher();
                     var25.renderBlockDamage(var22, var13, var24, this.theWorld);
                  }
               }
            }
         }

         var1.draw();
         var2.setTranslation(0.0, 0.0, 0.0);
         this.postRenderDamagedBlocks();
      }
   }

   public void drawSelectionBox(EntityPlayer var1, MovingObjectPosition var2, int var3, float var4) {
      if (var3 == 0 && var2.typeOfHit == MovingObjectPosition.MovingObjectType.BLOCK) {
         GlStateManager.RH();
         GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
         GlStateManager.color(0.0F, 0.0F, 0.0F, 0.4F);
         GL11.glLineWidth(2.0F);
         GlStateManager.disableTexture2D();
         if (cak.axp()) {
            cwl.RS();
         }

         GlStateManager.depthMask(false);
         float var5 = 0.002F;
         BlockPos var6 = var2.getBlockPos();
         Block var7 = this.theWorld.getBlockState(var6).getBlock();
         if (var7.getMaterial() != Material.air && this.theWorld.getWorldBorder().contains(var6)) {
            var7.setBlockBoundsBasedOnState(this.theWorld, var6);
            double var8 = var1.lastTickPosX + (var1.posX - var1.lastTickPosX) * var4;
            double var10 = var1.lastTickPosY + (var1.posY - var1.lastTickPosY) * var4;
            double var12 = var1.lastTickPosZ + (var1.posZ - var1.lastTickPosZ) * var4;
            AxisAlignedBB var14 = var7.getSelectedBoundingBox(this.theWorld, var6);
            Block.EnumOffsetType var15 = var7.getOffsetType();
            if (var15 != Block.EnumOffsetType.NONE) {
               var14 = cue.a(var14, var15, var6);
            }

            drawSelectionBoundingBox(var14.expand(0.002F, 0.002F, 0.002F).offset(-var8, -var10, -var12));
         }

         GlStateManager.depthMask(true);
         GlStateManager.enableTexture2D();
         if (cak.axp()) {
            cwl.RR();
         }

         GlStateManager.RG();
      }
   }

   private void markBlocksForUpdate(int var1, int var2, int var3, int var4, int var5, int var6) {
      this.viewFrustum.markBlocksForUpdate(var1, var2, var3, var4, var5, var6);
   }

   @Override
   public void markBlockForUpdate(BlockPos var1) {
      int var2 = var1.getX();
      int var3 = var1.getY();
      int var4 = var1.getZ();
      this.markBlocksForUpdate(var2 - 1, var3 - 1, var4 - 1, var2 + 1, var3 + 1, var4 + 1);
   }

   @Override
   public void notifyLightSet(BlockPos var1) {
      int var2 = var1.getX();
      int var3 = var1.getY();
      int var4 = var1.getZ();
      this.markBlocksForUpdate(var2 - 1, var3 - 1, var4 - 1, var2 + 1, var3 + 1, var4 + 1);
   }

   @Override
   public void markBlockRangeForRenderUpdate(int var1, int var2, int var3, int var4, int var5, int var6) {
      this.markBlocksForUpdate(var1 - 1, var2 - 1, var3 - 1, var4 + 1, var5 + 1, var6 + 1);
   }

   @Override
   public void playRecord(String var1, BlockPos var2) {
      ISound var3 = this.mapSoundPositions.get(var2);
      if (var3 != null) {
         this.mc.getSoundHandler().stopSound(var3);
         this.mapSoundPositions.remove(var2);
      }

      if (var1 != null) {
         ItemRecord var4 = ItemRecord.getRecord(var1);
         if (var4 != null) {
            this.mc.ingameGUI.setRecordPlayingMessage(var4.getRecordNameLocal());
         }

         PositionedSoundRecord var5 = PositionedSoundRecord.create(new ResourceLocation(var1), var2.getX(), var2.getY(), var2.getZ());
         this.mapSoundPositions.put(var2, var5);
         this.mc.getSoundHandler().playSound(var5);
      }
   }

   @Override
   public void playSound(String var1, double var2, double var4, double var6, float var8, float var9) {
   }

   @Override
   public void playSoundToNearExcept(EntityPlayer var1, String var2, double var3, double var5, double var7, float var9, float var10) {
   }

   @Override
   public void spawnParticle(int var1, boolean var2, double var3, double var5, double var7, double var9, double var11, double var13, int... var15) {
      try {
         this.spawnEntityFX(var1, var2, var3, var5, var7, var9, var11, var13, var15);
      } catch (Throwable var19) {
         CrashReport var17 = CrashReport.makeCrashReport(var19, "Exception while adding particle");
         CrashReportCategory var18 = var17.makeCategory("Particle being added");
         var18.addCrashSection("ID", var1);
         if (var15 != null) {
            var18.addCrashSection("Parameters", var15);
         }

         var18.addCrashSectionCallable("Position", () -> CrashReportCategory.getCoordinateInfo(var3, var5, var7));
         throw new ReportedException(var17);
      }
   }

   private void spawnParticle(EnumParticleTypes var1, double var2, double var4, double var6, double var8, double var10, double var12, int... var14) {
      this.spawnParticle(var1.getParticleID(), var1.getShouldIgnoreRange(), var2, var4, var6, var8, var10, var12, var14);
   }

   private EntityFX spawnEntityFX(int var1, boolean var2, double var3, double var5, double var7, double var9, double var11, double var13, int... var15) {
      if (this.mc != null && this.mc.getRenderViewEntity() != null && this.mc.effectRenderer != null) {
         int var16 = this.mc.gameSettings.particleSetting;
         if (var16 == 1 && this.theWorld.rand.nextInt(3) == 0) {
            var16 = 2;
         }

         double var17 = this.mc.getRenderViewEntity().posX - var3;
         double var19 = this.mc.getRenderViewEntity().posY - var5;
         double var21 = this.mc.getRenderViewEntity().posZ - var7;
         if (var1 == EnumParticleTypes.EXPLOSION_HUGE.getParticleID() && !cak.awo()) {
            return null;
         }

         if (var1 == EnumParticleTypes.EXPLOSION_LARGE.getParticleID() && !cak.awo()) {
            return null;
         }

         if (var1 == EnumParticleTypes.EXPLOSION_NORMAL.getParticleID() && !cak.awo()) {
            return null;
         }

         if (var1 == EnumParticleTypes.SUSPENDED.getParticleID() && !cak.aws()) {
            return null;
         }

         if (var1 == EnumParticleTypes.SUSPENDED_DEPTH.getParticleID() && !cak.awr()) {
            return null;
         }

         if (var1 == EnumParticleTypes.SMOKE_NORMAL.getParticleID() && !cak.awq()) {
            return null;
         }

         if (var1 == EnumParticleTypes.SMOKE_LARGE.getParticleID() && !cak.awq()) {
            return null;
         }

         if (var1 == EnumParticleTypes.SPELL_MOB.getParticleID() && !cak.awv()) {
            return null;
         }

         if (var1 == EnumParticleTypes.SPELL_MOB_AMBIENT.getParticleID() && !cak.awv()) {
            return null;
         }

         if (var1 == EnumParticleTypes.SPELL.getParticleID() && !cak.awv()) {
            return null;
         }

         if (var1 == EnumParticleTypes.SPELL_INSTANT.getParticleID() && !cak.awv()) {
            return null;
         }

         if (var1 == EnumParticleTypes.SPELL_WITCH.getParticleID() && !cak.awv()) {
            return null;
         }

         if (var1 == EnumParticleTypes.PORTAL.getParticleID() && !cak.awu()) {
            return null;
         }

         if (var1 == EnumParticleTypes.FLAME.getParticleID() && !cak.awp()) {
            return null;
         }

         if (var1 == EnumParticleTypes.REDSTONE.getParticleID() && !cak.awn()) {
            return null;
         }

         if (var1 == EnumParticleTypes.DRIP_WATER.getParticleID() && !cak.awU()) {
            return null;
         }

         if (var1 == EnumParticleTypes.DRIP_LAVA.getParticleID() && !cak.awU()) {
            return null;
         }

         if (var1 == EnumParticleTypes.FIREWORKS_SPARK.getParticleID() && !cak.aww()) {
            return null;
         }

         if (!var2) {
            double var23 = 256.0;
            if (var1 == EnumParticleTypes.CRIT.getParticleID()) {
               var23 = 38416.0;
            }

            if (var17 * var17 + var19 * var19 + var21 * var21 > var23) {
               return null;
            }

            if (var16 > 1) {
               return null;
            }
         }

         EntityFX var25 = this.mc.effectRenderer.spawnEffectParticle(var1, var3, var5, var7, var9, var11, var13, var15);
         if (var1 == EnumParticleTypes.WATER_BUBBLE.getParticleID()) {
            cnj.a(var25, this.theWorld, var3, var5, var7, this.renderEnv);
         }

         if (var1 == EnumParticleTypes.WATER_SPLASH.getParticleID()) {
            cnj.a(var25, this.theWorld, var3, var5, var7, this.renderEnv);
         }

         if (var1 == EnumParticleTypes.WATER_DROP.getParticleID()) {
            cnj.a(var25, this.theWorld, var3, var5, var7, this.renderEnv);
         }

         if (var1 == EnumParticleTypes.TOWN_AURA.getParticleID()) {
            cnj.g(var25);
         }

         if (var1 == EnumParticleTypes.PORTAL.getParticleID()) {
            cnj.f(var25);
         }

         if (var1 == EnumParticleTypes.REDSTONE.getParticleID()) {
            cnj.a(var25, this.theWorld, var3, var5, var7);
         }

         return var25;
      } else {
         return null;
      }
   }

   public void A(Entity var1) {
      cok.a(var1, this.theWorld);
      if (cak.axI()) {
         cnx.a(var1, this);
      }
   }

   public void B(Entity var1) {
      cok.b(var1, this.theWorld);
      if (cak.axI()) {
         cnx.b(var1, this);
      }
   }

   public void deleteAllDisplayLists() {
   }

   @Override
   public void broadcastSound(int var1, BlockPos var2, int var3) {
      switch (var1) {
         case 1013:
         case 1018:
            if (this.mc.getRenderViewEntity() != null) {
               double var4 = var2.getX() - this.mc.getRenderViewEntity().posX;
               double var6 = var2.getY() - this.mc.getRenderViewEntity().posY;
               double var8 = var2.getZ() - this.mc.getRenderViewEntity().posZ;
               double var10 = Math.sqrt(var4 * var4 + var6 * var6 + var8 * var8);
               double var12 = this.mc.getRenderViewEntity().posX;
               double var14 = this.mc.getRenderViewEntity().posY;
               double var16 = this.mc.getRenderViewEntity().posZ;
               if (var10 > 0.0) {
                  var12 += var4 / var10 * 2.0;
                  var14 += var6 / var10 * 2.0;
                  var16 += var8 / var10 * 2.0;
               }

               if (var1 == 1013) {
                  this.theWorld.playSound(var12, var14, var16, "mob.wither.spawn", 1.0F, 1.0F, false);
               } else {
                  this.theWorld.playSound(var12, var14, var16, "mob.enderdragon.end", 5.0F, 1.0F, false);
               }
            }
      }
   }

   @Override
   public void playAuxSFX(EntityPlayer var1, int var2, BlockPos var3, int var4) {
      Random var5 = this.theWorld.rand;
      switch (var2) {
         case 1000:
            this.theWorld.playSoundAtPos(var3, "random.click", 1.0F, 1.0F, false);
            break;
         case 1001:
            this.theWorld.playSoundAtPos(var3, "random.click", 1.0F, 1.2F, false);
            break;
         case 1002:
            this.theWorld.playSoundAtPos(var3, "random.bow", 1.0F, 1.2F, false);
            break;
         case 1003:
            this.theWorld.playSoundAtPos(var3, "random.door_open", 1.0F, this.theWorld.rand.nextFloat() * 0.1F + 0.9F, false);
            break;
         case 1004:
            this.theWorld.playSoundAtPos(var3, "random.fizz", 0.5F, 2.6F + (var5.nextFloat() - var5.nextFloat()) * 0.8F, false);
            break;
         case 1005:
            if (Item.getItemById(var4) instanceof ItemRecord) {
               this.theWorld.playRecord(var3, "records." + ((ItemRecord)Item.getItemById(var4)).recordName);
            } else {
               this.theWorld.playRecord(var3, null);
            }
            break;
         case 1006:
            this.theWorld.playSoundAtPos(var3, "random.door_close", 1.0F, this.theWorld.rand.nextFloat() * 0.1F + 0.9F, false);
            break;
         case 1007:
            this.theWorld.playSoundAtPos(var3, "mob.ghast.charge", 10.0F, (var5.nextFloat() - var5.nextFloat()) * 0.2F + 1.0F, false);
            break;
         case 1008:
            this.theWorld.playSoundAtPos(var3, "mob.ghast.fireball", 10.0F, (var5.nextFloat() - var5.nextFloat()) * 0.2F + 1.0F, false);
            break;
         case 1009:
            this.theWorld.playSoundAtPos(var3, "mob.ghast.fireball", 2.0F, (var5.nextFloat() - var5.nextFloat()) * 0.2F + 1.0F, false);
            break;
         case 1010:
            this.theWorld.playSoundAtPos(var3, "mob.zombie.wood", 2.0F, (var5.nextFloat() - var5.nextFloat()) * 0.2F + 1.0F, false);
            break;
         case 1011:
            this.theWorld.playSoundAtPos(var3, "mob.zombie.metal", 2.0F, (var5.nextFloat() - var5.nextFloat()) * 0.2F + 1.0F, false);
            break;
         case 1012:
            this.theWorld.playSoundAtPos(var3, "mob.zombie.woodbreak", 2.0F, (var5.nextFloat() - var5.nextFloat()) * 0.2F + 1.0F, false);
            break;
         case 1014:
            this.theWorld.playSoundAtPos(var3, "mob.wither.shoot", 2.0F, (var5.nextFloat() - var5.nextFloat()) * 0.2F + 1.0F, false);
            break;
         case 1015:
            this.theWorld.playSoundAtPos(var3, "mob.bat.takeoff", 0.05F, (var5.nextFloat() - var5.nextFloat()) * 0.2F + 1.0F, false);
            break;
         case 1016:
            this.theWorld.playSoundAtPos(var3, "mob.zombie.infect", 2.0F, (var5.nextFloat() - var5.nextFloat()) * 0.2F + 1.0F, false);
            break;
         case 1017:
            this.theWorld.playSoundAtPos(var3, "mob.zombie.unfect", 2.0F, (var5.nextFloat() - var5.nextFloat()) * 0.2F + 1.0F, false);
            break;
         case 1020:
            this.theWorld.playSoundAtPos(var3, "random.anvil_break", 1.0F, this.theWorld.rand.nextFloat() * 0.1F + 0.9F, false);
            break;
         case 1021:
            this.theWorld.playSoundAtPos(var3, "random.anvil_use", 1.0F, this.theWorld.rand.nextFloat() * 0.1F + 0.9F, false);
            break;
         case 1022:
            this.theWorld.playSoundAtPos(var3, "random.anvil_land", 0.3F, this.theWorld.rand.nextFloat() * 0.1F + 0.9F, false);
            break;
         case 2000:
            int var6 = var4 % 3 - 1;
            int var7 = var4 / 3 % 3 - 1;
            double var8 = var3.getX() + var6 * 0.6 + 0.5;
            double var10 = var3.getY() + 0.5;
            double var12 = var3.getZ() + var7 * 0.6 + 0.5;

            for (int var39 = 0; var39 < 10; var39++) {
               double var40 = var5.nextDouble() * 0.2 + 0.01;
               double var41 = var8 + var6 * 0.01 + (var5.nextDouble() - 0.5) * var7 * 0.5;
               double var42 = var10 + (var5.nextDouble() - 0.5) * 0.5;
               double var44 = var12 + var7 * 0.01 + (var5.nextDouble() - 0.5) * var6 * 0.5;
               double var45 = var6 * var40 + var5.nextGaussian() * 0.01;
               double var46 = -0.03 + var5.nextGaussian() * 0.01;
               double var48 = var7 * var40 + var5.nextGaussian() * 0.01;
               this.spawnParticle(EnumParticleTypes.SMOKE_NORMAL, var41, var42, var44, var45, var46, var48);
            }

            return;
         case 2001:
            Block var14 = Block.bf(var4 & 4095);
            if (var14.getMaterial() != Material.air) {
               this.mc
                  .getSoundHandler()
                  .playSound(
                     new PositionedSoundRecord(
                        new ResourceLocation(var14.stepSound.GP()),
                        (var14.stepSound.getVolume() + 1.0F) / 2.0F,
                        var14.stepSound.getFrequency() * 0.8F,
                        var3.getX() + 0.5F,
                        var3.getY() + 0.5F,
                        var3.getZ() + 0.5F
                     )
                  );
            }

            this.mc.effectRenderer.addBlockDestroyEffects(var3, var14.getStateFromMeta(var4 >> 12 & 0xFF));
            break;
         case 2002:
            double var15 = var3.getX();
            double var17 = var3.getY();
            double var19 = var3.getZ();

            for (int var21 = 0; var21 < 8; var21++) {
               this.spawnParticle(
                  EnumParticleTypes.ITEM_CRACK,
                  var15,
                  var17,
                  var19,
                  var5.nextGaussian() * 0.15,
                  var5.nextDouble() * 0.2,
                  var5.nextGaussian() * 0.15,
                  Item.getIdFromItem(Items.potionitem),
                  var4
               );
            }

            int var43 = Items.potionitem.getColorFromDamage(var4);
            float var22 = (var43 >> 16 & 0xFF) / 255.0F;
            float var23 = (var43 >> 8 & 0xFF) / 255.0F;
            float var24 = (var43 & 0xFF) / 255.0F;
            EnumParticleTypes var25 = EnumParticleTypes.SPELL;
            if (Items.potionitem.isEffectInstant(var4)) {
               var25 = EnumParticleTypes.SPELL_INSTANT;
            }

            for (int var47 = 0; var47 < 100; var47++) {
               double var27 = var5.nextDouble() * 4.0;
               double var29 = var5.nextDouble() * Math.PI * 2.0;
               double var31 = Math.cos(var29) * var27;
               double var51 = 0.01 + var5.nextDouble() * 0.5;
               double var52 = Math.sin(var29) * var27;
               EntityFX var53 = this.spawnEntityFX(
                  var25.getParticleID(), var25.getShouldIgnoreRange(), var15 + var31 * 0.1, var17 + 0.3, var19 + var52 * 0.1, var31, var51, var52
               );
               if (var53 != null) {
                  float var38 = 0.75F + var5.nextFloat() * 0.25F;
                  var53.setRBGColorF(var22 * var38, var23 * var38, var24 * var38);
                  var53.multiplyVelocity((float)var27);
               }
            }

            this.theWorld.playSoundAtPos(var3, "game.potion.smash", 1.0F, this.theWorld.rand.nextFloat() * 0.1F + 0.9F, false);
            break;
         case 2003:
            double var26 = var3.getX() + 0.5;
            double var28 = var3.getY();
            double var30 = var3.getZ() + 0.5;

            for (int var49 = 0; var49 < 8; var49++) {
               this.spawnParticle(
                  EnumParticleTypes.ITEM_CRACK,
                  var26,
                  var28,
                  var30,
                  var5.nextGaussian() * 0.15,
                  var5.nextDouble() * 0.2,
                  var5.nextGaussian() * 0.15,
                  Item.getIdFromItem(Items.ender_eye)
               );
            }

            for (double var50 = 0.0; var50 < Math.PI * 2; var50 += Math.PI / 20) {
               this.spawnParticle(
                  EnumParticleTypes.PORTAL,
                  var26 + Math.cos(var50) * 5.0,
                  var28 - 0.4,
                  var30 + Math.sin(var50) * 5.0,
                  Math.cos(var50) * -5.0,
                  0.0,
                  Math.sin(var50) * -5.0
               );
               this.spawnParticle(
                  EnumParticleTypes.PORTAL,
                  var26 + Math.cos(var50) * 5.0,
                  var28 - 0.4,
                  var30 + Math.sin(var50) * 5.0,
                  Math.cos(var50) * -7.0,
                  0.0,
                  Math.sin(var50) * -7.0
               );
            }

            return;
         case 2004:
            for (int var32 = 0; var32 < 20; var32++) {
               double var33 = var3.getX() + 0.5 + (this.theWorld.rand.nextFloat() - 0.5) * 2.0;
               double var35 = var3.getY() + 0.5 + (this.theWorld.rand.nextFloat() - 0.5) * 2.0;
               double var37 = var3.getZ() + 0.5 + (this.theWorld.rand.nextFloat() - 0.5) * 2.0;
               this.theWorld.spawnParticle(EnumParticleTypes.SMOKE_NORMAL, var33, var35, var37, 0.0, 0.0, 0.0);
               this.theWorld.spawnParticle(EnumParticleTypes.FLAME, var33, var35, var37, 0.0, 0.0, 0.0);
            }

            return;
         case 2005:
            ItemDye.spawnBonemealParticles(this.theWorld, var3, var4);
      }
   }

   @Override
   public void sendBlockBreakProgress(int var1, BlockPos var2, int var3) {
      if (var3 >= 0 && var3 < 10) {
         DestroyBlockProgress var4 = this.damagedBlocks.get(var1);
         if (var4 == null || var4.getPosition().getX() != var2.getX() || var4.getPosition().getY() != var2.getY() || var4.getPosition().getZ() != var2.getZ()) {
            var4 = new DestroyBlockProgress(var1, var2);
            this.damagedBlocks.put(var1, var4);
         }

         var4.setPartialBlockDamage(var3);
         var4.setCloudUpdateTick(this.cloudTickCounter);
      } else {
         this.damagedBlocks.remove(var1);
      }
   }

   public void setDisplayListEntitiesDirty() {
      this.displayListEntitiesDirty = true;
   }

   public boolean ST() {
      return this.chunksToUpdate.isEmpty() && this.renderDispatcher.UL();
   }

   public void SU() {
      this.cloudRenderer.si();
   }

   public int SV() {
      return this.viewFrustum.renderChunks.length;
   }

   public int SW() {
      return this.renderInfos.size();
   }

   public int SX() {
      return this.countEntitiesRendered;
   }

   public int SY() {
      return this.countTileEntitiesRendered;
   }

   public int SZ() {
      if (this.theWorld == null) {
         return 0;
      }

      IChunkProvider var1 = this.theWorld.getChunkProvider();
      if (var1 == null) {
         return 0;
      }

      if (var1 != this.worldChunkProvider) {
         this.worldChunkProvider = var1;
         ChunkProviderClient var2 = (ChunkProviderClient)this.worldChunkProvider;
         this.worldChunkProviderMap = var2.chunkMapping;
      }

      return this.worldChunkProviderMap == null ? 0 : this.worldChunkProviderMap.getNumHashElements();
   }

   public int Ta() {
      return this.chunksToUpdate.size();
   }

   public RenderChunk x(BlockPos var1) {
      return this.viewFrustum.getRenderChunk(var1);
   }

   public WorldClient Tb() {
      return this.theWorld;
   }

   private void Tc() {
      if (amE > 0) {
         this.renderInfos = new ArrayList<>(this.renderInfos.size() + 16);
         this.renderInfosEntities = new ArrayList<>(this.renderInfosEntities.size() + 16);
         this.renderInfosTileEntities = new ArrayList(this.renderInfosTileEntities.size() + 16);
      } else {
         this.renderInfos.clear();
         this.renderInfosEntities.clear();
         this.renderInfosTileEntities.clear();
      }
   }

   public void Td() {
      if (this.firstWorldLoad) {
         this.loadRenderers();
         this.firstWorldLoad = false;
      }
   }

   public void Te() {
      if (this.renderDispatcher != null) {
         this.renderDispatcher.Te();
      }
   }

   public void Tf() {
      if (this.renderDispatcher != null) {
         this.renderDispatcher.Tf();
      }
   }

   public void updateTileEntities(Collection<TileEntity> var1, Collection<TileEntity> var2) {
      synchronized (this.setTileEntities) {
         this.setTileEntities.removeAll(var1);
         this.setTileEntities.addAll(var2);
      }
   }

   public static class ContainerLocalRenderInformation {
      final RenderChunk renderChunk;
      EnumFacing facing;
      int setFacing;

      public ContainerLocalRenderInformation(RenderChunk var1, EnumFacing var2, int var3) {
         this.renderChunk = var1;
         this.facing = var2;
         this.setFacing = var3;
      }

      public void a(byte var1, EnumFacing var2) {
         this.setFacing = this.setFacing | var1 | 1 << var2.ordinal();
      }

      public boolean e(EnumFacing var1) {
         return (this.setFacing & 1 << var1.ordinal()) > 0;
      }

      private void a(EnumFacing var1, int var2) {
         this.facing = var1;
         this.setFacing = var2;
      }
   }
}
