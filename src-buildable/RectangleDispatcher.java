import lombok.Generated;

public class RectangleDispatcher extends ShaderDispatcher {
   private final ShaderDefinition shaderDefinition = ShaderDefinition.uZ().g(Rect.class).aI("rectangle").aK("rectangle").aJ("rectangle").vg();

   @Override
   protected void setupUniforms() {
   }

   @Override
   protected void updateUniforms() {
   }

   @Generated
   @Override
   public ShaderDefinition getDefinition() {
      return this.shaderDefinition;
   }
}
