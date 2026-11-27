import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.exception.CancelCodecException;
import com.viaversion.viaversion.exception.CancelEncoderException;
import com.viaversion.viaversion.util.PipelineUtil;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelHandler.Sharable;
import io.netty.handler.codec.MessageToMessageEncoder;
import java.util.List;

@Sharable
public class ViaEncodeHandler extends MessageToMessageEncoder<ByteBuf> {
   private final UserConnection connection;

   public ViaEncodeHandler(UserConnection userConnection) {
      this.connection = userConnection;
   }

   protected void encode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, List<Object> list) throws Exception {
      if (!this.connection.checkOutgoingPacket()) {
         throw CancelEncoderException.generate(null);
      }

      if (!this.connection.shouldTransformPacket()) {
         list.add(byteBuf.retain());
      } else {
         int value = Type.VAR_INT.readPrimitive(byteBuf);
         byteBuf = byteBuf.readerIndex(0);
         ByteBuf byteBuf2 = channelHandlerContext.alloc().buffer().writeBytes(byteBuf);

         try {
            this.connection.transformOutgoing(byteBuf2, CancelEncoderException::generate);
            list.add(byteBuf2.retain());
         } finally {
            byteBuf2.release();
         }
      }
   }

   public boolean acceptOutboundMessage(Object object) throws Exception {
      return super.acceptOutboundMessage(object);
   }

   public void exceptionCaught(ChannelHandlerContext channelHandlerContext, Throwable throwable) throws Exception {
      if (!PipelineUtil.containsCause(throwable, CancelCodecException.class)) {
         super.exceptionCaught(channelHandlerContext, throwable);
      }
   }
}
