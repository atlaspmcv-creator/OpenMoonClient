public class GuiColors {
   public static final int RJ = -15066598;
   public static final int RK = -870704614;
   public static final int RL = -1;
   public static final int RM = -6052957;
   public static final int RN = -9539986;
   public static final int RO = -12763843;
   public static final int RP = 419430399;
   public static final int RQ = 318767103;
   public static final int RR = 704643072;
   public static final int RS = 1342177280;
   public static final int RT = 1073741824;
   public static final int RU = 486539263;
   public static final int RV = -182707172;
   public static final int RW = -15461354;
   public static final int RX = -16053492;
   public static final int RY = -1610612736;
   public static final int RZ = -1750963;
   public static final int dangerColor = -27246;
   public static final int lightTextColor = -1644826;
   public static final int mutedTextColor = -4934472;
   public static final int darkTextColor = -7566190;
   public static final int dangerBackground = 652560461;
   public static final float highlightAlpha = 0.42F;
   public static final float baseAlpha = 0.08F;

   public static int lerpColor(int value, int value2, float floatValue) {
      floatValue = Math.max(0.0F, Math.min(1.0F, floatValue));
      int value3 = (int)((value >>> 24 & 0xFF) + ((value2 >>> 24 & 0xFF) - (value >>> 24 & 0xFF)) * floatValue);
      int value4 = (int)((value >> 16 & 0xFF) + ((value2 >> 16 & 0xFF) - (value >> 16 & 0xFF)) * floatValue);
      int value5 = (int)((value >> 8 & 0xFF) + ((value2 >> 8 & 0xFF) - (value >> 8 & 0xFF)) * floatValue);
      int value6 = (int)((value & 0xFF) + ((value2 & 0xFF) - (value & 0xFF)) * floatValue);
      return value3 << 24 | value4 << 16 | value5 << 8 | value6;
   }

   public static int lighten(int value) {
      return lerpColor(value | 0xFF000000, -1, 0.25F);
   }

   public static int withAlpha(int value, float floatValue) {
      int value2 = (int)(Math.max(0.0F, Math.min(1.0F, floatValue)) * 255.0F);
      return value2 << 24 | value & 16777215;
   }
}
