import java.nio.FloatBuffer;
import org.lwjgl.opengl.ARBShaderObjects;

public class ShaderUniformM4 extends ShaderUniformBase {
   private boolean transpose;
   private FloatBuffer matrix;

   public ShaderUniformM4(String text) {
      super(text);
   }

   public void setValue(boolean flag, FloatBuffer floatBuffer) {
      this.transpose = flag;
      this.matrix = floatBuffer;
      int value = this.getLocation();
      if (value >= 0) {
         ARBShaderObjects.c(value, flag, floatBuffer);
         this.checkGLError();
      }
   }

   public float getValue(int value, int value2) {
      if (this.matrix == null) {
         return 0.0F;
      }

      int value3 = this.transpose ? value2 * 4 + value : value * 4 + value2;
      return this.matrix.get(value3);
   }

   @Override
   protected void onProgramSet(int value) {
   }

   @Override
   protected void resetValue() {
      this.matrix = null;
   }
}
