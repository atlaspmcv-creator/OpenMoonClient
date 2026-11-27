import lombok.Generated;

public class TickEvent extends Event {
   private final TickEvent.a phase;
   private int count;

   public TickEvent(TickEvent.a a2) {
      this.phase = a2;
   }

   public void increment() {
      this.count++;
   }

   public boolean decrement() {
      return this.count-- > 0;
   }

   @Generated
   public TickEvent.a getPhase() {
      return this.phase;
   }

   @Generated
   public int getCount() {
      return this.count;
   }

   public enum a {
      PRE,
      POST;
   }
}
