import lombok.Generated;

public class GlowDownDispatcher extends KawaseDispatcher {
   private final ShaderDefinition definition = ShaderDefinition.uZ().aI("kawase").aK("glow_down").aJ("glow_down").vg();

   @Override
   protected void updateUniforms() {
   }

   @Generated
   @Override
   public ShaderDefinition getDefinition() {
      return this.definition;
   }
}
