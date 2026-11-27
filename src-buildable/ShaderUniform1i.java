import org.lwjgl.opengl.ARBShaderObjects;

public class ShaderUniform1i extends ShaderUniformBase {
   private int[] programValues;
   private static final int VALUE_UNKNOWN = Integer.MIN_VALUE;

   public ShaderUniform1i(String text) {
      super(text);
      this.resetValue();
   }

   public void setValue(int value) {
      int value2 = this.getProgram();
      int value3 = this.programValues[value2];
      if (value != value3) {
         this.programValues[value2] = value;
         int value4 = this.getLocation();
         if (value4 >= 0) {
            ARBShaderObjects.glUniform1iARB(value4, value);
            this.checkGLError();
         }
      }
   }

   public int getValue() {
      int value = this.getProgram();
      return this.programValues[value];
   }

   @Override
   protected void onProgramSet(int value) {
      if (value >= this.programValues.length) {
         int[] valueArray = this.programValues;
         int[] valueArray2 = new int[value + 10];
         System.arraycopy(valueArray, 0, valueArray2, 0, valueArray.length);

         for (int value2 = valueArray.length; value2 < valueArray2.length; value2++) {
            valueArray2[value2] = Integer.MIN_VALUE;
         }

         this.programValues = valueArray2;
      }
   }

   @Override
   protected void resetValue() {
      this.programValues = new int[]{Integer.MIN_VALUE};
   }
}
