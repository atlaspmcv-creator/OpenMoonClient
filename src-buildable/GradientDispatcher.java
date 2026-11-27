import lombok.Generated;

public class GradientDispatcher extends ShaderDispatcher {
   private final ShaderDefinition definition = ShaderDefinition.uZ().g(GradientRect.class).aI("gradient").aK("gradient").aJ("gradient").vg();

   @Override
   protected void setupUniforms() {
   }

   @Override
   protected void updateUniforms() {
   }

   @Generated
   @Override
   public ShaderDefinition getDefinition() {
      return this.definition;
   }
}
