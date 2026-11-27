import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.crash.CrashReport;
import net.minecraft.crash.CrashReportCategory;

public class CrashReporter {
   public static void onCrashReport(CrashReport crashReport, CrashReportCategory crashReportCategory) {
      try {
         Throwable throwable = crashReport.getCrashCause();
         if (throwable == null) {
            return;
         }

         if (throwable.getClass().getName().contains(".fml.client.SplashProgress")) {
            return;
         }

         if (throwable.getClass() == Throwable.class) {
            return;
         }

         extendCrashReport(crashReportCategory);
         GameSettings gameSettings = OptiFineConfig.axq();
         if (gameSettings == null) {
            return;
         }

         if (!gameSettings.snooperEnabled) {
            return;
         }

         String text = "http://optifine.net/crashReport";
         String text2 = makeReport(crashReport);
         byte[] byteValueArray = text2.getBytes(StandardCharsets.US_ASCII);
         IFileUploadListener iFileUploadListener = (text3, byteValueArray2, throwable2) -> {};
         HashMap map = new HashMap();
         map.put("OF-Version", OptiFineConfig.getVersion());
         map.put("OF-Summary", makeSummary(crashReport));
         FileUploadThread fileUploadThread = new FileUploadThread(text, map, byteValueArray, iFileUploadListener);
         fileUploadThread.setPriority(10);
         fileUploadThread.start();
         Thread.sleep(1000L);
      } catch (Exception exception) {
         OptiFineConfig.dbg(exception.getClass().getName() + ": " + exception.getMessage());
      }
   }

   private static String makeReport(CrashReport crashReport) {
      return "OptiFineVersion: " + OptiFineConfig.getVersion() + "\nSummary: " + makeSummary(crashReport) + "\n\n" + crashReport.getCompleteReport() + "\n";
   }

   private static String makeSummary(CrashReport crashReport) {
      Throwable throwable = crashReport.getCrashCause();
      if (throwable == null) {
         return "Unknown";
      }

      StackTraceElement[] stackTraceElementArray = throwable.getStackTrace();
      String text = "unknown";
      if (stackTraceElementArray.length > 0) {
         text = stackTraceElementArray[0].toString().trim();
      }

      return throwable.getClass().getName() + ": " + throwable.getMessage() + " (" + crashReport.getDescription() + ") [" + text + "]";
   }

   public static void extendCrashReport(CrashReportCategory crashReportCategory) {
      crashReportCategory.addCrashSection("OptiFine Version", OptiFineConfig.getVersion());
      crashReportCategory.addCrashSection("OptiFine Build", OptiFineConfig.getBuild());
      if (OptiFineConfig.axq() != null) {
         crashReportCategory.addCrashSection("Render Distance Chunks", OptiFineConfig.axz() + "");
         crashReportCategory.addCrashSection("Mipmaps", OptiFineConfig.getMipmapLevels() + "");
         crashReportCategory.addCrashSection("Anisotropic Filtering", OptiFineConfig.getAnisotropicFilterLevel() + "");
         crashReportCategory.addCrashSection("Antialiasing", OptiFineConfig.getAntialiasingLevel() + "");
         crashReportCategory.addCrashSection("Multitexture", OptiFineConfig.isMultiTexture() + "");
      }

      crashReportCategory.addCrashSection("Shaders", Shaders.getShaderPackName() + "");
      crashReportCategory.addCrashSection("OpenGlVersion", OptiFineConfig.openGlVersion + "");
      crashReportCategory.addCrashSection("OpenGlRenderer", OptiFineConfig.openGlRenderer + "");
      crashReportCategory.addCrashSection("OpenGlVendor", OptiFineConfig.openGlVendor + "");
      crashReportCategory.addCrashSection("CpuCount", OptiFineConfig.axs() + "");
   }
}
