import org.lwjgl.opengl.ARBShaderObjects;

public class ShaderUniform1f extends ShaderUniformBase {
   private float[] brz;
   private static final float VALUE_UNKNOWN = -Float.MAX_VALUE;

   public ShaderUniform1f(String text) {
      super(text);
      this.resetValue();
   }

   public void setValue(float floatValue) {
      int value = this.getProgram();
      float floatValue2 = this.brz[value];
      if (floatValue != floatValue2) {
         this.brz[value] = floatValue;
         int value2 = this.getLocation();
         if (value2 >= 0) {
            ARBShaderObjects.glUniform1fARB(value2, floatValue);
            this.checkGLError();
         }
      }
   }

   public float getValue() {
      int value = this.getProgram();
      return this.brz[value];
   }

   @Override
   protected void onProgramSet(int value) {
      if (value >= this.brz.length) {
         float[] floatValueArray = this.brz;
         float[] floatValueArray2 = new float[value + 10];
         System.arraycopy(floatValueArray, 0, floatValueArray2, 0, floatValueArray.length);

         for (int value2 = floatValueArray.length; value2 < floatValueArray2.length; value2++) {
            floatValueArray2[value2] = -Float.MAX_VALUE;
         }

         this.brz = floatValueArray2;
      }
   }

   @Override
   protected void resetValue() {
      this.brz = new float[]{-Float.MAX_VALUE};
   }
}
