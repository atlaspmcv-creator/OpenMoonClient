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
   private final Map<String, RewoundPacketRegistry.Registration> registrations = new ConcurrentHashMap<>();
   private final Map<Class<? extends RewoundPacket>, String> namesByClass = new ConcurrentHashMap<>();

   private void register(
      String text,
      int value,
      Class<? extends ClientboundRewoundPacket> clazz,
      Function<RewoundPacketBuffer, ? extends ClientboundRewoundPacket> function,
      Class<? extends RewoundPacket> clazz2,
      Function<RewoundPacketBuffer, ? extends RewoundPacket> function2
   ) {
      this.registrations.put(text, new RewoundPacketRegistry.Registration(value, clazz, function, clazz2, function2));
      if (clazz != null) {
         this.namesByClass.put(clazz, text);
      }

      if (clazz2 != null) {
         this.namesByClass.put(clazz2, text);
      }
   }

   public RewoundPacketRegistry.RegistrationBuilder registrationBuilder(String text) {
      return new RewoundPacketRegistry.RegistrationBuilder(this, text);
   }

   private RewoundPacketRegistry.Registration registration(String text) {
      RewoundPacketRegistry.Registration registration = this.registrations.get(text);
      if (registration == null) {
         throw new IllegalArgumentException("Unknown packet identifier: " + text);
      } else {
         return registration;
      }
   }

   Collection<RewoundPacketRegistry.Registration> allRegistrations() {
      return this.registrations.values();
   }

   public ClientboundRewoundPacket createClientbound(String text, RewoundPacketBuffer rewoundPacketBuffer) {
      return this.registration(text).clientboundFactory.apply(rewoundPacketBuffer);
   }

   public RewoundPacket createServerbound(String text, RewoundPacketBuffer rewoundPacketBuffer) {
      return this.registration(text).B.apply(rewoundPacketBuffer);
   }

   public boolean contains(String text) {
      return this.registrations.containsKey(text);
   }

   public String nameFor(Class<? extends RewoundPacket> clazz) {
      return this.namesByClass.get(clazz);
   }

   public Set<String> packetNames() {
      return Collections.unmodifiableSet(this.registrations.keySet());
   }

   public Set<String> clientboundPacketNames() {
      return Collections.unmodifiableSet(
         this.registrations.values().stream().filter(registration -> registration.getClientboundClass() != null).map(registration2 -> this.namesByClass.get(registration2.getClientboundClass())).collect(Collectors.toSet())
      );
   }

   public Set<String> serverboundPacketNames() {
      return Collections.unmodifiableSet(
         this.registrations.values().stream().filter(registration -> registration.getServerboundClass() != null).map(registration2 -> this.namesByClass.get(registration2.getServerboundClass())).collect(Collectors.toSet())
      );
   }

   public Map<String, Integer> versionMapFor(Set<String> set) {
      return set.stream().filter(this::contains).filter(text -> this.registration(text).getVersion() > 0).collect(Collectors.toMap(Function.identity(), text2 -> this.registration(text2).getVersion()));
   }

   static final class Registration {
      private final int version;
      private final Class<? extends ClientboundRewoundPacket> clientboundClass;
      private final Function<RewoundPacketBuffer, ? extends ClientboundRewoundPacket> clientboundFactory;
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
         this.clientboundClass = clazz;
         this.clientboundFactory = function;
         this.A = clazz2;
         this.B = function2;
      }

      int getVersion() {
         return this.version;
      }

      Class<? extends ClientboundRewoundPacket> getClientboundClass() {
         return this.clientboundClass;
      }

      Class<? extends RewoundPacket> getServerboundClass() {
         return this.A;
      }

      @Override
      public String toString() {
         return "Registration{clientboundClazz=" + this.clientboundClass + ", serverboundClazz=" + this.A + "}";
      }
   }

   public static final class RegistrationBuilder {
      private final RewoundPacketRegistry C;
      private final String D;
      private Class<? extends ClientboundRewoundPacket> clientboundClass;
      private Function<RewoundPacketBuffer, ? extends ClientboundRewoundPacket> clientboundFactory;
      private Class<? extends RewoundPacket> A;
      private Function<RewoundPacketBuffer, ? extends RewoundPacket> B;
      private int version = 0;

      RegistrationBuilder(RewoundPacketRegistry rewoundPacketRegistry, String text) {
         this.C = rewoundPacketRegistry;
         this.D = text;
      }

      public <T extends ClientboundRewoundPacket> RewoundPacketRegistry.RegistrationBuilder versionedClientbound(int value, Class<T> clazz, Function<RewoundPacketBuffer, T> function) {
         this.version = value;
         this.clientboundClass = clazz;
         this.clientboundFactory = function;
         return this;
      }

      public <T extends ClientboundRewoundPacket> RewoundPacketRegistry.RegistrationBuilder clientbound(Class<T> clazz, Function<RewoundPacketBuffer, T> function) {
         this.clientboundClass = clazz;
         this.clientboundFactory = function;
         return this;
      }

      public <T extends RewoundPacket> RewoundPacketRegistry.RegistrationBuilder serverbound(Class<T> clazz, Function<RewoundPacketBuffer, T> function) {
         this.A = clazz;
         this.B = function;
         return this;
      }

      public void register() {
         this.C.register(this.D, this.version, this.clientboundClass, this.clientboundFactory, this.A, this.B);
      }
   }
}
