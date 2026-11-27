package net.minecraft.client.gui;

import com.google.common.collect.Lists;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.demo.DemoWorldServer;
import net.minecraft.world.storage.ISaveFormat;
import net.minecraft.world.storage.WorldInfo;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.p;
import org.lwjgl.util.glu.j;

public class GuiMainMenu extends GuiScreen implements GuiYesNoCallback {
   public static final String field_96138_a = "Please click " + EnumChatFormatting.UNDERLINE + "here" + EnumChatFormatting.RESET + " for more information.";
   private static final AtomicInteger field_175373_f = new AtomicInteger(0);
   private static final Logger logger = LogManager.getLogger();
   private static final Random RANDOM = new Random();
   private static final ResourceLocation splashTexts = new ResourceLocation("texts/splashes.txt");
   private static final ResourceLocation minecraftTitleTextures = new ResourceLocation("textures/gui/title/minecraft.png");
   private static final ResourceLocation[] titlePanoramaPaths = new ResourceLocation[]{
      new ResourceLocation("textures/gui/title/background/panorama_0.png"),
      new ResourceLocation("textures/gui/title/background/panorama_1.png"),
      new ResourceLocation("textures/gui/title/background/panorama_2.png"),
      new ResourceLocation("textures/gui/title/background/panorama_3.png"),
      new ResourceLocation("textures/gui/title/background/panorama_4.png"),
      new ResourceLocation("textures/gui/title/background/panorama_5.png")
   };
   private final float updateCounter;
   private final boolean field_175375_v = true;
   private final Object threadLock = new Object();
   public String splashText;
   private GuiButton buttonResetDemo;
   private int panoramaTimer;
   private DynamicTexture viewportTexture;
   private String openGLWarning1;
   private String openGLWarning2 = field_96138_a;
   private String openGLWarningLink;
   private int field_92024_r;
   private int field_92023_s;
   private int field_92022_t;
   private int field_92021_u;
   private int field_92020_v;
   private int field_92019_w;
   private ResourceLocation backgroundTexture;
   private boolean field_183502_L = false;
   private GuiScreen field_183503_M;
   private GuiButton modButton;
   private GuiScreen modUpdateNotification;

   public GuiMainMenu() {
      this.splashText = "missingno";
      BufferedReader var1 = null;

      try {
         ArrayList var2 = Lists.newArrayList();
         var1 = new BufferedReader(
            new InputStreamReader(Minecraft.getMinecraft().getResourceManager().getResource(splashTexts).getInputStream(), StandardCharsets.UTF_8)
         );

         String var3;
         while ((var3 = var1.readLine()) != null) {
            var3 = var3.trim();
            if (!var3.isEmpty()) {
               var2.add(var3);
            }
         }

         if (!var2.isEmpty()) {
            do {
               this.splashText = (String)var2.get(RANDOM.nextInt(var2.size()));
            } while (this.splashText.hashCode() == 125780783);
         }
      } catch (IOException var12) {
      } finally {
         if (var1 != null) {
            try {
               var1.close();
            } catch (IOException var11) {
            }
         }
      }

      this.updateCounter = RANDOM.nextFloat();
      this.openGLWarning1 = "";
      if (!p.aTf().OpenGL20 && !OpenGlHelper.areShadersSupported()) {
         this.openGLWarning1 = I18n.format("title.oldgl1");
         this.openGLWarning2 = I18n.format("title.oldgl2");
         this.openGLWarningLink = "https://help.mojang.com/customer/portal/articles/325948?ref=game";
      }
   }

   private boolean func_183501_a() {
      return Minecraft.getMinecraft().gameSettings.getOptionOrdinalValue(GameSettings.Options.REALMS_NOTIFICATIONS) && this.field_183503_M != null;
   }

   @Override
   public void updateScreen() {
      this.panoramaTimer++;
      if (this.func_183501_a()) {
         this.field_183503_M.updateScreen();
      }
   }

   @Override
   public boolean doesGuiPauseGame() {
      return false;
   }

   @Override
   protected void keyTyped(char var1, int var2) throws IOException {
   }

