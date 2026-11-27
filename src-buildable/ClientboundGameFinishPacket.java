import org.jetbrains.annotations.ApiStatus.Internal;

public class ClientboundGameFinishPacket extends ClientboundGameEventPacket {
   public static final int aa = 1;
   private ClientboundGameFinishPacket.Outcome ab;
   private int ac;

   @Internal
   public ClientboundGameFinishPacket(String text, String text2, String text3, String text4, ClientboundGameFinishPacket.Outcome outcome, int value) {
      super(1, text, text2, text3, text4);
      this.ab = outcome;
      this.ac = value;
   }

   @Internal
   public ClientboundGameFinishPacket(RewoundPacketBuffer rewoundPacketBuffer) {
      super(rewoundPacketBuffer);
   }

   @Override
   protected boolean b(RewoundPacketBuffer rewoundPacketBuffer) {
      if (!super.b(rewoundPacketBuffer)) {
         return false;
      }

      this.ab = ClientboundGameFinishPacket.Outcome.getById(rewoundPacketBuffer.aa());
      this.ac = rewoundPacketBuffer.aa();
      return true;
   }

   @Override
   public void a(RewoundPacketBuffer rewoundPacketBuffer) {
      super.a(rewoundPacketBuffer);
      rewoundPacketBuffer.b(this.ab.getId());
      rewoundPacketBuffer.b(this.ac);
   }

   @Override
   protected int t() {
      return 1;
   }

   public ClientboundGameFinishPacket.Outcome O() {
      return this.ab;
   }

   public int P() {
      return this.ac;
   }

   @Override
   public String toString() {
      return "ClientboundGameFinishPacket{outcome=" + this.ab + ", secondsPlayed=" + this.ac + "} " + super.toString();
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
