import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.resources.model.IBakedModel;
import net.minecraft.client.resources.model.SimpleBakedModel;
import net.minecraft.util.EnumFacing;

public class ModelUtils {
   public static void dbgModel(IBakedModel iBakedModel) {
      if (iBakedModel != null) {
         OptiFineConfig.dbg(
            "Model: "
               + iBakedModel
               + ", ao: "
               + iBakedModel.isAmbientOcclusion()
               + ", gui3d: "
               + iBakedModel.isGui3d()
               + ", builtIn: "
               + iBakedModel.isBuiltInRenderer()
               + ", particle: "
               + iBakedModel.getParticleTexture()
         );
         EnumFacing[] facingArray = EnumFacing.VALUES;

         for (EnumFacing facing : facingArray) {
            List list = iBakedModel.getFaceQuads(facing);
            dbgQuads(facing.getName(), list, "  ");
         }

         List list2 = iBakedModel.getGeneralQuads();
         dbgQuads("General", list2, "  ");
      }
   }

   private static void dbgQuads(String text, List<BakedQuad> list, String text2) {
      for (BakedQuad bakedQuad : list) {
         dbgQuad(text, bakedQuad, text2);
      }
   }

   public static void dbgQuad(String text, BakedQuad bakedQuad, String text2) {
      OptiFineConfig.dbg(
         text2
            + "Quad: "
            + bakedQuad.getClass().getName()
            + ", type: "
            + text
            + ", face: "
            + bakedQuad.getFace()
            + ", tint: "
            + bakedQuad.getTintIndex()
            + ", sprite: "
            + bakedQuad.TP()
      );
      dbgVertexData(bakedQuad.getVertexData(), "  " + text2);
   }

   public static void dbgVertexData(int[] valueArray, String text) {
      int value = valueArray.length / 4;
      OptiFineConfig.dbg(text + "Length: " + valueArray.length + ", step: " + value);

      for (int value2 = 0; value2 < 4; value2++) {
         int value3 = value2 * value;
         float floatValue = Float.intBitsToFloat(valueArray[value3]);
         float floatValue2 = Float.intBitsToFloat(valueArray[value3 + 1]);
         float floatValue3 = Float.intBitsToFloat(valueArray[value3 + 2]);
         int value4 = valueArray[value3 + 3];
         float floatValue4 = Float.intBitsToFloat(valueArray[value3 + 4]);
         float floatValue5 = Float.intBitsToFloat(valueArray[value3 + 5]);
         OptiFineConfig.dbg(text + value2 + " xyz: " + floatValue + "," + floatValue2 + "," + floatValue3 + " col: " + value4 + " u,v: " + floatValue4 + "," + floatValue5);
      }
   }

   public static IBakedModel duplicateModel(IBakedModel iBakedModel) {
      List list = duplicateQuadList(iBakedModel.getGeneralQuads());
      EnumFacing[] facingArray = EnumFacing.VALUES;
      ArrayList list2 = new ArrayList();

      for (EnumFacing facing : facingArray) {
         List list3 = iBakedModel.getFaceQuads(facing);
         List list4 = duplicateQuadList(list3);
         list2.add(list4);
      }

      return new SimpleBakedModel(list, list2, iBakedModel.isAmbientOcclusion(), iBakedModel.isGui3d(), iBakedModel.getParticleTexture(), iBakedModel.getItemCameraTransforms());
   }

   public static List duplicateQuadList(List<BakedQuad> list) {
      ArrayList list2 = new ArrayList();

      for (BakedQuad bakedQuad : list) {
         BakedQuad bakedQuad2 = duplicateQuad(bakedQuad);
         list2.add(bakedQuad2);
      }

      return list2;
   }

   public static BakedQuad duplicateQuad(BakedQuad bakedQuad) {
      return new BakedQuad((int[])bakedQuad.getVertexData().clone(), bakedQuad.getTintIndex(), bakedQuad.getFace(), bakedQuad.TP());
   }
}
