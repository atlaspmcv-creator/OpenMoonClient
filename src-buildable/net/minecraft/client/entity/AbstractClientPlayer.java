package net.minecraft.client.entity;

import com.mojang.authlib.GameProfile;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import net.minecraft.client.Minecraft;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.client.network.NetworkPlayerInfo;
import net.minecraft.client.renderer.ImageBufferDownload;
import net.minecraft.client.renderer.ThreadDownloadImageData;
import net.minecraft.client.renderer.texture.ITextureObject;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.resources.DefaultPlayerSkin;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.attributes.IAttributeInstance;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.StringUtils;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;
import net.minecraft.world.WorldSettings;

public abstract class AbstractClientPlayer extends EntityPlayer {
   private static final ResourceLocation ahL = new ResourceLocation("textures/moon/cape/cape.png");
   private NetworkPlayerInfo playerInfo;
   private NetworkPlayerInfo currentPlayerInfo;
   private NetHandlerPlayClient currentPlayerInfoHandler;
   private long currentPlayerInfoGeneration;
   private ResourceLocation locationOfCape = null;
   private long reloadCapeTimeMs = 0L;
   private boolean elytraOfCape = false;
   private String nameClear = null;
   private Capes moduleCapes;

   public AbstractClientPlayer(World var1, GameProfile var2) {
      super(var1, var2);
      this.nameClear = var2.getName();
      if (this.nameClear != null && !this.nameClear.isEmpty()) {
         this.nameClear = StringUtils.stripControlCodes(this.nameClear);
      }

      cum.g(this);
      cur.i(this);
   }

   public static ThreadDownloadImageData getDownloadImageSkin(ResourceLocation var0, String var1) {
      TextureManager var2 = Minecraft.getMinecraft().getTextureManager();
      ITextureObject var3 = var2.getTexture(var0);
      if (var3 == null) {
         var3 = new ThreadDownloadImageData(
            (File)null,
            String.format("https://mc-heads.net/skin/%s", StringUtils.stripControlCodes(var1)),
            DefaultPlayerSkin.getDefaultSkin(getOfflineUUID(var1)),
            new ImageBufferDownload()
         );
         var2.loadTexture(var0, var3);
      }

      return (ThreadDownloadImageData)var3;
   }

   private static String cB(String var0) {
      StringBuilder var1 = new StringBuilder();

      try {
         HttpURLConnection var2 = (HttpURLConnection)new URL(var0).openConnection();
         var2.setRequestProperty(
            "User-Agent",
            "Mozilla/5.0 (Windows NT 10.0; WOW64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/87.0.4280.88 Safari/537.36 OPR/73.0.3856.284 (Edition avira-2)"
         );
         var2.connect();
         BufferedReader var3 = new BufferedReader(new InputStreamReader(var2.getInputStream()));

         String var4;
         while ((var4 = var3.readLine()) != null) {
            var1.append(var4).append(System.lineSeparator());
         }

         var3.close();
      } catch (Exception var5) {
         var5.printStackTrace();
      }

      return var1.toString();
   }

   public static ThreadDownloadImageData b(ResourceLocation var0, String var1) {
      TextureManager var2 = Minecraft.getMinecraft().getTextureManager();
      ITextureObject var3 = var2.getTexture(var0);
      if (var3 == null) {
         var3 = new ThreadDownloadImageData(
            null,
            String.format("http://skins.minecraft.net/MinecraftSkins/%s.png", StringUtils.stripControlCodes(var1)),
            DefaultPlayerSkin.getDefaultSkin(getOfflineUUID(var1)),
            new ImageBufferDownload()
         );
         var2.loadTexture(var0, var3);
      }

      return (ThreadDownloadImageData)var3;
   }

   public static ResourceLocation getLocationSkin(String var0) {
      return new ResourceLocation("skins/" + StringUtils.stripControlCodes(var0));
   }

   public NetworkPlayerInfo getPlayerInfo() {
      NetHandlerPlayClient var1 = Minecraft.getMinecraft().getNetHandler();
      long var2 = NetHandlerPlayClient.Qb();
      if (var1 != this.currentPlayerInfoHandler || var2 != this.currentPlayerInfoGeneration) {
         this.currentPlayerInfo = var1.getPlayerInfo(this.getGameProfile().getId());
         this.currentPlayerInfoHandler = var1;
         this.currentPlayerInfoGeneration = var2;
      }

      return this.currentPlayerInfo;
   }

