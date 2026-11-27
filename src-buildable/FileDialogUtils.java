import java.awt.Desktop;
import java.awt.FileDialog;
import java.awt.Frame;
import java.io.File;
import java.io.IOException;
import java.lang.ProcessBuilder.Redirect;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

public final class FileDialogUtils {
   public static void openFile(File file) throws IOException {
      if (MacOSRelauncher.BB) {
         runProcess("open", file.getAbsolutePath());
      } else {
         Desktop.getDesktop().open(file);
      }
   }

   public static File[] chooseFiles(String text, boolean flag) {
      if (MacOSRelauncher.BB) {
         return chooseFilesMac(text, flag);
      }

      FileDialog fileDialog = new FileDialog((Frame)null, text);
      fileDialog.setMultipleMode(flag);
      fileDialog.setVisible(true);
      return fileDialog.getFiles();
   }

   private static File[] chooseFilesMac(String text, boolean flag) {
      String text2 = "set picked to (choose file with prompt "
         + quoteAppleScript(text)
         + (flag ? " with multiple selections allowed" : "")
         + ") as list\nset output to \"\"\nrepeat with picked_file in picked\nset output to output & POSIX path of picked_file & linefeed\nend repeat\nreturn output";

      try {
         Process process = new ProcessBuilder("osascript", "-e", text2).redirectError(Redirect.DISCARD).start();
         String text3 = new String(process.getInputStream().readAllBytes(), StandardCharsets.UTF_8);
         return process.waitFor() != 0 ? new File[0] : Arrays.stream(text3.split("\n")).filter(text4 -> !text4.isBlank()).map(File::new).toArray(File[]::new);
      } catch (IOException iOException) {
         return new File[0];
      } catch (InterruptedException interruptedException) {
         Thread.currentThread().interrupt();
         return new File[0];
      }
   }

   private static String quoteAppleScript(String text) {
      return "\"" + text.replace("\\", "\\\\").replace("\"", "\\\"") + "\"";
   }

   private static void runProcess(String... textArray) throws IOException {
      try {
         Process process = new ProcessBuilder(textArray).redirectOutput(Redirect.DISCARD).redirectError(Redirect.DISCARD).start();
         if (process.waitFor() != 0) {
            throw new IOException(String.join(" ", textArray) + " exited with " + process.exitValue());
         }
      } catch (InterruptedException interruptedException) {
         Thread.currentThread().interrupt();
         throw new IOException("Interrupted while running " + String.join(" ", textArray), interruptedException);
      }
   }
}
