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
   private final RewoundAPI KH = RewoundAPI.getInstance();
   private NetHandlerPlayClient KI;
   private NetHandlerPlayClient KJ;
   private volatile ClientboundPitEventsPacket KK;

   public void init() {
      this.KH.setModImplementation(this);
      this.KH.subscribe(ClientboundHelloPacket.class, clientboundHelloPacket -> this.KK = null);
      this.KH.subscribe(ClientboundPitEventsPacket.class, clientboundPitEventsPacket -> this.KK = clientboundPitEventsPacket);
      this.KH.requirePacket(ClientboundPitEventsPacket.class);
   }

   @Override
   public void onRegistered() {
   }

   @Override
   public boolean send(RewoundPacket rewoundPacket) {
      NetHandlerPlayClient netHandlerPlayClient = KD.getNetHandler();
      if (netHandlerPlayClient == null) {
         return false;
      }

      PacketBuffer packetBuffer = new PacketBuffer(Unpooled.buffer());
      rewoundPacket.write(new RewoundPacketBuffer(packetBuffer));
      netHandlerPlayClient.addToSendQueue(new C17PacketCustomPayload(rewoundPacket.getRegistryName(), packetBuffer));
      return true;
   }

   @Override
   public boolean isAvailable() {
      NetHandlerPlayClient netHandlerPlayClient = KD.getNetHandler();
      return netHandlerPlayClient != null && (netHandlerPlayClient == this.KI || this.isRewoundServer());
   }

   @Subscribe
   public void onPacketReceive(PacketEvent packetEvent) {
      if (!packetEvent.isOutgoing() && packetEvent.getPacket() instanceof S3FPacketCustomPayload s3FPacketCustomPayload) {
         String text = s3FPacketCustomPayload.getChannelName();
         if (text != null && text.startsWith("rewound:")) {
            ByteBuf byteBuf = Unpooled.copiedBuffer(s3FPacketCustomPayload.getBufferData());
            KD.addScheduledTask(() -> this.handlePacket(text, byteBuf));
         }
      }
   }

   @Subscribe
   public void onTick(TickEvent tickEvent) {
      if (tickEvent.getPhase() == TickEvent.a.PRE) {
         NetHandlerPlayClient netHandlerPlayClient = KD.getNetHandler();
         if (netHandlerPlayClient != this.KJ) {
            this.KJ = netHandlerPlayClient;
            this.KK = null;
            if (netHandlerPlayClient != null && this.isAvailable()) {
               String text = String.join("\u0000", this.KH.getPacketRegistry().clientboundPacketNames());
               netHandlerPlayClient.addToSendQueue(new C17PacketCustomPayload("REGISTER", new PacketBuffer(Unpooled.wrappedBuffer(text.getBytes(StandardCharsets.UTF_8)))));
               if (netHandlerPlayClient != this.KI) {
                  String text2 = this.KH.getPacketRegistry().nameFor(ClientboundPitEventsPacket.class);
                  this.KH.sendPacket(new ServerboundRegisterPacket(this.KH.getPacketRegistry(), Set.of(text2)));
               }
            }
         }
      }
   }

   private void handlePacket(String text, ByteBuf byteBuf) {
      try {
         if ("rewound:hello".equals(text)) {
            this.KI = KD.getNetHandler();
         }

         this.KH.handleIncoming(text, new RewoundPacketBuffer(byteBuf));
      } catch (RuntimeException runtimeException) {
         MoonClient.getInstance().getLogger().error(runtimeException, "Failed to handle Rewound packet on {}", new Object[]{text});
      } finally {
         byteBuf.release();
      }
   }

   private boolean isRewoundServer() {
      ServerData serverData = KD.getCurrentServerData();
      return serverData != null && serverData.serverIP != null && serverData.serverIP.toLowerCase(Locale.ROOT).contains("rewound");
   }

   @Generated
   public ClientboundPitEventsPacket getPitEvents() {
      return this.KK;
   }
}
