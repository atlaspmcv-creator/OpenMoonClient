import net.minecraft.util.Util;

public class ShaderMacros {
   private static final String bpy = "MC_";
   public static final String bpz = "MC_VERSION";
   public static final String MC_GL_VERSION = "MC_GL_VERSION";
   public static final String MC_GLSL_VERSION = "MC_GLSL_VERSION";
   public static final String MC_OS_WINDOWS = "MC_OS_WINDOWS";
   public static final String MC_OS_MAC = "MC_OS_MAC";
   public static final String MC_OS_LINUX = "MC_OS_LINUX";
   public static final String MC_OS_OTHER = "MC_OS_OTHER";
   public static final String MC_GL_VENDOR_ATI = "MC_GL_VENDOR_ATI";
   public static final String MC_GL_VENDOR_INTEL = "MC_GL_VENDOR_INTEL";
   public static final String MC_GL_VENDOR_NVIDIA = "MC_GL_VENDOR_NVIDIA";
   public static final String MC_GL_VENDOR_XORG = "MC_GL_VENDOR_XORG";
   public static final String MC_GL_VENDOR_OTHER = "MC_GL_VENDOR_OTHER";
   public static final String MC_GL_RENDERER_RADEON = "MC_GL_RENDERER_RADEON";
   public static final String MC_GL_RENDERER_GEFORCE = "MC_GL_RENDERER_GEFORCE";
   public static final String MC_GL_RENDERER_QUADRO = "MC_GL_RENDERER_QUADRO";
   public static final String MC_GL_RENDERER_INTEL = "MC_GL_RENDERER_INTEL";
   public static final String MC_GL_RENDERER_GALLIUM = "MC_GL_RENDERER_GALLIUM";
   public static final String MC_GL_RENDERER_MESA = "MC_GL_RENDERER_MESA";
   public static final String MC_GL_RENDERER_OTHER = "MC_GL_RENDERER_OTHER";
   public static final String MC_FXAA_LEVEL = "MC_FXAA_LEVEL";
   public static final String MC_NORMAL_MAP = "MC_NORMAL_MAP";
   public static final String MC_SPECULAR_MAP = "MC_SPECULAR_MAP";
   public static final String MC_RENDER_QUALITY = "MC_RENDER_QUALITY";
   public static final String MC_SHADOW_QUALITY = "MC_SHADOW_QUALITY";
   public static final String MC_HAND_DEPTH = "MC_HAND_DEPTH";
   public static final String MC_OLD_HAND_LIGHT = "MC_OLD_HAND_LIGHT";
   public static final String MC_OLD_LIGHTING = "MC_OLD_LIGHTING";
   private static ShaderMacro[] bqa;

   public static String getOs() {
      Util.EnumOS enumOS = Util.getOSType();
      switch (enumOS) {
         case WINDOWS:
            return "MC_OS_WINDOWS";
         case OSX:
            return "MC_OS_MAC";
         case LINUX:
            return "MC_OS_LINUX";
         default:
            return "MC_OS_OTHER";
      }
   }

   public static String getVendor() {
      String text = OptiFineConfig.openGlVendor;
      if (text == null) {
         return "MC_GL_VENDOR_OTHER";
      }

      text = text.toLowerCase();
      return text.startsWith("net/minecraft/client/particle/EntityReddustFX")
         ? "MC_GL_VENDOR_ATI"
         : (
            text.startsWith("intel")
               ? "MC_GL_VENDOR_INTEL"
               : (text.startsWith("nvidia") ? "MC_GL_VENDOR_NVIDIA" : (text.startsWith("x.org") ? "MC_GL_VENDOR_XORG" : "MC_GL_VENDOR_OTHER"))
         );
   }

