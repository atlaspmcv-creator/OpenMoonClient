import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import java.util.stream.Collectors;
import org.jetbrains.annotations.ApiStatus.Internal;

@Internal
public class RewoundPacketRegistry {
   private final Map<String, RewoundPacketRegistry.Registration> o = new ConcurrentHashMap<>();
   private final Map<Class<? extends RewoundPacket>, String> p = new ConcurrentHashMap<>();

   private void a(
      String text,
      int value,
      Class<? extends ClientboundRewoundPacket> clazz,
      Function<RewoundPacketBuffer, ? extends ClientboundRewoundPacket> function,
      Class<? extends RewoundPacket> clazz2,
      Function<RewoundPacketBuffer, ? extends RewoundPacket> function2
   ) {
      this.o.put(text, new RewoundPacketRegistry.Registration(value, clazz, function, clazz2, function2));
      if (clazz != null) {
         this.p.put(clazz, text);
      }

      if (clazz2 != null) {
         this.p.put(clazz2, text);
      }
   }

   public RewoundPacketRegistry.RegistrationBuilder b(String text) {
      return new RewoundPacketRegistry.RegistrationBuilder(this, text);
   }

   private RewoundPacketRegistry.Registration c(String text) {
      RewoundPacketRegistry.Registration registration = this.o.get(text);
      if (registration == null) {
         throw new IllegalArgumentException("Unknown packet identifier: " + text);
      } else {
         return registration;
      }
   }

   Collection<RewoundPacketRegistry.Registration> j() {
      return this.o.values();
   }

   public ClientboundRewoundPacket b(String text, RewoundPacketBuffer rewoundPacketBuffer) {
      return this.c(text).v.apply(rewoundPacketBuffer);
   }

   public RewoundPacket c(String text, RewoundPacketBuffer rewoundPacketBuffer) {
      return this.c(text).B.apply(rewoundPacketBuffer);
   }

   public boolean d(String text) {
      return this.o.containsKey(text);
   }

   public String b(Class<? extends RewoundPacket> clazz) {
      return this.p.get(clazz);
   }

   public Set<String> k() {
      return Collections.unmodifiableSet(this.o.keySet());
   }

   public Set<String> l() {
      return Collections.unmodifiableSet(
         this.o.values().stream().filter(registration -> registration.o() != null).map(registration2 -> this.p.get(registration2.o())).collect(Collectors.toSet())
      );
   }

   public Set<String> m() {
      return Collections.unmodifiableSet(
         this.o.values().stream().filter(registration -> registration.p() != null).map(registration2 -> this.p.get(registration2.p())).collect(Collectors.toSet())
      );
   }

   public Map<String, Integer> a(Set<String> set) {
      return set.stream().filter(this::d).filter(text -> this.c(text).n() > 0).collect(Collectors.toMap(Function.identity(), text2 -> this.c(text2).n()));
   }

   static final class Registration {
      private final int version;
      private final Class<? extends ClientboundRewoundPacket> u;
      private final Function<RewoundPacketBuffer, ? extends ClientboundRewoundPacket> v;
      private final Class<? extends RewoundPacket> A;
      private final Function<RewoundPacketBuffer, ? extends RewoundPacket> B;

      public Registration(
         int value,
         Class<? extends ClientboundRewoundPacket> clazz,
         Function<RewoundPacketBuffer, ? extends ClientboundRewoundPacket> function,
         Class<? extends RewoundPacket> clazz2,
         Function<RewoundPacketBuffer, ? extends RewoundPacket> function2
      ) {
         this.version = value;
         this.u = clazz;
         this.v = function;
         this.A = clazz2;
         this.B = function2;
      }

      int n() {
         return this.version;
      }

      Class<? extends ClientboundRewoundPacket> o() {
         return this.u;
      }

      Class<? extends RewoundPacket> p() {
         return this.A;
      }

      @Override
      public String toString() {
         return "Registration{clientboundClazz=" + this.u + ", serverboundClazz=" + this.A + "}";
      }
   }

   public static final class RegistrationBuilder {
      private final RewoundPacketRegistry C;
      private final String D;
      private Class<? extends ClientboundRewoundPacket> u;
      private Function<RewoundPacketBuffer, ? extends ClientboundRewoundPacket> v;
      private Class<? extends RewoundPacket> A;
      private Function<RewoundPacketBuffer, ? extends RewoundPacket> B;
      private int version = 0;

      RegistrationBuilder(RewoundPacketRegistry rewoundPacketRegistry, String text) {
         this.C = rewoundPacketRegistry;
         this.D = text;
      }

      public <T extends ClientboundRewoundPacket> RewoundPacketRegistry.RegistrationBuilder a(int value, Class<T> clazz, Function<RewoundPacketBuffer, T> function) {
         this.version = value;
         this.u = clazz;
         this.v = function;
         return this;
      }

      public <T extends ClientboundRewoundPacket> RewoundPacketRegistry.RegistrationBuilder a(Class<T> clazz, Function<RewoundPacketBuffer, T> function) {
         this.u = clazz;
         this.v = function;
         return this;
      }

      public <T extends RewoundPacket> RewoundPacketRegistry.RegistrationBuilder b(Class<T> clazz, Function<RewoundPacketBuffer, T> function) {
         this.A = clazz;
         this.B = function;
         return this;
      }

      public void q() {
         this.C.a(this.D, this.version, this.u, this.v, this.A, this.B);
      }
   }
}
