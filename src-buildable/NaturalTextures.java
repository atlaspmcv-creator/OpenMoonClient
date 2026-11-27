import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.ArrayList;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ResourceLocation;

public class NaturalTextures {
   private static NaturalProperties[] propertiesByIndex = new NaturalProperties[0];

   public static void update() {
      propertiesByIndex = new NaturalProperties[0];
      if (OptiFineConfig.axl()) {
         String text = "optifine/natural.properties";

         try {
            ResourceLocation location = new ResourceLocation(text);
            if (!OptiFineConfig.hasResource(location)) {
               OptiFineConfig.dbg("NaturalTextures: configuration \"" + text + "\" not found");
               return;
            }

            boolean flag = OptiFineConfig.isFromDefaultResourcePack(location);
            InputStream inputStream = OptiFineConfig.getResourceStream(location);
            ArrayList list = new ArrayList(256);
            String text2 = OptiFineConfig.readInputStream(inputStream);
            inputStream.close();
            String[] textArray = OptiFineConfig.z(text2, "\n\r");
            if (flag) {
               OptiFineConfig.dbg("Natural Textures: Parsing default configuration \"" + text + "\"");
               OptiFineConfig.dbg("Natural Textures: Valid only for textures from default resource pack");
            } else {
               OptiFineConfig.dbg("Natural Textures: Parsing configuration \"" + text + "\"");
            }

            TextureMap textureMap = TextureUtils.getTextureMapBlocks();

            for (String text3 : textArray) {
               String text4 = text3.trim();
               if (!text4.startsWith("#")) {
                  String[] textArray2 = OptiFineConfig.z(text4, "=");
                  if (textArray2.length != 2) {
                     OptiFineConfig.warn("Natural Textures: Invalid \"" + text + "\" line: " + text4);
                  } else {
                     String text5 = textArray2[0].trim();
                     String text6 = textArray2[1].trim();
                     TextureAtlasSprite textureAtlasSprite = textureMap.dw("minecraft:blocks/" + text5);
                     if (textureAtlasSprite == null) {
                        OptiFineConfig.warn("Natural Textures: Texture not found: \"" + text + "\" line: " + text4);
                     } else {
                        int value = textureAtlasSprite.Wl();
                        if (value < 0) {
                           OptiFineConfig.warn("Natural Textures: Invalid \"" + text + "\" line: " + text4);
                        } else {
                           if (flag && !OptiFineConfig.isFromDefaultResourcePack(new ResourceLocation("textures/blocks/" + text5 + ".png"))) {
                              return;
                           }

                           NaturalProperties naturalProperties = new NaturalProperties(text6);
                           if (naturalProperties.isValid()) {
                              while (list.size() <= value) {
                                 list.add(null);
                              }

                              list.set(value, naturalProperties);
                              OptiFineConfig.dbg("NaturalTextures: " + text5 + " = " + text6);
                           }
                        }
                     }
                  }
               }
            }

            propertiesByIndex = (NaturalProperties[])list.toArray(new NaturalProperties[0]);
         } catch (FileNotFoundException fileNotFoundException) {
            OptiFineConfig.warn("NaturalTextures: configuration \"" + text + "\" not found");
         } catch (Exception exception) {
            exception.printStackTrace();
         }
      }
   }

   public static BakedQuad getNaturalTexture(BlockPos pos, BakedQuad bakedQuad) {
      TextureAtlasSprite textureAtlasSprite = bakedQuad.TP();
      if (textureAtlasSprite == null) {
         return bakedQuad;
      }

      NaturalProperties naturalProperties = getNaturalProperties(textureAtlasSprite);
      if (naturalProperties == null) {
         return bakedQuad;
      }

      int value = ConnectedTextures.getSide(bakedQuad.getFace());
      int value2 = OptiFineConfig.getRandom(pos, value);
      int value3 = 0;
      boolean flag = false;
      if (naturalProperties.rotation > 1) {
         value3 = value2 & 3;
      }

      if (naturalProperties.rotation == 2) {
         value3 = value3 / 2 * 2;
      }

      if (naturalProperties.flip) {
         flag = (value2 & 4) != 0;
      }

      return naturalProperties.getQuad(bakedQuad, value3, flag);
   }

   public static NaturalProperties getNaturalProperties(TextureAtlasSprite textureAtlasSprite) {
      if (!(textureAtlasSprite instanceof TextureAtlasSprite)) {
         return null;
      }

      int value = textureAtlasSprite.Wl();
      return value >= 0 && value < propertiesByIndex.length ? propertiesByIndex[value] : null;
   }
}
