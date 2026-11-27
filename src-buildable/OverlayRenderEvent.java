import lombok.Generated;

public class OverlayRenderEvent extends CancellableEvent {
   private final OverlayRenderEvent.Phase dH;

   @Generated
   public OverlayRenderEvent(OverlayRenderEvent.Phase phase) {
      this.dH = phase;
   }

   @Generated
   public OverlayRenderEvent.Phase dE() {
      return this.dH;
   }

   public enum Phase {
      PRE,
      POST;
   }
}
