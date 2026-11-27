import lombok.Generated;

public class GrayscaleShader extends KawaseDispatcher {
   private final ShaderDefinition Hh = ShaderDefinition.uZ().aI("kawase").aK("kawase_down").aJ("grayscale").vg();

   @Override
   protected void setupUniforms() {
      this.Hq.tU();
      this.Ht.tU();
   }

   @Override
   protected void updateUniforms() {
   }

   @Generated
   @Override
   public ShaderDefinition getDefinition() {
      return this.Hh;
   }
}
