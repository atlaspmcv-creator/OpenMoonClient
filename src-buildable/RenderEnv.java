import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.BlockLeaves;
import net.minecraft.block.state.BlockStateBase;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.BlockModelRenderer;
import net.minecraft.client.renderer.RegionRenderCacheBuilder;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.block.model.BreakingFour;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumWorldBlockLayer;

public class RenderEnv {
   private IBlockState blockState;
   private BlockPos blockPos;
   private int blockId = -1;
   private int metadata = -1;
   private int bdf = -1;
   private int bdg = -1;
   private final float[] bdh = new float[EnumFacing.VALUES.length * 2];
   private final BitSet bdi = new BitSet(3);
   private final BlockModelRenderer.AmbientOcclusionFace bdj = new BlockModelRenderer.AmbientOcclusionFace();
   private BlockPosM bdk = null;
   private boolean[] bdl = null;
   private boolean[] bdm = null;
   private boolean[] bdn = null;
   private EnumFacing[] bdo = null;
   private final List<BakedQuad> bdp = new ArrayList<>();
   private final List<BakedQuad> bdq = new ArrayList<>();
   private final BakedQuad[] bdr = new BakedQuad[1];
   private final BakedQuad[] bds = new BakedQuad[2];
   private final BakedQuad[] bdt = new BakedQuad[3];
   private final BakedQuad[] bdu = new BakedQuad[4];
   private RegionRenderCacheBuilder regionRenderCacheBuilder = null;
   private final ListQuadsOverlay[] bdv = new ListQuadsOverlay[EnumWorldBlockLayer.values().length];
   private boolean bdw = false;
   private static final int bdx = -1;
   private static final int bdy = 0;
   private static final int bdz = 1;

   public RenderEnv(IBlockState state, BlockPos pos) {
      this.blockState = state;
      this.blockPos = pos;
   }

   public void reset(IBlockState state, BlockPos pos) {
      if (this.blockState != state || this.blockPos != pos) {
         this.blockState = state;
         this.blockPos = pos;
         this.blockId = -1;
         this.metadata = -1;
         this.bdf = -1;
         this.bdg = -1;
         this.bdi.clear();
      }
   }

   public int getBlockId() {
      if (this.blockId < 0) {
         if (this.blockState instanceof BlockStateBase blockStateBase) {
            this.blockId = blockStateBase.Id();
         } else {
            this.blockId = Block.getIdFromBlock(this.blockState.getBlock());
         }
      }

      return this.blockId;
   }

   public int getMetadata() {
      if (this.metadata < 0) {
         if (this.blockState instanceof BlockStateBase blockStateBase) {
            this.metadata = blockStateBase.getMetadata();
         } else {
            this.metadata = this.blockState.getBlock().getMetaFromState(this.blockState);
         }
      }

      return this.metadata;
   }

   public float[] getQuadBounds() {
      return this.bdh;
   }

   public BitSet getBoundsFlags() {
      return this.bdi;
   }

   public BlockModelRenderer.AmbientOcclusionFace getAoFace() {
      return this.bdj;
   }

   public boolean isBreakingAnimation(List list) {
      if (this.bdf == -1 && list.size() > 0) {
         if (list.get(0) instanceof BreakingFour) {
            this.bdf = 1;
         } else {
            this.bdf = 0;
         }
      }

      return this.bdf == 1;
   }

   public boolean isBreakingAnimation(BakedQuad bakedQuad) {
      if (this.bdf < 0) {
         if (bakedQuad instanceof BreakingFour) {
            this.bdf = 1;
         } else {
            this.bdf = 0;
         }
      }

      return this.bdf == 1;
   }

   public boolean isBreakingAnimation() {
      return this.bdf == 1;
   }

   public IBlockState getBlockState() {
      return this.blockState;
   }

   public BlockPosM getColorizerBlockPosM() {
      if (this.bdk == null) {
         this.bdk = new BlockPosM(0, 0, 0);
      }

      return this.bdk;
   }

