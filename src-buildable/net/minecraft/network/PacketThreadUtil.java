package net.minecraft.network;

import net.minecraft.network.play.server.S01PacketJoinGame;
import net.minecraft.network.play.server.S07PacketRespawn;
import net.minecraft.network.play.server.S08PacketPlayerPosLook;
import net.minecraft.util.IThreadListener;

public class PacketThreadUtil {
   public static int aDt = Integer.MIN_VALUE;

   public static <T extends INetHandler> void checkThreadAndEnqueue(Packet<T> var0, T var1, IThreadListener var2) throws ThreadQuickExitException {
      if (!var2.isCallingFromMinecraftThread()) {
         var2.addScheduledTask(() -> {
            r(var0);
            var0.processPacket(var1);
         });
         throw ThreadQuickExitException.INSTANCE;
      }

      r(var0);
   }

   protected static void r(Packet var0) {
      if (var0 instanceof S08PacketPlayerPosLook) {
         cak.awB().Td();
      }

      if (var0 instanceof S07PacketRespawn var1) {
         aDt = var1.getDimensionID();
      } else if (var0 instanceof S01PacketJoinGame var2) {
         aDt = var2.getDimension();
      } else {
         aDt = Integer.MIN_VALUE;
      }
   }
}
