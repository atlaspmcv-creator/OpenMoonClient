package net.minecraft.client.renderer.chunk;

import com.google.common.collect.Sets;
import java.nio.FloatBuffer;
import java.util.Arrays;
import java.util.BitSet;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
import net.minecraft.block.Block;
import net.minecraft.block.BlockCactus;
import net.minecraft.block.BlockRedstoneWire;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.renderer.BlockRendererDispatcher;
import net.minecraft.client.renderer.GLAllocation;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.RegionRenderCache;
import net.minecraft.client.renderer.RegionRenderCacheBuilder;
import net.minecraft.client.renderer.RenderGlobal;
import net.minecraft.client.renderer.ViewFrustum;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.culling.ICamera;
import net.minecraft.client.renderer.tileentity.TileEntityRendererDispatcher;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumWorldBlockLayer;
import net.minecraft.world.World;
import net.minecraft.world.chunk.Chunk;

public class RenderChunk {
   private final World world;
   private final RenderGlobal renderGlobal;
   public static int renderChunksUpdated;
   private BlockPos position;
   public CompiledChunk compiledChunk = CompiledChunk.DUMMY;
   private final ReentrantLock lockCompileTask = new ReentrantLock();
   private final ReentrantLock lockCompiledChunk = new ReentrantLock();
   private ChunkCompileTaskGenerator compileTask = null;
   private final Set<TileEntity> setTileEntities = Sets.newHashSet();
   private final int index;
   private final FloatBuffer modelviewMatrix = GLAllocation.createDirectFloatBuffer(16);
   private final net.minecraft.client.renderer.vertex.VertexBuffer[] vertexBuffers = new net.minecraft.client.renderer.vertex.VertexBuffer[EnumWorldBlockLayer.values().length];
   public AxisAlignedBB boundingBox;
   private int frameIndex = -1;
   private boolean needsUpdate = true;
   private final EnumMap<EnumFacing, BlockPos> mapEnumFacing = null;
   private final BlockPos[] positionOffsets16 = new BlockPos[EnumFacing.VALUES.length];
   public static final EnumWorldBlockLayer[] anz = EnumWorldBlockLayer.values();
   private final EnumWorldBlockLayer[] blockLayersSingle = new EnumWorldBlockLayer[1];
   private final boolean isMipmaps = cak.avN();
   private boolean playerUpdate = false;
   public int regionX;
   public int regionZ;
   private final RenderChunk[] renderChunksOfset16 = new RenderChunk[6];
   private boolean renderChunksOffset16Updated = false;
   private Chunk chunk;
   private final RenderChunk[] renderChunkNeighbours = new RenderChunk[EnumFacing.VALUES.length];
   private final RenderChunk[] renderChunkNeighboursValid = new RenderChunk[EnumFacing.VALUES.length];
   private boolean renderChunkNeighboursUpated = false;
   private final RenderGlobal.ContainerLocalRenderInformation renderInfo = new RenderGlobal.ContainerLocalRenderInformation(this, null, 0);
   public cuw boundingBoxParent;

   public RenderChunk(World var1, RenderGlobal var2, BlockPos var3, int var4) {
      this.world = var1;
      this.renderGlobal = var2;
      this.index = var4;
      if (!var3.equals(this.getPosition())) {
         this.setPosition(var3);
      }

      if (OpenGlHelper.useVbo()) {
         for (int var5 = 0; var5 < EnumWorldBlockLayer.values().length; var5++) {
            this.vertexBuffers[var5] = new net.minecraft.client.renderer.vertex.VertexBuffer(DefaultVertexFormats.aqx);
         }
      }
   }

   public boolean setFrameIndex(int var1) {
      if (this.frameIndex == var1) {
         return false;
      }

      this.frameIndex = var1;
      return true;
   }

   public net.minecraft.client.renderer.vertex.VertexBuffer getVertexBufferByLayer(int var1) {
      return this.vertexBuffers[var1];
   }

