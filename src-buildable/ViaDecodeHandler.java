import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.protocol.packet.State;
import com.viaversion.viaversion.exception.CancelCodecException;
import com.viaversion.viaversion.exception.CancelDecoderException;
import com.viaversion.viaversion.exception.InformativeException;
import com.viaversion.viaversion.util.PipelineUtil;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelHandler.Sharable;
import io.netty.handler.codec.MessageToMessageDecoder;
import java.util.List;

@Sharable
public class ViaDecodeHandler extends MessageToMessageDecoder<ByteBuf> {
   private final UserConnection connection;

   public ViaDecodeHandler(UserConnection userConnection) {
      this.connection = userConnection;
   }

   protected void decode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, List<Object> list) throws Exception {
      if (!this.connection.checkIncomingPacket()) {
         throw CancelDecoderException.generate(null);
      }

      if (!this.connection.shouldTransformPacket()) {
         list.add(byteBuf.retain());
      } else {
         ByteBuf byteBuf2 = channelHandlerContext.alloc().buffer().writeBytes(byteBuf);

         try {
            this.connection.transformIncoming(byteBuf2, CancelDecoderException::generate);
            list.add(byteBuf2.retain());
         } finally {
            byteBuf2.release();
         }
      }
   }

   public void exceptionCaught(ChannelHandlerContext channelHandlerContext, Throwable throwable) throws Exception {
      if (!PipelineUtil.containsCause(throwable, CancelCodecException.class)) {
         if (PipelineUtil.containsCause(throwable, InformativeException.class) && this.connection.getProtocolInfo().getState() != State.HANDSHAKE) {
            throwable.printStackTrace();
         }
      }
   }
}
