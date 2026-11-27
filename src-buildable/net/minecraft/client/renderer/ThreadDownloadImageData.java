package net.minecraft.client.renderer;

import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.Proxy;
import java.net.URL;
import java.net.Proxy.Type;
import java.util.concurrent.atomic.AtomicInteger;
import javax.imageio.ImageIO;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.SimpleTexture;
import net.minecraft.client.renderer.texture.TextureUtil;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.util.ResourceLocation;
import org.apache.commons.io.FileUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ThreadDownloadImageData extends SimpleTexture {
   private static final Logger logger = LogManager.getLogger();
   private static final AtomicInteger threadDownloadCounter = new AtomicInteger(0);
   private final File cacheFile;
   private final String imageUrl;
   private final IImageBuffer imageBuffer;
   private BufferedImage bufferedImage;
   private Thread imageThread;
   private boolean textureUploaded;
   public Boolean imageFound = null;
   public boolean pipeline = false;

   public ThreadDownloadImageData(File var1, String var2, ResourceLocation var3, IImageBuffer var4) {
      super(var3);
      this.cacheFile = var1;
      this.imageUrl = var2;
      this.imageBuffer = var4;
   }

   private void checkTextureUploaded() {
      if (!this.textureUploaded && this.bufferedImage != null) {
         this.textureUploaded = true;
         if (this.textureLocation != null) {
            this.deleteGlTexture();
         }

         if (cak.axp()) {
            cwn.a(super.getGlTextureId(), this.bufferedImage, false, false, cak.Jx(), this.textureLocation, this.VL());
         } else {
            TextureUtil.uploadTextureImage(super.getGlTextureId(), this.bufferedImage);
         }
      }
   }

   @Override
   public int getGlTextureId() {
      this.checkTextureUploaded();
      return super.getGlTextureId();
   }

   public void setBufferedImage(BufferedImage var1) {
      this.bufferedImage = var1;
      if (this.imageBuffer != null) {
         this.imageBuffer.skinAvailable();
      }

      this.imageFound = this.bufferedImage != null;
   }

   @Override
   public void loadTexture(IResourceManager var1) throws IOException {
      if (this.bufferedImage == null && this.textureLocation != null) {
         super.loadTexture(var1);
      }

      if (this.imageThread == null) {
         if (this.cacheFile != null && this.cacheFile.isFile()) {
            logger.debug("Loading http texture from local cache ({})", new Object[]{this.cacheFile});

            try {
               this.bufferedImage = ImageIO.read(this.cacheFile);
               if (this.imageBuffer != null) {
                  this.setBufferedImage(this.imageBuffer.parseUserSkin(this.bufferedImage));
               }

               this.Tq();
            } catch (IOException var3) {
               logger.error("Couldn't load skin " + this.cacheFile, var3);
               this.loadTextureFromServer();
            }
         } else {
            this.loadTextureFromServer();
         }
      }
   }

   protected void loadTextureFromServer() {
      this.imageThread = new Thread("Texture Downloader #" + threadDownloadCounter.incrementAndGet()) {
         @Override
         public void run() {
            HttpURLConnection var1 = null;
            ThreadDownloadImageData.logger
               .debug("Downloading http texture from {} to {}", new Object[]{ThreadDownloadImageData.this.imageUrl, ThreadDownloadImageData.this.cacheFile});
            if (ThreadDownloadImageData.this.To()) {
               ThreadDownloadImageData.this.Tp();
            } else {
               try {
                  var1 = (HttpURLConnection)new URL(ThreadDownloadImageData.this.imageUrl).openConnection(Minecraft.getMinecraft().getProxy());
                  var1.setDoInput(true);
                  var1.setDoOutput(false);
                  var1.connect();
                  if (var1.getResponseCode() / 100 == 2) {
                     BufferedImage var2;
                     if (ThreadDownloadImageData.this.cacheFile != null) {
                        FileUtils.copyInputStreamToFile(var1.getInputStream(), ThreadDownloadImageData.this.cacheFile);
                        var2 = ImageIO.read(ThreadDownloadImageData.this.cacheFile);
                     } else {
                        var2 = TextureUtil.readBufferedImage(var1.getInputStream());
                     }

                     if (ThreadDownloadImageData.this.imageBuffer != null) {
                        var2 = ThreadDownloadImageData.this.imageBuffer.parseUserSkin(var2);
                     }

                     ThreadDownloadImageData.this.setBufferedImage(var2);
                     return;
                  }

                  if (var1.getErrorStream() != null) {
                     cak.h(var1.getErrorStream());
                  }
               } catch (Exception var6) {
                  ThreadDownloadImageData.logger.error("Couldn't download http texture: " + var6.getClass().getName() + ": " + var6.getMessage());
                  return;
               } finally {
                  if (var1 != null) {
                     var1.disconnect();
                  }

                  ThreadDownloadImageData.this.Tq();
               }
            }
         }
      };
      this.imageThread.setDaemon(true);
      this.imageThread.start();
   }

   private boolean To() {
      if (!this.pipeline) {
         return false;
      }

      Proxy var1 = Minecraft.getMinecraft().getProxy();
      return (var1.type() == Type.DIRECT || var1.type() == Type.SOCKS) && this.imageUrl.startsWith("http://");
   }

   private void Tp() {
      try {
         cty var1 = ctt.a(this.imageUrl, Minecraft.getMinecraft().getProxy());
         ctz var2 = ctt.a(var1);
         if (var2.aKU() / 100 == 2) {
            byte[] var3 = var2.aKS();
            ByteArrayInputStream var4 = new ByteArrayInputStream(var3);
            BufferedImage var5;
            if (this.cacheFile != null) {
               FileUtils.copyInputStreamToFile(var4, this.cacheFile);
               var5 = ImageIO.read(this.cacheFile);
            } else {
               var5 = TextureUtil.readBufferedImage(var4);
            }

            if (this.imageBuffer != null) {
               var5 = this.imageBuffer.parseUserSkin(var5);
            }

            this.setBufferedImage(var5);
            return;
         }
      } catch (Exception var9) {
         logger.error("Couldn't download http texture: " + var9.getClass().getName() + ": " + var9.getMessage());
         return;
      } finally {
         this.Tq();
      }
   }

   private void Tq() {
      this.imageFound = this.bufferedImage != null;
      if (this.imageBuffer instanceof cul var1) {
         var1.cleanup();
      }
   }

   public IImageBuffer Tr() {
      return this.imageBuffer;
   }
}
