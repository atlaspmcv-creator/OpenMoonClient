import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateBase;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraft.util.BlockPos;
import net.minecraft.world.IBlockAccess;
import org.lwjgl.opengl.GL20;

public class SVertexBuilder {
   int bfh;
   int bfi;
   int bfj;
   int bfk;
   boolean bfl;
   boolean bfm;
   boolean bfn;
   boolean bfo;
   long[] bfp = new long[10];
   int bfq = 0;

   public SVertexBuilder() {
      this.bfp[this.bfq] = 0L;
   }

   public static void initVertexBuilder(WorldRenderer worldRenderer) {
      worldRenderer.sVertexBuilder = new SVertexBuilder();
   }

   public void pushEntity(long longValue) {
      this.bfq++;
      this.bfp[this.bfq] = longValue;
   }

   public void popEntity() {
      this.bfp[this.bfq] = 0L;
      this.bfq--;
   }

   public static void pushEntity(IBlockState state, BlockPos pos, IBlockAccess iBlockAccess, WorldRenderer worldRenderer) {
      Block block = state.getBlock();
      int value;
      int value2;
      if (state instanceof BlockStateBase blockStateBase) {
         value = blockStateBase.Id();
         value2 = blockStateBase.getMetadata();
      } else {
         value = Block.getIdFromBlock(block);
         value2 = block.getMetaFromState(state);
      }

      int value3 = BlockAliases.getBlockAliasId(value, value2);
      if (value3 >= 0) {
         value = value3;
      }

      int value4 = block.getRenderType();
      int value5 = ((value4 & 65535) << 16) + (value & 65535);
      int value6 = value2 & 65535;
      worldRenderer.sVertexBuilder.pushEntity(((long)value6 << 32) + value5);
   }

   public static void popEntity(WorldRenderer worldRenderer) {
      worldRenderer.sVertexBuilder.popEntity();
   }

   public static boolean popEntity(boolean flag, WorldRenderer worldRenderer) {
      worldRenderer.sVertexBuilder.popEntity();
      return flag;
   }

   public static void endSetVertexFormat(WorldRenderer worldRenderer) {
      SVertexBuilder sVertexBuilder = worldRenderer.sVertexBuilder;
      VertexFormat vertexFormat = worldRenderer.getVertexFormat();
      sVertexBuilder.bfh = vertexFormat.getNextOffset() / 4;
      sVertexBuilder.bfl = vertexFormat.hasNormal();
      sVertexBuilder.bfm = sVertexBuilder.bfl;
      sVertexBuilder.bfn = vertexFormat.hasUvOffset(0);
      sVertexBuilder.bfi = sVertexBuilder.bfl ? vertexFormat.getNormalOffset() / 4 : 0;
      sVertexBuilder.bfj = sVertexBuilder.bfn ? vertexFormat.getUvOffsetById(0) / 4 : 0;
      sVertexBuilder.bfk = 8;
   }

   public static void beginAddVertex(WorldRenderer worldRenderer) {
      if (worldRenderer.vertexCount == 0) {
         endSetVertexFormat(worldRenderer);
      }
   }

   public static void endAddVertex(WorldRenderer worldRenderer) {
      SVertexBuilder sVertexBuilder = worldRenderer.sVertexBuilder;
      if (sVertexBuilder.bfh == 14) {
         if (worldRenderer.drawMode == 7 && worldRenderer.vertexCount % 4 == 0) {
            sVertexBuilder.calcNormal(worldRenderer, worldRenderer.getBufferSize() - 4 * sVertexBuilder.bfh);
         }

         long longValue = sVertexBuilder.bfp[sVertexBuilder.bfq];
         int value = worldRenderer.getBufferSize() - 14 + 12;
         worldRenderer.rawIntBuffer.put(value, (int)longValue);
         worldRenderer.rawIntBuffer.put(value + 1, (int)(longValue >> 32));
      }
   }

