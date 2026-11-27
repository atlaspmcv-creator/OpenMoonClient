import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.ApiStatus.Internal;

public class ClientboundPitEventsPacket extends VersionedClientboundPacket implements RequiredRewoundPacket {
   public static final int ai = 1;
   @Nullable
   private ClientboundPitEventsPacket.PitEvent aj;
   private List<ClientboundPitEventsPacket.PitEvent> ak;

   @Internal
   public ClientboundPitEventsPacket(@Nullable ClientboundPitEventsPacket.PitEvent pitEvent, List<ClientboundPitEventsPacket.PitEvent> list) {
      super(1);
      this.aj = pitEvent;
      this.ak = Collections.unmodifiableList(new ArrayList<>(list));
   }

   @Internal
   public ClientboundPitEventsPacket(RewoundPacketBuffer rewoundPacketBuffer) {
      super(rewoundPacketBuffer);
   }

   @Override
   protected boolean b(RewoundPacketBuffer rewoundPacketBuffer) {
      if (!super.b(rewoundPacketBuffer)) {
         return false;
      }

      this.aj = rewoundPacketBuffer.b(ClientboundPitEventsPacket.PitEvent::c);
      int value = rewoundPacketBuffer.aa();
      ArrayList list = new ArrayList(Math.max(0, Math.min(value, 16)));

      for (int value2 = 0; value2 < value; value2++) {
         list.add(ClientboundPitEventsPacket.PitEvent.d(rewoundPacketBuffer));
      }

      this.ak = Collections.unmodifiableList(list);
      return true;
   }

   @Override
   public void a(RewoundPacketBuffer rewoundPacketBuffer) {
      super.a(rewoundPacketBuffer);
      rewoundPacketBuffer.a(this.aj, (rewoundPacketBuffer2, pitEvent) -> pitEvent.e(rewoundPacketBuffer2));
      rewoundPacketBuffer.b(this.ak.size());

      for (ClientboundPitEventsPacket.PitEvent pitEvent2 : this.ak) {
         pitEvent2.f(rewoundPacketBuffer);
      }
   }

   @Override
   protected int t() {
      return 1;
   }

   public Optional<ClientboundPitEventsPacket.PitEvent> T() {
      return Optional.ofNullable(this.aj);
   }

   public List<ClientboundPitEventsPacket.PitEvent> U() {
      return this.ak;
   }

   public Optional<ClientboundPitEventsPacket.PitEvent> b(boolean flag) {
      for (ClientboundPitEventsPacket.PitEvent pitEvent : this.ak) {
         if (pitEvent.W() == flag) {
            return Optional.of(pitEvent);
         }
      }

      return Optional.empty();
   }

   @Override
   public String toString() {
      return "ClientboundPitEventsPacket{current=" + this.aj + ", upcoming=" + this.ak + "} " + super.toString();
   }

   public static final class PitEvent {
      private final String id;
      private final String name;
      private final boolean al;
      private final long startTime;
      private final long endTime;

      public PitEvent(String text, String text2, boolean flag, long longValue, long longValue2) {
         this.id = text;
         this.name = text2;
         this.al = flag;
         this.startTime = longValue;
         this.endTime = longValue2;
      }

      static ClientboundPitEventsPacket.PitEvent c(RewoundPacketBuffer rewoundPacketBuffer) {
         String text = rewoundPacketBuffer.ab();
         String text2 = rewoundPacketBuffer.ab();
         boolean flag = rewoundPacketBuffer.readBoolean();
         long longValue = rewoundPacketBuffer.readLong();
         long longValue2 = rewoundPacketBuffer.readLong();
         return new ClientboundPitEventsPacket.PitEvent(text, text2, flag, longValue, longValue2);
      }

      static ClientboundPitEventsPacket.PitEvent d(RewoundPacketBuffer rewoundPacketBuffer) {
         String text = rewoundPacketBuffer.ab();
         String text2 = rewoundPacketBuffer.ab();
         boolean flag = rewoundPacketBuffer.readBoolean();
         long longValue = rewoundPacketBuffer.readLong();
         return new ClientboundPitEventsPacket.PitEvent(text, text2, flag, longValue, 0L);
      }

      void e(RewoundPacketBuffer rewoundPacketBuffer) {
         this.f(rewoundPacketBuffer);
         rewoundPacketBuffer.a(this.endTime);
      }

      void f(RewoundPacketBuffer rewoundPacketBuffer) {
         rewoundPacketBuffer.g(this.id);
         rewoundPacketBuffer.g(this.name);
         rewoundPacketBuffer.c(this.al);
         rewoundPacketBuffer.a(this.startTime);
      }

      public String V() {
         return this.id;
      }

      public String getName() {
         return this.name;
      }

      public boolean W() {
         return this.al;
      }

      public long X() {
         return this.startTime;
      }

      public long Y() {
         return this.endTime;
      }

      @Override
      public boolean equals(Object object) {
         if (this == object) {
            return true;
         } else if (object != null && this.getClass() == object.getClass()) {
            ClientboundPitEventsPacket.PitEvent pitEvent = (ClientboundPitEventsPacket.PitEvent)object;
            return this.al == pitEvent.al
               && this.startTime == pitEvent.startTime
               && this.endTime == pitEvent.endTime
               && Objects.equals(this.id, pitEvent.id)
               && Objects.equals(this.name, pitEvent.name);
         } else {
            return false;
         }
      }

      @Override
      public int hashCode() {
         return Objects.hash(this.id, this.name, this.al, this.startTime, this.endTime);
      }

      @Override
      public String toString() {
         return "PitEvent{id='"
            + this.id
            + "', name='"
            + this.name
            + "', major="
            + this.al
            + ", startTime="
            + this.startTime
            + ", endTime="
            + this.endTime
            + "}";
      }
   }
}
