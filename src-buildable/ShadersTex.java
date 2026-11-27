import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.imageio.ImageIO;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.client.renderer.texture.ITextureObject;
import net.minecraft.client.renderer.texture.LayeredTexture;
import net.minecraft.client.renderer.texture.Stitcher;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.texture.TextureUtil;
import net.minecraft.client.resources.IResource;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;

public class ShadersTex {
   public static final int boy = 1048576;
   public static ByteBuffer byteBuffer = BufferUtils.createByteBuffer(4194304);
   public static IntBuffer boz = byteBuffer.asIntBuffer();
   public static int[] intArray = new int[1048576];
   public static final int defBaseTexColor = 0;
   public static final int defNormTexColor = -8421377;
   public static final int defSpecTexColor = 0;
   public static Map<Integer, MultiTexID> multiTexMap = new HashMap<>();

   public static IntBuffer getIntBuffer(int value) {
      if (boz.capacity() < value) {
         int value2 = roundUpPOT(value);
         byteBuffer = BufferUtils.createByteBuffer(value2 * 4);
         boz = byteBuffer.asIntBuffer();
      }

      return boz;
   }

   public static int[] getIntArray(int value) {
      if (intArray == null) {
         intArray = new int[1048576];
      }

      if (intArray.length < value) {
         intArray = new int[roundUpPOT(value)];
      }

      return intArray;
   }

   public static int roundUpPOT(int value) {
      int value2 = value - 1;
      value2 |= value2 >> 1;
      value2 |= value2 >> 2;
      value2 |= value2 >> 4;
      value2 |= value2 >> 8;
      value2 |= value2 >> 16;
      return value2 + 1;
   }

   public static int log2(int value) {
      int value2 = 0;
      if ((value & -65536) != 0) {
         value2 += 16;
         value >>= 16;
      }

      if ((value & 0xFF00) != 0) {
         value2 += 8;
         value >>= 8;
      }

      if ((value & 240) != 0) {
         value2 += 4;
         value >>= 4;
      }

      if ((value & 6) != 0) {
         value2 += 2;
         value >>= 2;
      }

      if ((value & 2) != 0) {
         value2++;
      }

      return value2;
   }

   public static IntBuffer fillIntBuffer(int value, int value2) {
      int[] valueArray = getIntArray(value);
      IntBuffer intBuffer = getIntBuffer(value);
      Arrays.fill(intArray, 0, value, value2);
      boz.put(intArray, 0, value);
      return boz;
   }

   public static int[] createAIntImage(int value) {
      int[] valueArray = new int[value * 3];
      Arrays.fill(valueArray, 0, value, 0);
      Arrays.fill(valueArray, value, value * 2, -8421377);
      Arrays.fill(valueArray, value * 2, value * 3, 0);
      return valueArray;
   }

   public static int[] createAIntImage(int value, int value2) {
      int[] valueArray = new int[value * 3];
      Arrays.fill(valueArray, 0, value, value2);
      Arrays.fill(valueArray, value, value * 2, -8421377);
      Arrays.fill(valueArray, value * 2, value * 3, 0);
      return valueArray;
   }

   public static MultiTexID getMultiTexID(AbstractTexture abstractTexture) {
      MultiTexID multiTexID = abstractTexture.multiTex;
      if (multiTexID == null) {
         int value = abstractTexture.getGlTextureId();
         multiTexID = multiTexMap.get(value);
         if (multiTexID == null) {
            multiTexID = new MultiTexID(value, GL11.glGenTextures(), GL11.glGenTextures());
            multiTexMap.put(value, multiTexID);
         }

         abstractTexture.multiTex = multiTexID;
      }

      return multiTexID;
   }

   public static void deleteTextures(AbstractTexture abstractTexture, int value) {
      MultiTexID multiTexID = abstractTexture.multiTex;
      if (multiTexID != null) {
         abstractTexture.multiTex = null;
         multiTexMap.remove(multiTexID.base);
         GlStateManager.deleteTexture(multiTexID.norm);
         GlStateManager.deleteTexture(multiTexID.spec);
         if (multiTexID.base != value) {
            SMCLog.warning("Error : MultiTexID.base mismatch: " + multiTexID.base + ", texid: " + value);
            GlStateManager.deleteTexture(multiTexID.base);
         }
      }
   }

