package net.minecraft.client.resources;

import com.google.common.cache.CacheBuilder;
import com.google.common.cache.CacheLoader;
import com.google.common.cache.LoadingCache;
import com.google.common.collect.Maps;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.minecraft.InsecureTextureException;
import com.mojang.authlib.minecraft.MinecraftProfileTexture;
import com.mojang.authlib.minecraft.MinecraftSessionService;
import com.mojang.authlib.minecraft.MinecraftProfileTexture.Type;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.IImageBuffer;
import net.minecraft.client.renderer.ImageBufferDownload;
import net.minecraft.client.renderer.ThreadDownloadImageData;
import net.minecraft.client.renderer.texture.ITextureObject;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.util.ResourceLocation;

public class SkinManager {
   private static final ExecutorService THREAD_POOL = new ThreadPoolExecutor(0, 2, 1L, TimeUnit.MINUTES, new LinkedBlockingQueue<>());
   private final TextureManager textureManager;
   private final File skinCacheDir;
   private final MinecraftSessionService sessionService;
   private final LoadingCache<GameProfile, Map<Type, MinecraftProfileTexture>> skinCacheLoader;

   public SkinManager(TextureManager var1, File var2, MinecraftSessionService var3) {
      this.textureManager = var1;
      this.skinCacheDir = var2;
      this.sessionService = var3;
      this.skinCacheLoader = CacheBuilder.newBuilder()
         .expireAfterAccess(15L, TimeUnit.SECONDS)
         .build(new CacheLoader<GameProfile, Map<Type, MinecraftProfileTexture>>() {
            public Map<Type, MinecraftProfileTexture> b(GameProfile var1) throws Exception {
               return Minecraft.getMinecraft().getSessionService().getTextures(var1, false);
            }
         });
   }

   public ResourceLocation loadSkin(MinecraftProfileTexture var1, Type var2) {
      return this.loadSkin(var1, var2, null);
   }

   public ResourceLocation loadSkin(final MinecraftProfileTexture var1, final Type var2, final SkinManager.SkinAvailableCallback var3) {
      final ResourceLocation var4 = new ResourceLocation("skins/" + var1.getHash());
      ITextureObject var5 = this.textureManager.getTexture(var4);
      if (var5 != null) {
         if (var3 != null) {
            var3.skinAvailable(var2, var4, var1);
         }
      } else {
         File var6 = new File(this.skinCacheDir, var1.getHash().length() > 2 ? var1.getHash().substring(0, 2) : "xx");
         File var7 = new File(var6, var1.getHash());
         final ImageBufferDownload var8 = var2 == Type.SKIN ? new ImageBufferDownload() : null;
         ThreadDownloadImageData var9 = new ThreadDownloadImageData(var7, var1.getUrl(), DefaultPlayerSkin.getDefaultSkinLegacy(), new IImageBuffer() {
            public BufferedImage a(BufferedImage var1x) {
               if (var8 != null) {
                  var1x = var8.parseUserSkin(var1x);
               }

               return var1x;
            }

            public void Sn() {
               if (var8 != null) {
                  var8.skinAvailable();
               }

               if (var3 != null) {
                  var3.skinAvailable(var2, var4, var1);
               }
            }
         });
         this.textureManager.loadTexture(var4, var9);
      }

      return var4;
   }

   public void loadProfileTextures(GameProfile var1, SkinManager.SkinAvailableCallback var2, boolean var3) {
      THREAD_POOL.submit(() -> {
         HashMap var4 = Maps.newHashMap();

         try {
            var4.putAll(this.sessionService.getTextures(var1, var3));
         } catch (InsecureTextureException var6) {
         }

         if (var4.isEmpty() && var1.getId().equals(Minecraft.getMinecraft().getSession().getProfile().getId())) {
            var1.getProperties().clear();
            var1.getProperties().putAll(Minecraft.getMinecraft().getProfileProperties());
            var4.putAll(this.sessionService.getTextures(var1, false));
         }

         Minecraft.getMinecraft().addScheduledTask(() -> {
            if (var4.containsKey(Type.SKIN)) {
               this.loadSkin((MinecraftProfileTexture)var4.get(Type.SKIN), Type.SKIN, var2);
            }

            if (var4.containsKey(Type.CAPE)) {
               this.loadSkin((MinecraftProfileTexture)var4.get(Type.CAPE), Type.CAPE, var2);
            }
         });
      });
   }

   public Map<Type, MinecraftProfileTexture> loadSkinFromCache(GameProfile var1) {
      return (Map<Type, MinecraftProfileTexture>)this.skinCacheLoader.getUnchecked(var1);
   }

   public interface SkinAvailableCallback {
      void skinAvailable(Type var1, ResourceLocation var2, MinecraftProfileTexture var3);
   }
}
