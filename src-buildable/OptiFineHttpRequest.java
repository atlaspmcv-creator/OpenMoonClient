import java.net.Proxy;
import java.util.LinkedHashMap;
import java.util.Map;

public class OptiFineHttpRequest {
   private String bab = null;
   private int port = 0;
   private Proxy proxy = Proxy.NO_PROXY;
   private String method = null;
   private String file = null;
   private String http = null;
   private Map<String, String> headers = new LinkedHashMap<>();
   private byte[] body = null;
   private int redirects = 0;
   public static final String METHOD_GET = "GET";
   public static final String METHOD_HEAD = "HEAD";
   public static final String METHOD_POST = "POST";
   public static final String HTTP_1_0 = "HTTP/1.0";
   public static final String HTTP_1_1 = "HTTP/1.1";

   public OptiFineHttpRequest(String text, int value, Proxy proxy2, String text2, String text3, String text4, Map<String, String> map, byte[] byteValueArray) {
      this.bab = text;
      this.port = value;
      this.proxy = proxy2;
      this.method = text2;
      this.file = text3;
      this.http = text4;
      this.headers = map;
      this.body = byteValueArray;
   }

   public String getHost() {
      return this.bab;
   }

   public int getPort() {
      return this.port;
   }

   public String getMethod() {
      return this.method;
   }

   public String getFile() {
      return this.file;
   }

   public String getHttp() {
      return this.http;
   }

   public Map<String, String> getHeaders() {
      return this.headers;
   }

   public byte[] getBody() {
      return this.body;
   }

   public int getRedirects() {
      return this.redirects;
   }

   public void setRedirects(int value) {
      this.redirects = value;
   }

   public Proxy getProxy() {
      return this.proxy;
   }
}