   public void setPosition(BlockPos var1) {
      this.stopCompileTask();
      this.position = var1;
      byte var2 = 8;
      this.regionX = var1.getX() >> var2 << var2;
      this.regionZ = var1.getZ() >> var2 << var2;
      this.boundingBox = new AxisAlignedBB(var1, var1.add(16, 16, 16));
      this.US();
      Arrays.fill(this.positionOffsets16, null);
      this.renderChunksOffset16Updated = false;
      this.renderChunkNeighboursUpated = false;

      for (RenderChunk var6 : this.renderChunkNeighbours) {
         if (var6 != null) {
            var6.renderChunkNeighboursUpated = false;
         }
      }

      this.chunk = null;
      this.boundingBoxParent = null;
   }

   public void resortTransparency(float var1, float var2, float var3, ChunkCompileTaskGenerator var4) {
      CompiledChunk var5 = var4.getCompiledChunk();
      if (var5.getState() != null && !var5.isLayerEmpty(EnumWorldBlockLayer.TRANSLUCENT)) {
         WorldRenderer var6 = var4.getRegionRenderCacheBuilder().getWorldRendererByLayer(EnumWorldBlockLayer.TRANSLUCENT);
         this.preRenderBlocks(var6, this.position);
         var6.setVertexState(var5.getState());
         this.postRenderBlocks(EnumWorldBlockLayer.TRANSLUCENT, var1, var2, var3, var6, var5);
      }
   }

   public void rebuildChunk(float var1, float var2, float var3, ChunkCompileTaskGenerator var4) {
      CompiledChunk var5 = new CompiledChunk();
      boolean var6 = true;
      BlockPos var7 = new BlockPos(this.position);
      BlockPos var8 = var7.add(15, 15, 15);
      var4.getLock().lock();

      try {
         if (var4.getStatus() != ChunkCompileTaskGenerator.Status.COMPILING) {
            return;
         }

         var4.setCompiledChunk(var5);
      } finally {
         var4.getLock().unlock();
      }

      VisGraph var9 = new VisGraph();
      HashSet var10 = Sets.newHashSet();
      if (!this.B(var7)) {
         renderChunksUpdated++;
         cuj var11 = this.z(var7);
         var11.aLd();
         boolean[] var12 = new boolean[anz.length];
         BlockRendererDispatcher var13 = Minecraft.getMinecraft().getBlockRendererDispatcher();

         for (cmz var15 : cmz.d(var7, var8)) {
            IBlockState var16 = var11.r(var15);
            Block var17 = var16.getBlock();
            if (var17.isOpaqueCube()) {
               var9.func_178606_a(var15);
            }

            if (var16.getBlock().Gm()) {
               TileEntity var18 = var11.q(new BlockPos(var15));
               TileEntitySpecialRenderer var19 = TileEntityRendererDispatcher.instance.getSpecialRenderer(var18);
               if (var18 != null && var19 != null) {
                  var5.addTileEntity(var18);
                  if (var19.forceTileEntityRender()) {
                     var10.add(var18);
                  }
               }
            }

            EnumWorldBlockLayer[] var40 = this.blockLayersSingle;
            var40[0] = var17.getBlockLayer();

            for (EnumWorldBlockLayer var22 : var40) {
               EnumWorldBlockLayer var23 = var22;
               var23 = this.a(var16, var23);
               int var24 = var23.ordinal();
               if (var17.getRenderType() != -1) {
                  WorldRenderer var25 = var4.getRegionRenderCacheBuilder().getWorldRendererByLayerId(var24);
                  var25.d(var23);
                  cvc var26 = var25.b(var16, var15);
                  var26.a(var4.getRegionRenderCacheBuilder());
                  if (!var5.isLayerStarted(var23)) {
                     var5.setLayerStarted(var23);
                     this.preRenderBlocks(var25, var7);
                  }

                  var12[var24] |= var13.renderBlock(var16, var15, var11, var25);
                  if (var26.aLK()) {
                     this.a(var4.getRegionRenderCacheBuilder(), var5, var12);
                     var26.el(false);
                  }
               }
            }
         }

         for (EnumWorldBlockLayer var39 : anz) {
            if (var12[var39.ordinal()]) {
               var5.setLayerUsed(var39);
            }

            if (var5.isLayerStarted(var39)) {
               if (cak.axp()) {
                  cwd.i(var4.getRegionRenderCacheBuilder().getWorldRendererByLayer(var39));
               }

               WorldRenderer var41 = var4.getRegionRenderCacheBuilder().getWorldRendererByLayer(var39);
               this.postRenderBlocks(var39, var1, var2, var3, var41, var5);
               if (var41.animatedSprites != null) {
                  var5.a(var39, (BitSet)var41.animatedSprites.clone());
               }
            } else {
               var5.a(var39, null);
            }
         }

         var11.aLe();
      }

      var5.setVisibility(var9.computeVisibility());
      this.lockCompileTask.lock();

      try {
         HashSet var34 = Sets.newHashSet(var10);
         HashSet var35 = Sets.newHashSet(this.setTileEntities);
         var34.removeAll(this.setTileEntities);
         var35.removeAll(var10);
         this.setTileEntities.clear();
         this.setTileEntities.addAll(var10);
         this.renderGlobal.updateTileEntities(var35, var34);
      } finally {
         this.lockCompileTask.unlock();
      }
   }

