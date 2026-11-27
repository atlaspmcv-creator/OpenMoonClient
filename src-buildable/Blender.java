import net.minecraft.client.renderer.GlStateManager;

public class Blender {
   public static final int BLEND_ALPHA = 0;
   public static final int BLEND_ADD = 1;
   public static final int BLEND_SUBSTRACT = 2;
   public static final int BLEND_MULTIPLY = 3;
   public static final int BLEND_DODGE = 4;
   public static final int BLEND_BURN = 5;
   public static final int BLEND_SCREEN = 6;
   public static final int BLEND_OVERLAY = 7;
   public static final int BLEND_REPLACE = 8;
   public static final int BLEND_DEFAULT = 1;

   public static int parseBlend(String text) {
      if (text == null) {
         return 1;
      }

      text = text.toLowerCase().trim();
      if (text.equals("alpha")) {
         return 0;
      }

      if (text.equals("add")) {
         return 1;
      }

      if (text.equals("subtract")) {
         return 2;
      }

      if (text.equals("multiply")) {
         return 3;
      }

      if (text.equals("dodge")) {
         return 4;
      }

      if (text.equals("burn")) {
         return 5;
      }

      if (text.equals("screen")) {
         return 6;
      }

      if (text.equals("overlay")) {
         return 7;
      }

      if (text.equals("replace")) {
         return 8;
      }

      OptiFineConfig.warn("Unknown blend: " + text);
      return 1;
   }

   public static void setupBlend(int value, float floatValue) {
      switch (value) {
         case 0:
            GlStateManager.Rz();
            GlStateManager.RH();
            GlStateManager.blendFunc(770, 771);
            GlStateManager.color(1.0F, 1.0F, 1.0F, floatValue);
            break;
         case 1:
            GlStateManager.Rz();
            GlStateManager.RH();
            GlStateManager.blendFunc(770, 1);
            GlStateManager.color(1.0F, 1.0F, 1.0F, floatValue);
            break;
         case 2:
            GlStateManager.Rz();
            GlStateManager.RH();
            GlStateManager.blendFunc(775, 0);
            GlStateManager.color(floatValue, floatValue, floatValue, 1.0F);
            break;
         case 3:
            GlStateManager.Rz();
            GlStateManager.RH();
            GlStateManager.blendFunc(774, 771);
            GlStateManager.color(floatValue, floatValue, floatValue, floatValue);
            break;
         case 4:
            GlStateManager.Rz();
            GlStateManager.RH();
            GlStateManager.blendFunc(1, 1);
            GlStateManager.color(floatValue, floatValue, floatValue, 1.0F);
            break;
         case 5:
            GlStateManager.Rz();
            GlStateManager.RH();
            GlStateManager.blendFunc(0, 769);
            GlStateManager.color(floatValue, floatValue, floatValue, 1.0F);
            break;
         case 6:
            GlStateManager.Rz();
            GlStateManager.RH();
            GlStateManager.blendFunc(1, 769);
            GlStateManager.color(floatValue, floatValue, floatValue, 1.0F);
            break;
         case 7:
            GlStateManager.Rz();
            GlStateManager.RH();
            GlStateManager.blendFunc(774, 768);
            GlStateManager.color(floatValue, floatValue, floatValue, 1.0F);
            break;
         case 8:
            GlStateManager.LH();
            GlStateManager.RG();
            GlStateManager.color(1.0F, 1.0F, 1.0F, floatValue);
      }

      GlStateManager.enableTexture2D();
   }

   public static void clearBlend(float floatValue) {
      GlStateManager.Rz();
      GlStateManager.RH();
      GlStateManager.blendFunc(770, 1);
      GlStateManager.color(1.0F, 1.0F, 1.0F, floatValue);
   }
}
