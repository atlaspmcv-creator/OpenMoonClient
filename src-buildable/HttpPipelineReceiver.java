import java.io.ByteArrayOutputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.LinkedHashMap;

public class HttpPipelineReceiver extends Thread {
   private HttpPipelineConnection bas = null;
   private static final Charset bat = StandardCharsets.US_ASCII;
   private static final String bau = "Content-Length";
   private static final char bav = '\r';
   private static final char baw = '\n';

   public HttpPipelineReceiver(HttpPipelineConnection httpPipelineConnection) {
      super("HttpPipelineReceiver");
      this.bas = httpPipelineConnection;
   }

   @Override
   public void run() {
      while (!Thread.interrupted()) {
         HttpPipelineRequest httpPipelineRequest = null;

         try {
            httpPipelineRequest = this.bas.getNextRequestReceive();
            InputStream inputStream = this.bas.getInputStream();
            OptiFineHttpResponse optiFineHttpResponse = this.readResponse(inputStream);
            this.bas.onResponseReceived(httpPipelineRequest, optiFineHttpResponse);
         } catch (InterruptedException interruptedException) {
            return;
         } catch (Exception exception) {
            this.bas.onExceptionReceive(httpPipelineRequest, exception);
         }
      }
   }

   private OptiFineHttpResponse readResponse(InputStream inputStream) throws IOException {
      String text = this.readLine(inputStream);
      String[] textArray = OptiFineConfig.z(text, " ");
      if (textArray.length < 3) {
         throw new IOException("Invalid status line: " + text);
      }

      String text2 = textArray[0];
      int value = OptiFineConfig.parseInt(textArray[1], 0);
      String text3 = textArray[2];
      LinkedHashMap linkedHashMap = new LinkedHashMap();

      while (true) {
         String text4 = this.readLine(inputStream);
         if (text4.length() == 0) {
            byte[] byteValueArray = null;
            String text5 = (String)linkedHashMap.get("Content-Length");
            if (text5 != null) {
               int value2 = OptiFineConfig.parseInt(text5, -1);
               if (value2 > 0) {
                  byteValueArray = new byte[value2];
                  this.readFull(byteValueArray, inputStream);
               }
            } else {
               String text6 = (String)linkedHashMap.get("Transfer-Encoding");
               if (OptiFineConfig.equals(text6, "chunked")) {
                  byteValueArray = this.readContentChunked(inputStream);
               }
            }

            return new OptiFineHttpResponse(value, text, linkedHashMap, byteValueArray);
         }

         int value3 = text4.indexOf(":");
         if (value3 > 0) {
            String text7 = text4.substring(0, value3).trim();
            String text8 = text4.substring(value3 + 1).trim();
            linkedHashMap.put(text7, text8);
         }
      }
   }

   private byte[] readContentChunked(InputStream inputStream) throws IOException {
      ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();

      int value;
      do {
         String text = this.readLine(inputStream);
         String[] textArray = OptiFineConfig.z(text, "; ");
         value = Integer.parseInt(textArray[0], 16);
         byte[] byteValueArray = new byte[value];
         this.readFull(byteValueArray, inputStream);
         byteArrayOutputStream.write(byteValueArray);
         this.readLine(inputStream);
      } while (value != 0);

      return byteArrayOutputStream.toByteArray();
   }

   private void readFull(byte[] byteValueArray, InputStream inputStream) throws IOException {
      int value = 0;

      while (value < byteValueArray.length) {
         int value2 = inputStream.read(byteValueArray, value, byteValueArray.length - value);
         if (value2 < 0) {
            throw new EOFException();
         }

         value += value2;
      }
   }

   private String readLine(InputStream inputStream) throws IOException {
      ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
      int value = -1;
      boolean flag = false;

      while (true) {
         int value2 = inputStream.read();
         if (value2 < 0) {
            break;
         }

         byteArrayOutputStream.write(value2);
         if (value == 13 && value2 == 10) {
            flag = true;
            break;
         }

         value = value2;
      }

      String text = byteArrayOutputStream.toString(bat);
      if (flag) {
         text = text.substring(0, text.length() - 2);
      }

      return text;
   }
}
