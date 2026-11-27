import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.ApiStatus.Internal;

public class ClientboundPitEventsPacket extends VersionedClientboundPacket implements RequiredRewoundPacket {
   public static final int packetVersion = 1;
   @Nullable
   private ClientboundPitEventsPacket.PitEvent currentEvent;
   private List<ClientboundPitEventsPacket.PitEvent> upcomingEvents;

   @Internal
   public ClientboundPitEventsPacket(@Nullable ClientboundPitEventsPacket.PitEvent pitEvent, List<ClientboundPitEventsPacket.PitEvent> list) {
      super(1);
      this.currentEvent = pitEvent;
      this.upcomingEvents = Collections.unmodifiableList(new ArrayList<>(list));
   }

   @Internal
   public ClientboundPitEventsPacket(RewoundPacketBuffer rewoundPacketBuffer) {
      super(rewoundPacketBuffer);
   }

   @Override
   protected boolean read(RewoundPacketBuffer rewoundPacketBuffer) {
      if (!super.read(rewoundPacketBuffer)) {
         return false;
      }

      this.currentEvent = rewoundPacketBuffer.readNullable(ClientboundPitEventsPacket.PitEvent::readFull);
      int value = rewoundPacketBuffer.readVarInt();
      ArrayList list = new ArrayList(Math.max(0, Math.min(value, 16)));

      for (int value2 = 0; value2 < value; value2++) {
         list.add(ClientboundPitEventsPacket.PitEvent.readPartial(rewoundPacketBuffer));
      }

      this.upcomingEvents = Collections.unmodifiableList(list);
      return true;
   }

   @Override
   public void write(RewoundPacketBuffer rewoundPacketBuffer) {
      super.write(rewoundPacketBuffer);
      rewoundPacketBuffer.writeNullable(this.currentEvent, (rewoundPacketBuffer2, pitEvent) -> pitEvent.writeFull(rewoundPacketBuffer2));
      rewoundPacketBuffer.writeVarInt(this.upcomingEvents.size());

      for (ClientboundPitEventsPacket.PitEvent pitEvent2 : this.upcomingEvents) {
         pitEvent2.writePartial(rewoundPacketBuffer);
      }
   }

   @Override
   protected int getProtocolVersion() {
      return 1;
   }

   public Optional<ClientboundPitEventsPacket.PitEvent> T() {
      return Optional.ofNullable(this.currentEvent);
   }

   public List<ClientboundPitEventsPacket.PitEvent> U() {
      return this.upcomingEvents;
   }

   public Optional<ClientboundPitEventsPacket.PitEvent> findEvent(boolean flag) {
      for (ClientboundPitEventsPacket.PitEvent pitEvent : this.upcomingEvents) {
         if (pitEvent.W() == flag) {
            return Optional.of(pitEvent);
         }
      }

      return Optional.empty();
   }

   @Override
   public String toString() {
      return "ClientboundPitEventsPacket{current=" + this.currentEvent + ", upcoming=" + this.upcomingEvents + "} " + super.toString();
   }

   public static final class PitEvent {
      private final String id;
      private final String name;
      private final boolean major;
      private final long startTime;
      private final long endTime;

      public PitEvent(String text, String text2, boolean flag, long longValue, long longValue2) {
         this.id = text;
         this.name = text2;
         this.major = flag;
         this.startTime = longValue;
         this.endTime = longValue2;
      }

      static ClientboundPitEventsPacket.PitEvent readFull(RewoundPacketBuffer rewoundPacketBuffer) {
         String text = rewoundPacketBuffer.readString();
         String text2 = rewoundPacketBuffer.readString();
         boolean flag = rewoundPacketBuffer.readBoolean();
         long longValue = rewoundPacketBuffer.readLong();
         long longValue2 = rewoundPacketBuffer.readLong();
         return new ClientboundPitEventsPacket.PitEvent(text, text2, flag, longValue, longValue2);
      }

      static ClientboundPitEventsPacket.PitEvent readPartial(RewoundPacketBuffer rewoundPacketBuffer) {
         String text = rewoundPacketBuffer.readString();
         String text2 = rewoundPacketBuffer.readString();
         boolean flag = rewoundPacketBuffer.readBoolean();
         long longValue = rewoundPacketBuffer.readLong();
         return new ClientboundPitEventsPacket.PitEvent(text, text2, flag, longValue, 0L);
      }

      void writeFull(RewoundPacketBuffer rewoundPacketBuffer) {
         this.writePartial(rewoundPacketBuffer);
         rewoundPacketBuffer.writeLong(this.endTime);
      }

      void writePartial(RewoundPacketBuffer rewoundPacketBuffer) {
         rewoundPacketBuffer.writeString(this.id);
         rewoundPacketBuffer.writeString(this.name);
         rewoundPacketBuffer.writeBoolean(this.major);
         rewoundPacketBuffer.writeLong(this.startTime);
      }

      public String V() {
         return this.id;
      }

      public String getName() {
         return this.name;
      }

      public boolean W() {
         return this.major;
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
            return this.major == pitEvent.major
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
         return Objects.hash(this.id, this.name, this.major, this.startTime, this.endTime);
      }

      @Override
      public String toString() {
         return "PitEvent{id='"
            + this.id
            + "', name='"
            + this.name
            + "', major="
            + this.major
            + ", startTime="
            + this.startTime
            + ", endTime="
            + this.endTime
            + "}";
      }
   }
}