   public static void bindNSTextures(int value, int value2) {
      if (Shaders.bhi && GlStateManager.Sc() == 33984) {
         GlStateManager.setActiveTexture(33986);
         GlStateManager.bindTexture(value);
         GlStateManager.setActiveTexture(33987);
         GlStateManager.bindTexture(value2);
         GlStateManager.setActiveTexture(33984);
      }
   }

   public static void bindNSTextures(MultiTexID multiTexID) {
      bindNSTextures(multiTexID.norm, multiTexID.spec);
   }

   public static void bindTextures(int value, int value2, int value3) {
      if (Shaders.bhi && GlStateManager.Sc() == 33984) {
         GlStateManager.setActiveTexture(33986);
         GlStateManager.bindTexture(value2);
         GlStateManager.setActiveTexture(33987);
         GlStateManager.bindTexture(value3);
         GlStateManager.setActiveTexture(33984);
      }

      GlStateManager.bindTexture(value);
   }

   public static void bindTextures(MultiTexID multiTexID) {
      if (Shaders.bhi && GlStateManager.Sc() == 33984) {
         if (Shaders.bmm) {
            GlStateManager.setActiveTexture(33986);
            GlStateManager.bindTexture(multiTexID.norm);
         }

         if (Shaders.bmn) {
            GlStateManager.setActiveTexture(33987);
            GlStateManager.bindTexture(multiTexID.spec);
         }

         GlStateManager.setActiveTexture(33984);
      }

      GlStateManager.bindTexture(multiTexID.base);
   }

   public static void bindTextures(ITextureObject iTextureObject) {
      int value = iTextureObject.getGlTextureId();
      bindTextures(iTextureObject.VL());
      if (GlStateManager.Sc() == 33984) {
         int value2 = Shaders.atlasSizeX;
         int value3 = Shaders.atlasSizeY;
         if (iTextureObject instanceof TextureMap) {
            Shaders.atlasSizeX = ((TextureMap)iTextureObject).atlasWidth;
            Shaders.atlasSizeY = ((TextureMap)iTextureObject).atlasHeight;
         } else {
            Shaders.atlasSizeX = 0;
            Shaders.atlasSizeY = 0;
         }

         if (Shaders.atlasSizeX != value2 || Shaders.atlasSizeY != value3) {
            Shaders.bkn.setValue(Shaders.atlasSizeX, Shaders.atlasSizeY);
         }
      }
   }

   public static void bindTextures(int value) {
      MultiTexID multiTexID = multiTexMap.get(value);
      bindTextures(multiTexID);
   }

   public static void initDynamicTexture(int value, int value2, int value3, DynamicTexture dynamicTexture) {
      MultiTexID multiTexID = dynamicTexture.VL();
      int[] valueArray = dynamicTexture.getTextureData();
      int value4 = value2 * value3;
      Arrays.fill(valueArray, value4, value4 * 2, -8421377);
      Arrays.fill(valueArray, value4 * 2, value4 * 3, 0);
      TextureUtil.allocateTexture(multiTexID.base, value2, value3);
      TextureUtil.setTextureBlurMipmap(false, false);
      TextureUtil.setTextureClamped(false);
      TextureUtil.allocateTexture(multiTexID.norm, value2, value3);
      TextureUtil.setTextureBlurMipmap(false, false);
      TextureUtil.setTextureClamped(false);
      TextureUtil.allocateTexture(multiTexID.spec, value2, value3);
      TextureUtil.setTextureBlurMipmap(false, false);
      TextureUtil.setTextureClamped(false);
      GlStateManager.bindTexture(multiTexID.base);
   }

