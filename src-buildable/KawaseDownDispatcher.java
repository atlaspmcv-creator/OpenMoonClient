import lombok.Generated;

public class KawaseDownDispatcher extends KawaseDispatcher {
   private final ShaderDefinition definition = ShaderDefinition.builder().setAttributes("kawase").setVertex("kawase_down").setFragment("kawase_down").build();

   @Override
   protected void updateUniforms() {
   }

   @Generated
   @Override
   public ShaderDefinition getDefinition() {
      return this.definition;
   }
}