   @Override
   public void initGui() {
      this.viewportTexture = new DynamicTexture(256, 256);
      this.backgroundTexture = this.mc.getTextureManager().getDynamicTextureLocation("background", this.viewportTexture);
      Calendar var1 = Calendar.getInstance();
      var1.setTime(new Date());
      if (var1.get(2) + 1 == 12 && var1.get(5) == 24) {
         this.splashText = "Merry X-mas!";
      } else if (var1.get(2) + 1 == 1 && var1.get(5) == 1) {
         this.splashText = "Happy new year!";
      } else if (var1.get(2) + 1 == 10 && var1.get(5) == 31) {
         this.splashText = "OOoooOOOoooo! Spooky!";
      }

      byte var2 = 24;
      int var3 = this.height / 4 + 48;
      if (this.mc.Jg()) {
         this.addDemoButtons(var3, 24);
      } else {
         this.addSingleplayerMultiplayerButtons(var3, 24);
      }

      this.buttonList.add(new GuiButton(1337, this.width / 2 - 100, var3 + 36 + 12, 200, 20, "Account Manager"));
      this.buttonList.add(new GuiButton(0, this.width / 2 - 100, var3 + 36 + 12 + 24, 98, 20, I18n.format("menu.options")));
      this.buttonList.add(new GuiButton(4, this.width / 2 + 2, var3 + 36 + 12 + 24, 98, 20, I18n.format("menu.quit")));
      this.buttonList.add(new GuiButtonLanguage(5, this.width / 2 - 124, var3 + 36 + 12 + 24));
      synchronized (this.threadLock) {
         this.field_92023_s = this.fontRendererObj.getStringWidth(this.openGLWarning1);
         this.field_92024_r = this.fontRendererObj.getStringWidth(this.openGLWarning2);
         int var5 = Math.max(this.field_92023_s, this.field_92024_r);
         this.field_92022_t = (this.width - var5) / 2;
         this.field_92021_u = this.buttonList.get(0).yPosition - 24;
         this.field_92020_v = this.field_92022_t + var5;
         this.field_92019_w = this.field_92021_u + 24;
      }

      this.mc.setConnectedToRealms(false);
      if (Minecraft.getMinecraft().gameSettings.getOptionOrdinalValue(GameSettings.Options.REALMS_NOTIFICATIONS) && !this.field_183502_L) {
         this.field_183502_L = true;
      }

      if (this.func_183501_a()) {
         this.field_183503_M.setGuiSize(this.width, this.height);
         this.field_183503_M.initGui();
      }
   }

   private void addSingleplayerMultiplayerButtons(int var1, int var2) {
      this.buttonList.add(new GuiButton(1, this.width / 2 - 100, var1, I18n.format("menu.singleplayer")));
      this.buttonList.add(new GuiButton(2, this.width / 2 - 100, var1 + var2, I18n.format("menu.multiplayer")));
   }

   private void addDemoButtons(int var1, int var2) {
      this.buttonList.add(new GuiButton(11, this.width / 2 - 100, var1, I18n.format("menu.playdemo")));
      this.buttonList.add(this.buttonResetDemo = new GuiButton(12, this.width / 2 - 100, var1 + var2, I18n.format("menu.resetdemo")));
      ISaveFormat var3 = this.mc.getSaveLoader();
      WorldInfo var4 = var3.getWorldInfo("Demo_World");
      if (var4 == null) {
         this.buttonResetDemo.enabled = false;
      }
   }

   @Override
   protected void actionPerformed(GuiButton var1) throws IOException {
      if (var1.id == 0) {
         this.mc.displayGuiScreen(new GuiOptions(this, this.mc.gameSettings));
      }

      if (var1.id == 5) {
         this.mc.displayGuiScreen(new GuiLanguage(this, this.mc.gameSettings, this.mc.getLanguageManager()));
      }

      if (var1.id == 1) {
         this.mc.displayGuiScreen(new GuiSelectWorld(this));
      }

      if (var1.id == 2) {
         this.mc.displayGuiScreen(new GuiMultiplayer(this));
      }

      if (var1.id == 4) {
         this.mc.shutdown();
      }

      if (var1.id == 11) {
         this.mc.launchIntegratedServer("Demo_World", "Demo_World", DemoWorldServer.demoWorldSettings);
      }

      if (var1.id == 12) {
         ISaveFormat var2 = this.mc.getSaveLoader();
         WorldInfo var3 = var2.getWorldInfo("Demo_World");
         if (var3 != null) {
            GuiYesNo var4 = GuiSelectWorld.makeDeleteWorldYesNo(this, var3.getWorldName(), 12);
            this.mc.displayGuiScreen(var4);
         }
      }

      if (var1.id == 1337) {
         this.mc.displayGuiScreen(MoonClient.getInstance().getAltManager());
      }
   }

