import java.awt.color.ColorSpace;

public class Color extends java.awt.Color {
   public Color(int value, int value2, int value3) {
      super(value, value2, value3);
   }

   public Color(int value, int value2, int value3, int value4) {
      super(value, value2, value3, value4);
   }

   public Color(int value) {
      super(value, true);
   }

   public Color(int value, boolean flag) {
      super(value, flag);
   }

   public Color(float floatValue, float floatValue2, float floatValue3) {
      super(floatValue, floatValue2, floatValue3);
   }

   public Color(float floatValue, float floatValue2, float floatValue3, float floatValue4) {
      super(floatValue, floatValue2, floatValue3, floatValue4);
   }

   public Color(ColorSpace colorSpace, float[] floatValueArray, float floatValue) {
      super(colorSpace, floatValueArray, floatValue);
   }

   public static Color fromHue(double doubleValue) {
      float floatValue = (float)(1.0 - doubleValue / 360.0);
      int value = java.awt.Color.HSBtoRGB(floatValue, 1.0F, 1.0F);
      return new Color(new java.awt.Color(value).getRGB());
   }

   public Color brighterCopy() {
      return new Color(super.brighter().getRGB());
   }

   public Color darkerCopy() {
      return new Color(super.darker().getRGB());
   }

   public Color withAlpha(int value) {
      value = (int)this.clamp(value, 0.0, 255.0);
      return new Color(this.getRed(), this.getGreen(), this.getBlue(), value);
   }

   public Color withAlphaFloat(float floatValue) {
      int value = (int)this.clamp(floatValue * 255.0F, 0.0, 255.0);
      return new Color(this.getRed(), this.getGreen(), this.getBlue(), value);
   }

   public Color withSaturation(float floatValue) {
      float[] floatValueArray = new float[3];
      java.awt.Color.RGBtoHSB(this.getRed(), this.getGreen(), this.getBlue(), floatValueArray);
      return new Color(new java.awt.Color(java.awt.Color.HSBtoRGB(floatValueArray[0], floatValue, floatValueArray[2])).getRGB());
   }

   public Color withBrightness(float floatValue) {
      float[] floatValueArray = new float[3];
      java.awt.Color.RGBtoHSB(this.getRed(), this.getGreen(), this.getBlue(), floatValueArray);
      return new Color(new java.awt.Color(java.awt.Color.HSBtoRGB(floatValueArray[0], floatValueArray[1], floatValue)).getRGB());
   }

   public int withBrightnessPercent(int value) {
      float floatValue = value / 100.0F;
      float[] floatValueArray = new float[3];
      java.awt.Color.RGBtoHSB(this.getRed(), this.getGreen(), this.getBlue(), floatValueArray);
      return new java.awt.Color(java.awt.Color.HSBtoRGB(floatValueArray[0], floatValueArray[1], floatValue)).getRGB();
   }

   private double clamp(double doubleValue, double doubleValue2, double doubleValue3) {
      return doubleValue > doubleValue3 ? doubleValue3 : Math.max(doubleValue, doubleValue2);
   }
}
