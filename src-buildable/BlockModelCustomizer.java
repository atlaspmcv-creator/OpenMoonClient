import com.google.common.collect.ImmutableList;
import java.util.List;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.resources.model.IBakedModel;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumWorldBlockLayer;
import net.minecraft.world.IBlockAccess;

public class BlockModelCustomizer {
   private static final List<BakedQuad> NO_QUADS = ImmutableList.of();

   public static IBakedModel getRenderModel(IBakedModel iBakedModel, IBlockState state, RenderEnv renderEnv) {
      if (renderEnv.isSmartLeaves()) {
         iBakedModel = SmartLeaves.getLeavesModel(iBakedModel, state);
      }

      return iBakedModel;
   }

   public static List<BakedQuad> getRenderQuads(
      List<BakedQuad> list, IBlockAccess iBlockAccess, IBlockState state, BlockPos pos, EnumFacing facing, EnumWorldBlockLayer enumWorldBlockLayer, long longValue, RenderEnv renderEnv
   ) {
      if (facing != null) {
         if (renderEnv.isSmartLeaves() && SmartLeaves.isSameLeaves(iBlockAccess.getBlockState(pos.offset(facing)), state)) {
            return NO_QUADS;
         }

         if (!renderEnv.isBreakingAnimation(list) && OptiFineConfig.isBetterGrass()) {
            list = BetterGrass.getFaceQuads(iBlockAccess, state, pos, facing, list);
         }
      }

      List list2 = renderEnv.getListQuadsCustomizer();
      list2.clear();

      for (int value = 0; value < list.size(); value++) {
         BakedQuad bakedQuad = (BakedQuad)list.get(value);
         BakedQuad[] bakedQuadArray = getRenderQuads(bakedQuad, iBlockAccess, state, pos, facing, longValue, renderEnv);
         if (value == 0 && list.size() == 1 && bakedQuadArray.length == 1 && bakedQuadArray[0] == bakedQuad && bakedQuad.Ud() == null) {
            return list;
         }

         for (BakedQuad bakedQuad2 : bakedQuadArray) {
            list2.add(bakedQuad2);
            if (bakedQuad2.Ud() != null) {
               renderEnv.getListQuadsOverlay(getEmissiveLayer(enumWorldBlockLayer)).addQuad(bakedQuad2.Ud(), state);
               renderEnv.setOverlaysRendered(true);
            }
         }
      }

      return list2;
   }

   private static EnumWorldBlockLayer getEmissiveLayer(EnumWorldBlockLayer enumWorldBlockLayer) {
      return enumWorldBlockLayer != null && enumWorldBlockLayer != EnumWorldBlockLayer.SOLID ? enumWorldBlockLayer : EnumWorldBlockLayer.CUTOUT_MIPPED;
   }

   private static BakedQuad[] getRenderQuads(BakedQuad bakedQuad, IBlockAccess iBlockAccess, IBlockState state, BlockPos pos, EnumFacing facing, long longValue, RenderEnv renderEnv) {
      if (renderEnv.isBreakingAnimation(bakedQuad)) {
         return renderEnv.getArrayQuadsCtm(bakedQuad);
      }

      BakedQuad bakedQuad2 = bakedQuad;
      if (OptiFineConfig.axk()) {
         BakedQuad[] bakedQuadArray = ConnectedTextures.getConnectedTexture(iBlockAccess, state, pos, bakedQuad, renderEnv);
         if (bakedQuadArray.length != 1 || bakedQuadArray[0] != bakedQuad) {
            return bakedQuadArray;
         }
      }

      if (OptiFineConfig.axl()) {
         bakedQuad = NaturalTextures.getNaturalTexture(pos, bakedQuad);
         if (bakedQuad != bakedQuad2) {
            return renderEnv.getArrayQuadsCtm(bakedQuad);
         }
      }

      return renderEnv.getArrayQuadsCtm(bakedQuad);
   }
}
