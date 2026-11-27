import org.lwjgl.opengl.ARBShaderObjects;

public class ShaderUniform4i extends ShaderUniformBase {
   private int[][] programValues;
   private static final int VALUE_UNKNOWN = Integer.MIN_VALUE;

   public ShaderUniform4i(String text) {
      super(text);
      this.resetValue();
   }

   public void setValue(int value, int value2, int value3, int value4) {
      int value5 = this.getProgram();
      int[] valueArray = this.programValues[value5];
      if (valueArray[0] != value || valueArray[1] != value2 || valueArray[2] != value3 || valueArray[3] != value4) {
         valueArray[0] = value;
         valueArray[1] = value2;
         valueArray[2] = value3;
         valueArray[3] = value4;
         int value6 = this.getLocation();
         if (value6 >= 0) {
            ARBShaderObjects.glUniform4iARB(value6, value, value2, value3, value4);
            this.checkGLError();
         }
      }
   }

   public int[] getValue() {
      int value = this.getProgram();
      return this.programValues[value];
   }

   @Override
   protected void onProgramSet(int value) {
      if (value >= this.programValues.length) {
         int[][] valueArray = this.programValues;
         int[][] valueArray2 = new int[value + 10][];
         System.arraycopy(valueArray, 0, valueArray2, 0, valueArray.length);
         this.programValues = valueArray2;
      }

      if (this.programValues[value] == null) {
         this.programValues[value] = new int[]{Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE};
      }
   }

   @Override
   protected void resetValue() {
      this.programValues = new int[][]{{Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE}};
   }
}
