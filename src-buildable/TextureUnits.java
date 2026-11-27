public final class TextureUnits {
   public static int getTextureUnit0() {
      return RenderBackendFactory.getBackend().getGlslVersion();
   }

   public static int getTextureUnit1() {
      return getTextureUnit0() + 1;
   }

   public static int getTextureUnit2() {
      return getTextureUnit0() + 2;
   }

   public static int getGlTextureUnit0() {
      return 33984 + getTextureUnit0();
   }

   public static int getGlTextureUnit1() {
      return 33984 + getTextureUnit1();
   }

   public static int getGlTextureUnit2() {
      return 33984 + getTextureUnit2();
   }
}
