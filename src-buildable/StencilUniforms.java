import java.util.HashMap;
import lombok.Generated;
import org.lwjgl.opengl.GL20;

public class StencilUniforms extends UniformBinder {
   private static final HashMap<ShaderProgram, Uniform> Kg = new HashMap<>();
   private static final HashMap<ShaderProgram, Uniform> Kh = new HashMap<>();
   private final float Ki;
   private final float Kj;
   private final float Kk;
   private final float Kl;

   @Override
   public void j(float floatValue, float floatValue2) {
      Kg.computeIfAbsent(this.shader, shaderProgram -> {
         Uniform uniform = Uniform.xJ().aV("stencil.area").b(() -> this.shader).xL();
         uniform.tU();
         return uniform;
      });
      Kh.computeIfAbsent(this.shader, shaderProgram2 -> {
         Uniform uniform2 = Uniform.xJ().aV("stencil.required").b(() -> this.shader).xL();
         uniform2.tU();
         return uniform2;
      });
      float floatValue3 = this.Ki / floatValue;
      float floatValue4 = (this.Ki + this.Kk) / floatValue;
      float floatValue5 = this.Kj / floatValue2;
      float floatValue6 = (this.Kj + this.Kl) / floatValue2;
      Uniform uniform3 = Kg.get(this.shader);
      Uniform uniform4 = Kh.get(this.shader);
      uniform3.e(floatValue3, floatValue5, floatValue4, floatValue6);
      uniform4.at(1);
   }

   @Override
   public void xz() {
      Uniform uniform = Kh.get(this.shader);
      this.shader.xH();
      uniform.at(0);
      GL20.glUseProgram(0);
   }

   @Generated
   private StencilUniforms(float floatValue, float floatValue2, float floatValue3, float floatValue4) {
      this.Ki = floatValue;
      this.Kj = floatValue2;
      this.Kk = floatValue3;
      this.Kl = floatValue4;
   }

   @Generated
   public static StencilUniforms d(float floatValue, float floatValue2, float floatValue3, float floatValue4) {
      return new StencilUniforms(floatValue, floatValue2, floatValue3, floatValue4);
   }
}
