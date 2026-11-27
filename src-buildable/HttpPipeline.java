import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.Proxy;
import java.net.URL;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class HttpPipeline {
   private static final Map mapConnections = new HashMap();
   public static final String HEADER_USER_AGENT = "User-Agent";
   public static final String HEADER_HOST = "Host";
   public static final String HEADER_ACCEPT = "Accept";
   public static final String HEADER_LOCATION = "Location";
   public static final String HEADER_KEEP_ALIVE = "Keep-Alive";
   public static final String HEADER_CONNECTION = "Connection";
   public static final String HEADER_VALUE_KEEP_ALIVE = "keep-alive";
   public static final String HEADER_TRANSFER_ENCODING = "Transfer-Encoding";
   public static final String HEADER_VALUE_CHUNKED = "chunked";

   public static void addRequest(String text, HttpListener httpListener) throws IOException {
      addRequest(text, httpListener, Proxy.NO_PROXY);
   }

   public static void addRequest(String text, HttpListener httpListener, Proxy proxy) throws IOException {
      OptiFineHttpRequest optiFineHttpRequest = makeRequest(text, proxy);
      HttpPipelineRequest httpPipelineRequest = new HttpPipelineRequest(optiFineHttpRequest, httpListener);
      addRequest(httpPipelineRequest);
   }

   public static OptiFineHttpRequest makeRequest(String text, Proxy proxy) throws IOException {
      URL uRL = new URL(text);
      if (!uRL.getProtocol().equals("http")) {
         throw new IOException("Only protocol http is supported: " + uRL);
      }

      String text2 = uRL.getFile();
      String text3 = uRL.getHost();
      int value = uRL.getPort();
      if (value <= 0) {
         value = 80;
      }

      String text4 = "GET";
      String text5 = "HTTP/1.1";
      LinkedHashMap linkedHashMap = new LinkedHashMap();
      linkedHashMap.put("User-Agent", "Java/" + System.getProperty("java.version"));
      linkedHashMap.put("Host", text3);
      linkedHashMap.put("Accept", "text/html, image/gif, image/png");
      linkedHashMap.put("Connection", "keep-alive");
      byte[] byteValueArray = new byte[0];
      return new OptiFineHttpRequest(text3, value, proxy, text4, text2, text5, linkedHashMap, byteValueArray);
   }

   public static void addRequest(HttpPipelineRequest httpPipelineRequest) {
      OptiFineHttpRequest optiFineHttpRequest = httpPipelineRequest.getHttpRequest();

      for (HttpPipelineConnection httpPipelineConnection = getConnection(optiFineHttpRequest.getHost(), optiFineHttpRequest.getPort(), optiFineHttpRequest.getProxy()); !httpPipelineConnection.addRequest(httpPipelineRequest); httpPipelineConnection = getConnection(optiFineHttpRequest.getHost(), optiFineHttpRequest.getPort(), optiFineHttpRequest.getProxy())) {
         removeConnection(optiFineHttpRequest.getHost(), optiFineHttpRequest.getPort(), optiFineHttpRequest.getProxy(), httpPipelineConnection);
      }
   }

   private static synchronized HttpPipelineConnection getConnection(String text, int value, Proxy proxy) {
      String text2 = makeConnectionKey(text, value, proxy);
      HttpPipelineConnection httpPipelineConnection = (HttpPipelineConnection)mapConnections.get(text2);
      if (httpPipelineConnection == null) {
         httpPipelineConnection = new HttpPipelineConnection(text, value, proxy);
         mapConnections.put(text2, httpPipelineConnection);
      }

      return httpPipelineConnection;
   }

   private static synchronized void removeConnection(String text, int value, Proxy proxy, HttpPipelineConnection httpPipelineConnection) {
      String text2 = makeConnectionKey(text, value, proxy);
      HttpPipelineConnection httpPipelineConnection2 = (HttpPipelineConnection)mapConnections.get(text2);
      if (httpPipelineConnection2 == httpPipelineConnection) {
         mapConnections.remove(text2);
      }
   }

   private static String makeConnectionKey(String text, int value, Proxy proxy) {
      return text + ":" + value + "-" + proxy;
   }

   public static byte[] get(String text) throws IOException {
      return get(text, Proxy.NO_PROXY);
   }

   public static byte[] get(String text, Proxy proxy) throws IOException {
      if (text.startsWith("file:")) {
         URL uRL = new URL(text);
         InputStream inputStream = uRL.openStream();
         return OptiFineConfig.readAll(inputStream);
      } else {
         OptiFineHttpRequest optiFineHttpRequest = makeRequest(text, proxy);
         OptiFineHttpResponse optiFineHttpResponse = executeRequest(optiFineHttpRequest);
         if (optiFineHttpResponse.getStatus() / 100 != 2) {
            throw new IOException("HTTP response: " + optiFineHttpResponse.getStatus());
         } else {
            return optiFineHttpResponse.getBody();
         }
      }
   }

   public static OptiFineHttpResponse executeRequest(OptiFineHttpRequest optiFineHttpRequest) throws IOException {
      final HashMap map = new HashMap();
      String text = "Response";
      String text2 = "Exception";
      HttpListener httpListener = new HttpListener() {
         @Override
         public void onResponse(OptiFineHttpRequest optiFineHttpRequest, OptiFineHttpResponse optiFineHttpResponse) {
            synchronized (map) {
               map.put("Response", optiFineHttpResponse);
               map.notifyAll();
            }
         }

         @Override
         public void onError(OptiFineHttpRequest optiFineHttpRequest, Exception exception) {
            synchronized (map) {
               map.put("Exception", exception);
               map.notifyAll();
            }
         }
      };
      synchronized (map) {
         HttpPipelineRequest httpPipelineRequest = new HttpPipelineRequest(optiFineHttpRequest, httpListener);
         addRequest(httpPipelineRequest);

         try {
            map.wait();
         } catch (InterruptedException interruptedException) {
            throw new InterruptedIOException("Interrupted");
         }

         Exception exception = (Exception)map.get("Exception");
         if (exception != null) {
            if (exception instanceof IOException) {
               throw (IOException)exception;
            } else if (exception instanceof RuntimeException) {
               throw (RuntimeException)exception;
            } else {
               throw new RuntimeException(exception.getMessage(), exception);
            }
         } else {
            OptiFineHttpResponse optiFineHttpResponse = (OptiFineHttpResponse)map.get("Response");
            if (optiFineHttpResponse == null) {
               throw new IOException("Response is null");
            } else {
               return optiFineHttpResponse;
            }
         }
      }
   }

   public static boolean hasActiveRequests() {
      for (HttpPipelineConnection httpPipelineConnection : (Iterable<HttpPipelineConnection>)mapConnections.values()) {
         if (httpPipelineConnection.hasActiveRequests()) {
            return true;
         }
      }

      return false;
   }
}