   @Override
   public boolean isSpectator() {
      NetworkPlayerInfo var1 = this.getPlayerInfo();
      return var1 != null && var1.getGameType() == WorldSettings.GameType.SPECTATOR;
   }

   public boolean hasPlayerInfo() {
      return this.KU() != null;
   }

   protected NetworkPlayerInfo KU() {
      if (this.playerInfo == null) {
         this.playerInfo = Minecraft.getMinecraft().getNetHandler().getPlayerInfo(this.getUniqueID());
      }

      return this.playerInfo;
   }

   public boolean hasSkin() {
      NetworkPlayerInfo var1 = this.KU();
      return var1 != null && var1.hasLocationSkin();
   }

   public ResourceLocation getLocationSkin() {
      NetworkPlayerInfo var1 = this.KU();
      return var1 == null ? DefaultPlayerSkin.getDefaultSkin(this.getUniqueID()) : var1.getLocationSkin();
   }

   public ResourceLocation KX() {
      if (this.moduleCapes == null) {
         this.moduleCapes = MoonClient.getInstance().getModuleManager().getByClass(Capes.class);
      }

      if (this.moduleCapes.isEnabled() && this.moduleCapes.g(this)) {
         return ahL;
      }

      if (!cak.axj()) {
         return null;
      }

      if (this.reloadCapeTimeMs != 0L && System.currentTimeMillis() > this.reloadCapeTimeMs) {
         cum.h(this);
         this.reloadCapeTimeMs = 0L;
      }

      if (this.locationOfCape != null) {
         return this.locationOfCape;
      }

      NetworkPlayerInfo var1 = this.KU();
      return var1 == null ? null : var1.getLocationCape();
   }

   public String getSkinType() {
      NetworkPlayerInfo var1 = this.KU();
      return var1 == null ? DefaultPlayerSkin.getSkinType(this.getUniqueID()) : var1.getSkinType();
   }

   public float getFovModifier() {
      float var1 = 1.0F;
      if (this.capabilities.isFlying) {
         var1 *= 1.1F;
      }

      IAttributeInstance var2 = this.getEntityAttribute(SharedMonsterAttributes.movementSpeed);
      double var3 = var2.afC();
      var1 = (float)(var1 * ((var3 / this.capabilities.getWalkSpeed() + 1.0) / 2.0));
      if (this.capabilities.getWalkSpeed() == 0.0F || Float.isNaN(var1) || Float.isInfinite(var1)) {
         var1 = 1.0F;
      }

      if (this.isUsingItem() && this.getItemInUse().getItem() == Items.bow) {
         int var5 = this.getItemInUseDuration();
         float var6 = var5 / 20.0F;
         if (var6 > 1.0F) {
            var6 = 1.0F;
         } else {
            var6 *= var6;
         }

         var1 *= 1.0F - var6 * 0.15F;
      }

      return var1;
   }

   public String La() {
      return this.nameClear;
   }

   public ResourceLocation Lb() {
      return this.locationOfCape;
   }

   public void d(ResourceLocation var1) {
      this.locationOfCape = var1;
   }

   public boolean Lc() {
      ResourceLocation var1 = this.KX();
      return var1 != null && (var1 != this.locationOfCape || this.elytraOfCape);
   }

   public boolean Ld() {
      return this.elytraOfCape;
   }

   public void aS(boolean var1) {
      this.elytraOfCape = var1;
   }

   public long Le() {
      return this.reloadCapeTimeMs;
   }

   public void A(long var1) {
      this.reloadCapeTimeMs = var1;
   }

   @Override
   public Vec3 getLook(float var1) {
      if (this instanceof EntityPlayerSP var2) {
         float var8 = var2.rotationPitch;
         float var4 = var2.rotationYaw;
         ej var5 = new ej(var4, var8);
         MoonClient.getInstance().getEventBus().publish(var5);
         if (var1 == 1.0F) {
            return this.getVectorForRotation(var5.df(), var5.cO());
         }

         float var6 = var2.lastReportedPitch + (var5.df() - var2.lastReportedPitch) * var1;
         float var7 = var2.lastReportedYaw + (var5.cO() - var2.lastReportedYaw) * var1;
         return this.getVectorForRotation(var6, var7);
      } else {
         return this.getVectorForRotation(this.rotationPitch, this.rotationYaw);
      }
   }
}
