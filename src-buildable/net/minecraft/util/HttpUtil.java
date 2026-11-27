package net.minecraft.util;

import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.ListeningExecutorService;
import com.google.common.util.concurrent.MoreExecutors;
import com.google.common.util.concurrent.ThreadFactoryBuilder;
import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.Proxy;
import java.net.ServerSocket;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
import net.minecraft.server.MinecraftServer;
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.IOUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class HttpUtil {
   public static final ListeningExecutorService field_180193_a = MoreExecutors.listeningDecorator(
      Executors.newCachedThreadPool(new ThreadFactoryBuilder().setDaemon(true).setNameFormat("Downloader %d").build())
   );
   private static final AtomicInteger downloadThreadsStarted = new AtomicInteger(0);
   private static final Logger logger = LogManager.getLogger();

   public static String buildPostString(Map<String, Object> var0) {
      StringBuilder var1 = new StringBuilder();

      for (Entry var3 : var0.entrySet()) {
         if (var1.length() > 0) {
            var1.append('&');
         }

         var1.append(URLEncoder.encode((String)var3.getKey(), StandardCharsets.UTF_8));
         if (var3.getValue() != null) {
            var1.append('=');
            var1.append(URLEncoder.encode(var3.getValue().toString(), StandardCharsets.UTF_8));
         }
      }

      return var1.toString();
   }

   public static String postMap(URL var0, Map<String, Object> var1, boolean var2) {
      return post(var0, buildPostString(var1), var2);
   }

   private static String post(URL var0, String var1, boolean var2) {
      try {
         Proxy var3 = MinecraftServer.getServer() == null ? null : MinecraftServer.getServer().getServerProxy();
         if (var3 == null) {
            var3 = Proxy.NO_PROXY;
         }

         HttpURLConnection var4 = (HttpURLConnection)var0.openConnection(var3);
         var4.setRequestMethod("POST");
         var4.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
         var4.setRequestProperty("Content-Length", var1.getBytes().length + "");
         var4.setRequestProperty("Content-Language", "en-US");
         var4.setUseCaches(false);
         var4.setDoInput(true);
         var4.setDoOutput(true);
         DataOutputStream var5 = new DataOutputStream(var4.getOutputStream());
         var5.writeBytes(var1);
         var5.flush();
         var5.close();
         BufferedReader var6 = new BufferedReader(new InputStreamReader(var4.getInputStream()));
         StringBuilder var7 = new StringBuilder();

         String var8;
         while ((var8 = var6.readLine()) != null) {
            var7.append(var8);
            var7.append('\r');
         }

         var6.close();
         return var7.toString();
      } catch (Exception var9) {
         if (!var2) {
            logger.error("Could not post to " + var0, var9);
         }

         return "";
      }
   }

   public static ListenableFuture<Object> downloadResourcePack(File var0, String var1, Map<String, String> var2, int var3, IProgressUpdate var4, Proxy var5) {
      return field_180193_a.submit(() -> {
         HttpURLConnection var6 = null;
         InputStream var7 = null;
         DataOutputStream var8 = null;
         if (var4 != null) {
            var4.resetProgressAndMessage("Downloading Resource Pack");
            var4.displayLoadingString("Making Request...");
         }

         try {
            byte[] var9 = new byte[4096];
            URL var23 = new URL(var1);
            var6 = (HttpURLConnection)var23.openConnection(var5);
            float var11 = 0.0F;
            float var12 = var2.entrySet().size();

            for (Entry var14 : var2.entrySet()) {
               var6.setRequestProperty((String)var14.getKey(), (String)var14.getValue());
               if (var4 != null) {
                  var4.setLoadingProgress((int)(++var11 / var12 * 100.0F));
               }
            }

            var7 = var6.getInputStream();
            var12 = var6.getContentLength();
            int var25 = var6.getContentLength();
            if (var4 != null) {
               var4.displayLoadingString(String.format("Downloading file (%.2f MB)...", var12 / 1000.0F / 1000.0F));
            }

            if (var0.exists()) {
               long var26 = var0.length();
               if (var26 == var25) {
                  if (var4 != null) {
                     var4.setDoneWorking();
                  }

                  return;
               }

               logger.warn("Deleting " + var0 + " as it does not match what we currently have (" + var25 + " vs our " + var26 + ").");
               FileUtils.deleteQuietly(var0);
            } else if (var0.getParentFile() != null) {
               var0.getParentFile().mkdirs();
            }

            var8 = new DataOutputStream(new FileOutputStream(var0));
            if (var3 > 0 && var12 > var3) {
               if (var4 != null) {
                  var4.setDoneWorking();
               }

               throw new IOException("Filesize is bigger than maximum allowed (file is " + var11 + ", limit is " + var3 + ")");
            }

            int var27 = 0;

            while (true) {
               if ((var27 = var7.read(var9)) < 0) {
                  if (var4 != null) {
                     var4.setDoneWorking();
                  }

                  return;
               }

               var11 += var27;
               if (var4 != null) {
                  var4.setLoadingProgress((int)(var11 / var12 * 100.0F));
               }

               if (var3 > 0 && var11 > var3) {
                  if (var4 != null) {
                     var4.setDoneWorking();
                  }

                  throw new IOException("Filesize was bigger than maximum allowed (got >= " + var11 + ", limit was " + var3 + ")");
               }

               if (Thread.interrupted()) {
                  logger.error("INTERRUPTED");
                  if (var4 != null) {
                     var4.setDoneWorking();
                  }
                  break;
               }

               var8.write(var9, 0, var27);
            }
         } catch (Throwable var21) {
            var21.printStackTrace();
            if (var6 != null) {
               InputStream var10 = var6.getErrorStream();

               try {
                  logger.error(IOUtils.toString(var10));
               } catch (IOException var20) {
                  var20.printStackTrace();
               }
            }

            if (var4 != null) {
               var4.setDoneWorking();
            }

            return;
         } finally {
            IOUtils.closeQuietly(var7);
            IOUtils.closeQuietly(var8);
         }
      });
   }

   public static int getSuitableLanPort() throws IOException {
      ServerSocket var0 = null;
      int var1 = -1;

      try {
         var0 = new ServerSocket(0);
         var1 = var0.getLocalPort();
      } finally {
         try {
            if (var0 != null) {
               var0.close();
            }
         } catch (IOException var8) {
         }
      }

      return var1;
   }

   public static String get(URL var0) throws IOException {
      HttpURLConnection var1 = (HttpURLConnection)var0.openConnection();
      var1.setRequestMethod("GET");
      BufferedReader var2 = new BufferedReader(new InputStreamReader(var1.getInputStream()));
      StringBuilder var3 = new StringBuilder();

      String var4;
      while ((var4 = var2.readLine()) != null) {
         var3.append(var4);
         var3.append('\r');
      }

      var2.close();
      return var3.toString();
   }
}
