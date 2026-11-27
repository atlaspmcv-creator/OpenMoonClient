import lombok.Generated;

public class KawaseDownDispatcher extends KawaseDispatcher {
   private final ShaderDefinition definition = ShaderDefinition.uZ().aI("kawase").aK("kawase_down").aJ("kawase_down").vg();

   @Override
   protected void updateUniforms() {
   }

   @Generated
   @Override
   public ShaderDefinition getDefinition() {
      return this.definition;
   }
}
