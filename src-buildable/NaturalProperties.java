import java.util.IdentityHashMap;
import java.util.Map;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MathHelper;

public class NaturalProperties {
   public int rotation = 1;
   public boolean flip = false;
   private final Map[] quadMaps = new Map[8];

   public NaturalProperties(String text) {
      if (text.equals("4")) {
         this.rotation = 4;
      } else if (text.equals("2")) {
         this.rotation = 2;
      } else if (text.equals("F")) {
         this.flip = true;
      } else if (text.equals("4F")) {
         this.rotation = 4;
         this.flip = true;
      } else if (text.equals("2F")) {
         this.rotation = 2;
         this.flip = true;
      } else {
         OptiFineConfig.warn("NaturalTextures: Unknown type: " + text);
      }
   }

   public boolean isValid() {
      return this.rotation == 2 || this.rotation == 4 || this.flip;
   }

   public synchronized BakedQuad getQuad(BakedQuad bakedQuad, int value, boolean flag) {
      int value2 = value;
      if (flag) {
         value2 = value | 4;
      }

      if (value2 > 0 && value2 < this.quadMaps.length) {
         Map map = this.quadMaps[value2];
         if (map == null) {
            map = new IdentityHashMap(1);
            this.quadMaps[value2] = map;
         }

         BakedQuad bakedQuad2 = (BakedQuad)map.get(bakedQuad);
         if (bakedQuad2 == null) {
            bakedQuad2 = this.makeQuad(bakedQuad, value, flag);
            map.put(bakedQuad, bakedQuad2);
         }

         return bakedQuad2;
      } else {
         return bakedQuad;
      }
   }

   private BakedQuad makeQuad(BakedQuad bakedQuad, int value, boolean flag) {
      int[] valueArray = bakedQuad.getVertexData();
      int value2 = bakedQuad.getTintIndex();
      EnumFacing facing = bakedQuad.getFace();
      TextureAtlasSprite textureAtlasSprite = bakedQuad.TP();
      if (!this.isFullSprite(bakedQuad)) {
         value = 0;
      }

      valueArray = this.transformVertexData(valueArray, value, flag);
      return new BakedQuad(valueArray, value2, facing, textureAtlasSprite);
   }

   private int[] transformVertexData(int[] valueArray, int value, boolean flag) {
      int[] valueArray2 = (int[])valueArray.clone();
      int value2 = 4 - value;
      if (flag) {
         value2 += 3;
      }

      value2 %= 4;
      int value3 = valueArray2.length / 4;

      for (int value4 = 0; value4 < 4; value4++) {
         int value5 = value4 * value3;
         int value6 = value2 * value3;
         valueArray2[value6 + 4] = valueArray[value5 + 4];
         valueArray2[value6 + 4 + 1] = valueArray[value5 + 4 + 1];
         if (flag) {
            if (--value2 < 0) {
               value2 = 3;
            }
         } else if (++value2 > 3) {
            value2 = 0;
         }
      }

      return valueArray2;
   }

   private boolean isFullSprite(BakedQuad bakedQuad) {
      TextureAtlasSprite textureAtlasSprite = bakedQuad.TP();
      float floatValue = textureAtlasSprite.getMinU();
      float floatValue2 = textureAtlasSprite.getMaxU();
      float floatValue3 = floatValue2 - floatValue;
      float floatValue4 = floatValue3 / 256.0F;
      float floatValue5 = textureAtlasSprite.getMinV();
      float floatValue6 = textureAtlasSprite.getMaxV();
      float floatValue7 = floatValue6 - floatValue5;
      float floatValue8 = floatValue7 / 256.0F;
      int[] valueArray = bakedQuad.getVertexData();
      int value = valueArray.length / 4;

      for (int value2 = 0; value2 < 4; value2++) {
         int value3 = value2 * value;
         float floatValue9 = Float.intBitsToFloat(valueArray[value3 + 4]);
         float floatValue10 = Float.intBitsToFloat(valueArray[value3 + 4 + 1]);
         if (!this.equalsDelta(floatValue9, floatValue, floatValue4) && !this.equalsDelta(floatValue9, floatValue2, floatValue4)) {
            return false;
         }

         if (!this.equalsDelta(floatValue10, floatValue5, floatValue8) && !this.equalsDelta(floatValue10, floatValue6, floatValue8)) {
            return false;
         }
      }

      return true;
   }

   private boolean equalsDelta(float floatValue, float floatValue2, float floatValue3) {
      float floatValue4 = MathHelper.abs(floatValue - floatValue2);
      return floatValue4 < floatValue3;
   }
}
