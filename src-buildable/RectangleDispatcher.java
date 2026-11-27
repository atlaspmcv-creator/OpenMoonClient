import lombok.Generated;

public class RectangleDispatcher extends ShaderDispatcher {
   private final ShaderDefinition shaderDefinition = ShaderDefinition.builder().setCommandClass(Rect.class).setAttributes("rectangle").setVertex("rectangle").setFragment("rectangle").build();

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