   protected void finishCompileTask() {
      this.lockCompileTask.lock();

      try {
         if (this.compileTask != null && this.compileTask.getStatus() != ChunkCompileTaskGenerator.Status.DONE) {
            this.compileTask.finish();
            this.compileTask = null;
         }
      } finally {
         this.lockCompileTask.unlock();
      }
   }

   public ReentrantLock getLockCompileTask() {
      return this.lockCompileTask;
   }

   public ChunkCompileTaskGenerator makeCompileTaskChunk() {
      this.lockCompileTask.lock();

      ChunkCompileTaskGenerator var1;
      try {
         this.finishCompileTask();
         this.compileTask = new ChunkCompileTaskGenerator(this, ChunkCompileTaskGenerator.Type.REBUILD_CHUNK);
         var1 = this.compileTask;
      } finally {
         this.lockCompileTask.unlock();
      }

      return var1;
   }

   public ChunkCompileTaskGenerator makeCompileTaskTransparency() {
      this.lockCompileTask.lock();

      ChunkCompileTaskGenerator var1;
      try {
         if (this.compileTask != null && this.compileTask.getStatus() == ChunkCompileTaskGenerator.Status.PENDING) {
            return null;
         }

         if (this.compileTask != null && this.compileTask.getStatus() != ChunkCompileTaskGenerator.Status.DONE) {
            this.compileTask.finish();
            this.compileTask = null;
         }

         this.compileTask = new ChunkCompileTaskGenerator(this, ChunkCompileTaskGenerator.Type.RESORT_TRANSPARENCY);
         this.compileTask.setCompiledChunk(this.compiledChunk);
         var1 = this.compileTask;
      } finally {
         this.lockCompileTask.unlock();
      }

      return var1;
   }

   private void preRenderBlocks(WorldRenderer var1, BlockPos var2) {
      var1.begin(7, DefaultVertexFormats.aqx);
      if (cak.axO()) {
         byte var3 = 8;
         int var4 = var2.getX() >> var3 << var3;
         int var5 = var2.getY() >> var3 << var3;
         int var6 = var2.getZ() >> var3 << var3;
         var4 = this.regionX;
         var6 = this.regionZ;
         var1.setTranslation(-var4, -var5, -var6);
      } else {
         var1.setTranslation(-var2.getX(), -var2.getY(), -var2.getZ());
      }
   }

   private void postRenderBlocks(EnumWorldBlockLayer var1, float var2, float var3, float var4, WorldRenderer var5, CompiledChunk var6) {
      if (var1 == EnumWorldBlockLayer.TRANSLUCENT && !var6.isLayerEmpty(var1)) {
         var5.sortVertexData(var2, var3, var4);
         var6.setState(var5.getVertexState());
      }

      var5.finishDrawing();
   }

   private void US() {
      GlStateManager.pushMatrix();
      GlStateManager.loadIdentity();
      float var1 = 1.000001F;
      GlStateManager.translate(-8.0F, -8.0F, -8.0F);
      GlStateManager.scale(var1, var1, var1);
      GlStateManager.translate(8.0F, 8.0F, 8.0F);
      GlStateManager.a(2982, this.modelviewMatrix);
      GlStateManager.popMatrix();
   }

