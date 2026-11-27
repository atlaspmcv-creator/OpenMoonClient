import java.io.BufferedOutputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Proxy;
import java.net.Socket;
import java.util.LinkedList;
import java.util.List;
import java.util.regex.Pattern;

public class HttpPipelineConnection {
   private String bab = null;
   private int port = 0;
   private Proxy proxy = Proxy.NO_PROXY;
   private final List<HttpPipelineRequest> bac = new LinkedList<>();
   private final List<HttpPipelineRequest> bad = new LinkedList<>();
   private Socket bae = null;
   private InputStream inputStream = null;
   private OutputStream baf = null;
   private HttpPipelineSender bag = null;
   private HttpPipelineReceiver bah = null;
   private int bai = 0;
   private boolean baj = false;
   private long bak = 5000L;
   private int bal = 1000;
   private long bam = System.currentTimeMillis();
   private boolean ban = false;
   private static final String bao = "\n";
   public static final int bap = 5000;
   public static final int baq = 5000;
   private static final Pattern bar = Pattern.compile("^[a-zA-Z]+://.*");

   public HttpPipelineConnection(String text, int value) {
      this(text, value, Proxy.NO_PROXY);
   }

   public HttpPipelineConnection(String text, int value, Proxy proxy2) {
      this.bab = text;
      this.port = value;
      this.proxy = proxy2;
      this.bag = new HttpPipelineSender(this);
      this.bag.start();
      this.bah = new HttpPipelineReceiver(this);
      this.bah.start();
   }

   public synchronized boolean addRequest(HttpPipelineRequest httpPipelineRequest) {
      if (this.isClosed()) {
         return false;
      }

      this.addRequest(httpPipelineRequest, this.bac);
      this.addRequest(httpPipelineRequest, this.bad);
      this.bai++;
      return true;
   }

   private void addRequest(HttpPipelineRequest httpPipelineRequest, List<HttpPipelineRequest> list) {
      list.add(httpPipelineRequest);
      this.notifyAll();
   }

   public synchronized void setSocket(Socket socket) throws IOException {
      if (!this.ban) {
         if (this.bae != null) {
            throw new IllegalArgumentException("Already connected");
         }

         this.bae = socket;
         this.bae.setTcpNoDelay(true);
         this.inputStream = this.bae.getInputStream();
         this.baf = new BufferedOutputStream(this.bae.getOutputStream());
         this.onActivity();
         this.notifyAll();
      }
   }

   public synchronized OutputStream getOutputStream() throws IOException, InterruptedException {
      while (this.baf == null) {
         this.checkTimeout();
         this.wait(1000L);
      }

      return this.baf;
   }

   public synchronized InputStream getInputStream() throws IOException, InterruptedException {
      while (this.inputStream == null) {
         this.checkTimeout();
         this.wait(1000L);
      }

      return this.inputStream;
   }

   public synchronized HttpPipelineRequest getNextRequestSend() throws InterruptedException, IOException {
      if (this.bad.size() == 0 && this.baf != null) {
         this.baf.flush();
      }

      return this.getNextRequest(this.bad, true);
   }

   public synchronized HttpPipelineRequest getNextRequestReceive() throws InterruptedException {
      return this.getNextRequest(this.bac, false);
   }

   private HttpPipelineRequest getNextRequest(List<HttpPipelineRequest> list, boolean flag) throws InterruptedException {
      while (list.size() == 0) {
         this.checkTimeout();
         this.wait(1000L);
      }

      this.onActivity();
      return flag ? (HttpPipelineRequest)list.remove(0) : (HttpPipelineRequest)list.get(0);
   }

   private void checkTimeout() {
      if (this.bae != null) {
         long longValue = this.bak;
         if (this.bac.size() > 0) {
            longValue = 5000L;
         }

         long longValue2 = System.currentTimeMillis();
         if (longValue2 > this.bam + longValue) {
            this.terminate(new InterruptedException("Timeout " + longValue));
         }
      }
   }

   private void onActivity() {
      this.bam = System.currentTimeMillis();
   }

   public synchronized void onRequestSent(HttpPipelineRequest httpPipelineRequest) {
      if (!this.ban) {
         this.onActivity();
      }
   }

