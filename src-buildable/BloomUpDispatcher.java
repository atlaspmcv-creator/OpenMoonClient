import lombok.Generated;

public class BloomUpDispatcher extends BloomDispatcher {
   private final ShaderDefinition shaderDefinition = ShaderDefinition.uZ().aI("kawase").aK("kawase_down").aJ("bloom_up").vg();

   @Generated
   @Override
   public ShaderDefinition getDefinition() {
      return this.shaderDefinition;
   }
}
