import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.connection.UserConnectionImpl;
import com.viaversion.viaversion.exception.CancelException;
import io.netty.buffer.ByteBuf;
import io.netty.channel.Channel;
import java.util.function.Function;
import net.minecraft.client.Minecraft;
import net.minecraft.network.PacketBuffer;

public class MoonUserConnection extends UserConnectionImpl {
   public MoonUserConnection(Channel channel, boolean flag) {
      super(channel, flag);
   }

   public void transformIncoming(ByteBuf byteBuf, Function<Throwable, Exception> function) throws Exception {
      if (byteBuf.isReadable() && MoonProtocolManager.getInstance().getProtocolVersion() == GameVersion.R_1_19_1.version().getVersion()) {
         PacketBuffer packetBuffer = new PacketBuffer(byteBuf.copy());
         long longValue = Type.VAR_INT.readPrimitive(packetBuffer);
         if (longValue == 47L) {
            int value = Type.INT.read(packetBuffer);
            this.setActive(false);
            Minecraft.getMinecraft().addScheduledTask(() -> Minecraft.getMinecraft().thePlayer.sendQueue.addToSendQueue(new RawIntPacket(32, value)));
            this.setActive(true);
            packetBuffer.release();
            throw (Exception)function.apply(new CancelException());
         }

         packetBuffer.release();
      }

      super.transformIncoming(byteBuf, function);
   }

   public void transformOutgoing(ByteBuf byteBuf, Function<Throwable, Exception> function) throws Exception {
      super.transformOutgoing(byteBuf, function);
   }
}
