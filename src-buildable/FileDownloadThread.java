import net.minecraft.client.Minecraft;

public class FileDownloadThread extends Thread {
   private String urlString = null;
   private IFileDownloadListener listener = null;

   public FileDownloadThread(String text, IFileDownloadListener iFileDownloadListener) {
      this.urlString = text;
      this.listener = iFileDownloadListener;
   }

   @Override
   public void run() {
      try {
         byte[] byteValueArray = HttpPipeline.get(this.urlString, Minecraft.getMinecraft().getProxy());
         this.listener.fileDownloadFinished(this.urlString, byteValueArray, null);
      } catch (Exception exception) {
         this.listener.fileDownloadFinished(this.urlString, null, exception);
      }
   }

   public String getUrlString() {
      return this.urlString;
   }

   public IFileDownloadListener getListener() {
      return this.listener;
   }
}