   public static void updateDynamicTexture(int value, int[] valueArray, int value2, int value3, DynamicTexture dynamicTexture) {
      MultiTexID multiTexID = dynamicTexture.VL();
      GlStateManager.bindTexture(multiTexID.base);
      updateDynTexSubImage1(valueArray, value2, value3, 0, 0, 0);
      GlStateManager.bindTexture(multiTexID.norm);
      updateDynTexSubImage1(valueArray, value2, value3, 0, 0, 1);
      GlStateManager.bindTexture(multiTexID.spec);
      updateDynTexSubImage1(valueArray, value2, value3, 0, 0, 2);
      GlStateManager.bindTexture(multiTexID.base);
   }

   public static void updateDynTexSubImage1(int[] valueArray, int value, int value2, int value3, int value4, int value5) {
      int value6 = value * value2;
      IntBuffer intBuffer = getIntBuffer(value6);
      intBuffer.clear();
      int value7 = value5 * value6;
      if (valueArray.length >= value7 + value6) {
         intBuffer.put(valueArray, value7, value6).position(0).limit(value6);
         GL11.glTexSubImage2D(3553, 0, value3, value4, value, value2, 32993, 33639, intBuffer);
         intBuffer.clear();
      }
   }

   public static ITextureObject createDefaultTexture() {
      DynamicTexture dynamicTexture = new DynamicTexture(1, 1);
      dynamicTexture.getTextureData()[0] = -1;
      dynamicTexture.updateDynamicTexture();
      return dynamicTexture;
   }

   public static void allocateTextureMap(int value, int value2, int value3, int value4, Stitcher stitcher, TextureMap textureMap) {
      SMCLog.is("allocateTextureMap " + value2 + " " + value3 + " " + value4 + " ");
      textureMap.atlasWidth = value3;
      textureMap.atlasHeight = value4;
      MultiTexID multiTexID = getMultiTexID(textureMap);
      TextureUtil.allocateTextureImpl(multiTexID.base, value2, value3, value4);
      if (Shaders.bmm) {
         TextureUtil.allocateTextureImpl(multiTexID.norm, value2, value3, value4);
      }

      if (Shaders.bmn) {
         TextureUtil.allocateTextureImpl(multiTexID.spec, value2, value3, value4);
      }

      GlStateManager.bindTexture(value);
   }

   public static void uploadTexSubForLoadAtlas(TextureMap textureMap, String text, int[][] valueArray, int value, int value2, int value3, int value4, boolean flag, boolean flag2) {
      MultiTexID multiTexID = textureMap.multiTex;
      TextureUtil.uploadTextureMipmap(valueArray, value, value2, value3, value4, flag, flag2);
      boolean flag3 = false;
      if (Shaders.bmm) {
         int[][] valueArray2 = readImageAndMipmaps(textureMap, text + "_n", value, value2, valueArray.length, flag3, -8421377);
         GlStateManager.bindTexture(multiTexID.norm);
         TextureUtil.uploadTextureMipmap(valueArray2, value, value2, value3, value4, flag, flag2);
      }

      if (Shaders.bmn) {
         int[][] valueArray3 = readImageAndMipmaps(textureMap, text + "_s", value, value2, valueArray.length, flag3, 0);
         GlStateManager.bindTexture(multiTexID.spec);
         TextureUtil.uploadTextureMipmap(valueArray3, value, value2, value3, value4, flag, flag2);
      }

      GlStateManager.bindTexture(multiTexID.base);
   }

   public static int[][] readImageAndMipmaps(TextureMap textureMap, String text, int value, int value2, int value3, boolean flag, int value4) {
      MultiTexID multiTexID = textureMap.multiTex;
      int[][] valueArray = new int[value3][];
      int[] valueArray2;
      valueArray[0] = valueArray2 = new int[value * value2];
      boolean flag2 = false;
      BufferedImage bufferedImage = readImage(textureMap.n(new ResourceLocation(text)));
      if (bufferedImage != null) {
         int value5 = bufferedImage.getWidth();
         int value6 = bufferedImage.getHeight();
         if (value5 + (flag ? 16 : 0) == value) {
            flag2 = true;
            bufferedImage.getRGB(0, 0, value5, value5, valueArray2, 0, value5);
         }
      }

      if (!flag2) {
         Arrays.fill(valueArray2, value4);
      }

      GlStateManager.bindTexture(multiTexID.spec);
      return genMipmapsSimple(valueArray.length - 1, value, valueArray);
   }

