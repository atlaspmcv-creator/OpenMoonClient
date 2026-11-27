import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import net.minecraft.client.Minecraft;

public class HttpUtils {
   private static String playerItemsUrl = null;
   public static final String SERVER_URL = "http://s.optifine.net";
   public static final String POST_URL = "http://optifine.net";

   public static byte[] get(String text) throws IOException {
      HttpURLConnection httpURLConnection = null;

      byte[] byteValueArray;
      try {
         URL uRL = new URL(text);
         httpURLConnection = (HttpURLConnection)uRL.openConnection(Minecraft.getMinecraft().getProxy());
         httpURLConnection.setDoInput(true);
         httpURLConnection.setDoOutput(false);
         httpURLConnection.connect();
         if (httpURLConnection.getResponseCode() / 100 != 2) {
            if (httpURLConnection.getErrorStream() != null) {
               OptiFineConfig.readAll(httpURLConnection.getErrorStream());
            }

            throw new IOException("HTTP response: " + httpURLConnection.getResponseCode());
         }

         InputStream inputStream = httpURLConnection.getInputStream();
         byte[] byteValueArray2 = new byte[httpURLConnection.getContentLength()];
         int value = 0;

         do {
            int value2 = inputStream.read(byteValueArray2, value, byteValueArray2.length - value);
            if (value2 < 0) {
               throw new IOException("Input stream closed: " + text);
            }

            value += value2;
         } while (value < byteValueArray2.length);

         byteValueArray = byteValueArray2;
      } finally {
         if (httpURLConnection != null) {
            httpURLConnection.disconnect();
         }
      }

      return byteValueArray;
   }

   public static String post(String text, Map map, byte[] byteValueArray) throws IOException {
      HttpURLConnection httpURLConnection = null;

      String text2;
      try {
         URL uRL = new URL(text);
         httpURLConnection = (HttpURLConnection)uRL.openConnection(Minecraft.getMinecraft().getProxy());
         httpURLConnection.setRequestMethod("POST");
         if (map != null) {
            for (String text3 : (Iterable<String>)map.keySet()) {
               String text4 = map.get(text3) + "";
               httpURLConnection.setRequestProperty(text3, text4);
            }
         }

         httpURLConnection.setRequestProperty("Content-Type", "text/plain");
         httpURLConnection.setRequestProperty("Content-Length", byteValueArray.length + "");
         httpURLConnection.setRequestProperty("Content-Language", "en-US");
         httpURLConnection.setUseCaches(false);
         httpURLConnection.setDoInput(true);
         httpURLConnection.setDoOutput(true);
         OutputStream outputStream = httpURLConnection.getOutputStream();
         outputStream.write(byteValueArray);
         outputStream.flush();
         outputStream.close();
         InputStream inputStream = httpURLConnection.getInputStream();
         InputStreamReader inputStreamReader = new InputStreamReader(inputStream, StandardCharsets.US_ASCII);
         BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
         StringBuilder stringBuilder = new StringBuilder();

         String text5;
         while ((text5 = bufferedReader.readLine()) != null) {
            stringBuilder.append(text5);
            stringBuilder.append('\r');
         }

         bufferedReader.close();
         text2 = stringBuilder.toString();
      } finally {
         if (httpURLConnection != null) {
            httpURLConnection.disconnect();
         }
      }

      return text2;
   }

   public static synchronized String getPlayerItemsUrl() {
      if (playerItemsUrl == null) {
         try {
            boolean flag = OptiFineConfig.parseBoolean(System.getProperty("player.models.local"), false);
            if (flag) {
               File file = Minecraft.getMinecraft().mcDataDir;
               File file2 = new File(file, "playermodels");
               playerItemsUrl = file2.toURI().toURL().toExternalForm();
            }
         } catch (Exception exception) {
            OptiFineConfig.warn(exception.getClass().getName() + ": " + exception.getMessage());
         }

         if (playerItemsUrl == null) {
            playerItemsUrl = "http://s.optifine.net";
         }
      }

      return playerItemsUrl;
   }
}
