import java.util.IdentityHashMap;
import java.util.Map;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;

public class ConnectedTexturesCompact {
   private static final int COMPACT_NONE = 0;
   private static final int COMPACT_ALL = 1;
   private static final int COMPACT_V = 2;
   private static final int COMPACT_H = 3;
   private static final int COMPACT_HV = 4;

   public static BakedQuad[] getConnectedTextureCtmCompact(int value, ConnectedProperties connectedProperties, int value2, BakedQuad bakedQuad, RenderEnv renderEnv) {
      if (connectedProperties.ctmTileIndexes != null && value >= 0 && value < connectedProperties.ctmTileIndexes.length) {
         int value3 = connectedProperties.ctmTileIndexes[value];
         if (value3 >= 0 && value3 <= connectedProperties.tileIcons.length) {
            return getQuadsCompact(value3, connectedProperties.tileIcons, bakedQuad, renderEnv);
         }
      }

      switch (value) {
         case 1:
            return getQuadsCompactH(0, 3, connectedProperties.tileIcons, value2, bakedQuad, renderEnv);
         case 2:
            return getQuadsCompact(3, connectedProperties.tileIcons, bakedQuad, renderEnv);
         case 3:
            return getQuadsCompactH(3, 0, connectedProperties.tileIcons, value2, bakedQuad, renderEnv);
         case 4:
            return getQuadsCompact4(0, 3, 2, 4, connectedProperties.tileIcons, value2, bakedQuad, renderEnv);
         case 5:
            return getQuadsCompact4(3, 0, 4, 2, connectedProperties.tileIcons, value2, bakedQuad, renderEnv);
         case 6:
            return getQuadsCompact4(2, 4, 2, 4, connectedProperties.tileIcons, value2, bakedQuad, renderEnv);
         case 7:
            return getQuadsCompact4(3, 3, 4, 4, connectedProperties.tileIcons, value2, bakedQuad, renderEnv);
         case 8:
            return getQuadsCompact4(4, 1, 4, 4, connectedProperties.tileIcons, value2, bakedQuad, renderEnv);
         case 9:
            return getQuadsCompact4(4, 4, 4, 1, connectedProperties.tileIcons, value2, bakedQuad, renderEnv);
         case 10:
            return getQuadsCompact4(1, 4, 1, 4, connectedProperties.tileIcons, value2, bakedQuad, renderEnv);
         case 11:
            return getQuadsCompact4(1, 1, 4, 4, connectedProperties.tileIcons, value2, bakedQuad, renderEnv);
         case 12:
            return getQuadsCompactV(0, 2, connectedProperties.tileIcons, value2, bakedQuad, renderEnv);
         case 13:
            return getQuadsCompact4(0, 3, 2, 1, connectedProperties.tileIcons, value2, bakedQuad, renderEnv);
         case 14:
            return getQuadsCompactV(3, 1, connectedProperties.tileIcons, value2, bakedQuad, renderEnv);
         case 15:
            return getQuadsCompact4(3, 0, 1, 2, connectedProperties.tileIcons, value2, bakedQuad, renderEnv);
         case 16:
            return getQuadsCompact4(2, 4, 0, 3, connectedProperties.tileIcons, value2, bakedQuad, renderEnv);
         case 17:
            return getQuadsCompact4(4, 2, 3, 0, connectedProperties.tileIcons, value2, bakedQuad, renderEnv);
         case 18:
            return getQuadsCompact4(4, 4, 3, 3, connectedProperties.tileIcons, value2, bakedQuad, renderEnv);
         case 19:
            return getQuadsCompact4(4, 2, 4, 2, connectedProperties.tileIcons, value2, bakedQuad, renderEnv);
         case 20:
            return getQuadsCompact4(1, 4, 4, 4, connectedProperties.tileIcons, value2, bakedQuad, renderEnv);
         case 21:
            return getQuadsCompact4(4, 4, 1, 4, connectedProperties.tileIcons, value2, bakedQuad, renderEnv);
         case 22:
            return getQuadsCompact4(4, 4, 1, 1, connectedProperties.tileIcons, value2, bakedQuad, renderEnv);
         case 23:
            return getQuadsCompact4(4, 1, 4, 1, connectedProperties.tileIcons, value2, bakedQuad, renderEnv);
         case 24:
            return getQuadsCompact(2, connectedProperties.tileIcons, bakedQuad, renderEnv);
         case 25:
            return getQuadsCompactH(2, 1, connectedProperties.tileIcons, value2, bakedQuad, renderEnv);
         case 26:
            return getQuadsCompact(1, connectedProperties.tileIcons, bakedQuad, renderEnv);
         case 27:
            return getQuadsCompactH(1, 2, connectedProperties.tileIcons, value2, bakedQuad, renderEnv);
         case 28:
            return getQuadsCompact4(2, 4, 2, 1, connectedProperties.tileIcons, value2, bakedQuad, renderEnv);
         case 29:
            return getQuadsCompact4(3, 3, 1, 4, connectedProperties.tileIcons, value2, bakedQuad, renderEnv);
         case 30:
            return getQuadsCompact4(2, 1, 2, 4, connectedProperties.tileIcons, value2, bakedQuad, renderEnv);
         case 31:
            return getQuadsCompact4(3, 3, 4, 1, connectedProperties.tileIcons, value2, bakedQuad, renderEnv);
         case 32:
            return getQuadsCompact4(1, 1, 1, 4, connectedProperties.tileIcons, value2, bakedQuad, renderEnv);
         case 33:
            return getQuadsCompact4(1, 1, 4, 1, connectedProperties.tileIcons, value2, bakedQuad, renderEnv);
         case 34:
            return getQuadsCompact4(4, 1, 1, 4, connectedProperties.tileIcons, value2, bakedQuad, renderEnv);
         case 35:
            return getQuadsCompact4(1, 4, 4, 1, connectedProperties.tileIcons, value2, bakedQuad, renderEnv);
         case 36:
            return getQuadsCompactV(2, 0, connectedProperties.tileIcons, value2, bakedQuad, renderEnv);
         case 37:
            return getQuadsCompact4(2, 1, 0, 3, connectedProperties.tileIcons, value2, bakedQuad, renderEnv);
         case 38:
            return getQuadsCompactV(1, 3, connectedProperties.tileIcons, value2, bakedQuad, renderEnv);
         case 39:
            return getQuadsCompact4(1, 2, 3, 0, connectedProperties.tileIcons, value2, bakedQuad, renderEnv);
         case 40:
            return getQuadsCompact4(4, 1, 3, 3, connectedProperties.tileIcons, value2, bakedQuad, renderEnv);
         case 41:
            return getQuadsCompact4(1, 2, 4, 2, connectedProperties.tileIcons, value2, bakedQuad, renderEnv);
         case 42:
            return getQuadsCompact4(1, 4, 3, 3, connectedProperties.tileIcons, value2, bakedQuad, renderEnv);
         case 43:
            return getQuadsCompact4(4, 2, 1, 2, connectedProperties.tileIcons, value2, bakedQuad, renderEnv);
         case 44:
            return getQuadsCompact4(1, 4, 1, 1, connectedProperties.tileIcons, value2, bakedQuad, renderEnv);
         case 45:
            return getQuadsCompact4(4, 1, 1, 1, connectedProperties.tileIcons, value2, bakedQuad, renderEnv);
         case 46:
            return getQuadsCompact(4, connectedProperties.tileIcons, bakedQuad, renderEnv);
         default:
            return getQuadsCompact(0, connectedProperties.tileIcons, bakedQuad, renderEnv);
      }
   }

