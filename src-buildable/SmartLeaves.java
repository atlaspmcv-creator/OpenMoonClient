import java.util.ArrayList;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.BlockNewLeaf;
import net.minecraft.block.BlockOldLeaf;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.resources.model.IBakedModel;
import net.minecraft.client.resources.model.ModelManager;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ResourceLocation;

public class SmartLeaves {
   private static IBakedModel modelLeavesCullAcacia = null;
   private static IBakedModel modelLeavesCullBirch = null;
   private static IBakedModel modelLeavesCullDarkOak = null;
   private static IBakedModel modelLeavesCullJungle = null;
   private static IBakedModel modelLeavesCullOak = null;
   private static IBakedModel modelLeavesCullSpruce = null;
   private static List generalQuadsCullAcacia = null;
   private static List generalQuadsCullBirch = null;
   private static List generalQuadsCullDarkOak = null;
   private static List generalQuadsCullJungle = null;
   private static List generalQuadsCullOak = null;
   private static List generalQuadsCullSpruce = null;
   private static IBakedModel modelLeavesDoubleAcacia = null;
   private static IBakedModel modelLeavesDoubleBirch = null;
   private static IBakedModel modelLeavesDoubleDarkOak = null;
   private static IBakedModel modelLeavesDoubleJungle = null;
   private static IBakedModel modelLeavesDoubleOak = null;
   private static IBakedModel modelLeavesDoubleSpruce = null;

   public static IBakedModel getLeavesModel(IBakedModel iBakedModel, IBlockState state) {
      if (!OptiFineConfig.awe()) {
         return iBakedModel;
      }

      List list = iBakedModel.getGeneralQuads();
      return list == generalQuadsCullAcacia ? modelLeavesDoubleAcacia : (list == generalQuadsCullBirch ? modelLeavesDoubleBirch : (list == generalQuadsCullDarkOak ? modelLeavesDoubleDarkOak : (list == generalQuadsCullJungle ? modelLeavesDoubleJungle : (list == generalQuadsCullOak ? modelLeavesDoubleOak : (list == generalQuadsCullSpruce ? modelLeavesDoubleSpruce : iBakedModel)))));
   }

   public static boolean isSameLeaves(IBlockState state, IBlockState state2) {
      if (state == state2) {
         return true;
      }

      Block block = state.getBlock();
      Block block2 = state2.getBlock();
      return block == block2
         && (
            block instanceof BlockOldLeaf
               ? state.getValue(BlockOldLeaf.VARIANT).equals(state2.getValue(BlockOldLeaf.VARIANT))
               : block instanceof BlockNewLeaf && state.getValue(BlockNewLeaf.VARIANT).equals(state2.getValue(BlockNewLeaf.VARIANT))
         );
   }

   public static void updateLeavesModels() {
      ArrayList list = new ArrayList();
      modelLeavesCullAcacia = loadLeavesModel("acacia", list);
      modelLeavesCullBirch = loadLeavesModel("birch", list);
      modelLeavesCullDarkOak = loadLeavesModel("dark_oak", list);
      modelLeavesCullJungle = loadLeavesModel("jungle", list);
      modelLeavesCullOak = loadLeavesModel("oak", list);
      modelLeavesCullSpruce = loadLeavesModel("spruce", list);
      generalQuadsCullAcacia = getGeneralQuadsSafe(modelLeavesCullAcacia);
      generalQuadsCullBirch = getGeneralQuadsSafe(modelLeavesCullBirch);
      generalQuadsCullDarkOak = getGeneralQuadsSafe(modelLeavesCullDarkOak);
      generalQuadsCullJungle = getGeneralQuadsSafe(modelLeavesCullJungle);
      generalQuadsCullOak = getGeneralQuadsSafe(modelLeavesCullOak);
      generalQuadsCullSpruce = getGeneralQuadsSafe(modelLeavesCullSpruce);
      modelLeavesDoubleAcacia = getModelDoubleFace(modelLeavesCullAcacia);
      modelLeavesDoubleBirch = getModelDoubleFace(modelLeavesCullBirch);
      modelLeavesDoubleDarkOak = getModelDoubleFace(modelLeavesCullDarkOak);
      modelLeavesDoubleJungle = getModelDoubleFace(modelLeavesCullJungle);
      modelLeavesDoubleOak = getModelDoubleFace(modelLeavesCullOak);
      modelLeavesDoubleSpruce = getModelDoubleFace(modelLeavesCullSpruce);
      if (list.size() > 0) {
         OptiFineConfig.dbg("Enable face culling: " + OptiFineConfig.arrayToString(list.toArray()));
      }
   }

