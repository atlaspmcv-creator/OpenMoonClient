import com.viaversion.viaversion.api.connection.UserConnection;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInboundHandlerAdapter;

public abstract class ViaPipelineHandler extends ChannelInboundHandlerAdapter {
   public static final String decoderName = "via-decoder";
   public static final String encoderName = "via-encoder";
   private final UserConnection user;

   public ViaPipelineHandler(UserConnection userConnection) {
      this.user = userConnection;
   }

   public void handlerAdded(ChannelHandlerContext channelHandlerContext) throws Exception {
      super.handlerAdded(channelHandlerContext);
      channelHandlerContext.pipeline().addBefore(this.getDecoderName(), "via-decoder", new ViaDecodeHandler(this.user));
      channelHandlerContext.pipeline().addBefore(this.getEncoderName(), "via-encoder", new ViaEncodeHandler(this.user));
   }

   public void userEventTriggered(ChannelHandlerContext channelHandlerContext, Object object) throws Exception {
      super.userEventTriggered(channelHandlerContext, object);
      if (object instanceof CompressionEnabledEvent) {
         int value = channelHandlerContext.pipeline().names().indexOf(this.getDecompressName());
         if (value == -1) {
            return;
         }

         if (value > channelHandlerContext.pipeline().names().indexOf("via-decoder")) {
            ChannelHandler channelHandler = channelHandlerContext.pipeline().get("via-decoder");
            ChannelHandler channelHandler2 = channelHandlerContext.pipeline().get("via-encoder");
            channelHandlerContext.pipeline().remove(channelHandler);
            channelHandlerContext.pipeline().remove(channelHandler2);
            channelHandlerContext.pipeline().addAfter(this.getDecompressName(), "via-decoder", channelHandler);
            channelHandlerContext.pipeline().addAfter(this.getCompressName(), "via-encoder", channelHandler2);
         }
      }
   }

   public abstract String getDecoderName();

   public abstract String getEncoderName();

   public abstract String getDecompressName();

   public abstract String getCompressName();

   public UserConnection getUser() {
      return this.user;
   }
}
