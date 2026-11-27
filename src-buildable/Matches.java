import net.minecraft.block.state.BlockStateBase;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.world.biome.BiomeGenBase;

public class Matches {
   public static boolean block(BlockStateBase blockStateBase, MatchBlock[] matchBlockArray) {
      if (matchBlockArray == null) {
         return true;
      }

      for (MatchBlock matchBlock : matchBlockArray) {
         if (matchBlock.matches(blockStateBase)) {
            return true;
         }
      }

      return false;
   }

   public static boolean block(int value, int value2, MatchBlock[] matchBlockArray) {
      if (matchBlockArray == null) {
         return true;
      }

      for (MatchBlock matchBlock : matchBlockArray) {
         if (matchBlock.matches(value, value2)) {
            return true;
         }
      }

      return false;
   }

   public static boolean blockId(int value, MatchBlock[] matchBlockArray) {
      if (matchBlockArray == null) {
         return true;
      }

      for (MatchBlock matchBlock : matchBlockArray) {
         if (matchBlock.getBlockId() == value) {
            return true;
         }
      }

      return false;
   }

   public static boolean metadata(int value, int[] valueArray) {
      if (valueArray == null) {
         return true;
      }

      for (int value2 : valueArray) {
         if (value2 == value) {
            return true;
         }
      }

      return false;
   }

   public static boolean sprite(TextureAtlasSprite textureAtlasSprite, TextureAtlasSprite[] textureAtlasSpriteArray) {
      if (textureAtlasSpriteArray == null) {
         return true;
      }

      for (TextureAtlasSprite textureAtlasSprite2 : textureAtlasSpriteArray) {
         if (textureAtlasSprite2 == textureAtlasSprite) {
            return true;
         }
      }

      return false;
   }

   public static boolean biome(BiomeGenBase biomeGenBase, BiomeGenBase[] biomeGenBaseArray) {
      if (biomeGenBaseArray == null) {
         return true;
      }

      for (BiomeGenBase biomeGenBase2 : biomeGenBaseArray) {
         if (biomeGenBase2 == biomeGenBase) {
            return true;
         }
      }

      return false;
   }
}