   public static void beginAddVertexData(WorldRenderer worldRenderer, int[] valueArray) {
      if (worldRenderer.vertexCount == 0) {
         endSetVertexFormat(worldRenderer);
      }

      SVertexBuilder sVertexBuilder = worldRenderer.sVertexBuilder;
      if (sVertexBuilder.bfh == 14) {
         long longValue = sVertexBuilder.bfp[sVertexBuilder.bfq];

         for (byte byteValue = 12; byteValue + 1 < valueArray.length; byteValue += 14) {
            valueArray[byteValue] = (int)longValue;
            valueArray[byteValue + 1] = (int)(longValue >> 32);
         }
      }
   }

   public static void beginAddVertexData(WorldRenderer worldRenderer, ByteBuffer byteBuffer) {
      if (worldRenderer.vertexCount == 0) {
         endSetVertexFormat(worldRenderer);
      }

      SVertexBuilder sVertexBuilder = worldRenderer.sVertexBuilder;
      if (sVertexBuilder.bfh == 14) {
         long longValue = sVertexBuilder.bfp[sVertexBuilder.bfq];
         int value = byteBuffer.limit() / 4;

         for (byte byteValue = 12; byteValue + 1 < value; byteValue += 14) {
            int value2 = (int)longValue;
            int value3 = (int)(longValue >> 32);
            byteBuffer.putInt(byteValue * 4, value2);
            byteBuffer.putInt((byteValue + 1) * 4, value3);
         }
      }
   }

   public static void endAddVertexData(WorldRenderer worldRenderer) {
      SVertexBuilder sVertexBuilder = worldRenderer.sVertexBuilder;
      if (sVertexBuilder.bfh == 14 && worldRenderer.drawMode == 7 && worldRenderer.vertexCount % 4 == 0) {
         sVertexBuilder.calcNormal(worldRenderer, worldRenderer.getBufferSize() - 4 * sVertexBuilder.bfh);
      }
   }

