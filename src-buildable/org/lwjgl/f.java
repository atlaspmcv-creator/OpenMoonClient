package org.lwjgl;

import java.awt.Desktop;
import java.awt.Desktop.Action;
import java.net.URI;
import javax.swing.JOptionPane;
import javax.swing.UIManager;
import org.lwjgl.glfw.GLFW;

public class f {
   private f() {
   }

   public static String IK() {
      return Version.getVersion();
   }

   public static void aJi() {
      if (!GLFW.glfwInit()) {
         throw new IllegalStateException("Unable to initialize GLFW");
      }
   }

   public static long aQZ() {
      return 1000L;
   }

   public static long pB() {
      return GLFW.glfwGetTimerValue();
   }

   public static long aRa() {
      return System.nanoTime();
   }

   public static boolean jS(String var0) {
      if (!Desktop.isDesktopSupported()) {
         return false;
      }

      Desktop var1 = Desktop.getDesktop();
      if (!var1.isSupported(Action.BROWSE)) {
         return false;
      }

      try {
         var1.browse(new URI(var0));
         return true;
      } catch (Exception var3) {
         var3.printStackTrace();
         return false;
      }
   }

   public static void ai(String var0, String var1) {
      try {
         UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
      } catch (Exception var3) {
         c.a("Caught exception while setting Look-and-Feel: " + var3);
      }

      JOptionPane.showMessageDialog(null, var1, var0, 2);
   }

   public static String aRb() {
      return GLFW.glfwGetClipboardString(GLFW.glfwGetPrimaryMonitor());
   }
}
