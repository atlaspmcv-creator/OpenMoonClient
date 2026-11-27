import lombok.Generated;

public class WorldRenderEvent extends Event {
   private final WorldRenderEvent.a phase;

   @Generated
   public WorldRenderEvent.a getPhase() {
      return this.phase;
   }

   @Generated
   public WorldRenderEvent(WorldRenderEvent.a a2) {
      this.phase = a2;
   }

   public enum a {
      PRE,
      POST;
   }
}
