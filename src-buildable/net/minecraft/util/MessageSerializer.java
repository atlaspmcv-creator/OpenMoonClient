package net.minecraft.util;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToByteEncoder;
import java.io.IOException;
import net.minecraft.network.EnumConnectionState;
import net.minecraft.network.EnumPacketDirection;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.Marker;
import org.apache.logging.log4j.MarkerManager;

public class MessageSerializer extends MessageToByteEncoder<Packet> {
   private static final Logger logger = LogManager.getLogger();
   private static final Marker RECEIVED_PACKET_MARKER = MarkerManager.getMarker("PACKET_SENT", NetworkManager.logMarkerPackets);
   private final EnumPacketDirection direction;

   public MessageSerializer(EnumPacketDirection var1) {
      this.direction = var1;
   }

   protected void encode(ChannelHandlerContext var1, Packet var2, ByteBuf var3) throws Exception {
      if (!(var2 instanceof qb) && !(var2 instanceof qc)) {
         Integer var9 = ((EnumConnectionState)var1.channel().attr(NetworkManager.attrKeyConnectionState).get()).getPacketId(this.direction, var2);
         if (logger.isDebugEnabled()) {
            logger.debug(
               RECEIVED_PACKET_MARKER,
               "OUT: [{}:{}] {}",
               new Object[]{var1.channel().attr(NetworkManager.attrKeyConnectionState).get(), var9, var2.getClass().getName()}
            );
         }

         if (var9 == null) {
            throw new IOException("Can't serialize unregistered packet");
         }

         PacketBuffer var5 = new PacketBuffer(var3);
         var5.writeVarIntToBuffer(var9);

         try {
            var2.writePacketData(var5);
         } catch (Throwable var7) {
            logger.error(var7);
         }
      } else {
         PacketBuffer var4 = new PacketBuffer(Unpooled.buffer());

         try {
            var2.writePacketData(var4);
         } catch (Throwable var8) {
            logger.error(var8);
         }

         var1.channel().pipeline().context(py.class).writeAndFlush(var4);
      }
   }
}