   public static BufferedImage readImage(ResourceLocation location) {
      try {
         if (!OptiFineConfig.hasResource(location)) {
            return null;
         }

         InputStream inputStream = OptiFineConfig.getResourceStream(location);
         if (inputStream == null) {
            return null;
         }

         BufferedImage bufferedImage = ImageIO.read(inputStream);
         inputStream.close();
         return bufferedImage;
      } catch (IOException iOException) {
         return null;
      }
   }

   public static int[][] genMipmapsSimple(int value, int value2, int[][] valueArray) {
      for (int value3 = 1; value3 <= value; value3++) {
         if (valueArray[value3] == null) {
            int value4 = value2 >> value3;
            int value5 = value4 * 2;
            int[] valueArray2 = valueArray[value3 - 1];
            int[] valueArray3 = valueArray[value3] = new int[value4 * value4];

            for (int value6 = 0; value6 < value4; value6++) {
               for (int value7 = 0; value7 < value4; value7++) {
                  int value8 = value6 * 2 * value5 + value7 * 2;
                  valueArray3[value6 * value4 + value7] = blend4Simple(valueArray2[value8], valueArray2[value8 + 1], valueArray2[value8 + value5], valueArray2[value8 + value5 + 1]);
               }
            }
         }
      }

      return valueArray;
   }

   public static void uploadTexSub1(int[][] valueArray, int value, int value2, int value3, int value4, int value5) {
      int value6 = value * value2;
      IntBuffer intBuffer = getIntBuffer(value6);
      int value7 = valueArray.length;
      int value8 = 0;
      int value9 = value;
      int value10 = value2;
      int value11 = value3;
      int value12 = value4;

      while (value9 > 0 && value10 > 0 && value8 < value7) {
         int value13 = value9 * value10;
         int[] valueArray2 = valueArray[value8];
         intBuffer.clear();
         if (valueArray2.length >= value13 * (value5 + 1)) {
            intBuffer.put(valueArray2, value13 * value5, value13).position(0).limit(value13);
            GL11.glTexSubImage2D(3553, value8, value11, value12, value9, value10, 32993, 33639, intBuffer);
         }

         value9 >>= 1;
         value10 >>= 1;
         value11 >>= 1;
         value12 >>= 1;
         value8++;
      }

      intBuffer.clear();
   }

   public static int blend4Alpha(int value, int value2, int value3, int value4) {
      int value5 = value >>> 24 & 0xFF;
      int value6 = value2 >>> 24 & 0xFF;
      int value7 = value3 >>> 24 & 0xFF;
      int value8 = value4 >>> 24 & 0xFF;
      int value9 = value5 + value6 + value7 + value8;
      int value10 = (value9 + 2) / 4;
      int value11;
      if (value9 != 0) {
         value11 = value9;
      } else {
         value11 = 4;
         value5 = 1;
         value6 = 1;
         value7 = 1;
         value8 = 1;
      }

      int value12 = (value11 + 1) / 2;
      return value10 << 24
         | ((value >>> 16 & 0xFF) * value5 + (value2 >>> 16 & 0xFF) * value6 + (value3 >>> 16 & 0xFF) * value7 + (value4 >>> 16 & 0xFF) * value8 + value12) / value11 << 16
         | ((value >>> 8 & 0xFF) * value5 + (value2 >>> 8 & 0xFF) * value6 + (value3 >>> 8 & 0xFF) * value7 + (value4 >>> 8 & 0xFF) * value8 + value12) / value11 << 8
         | ((value & 0xFF) * value5 + (value2 & 0xFF) * value6 + (value3 & 0xFF) * value7 + (value4 & 0xFF) * value8 + value12) / value11;
   }

