import lombok.Generated;

public class OverlayRenderEvent extends CancellableEvent {
   private final OverlayRenderEvent.Phase phase;

   @Generated
   public OverlayRenderEvent(OverlayRenderEvent.Phase phase) {
      this.phase = phase;
   }

   @Generated
   public OverlayRenderEvent.Phase getPhase() {
      return this.phase;
   }

   public enum Phase {
      PRE,
      POST;
   }
}
