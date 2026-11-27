import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.ApiStatus.Internal;

public class RewoundAPI {
   private static final RewoundAPI instance = new RewoundAPI();
   private final RewoundPacketRegistry packetRegistry = new RewoundPacketRegistry();
   private final Map<String, Collection<RewoundAPI.a<?>>> packetHandlers = new ConcurrentHashMap<>();
   private final Set<String> requiredPackets = ConcurrentHashMap.newKeySet();
   private Set<String> registeredPackets = Collections.emptySet();
   @Nullable
   private RewoundMod modImplementation;

   public static RewoundAPI getInstance() {
      return instance;
   }

   private RewoundAPI() {
      this.registerDefaultPackets();
      this.registerVersionedPackets();
   }

   private void registerDefaultPackets() {
      this.packetRegistry.registrationBuilder("rewound:hello").clientbound(ClientboundHelloPacket.class, ClientboundHelloPacket::new).register();
      this.packetRegistry.registrationBuilder("rewound:ping").clientbound(ClientboundPingPacket.class, ClientboundPingPacket::new).serverbound(ServerboundPingPacket.class, ServerboundPingPacket::new).register();
      this.packetRegistry
         .registrationBuilder("rewound:party_info")
         .clientbound(ClientboundPartyInfoPacket.class, ClientboundPartyInfoPacket::new)
         .serverbound(ServerboundPartyInfoPacket.class, ServerboundPartyInfoPacket::new)
         .register();
      this.packetRegistry
         .registrationBuilder("rewound:player_info")
         .clientbound(ClientboundPlayerInfoPacket.class, ClientboundPlayerInfoPacket::new)
         .serverbound(ServerboundPlayerInfoPacket.class, ServerboundPlayerInfoPacket::new)
         .register();
      this.packetRegistry.registrationBuilder("rewound:register").serverbound(ServerboundRegisterPacket.class, ServerboundRegisterPacket::new).register();
   }

   private void registerVersionedPackets() {
      this.packetRegistry.registrationBuilder("rewound:location").versionedClientbound(1, ClientboundLocationPacket.class, ClientboundLocationPacket::new).register();
      this.packetRegistry.registrationBuilder("rewound:game_start").versionedClientbound(1, ClientboundGameStartPacket.class, ClientboundGameStartPacket::new).register();
      this.packetRegistry.registrationBuilder("rewound:game_finish").versionedClientbound(1, ClientboundGameFinishPacket.class, ClientboundGameFinishPacket::new).register();
      this.packetRegistry.registrationBuilder("rewound:game_rejoin").versionedClientbound(1, ClientboundGameRejoinPacket.class, ClientboundGameRejoinPacket::new).register();
      this.packetRegistry.registrationBuilder("rewound:pit_events").versionedClientbound(1, ClientboundPitEventsPacket.class, ClientboundPitEventsPacket::new).register();
   }

   private void registerHelloHandler() {
      this.subscribe(ClientboundHelloPacket.class, clientboundHelloPacket -> this.sendRegistration(true));
   }

   private void sendRegistration(boolean flag) {
      if (this.modImplementation != null && this.modImplementation.isAvailable()) {
         if (!this.registeredPackets.equals(this.requiredPackets) || flag && !this.requiredPackets.isEmpty()) {
            HashSet set = new HashSet<>(this.requiredPackets);
            if (this.sendPacket(new ServerboundRegisterPacket(this.packetRegistry, set))) {
               this.registeredPackets = set;
            }
         }
      }
   }

   @Internal
   public RewoundPacketRegistry getPacketRegistry() {
      return this.packetRegistry;
   }

   @Internal
   public void handleIncoming(String text, RewoundPacketBuffer rewoundPacketBuffer) {
      if (!this.packetHandlers.isEmpty()) {
         if (this.packetRegistry.contains(text)) {
            if (!rewoundPacketBuffer.readBoolean()) {
               ErrorReason errorReason = ErrorReason.fromId(rewoundPacketBuffer.readVarInt());
               this.handleError(text, errorReason);
            } else {
               ClientboundRewoundPacket clientboundRewoundPacket = this.packetRegistry.createClientbound(text, rewoundPacketBuffer);
               if (!(clientboundRewoundPacket instanceof VersionedClientboundPacket) || ((VersionedClientboundPacket)clientboundRewoundPacket).I()) {
                  this.handle(clientboundRewoundPacket);
               }
            }
         }
      }
   }

   @Internal
   public void handle(ClientboundRewoundPacket clientboundRewoundPacket) {
      Collection collection = this.packetHandlers.get(clientboundRewoundPacket.getRegistryName());
      if (collection != null) {
         for (RewoundAPI.a a2 : (Iterable<RewoundAPI.a>)collection) {
            a2.handle(clientboundRewoundPacket);
         }
      }
   }

   @Internal
   public void handleError(String text, ErrorReason errorReason) {
      Collection collection = this.packetHandlers.get(text);
      if (collection != null) {
         for (RewoundAPI.a a2 : (Iterable<RewoundAPI.a>)collection) {
            a2.handleError(errorReason);
         }
      }
   }

   @Internal
   public void setModImplementation(RewoundMod rewoundMod) {
      if (this.modImplementation != null) {
         throw new IllegalStateException("Mod implementation already set");
      }

      if (rewoundMod == null) {
         throw new NullPointerException("modImplementation cannot be null");
      }

      this.modImplementation = rewoundMod;
      this.modImplementation.onRegistered();
      this.registerHelloHandler();
   }

   @Deprecated
   public <T extends ClientboundRewoundPacket> void subscribeDeprecated(Class<T> clazz, PacketHandler<T> packetHandler) {
      this.subscribe(clazz, packetHandler);
   }

   public <T extends ClientboundRewoundPacket> PacketSubscription<T> subscribe(Class<T> clazz, PacketHandler<T> packetHandler) {
      if (clazz == null) {
         throw new NullPointerException("packetClass cannot be null");
      }

      if (packetHandler == null) {
         throw new NullPointerException("handler cannot be null");
      }

      RewoundAPI.a a2 = new RewoundAPI.a(packetHandler);
      this.packetHandlers.computeIfAbsent(this.getPacketRegistry().nameFor(clazz), text -> new CopyOnWriteArrayList<>()).add(a2);
      return a2;
   }

   public void requirePacket(Class<? extends RequiredRewoundPacket> clazz) {
      if (this.requiredPackets.add(this.getPacketRegistry().nameFor(clazz))) {
         this.sendRegistration(false);
      }
   }

   public boolean sendPacket(RewoundPacket rewoundPacket) {
      if (this.modImplementation == null) {
         throw new IllegalStateException("Mod implementation not set");
      } else {
         return this.modImplementation.send(rewoundPacket);
      }
   }

   private static class a<T extends ClientboundRewoundPacket> implements PacketSubscription<T> {
      private final PacketHandler<T> handler;
      private PacketErrorHandler errorHandler;

      a(PacketHandler<T> packetHandler) {
         this.handler = packetHandler;
      }

      @Override
      public void onError(PacketErrorHandler packetErrorHandler) {
         if (this.errorHandler != null) {
            throw new IllegalStateException("Error handler already set");
         }

         this.errorHandler = packetErrorHandler;
      }

      void handle(ClientboundRewoundPacket clientboundRewoundPacket) {
         this.handler.handle((T)clientboundRewoundPacket);
      }

      void handleError(ErrorReason errorReason) {
         if (this.errorHandler != null) {
            this.errorHandler.onError(errorReason);
         }
      }
   }
}
