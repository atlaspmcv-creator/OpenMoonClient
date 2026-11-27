import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.renderer.ViewFrustum;
import net.minecraft.client.renderer.chunk.RenderChunk;
import net.minecraft.entity.Entity;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;

public class ShadowUtils {
   public static Iterator<RenderChunk> makeShadowChunkIterator(WorldClient worldClient, double doubleValue, Entity entity, int value, ViewFrustum viewFrustum) {
      float floatValue = Shaders.getShadowRenderDistance();
      if (floatValue > 0.0F && floatValue < (value - 1) * 16) {
         int value2 = MathHelper.ceiling_float_int(floatValue / 16.0F) + 1;
         float floatValue2 = worldClient.getCelestialAngleRadians((float)doubleValue);
         float floatValue3 = Shaders.bnv * MathHelper.aJu;
         float floatValue4 = floatValue2 > MathHelper.aJs && floatValue2 < 3.0F * MathHelper.aJs ? floatValue2 + MathHelper.aJq : floatValue2;
         float floatValue5 = -MathHelper.eS(floatValue4);
         float floatValue6 = MathHelper.cos(floatValue4) * MathHelper.cos(floatValue3);
         float floatValue7 = -MathHelper.cos(floatValue4) * MathHelper.eS(floatValue3);
         BlockPos pos = new BlockPos(
            MathHelper.floor_double(entity.posX) >> 4, MathHelper.floor_double(entity.posY) >> 4, MathHelper.floor_double(entity.posZ) >> 4
         );
         BlockPos pos2 = pos.add(-floatValue5 * value2, -floatValue6 * value2, -floatValue7 * value2);
         BlockPos pos3 = pos.add(floatValue5 * value, floatValue6 * value, floatValue7 * value);
         return new IteratorRenderChunks(viewFrustum, pos2, pos3, value2, value2);
      } else {
         List list = Arrays.asList(viewFrustum.renderChunks);
         return list.iterator();
      }
   }
}