   public static int blend4Simple(int value, int value2, int value3, int value4) {
      return ((value >>> 24 & 0xFF) + (value2 >>> 24 & 0xFF) + (value3 >>> 24 & 0xFF) + (value4 >>> 24 & 0xFF) + 2) / 4 << 24
         | ((value >>> 16 & 0xFF) + (value2 >>> 16 & 0xFF) + (value3 >>> 16 & 0xFF) + (value4 >>> 16 & 0xFF) + 2) / 4 << 16
         | ((value >>> 8 & 0xFF) + (value2 >>> 8 & 0xFF) + (value3 >>> 8 & 0xFF) + (value4 >>> 8 & 0xFF) + 2) / 4 << 8
         | ((value & 0xFF) + (value2 & 0xFF) + (value3 & 0xFF) + (value4 & 0xFF) + 2) / 4;
   }

   public static void genMipmapAlpha(int[] valueArray, int value, int value2, int value3) {
      Math.min(value2, value3);
      int value4 = value;
      int value5 = value2;
      int value6 = value3;
      int value7 = 0;
      int value8 = 0;
      int value9 = 0;
      int value10 = 0;

      while (value5 > 1 && value6 > 1) {
         value7 = value4 + value5 * value6;
         value8 = value5 / 2;
         value9 = value6 / 2;

         for (int value11 = 0; value11 < value9; value11++) {
            int value12 = value7 + value11 * value8;
            int value13 = value4 + value11 * 2 * value5;

            for (int value14 = 0; value14 < value8; value14++) {
               valueArray[value12 + value14] = blend4Alpha(valueArray[value13 + value14 * 2], valueArray[value13 + value14 * 2 + 1], valueArray[value13 + value5 + value14 * 2], valueArray[value13 + value5 + value14 * 2 + 1]);
            }
         }

         value10++;
         value5 = value8;
         value6 = value9;
         value4 = value7;
      }

      while (value10 > 0) {
         value5 = value2 >> --value10;
         value6 = value3 >> value10;
         value4 = value7 - value5 * value6;
         int value15 = value4;

         for (int value16 = 0; value16 < value6; value16++) {
            for (int value17 = 0; value17 < value5; value17++) {
               if (valueArray[value15] == 0) {
                  valueArray[value15] = valueArray[value7 + value16 / 2 * value8 + value17 / 2] & 16777215;
               }

               value15++;
            }
         }

         value7 = value4;
         value8 = value5;
      }
   }

   public static void genMipmapSimple(int[] valueArray, int value, int value2, int value3) {
      Math.min(value2, value3);
      int value4 = value;
      int value5 = value2;
      int value6 = value3;
      int value7 = 0;
      int value8 = 0;
      int value9 = 0;
      int value10 = 0;

      while (value5 > 1 && value6 > 1) {
         value7 = value4 + value5 * value6;
         value8 = value5 / 2;
         value9 = value6 / 2;

         for (int value11 = 0; value11 < value9; value11++) {
            int value12 = value7 + value11 * value8;
            int value13 = value4 + value11 * 2 * value5;

            for (int value14 = 0; value14 < value8; value14++) {
               valueArray[value12 + value14] = blend4Simple(valueArray[value13 + value14 * 2], valueArray[value13 + value14 * 2 + 1], valueArray[value13 + value5 + value14 * 2], valueArray[value13 + value5 + value14 * 2 + 1]);
            }
         }

         value10++;
         value5 = value8;
         value6 = value9;
         value4 = value7;
      }

      while (value10 > 0) {
         value5 = value2 >> --value10;
         value6 = value3 >> value10;
         value4 = value7 - value5 * value6;
         int value15 = value4;

         for (int value16 = 0; value16 < value6; value16++) {
            for (int value17 = 0; value17 < value5; value17++) {
               if (valueArray[value15] == 0) {
                  valueArray[value15] = valueArray[value7 + value16 / 2 * value8 + value17 / 2] & 16777215;
               }

               value15++;
            }
         }

         value7 = value4;
         value8 = value5;
      }
   }

