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
   private static final RewoundAPI c = new RewoundAPI();
   private final RewoundPacketRegistry d = new RewoundPacketRegistry();
   private final Map<String, Collection<RewoundAPI.a<?>>> e = new ConcurrentHashMap<>();
   private final Set<String> f = ConcurrentHashMap.newKeySet();
   private Set<String> g = Collections.emptySet();
   @Nullable
   private RewoundMod i;

   public static RewoundAPI a() {
      return c;
   }

   private RewoundAPI() {
      this.b();
      this.c();
   }

   private void b() {
      this.d.b("rewound:hello").a(ClientboundHelloPacket.class, ClientboundHelloPacket::new).q();
      this.d.b("rewound:ping").a(ClientboundPingPacket.class, ClientboundPingPacket::new).b(ServerboundPingPacket.class, ServerboundPingPacket::new).q();
      this.d
         .b("rewound:party_info")
         .a(ClientboundPartyInfoPacket.class, ClientboundPartyInfoPacket::new)
         .b(ServerboundPartyInfoPacket.class, ServerboundPartyInfoPacket::new)
         .q();
      this.d
         .b("rewound:player_info")
         .a(ClientboundPlayerInfoPacket.class, ClientboundPlayerInfoPacket::new)
         .b(ServerboundPlayerInfoPacket.class, ServerboundPlayerInfoPacket::new)
         .q();
      this.d.b("rewound:register").b(ServerboundRegisterPacket.class, ServerboundRegisterPacket::new).q();
   }

   private void c() {
      this.d.b("rewound:location").a(1, ClientboundLocationPacket.class, ClientboundLocationPacket::new).q();
      this.d.b("rewound:game_start").a(1, ClientboundGameStartPacket.class, ClientboundGameStartPacket::new).q();
      this.d.b("rewound:game_finish").a(1, ClientboundGameFinishPacket.class, ClientboundGameFinishPacket::new).q();
      this.d.b("rewound:game_rejoin").a(1, ClientboundGameRejoinPacket.class, ClientboundGameRejoinPacket::new).q();
      this.d.b("rewound:pit_events").a(1, ClientboundPitEventsPacket.class, ClientboundPitEventsPacket::new).q();
   }

   private void d() {
      this.b(ClientboundHelloPacket.class, clientboundHelloPacket -> this.a(true));
   }

   private void a(boolean flag) {
      if (this.i != null && this.i.g()) {
         if (!this.g.equals(this.f) || flag && !this.f.isEmpty()) {
            HashSet set = new HashSet<>(this.f);
            if (this.a(new ServerboundRegisterPacket(this.d, set))) {
               this.g = set;
            }
         }
      }
   }

   @Internal
   public RewoundPacketRegistry e() {
      return this.d;
   }

   @Internal
   public void a(String text, RewoundPacketBuffer rewoundPacketBuffer) {
      if (!this.e.isEmpty()) {
         if (this.d.d(text)) {
            if (!rewoundPacketBuffer.readBoolean()) {
               ErrorReason errorReason = ErrorReason.a(rewoundPacketBuffer.aa());
               this.a(text, errorReason);
            } else {
               ClientboundRewoundPacket clientboundRewoundPacket = this.d.b(text, rewoundPacketBuffer);
               if (!(clientboundRewoundPacket instanceof VersionedClientboundPacket) || ((VersionedClientboundPacket)clientboundRewoundPacket).I()) {
                  this.handle(clientboundRewoundPacket);
               }
            }
         }
      }
   }

   @Internal
   public void handle(ClientboundRewoundPacket clientboundRewoundPacket) {
      Collection collection = this.e.get(clientboundRewoundPacket.h());
      if (collection != null) {
         for (RewoundAPI.a a2 : (Iterable<RewoundAPI.a>)collection) {
            a2.handle(clientboundRewoundPacket);
         }
      }
   }

   @Internal
   public void a(String text, ErrorReason errorReason) {
      Collection collection = this.e.get(text);
      if (collection != null) {
         for (RewoundAPI.a a2 : (Iterable<RewoundAPI.a>)collection) {
            a2.a(errorReason);
         }
      }
   }

   @Internal
   public void a(RewoundMod rewoundMod) {
      if (this.i != null) {
         throw new IllegalStateException("Mod implementation already set");
      }

      if (rewoundMod == null) {
         throw new NullPointerException("modImplementation cannot be null");
      }

      this.i = rewoundMod;
      this.i.f();
      this.d();
   }

   @Deprecated
   public <T extends ClientboundRewoundPacket> void a(Class<T> clazz, PacketHandler<T> packetHandler) {
      this.b(clazz, packetHandler);
   }

   public <T extends ClientboundRewoundPacket> PacketSubscription<T> b(Class<T> clazz, PacketHandler<T> packetHandler) {
      if (clazz == null) {
         throw new NullPointerException("packetClass cannot be null");
      }

      if (packetHandler == null) {
         throw new NullPointerException("handler cannot be null");
      }

      RewoundAPI.a a2 = new RewoundAPI.a(packetHandler);
      this.e.computeIfAbsent(this.e().b(clazz), text -> new CopyOnWriteArrayList<>()).add(a2);
      return a2;
   }

   public void a(Class<? extends RequiredRewoundPacket> clazz) {
      if (this.f.add(this.e().b(clazz))) {
         this.a(false);
      }
   }

   public boolean a(RewoundPacket rewoundPacket) {
      if (this.i == null) {
         throw new IllegalStateException("Mod implementation not set");
      } else {
         return this.i.a(rewoundPacket);
      }
   }

   private static class a<T extends ClientboundRewoundPacket> implements PacketSubscription<T> {
      private final PacketHandler<T> j;
      private PacketErrorHandler k;

      a(PacketHandler<T> packetHandler) {
         this.j = packetHandler;
      }

      @Override
      public void a(PacketErrorHandler packetErrorHandler) {
         if (this.k != null) {
            throw new IllegalStateException("Error handler already set");
         }

         this.k = packetErrorHandler;
      }

      void handle(ClientboundRewoundPacket clientboundRewoundPacket) {
         this.j.handle((T)clientboundRewoundPacket);
      }

      void a(ErrorReason errorReason) {
         if (this.k != null) {
            this.k.b(errorReason);
         }
      }
   }
}
