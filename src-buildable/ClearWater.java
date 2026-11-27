import net.minecraft.block.BlockAir;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.entity.Entity;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.EmptyChunk;
import net.minecraft.world.chunk.IChunkProvider;

public class ClearWater {
   public static void updateWaterOpacity(GameSettings gameSettings, World world) {
      if (gameSettings != null) {
         byte byteValue = 3;
         if (gameSettings.ofClearWater) {
            byteValue = 1;
         }

         BlockAir.a(Blocks.water, byteValue);
         BlockAir.a(Blocks.flowing_water, byteValue);
      }

      if (world != null) {
         IChunkProvider iChunkProvider = world.getChunkProvider();
         if (iChunkProvider != null) {
            Entity entity = OptiFineConfig.getMinecraft().getRenderViewEntity();
            if (entity != null) {
               int value = (int)entity.posX / 16;
               int value2 = (int)entity.posZ / 16;
               int value3 = value - 512;
               int value4 = value + 512;
               int value5 = value2 - 512;
               int value6 = value2 + 512;
               int value7 = 0;

               for (int value8 = value3; value8 < value4; value8++) {
                  for (int value9 = value5; value9 < value6; value9++) {
                     if (iChunkProvider.chunkExists(value8, value9)) {
                        Chunk chunk = iChunkProvider.provideChunk(value8, value9);
                        if (chunk != null && !(chunk instanceof EmptyChunk)) {
                           int value10 = value8 << 4;
                           int value11 = value9 << 4;
                           int value12 = value10 + 16;
                           int value13 = value11 + 16;
                           BlockPosM blockPosM = new BlockPosM(0, 0, 0);
                           BlockPosM blockPosM2 = new BlockPosM(0, 0, 0);

                           for (int value14 = value10; value14 < value12; value14++) {
                              for (int value15 = value11; value15 < value13; value15++) {
                                 blockPosM.setXyz(value14, 0, value15);
                                 BlockPos pos = world.getPrecipitationHeight(blockPosM);

                                 for (int value16 = 0; value16 < pos.getY(); value16++) {
                                    blockPosM2.setXyz(value14, value16, value15);
                                    IBlockState state = world.getBlockState(blockPosM2);
                                    if (state.getBlock().getMaterial() == Material.water) {
                                       world.markBlocksDirtyVertical(value14, value15, blockPosM2.getPosY(), pos.getY());
                                       value7++;
                                       break;
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }

               if (value7 > 0) {
                  String text = "server";
                  if (OptiFineConfig.isMinecraftThread()) {
                     text = "client";
                  }

                  OptiFineConfig.dbg("ClearWater (" + text + ") relighted " + value7 + " chunks");
               }
            }
         }
      }
   }
}
