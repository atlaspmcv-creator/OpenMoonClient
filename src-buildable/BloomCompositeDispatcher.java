import lombok.Generated;

public class BloomCompositeDispatcher extends BloomDispatcher {
   private final ShaderDefinition shaderDefinition = ShaderDefinition.builder().setAttributes("kawase").setVertex("kawase_down").setFragment("bloom_composite").build();

   @Generated
   @Override
   public ShaderDefinition getDefinition() {
      return this.shaderDefinition;
   }
}
