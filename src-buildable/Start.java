import java.util.Arrays;
import net.minecraft.client.main.Main;

public class Start {
   public static void main(String[] textArray) {
      Main.main(concatArrays(new String[]{"--version", "moon4", "--accessToken", "0", "--assetsDir", "assets", "--assetIndex", "1.8", "--userProperties", "{}"}, textArray));
   }

   public static <T> T[] concatArrays(T[] objectArray, T[] objectArray2) {
      Object[] objectArray3 = Arrays.copyOf(objectArray, objectArray.length + objectArray2.length);
      System.arraycopy(objectArray2, 0, objectArray3, objectArray.length, objectArray2.length);
      return (T[])objectArray3;
   }
}
