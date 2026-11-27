import lombok.Generated;

public class RenderTransform {
   private static float scaleX = 1.0F;
   private static float scaleY = 1.0F;
   private static float scaleZ = 1.0F;
   private static float translationX;
   private static float translationY;
   private static float translationZ;
   private static float rotationX;
   private static float rotationY;
   private static float rotationZ;
   private static float rotationW;
   private static float alpha = 1.0F;

   public static void setScale(float floatValue, float floatValue2, float floatValue3) {
      scaleX = floatValue;
      scaleY = floatValue2;
      scaleZ = floatValue3;
   }

   public static void setTranslate(float floatValue, float floatValue2, float floatValue3) {
      translationX = floatValue;
      translationY = floatValue2;
      translationZ = floatValue3;
   }

   public static void setRotation(float floatValue, float floatValue2, float floatValue3, float floatValue4) {
      rotationX = floatValue;
      rotationY = floatValue2;
      rotationZ = floatValue3;
      rotationW = floatValue4;
   }

   public static void X(float floatValue) {
      alpha = floatValue;
   }

   public static void resetScale() {
      scaleZ = 1.0F;
      scaleY = 1.0F;
      scaleX = 1.0F;
   }

   public static void resetTranslate() {
      translationZ = 0.0F;
      translationY = 0.0F;
      translationX = 0.0F;
   }

   public static void resetRotation() {
      rotationX = 0.0F;
      rotationW = 0.0F;
      rotationZ = 0.0F;
      rotationY = 0.0F;
   }

   public static void resetAlpha() {
      alpha = 1.0F;
   }

   public static boolean isScaled() {
      return scaleX != 1.0F || scaleY != 1.0F || scaleZ != 1.0F;
   }

   public static boolean isTranslated() {
      return translationX != 0.0F || translationY != 0.0F || translationZ != 0.0F;
   }

   public static boolean isRotated() {
      return rotationX != 0.0F || rotationY != 0.0F || rotationZ != 0.0F || rotationW != 0.0F;
   }

   @Generated
   public static float getScaleX() {
      return scaleX;
   }

   @Generated
   public static float getScaleY() {
      return scaleY;
   }

   @Generated
   public static float getScaleZ() {
      return scaleZ;
   }

   @Generated
   public static void Y(float floatValue) {
      scaleX = floatValue;
   }

   @Generated
   public static void Z(float floatValue) {
      scaleY = floatValue;
   }

   @Generated
   public static void setScaleZ(float floatValue) {
      scaleZ = floatValue;
   }

   @Generated
   public static float getTranslationX() {
      return translationX;
   }

   @Generated
   public static float getTranslationY() {
      return translationY;
   }

   @Generated
   public static float getTranslationZ() {
      return translationZ;
   }

   @Generated
   public static void setTranslationX(float floatValue) {
      translationX = floatValue;
   }

   @Generated
   public static void setTranslationY(float floatValue) {
      translationY = floatValue;
   }

   @Generated
   public static void setTranslationZ(float floatValue) {
      translationZ = floatValue;
   }

   @Generated
   public static float getRotationX() {
      return rotationX;
   }

   @Generated
   public static float getRotationY() {
      return rotationY;
   }

   @Generated
   public static float getRotationZ() {
      return rotationZ;
   }

   @Generated
   public static float getRotationW() {
      return rotationW;
   }

   @Generated
   public static void setRotationX(float floatValue) {
      rotationX = floatValue;
   }

   @Generated
   public static void setRotationY(float floatValue) {
      rotationY = floatValue;
   }

   @Generated
   public static void setRotationZ(float floatValue) {
      rotationZ = floatValue;
   }

   @Generated
   public static void setRotationW(float floatValue) {
      rotationW = floatValue;
   }

   @Generated
   public static float getAlpha() {
      return alpha;
   }
}