   @Override
   public void confirmClicked(boolean var1, int var2) {
      if (var1 && var2 == 12) {
         ISaveFormat var6 = this.mc.getSaveLoader();
         var6.flushCache();
         var6.deleteWorldDirectory("Demo_World");
         this.mc.displayGuiScreen(this);
      } else if (var2 == 13) {
         if (var1) {
            try {
               Class var3 = Class.forName("java.awt.Desktop");
               Object var4 = var3.getMethod("getDesktop").invoke(null);
               var3.getMethod("browse", URI.class).invoke(var4, new URI(this.openGLWarningLink));
            } catch (Throwable var5) {
               logger.error("Couldn't open link", var5);
            }
         }

         this.mc.displayGuiScreen(this);
      }
   }

   private void drawPanorama(int var1, int var2, float var3) {
      Tessellator var4 = Tessellator.getInstance();
      WorldRenderer var5 = var4.getWorldRenderer();
      GlStateManager.matrixMode(5889);
      GlStateManager.pushMatrix();
      GlStateManager.loadIdentity();
      j.y(120.0F, 1.0F, 0.05F, 10.0F);
      GlStateManager.matrixMode(5888);
      GlStateManager.pushMatrix();
      GlStateManager.loadIdentity();
      GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
      GlStateManager.rotate(180.0F, 1.0F, 0.0F, 0.0F);
      GlStateManager.rotate(90.0F, 0.0F, 0.0F, 1.0F);
      GlStateManager.RH();
      GlStateManager.Rz();
      GlStateManager.disableCull();
      GlStateManager.depthMask(false);
      GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
      byte var6 = 8;
      int var7 = 64;
      cnt var8 = cns.aIR();
      if (var8 != null) {
         var7 = var8.aIU();
      }

      for (int var9 = 0; var9 < var7; var9++) {
         GlStateManager.pushMatrix();
         float var10 = ((float)(var9 % var6) / var6 - 0.5F) / 64.0F;
         float var11 = ((float)(var9 / var6) / var6 - 0.5F) / 64.0F;
         float var12 = 0.0F;
         GlStateManager.translate(var10, var11, var12);
         GlStateManager.rotate(MathHelper.eS((this.panoramaTimer + var3) / 400.0F) * 25.0F + 20.0F, 1.0F, 0.0F, 0.0F);
         GlStateManager.rotate(-(this.panoramaTimer + var3) * 0.1F, 0.0F, 1.0F, 0.0F);

         for (int var13 = 0; var13 < 6; var13++) {
            GlStateManager.pushMatrix();
            if (var13 == 1) {
               GlStateManager.rotate(90.0F, 0.0F, 1.0F, 0.0F);
            }

            if (var13 == 2) {
               GlStateManager.rotate(180.0F, 0.0F, 1.0F, 0.0F);
            }

            if (var13 == 3) {
               GlStateManager.rotate(-90.0F, 0.0F, 1.0F, 0.0F);
            }

            if (var13 == 4) {
               GlStateManager.rotate(90.0F, 1.0F, 0.0F, 0.0F);
            }

            if (var13 == 5) {
               GlStateManager.rotate(-90.0F, 1.0F, 0.0F, 0.0F);
            }

            ResourceLocation[] var14 = titlePanoramaPaths;
            if (var8 != null) {
               var14 = var8.aIT();
            }

            this.mc.getTextureManager().f(var14[var13]);
            var5.begin(7, DefaultVertexFormats.aqH);
            int var15 = 255 / (var9 + 1);
            float var16 = 0.0F;
            var5.pos(-1.0, -1.0, 1.0).tex(0.0, 0.0).color(255, 255, 255, var15).endVertex();
            var5.pos(1.0, -1.0, 1.0).tex(1.0, 0.0).color(255, 255, 255, var15).endVertex();
            var5.pos(1.0, 1.0, 1.0).tex(1.0, 1.0).color(255, 255, 255, var15).endVertex();
            var5.pos(-1.0, 1.0, 1.0).tex(0.0, 1.0).color(255, 255, 255, var15).endVertex();
            var4.draw();
            GlStateManager.popMatrix();
         }

         GlStateManager.popMatrix();
         GlStateManager.colorMask(true, true, true, false);
      }

      var5.setTranslation(0.0, 0.0, 0.0);
      GlStateManager.colorMask(true, true, true, true);
      GlStateManager.matrixMode(5889);
      GlStateManager.popMatrix();
      GlStateManager.matrixMode(5888);
      GlStateManager.popMatrix();
      GlStateManager.depthMask(true);
      GlStateManager.enableCull();
      GlStateManager.enableDepth();
   }

