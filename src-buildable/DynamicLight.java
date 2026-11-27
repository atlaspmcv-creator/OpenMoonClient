import java.util.HashSet;
import java.util.Set;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.renderer.RenderGlobal;
import net.minecraft.client.renderer.chunk.CompiledChunk;
import net.minecraft.client.renderer.chunk.RenderChunk;
import net.minecraft.entity.Entity;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MathHelper;

public class DynamicLight {
   private Entity entity = null;
   private double offsetY = 0.0;
   private double lastPosX = -2.1474836E9F;
   private double lastPosY = -2.1474836E9F;
   private double lastPosZ = -2.1474836E9F;
   private int lastLightLevel = 0;
   private boolean underwater = false;
   private long timeCheckMs = 0L;
   private Set<BlockPos> setLitChunkPos = new HashSet<>();
   private final BlockPos.MutableBlockPos blockPosMutable = new BlockPos.MutableBlockPos();

   public DynamicLight(Entity entity2) {
      this.entity = entity2;
      this.offsetY = entity2.getEyeHeight();
   }

   public void update(RenderGlobal renderGlobal) {
      if (OptiFineConfig.isDynamicLightsFast()) {
         long longValue = System.currentTimeMillis();
         if (longValue < this.timeCheckMs + 500L) {
            return;
         }

         this.timeCheckMs = longValue;
      }

      double doubleValue = this.entity.posX - 0.5;
      double doubleValue2 = this.entity.posY - 0.5 + this.offsetY;
      double doubleValue3 = this.entity.posZ - 0.5;
      int value = DynamicLights.getLightLevel(this.entity);
      double doubleValue4 = doubleValue - this.lastPosX;
      double doubleValue5 = doubleValue2 - this.lastPosY;
      double doubleValue6 = doubleValue3 - this.lastPosZ;
      double doubleValue7 = 0.1;
      if (Math.abs(doubleValue4) > doubleValue7 || Math.abs(doubleValue5) > doubleValue7 || Math.abs(doubleValue6) > doubleValue7 || this.lastLightLevel != value) {
         this.lastPosX = doubleValue;
         this.lastPosY = doubleValue2;
         this.lastPosZ = doubleValue3;
         this.lastLightLevel = value;
         this.underwater = false;
         WorldClient worldClient = renderGlobal.Tb();
         if (worldClient != null) {
            this.blockPosMutable.set(MathHelper.floor_double(doubleValue), MathHelper.floor_double(doubleValue2), MathHelper.floor_double(doubleValue3));
            IBlockState state = worldClient.getBlockState(this.blockPosMutable);
            Block block = state.getBlock();
            this.underwater = block == Blocks.water;
         }

         HashSet set = new HashSet();
         if (value > 0) {
            EnumFacing facing = (MathHelper.floor_double(doubleValue) & 15) >= 8 ? EnumFacing.EAST : EnumFacing.WEST;
            EnumFacing facing2 = (MathHelper.floor_double(doubleValue2) & 15) >= 8 ? EnumFacing.UP : EnumFacing.DOWN;
            EnumFacing facing3 = (MathHelper.floor_double(doubleValue3) & 15) >= 8 ? EnumFacing.SOUTH : EnumFacing.NORTH;
            BlockPos pos = new BlockPos(doubleValue, doubleValue2, doubleValue3);
            RenderChunk renderChunk = renderGlobal.x(pos);
            BlockPos pos2 = this.getChunkPos(renderChunk, pos, facing);
            RenderChunk renderChunk2 = renderGlobal.x(pos2);
            BlockPos pos3 = this.getChunkPos(renderChunk, pos, facing3);
            RenderChunk renderChunk3 = renderGlobal.x(pos3);
            BlockPos pos4 = this.getChunkPos(renderChunk2, pos2, facing3);
            RenderChunk renderChunk4 = renderGlobal.x(pos4);
            BlockPos pos5 = this.getChunkPos(renderChunk, pos, facing2);
            RenderChunk renderChunk5 = renderGlobal.x(pos5);
            BlockPos pos6 = this.getChunkPos(renderChunk5, pos5, facing);
            RenderChunk renderChunk6 = renderGlobal.x(pos6);
            BlockPos pos7 = this.getChunkPos(renderChunk5, pos5, facing3);
            RenderChunk renderChunk7 = renderGlobal.x(pos7);
            BlockPos pos8 = this.getChunkPos(renderChunk6, pos6, facing3);
            RenderChunk renderChunk8 = renderGlobal.x(pos8);
            this.updateChunkLight(renderChunk, this.setLitChunkPos, set);
            this.updateChunkLight(renderChunk2, this.setLitChunkPos, set);
            this.updateChunkLight(renderChunk3, this.setLitChunkPos, set);
            this.updateChunkLight(renderChunk4, this.setLitChunkPos, set);
            this.updateChunkLight(renderChunk5, this.setLitChunkPos, set);
            this.updateChunkLight(renderChunk6, this.setLitChunkPos, set);
            this.updateChunkLight(renderChunk7, this.setLitChunkPos, set);
            this.updateChunkLight(renderChunk8, this.setLitChunkPos, set);
         }

         this.updateLitChunks(renderGlobal);
         this.setLitChunkPos = set;
      }
   }

   private BlockPos getChunkPos(RenderChunk renderChunk, BlockPos pos, EnumFacing facing) {
      return renderChunk != null ? renderChunk.getBlockPosOffset16(facing) : pos.offset(facing, 16);
   }

   private void updateChunkLight(RenderChunk renderChunk, Set<BlockPos> set, Set<BlockPos> set2) {
      if (renderChunk != null) {
         CompiledChunk compiledChunk = renderChunk.getCompiledChunk();
         if (compiledChunk != null && !compiledChunk.isEmpty()) {
            renderChunk.setNeedsUpdate(true);
         }

         BlockPos pos = renderChunk.getPosition();
         if (set != null) {
            set.remove(pos);
         }

         if (set2 != null) {
            set2.add(pos);
         }
      }
   }

   public void updateLitChunks(RenderGlobal renderGlobal) {
      for (BlockPos pos : this.setLitChunkPos) {
         RenderChunk renderChunk = renderGlobal.x(pos);
         this.updateChunkLight(renderChunk, (Set<BlockPos>)null, (Set<BlockPos>)null);
      }
   }

   public Entity getEntity() {
      return this.entity;
   }

   public double getLastPosX() {
      return this.lastPosX;
   }

   public double getLastPosY() {
      return this.lastPosY;
   }

   public double getLastPosZ() {
      return this.lastPosZ;
   }

   public int getLastLightLevel() {
      return this.lastLightLevel;
   }

   public boolean isUnderwater() {
      return this.underwater;
   }

   public double getOffsetY() {
      return this.offsetY;
   }

   @Override
   public String toString() {
      return "Entity: " + this.entity + ", offsetY: " + this.offsetY;
   }
}
