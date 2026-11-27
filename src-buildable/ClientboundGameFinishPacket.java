import org.jetbrains.annotations.ApiStatus.Internal;

public class ClientboundGameFinishPacket extends ClientboundGameEventPacket {
   public static final int packetId = 1;
   private ClientboundGameFinishPacket.Outcome outcome;
   private int secondsPlayed;

   @Internal
   public ClientboundGameFinishPacket(String text, String text2, String text3, String text4, ClientboundGameFinishPacket.Outcome outcome, int value) {
      super(1, text, text2, text3, text4);
      this.outcome = outcome;
      this.secondsPlayed = value;
   }

   @Internal
   public ClientboundGameFinishPacket(RewoundPacketBuffer rewoundPacketBuffer) {
      super(rewoundPacketBuffer);
   }

   @Override
   protected boolean read(RewoundPacketBuffer rewoundPacketBuffer) {
      if (!super.read(rewoundPacketBuffer)) {
         return false;
      }

      this.outcome = ClientboundGameFinishPacket.Outcome.getById(rewoundPacketBuffer.readVarInt());
      this.secondsPlayed = rewoundPacketBuffer.readVarInt();
      return true;
   }

   @Override
   public void write(RewoundPacketBuffer rewoundPacketBuffer) {
      super.write(rewoundPacketBuffer);
      rewoundPacketBuffer.writeVarInt(this.outcome.getId());
      rewoundPacketBuffer.writeVarInt(this.secondsPlayed);
   }

   @Override
   protected int getProtocolVersion() {
      return 1;
   }

   public ClientboundGameFinishPacket.Outcome O() {
      return this.outcome;
   }

   public int P() {
      return this.secondsPlayed;
   }

   @Override
   public String toString() {
      return "ClientboundGameFinishPacket{outcome=" + this.outcome + ", secondsPlayed=" + this.secondsPlayed + "} " + super.toString();
   }

   public enum Outcome {
      WIN(0),
      LOSS(1),
      DRAW(2),
      CANCELLED(3),
      UNKNOWN(-1);

      private final int id;

      Outcome(int value) {
         this.id = value;
      }

      public int getId() {
         return this.id;
      }

      static ClientboundGameFinishPacket.Outcome getById(int value) {
         for (ClientboundGameFinishPacket.Outcome outcome : values()) {
            if (outcome.id == value) {
               return outcome;
            }
         }

         return UNKNOWN;
      }
   }
}