   public void calcNormal(WorldRenderer worldRenderer, int value) {
      FloatBuffer floatBuffer = worldRenderer.rawFloatBuffer;
      IntBuffer intBuffer = worldRenderer.rawIntBuffer;
      int value2 = worldRenderer.getBufferSize();
      float floatValue = floatBuffer.get(value);
      float floatValue2 = floatBuffer.get(value + 1);
      float floatValue3 = floatBuffer.get(value + 2);
      float floatValue4 = floatBuffer.get(value + this.bfj);
      float floatValue5 = floatBuffer.get(value + this.bfj + 1);
      float floatValue6 = floatBuffer.get(value + this.bfh);
      float floatValue7 = floatBuffer.get(value + this.bfh + 1);
      float floatValue8 = floatBuffer.get(value + this.bfh + 2);
      float floatValue9 = floatBuffer.get(value + this.bfh + this.bfj);
      float floatValue10 = floatBuffer.get(value + this.bfh + this.bfj + 1);
      float floatValue11 = floatBuffer.get(value + 2 * this.bfh);
      float floatValue12 = floatBuffer.get(value + 2 * this.bfh + 1);
      float floatValue13 = floatBuffer.get(value + 2 * this.bfh + 2);
      float floatValue14 = floatBuffer.get(value + 2 * this.bfh + this.bfj);
      float floatValue15 = floatBuffer.get(value + 2 * this.bfh + this.bfj + 1);
      float floatValue16 = floatBuffer.get(value + 3 * this.bfh);
      float floatValue17 = floatBuffer.get(value + 3 * this.bfh + 1);
      float floatValue18 = floatBuffer.get(value + 3 * this.bfh + 2);
      float floatValue19 = floatBuffer.get(value + 3 * this.bfh + this.bfj);
      float floatValue20 = floatBuffer.get(value + 3 * this.bfh + this.bfj + 1);
      float floatValue21 = floatValue11 - floatValue;
      float floatValue22 = floatValue12 - floatValue2;
      float floatValue23 = floatValue13 - floatValue3;
      float floatValue24 = floatValue16 - floatValue6;
      float floatValue25 = floatValue17 - floatValue7;
      float floatValue26 = floatValue18 - floatValue8;
      float floatValue27 = floatValue22 * floatValue26 - floatValue25 * floatValue23;
      float floatValue28 = floatValue23 * floatValue24 - floatValue26 * floatValue21;
      float floatValue29 = floatValue21 * floatValue25 - floatValue24 * floatValue22;
      float floatValue30 = floatValue27 * floatValue27 + floatValue28 * floatValue28 + floatValue29 * floatValue29;
      float floatValue31 = floatValue30 != 0.0 ? (float)(1.0 / Math.sqrt(floatValue30)) : 1.0F;
      floatValue27 *= floatValue31;
      floatValue28 *= floatValue31;
      floatValue29 *= floatValue31;
      floatValue21 = floatValue6 - floatValue;
      floatValue22 = floatValue7 - floatValue2;
      floatValue23 = floatValue8 - floatValue3;
      float floatValue32 = floatValue9 - floatValue4;
      float floatValue33 = floatValue10 - floatValue5;
      floatValue24 = floatValue11 - floatValue;
      floatValue25 = floatValue12 - floatValue2;
      floatValue26 = floatValue13 - floatValue3;
      float floatValue34 = floatValue14 - floatValue4;
      float floatValue35 = floatValue15 - floatValue5;
      float floatValue36 = floatValue32 * floatValue35 - floatValue34 * floatValue33;
      float floatValue37 = floatValue36 != 0.0F ? 1.0F / floatValue36 : 1.0F;
      float floatValue38 = (floatValue35 * floatValue21 - floatValue33 * floatValue24) * floatValue37;
      float floatValue39 = (floatValue35 * floatValue22 - floatValue33 * floatValue25) * floatValue37;
      float floatValue40 = (floatValue35 * floatValue23 - floatValue33 * floatValue26) * floatValue37;
      float floatValue41 = (floatValue32 * floatValue24 - floatValue34 * floatValue21) * floatValue37;
      float floatValue42 = (floatValue32 * floatValue25 - floatValue34 * floatValue22) * floatValue37;
      float floatValue43 = (floatValue32 * floatValue26 - floatValue34 * floatValue23) * floatValue37;
      floatValue30 = floatValue38 * floatValue38 + floatValue39 * floatValue39 + floatValue40 * floatValue40;
      floatValue31 = floatValue30 != 0.0 ? (float)(1.0 / Math.sqrt(floatValue30)) : 1.0F;
      floatValue38 *= floatValue31;
      floatValue39 *= floatValue31;
      floatValue40 *= floatValue31;
      floatValue30 = floatValue41 * floatValue41 + floatValue42 * floatValue42 + floatValue43 * floatValue43;
      floatValue31 = floatValue30 != 0.0 ? (float)(1.0 / Math.sqrt(floatValue30)) : 1.0F;
      floatValue41 *= floatValue31;
      floatValue42 *= floatValue31;
      floatValue43 *= floatValue31;
      float floatValue44 = floatValue29 * floatValue39 - floatValue28 * floatValue40;
      float floatValue45 = floatValue27 * floatValue40 - floatValue29 * floatValue38;
      float floatValue46 = floatValue28 * floatValue38 - floatValue27 * floatValue39;
      float floatValue47 = floatValue41 * floatValue44 + floatValue42 * floatValue45 + floatValue43 * floatValue46 < 0.0F ? -1.0F : 1.0F;
      int value3 = (int)(floatValue27 * 127.0F) & 0xFF;
      int value4 = (int)(floatValue28 * 127.0F) & 0xFF;
      int value5 = (int)(floatValue29 * 127.0F) & 0xFF;
      int value6 = (value5 << 16) + (value4 << 8) + value3;
      intBuffer.put(value + this.bfi, value6);
      intBuffer.put(value + this.bfh + this.bfi, value6);
      intBuffer.put(value + 2 * this.bfh + this.bfi, value6);
      intBuffer.put(value + 3 * this.bfh + this.bfi, value6);
      int value7 = ((int)(floatValue38 * 32767.0F) & 65535) + (((int)(floatValue39 * 32767.0F) & 65535) << 16);
      int value8 = ((int)(floatValue40 * 32767.0F) & 65535) + (((int)(floatValue47 * 32767.0F) & 65535) << 16);
      intBuffer.put(value + 10, value7);
      intBuffer.put(value + 10 + 1, value8);
      intBuffer.put(value + this.bfh + 10, value7);
      intBuffer.put(value + this.bfh + 10 + 1, value8);
      intBuffer.put(value + 2 * this.bfh + 10, value7);
      intBuffer.put(value + 2 * this.bfh + 10 + 1, value8);
      intBuffer.put(value + 3 * this.bfh + 10, value7);
      intBuffer.put(value + 3 * this.bfh + 10 + 1, value8);
      float floatValue48 = (floatValue4 + floatValue9 + floatValue14 + floatValue19) / 4.0F;
      float floatValue49 = (floatValue5 + floatValue10 + floatValue15 + floatValue20) / 4.0F;
      floatBuffer.put(value + 8, floatValue48);
      floatBuffer.put(value + 8 + 1, floatValue49);
      floatBuffer.put(value + this.bfh + 8, floatValue48);
      floatBuffer.put(value + this.bfh + 8 + 1, floatValue49);
      floatBuffer.put(value + 2 * this.bfh + 8, floatValue48);
      floatBuffer.put(value + 2 * this.bfh + 8 + 1, floatValue49);
      floatBuffer.put(value + 3 * this.bfh + 8, floatValue48);
      floatBuffer.put(value + 3 * this.bfh + 8 + 1, floatValue49);
   }

