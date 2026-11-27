import java.util.HashMap;
import lombok.Generated;
import org.lwjgl.opengl.GL20;

public class GradientUniforms extends UniformBinder {
   private static final long JT = System.currentTimeMillis();
   private static final HashMap<ShaderProgram, Uniform> JU = new HashMap<>();
   private static final HashMap<ShaderProgram, Uniform> JV = new HashMap<>();
   private static final HashMap<ShaderProgram, Uniform> JW = new HashMap<>();
   private static final HashMap<ShaderProgram, Uniform> JX = new HashMap<>();
   private static final HashMap<ShaderProgram, Uniform> JY = new HashMap<>();
   private static final HashMap<ShaderProgram, Uniform> JZ = new HashMap<>();
   private static final HashMap<ShaderProgram, Uniform> requiredUniforms = new HashMap<>();
   private final int color1;
   private final int color2;
   private final float alpha;
   private final float timeOffset;
   private final boolean rainbow;

   @Override
   public void apply(float floatValue, float floatValue2) {
      JU.computeIfAbsent(this.shader, shaderProgram -> {
         Uniform uniform = Uniform.builder().name("gradient.color1").shader(() -> this.shader).build();
         uniform.link();
         return uniform;
      });
      JV.computeIfAbsent(this.shader, shaderProgram2 -> {
         Uniform uniform2 = Uniform.builder().name("gradient.color2").shader(() -> this.shader).build();
         uniform2.link();
         return uniform2;
      });
      JW.computeIfAbsent(this.shader, shaderProgram3 -> {
         Uniform uniform3 = Uniform.builder().name("gradient.alpha").shader(() -> this.shader).build();
         uniform3.link();
         return uniform3;
      });
      JX.computeIfAbsent(this.shader, shaderProgram4 -> {
         Uniform uniform4 = Uniform.builder().name("gradient.factor").shader(() -> this.shader).build();
         uniform4.link();
         return uniform4;
      });
      JY.computeIfAbsent(this.shader, shaderProgram5 -> {
         Uniform uniform5 = Uniform.builder().name("gradient.rainbow").shader(() -> this.shader).build();
         uniform5.link();
         return uniform5;
      });
      JZ.computeIfAbsent(this.shader, shaderProgram6 -> {
         Uniform uniform6 = Uniform.builder().name("gradient.time").shader(() -> this.shader).build();
         uniform6.link();
         return uniform6;
      });
      requiredUniforms.computeIfAbsent(this.shader, shaderProgram7 -> {
         Uniform uniform7 = Uniform.builder().name("gradient.required").shader(() -> this.shader).build();
         uniform7.link();
         return uniform7;
      });
      Uniform uniform8 = JU.get(this.shader);
      Uniform uniform9 = JV.get(this.shader);
      Uniform uniform10 = JW.get(this.shader);
      Uniform uniform11 = JX.get(this.shader);
      Uniform uniform12 = JY.get(this.shader);
      Uniform uniform13 = JZ.get(this.shader);
      Uniform uniform14 = requiredUniforms.get(this.shader);
      this.setColor(uniform8, this.color1);
      this.setColor(uniform9, this.color2);
      uniform10.set1f(this.alpha);
      uniform11.setInt(this.rainbow ? 4 : 8);
      uniform12.setBoolean(this.rainbow);
      uniform13.set1f(((float)(System.currentTimeMillis() - JT) + this.timeOffset / 5.0F) / 1000.0F);
      uniform14.setInt(1);
   }

   @Override
   public void reset() {
      Uniform uniform = requiredUniforms.get(this.shader);
      this.shader.use();
      uniform.setInt(0);
      GL20.glUseProgram(0);
   }

   private void setColor(Uniform uniform, int value) {
      float floatValue = RenderTransform.getAlpha();
      float floatValue2 = (value >> 16 & 0xFF) / 255.0F;
      float floatValue3 = (value >> 8 & 0xFF) / 255.0F;
      float floatValue4 = (value & 0xFF) / 255.0F;
      float floatValue5 = (value >> 24 & 0xFF) / 255.0F * floatValue;
      uniform.set4f(floatValue2, floatValue3, floatValue4, floatValue5);
   }

   @Generated
   private GradientUniforms(int value, int value2, float floatValue, float floatValue2, boolean flag) {
      this.color1 = value;
      this.color2 = value2;
      this.alpha = floatValue;
      this.timeOffset = floatValue2;
      this.rainbow = flag;
   }

   @Generated
   public static GradientUniforms create(int value, int value2, float floatValue, float floatValue2, boolean flag) {
      return new GradientUniforms(value, value2, floatValue, floatValue2, flag);
   }
}
