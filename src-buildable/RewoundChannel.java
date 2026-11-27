import com.moon.events.subscription.Subscribe;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Set;
import lombok.Generated;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.client.C17PacketCustomPayload;
import net.minecraft.network.play.server.S3FPacketCustomPayload;

public class RewoundChannel implements RewoundMod {
   private static final Minecraft KD = Minecraft.getMinecraft();
   private static final String KE = "rewound:";
   private static final String KF = "rewound:hello";
   private static final String KG = "rewound";
   private final RewoundAPI KH = RewoundAPI.a();
   private NetHandlerPlayClient KI;
   private NetHandlerPlayClient KJ;
   private volatile ClientboundPitEventsPacket KK;

   public void init() {
      this.KH.a(this);
      this.KH.b(ClientboundHelloPacket.class, clientboundHelloPacket -> this.KK = null);
      this.KH.b(ClientboundPitEventsPacket.class, clientboundPitEventsPacket -> this.KK = clientboundPitEventsPacket);
      this.KH.a(ClientboundPitEventsPacket.class);
   }

   @Override
   public void f() {
   }

   @Override
   public boolean a(RewoundPacket rewoundPacket) {
      NetHandlerPlayClient netHandlerPlayClient = KD.getNetHandler();
      if (netHandlerPlayClient == null) {
         return false;
      }

      PacketBuffer packetBuffer = new PacketBuffer(Unpooled.buffer());
      rewoundPacket.a(new RewoundPacketBuffer(packetBuffer));
      netHandlerPlayClient.addToSendQueue(new C17PacketCustomPayload(rewoundPacket.h(), packetBuffer));
      return true;
   }

   @Override
   public boolean g() {
      NetHandlerPlayClient netHandlerPlayClient = KD.getNetHandler();
      return netHandlerPlayClient != null && (netHandlerPlayClient == this.KI || this.xQ());
   }

   @Subscribe
   public void a(PacketEvent packetEvent) {
      if (!packetEvent.isOutgoing() && packetEvent.getPacket() instanceof S3FPacketCustomPayload s3FPacketCustomPayload) {
         String text = s3FPacketCustomPayload.getChannelName();
         if (text != null && text.startsWith("rewound:")) {
            ByteBuf byteBuf = Unpooled.copiedBuffer(s3FPacketCustomPayload.getBufferData());
            KD.addScheduledTask(() -> this.a(text, byteBuf));
         }
      }
   }

   @Subscribe
   public void b(TickEvent tickEvent) {
      if (tickEvent.getPhase() == TickEvent.a.PRE) {
         NetHandlerPlayClient netHandlerPlayClient = KD.getNetHandler();
         if (netHandlerPlayClient != this.KJ) {
            this.KJ = netHandlerPlayClient;
            this.KK = null;
            if (netHandlerPlayClient != null && this.g()) {
               String text = String.join("\u0000", this.KH.e().l());
               netHandlerPlayClient.addToSendQueue(new C17PacketCustomPayload("REGISTER", new PacketBuffer(Unpooled.wrappedBuffer(text.getBytes(StandardCharsets.UTF_8)))));
               if (netHandlerPlayClient != this.KI) {
                  String text2 = this.KH.e().b(ClientboundPitEventsPacket.class);
                  this.KH.a(new ServerboundRegisterPacket(this.KH.e(), Set.of(text2)));
               }
            }
         }
      }
   }

   private void a(String text, ByteBuf byteBuf) {
      try {
         if ("rewound:hello".equals(text)) {
            this.KI = KD.getNetHandler();
         }

         this.KH.a(text, new RewoundPacketBuffer(byteBuf));
      } catch (RuntimeException runtimeException) {
         MoonClient.getInstance().getLogger().error(runtimeException, "Failed to handle Rewound packet on {}", new Object[]{text});
      } finally {
         byteBuf.release();
      }
   }

   private boolean xQ() {
      ServerData serverData = KD.getCurrentServerData();
      return serverData != null && serverData.serverIP != null && serverData.serverIP.toLowerCase(Locale.ROOT).contains("rewound");
   }

   @Generated
   public ClientboundPitEventsPacket xR() {
      return this.KK;
   }
}