   private static BakedQuad[] getQuadsCompactH(int value, int value2, TextureAtlasSprite[] textureAtlasSpriteArray, int value3, BakedQuad bakedQuad, RenderEnv renderEnv) {
      return getQuadsCompact(ConnectedTexturesCompact.Dir.LEFT, value, ConnectedTexturesCompact.Dir.RIGHT, value2, textureAtlasSpriteArray, value3, bakedQuad, renderEnv);
   }

   private static BakedQuad[] getQuadsCompactV(int value, int value2, TextureAtlasSprite[] textureAtlasSpriteArray, int value3, BakedQuad bakedQuad, RenderEnv renderEnv) {
      return getQuadsCompact(ConnectedTexturesCompact.Dir.UP, value, ConnectedTexturesCompact.Dir.DOWN, value2, textureAtlasSpriteArray, value3, bakedQuad, renderEnv);
   }

   private static BakedQuad[] getQuadsCompact4(int value, int value2, int value3, int value4, TextureAtlasSprite[] textureAtlasSpriteArray, int value5, BakedQuad bakedQuad, RenderEnv renderEnv) {
      return value == value2
         ? (
            value3 == value4
               ? getQuadsCompact(ConnectedTexturesCompact.Dir.UP, value, ConnectedTexturesCompact.Dir.DOWN, value3, textureAtlasSpriteArray, value5, bakedQuad, renderEnv)
               : getQuadsCompact(ConnectedTexturesCompact.Dir.UP, value, ConnectedTexturesCompact.Dir.DOWN_LEFT, value3, ConnectedTexturesCompact.Dir.DOWN_RIGHT, value4, textureAtlasSpriteArray, value5, bakedQuad, renderEnv)
         )
         : (
            value3 == value4
               ? getQuadsCompact(ConnectedTexturesCompact.Dir.UP_LEFT, value, ConnectedTexturesCompact.Dir.UP_RIGHT, value2, ConnectedTexturesCompact.Dir.DOWN, value3, textureAtlasSpriteArray, value5, bakedQuad, renderEnv)
               : (
                  value == value3
                     ? (
                        value2 == value4
                           ? getQuadsCompact(ConnectedTexturesCompact.Dir.LEFT, value, ConnectedTexturesCompact.Dir.RIGHT, value2, textureAtlasSpriteArray, value5, bakedQuad, renderEnv)
                           : getQuadsCompact(ConnectedTexturesCompact.Dir.LEFT, value, ConnectedTexturesCompact.Dir.UP_RIGHT, value2, ConnectedTexturesCompact.Dir.DOWN_RIGHT, value4, textureAtlasSpriteArray, value5, bakedQuad, renderEnv)
                     )
                     : (
                        value2 == value4
                           ? getQuadsCompact(ConnectedTexturesCompact.Dir.UP_LEFT, value, ConnectedTexturesCompact.Dir.DOWN_LEFT, value3, ConnectedTexturesCompact.Dir.RIGHT, value2, textureAtlasSpriteArray, value5, bakedQuad, renderEnv)
                           : getQuadsCompact(ConnectedTexturesCompact.Dir.UP_LEFT, value, ConnectedTexturesCompact.Dir.UP_RIGHT, value2, ConnectedTexturesCompact.Dir.DOWN_LEFT, value3, ConnectedTexturesCompact.Dir.DOWN_RIGHT, value4, textureAtlasSpriteArray, value5, bakedQuad, renderEnv)
                     )
               )
         );
   }

