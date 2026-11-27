import java.util.Arrays;
import org.lwjgl.opengl.ARBShaderObjects;

public abstract class ShaderUniformBase {
   private final String name;
   private int program = 0;
   private int[] locations = new int[]{-1};
   private static final int LOCATION_UNDEFINED = -1;
   private static final int LOCATION_UNKNOWN = Integer.MIN_VALUE;

   public ShaderUniformBase(String text) {
      this.name = text;
   }

   public void setProgram(int value) {
      if (this.program != value) {
         this.program = value;
         this.expandLocations();
         this.onProgramSet(value);
      }
   }

   private void expandLocations() {
      if (this.program >= this.locations.length) {
         int[] valueArray = new int[this.program * 2];
         Arrays.fill(valueArray, Integer.MIN_VALUE);
         System.arraycopy(this.locations, 0, valueArray, 0, this.locations.length);
         this.locations = valueArray;
      }
   }

   protected abstract void onProgramSet(int value);

   public String getName() {
      return this.name;
   }

   public int getProgram() {
      return this.program;
   }

   public int getLocation() {
      if (this.program <= 0) {
         return -1;
      }

      int value = this.locations[this.program];
      if (value == Integer.MIN_VALUE) {
         value = ARBShaderObjects.b(this.program, this.name);
         this.locations[this.program] = value;
      }

      return value;
   }

   public boolean isDefined() {
      return this.getLocation() >= 0;
   }

   public void disable() {
      this.locations[this.program] = -1;
   }

   public void reset() {
      this.program = 0;
      this.locations = new int[]{-1};
      this.resetValue();
   }

   protected abstract void resetValue();

   protected void checkGLError() {
      if (Shaders.checkGLError(this.name) != 0) {
         this.disable();
      }
   }

   @Override
   public String toString() {
      return this.name;
   }
}