   public void multModelviewMatrix() {
      GlStateManager.multMatrix(this.modelviewMatrix);
   }

   public CompiledChunk getCompiledChunk() {
      return this.compiledChunk;
   }

   public void setCompiledChunk(CompiledChunk var1) {
      this.lockCompiledChunk.lock();

      try {
         this.compiledChunk = var1;
      } finally {
         this.lockCompiledChunk.unlock();
      }
   }

   public void stopCompileTask() {
      this.finishCompileTask();
      this.compiledChunk = CompiledChunk.DUMMY;
   }

   public void deleteGlResources() {
      this.stopCompileTask();

      for (int var1 = 0; var1 < EnumWorldBlockLayer.values().length; var1++) {
         if (this.vertexBuffers[var1] != null) {
            this.vertexBuffers[var1].deleteGlBuffers();
         }
      }
   }

   public BlockPos getPosition() {
      return this.position;
   }

   public void setNeedsUpdate(boolean var1) {
      this.needsUpdate = var1;
      if (var1) {
         if (this.UW()) {
            this.playerUpdate = true;
         }
      } else {
         this.playerUpdate = false;
      }
   }

   public boolean isNeedsUpdate() {
      return this.needsUpdate;
   }

   public BlockPos getBlockPosOffset16(EnumFacing var1) {
      return this.j(var1);
   }

   public BlockPos j(EnumFacing var1) {
      int var2 = var1.getIndex();
      BlockPos var3 = this.positionOffsets16[var2];
      if (var3 == null) {
         var3 = this.getPosition().offset(var1, 16);
         this.positionOffsets16[var2] = var3;
      }

      return var3;
   }

   private boolean UW() {
      return this.world instanceof WorldClient var1 ? var1.PQ() : false;
   }

   public boolean PQ() {
      return this.playerUpdate;
   }

   protected RegionRenderCache createRegionRenderCache(World var1, BlockPos var2, BlockPos var3, int var4) {
      return new RegionRenderCache(var1, var2, var3, var4);
   }

   private EnumWorldBlockLayer a(IBlockState var1, EnumWorldBlockLayer var2) {
      if (cng.aIt()) {
         EnumWorldBlockLayer var3 = cng.H(var1);
         if (var3 != null) {
            return var3;
         }
      }

      if (this.isMipmaps) {
         if (var2 == EnumWorldBlockLayer.CUTOUT) {
            Block var4 = var1.getBlock();
            if (var4 instanceof BlockRedstoneWire) {
               return var2;
            }

            if (var4 instanceof BlockCactus) {
               return var2;
            }

            return EnumWorldBlockLayer.CUTOUT_MIPPED;
         }
      } else if (var2 == EnumWorldBlockLayer.CUTOUT_MIPPED) {
         return EnumWorldBlockLayer.CUTOUT;
      }

      return var2;
   }

   private void a(RegionRenderCacheBuilder var1, CompiledChunk var2, boolean[] var3) {
      this.a(EnumWorldBlockLayer.CUTOUT, var1, var2, var3);
      this.a(EnumWorldBlockLayer.CUTOUT_MIPPED, var1, var2, var3);
      this.a(EnumWorldBlockLayer.TRANSLUCENT, var1, var2, var3);
   }

   private void a(EnumWorldBlockLayer var1, RegionRenderCacheBuilder var2, CompiledChunk var3, boolean[] var4) {
      WorldRenderer var5 = var2.getWorldRendererByLayer(var1);
      if (var5.TI()) {
         var3.setLayerStarted(var1);
         var4[var1.ordinal()] = true;
      }
   }

   private cuj z(BlockPos var1) {
      BlockPos var2 = var1.add(-1, -1, -1);
      BlockPos var3 = var1.add(16, 16, 16);
      RegionRenderCache var4 = this.createRegionRenderCache(this.world, var2, var3, 1);
      return new cuj(var4, var2, var3, 1);
   }

