import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureMap;

public class ItemIconRenderer {
   private static final float Wt = 0.14F;
   private static final float Wu = 1.0F;
   private static final float Wv = 0.8F;
   private static final float Ww = 0.6F;

   public static RenderTask kH() {
      return RenderTask.tf().b(ShaderType.TEXTURE_COL).tm();
   }

   public static void j(RenderTask task) {
      GlStateManager.RH();
      Minecraft.getMinecraft().getTextureManager().f(TextureMap.locationBlocksTexture);
      task.render();
      GlStateManager.bindTexture(0);
   }

   public static void a(RenderTask task, InventoryItemType inventoryItemType, float floatValue, float floatValue2, float floatValue3, float floatValue4) {
      TextureMap textureMap = Minecraft.getMinecraft().getTextureMapBlocks();
      if (textureMap != null) {
         float floatValue5 = floatValue3 * 0.14F;

         for (InventoryItemType.IconLayer iconLayer : inventoryItemType.icon()) {
            TextureAtlasSprite textureAtlasSprite = textureMap.getAtlasSprite(iconLayer.sprite());
            if (textureAtlasSprite != null) {
               if (iconLayer.cube()) {
                  a(task, textureAtlasSprite, iconLayer.tint(), floatValue + floatValue5, floatValue2 + floatValue5, floatValue3 - floatValue5 * 2.0F, floatValue4);
               } else {
                  task.a(
                     TintedTextureRect.create(
                        floatValue + floatValue5,
                        floatValue2 + floatValue5,
                        floatValue + floatValue3 - floatValue5,
                        floatValue2 + floatValue3 - floatValue5,
                        textureAtlasSprite.getMinU(),
                        textureAtlasSprite.getMinV(),
                        textureAtlasSprite.getMaxU(),
                        textureAtlasSprite.getMaxV(),
                        b(iconLayer.tint(), 1.0F, floatValue4)
                     )
                  );
               }
            }
         }
      }
   }

   private static void a(RenderTask task, TextureAtlasSprite textureAtlasSprite, int value, float floatValue, float floatValue2, float floatValue3, float floatValue4) {
      float floatValue5 = floatValue3 * 0.47F;
      float floatValue6 = floatValue + floatValue3 / 2.0F;
      float floatValue7 = floatValue6 - floatValue5;
      float floatValue8 = floatValue6 + floatValue5;
      float floatValue9 = floatValue2;
      float floatValue10 = floatValue2 + floatValue3;
      float floatValue11 = floatValue3 * 0.25F;
      float floatValue12 = floatValue9 + floatValue11;
      float floatValue13 = floatValue9 + floatValue11 * 2.0F;
      float floatValue14 = floatValue10 - floatValue11;
      QuadTextureTemplate.QuadTextureTemplateBuilder quadTextureTemplateBuilder = QuadTextureTemplate.vl()
         .aJ(textureAtlasSprite.getMinU())
         .aK(textureAtlasSprite.getMinV())
         .aL(textureAtlasSprite.getMaxU())
         .aM(textureAtlasSprite.getMaxV());
      task.a(quadTextureTemplateBuilder.aB(floatValue7).aC(floatValue12).aD(floatValue6).aE(floatValue9).aF(floatValue8).aG(floatValue12).aH(floatValue6).aI(floatValue13).af(b(value, 1.0F, floatValue4)).vm());
      task.a(quadTextureTemplateBuilder.aB(floatValue7).aC(floatValue12).aD(floatValue6).aE(floatValue13).aF(floatValue6).aG(floatValue10).aH(floatValue7).aI(floatValue14).af(b(value, 0.8F, floatValue4)).vm());
      task.a(quadTextureTemplateBuilder.aB(floatValue6).aC(floatValue13).aD(floatValue8).aE(floatValue12).aF(floatValue8).aG(floatValue14).aH(floatValue6).aI(floatValue10).af(b(value, 0.6F, floatValue4)).vm());
   }

   private static int b(int value, float floatValue, float floatValue2) {
      int value2 = (int)((value >> 16 & 0xFF) * floatValue);
      int value3 = (int)((value >> 8 & 0xFF) * floatValue);
      int value4 = (int)((value & 0xFF) * floatValue);
      return GuiColors.a(value2 << 16 | value3 << 8 | value4, (value >>> 24) / 255.0F * floatValue2);
   }
}
