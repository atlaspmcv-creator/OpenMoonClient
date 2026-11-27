import java.util.HashMap;
import lombok.Generated;
import org.lwjgl.opengl.GL20;

public class StencilUniforms extends UniformBinder {
   private static final HashMap<ShaderProgram, Uniform> areaUniforms = new HashMap<>();
   private static final HashMap<ShaderProgram, Uniform> requiredUniforms = new HashMap<>();
   private final float x;
   private final float y;
   private final float width;
   private final float height;

   @Override
   public void apply(float floatValue, float floatValue2) {
      areaUniforms.computeIfAbsent(this.shader, shaderProgram -> {
         Uniform uniform = Uniform.builder().name("stencil.area").shader(() -> this.shader).build();
         uniform.link();
         return uniform;
      });
      requiredUniforms.computeIfAbsent(this.shader, shaderProgram2 -> {
         Uniform uniform2 = Uniform.builder().name("stencil.required").shader(() -> this.shader).build();
         uniform2.link();
         return uniform2;
      });
      float floatValue3 = this.x / floatValue;
      float floatValue4 = (this.x + this.width) / floatValue;
      float floatValue5 = this.y / floatValue2;
      float floatValue6 = (this.y + this.height) / floatValue2;
      Uniform uniform3 = areaUniforms.get(this.shader);
      Uniform uniform4 = requiredUniforms.get(this.shader);
      uniform3.set4f(floatValue3, floatValue5, floatValue4, floatValue6);
      uniform4.setInt(1);
   }

   @Override
   public void reset() {
      Uniform uniform = requiredUniforms.get(this.shader);
      this.shader.use();
      uniform.setInt(0);
      GL20.glUseProgram(0);
   }

   @Generated
   private StencilUniforms(float floatValue, float floatValue2, float floatValue3, float floatValue4) {
      this.x = floatValue;
      this.y = floatValue2;
      this.width = floatValue3;
      this.height = floatValue4;
   }

   @Generated
   public static StencilUniforms of(float floatValue, float floatValue2, float floatValue3, float floatValue4) {
      return new StencilUniforms(floatValue, floatValue2, floatValue3, floatValue4);
   }
}
