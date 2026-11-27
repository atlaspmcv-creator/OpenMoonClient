package org.lwjgl.util.glu;

public class l extends n {
   private static final String bEb = "1.3";
   private static final String bEc = "GLU_EXT_nurbs_tessellator GLU_EXT_object_space_tess ";

   public static String ly(int var0) {
      if (var0 == 100800) {
         return "1.3";
      } else {
         return var0 == 100801 ? "GLU_EXT_nurbs_tessellator GLU_EXT_object_space_tess " : null;
      }
   }

   public static boolean aj(String var0, String var1) {
      return var1 != null && var0 != null ? var1.contains(var0) : false;
   }
}
