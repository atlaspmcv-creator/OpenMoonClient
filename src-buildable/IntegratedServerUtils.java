import java.util.UUID;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.entity.Entity;
import net.minecraft.server.integrated.IntegratedServer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.BlockPos;
import net.minecraft.world.WorldProvider;
import net.minecraft.world.WorldServer;
import net.minecraft.world.chunk.Chunk;

public class IntegratedServerUtils {
   public static WorldServer getWorldServer() {
      Minecraft mc = OptiFineConfig.getMinecraft();
      WorldClient worldClient = mc.theWorld;
      if (worldClient == null) {
         return null;
      }

      if (!mc.isIntegratedServerRunning()) {
         return null;
      }

      IntegratedServer integratedServer = mc.getIntegratedServer();
      if (integratedServer == null) {
         return null;
      }

      WorldProvider worldProvider = worldClient.provider;
      if (worldProvider == null) {
         return null;
      }

      int value = worldProvider.getDimensionId();

      try {
         return integratedServer.worldServerForDimension(value);
      } catch (NullPointerException nullPointerException) {
         return null;
      }
   }

   public static Entity getEntity(UUID uUID) {
      WorldServer worldServer = getWorldServer();
      return worldServer == null ? null : worldServer.getEntityFromUuid(uUID);
   }

   public static TileEntity getTileEntity(BlockPos pos) {
      WorldServer worldServer = getWorldServer();
      if (worldServer == null) {
         return null;
      }

      Chunk chunk = worldServer.getChunkProvider().provideChunk(pos.getX() >> 4, pos.getZ() >> 4);
      return chunk == null ? null : chunk.getTileEntity(pos, Chunk.EnumCreateEntityType.CHECK);
   }
}
