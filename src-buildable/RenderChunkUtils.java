import net.minecraft.client.renderer.chunk.RenderChunk;
import net.minecraft.util.MathHelper;
import net.minecraft.world.chunk.storage.ExtendedBlockStorage;

public class RenderChunkUtils {
   public static int getCountBlocks(RenderChunk renderChunk) {
      ExtendedBlockStorage[] extendedBlockStorageArray = renderChunk.UX().getBlockStorageArray();
      if (extendedBlockStorageArray == null) {
         return 0;
      }

      int value = renderChunk.getPosition().getY() >> 4;
      ExtendedBlockStorage extendedBlockStorage = extendedBlockStorageArray[value];
      return extendedBlockStorage == null ? 0 : extendedBlockStorage.aGa();
   }

   public static double getRelativeBufferSize(RenderChunk renderChunk) {
      int value = getCountBlocks(renderChunk);
      return getRelativeBufferSize(value);
   }

   public static double getRelativeBufferSize(int value) {
      double doubleValue = value / 4096.0;
      doubleValue *= 0.995;
      double doubleValue2 = doubleValue * 2.0 - 1.0;
      doubleValue2 = MathHelper.P(doubleValue2, -1.0, 1.0);
      return MathHelper.sqrt_double(1.0 - doubleValue2 * doubleValue2);
   }
}
