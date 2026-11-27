import lombok.Generated;

public class RenderTickEvent extends Event {
   private final RenderTickEvent.Phase phase;

   @Generated
   public RenderTickEvent.Phase getPhase() {
      return this.phase;
   }

   @Generated
   public RenderTickEvent(RenderTickEvent.Phase phase2) {
      this.phase = phase2;
   }

   public enum Phase {
      PRE,
      POST;
   }
}
