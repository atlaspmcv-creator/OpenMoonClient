import lombok.Generated;

public class BloomUpDispatcher extends BloomDispatcher {
   private final ShaderDefinition shaderDefinition = ShaderDefinition.builder().setAttributes("kawase").setVertex("kawase_down").setFragment("bloom_up").build();

   @Generated
   @Override
   public ShaderDefinition getDefinition() {
      return this.shaderDefinition;
   }
}
