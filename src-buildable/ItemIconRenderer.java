import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureMap;

public class ItemIconRenderer {
   private static final float iconInset = 0.14F;
   private static final float frontShade = 1.0F;
   private static final float sideShade = 0.8F;
   private static final float bottomShade = 0.6F;

   public static RenderTask createTask() {
      return RenderTask.builder().shader(ShaderType.TEXTURE_COL).build();
   }

   public static void render(RenderTask task) {
      GlStateManager.RH();
      Minecraft.getMinecraft().getTextureManager().f(TextureMap.locationBlocksTexture);
      task.render();
      GlStateManager.bindTexture(0);
   }

   public static void renderIcon(RenderTask task, InventoryItemType inventoryItemType, float floatValue, float floatValue2, float floatValue3, float floatValue4) {
      TextureMap textureMap = Minecraft.getMinecraft().getTextureMapBlocks();
      if (textureMap != null) {
         float floatValue5 = floatValue3 * 0.14F;

         for (InventoryItemType.IconLayer iconLayer : inventoryItemType.icon()) {
            TextureAtlasSprite textureAtlasSprite = textureMap.getAtlasSprite(iconLayer.sprite());
            if (textureAtlasSprite != null) {
               if (iconLayer.cube()) {
                  renderCubeIcon(task, textureAtlasSprite, iconLayer.tint(), floatValue + floatValue5, floatValue2 + floatValue5, floatValue3 - floatValue5 * 2.0F, floatValue4);
               } else {
                  task.addDrawCommand(
                     TintedTextureRect.create(
                        floatValue + floatValue5,
                        floatValue2 + floatValue5,
                        floatValue + floatValue3 - floatValue5,
                        floatValue2 + floatValue3 - floatValue5,
                        textureAtlasSprite.getMinU(),
                        textureAtlasSprite.getMinV(),
                        textureAtlasSprite.getMaxU(),
                        textureAtlasSprite.getMaxV(),
                        tintColor(iconLayer.tint(), 1.0F, floatValue4)
                     )
                  );
               }
            }
         }
      }
   }

   private static void renderCubeIcon(RenderTask task, TextureAtlasSprite textureAtlasSprite, int value, float floatValue, float floatValue2, float floatValue3, float floatValue4) {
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
      QuadTextureTemplate.QuadTextureTemplateBuilder quadTextureTemplateBuilder = QuadTextureTemplate.builder()
         .leftU(textureAtlasSprite.getMinU())
         .topV(textureAtlasSprite.getMinV())
         .rightU(textureAtlasSprite.getMaxU())
         .bottomV(textureAtlasSprite.getMaxV());
      task.addDrawCommand(quadTextureTemplateBuilder.topLeftX(floatValue7).topLeftY(floatValue12).topRightX(floatValue6).topRightY(floatValue9).bottomRightX(floatValue8).bottomRightY(floatValue12).bottomLeftX(floatValue6).bottomLeftY(floatValue13).color(tintColor(value, 1.0F, floatValue4)).build());
      task.addDrawCommand(quadTextureTemplateBuilder.topLeftX(floatValue7).topLeftY(floatValue12).topRightX(floatValue6).topRightY(floatValue13).bottomRightX(floatValue6).bottomRightY(floatValue10).bottomLeftX(floatValue7).bottomLeftY(floatValue14).color(tintColor(value, 0.8F, floatValue4)).build());
      task.addDrawCommand(quadTextureTemplateBuilder.topLeftX(floatValue6).topLeftY(floatValue13).topRightX(floatValue8).topRightY(floatValue12).bottomRightX(floatValue8).bottomRightY(floatValue14).bottomLeftX(floatValue6).bottomLeftY(floatValue10).color(tintColor(value, 0.6F, floatValue4)).build());
   }

   private static int tintColor(int value, float floatValue, float floatValue2) {
      int value2 = (int)((value >> 16 & 0xFF) * floatValue);
      int value3 = (int)((value >> 8 & 0xFF) * floatValue);
      int value4 = (int)((value & 0xFF) * floatValue);
      return GuiColors.withAlpha(value2 << 16 | value3 << 8 | value4, (value >>> 24) / 255.0F * floatValue2);
   }
}
