import lombok.Generated;

public class GradientDispatcher extends ShaderDispatcher {
   private final ShaderDefinition definition = ShaderDefinition.builder().setCommandClass(GradientRect.class).setAttributes("gradient").setVertex("gradient").setFragment("gradient").build();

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