   private static BakedQuad[] getQuadsCompact(int value, TextureAtlasSprite[] textureAtlasSpriteArray, BakedQuad bakedQuad, RenderEnv renderEnv) {
      TextureAtlasSprite textureAtlasSprite = textureAtlasSpriteArray[value];
      return ConnectedTextures.getQuads(textureAtlasSprite, bakedQuad, renderEnv);
   }

   private static BakedQuad[] getQuadsCompact(ConnectedTexturesCompact.Dir dir, int value, ConnectedTexturesCompact.Dir dir2, int value2, TextureAtlasSprite[] textureAtlasSpriteArray, int value3, BakedQuad bakedQuad, RenderEnv renderEnv) {
      BakedQuad bakedQuad2 = getQuadCompact(textureAtlasSpriteArray[value], dir, value3, bakedQuad, renderEnv);
      BakedQuad bakedQuad3 = getQuadCompact(textureAtlasSpriteArray[value2], dir2, value3, bakedQuad, renderEnv);
      return renderEnv.getArrayQuadsCtm(bakedQuad2, bakedQuad3);
   }

   private static BakedQuad[] getQuadsCompact(ConnectedTexturesCompact.Dir dir, int value, ConnectedTexturesCompact.Dir dir2, int value2, ConnectedTexturesCompact.Dir dir3, int value3, TextureAtlasSprite[] textureAtlasSpriteArray, int value4, BakedQuad bakedQuad, RenderEnv renderEnv) {
      BakedQuad bakedQuad2 = getQuadCompact(textureAtlasSpriteArray[value], dir, value4, bakedQuad, renderEnv);
      BakedQuad bakedQuad3 = getQuadCompact(textureAtlasSpriteArray[value2], dir2, value4, bakedQuad, renderEnv);
      BakedQuad bakedQuad4 = getQuadCompact(textureAtlasSpriteArray[value3], dir3, value4, bakedQuad, renderEnv);
      return renderEnv.getArrayQuadsCtm(bakedQuad2, bakedQuad3, bakedQuad4);
   }