   public static boolean isSemiTransparent(int[] valueArray, int value, int value2) {
      int value3 = value * value2;
      if (valueArray[0] >>> 24 == 255 && valueArray[value3 - 1] == 0) {
         return true;
      }

      for (int value4 = 0; value4 < value3; value4++) {
         int value5 = valueArray[value4] >>> 24;
         if (value5 != 0 && value5 != 255) {
            return true;
         }
      }

      return false;
   }

   public static void updateSubTex1(int[] valueArray, int value, int value2, int value3, int value4) {
      int value5 = 0;
      int value6 = value;
      int value7 = value2;
      int value8 = value3;

      for (int value9 = value4; value6 > 0 && value7 > 0; value9 /= 2) {
         GL11.glCopyTexSubImage2D(3553, value5, value8, value9, 0, 0, value6, value7);
         value5++;
         value6 /= 2;
         value7 /= 2;
         value8 /= 2;
      }
   }

   public static void setupTexture(MultiTexID multiTexID, int[] valueArray, int value, int value2, boolean flag, boolean flag2) {
      int value3 = flag ? 9729 : 9728;
      int value4 = flag2 ? 33071 : 10497;
      int value5 = value * value2;
      IntBuffer intBuffer = getIntBuffer(value5);
      intBuffer.clear();
      intBuffer.put(valueArray, 0, value5).position(0).limit(value5);
      GlStateManager.bindTexture(multiTexID.base);
      GL11.glTexImage2D(3553, 0, 6408, value, value2, 0, 32993, 33639, intBuffer);
      GL11.glTexParameteri(3553, 10241, value3);
      GL11.glTexParameteri(3553, 10240, value3);
      GL11.glTexParameteri(3553, 10242, value4);
      GL11.glTexParameteri(3553, 10243, value4);
      intBuffer.put(valueArray, value5, value5).position(0).limit(value5);
      GlStateManager.bindTexture(multiTexID.norm);
      GL11.glTexImage2D(3553, 0, 6408, value, value2, 0, 32993, 33639, intBuffer);
      GL11.glTexParameteri(3553, 10241, value3);
      GL11.glTexParameteri(3553, 10240, value3);
      GL11.glTexParameteri(3553, 10242, value4);
      GL11.glTexParameteri(3553, 10243, value4);
      intBuffer.put(valueArray, value5 * 2, value5).position(0).limit(value5);
      GlStateManager.bindTexture(multiTexID.spec);
      GL11.glTexImage2D(3553, 0, 6408, value, value2, 0, 32993, 33639, intBuffer);
      GL11.glTexParameteri(3553, 10241, value3);
      GL11.glTexParameteri(3553, 10240, value3);
      GL11.glTexParameteri(3553, 10242, value4);
      GL11.glTexParameteri(3553, 10243, value4);
      GlStateManager.bindTexture(multiTexID.base);
   }

   public static void updateSubImage(MultiTexID multiTexID, int[] valueArray, int value, int value2, int value3, int value4, boolean flag, boolean flag2) {
      int value5 = value * value2;
      IntBuffer intBuffer = getIntBuffer(value5);
      intBuffer.clear();
      intBuffer.put(valueArray, 0, value5);
      intBuffer.position(0).limit(value5);
      GlStateManager.bindTexture(multiTexID.base);
      GL11.glTexParameteri(3553, 10241, 9728);
      GL11.glTexParameteri(3553, 10240, 9728);
      GL11.glTexParameteri(3553, 10242, 10497);
      GL11.glTexParameteri(3553, 10243, 10497);
      GL11.glTexSubImage2D(3553, 0, value3, value4, value, value2, 32993, 33639, intBuffer);
      if (valueArray.length == value5 * 3) {
         intBuffer.clear();
         intBuffer.put(valueArray, value5, value5).position(0);
         intBuffer.position(0).limit(value5);
      }

      GlStateManager.bindTexture(multiTexID.norm);
      GL11.glTexParameteri(3553, 10241, 9728);
      GL11.glTexParameteri(3553, 10240, 9728);
      GL11.glTexParameteri(3553, 10242, 10497);
      GL11.glTexParameteri(3553, 10243, 10497);
      GL11.glTexSubImage2D(3553, 0, value3, value4, value, value2, 32993, 33639, intBuffer);
      if (valueArray.length == value5 * 3) {
         intBuffer.clear();
         intBuffer.put(valueArray, value5 * 2, value5);
         intBuffer.position(0).limit(value5);
      }

      GlStateManager.bindTexture(multiTexID.spec);
      GL11.glTexParameteri(3553, 10241, 9728);
      GL11.glTexParameteri(3553, 10240, 9728);
      GL11.glTexParameteri(3553, 10242, 10497);
      GL11.glTexParameteri(3553, 10243, 10497);
      GL11.glTexSubImage2D(3553, 0, value3, value4, value, value2, 32993, 33639, intBuffer);
      GlStateManager.setActiveTexture(33984);
   }

