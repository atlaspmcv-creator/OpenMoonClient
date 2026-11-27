import java.nio.IntBuffer;
import java.util.Arrays;

public class FlipTextures {
   private final IntBuffer bee;
   private final int bef;
   private final boolean[] beg;
   private final boolean[] beh;

   public FlipTextures(IntBuffer intBuffer, int value) {
      this.bee = intBuffer;
      this.bef = value;
      this.beg = new boolean[intBuffer.capacity()];
      this.beh = new boolean[intBuffer.capacity()];
   }

   public int getA(int value) {
      return this.get(value, this.beg[value]);
   }

   public int getB(int value) {
      return this.get(value, !this.beg[value]);
   }

   private int get(int value, boolean flag) {
      int value2 = flag ? this.bef : 0;
      return this.bee.get(value2 + value);
   }

   public void flip(int value) {
      this.beg[value] = !this.beg[value];
      this.beh[value] = true;
   }

   public boolean isChanged(int value) {
      return this.beh[value];
   }

   public void reset() {
      Arrays.fill(this.beg, false);
      Arrays.fill(this.beh, false);
   }
}