   private static List getGeneralQuadsSafe(IBakedModel iBakedModel) {
      return iBakedModel == null ? null : iBakedModel.getGeneralQuads();
   }

   static IBakedModel loadLeavesModel(String text, List list) {
      ModelManager modelManager = OptiFineConfig.getModelManager();
      if (modelManager == null) {
         return null;
      }

      ResourceLocation location = new ResourceLocation("blockstates/" + text + "_leaves.json");
      if (OptiFineConfig.getDefiningResourcePack(location) != OptiFineConfig.getDefaultResourcePack()) {
         return null;
      }

      ResourceLocation location2 = new ResourceLocation("models/block/" + text + "_leaves.json");
      if (OptiFineConfig.getDefiningResourcePack(location2) != OptiFineConfig.getDefaultResourcePack()) {
         return null;
      }

      ModelResourceLocation modelResourceLocation = new ModelResourceLocation(text + "_leaves", "normal");
      IBakedModel iBakedModel = modelManager.getModel(modelResourceLocation);
      if (iBakedModel != null && iBakedModel != modelManager.getMissingModel()) {
         List list2 = iBakedModel.getGeneralQuads();
         if (list2.size() == 0) {
            return iBakedModel;
         }

         if (list2.size() != 6) {
            return null;
         }

         for (BakedQuad bakedQuad : (Iterable<BakedQuad>)list2) {
            List list3 = iBakedModel.getFaceQuads(bakedQuad.getFace());
            if (list3.size() > 0) {
               return null;
            }

            list3.add(bakedQuad);
         }

         list2.clear();
         list.add(text + "_leaves");
         return iBakedModel;
      } else {
         return null;
      }
   }

   private static IBakedModel getModelDoubleFace(IBakedModel iBakedModel) {
      if (iBakedModel == null) {
         return null;
      }

      if (iBakedModel.getGeneralQuads().size() > 0) {
         OptiFineConfig.warn("SmartLeaves: Model is not cube, general quads: " + iBakedModel.getGeneralQuads().size() + ", model: " + iBakedModel);
         return iBakedModel;
      }

      EnumFacing[] facingArray = EnumFacing.VALUES;

      for (EnumFacing facing : facingArray) {
         List list = iBakedModel.getFaceQuads(facing);
         if (list.size() != 1) {
            OptiFineConfig.warn("SmartLeaves: Model is not cube, side: " + facing + ", quads: " + list.size() + ", model: " + iBakedModel);
            return iBakedModel;
         }
      }

      IBakedModel iBakedModel2 = ModelUtils.duplicateModel(iBakedModel);
      List[] listArray = new List[facingArray.length];

      for (EnumFacing facing2 : facingArray) {
         List list2 = iBakedModel2.getFaceQuads(facing2);
         BakedQuad bakedQuad = (BakedQuad)list2.get(0);
         BakedQuad bakedQuad2 = new BakedQuad((int[])bakedQuad.getVertexData().clone(), bakedQuad.getTintIndex(), bakedQuad.getFace(), bakedQuad.TP());
         int[] valueArray = bakedQuad2.getVertexData();
         int[] valueArray2 = (int[])valueArray.clone();
         int value = valueArray.length / 4;
         System.arraycopy(valueArray, 0, valueArray2, 3 * value, value);
         System.arraycopy(valueArray, value, valueArray2, 2 * value, value);
         System.arraycopy(valueArray, 2 * value, valueArray2, value, value);
         System.arraycopy(valueArray, 3 * value, valueArray2, 0, value);
         System.arraycopy(valueArray2, 0, valueArray, 0, valueArray2.length);
         list2.add(bakedQuad2);
      }

      return iBakedModel2;
   }
}
