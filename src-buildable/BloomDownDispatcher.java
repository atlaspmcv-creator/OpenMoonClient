import lombok.Generated;

public class BloomDownDispatcher extends BloomDispatcher {
   private final ShaderDefinition definition = ShaderDefinition.builder().setAttributes("kawase").setVertex("kawase_down").setFragment("bloom_down").build();

   @Generated
   @Override
   public ShaderDefinition getDefinition() {
      return this.definition;
   }
}
