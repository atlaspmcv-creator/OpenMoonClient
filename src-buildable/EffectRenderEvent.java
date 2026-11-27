import lombok.Generated;

public class EffectRenderEvent extends Event {
   private final boolean darkBackground;

   @Generated
   public boolean isDarkBackground() {
      return this.darkBackground;
   }

   @Generated
   public EffectRenderEvent(boolean flag) {
      this.darkBackground = flag;
   }
}