   private static BakedQuad[] getQuadsCompact(
      ConnectedTexturesCompact.Dir dir, int value, ConnectedTexturesCompact.Dir dir2, int value2, ConnectedTexturesCompact.Dir dir3, int value3, ConnectedTexturesCompact.Dir dir4, int value4, TextureAtlasSprite[] textureAtlasSpriteArray, int value5, BakedQuad bakedQuad, RenderEnv renderEnv
   ) {
      BakedQuad bakedQuad2 = getQuadCompact(textureAtlasSpriteArray[value], dir, value5, bakedQuad, renderEnv);
      BakedQuad bakedQuad3 = getQuadCompact(textureAtlasSpriteArray[value2], dir2, value5, bakedQuad, renderEnv);
      BakedQuad bakedQuad4 = getQuadCompact(textureAtlasSpriteArray[value3], dir3, value5, bakedQuad, renderEnv);
      BakedQuad bakedQuad5 = getQuadCompact(textureAtlasSpriteArray[value4], dir4, value5, bakedQuad, renderEnv);
      return renderEnv.getArrayQuadsCtm(bakedQuad2, bakedQuad3, bakedQuad4, bakedQuad5);
   }

   private static BakedQuad getQuadCompact(TextureAtlasSprite textureAtlasSprite, ConnectedTexturesCompact.Dir dir, int value, BakedQuad bakedQuad, RenderEnv renderEnv) {
      switch (dir) {
         case UP:
            return getQuadCompact(textureAtlasSprite, dir, 0, 0, 16, 8, value, bakedQuad, renderEnv);
         case UP_RIGHT:
            return getQuadCompact(textureAtlasSprite, dir, 8, 0, 16, 8, value, bakedQuad, renderEnv);
         case RIGHT:
            return getQuadCompact(textureAtlasSprite, dir, 8, 0, 16, 16, value, bakedQuad, renderEnv);
         case DOWN_RIGHT:
            return getQuadCompact(textureAtlasSprite, dir, 8, 8, 16, 16, value, bakedQuad, renderEnv);
         case DOWN:
            return getQuadCompact(textureAtlasSprite, dir, 0, 8, 16, 16, value, bakedQuad, renderEnv);
         case DOWN_LEFT:
            return getQuadCompact(textureAtlasSprite, dir, 0, 8, 8, 16, value, bakedQuad, renderEnv);
         case LEFT:
            return getQuadCompact(textureAtlasSprite, dir, 0, 0, 8, 16, value, bakedQuad, renderEnv);
         case UP_LEFT:
            return getQuadCompact(textureAtlasSprite, dir, 0, 0, 8, 8, value, bakedQuad, renderEnv);
         default:
            return bakedQuad;
      }
   }

   private static BakedQuad getQuadCompact(TextureAtlasSprite textureAtlasSprite, ConnectedTexturesCompact.Dir dir, int value, int value2, int value3, int value4, int value5, BakedQuad bakedQuad, RenderEnv renderEnv) {
      Map[][] mapArray = ConnectedTextures.getSpriteQuadCompactMaps();
      if (mapArray == null) {
         return bakedQuad;
      }

      int value6 = textureAtlasSprite.Wl();
      if (value6 >= 0 && value6 < mapArray.length) {
         Map[] mapArray2 = mapArray[value6];
         if (mapArray2 == null) {
            mapArray2 = new Map[ConnectedTexturesCompact.Dir.VALUES.length];
            mapArray[value6] = mapArray2;
         }

         Map map = mapArray2[dir.ordinal()];
         if (map == null) {
            map = new IdentityHashMap(1);
            mapArray2[dir.ordinal()] = map;
         }

         BakedQuad bakedQuad2 = (BakedQuad)map.get(bakedQuad);
         if (bakedQuad2 == null) {
            bakedQuad2 = makeSpriteQuadCompact(bakedQuad, textureAtlasSprite, value5, value, value2, value3, value4);
            map.put(bakedQuad, bakedQuad2);
         }

         return bakedQuad2;
      } else {
         return bakedQuad;
      }
   }

