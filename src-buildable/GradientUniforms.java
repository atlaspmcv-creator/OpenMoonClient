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
   private static final HashMap<ShaderProgram, Uniform> Ka = new HashMap<>();
   private final int Kb;
   private final int Kc;
   private final float Kd;
   private final float Ke;
   private final boolean Kf;

   @Override
   public void j(float floatValue, float floatValue2) {
      JU.computeIfAbsent(this.shader, shaderProgram -> {
         Uniform uniform = Uniform.xJ().aV("gradient.color1").b(() -> this.shader).xL();
         uniform.tU();
         return uniform;
      });
      JV.computeIfAbsent(this.shader, shaderProgram2 -> {
         Uniform uniform2 = Uniform.xJ().aV("gradient.color2").b(() -> this.shader).xL();
         uniform2.tU();
         return uniform2;
      });
      JW.computeIfAbsent(this.shader, shaderProgram3 -> {
         Uniform uniform3 = Uniform.xJ().aV("gradient.alpha").b(() -> this.shader).xL();
         uniform3.tU();
         return uniform3;
      });
      JX.computeIfAbsent(this.shader, shaderProgram4 -> {
         Uniform uniform4 = Uniform.xJ().aV("gradient.factor").b(() -> this.shader).xL();
         uniform4.tU();
         return uniform4;
      });
      JY.computeIfAbsent(this.shader, shaderProgram5 -> {
         Uniform uniform5 = Uniform.xJ().aV("gradient.rainbow").b(() -> this.shader).xL();
         uniform5.tU();
         return uniform5;
      });
      JZ.computeIfAbsent(this.shader, shaderProgram6 -> {
         Uniform uniform6 = Uniform.xJ().aV("gradient.time").b(() -> this.shader).xL();
         uniform6.tU();
         return uniform6;
      });
      Ka.computeIfAbsent(this.shader, shaderProgram7 -> {
         Uniform uniform7 = Uniform.xJ().aV("gradient.required").b(() -> this.shader).xL();
         uniform7.tU();
         return uniform7;
      });
      Uniform uniform8 = JU.get(this.shader);
      Uniform uniform9 = JV.get(this.shader);
      Uniform uniform10 = JW.get(this.shader);
      Uniform uniform11 = JX.get(this.shader);
      Uniform uniform12 = JY.get(this.shader);
      Uniform uniform13 = JZ.get(this.shader);
      Uniform uniform14 = Ka.get(this.shader);
      this.a(uniform8, this.Kb);
      this.a(uniform9, this.Kc);
      uniform10.bk(this.Kd);
      uniform11.at(this.Kf ? 4 : 8);
      uniform12.ai(this.Kf);
      uniform13.bk(((float)(System.currentTimeMillis() - JT) + this.Ke / 5.0F) / 1000.0F);
      uniform14.at(1);
   }

   @Override
   public void xz() {
      Uniform uniform = Ka.get(this.shader);
      this.shader.xH();
      uniform.at(0);
      GL20.glUseProgram(0);
   }

   private void a(Uniform uniform, int value) {
      float floatValue = RenderTransform.sZ();
      float floatValue2 = (value >> 16 & 0xFF) / 255.0F;
      float floatValue3 = (value >> 8 & 0xFF) / 255.0F;
      float floatValue4 = (value & 0xFF) / 255.0F;
      float floatValue5 = (value >> 24 & 0xFF) / 255.0F * floatValue;
      uniform.e(floatValue2, floatValue3, floatValue4, floatValue5);
   }

   @Generated
   private GradientUniforms(int value, int value2, float floatValue, float floatValue2, boolean flag) {
      this.Kb = value;
      this.Kc = value2;
      this.Kd = floatValue;
      this.Ke = floatValue2;
      this.Kf = flag;
   }

   @Generated
   public static GradientUniforms a(int value, int value2, float floatValue, float floatValue2, boolean flag) {
      return new GradientUniforms(value, value2, floatValue, floatValue2, flag);
   }
}
