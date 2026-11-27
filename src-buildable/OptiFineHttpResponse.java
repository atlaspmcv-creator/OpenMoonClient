import java.util.LinkedHashMap;
import java.util.Map;

public class OptiFineHttpResponse {
   private int status = 0;
   private String statusLine = null;
   private Map<String, String> headers = new LinkedHashMap<>();
   private byte[] body = null;

   public OptiFineHttpResponse(int value, String text, Map map, byte[] byteValueArray) {
      this.status = value;
      this.statusLine = text;
      this.headers = map;
      this.body = byteValueArray;
   }

   public int getStatus() {
      return this.status;
   }

   public String getStatusLine() {
      return this.statusLine;
   }

   public Map getHeaders() {
      return this.headers;
   }

   public String id(String text) {
      return this.headers.get(text);
   }

   public byte[] getBody() {
      return this.body;
   }
}
