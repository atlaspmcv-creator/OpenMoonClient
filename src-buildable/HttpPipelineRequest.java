public class HttpPipelineRequest {
   private OptiFineHttpRequest bax = null;
   private HttpListener bay = null;
   private boolean closed = false;

   public HttpPipelineRequest(OptiFineHttpRequest optiFineHttpRequest, HttpListener httpListener) {
      this.bax = optiFineHttpRequest;
      this.bay = httpListener;
   }

   public OptiFineHttpRequest getHttpRequest() {
      return this.bax;
   }

   public HttpListener getHttpListener() {
      return this.bay;
   }

   public boolean isClosed() {
      return this.closed;
   }

   public void setClosed(boolean flag) {
      this.closed = flag;
   }
}
