import com.sun.jna.Library;
import com.sun.jna.Memory;
import com.sun.jna.Native;
import com.sun.jna.Platform;
import com.sun.jna.Pointer;
import com.sun.jna.WString;
import java.awt.Desktop;
import java.awt.Desktop.Action;
import java.io.IOException;
import java.lang.ProcessBuilder.Redirect;
import java.net.URI;

public class BrowserUtils {
   private static final int swShowNormal = 1;
   private static final String[] gioLibraryNames = new String[]{"gio-2.0", "libgio-2.0.so.0"};
   private static final String[][] linuxOpeners = new String[][]{{"xdg-open"}, {"gio", "open"}, {"kde-open5"}, {"kde-open"}, {"gnome-open"}};
   private static BrowserUtils.Shell32Library shell32;
   private static BrowserUtils.GioLibrary gio;
   private static boolean gioLoadAttempted;

   public static boolean openUrl(String text) {
      if (Platform.isWindows()) {
         return openWithShellExecute(text) || openWithDesktop(text);
      } else {
         return Platform.isMac() ? runProcess(new String[]{"open"}, text) || openWithDesktop(text) : openWithGio(text) || openWithProcess(text) || openWithDesktop(text);
      }
   }

   private static boolean openWithShellExecute(String text) {
      try {
         if (shell32 == null) {
            shell32 = (BrowserUtils.Shell32Library)Native.loadLibrary("shell32", BrowserUtils.Shell32Library.class);
         }

         Pointer pointer = shell32.shellExecuteW(null, new WString("open"), new WString(text), null, null, 1);
         long longValue = Pointer.nativeValue(pointer);
         if (longValue > 32L) {
            return true;
         }

         MoonClient.getInstance().getLogger().warn("ShellExecuteW failed to open url with code " + longValue);
      } catch (Throwable throwable) {
         MoonClient.getInstance().getLogger().warn(throwable, "Failed to open url through shell32");
      }

      return false;
   }

   private static boolean openWithGio(String text) {
      BrowserUtils.GioLibrary gioLibrary = loadGio();
      if (gioLibrary == null) {
         return false;
      }

      try {
         Memory memory = new Memory(Native.POINTER_SIZE);
         memory.setPointer(0L, null);
         if (gioLibrary.launchDefaultForUri(text, null, memory)) {
            return true;
         }

         Pointer pointer = memory.getPointer(0L);
         if (pointer != null) {
            String text2 = pointer.getPointer(8L).getString(0L, "UTF-8");
            MoonClient.getInstance().getLogger().warn("GIO failed to open url: " + text2);
            gioLibrary.freeError(pointer);
         }
      } catch (Throwable throwable) {
         MoonClient.getInstance().getLogger().warn(throwable, "Failed to open url through GIO");
      }

      return false;
   }

   private static BrowserUtils.GioLibrary loadGio() {
      if (gioLoadAttempted) {
         return gio;
      }

      gioLoadAttempted = true;

      for (String text : gioLibraryNames) {
         try {
            gio = (BrowserUtils.GioLibrary)Native.loadLibrary(text, BrowserUtils.GioLibrary.class);
            return gio;
         } catch (UnsatisfiedLinkError unsatisfiedLinkError) {
         }
      }

      MoonClient.getInstance().getLogger().warn("Could not load libgio-2.0, falling back to opener processes");
      return null;
   }

   private static boolean openWithProcess(String text) {
      for (String[] textArray : linuxOpeners) {
         if (runProcess(textArray, text)) {
            return true;
         }
      }

      return false;
   }

   private static boolean runProcess(String[] textArray, String text) {
      String[] textArray2 = new String[textArray.length + 1];
      System.arraycopy(textArray, 0, textArray2, 0, textArray.length);
      textArray2[textArray.length] = text;

      try {
         new ProcessBuilder(textArray2).redirectOutput(Redirect.DISCARD).redirectError(Redirect.DISCARD).start();
         return true;
      } catch (IOException iOException) {
         return false;
      }
   }

   private static boolean openWithDesktop(String text) {
      try {
         if (Desktop.isDesktopSupported() && Desktop.getDesktop().isSupported(Action.BROWSE)) {
            Desktop.getDesktop().browse(new URI(text));
            return true;
         }
      } catch (Throwable throwable) {
         MoonClient.getInstance().getLogger().warn(throwable, "Failed to open url through AWT");
      }

      return false;
   }

   private interface GioLibrary extends Library {
      boolean launchDefaultForUri(String text, Pointer pointer, Pointer pointer2);

      void freeError(Pointer pointer);
   }

   private interface Shell32Library extends Library {
      Pointer shellExecuteW(Pointer pointer, WString wString, WString wString2, WString wString3, WString wString4, int value);
   }
}
