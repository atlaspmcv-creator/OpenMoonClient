import lombok.Generated;

public class RenderTransform {
   private static float scaleX = 1.0F;
   private static float scaleY = 1.0F;
   private static float scaleZ = 1.0F;
   private static float De;
   private static float Df;
   private static float Dg;
   private static float Dh;
   private static float Di;
   private static float Dj;
   private static float Dk;
   private static float alpha = 1.0F;

   public static void e(float floatValue, float floatValue2, float floatValue3) {
      scaleX = floatValue;
      scaleY = floatValue2;
      scaleZ = floatValue3;
   }

   public static void f(float floatValue, float floatValue2, float floatValue3) {
      De = floatValue;
      Df = floatValue2;
      Dg = floatValue3;
   }

   public static void a(float floatValue, float floatValue2, float floatValue3, float floatValue4) {
      Dh = floatValue;
      Di = floatValue2;
      Dj = floatValue3;
      Dk = floatValue4;
   }

   public static void X(float floatValue) {
      alpha = floatValue;
   }

   public static void sI() {
      scaleZ = 1.0F;
      scaleY = 1.0F;
      scaleX = 1.0F;
   }

   public static void sJ() {
      Dg = 0.0F;
      Df = 0.0F;
      De = 0.0F;
   }

   public static void sK() {
      Dh = 0.0F;
      Dk = 0.0F;
      Dj = 0.0F;
      Di = 0.0F;
   }

   public static void sL() {
      alpha = 1.0F;
   }

   public static boolean sM() {
      return scaleX != 1.0F || scaleY != 1.0F || scaleZ != 1.0F;
   }

   public static boolean sN() {
      return De != 0.0F || Df != 0.0F || Dg != 0.0F;
   }

   public static boolean sO() {
      return Dh != 0.0F || Di != 0.0F || Dj != 0.0F || Dk != 0.0F;
   }

   @Generated
   public static float sP() {
      return scaleX;
   }

   @Generated
   public static float sQ() {
      return scaleY;
   }

   @Generated
   public static float sR() {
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
   public static void aa(float floatValue) {
      scaleZ = floatValue;
   }

   @Generated
   public static float sS() {
      return De;
   }

   @Generated
   public static float sT() {
      return Df;
   }

   @Generated
   public static float sU() {
      return Dg;
   }

   @Generated
   public static void ab(float floatValue) {
      De = floatValue;
   }

   @Generated
   public static void ac(float floatValue) {
      Df = floatValue;
   }

   @Generated
   public static void ad(float floatValue) {
      Dg = floatValue;
   }

   @Generated
   public static float sV() {
      return Dh;
   }

   @Generated
   public static float sW() {
      return Di;
   }

   @Generated
   public static float sX() {
      return Dj;
   }

   @Generated
   public static float sY() {
      return Dk;
   }

   @Generated
   public static void ae(float floatValue) {
      Dh = floatValue;
   }

   @Generated
   public static void af(float floatValue) {
      Di = floatValue;
   }

   @Generated
   public static void ag(float floatValue) {
      Dj = floatValue;
   }

   @Generated
   public static void ah(float floatValue) {
      Dk = floatValue;
   }

   @Generated
   public static float sZ() {
      return alpha;
   }
}
