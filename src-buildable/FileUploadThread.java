import java.util.Map;

public class FileUploadThread extends Thread {
   private final String urlString;
   private final Map headers;
   private final byte[] content;
   private final IFileUploadListener listener;

   public FileUploadThread(String text, Map map, byte[] byteValueArray, IFileUploadListener iFileUploadListener) {
      this.urlString = text;
      this.headers = map;
      this.content = byteValueArray;
      this.listener = iFileUploadListener;
   }

   @Override
   public void run() {
      try {
         HttpUtils.post(this.urlString, this.headers, this.content);
         this.listener.fileUploadFinished(this.urlString, this.content, null);
      } catch (Exception exception) {
         this.listener.fileUploadFinished(this.urlString, this.content, exception);
      }
   }

   public String getUrlString() {
      return this.urlString;
   }

   public byte[] getContent() {
      return this.content;
   }

   public IFileUploadListener getListener() {
      return this.listener;
   }
}