   private static BakedQuad makeSpriteQuadCompact(BakedQuad bakedQuad, TextureAtlasSprite textureAtlasSprite, int value, int value2, int value3, int value4, int value5) {
      int[] valueArray = (int[])bakedQuad.getVertexData().clone();
      TextureAtlasSprite textureAtlasSprite2 = bakedQuad.TP();

      for (int value6 = 0; value6 < 4; value6++) {
         fixVertexCompact(valueArray, value6, textureAtlasSprite2, textureAtlasSprite, value, value2, value3, value4, value5);
      }

      return new BakedQuad(valueArray, bakedQuad.getTintIndex(), bakedQuad.getFace(), textureAtlasSprite);
   }

   private static void fixVertexCompact(int[] valueArray, int value, TextureAtlasSprite textureAtlasSprite, TextureAtlasSprite textureAtlasSprite2, int value2, int value3, int value4, int value5, int value6) {
      int value7 = valueArray.length / 4;
      int value8 = value7 * value;
      float floatValue = Float.intBitsToFloat(valueArray[value8 + 4]);
      float floatValue2 = Float.intBitsToFloat(valueArray[value8 + 4 + 1]);
      double doubleValue = textureAtlasSprite.dK(floatValue);
      double doubleValue2 = textureAtlasSprite.dL(floatValue2);
      float floatValue3 = Float.intBitsToFloat(valueArray[value8]);
      float floatValue4 = Float.intBitsToFloat(valueArray[value8 + 1]);
      float floatValue5 = Float.intBitsToFloat(valueArray[value8 + 2]);
      float floatValue6;
      float floatValue7;
      switch (value2) {
         case 0:
            floatValue6 = floatValue3;
            floatValue7 = 1.0F - floatValue5;
            break;
         case 1:
            floatValue6 = floatValue3;
            floatValue7 = floatValue5;
            break;
         case 2:
            floatValue6 = 1.0F - floatValue3;
            floatValue7 = 1.0F - floatValue4;
            break;
         case 3:
            floatValue6 = floatValue3;
            floatValue7 = 1.0F - floatValue4;
            break;
         case 4:
            floatValue6 = floatValue5;
            floatValue7 = 1.0F - floatValue4;
            break;
         case 5:
            floatValue6 = 1.0F - floatValue5;
            floatValue7 = 1.0F - floatValue4;
            break;
         default:
            return;
      }

      float floatValue8 = 15.968F;
      float floatValue9 = 15.968F;
      if (doubleValue < value3) {
         floatValue6 = (float)(floatValue6 + (value3 - doubleValue) / floatValue8);
         doubleValue = value3;
      }

      if (doubleValue > value5) {
         floatValue6 = (float)(floatValue6 - (doubleValue - value5) / floatValue8);
         doubleValue = value5;
      }

      if (doubleValue2 < value4) {
         floatValue7 = (float)(floatValue7 + (value4 - doubleValue2) / floatValue9);
         doubleValue2 = value4;
      }

      if (doubleValue2 > value6) {
         floatValue7 = (float)(floatValue7 - (doubleValue2 - value6) / floatValue9);
         doubleValue2 = value6;
      }

      switch (value2) {
         case 0:
            floatValue3 = floatValue6;
            floatValue5 = 1.0F - floatValue7;
            break;
         case 1:
            floatValue3 = floatValue6;
            floatValue5 = floatValue7;
            break;
         case 2:
            floatValue3 = 1.0F - floatValue6;
            floatValue4 = 1.0F - floatValue7;
            break;
         case 3:
            floatValue3 = floatValue6;
            floatValue4 = 1.0F - floatValue7;
            break;
         case 4:
            floatValue5 = floatValue6;
            floatValue4 = 1.0F - floatValue7;
            break;
         case 5:
            floatValue5 = 1.0F - floatValue6;
            floatValue4 = 1.0F - floatValue7;
            break;
         default:
            return;
      }

      valueArray[value8 + 4] = Float.floatToRawIntBits(textureAtlasSprite2.getInterpolatedU(doubleValue));
      valueArray[value8 + 4 + 1] = Float.floatToRawIntBits(textureAtlasSprite2.getInterpolatedV(doubleValue2));
      valueArray[value8] = Float.floatToRawIntBits(floatValue3);
      valueArray[value8 + 1] = Float.floatToRawIntBits(floatValue4);
      valueArray[value8 + 2] = Float.floatToRawIntBits(floatValue5);
   }

   private enum Dir {
      UP,
      UP_RIGHT,
      RIGHT,
      DOWN_RIGHT,
      DOWN,
      DOWN_LEFT,
      LEFT,
      UP_LEFT;

      public static final ConnectedTexturesCompact.Dir[] VALUES = values();
   }
}
