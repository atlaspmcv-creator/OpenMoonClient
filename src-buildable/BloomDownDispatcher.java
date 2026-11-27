import lombok.Generated;

public class BloomDownDispatcher extends BloomDispatcher {
   private final ShaderDefinition definition = ShaderDefinition.uZ().aI("kawase").aK("kawase_down").aJ("bloom_down").vg();

   @Generated
   @Override
   public ShaderDefinition getDefinition() {
      return this.definition;
   }
}
