import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import net.minecraft.client.ClientBrandRetriever;

public class VersionCheckThread extends Thread {
   public VersionCheckThread() {
      super("VersionCheck");
   }

   @Override
   public void run() {
      HttpURLConnection httpURLConnection = null;

      try {
         OptiFineConfig.dbg("Checking for new version");
         URL uRL = new URL("http://optifine.net/version/1.8.9/HD_U.txt");
         httpURLConnection = (HttpURLConnection)uRL.openConnection();
         if (OptiFineConfig.axq().snooperEnabled) {
            httpURLConnection.setRequestProperty("OF-MC-Version", "1.8.9");
            httpURLConnection.setRequestProperty("OF-MC-Brand", ClientBrandRetriever.getClientModName() + "");
            httpURLConnection.setRequestProperty("OF-Edition", "HD_U");
            httpURLConnection.setRequestProperty("OF-Release", "M5");
            httpURLConnection.setRequestProperty("OF-Java-Version", System.getProperty("java.version") + "");
            httpURLConnection.setRequestProperty("OF-CpuCount", OptiFineConfig.axs() + "");
            httpURLConnection.setRequestProperty("OF-OpenGL-Version", OptiFineConfig.openGlVersion + "");
            httpURLConnection.setRequestProperty("OF-OpenGL-Vendor", OptiFineConfig.openGlVendor + "");
         }

         httpURLConnection.setDoInput(true);
         httpURLConnection.setDoOutput(false);
         httpURLConnection.connect();

         try {
            InputStream inputStream = httpURLConnection.getInputStream();
            String text = OptiFineConfig.readInputStream(inputStream);
            inputStream.close();
            String[] textArray = OptiFineConfig.z(text, "\n\r");
            if (textArray.length < 1) {
               return;
            }

            String text2 = textArray[0].trim();
            OptiFineConfig.dbg("Version found: " + text2);
            if (OptiFineConfig.compareRelease(text2, "M5") > 0) {
               OptiFineConfig.setNewRelease(text2);
               return;
            }
         } finally {
            if (httpURLConnection != null) {
               httpURLConnection.disconnect();
            }
         }
      } catch (Exception exception) {
         OptiFineConfig.dbg(exception.getClass().getName() + ": " + exception.getMessage());
      }
   }
}
