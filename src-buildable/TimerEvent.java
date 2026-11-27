import lombok.Generated;

public class TimerEvent extends Event {
   private int extraTicks;
   private double pauseTicks;
   private double originalPauseTicks;

   public TimerEvent(double doubleValue) {
      this.originalPauseTicks = doubleValue;
   }

   @Generated
   public int getExtraTicks() {
      return this.extraTicks;
   }

   @Generated
   public double getPauseTicks() {
      return this.pauseTicks;
   }

   @Generated
   public double getOriginalPauseTicks() {
      return this.originalPauseTicks;
   }

   @Generated
   public TimerEvent setExtraTicks(int value) {
      this.extraTicks = value;
      return this;
   }

   @Generated
   public TimerEvent setPauseTicks(double doubleValue) {
      this.pauseTicks = doubleValue;
      return this;
   }

   @Generated
   public TimerEvent setOriginalPauseTicks(double doubleValue) {
      this.originalPauseTicks = doubleValue;
      return this;
   }
}
