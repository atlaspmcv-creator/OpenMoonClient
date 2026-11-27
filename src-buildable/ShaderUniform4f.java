import org.lwjgl.opengl.ARBShaderObjects;

public class ShaderUniform4f extends ShaderUniformBase {
   private float[][] programValues;
   private static final float VALUE_UNKNOWN = -Float.MAX_VALUE;

   public ShaderUniform4f(String text) {
      super(text);
      this.resetValue();
   }

   public void setValue(float floatValue, float floatValue2, float floatValue3, float floatValue4) {
      int value = this.getProgram();
      float[] floatValueArray = this.programValues[value];
      if (floatValueArray[0] != floatValue || floatValueArray[1] != floatValue2 || floatValueArray[2] != floatValue3 || floatValueArray[3] != floatValue4) {
         floatValueArray[0] = floatValue;
         floatValueArray[1] = floatValue2;
         floatValueArray[2] = floatValue3;
         floatValueArray[3] = floatValue4;
         int value2 = this.getLocation();
         if (value2 >= 0) {
            ARBShaderObjects.glUniform4fARB(value2, floatValue, floatValue2, floatValue3, floatValue4);
            this.checkGLError();
         }
      }
   }

   public float[] getValue() {
      int value = this.getProgram();
      return this.programValues[value];
   }

   @Override
   protected void onProgramSet(int value) {
      if (value >= this.programValues.length) {
         float[][] floatValueArray = this.programValues;
         float[][] floatValueArray2 = new float[value + 10][];
         System.arraycopy(floatValueArray, 0, floatValueArray2, 0, floatValueArray.length);
         this.programValues = floatValueArray2;
      }

      if (this.programValues[value] == null) {
         this.programValues[value] = new float[]{-Float.MAX_VALUE, -Float.MAX_VALUE, -Float.MAX_VALUE, -Float.MAX_VALUE};
      }
   }

   @Override
   protected void resetValue() {
      this.programValues = new float[][]{{-Float.MAX_VALUE, -Float.MAX_VALUE, -Float.MAX_VALUE, -Float.MAX_VALUE}};
   }
}