   private void rotateAndBlurSkybox(float var1) {
      this.mc.getTextureManager().f(this.backgroundTexture);
      GL11.glTexParameteri(3553, 10241, 9729);
      GL11.glTexParameteri(3553, 10240, 9729);
      GL11.glCopyTexSubImage2D(3553, 0, 0, 0, 0, 0, 256, 256);
      GlStateManager.RH();
      GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
      GlStateManager.colorMask(true, true, true, false);
      Tessellator var2 = Tessellator.getInstance();
      WorldRenderer var3 = var2.getWorldRenderer();
      var3.begin(7, DefaultVertexFormats.aqH);
      GlStateManager.Rz();
      byte var4 = 3;
      int var5 = 3;
      cnt var6 = cns.aIR();
      if (var6 != null) {
         var5 = var6.aIV();
      }

      for (int var7 = 0; var7 < var5; var7++) {
         float var8 = 1.0F / (var7 + 1);
         int var9 = this.width;
         int var10 = this.height;
         float var11 = (var7 - var4 / 2) / 256.0F;
         var3.pos(var9, var10, this.zLevel).tex(0.0F + var11, 1.0).color(1.0F, 1.0F, 1.0F, var8).endVertex();
         var3.pos(var9, 0.0, this.zLevel).tex(1.0F + var11, 1.0).color(1.0F, 1.0F, 1.0F, var8).endVertex();
         var3.pos(0.0, 0.0, this.zLevel).tex(1.0F + var11, 0.0).color(1.0F, 1.0F, 1.0F, var8).endVertex();
         var3.pos(0.0, var10, this.zLevel).tex(0.0F + var11, 0.0).color(1.0F, 1.0F, 1.0F, var8).endVertex();
      }

      var2.draw();
      GlStateManager.LH();
      GlStateManager.colorMask(true, true, true, true);
   }

   private void renderSkybox(int var1, int var2, float var3) {
      this.mc.getFramebuffer().unbindFramebuffer();
      GlStateManager.viewport(0, 0, 256, 256);
      this.drawPanorama(var1, var2, var3);
      this.rotateAndBlurSkybox(var3);
      int var4 = 3;
      cnt var5 = cns.aIR();
      if (var5 != null) {
         var4 = var5.aIW();
      }

      for (int var6 = 0; var6 < var4; var6++) {
         this.rotateAndBlurSkybox(var3);
         this.rotateAndBlurSkybox(var3);
      }

      this.mc.getFramebuffer().bindFramebuffer(true);
      GlStateManager.viewport(0, 0, this.mc.displayWidth, this.mc.displayHeight);
      float var13 = this.width > this.height ? 120.0F / this.width : 120.0F / this.height;
      float var7 = this.height * var13 / 256.0F;
      float var8 = this.width * var13 / 256.0F;
      int var9 = this.width;
      int var10 = this.height;
      Tessellator var11 = Tessellator.getInstance();
      WorldRenderer var12 = var11.getWorldRenderer();
      var12.begin(7, DefaultVertexFormats.aqH);
      var12.pos(0.0, var10, this.zLevel).tex(0.5F - var7, 0.5F + var8).color(1.0F, 1.0F, 1.0F, 1.0F).endVertex();
      var12.pos(var9, var10, this.zLevel).tex(0.5F - var7, 0.5F - var8).color(1.0F, 1.0F, 1.0F, 1.0F).endVertex();
      var12.pos(var9, 0.0, this.zLevel).tex(0.5F + var7, 0.5F - var8).color(1.0F, 1.0F, 1.0F, 1.0F).endVertex();
      var12.pos(0.0, 0.0, this.zLevel).tex(0.5F + var7, 0.5F + var8).color(1.0F, 1.0F, 1.0F, 1.0F).endVertex();
      var11.draw();
   }