   public boolean[] getBorderFlags() {
      if (this.bdl == null) {
         this.bdl = new boolean[4];
      }

      return this.bdl;
   }

   public boolean[] getBorderFlags2() {
      if (this.bdm == null) {
         this.bdm = new boolean[4];
      }

      return this.bdm;
   }

   public boolean[] getBorderFlags3() {
      if (this.bdn == null) {
         this.bdn = new boolean[4];
      }

      return this.bdn;
   }

   public EnumFacing[] getBorderDirections() {
      if (this.bdo == null) {
         this.bdo = new EnumFacing[4];
      }

      return this.bdo;
   }

   public EnumFacing[] getBorderDirections(EnumFacing facing, EnumFacing facing2, EnumFacing facing3, EnumFacing facing4) {
      EnumFacing[] facingArray = this.getBorderDirections();
      facingArray[0] = facing;
      facingArray[1] = facing2;
      facingArray[2] = facing3;
      facingArray[3] = facing4;
      return facingArray;
   }

   public boolean isSmartLeaves() {
      if (this.bdg == -1) {
         if (OptiFineConfig.awe() && this.blockState.getBlock() instanceof BlockLeaves) {
            this.bdg = 1;
         } else {
            this.bdg = 0;
         }
      }

      return this.bdg == 1;
   }

   public List<BakedQuad> getListQuadsCustomizer() {
      return this.bdp;
   }

   public BakedQuad[] getArrayQuadsCtm(BakedQuad bakedQuad) {
      this.bdr[0] = bakedQuad;
      return this.bdr;
   }

   public BakedQuad[] getArrayQuadsCtm(BakedQuad bakedQuad, BakedQuad bakedQuad2) {
      this.bds[0] = bakedQuad;
      this.bds[1] = bakedQuad2;
      return this.bds;
   }

   public BakedQuad[] getArrayQuadsCtm(BakedQuad bakedQuad, BakedQuad bakedQuad2, BakedQuad bakedQuad3) {
      this.bdt[0] = bakedQuad;
      this.bdt[1] = bakedQuad2;
      this.bdt[2] = bakedQuad3;
      return this.bdt;
   }

   public BakedQuad[] getArrayQuadsCtm(BakedQuad bakedQuad, BakedQuad bakedQuad2, BakedQuad bakedQuad3, BakedQuad bakedQuad4) {
      this.bdu[0] = bakedQuad;
      this.bdu[1] = bakedQuad2;
      this.bdu[2] = bakedQuad3;
      this.bdu[3] = bakedQuad4;
      return this.bdu;
   }

   public List<BakedQuad> getListQuadsCtmMultipass(BakedQuad[] bakedQuadArray) {
      this.bdq.clear();
      if (bakedQuadArray != null) {
         this.bdq.addAll(Arrays.asList(bakedQuadArray));
      }

      return this.bdq;
   }

   public RegionRenderCacheBuilder getRegionRenderCacheBuilder() {
      return this.regionRenderCacheBuilder;
   }

   public void setRegionRenderCacheBuilder(RegionRenderCacheBuilder regionRenderCacheBuilder2) {
      this.regionRenderCacheBuilder = regionRenderCacheBuilder2;
   }

   public ListQuadsOverlay getListQuadsOverlay(EnumWorldBlockLayer enumWorldBlockLayer) {
      ListQuadsOverlay listQuadsOverlay = this.bdv[enumWorldBlockLayer.ordinal()];
      if (listQuadsOverlay == null) {
         listQuadsOverlay = new ListQuadsOverlay();
         this.bdv[enumWorldBlockLayer.ordinal()] = listQuadsOverlay;
      }

      return listQuadsOverlay;
   }

   public boolean isOverlaysRendered() {
      return this.bdw;
   }

   public void setOverlaysRendered(boolean flag) {
      this.bdw = flag;
   }
}
