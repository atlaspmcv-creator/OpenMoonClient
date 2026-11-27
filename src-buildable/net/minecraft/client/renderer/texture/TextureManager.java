package net.minecraft.client.renderer.texture;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.io.IOException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.client.resources.IResourceManagerReloadListener;
import net.minecraft.crash.CrashReport;
import net.minecraft.crash.CrashReportCategory;
import net.minecraft.util.ReportedException;
import net.minecraft.util.ResourceLocation;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class TextureManager implements ITickable, IResourceManagerReloadListener {
   private static final Logger logger = LogManager.getLogger();
   private final Map<ResourceLocation, ITextureObject> mapTextureObjects = Maps.newHashMap();
   private final List<ITickable> listTickables = Lists.newArrayList();
   private final Map<String, Integer> mapTextureCounters = Maps.newHashMap();
   private final IResourceManager theResourceManager;
   private ITextureObject boundTexture;
   private ResourceLocation boundTextureLocation;

   public TextureManager(IResourceManager var1) {
      this.theResourceManager = var1;
   }

   public void f(ResourceLocation var1) {
      if (cak.axe()) {
         var1 = cok.J(var1);
      }

      if (cak.axM()) {
         var1 = cnl.J(var1);
      }

      ITextureObject var2 = this.mapTextureObjects.get(var1);
      if (cnz.aIt()) {
         var2 = cnz.a(var2, this.mapTextureObjects);
      }

      if (var2 == null) {
         var2 = new SimpleTexture(var1);
         this.loadTexture(var1, var2);
      }

      if (cak.axp()) {
         cwn.b(var2);
      } else {
         TextureUtil.bindTexture(var2.getGlTextureId());
      }

      this.boundTexture = var2;
      this.boundTextureLocation = var1;
   }

   public boolean loadTickableTexture(ResourceLocation var1, ITickableTextureObject var2) {
      if (this.loadTexture(var1, var2)) {
         this.listTickables.add(var2);
         return true;
      } else {
         return false;
      }
   }

   public boolean loadTexture(ResourceLocation var1, ITextureObject var2) {
      boolean var3 = true;

      try {
         var2.loadTexture(this.theResourceManager);
      } catch (IOException var8) {
         logger.warn("Failed to load texture: " + var1, var8);
         var2 = TextureUtil.missingTexture;
         this.mapTextureObjects.put(var1, var2);
         var3 = false;
      } catch (Throwable var9) {
         ITextureObject var5 = var2;
         CrashReport var6 = CrashReport.makeCrashReport(var9, "Registering texture");
         CrashReportCategory var7 = var6.makeCategory("Resource location being registered");
         var7.addCrashSection("Resource location", var1);
         var7.addCrashSectionCallable("Texture object class", () -> var5.getClass().getName());
         throw new ReportedException(var6);
      }

      this.mapTextureObjects.put(var1, var2);
      return var3;
   }

   public ITextureObject getTexture(ResourceLocation var1) {
      return this.mapTextureObjects.get(var1);
   }

   public ResourceLocation getDynamicTextureLocation(String var1, DynamicTexture var2) {
      if (var1.equals("logo")) {
         var2 = cak.a(var2);
      }

      Integer var3 = this.mapTextureCounters.get(var1);
      if (var3 == null) {
         var3 = 1;
      } else {
         var3 = var3 + 1;
      }

      this.mapTextureCounters.put(var1, var3);
      ResourceLocation var4 = new ResourceLocation(String.format("dynamic/%s_%d", var1, var3));
      this.loadTexture(var4, var2);
      return var4;
   }

   @Override
   public void tick() {
      for (ITickable var2 : this.listTickables) {
         var2.tick();
      }
   }

   public void deleteTexture(ResourceLocation var1) {
      ITextureObject var2 = this.getTexture(var1);
      if (var2 != null) {
         this.mapTextureObjects.remove(var1);
         TextureUtil.deleteTexture(var2.getGlTextureId());
      }
   }

   @Override
   public void onResourceManagerReload(IResourceManager var1) {
      cak.fM("*** Reloading textures ***");
      cak.fP("Resource packs: " + cak.awz());
      Iterator var2 = this.mapTextureObjects.keySet().iterator();

      while (var2.hasNext()) {
         ResourceLocation var3 = (ResourceLocation)var2.next();
         String var4 = var3.getResourcePath();
         if (var4.startsWith("mcpatcher/") || var4.startsWith("optifine/") || cnz.L(var3)) {
            ITextureObject var5 = this.mapTextureObjects.get(var3);
            if (var5 instanceof AbstractTexture var6) {
               var6.deleteGlTexture();
            }

            var2.remove();
         }
      }

      cnz.jy();

      for (Entry var9 : new HashSet<>(this.mapTextureObjects.entrySet())) {
         this.loadTexture((ResourceLocation)var9.getKey(), (ITextureObject)var9.getValue());
      }

      Minecraft var8 = Minecraft.getMinecraft();
      if (var8.fontRendererObj != null) {
         var8.fontRendererObj.LI();
      }

      MoonClient var10 = MoonClient.getInstance();
      if (var10 != null) {
         FontManager var11 = var10.getMsdfFonts();
         if (var11 != null) {
            var11.wD();
         }
      }
   }

   public void Wt() {
      for (Entry var2 : new HashSet<>(this.mapTextureObjects.entrySet())) {
         ResourceLocation var3 = (ResourceLocation)var2.getKey();
         ITextureObject var4 = (ITextureObject)var2.getValue();
         if (var4 instanceof LayeredColorMaskTexture) {
            this.loadTexture(var3, var4);
         }
      }
   }

   public ITextureObject Wu() {
      return this.boundTexture;
   }

   public ResourceLocation Wv() {
      return this.boundTextureLocation;
   }
}