   @Override
   public void drawScreen(int var1, int var2, float var3) {
      GlStateManager.Rz();
      this.renderSkybox(var1, var2, var3);
      GlStateManager.LH();
      Tessellator var4 = Tessellator.getInstance();
      WorldRenderer var5 = var4.getWorldRenderer();
      short var6 = 274;
      int var7 = this.width / 2 - var6 / 2;
      byte var8 = 30;
      int var9 = -2130706433;
      int var10 = 16777215;
      int var11 = 0;
      int var12 = Integer.MIN_VALUE;
      cnt var13 = cns.aIR();
      if (var13 != null) {
         var9 = var13.aIX();
         var10 = var13.aIY();
         var11 = var13.aIZ();
         var12 = var13.aJa();
      }

      if (var9 != 0 || var10 != 0) {
         this.drawGradientRect(0, 0, this.width, this.height, var9, var10);
      }

      if (var11 != 0 || var12 != 0) {
         this.drawGradientRect(0, 0, this.width, this.height, var11, var12);
      }

      this.mc.getTextureManager().f(minecraftTitleTextures);
      GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
      if (this.updateCounter < 1.0E-4) {
         this.drawTexturedModalRect(var7, var8, 0, 0, 99, 44);
         this.drawTexturedModalRect(var7 + 99, var8, 129, 0, 27, 44);
         this.drawTexturedModalRect(var7 + 99 + 26, var8, 126, 0, 3, 44);
         this.drawTexturedModalRect(var7 + 99 + 26 + 3, var8, 99, 0, 26, 44);
         this.drawTexturedModalRect(var7 + 155, var8, 0, 45, 155, 44);
      } else {
         this.drawTexturedModalRect(var7, var8, 0, 0, 155, 44);
         this.drawTexturedModalRect(var7 + 155, var8, 0, 45, 155, 44);
      }

      GlStateManager.pushMatrix();
      GlStateManager.translate(this.width / 2 + 90, 70.0F, 0.0F);
      GlStateManager.rotate(-20.0F, 0.0F, 0.0F, 1.0F);
      float var14 = 1.8F - MathHelper.abs(MathHelper.eS((float)(Minecraft.getSystemTime() % 1000L) / 1000.0F * (float) Math.PI * 2.0F) * 0.1F);
      var14 = var14 * 100.0F / (this.fontRendererObj.getStringWidth(this.splashText) + 32);
      GlStateManager.scale(var14, var14, var14);
      this.drawCenteredString(this.fontRendererObj, this.splashText, 0, -8, -256);
      GlStateManager.popMatrix();
      String var15 = "Moon Client";
      if (this.mc.Jg()) {
         var15 = var15 + " Demo";
      }

      this.drawString(this.fontRendererObj, var15, 2, this.height - 10, -1);
      String var16 = "Copyright Mojang AB. Do not distribute!";
      this.drawString(this.fontRendererObj, var16, this.width - this.fontRendererObj.getStringWidth(var16) - 2, this.height - 10, -1);
      if (this.openGLWarning1 != null && this.openGLWarning1.length() > 0) {
         drawRect(this.field_92022_t - 2, this.field_92021_u - 2, this.field_92020_v + 2, this.field_92019_w - 1, 1428160512);
         this.drawString(this.fontRendererObj, this.openGLWarning1, this.field_92022_t, this.field_92021_u, -1);
         this.drawString(this.fontRendererObj, this.openGLWarning2, (this.width - this.field_92024_r) / 2, this.buttonList.get(0).yPosition - 12, -1);
      }

      super.drawScreen(var1, var2, var3);
      if (this.func_183501_a()) {
         this.field_183503_M.drawScreen(var1, var2, var3);
      }

      if (this.modUpdateNotification != null) {
         this.modUpdateNotification.drawScreen(var1, var2, var3);
      }
   }

   @Override
   protected void mouseClicked(int var1, int var2, int var3) throws IOException {
      super.mouseClicked(var1, var2, var3);
      synchronized (this.threadLock) {
         if (this.openGLWarning1.length() > 0
            && var1 >= this.field_92022_t
            && var1 <= this.field_92020_v
            && var2 >= this.field_92021_u
            && var2 <= this.field_92019_w) {
            GuiConfirmOpenLink var5 = new GuiConfirmOpenLink(this, this.openGLWarningLink, 13, true);
            var5.disableSecurityWarning();
            this.mc.displayGuiScreen(var5);
         }
      }

      if (this.func_183501_a()) {
         this.field_183503_M.mouseClicked(var1, var2, var3);
      }
   }

   @Override
   public void onGuiClosed() {
      if (this.field_183503_M != null) {
         this.field_183503_M.onGuiClosed();
      }
   }
}
