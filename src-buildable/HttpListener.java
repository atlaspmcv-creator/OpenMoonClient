public interface HttpListener {
   void onResponse(OptiFineHttpRequest optiFineHttpRequest, OptiFineHttpResponse optiFineHttpResponse);

   void onError(OptiFineHttpRequest optiFineHttpRequest, Exception exception);
}