   public static ResourceLocation getNSMapLocation(ResourceLocation location, String text) {
      if (location == null) {
         return null;
      }

      String text2 = location.getResourcePath();
      String[] textArray = text2.split(".png");
      String text3 = textArray[0];
      return new ResourceLocation(location.getResourceDomain(), text3 + "_" + text + ".png");
   }

   public static void loadNSMap(IResourceManager iResourceManager, ResourceLocation location, int value, int value2, int[] valueArray) {
      if (Shaders.bmm) {
         loadNSMap1(iResourceManager, getNSMapLocation(location, "VersionedPacket"), value, value2, valueArray, value * value2, -8421377);
      }

      if (Shaders.bmn) {
         loadNSMap1(iResourceManager, getNSMapLocation(location, "VersionedClientboundPacket"), value, value2, valueArray, value * value2 * 2, 0);
      }
   }

   private static void loadNSMap1(IResourceManager iResourceManager, ResourceLocation location, int value, int value2, int[] valueArray, int value3, int value4) {
      if (!loadNSMapFile(iResourceManager, location, value, value2, valueArray, value3)) {
         Arrays.fill(valueArray, value3, value3 + value * value2, value4);
      }
   }

   private static boolean loadNSMapFile(IResourceManager iResourceManager, ResourceLocation location, int value, int value2, int[] valueArray, int value3) {
      if (location == null) {
         return false;
      }

      try {
         IResource iResource = iResourceManager.getResource(location);
         BufferedImage bufferedImage = ImageIO.read(iResource.getInputStream());
         if (bufferedImage == null) {
            return false;
         } else if (bufferedImage.getWidth() == value && bufferedImage.getHeight() == value2) {
            bufferedImage.getRGB(0, 0, value, value2, valueArray, value3, value);
            return true;
         } else {
            return false;
         }
      } catch (IOException iOException) {
         return false;
      }
   }

   public static int loadSimpleTexture(int value, BufferedImage bufferedImage, boolean flag, boolean flag2, IResourceManager iResourceManager, ResourceLocation location, MultiTexID multiTexID) {
      int value2 = bufferedImage.getWidth();
      int value3 = bufferedImage.getHeight();
      int value4 = value2 * value3;
      int[] valueArray = getIntArray(value4 * 3);
      bufferedImage.getRGB(0, 0, value2, value3, valueArray, 0, value2);
      loadNSMap(iResourceManager, location, value2, value3, valueArray);
      setupTexture(multiTexID, valueArray, value2, value3, flag, flag2);
      return value;
   }

   public static void mergeImage(int[] valueArray, int value, int value2, int value3) {
   }

   public static int blendColor(int value, int value2, int value3) {
      int value4 = 255 - value3;
      return ((value >>> 24 & 0xFF) * value3 + (value2 >>> 24 & 0xFF) * value4) / 255 << 24
         | ((value >>> 16 & 0xFF) * value3 + (value2 >>> 16 & 0xFF) * value4) / 255 << 16
         | ((value >>> 8 & 0xFF) * value3 + (value2 >>> 8 & 0xFF) * value4) / 255 << 8
         | ((value & 0xFF) * value3 + (value2 & 0xFF) * value4) / 255;
   }