   public static void calcNormalChunkLayer(WorldRenderer worldRenderer) {
      if (worldRenderer.getVertexFormat().hasNormal() && worldRenderer.drawMode == 7 && worldRenderer.vertexCount % 4 == 0) {
         SVertexBuilder sVertexBuilder = worldRenderer.sVertexBuilder;
         endSetVertexFormat(worldRenderer);
         int value = worldRenderer.vertexCount * sVertexBuilder.bfh;

         for (int value2 = 0; value2 < value; value2 += sVertexBuilder.bfh * 4) {
            sVertexBuilder.calcNormal(worldRenderer, value2);
         }
      }
   }

   public static void drawArrays(int value, int value2, int value3, WorldRenderer worldRenderer) {
      if (value3 != 0) {
         VertexFormat vertexFormat = worldRenderer.getVertexFormat();
         int value4 = vertexFormat.getNextOffset();
         if (value4 == 56) {
            ByteBuffer byteBuffer = worldRenderer.getByteBuffer();
            byteBuffer.position(32);
            GL20.glVertexAttribPointer(Shaders.bir, 2, 5126, false, value4, byteBuffer);
            byteBuffer.position(40);
            GL20.glVertexAttribPointer(Shaders.bis, 4, 5122, false, value4, byteBuffer);
            byteBuffer.position(48);
            GL20.glVertexAttribPointer(Shaders.biq, 3, 5122, false, value4, byteBuffer);
            byteBuffer.position(0);
            GL20.glEnableVertexAttribArray(Shaders.bir);
            GL20.glEnableVertexAttribArray(Shaders.bis);
            GL20.glEnableVertexAttribArray(Shaders.biq);
            GlStateManager.glDrawArrays(value, value2, value3);
            GL20.glDisableVertexAttribArray(Shaders.bir);
            GL20.glDisableVertexAttribArray(Shaders.bis);
            GL20.glDisableVertexAttribArray(Shaders.biq);
         } else {
            GlStateManager.glDrawArrays(value, value2, value3);
         }
      }
   }
}