   public synchronized void onResponseReceived(HttpPipelineRequest httpPipelineRequest, OptiFineHttpResponse optiFineHttpResponse) {
      if (!this.ban) {
         this.baj = true;
         this.onActivity();
         if (this.bac.size() <= 0 || this.bac.get(0) != httpPipelineRequest) {
            throw new IllegalArgumentException("Response out of order: " + httpPipelineRequest);
         }

         this.bac.remove(0);
         httpPipelineRequest.setClosed(true);
         String text = optiFineHttpResponse.id("Location");
         if (optiFineHttpResponse.getStatus() / 100 == 3 && text != null && httpPipelineRequest.getHttpRequest().getRedirects() < 5) {
            try {
               text = this.normalizeUrl(text, httpPipelineRequest.getHttpRequest());
               OptiFineHttpRequest optiFineHttpRequest = HttpPipeline.makeRequest(text, httpPipelineRequest.getHttpRequest().getProxy());
               optiFineHttpRequest.setRedirects(httpPipelineRequest.getHttpRequest().getRedirects() + 1);
               HttpPipelineRequest httpPipelineRequest2 = new HttpPipelineRequest(optiFineHttpRequest, httpPipelineRequest.getHttpListener());
               HttpPipeline.addRequest(httpPipelineRequest2);
            } catch (IOException iOException) {
               httpPipelineRequest.getHttpListener().onError(httpPipelineRequest.getHttpRequest(), iOException);
            }
         } else {
            HttpListener httpListener = httpPipelineRequest.getHttpListener();
            httpListener.onResponse(httpPipelineRequest.getHttpRequest(), optiFineHttpResponse);
         }

         this.checkResponseHeader(optiFineHttpResponse);
      }
   }

   private String normalizeUrl(String text, OptiFineHttpRequest optiFineHttpRequest) {
      if (bar.matcher(text).matches()) {
         return text;
      }

      if (text.startsWith("//")) {
         return "http:" + text;
      }

      String text2 = optiFineHttpRequest.getHost();
      if (optiFineHttpRequest.getPort() != 80) {
         text2 = text2 + ":" + optiFineHttpRequest.getPort();
      }

      if (text.startsWith("/")) {
         return "http://" + text2 + text;
      }

      String text3 = optiFineHttpRequest.getFile();
      int value = text3.lastIndexOf("/");
      return value >= 0 ? "http://" + text2 + text3.substring(0, value + 1) + text : "http://" + text2 + "/" + text;
   }

   private void checkResponseHeader(OptiFineHttpResponse optiFineHttpResponse) {
      String text = optiFineHttpResponse.id("Connection");
      if (text != null && !text.equalsIgnoreCase("keep-alive")) {
         this.terminate(new EOFException("Connection not keep-alive"));
      }

      String text2 = optiFineHttpResponse.id("Keep-Alive");
      if (text2 != null) {
         String[] textArray = OptiFineConfig.z(text2, ",;");

         for (String text3 : textArray) {
            String[] textArray2 = this.split(text3, '=');
            if (textArray2.length >= 2) {
               if (textArray2[0].equals("timeout")) {
                  int value = OptiFineConfig.parseInt(textArray2[1], -1);
                  if (value > 0) {
                     this.bak = value * 1000L;
                  }
               }

               if (textArray2[0].equals("max")) {
                  int value2 = OptiFineConfig.parseInt(textArray2[1], -1);
                  if (value2 > 0) {
                     this.bal = value2;
                  }
               }
            }
         }
      }
   }

   private String[] split(String text, char character) {
      int value = text.indexOf(character);
      if (value < 0) {
         return new String[]{text};
      }

      String text2 = text.substring(0, value);
      String text3 = text.substring(value + 1);
      return new String[]{text2, text3};
   }

   public synchronized void onExceptionSend(HttpPipelineRequest httpPipelineRequest, Exception exception) {
      this.terminate(exception);
   }

   public synchronized void onExceptionReceive(HttpPipelineRequest httpPipelineRequest, Exception exception) {
      this.terminate(exception);
   }

   private synchronized void terminate(Exception exception) {
      if (!this.ban) {
         this.ban = true;
         this.terminateRequests(exception);
         if (this.bag != null) {
            this.bag.interrupt();
         }

         if (this.bah != null) {
            this.bah.interrupt();
         }

         try {
            if (this.bae != null) {
               this.bae.close();
            }
         } catch (IOException iOException) {
         }

         this.bae = null;
         this.inputStream = null;
         this.baf = null;
      }
   }

   private void terminateRequests(Exception exception) {
      if (this.bac.size() > 0) {
         if (!this.baj) {
            HttpPipelineRequest httpPipelineRequest = this.bac.remove(0);
            httpPipelineRequest.getHttpListener().onError(httpPipelineRequest.getHttpRequest(), exception);
            httpPipelineRequest.setClosed(true);
         }

         while (this.bac.size() > 0) {
            HttpPipelineRequest httpPipelineRequest2 = this.bac.remove(0);
            HttpPipeline.addRequest(httpPipelineRequest2);
         }
      }
   }

   public synchronized boolean isClosed() {
      return this.ban || this.bai >= this.bal;
   }

   public int getCountRequests() {
      return this.bai;
   }

   public synchronized boolean hasActiveRequests() {
      return this.bac.size() > 0;
   }

   public String getHost() {
      return this.bab;
   }

   public int getPort() {
      return this.port;
   }

   public Proxy getProxy() {
      return this.proxy;
   }
}
