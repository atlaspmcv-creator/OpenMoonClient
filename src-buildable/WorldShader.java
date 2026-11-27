import lombok.Generated;

public class WorldShader extends ShaderDispatcher {
   private final ShaderDefinition shaderDefinition = ShaderDefinition.builder().setCommandClass(Rect.class).setAttributes("world").setVertex("world").setFragment("world").build();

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
