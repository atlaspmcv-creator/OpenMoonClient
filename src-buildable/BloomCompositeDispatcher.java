import lombok.Generated;

public class BloomCompositeDispatcher extends BloomDispatcher {
   private final ShaderDefinition shaderDefinition = ShaderDefinition.uZ().aI("kawase").aK("kawase_down").aJ("bloom_composite").vg();

   @Generated
   @Override
   public ShaderDefinition getDefinition() {
      return this.shaderDefinition;
   }
}