   public RenderChunk a(ViewFrustum var1, EnumFacing var2) {
      if (!this.renderChunksOffset16Updated) {
         for (int var3 = 0; var3 < EnumFacing.VALUES.length; var3++) {
            EnumFacing var4 = EnumFacing.VALUES[var3];
            BlockPos var5 = this.getBlockPosOffset16(var4);
            this.renderChunksOfset16[var3] = var1.getRenderChunk(var5);
         }

         this.renderChunksOffset16Updated = true;
      }

      return this.renderChunksOfset16[var2.ordinal()];
   }

   public Chunk UX() {
      return this.A(this.position);
   }

   private Chunk A(BlockPos var1) {
      Chunk var2 = this.chunk;
      if (var2 == null || !var2.isLoaded()) {
         var2 = this.world.getChunkFromBlockCoords(var1);
         this.chunk = var2;
      }

      return var2;
   }

   public boolean UY() {
      return this.B(this.position);
   }

   private boolean B(BlockPos var1) {
      int var2 = var1.getY();
      int var3 = var2 + 15;
      return this.A(var1).getAreLevelsEmpty(var2, var3);
   }

   public void a(EnumFacing var1, RenderChunk var2) {
      this.renderChunkNeighbours[var1.ordinal()] = var2;
      this.renderChunkNeighboursValid[var1.ordinal()] = var2;
   }

   public RenderChunk k(EnumFacing var1) {
      if (!this.renderChunkNeighboursUpated) {
         this.Va();
      }

      return this.renderChunkNeighboursValid[var1.ordinal()];
   }

   public RenderGlobal.ContainerLocalRenderInformation UZ() {
      return this.renderInfo;
   }

   private void Va() {
      int var1 = this.getPosition().getX();
      int var2 = this.getPosition().getZ();
      int var3 = EnumFacing.NORTH.ordinal();
      int var4 = EnumFacing.SOUTH.ordinal();
      int var5 = EnumFacing.WEST.ordinal();
      int var6 = EnumFacing.EAST.ordinal();
      this.renderChunkNeighboursValid[var3] = this.renderChunkNeighbours[var3].getPosition().getZ() == var2 - 16 ? this.renderChunkNeighbours[var3] : null;
      this.renderChunkNeighboursValid[var4] = this.renderChunkNeighbours[var4].getPosition().getZ() == var2 + 16 ? this.renderChunkNeighbours[var4] : null;
      this.renderChunkNeighboursValid[var5] = this.renderChunkNeighbours[var5].getPosition().getX() == var1 - 16 ? this.renderChunkNeighbours[var5] : null;
      this.renderChunkNeighboursValid[var6] = this.renderChunkNeighbours[var6].getPosition().getX() == var1 + 16 ? this.renderChunkNeighbours[var6] : null;
      this.renderChunkNeighboursUpated = true;
   }

   public boolean a(ICamera var1, int var2) {
      return this.Vb().b(var1, var2) || var1.isBoundingBoxInFrustum(this.boundingBox);
   }

   public cuw Vb() {
      if (this.boundingBoxParent == null) {
         BlockPos var1 = this.getPosition();
         int var2 = var1.getX();
         int var3 = var1.getY();
         int var4 = var1.getZ();
         byte var5 = 5;
         int var6 = var2 >> var5 << var5;
         int var7 = var3 >> var5 << var5;
         int var8 = var4 >> var5 << var5;
         if (var6 != var2 || var7 != var3 || var8 != var4) {
            cuw var9 = this.renderGlobal.x(new BlockPos(var6, var7, var8)).Vb();
            if (var9 != null && var9.minX == var6 && var9.minY == var7 && var9.minZ == var8) {
               this.boundingBoxParent = var9;
            }
         }

         if (this.boundingBoxParent == null) {
            int var10 = 1 << var5;
            this.boundingBoxParent = new cuw(var6, var7, var8, var6 + var10, var7 + var10, var8 + var10);
         }
      }

      return this.boundingBoxParent;
   }

   @Override
   public String toString() {
      return "pos: " + this.getPosition() + ", frameIndex: " + this.frameIndex;
   }
}