   public static void loadLayeredTexture(LayeredTexture layeredTexture, IResourceManager iResourceManager, List<String> list) {
      int value = 0;
      int value2 = 0;
      int value3 = 0;
      int[] valueArray = null;

      for (String text : list) {
         if (text != null) {
            try {
               ResourceLocation location = new ResourceLocation(text);
               InputStream inputStream = iResourceManager.getResource(location).getInputStream();
               BufferedImage bufferedImage = ImageIO.read(inputStream);
               if (value3 == 0) {
                  value = bufferedImage.getWidth();
                  value2 = bufferedImage.getHeight();
                  value3 = value * value2;
                  valueArray = createAIntImage(value3, 0);
               }

               int[] valueArray2 = getIntArray(value3 * 3);
               bufferedImage.getRGB(0, 0, value, value2, valueArray2, 0, value);
               loadNSMap(iResourceManager, location, value, value2, valueArray2);

               for (int value4 = 0; value4 < value3; value4++) {
                  int value5 = valueArray2[value4] >>> 24 & 0xFF;
                  valueArray[value4] = blendColor(valueArray2[value4], valueArray[value4], value5);
                  valueArray[value3 + value4] = blendColor(valueArray2[value3 + value4], valueArray[value3 + value4], value5);
                  valueArray[value3 * 2 + value4] = blendColor(valueArray2[value3 * 2 + value4], valueArray[value3 * 2 + value4], value5);
               }
            } catch (IOException iOException) {
               iOException.printStackTrace();
            }
         }
      }

      setupTexture(layeredTexture.VL(), valueArray, value, value2, false, false);
   }

   public static void updateTextureMinMagFilter() {
      TextureManager textureManager = Minecraft.getMinecraft().getTextureManager();
      ITextureObject iTextureObject = textureManager.getTexture(TextureMap.locationBlocksTexture);
      if (iTextureObject != null) {
         MultiTexID multiTexID = iTextureObject.VL();
         GlStateManager.bindTexture(multiTexID.base);
         GL11.glTexParameteri(3553, 10241, Shaders.bmv[Shaders.bmf]);
         GL11.glTexParameteri(3553, 10240, Shaders.bmw[Shaders.bmi]);
         GlStateManager.bindTexture(multiTexID.norm);
         GL11.glTexParameteri(3553, 10241, Shaders.bmv[Shaders.bmg]);
         GL11.glTexParameteri(3553, 10240, Shaders.bmw[Shaders.bmj]);
         GlStateManager.bindTexture(multiTexID.spec);
         GL11.glTexParameteri(3553, 10241, Shaders.bmv[Shaders.bmh]);
         GL11.glTexParameteri(3553, 10240, Shaders.bmw[Shaders.bmk]);
         GlStateManager.bindTexture(0);
      }
   }

   public static int[][] getFrameTexData(int[][] valueArray, int value, int value2, int value3) {
      int value4 = valueArray.length;
      int[][] valueArray2 = new int[value4][];

      for (int value5 = 0; value5 < value4; value5++) {
         int[] valueArray3 = valueArray[value5];
         if (valueArray3 != null) {
            int value6 = (value >> value5) * (value2 >> value5);
            int[] valueArray4 = new int[value6 * 3];
            valueArray2[value5] = valueArray4;
            int value7 = valueArray3.length / 3;
            int value8 = value6 * value3;
            int value9 = 0;
            System.arraycopy(valueArray3, value8, valueArray4, value9, value6);
            value8 += value7;
            value9 += value6;
            System.arraycopy(valueArray3, value8, valueArray4, value9, value6);
            value8 += value7;
            value9 += value6;
            System.arraycopy(valueArray3, value8, valueArray4, value9, value6);
         }
      }

      return valueArray2;
   }

   public static int[][] prepareAF(TextureAtlasSprite textureAtlasSprite, int[][] valueArray, int value, int value2) {
      boolean flag = true;
      return valueArray;
   }

   public static void fixTransparentColor(TextureAtlasSprite textureAtlasSprite, int[] valueArray) {
   }
}
