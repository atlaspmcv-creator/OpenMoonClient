import lombok.Generated;

public class GlowDownDispatcher extends KawaseDispatcher {
   private final ShaderDefinition definition = ShaderDefinition.builder().setAttributes("kawase").setVertex("glow_down").setFragment("glow_down").build();

   @Override
   protected void updateUniforms() {
   }

   @Generated
   @Override
   public ShaderDefinition getDefinition() {
      return this.definition;
   }
}
