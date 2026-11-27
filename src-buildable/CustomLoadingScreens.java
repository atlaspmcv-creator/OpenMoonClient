import java.util.Arrays;
import java.util.HashMap;
import java.util.Properties;
import java.util.Set;
import net.minecraft.network.PacketThreadUtil;
import org.apache.commons.lang3.tuple.ImmutablePair;
import org.apache.commons.lang3.tuple.Pair;

public class CustomLoadingScreens {
   private static CustomLoadingScreen[] screens = null;
   private static int screensMinDimensionId = 0;

   public static CustomLoadingScreen getCustomLoadingScreen() {
      if (screens == null) {
         return null;
      }

      int value = PacketThreadUtil.aDt;
      int value2 = value - screensMinDimensionId;
      CustomLoadingScreen customLoadingScreen = null;
      if (value2 >= 0 && value2 < screens.length) {
         customLoadingScreen = screens[value2];
      }

      return customLoadingScreen;
   }

   public static void update() {
      screens = null;
      screensMinDimensionId = 0;
      Pair pair = parseScreens();
      screens = (CustomLoadingScreen[])pair.getLeft();
      screensMinDimensionId = (Integer)pair.getRight();
   }

   private static Pair<CustomLoadingScreen[], Integer> parseScreens() {
      String text = "optifine/gui/loading/background";
      String text2 = ".png";
      String[] textArray = ResUtils.collectFiles(text, text2);
      HashMap map = new HashMap();

      for (String text3 : textArray) {
         String text4 = StrUtils.removePrefixSuffix(text3, text, text2);
         int value = OptiFineConfig.parseInt(text4, Integer.MIN_VALUE);
         if (value == Integer.MIN_VALUE) {
            warn("Invalid dimension ID: " + text4 + ", path: " + text3);
         } else {
            map.put(value, text3);
         }
      }

      Set set = map.keySet();
      Integer[] integerValueArray = (Integer[])set.toArray(new Integer[0]);
      Arrays.sort(integerValueArray);
      if (integerValueArray.length == 0) {
         return new ImmutablePair(null, 0);
      }

      String text5 = "optifine/gui/loading/loading.properties";
      Properties properties = ResUtils.readProperties(text5, "CustomLoadingScreens");
      int value2 = integerValueArray[0];
      int value3 = integerValueArray[integerValueArray.length - 1];
      int value4 = value3 - value2 + 1;
      CustomLoadingScreen[] customLoadingScreenArray = new CustomLoadingScreen[value4];

      for (Integer integerValue : integerValueArray) {
         String text6 = (String)map.get(integerValue);
         customLoadingScreenArray[integerValue - value2] = CustomLoadingScreen.parseScreen(text6, integerValue, properties);
      }

      return new ImmutablePair(customLoadingScreenArray, value2);
   }

   public static void warn(String text) {
      OptiFineConfig.warn("CustomLoadingScreen: " + text);
   }

   public static void dbg(String text) {
      OptiFineConfig.dbg("CustomLoadingScreen: " + text);
   }
}
