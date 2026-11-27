import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.Socket;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Map;

public class HttpPipelineSender extends Thread {
   private HttpPipelineConnection bas = null;
   private static final String baz = "\r\n";
   private static final Charset ASCII = StandardCharsets.US_ASCII;

   public HttpPipelineSender(HttpPipelineConnection httpPipelineConnection) {
      super("HttpPipelineSender");
      this.bas = httpPipelineConnection;
   }

   @Override
   public void run() {
      HttpPipelineRequest httpPipelineRequest = null;

      try {
         this.connect();

         while (!Thread.interrupted()) {
            httpPipelineRequest = this.bas.getNextRequestSend();
            OptiFineHttpRequest optiFineHttpRequest = httpPipelineRequest.getHttpRequest();
            OutputStream outputStream = this.bas.getOutputStream();
            this.writeRequest(optiFineHttpRequest, outputStream);
            this.bas.onRequestSent(httpPipelineRequest);
         }
      } catch (InterruptedException interruptedException) {
      } catch (Exception exception) {
         this.bas.onExceptionSend(httpPipelineRequest, exception);
      }
   }

   private void connect() throws IOException {
      String text = this.bas.getHost();
      int value = this.bas.getPort();
      Proxy proxy = this.bas.getProxy();
      Socket socket = new Socket(proxy);
      socket.connect(new InetSocketAddress(text, value), 5000);
      this.bas.setSocket(socket);
   }

   private void writeRequest(OptiFineHttpRequest optiFineHttpRequest, OutputStream outputStream) throws IOException {
      this.writeLine(outputStream, optiFineHttpRequest.getMethod() + " " + optiFineHttpRequest.getFile() + " " + optiFineHttpRequest.getHttp() + "\r\n");
      Map map = optiFineHttpRequest.getHeaders();

      for (String text : (Iterable<String>)(Iterable)map.keySet()) {
         String text2 = optiFineHttpRequest.getHeaders().get(text);
         this.writeLine(outputStream, text + ": " + text2 + "\r\n");
      }

      this.writeLine(outputStream, "\r\n");
   }

   private void writeLine(OutputStream outputStream, String text) throws IOException {
      byte[] byteValueArray = text.getBytes(ASCII);
      outputStream.write(byteValueArray);
   }
}
