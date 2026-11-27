import java.util.ArrayList;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.block.model.BlockFaceUV;
import net.minecraft.client.renderer.block.model.BlockPartFace;
import net.minecraft.client.renderer.block.model.BlockPartRotation;
import net.minecraft.client.renderer.block.model.BreakingFour;
import net.minecraft.client.renderer.block.model.FaceBakery;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.resources.model.IBakedModel;
import net.minecraft.client.resources.model.ModelManager;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.client.resources.model.ModelRotation;
import net.minecraft.client.resources.model.SimpleBakedModel;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import org.lwjgl.util.vector.l;

public class BlockModelUtils {
   private static final float VERTEX_COORD_ACCURACY = 1.0E-6F;

   public static IBakedModel makeModelCube(String text, int value) {
      TextureAtlasSprite textureAtlasSprite = OptiFineConfig.getMinecraft().getTextureMapBlocks().getAtlasSprite(text);
      return makeModelCube(textureAtlasSprite, value);
   }

   public static IBakedModel makeModelCube(TextureAtlasSprite textureAtlasSprite, int value) {
      ArrayList list = new ArrayList();
      EnumFacing[] facingArray = EnumFacing.VALUES;
      ArrayList list2 = new ArrayList();

      for (EnumFacing facing : facingArray) {
         ArrayList list3 = new ArrayList();
         list3.add(makeBakedQuad(facing, textureAtlasSprite, value));
         list2.add(list3);
      }

      return new SimpleBakedModel(list, list2, true, true, textureAtlasSprite, ItemCameraTransforms.DEFAULT);
   }

   public static IBakedModel joinModelsCube(IBakedModel iBakedModel, IBakedModel iBakedModel2) {
      ArrayList list = new ArrayList();
      list.addAll(iBakedModel.getGeneralQuads());
      list.addAll(iBakedModel2.getGeneralQuads());
      EnumFacing[] facingArray = EnumFacing.VALUES;
      ArrayList list2 = new ArrayList();

      for (EnumFacing facing : facingArray) {
         ArrayList list3 = new ArrayList();
         list3.addAll(iBakedModel.getFaceQuads(facing));
         list3.addAll(iBakedModel2.getFaceQuads(facing));
         list2.add(list3);
      }

      boolean flag = iBakedModel.isAmbientOcclusion();
      boolean flag2 = iBakedModel.isBuiltInRenderer();
      TextureAtlasSprite textureAtlasSprite = iBakedModel.getParticleTexture();
      ItemCameraTransforms itemCameraTransforms = iBakedModel.getItemCameraTransforms();
      return new SimpleBakedModel(list, list2, flag, flag2, textureAtlasSprite, itemCameraTransforms);
   }

   public static BakedQuad makeBakedQuad(EnumFacing facing, TextureAtlasSprite textureAtlasSprite, int value) {
      l l = new l(0.0F, 0.0F, 0.0F);
      l l2 = new l(16.0F, 16.0F, 16.0F);
      BlockFaceUV blockFaceUV = new BlockFaceUV(new float[]{0.0F, 0.0F, 16.0F, 16.0F}, 0);
      BlockPartFace blockPartFace = new BlockPartFace(facing, value, "#" + facing.getName(), blockFaceUV);
      ModelRotation modelRotation = ModelRotation.X0_Y0;
      Object object = null;
      boolean flag = false;
      boolean flag2 = true;
      FaceBakery faceBakery = new FaceBakery();
      return faceBakery.a(l, l2, blockPartFace, textureAtlasSprite, facing, modelRotation, (BlockPartRotation)object, flag, flag2);
   }

   public static IBakedModel makeModel(String text, String text2, String text3) {
      TextureMap textureMap = OptiFineConfig.getMinecraft().getTextureMapBlocks();
      TextureAtlasSprite textureAtlasSprite = textureMap.dw(text2);
      TextureAtlasSprite textureAtlasSprite2 = textureMap.dw(text3);
      return makeModel(text, textureAtlasSprite, textureAtlasSprite2);
   }

   public static IBakedModel makeModel(String text, TextureAtlasSprite textureAtlasSprite, TextureAtlasSprite textureAtlasSprite2) {
      if (textureAtlasSprite != null && textureAtlasSprite2 != null) {
         ModelManager modelManager = OptiFineConfig.getModelManager();
         if (modelManager == null) {
            return null;
         }

         ModelResourceLocation modelResourceLocation = new ModelResourceLocation(text, "normal");
         IBakedModel iBakedModel = modelManager.getModel(modelResourceLocation);
         if (iBakedModel != null && iBakedModel != modelManager.getMissingModel()) {
            IBakedModel iBakedModel2 = ModelUtils.duplicateModel(iBakedModel);
            EnumFacing[] facingArray = EnumFacing.VALUES;

            for (EnumFacing facing : facingArray) {
               List list = iBakedModel2.getFaceQuads(facing);
               replaceTexture(list, textureAtlasSprite, textureAtlasSprite2);
            }

            List list2 = iBakedModel2.getGeneralQuads();
            replaceTexture(list2, textureAtlasSprite, textureAtlasSprite2);
            return iBakedModel2;
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   private static void replaceTexture(List<BakedQuad> list, TextureAtlasSprite textureAtlasSprite, TextureAtlasSprite textureAtlasSprite2) {
      ArrayList list2 = new ArrayList();

      for (BakedQuad bakedQuad : list) {
         if (bakedQuad.TP() == textureAtlasSprite) {
            bakedQuad = new BreakingFour(bakedQuad, textureAtlasSprite2);
         }

         list2.add(bakedQuad);
      }

      list.clear();
      list.addAll(list2);
   }

   public static void snapVertexPosition(l l) {
      l.fF(snapVertexCoord(l.aBz()));
      l.fG(snapVertexCoord(l.aBA()));
      l.fH(snapVertexCoord(l.aBB()));
   }

   private static float snapVertexCoord(float floatValue) {
      return floatValue > -1.0E-6F && floatValue < 1.0E-6F ? 0.0F : (floatValue > 0.999999F && floatValue < 1.000001F ? 1.0F : floatValue);
   }

   public static AxisAlignedBB getOffsetBoundingBox(AxisAlignedBB box, Block.EnumOffsetType enumOffsetType, BlockPos pos) {
      int value = pos.getX();
      int value2 = pos.getZ();
      long longValue = value * 3129871L ^ value2 * 116129781L;
      longValue = longValue * longValue * 42317861L + longValue * 11L;
      double doubleValue = ((float)(longValue >> 16 & 15L) / 15.0F - 0.5) * 0.5;
      double doubleValue2 = ((float)(longValue >> 24 & 15L) / 15.0F - 0.5) * 0.5;
      double doubleValue3 = 0.0;
      if (enumOffsetType == Block.EnumOffsetType.XYZ) {
         doubleValue3 = ((float)(longValue >> 20 & 15L) / 15.0F - 1.0) * 0.2;
      }

      return box.offset(doubleValue, doubleValue3, doubleValue2);
   }
}
