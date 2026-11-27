import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import org.jetbrains.annotations.ApiStatus.Internal;

public class ClientboundPartyInfoPacket extends VersionedClientboundPacket {
   private static final int F = 2;
   private boolean G;
   private Map<UUID, ClientboundPartyInfoPacket.PartyMember> H;

   @Internal
   public ClientboundPartyInfoPacket(int value, boolean flag, Map<UUID, ClientboundPartyInfoPacket.PartyMember> map) {
      super(value);
      if (value > 2) {
         throw new IllegalArgumentException("Version " + value + " is greater than the current version 2");
      }

      this.G = flag;
      this.H = map;
   }

   @Internal
   public ClientboundPartyInfoPacket(RewoundPacketBuffer rewoundPacketBuffer) {
      super(rewoundPacketBuffer);
   }

   @Override
   protected boolean b(RewoundPacketBuffer rewoundPacketBuffer) {
      if (!super.b(rewoundPacketBuffer)) {
         return false;
      }

      this.G = rewoundPacketBuffer.readBoolean();
      if (!this.G) {
         this.H = Collections.emptyMap();
         return true;
      }

      int value = rewoundPacketBuffer.aa();
      HashMap map = new HashMap(value);

      for (int value2 = 0; value2 < value; value2++) {
         ClientboundPartyInfoPacket.PartyMember partyMember = new ClientboundPartyInfoPacket.PartyMember(rewoundPacketBuffer);
         map.put(partyMember.B(), partyMember);
      }

      this.H = Collections.unmodifiableMap(map);
      return true;
   }

   @Override
   public void a(RewoundPacketBuffer rewoundPacketBuffer) {
      super.a(rewoundPacketBuffer);
      if (this.version == 1) {
         Optional optional = this.v();
         if (!optional.isPresent()) {
            rewoundPacketBuffer.c(false);
         } else {
            rewoundPacketBuffer.c(true);
            rewoundPacketBuffer.a((UUID)optional.get());
            Set set = this.w();
            rewoundPacketBuffer.b(set.size());

            for (UUID uUID : (Iterable<UUID>)set) {
               rewoundPacketBuffer.a(uUID);
            }
         }
      } else {
         rewoundPacketBuffer.c(this.G);
         if (this.G) {
            rewoundPacketBuffer.b(this.H.size());

            for (ClientboundPartyInfoPacket.PartyMember partyMember : this.H.values()) {
               partyMember.a(rewoundPacketBuffer);
            }
         }
      }
   }

   @Override
   protected int t() {
      return 2;
   }

   public boolean u() {
      return this.G;
   }

   public Optional<UUID> v() {
      return !this.G
         ? Optional.empty()
         : this.H
            .values()
            .stream()
            .filter(partyMember -> partyMember.C() == ClientboundPartyInfoPacket.PartyRole.LEADER)
            .map(ClientboundPartyInfoPacket.PartyMember::B)
            .findFirst();
   }

   public Set<UUID> w() {
      return this.H.keySet();
   }

   public Map<UUID, ClientboundPartyInfoPacket.PartyMember> A() {
      return this.H;
   }

   @Override
   public String toString() {
      return "ClientboundPartyInfoPacket{inParty=" + this.G + ", memberMap=" + this.H + "} " + super.toString();
   }

   public static class PartyMember {
      private final UUID I;
      private final ClientboundPartyInfoPacket.PartyRole J;

      @Internal
      public PartyMember(UUID uUID, ClientboundPartyInfoPacket.PartyRole partyRole) {
         this.I = uUID;
         this.J = partyRole;
      }

      @Internal
      PartyMember(RewoundPacketBuffer rewoundPacketBuffer) {
         this.I = rewoundPacketBuffer.ac();
         this.J = ClientboundPartyInfoPacket.PartyRole.VALUES[rewoundPacketBuffer.aa()];
      }

      void a(RewoundPacketBuffer rewoundPacketBuffer) {
         rewoundPacketBuffer.a(this.I);
         rewoundPacketBuffer.b(this.J.ordinal());
      }

      public UUID B() {
         return this.I;
      }

      public ClientboundPartyInfoPacket.PartyRole C() {
         return this.J;
      }

      @Override
      public String toString() {
         return "PartyMember{uuid=" + this.I + ", role=" + this.J + "}";
      }
   }

   public enum PartyRole {
      LEADER,
      MOD,
      MEMBER;

      private static final ClientboundPartyInfoPacket.PartyRole[] VALUES = values();
   }
}