   public static String getRenderer() {
      String text = OptiFineConfig.openGlRenderer;
      if (text == null) {
         return "MC_GL_RENDERER_OTHER";
      }

      text = text.toLowerCase();
      return text.startsWith("net/minecraft/client/gui/GuiConfirmOpenLink")
         ? "MC_GL_RENDERER_RADEON"
         : (
            text.startsWith("net/minecraft/client/particle/EntityReddustFX")
               ? "MC_GL_RENDERER_RADEON"
               : (
                  text.startsWith("radeon")
                     ? "MC_GL_RENDERER_RADEON"
                     : (
                        text.startsWith("gallium")
                           ? "MC_GL_RENDERER_GALLIUM"
                           : (
                              text.startsWith("intel")
                                 ? "MC_GL_RENDERER_INTEL"
                                 : (
                                    text.startsWith("geforce")
                                       ? "MC_GL_RENDERER_GEFORCE"
                                       : (
                                          text.startsWith("nvidia")
                                             ? "MC_GL_RENDERER_GEFORCE"
                                             : (
                                                text.startsWith("quadro")
                                                   ? "MC_GL_RENDERER_QUADRO"
                                                   : (
                                                      text.startsWith("nvs")
                                                         ? "MC_GL_RENDERER_QUADRO"
                                                         : (text.startsWith("mesa") ? "MC_GL_RENDERER_MESA" : "MC_GL_RENDERER_OTHER")
                                                   )
                                             )
                                       )
                                 )
                           )
                     )
               )
         );
   }

   public static String getPrefixMacro() {
      return "MC_";
   }

   public static ShaderMacro[] getExtensions() {
      if (bqa == null) {
         String[] textArray = OptiFineConfig.getOpenGlExtensions();
         ShaderMacro[] shaderMacroArray = new ShaderMacro[textArray.length];

         for (int value = 0; value < textArray.length; value++) {
            shaderMacroArray[value] = new ShaderMacro("MC_" + textArray[value], "");
         }

         bqa = shaderMacroArray;
      }

      return bqa;
   }

   public static String getFixedMacroLines() {
      StringBuilder stringBuilder = new StringBuilder();
      addMacroLine(stringBuilder, "MC_VERSION", OptiFineConfig.getMinecraftVersionInt());
      addMacroLine(stringBuilder, "MC_GL_VERSION " + OptiFineConfig.getGlVersion().toInt());
      addMacroLine(stringBuilder, "MC_GLSL_VERSION " + OptiFineConfig.getGlslVersion().toInt());
      addMacroLine(stringBuilder, getOs());
      addMacroLine(stringBuilder, getVendor());
      addMacroLine(stringBuilder, getRenderer());
      return stringBuilder.toString();
   }

   public static String getOptionMacroLines() {
      StringBuilder stringBuilder = new StringBuilder();
      if (Shaders.bmq > 0) {
         addMacroLine(stringBuilder, "MC_FXAA_LEVEL", Shaders.bmq);
      }

      if (Shaders.bmm) {
         addMacroLine(stringBuilder, "MC_NORMAL_MAP");
      }

      if (Shaders.bmn) {
         addMacroLine(stringBuilder, "MC_SPECULAR_MAP");
      }

      addMacroLine(stringBuilder, "MC_RENDER_QUALITY", Shaders.bmd);
      addMacroLine(stringBuilder, "MC_SHADOW_QUALITY", Shaders.bme);
      addMacroLine(stringBuilder, "MC_HAND_DEPTH", Shaders.bmc);
      if (Shaders.isOldHandLight()) {
         addMacroLine(stringBuilder, "MC_OLD_HAND_LIGHT");
      }

      if (Shaders.isOldLighting()) {
         addMacroLine(stringBuilder, "MC_OLD_LIGHTING");
      }

      return stringBuilder.toString();
   }

   private static void addMacroLine(StringBuilder stringBuilder, String text, int value) {
      stringBuilder.append("#define ");
      stringBuilder.append(text);
      stringBuilder.append(" ");
      stringBuilder.append(value);
      stringBuilder.append("\n");
   }

   private static void addMacroLine(StringBuilder stringBuilder, String text, float floatValue) {
      stringBuilder.append("#define ");
      stringBuilder.append(text);
      stringBuilder.append(" ");
      stringBuilder.append(floatValue);
      stringBuilder.append("\n");
   }

   private static void addMacroLine(StringBuilder stringBuilder, String text) {
      stringBuilder.append("#define ");
      stringBuilder.append(text);
      stringBuilder.append("\n");
   }
}
