package net.minecraft.client.gui;

import com.google.common.collect.Iterables;
import com.google.common.collect.Lists;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Random;
import java.util.stream.Collectors;
import net.minecraft.block.material.Material;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.entity.RenderItem;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.resources.I18n;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.attributes.IAttributeInstance;
import net.minecraft.entity.boss.BossStatus;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.Potion;
import net.minecraft.scoreboard.Score;
import net.minecraft.scoreboard.ScoreObjective;
import net.minecraft.scoreboard.ScorePlayerTeam;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.FoodStats;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.StringUtils;
import net.minecraft.world.border.WorldBorder;

public class GuiIngame extends Gui {
   private static final ResourceLocation aif = new ResourceLocation("textures/misc/vignette.png");
   private static final ResourceLocation aig = new ResourceLocation("textures/gui/widgets.png");
   private static final ResourceLocation aih = new ResourceLocation("textures/misc/pumpkinblur.png");
   private final Random rand = new Random();
   private final Minecraft mc;
   private final RenderItem itemRenderer;
   private final GuiNewChat persistantChatGUI;
   private final GuiOverlayDebug overlayDebug;
   private final GuiSpectator spectatorGui;
   private final GuiPlayerTabOverlay overlayPlayerList;
   public float prevVignetteBrightness = 1.0F;
   private int updateCounter;
   private String recordPlaying = "";
   private int recordPlayingUpFor;
   private boolean recordIsPlaying;
   private int remainingHighlightTicks;
   private ItemStack highlightingItemStack;
   private int titlesTimer;
   private String displayedTitle = "";
   private String displayedSubTitle = "";
   private int titleFadeIn;
   private int titleDisplayTime;
   private int titleFadeOut;
   private int playerHealth = 0;
   private int lastPlayerHealth = 0;
   private long lastSystemTime = 0L;
   private long healthUpdateCounter = 0L;
   private Camera moduleCamera;
   private CustomMinecraft moduleCustomMinecraft;
   private HUD moduleHud;
   private WorldClient scoreboardWorld;
   private int scoreboardArraylistBottom;

   public GuiIngame(Minecraft var1) {
      this.mc = var1;
      this.itemRenderer = var1.getRenderItem();
      this.overlayDebug = new GuiOverlayDebug(var1);
      this.spectatorGui = new GuiSpectator(var1);
      this.persistantChatGUI = new GuiNewChat(var1);
      this.overlayPlayerList = new GuiPlayerTabOverlay(var1, this);
      this.setDefaultTitlesTimes();
   }

   public void setDefaultTitlesTimes() {
      this.titleFadeIn = 10;
      this.titleDisplayTime = 70;
      this.titleFadeOut = 20;
   }

   public void renderGameOverlay(float var1) {
      ScaledResolution var2 = new ScaledResolution(this.mc);
      int var3 = var2.getScaledWidth();
      int var4 = var2.getScaledHeight();
      GlStateManager.matrixMode(5889);
      GlStateManager.loadIdentity();
      GlStateManager.ortho(0.0, var2.getScaledWidth_double(), var2.getScaledHeight_double(), 0.0, 1000.0, 3000.0);
      GlStateManager.matrixMode(5888);
      GlStateManager.loadIdentity();
      GlStateManager.translate(0.0F, 0.0F, -2000.0F);
      MoonClient.getInstance().getEventBus().publish(new fn());
      GlStateManager.clear(256);
      OverlayRenderEvent var5 = new OverlayRenderEvent(OverlayRenderEvent.Phase.PRE);
      MoonClient.getInstance().getEventBus().publish(var5);
      GlStateManager.RH();
      ft var6 = new ft();
      MoonClient.getInstance().getEventBus().publish(var6);
      if (!var5.cF() && !var6.cF()) {
         if (this.moduleCamera == null) {
            this.moduleCamera = MoonClient.getInstance().getModuleManager().getByClass(Camera.class);
         }

         gd var7 = new gd();
         MoonClient.getInstance().getEventBus().publish(var7);
         if (!var7.cF()) {
            if (cak.awJ()) {
               this.renderVignette(this.mc.thePlayer.getBrightness(var1), var2);
            } else {
               GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
            }
         } else {
            GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
         }

         ItemStack var8 = this.mc.thePlayer.inventory.armorItemInSlot(3);
         if (this.mc.gameSettings.thirdPersonView == 0 && var8 != null && var8.getItem() == Item.getItemFromBlock(Blocks.pumpkin)) {
            this.renderPumpkinOverlay(var2);
         }

         if (!this.mc.thePlayer.isPotionActive(Potion.confusion)) {
            float var9 = this.mc.thePlayer.prevTimeInPortal + (this.mc.thePlayer.timeInPortal - this.mc.thePlayer.prevTimeInPortal) * var1;
            if (var9 > 0.0F) {
               this.renderPortal(var9, var2);
            }
         }

         if (this.mc.playerController.isSpectator()) {
            this.spectatorGui.renderTooltip(var2, var1);
         } else {
            this.renderTooltip(var2, var1);
         }

         GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
         this.mc.getTextureManager().f(icons);
         GlStateManager.RH();
         fi var18 = new fi();
         MoonClient.getInstance().getEventBus().publish(var18);
         if (this.showCrosshair() && !var18.cF()) {
            GlStateManager.tryBlendFuncSeparate(775, 769, 1, 0);
            GlStateManager.LH();
            this.drawTexturedModalRect(var3 / 2 - 7, var4 / 2 - 7, 0, 0, 16, 16);
         }

         GlStateManager.LH();
         GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
         fr var10 = new fr();
         MoonClient.getInstance().getEventBus().publish(var10);
         if (!var10.cF()) {
            this.mc.mcProfiler.ff("bossHealth");
            this.renderBossHealth();
            this.mc.mcProfiler.endSection();
         }

         if (this.mc.playerController.shouldDrawHUD()) {
            this.renderPlayerStats(var2);
         }

         GlStateManager.RG();
         if (this.mc.thePlayer.getSleepTimer() > 0) {
            this.mc.mcProfiler.ff("sleep");
            GlStateManager.disableDepth();
            GlStateManager.Rz();
            int var11 = this.mc.thePlayer.getSleepTimer();
            float var12 = var11 / 100.0F;
            if (var12 > 1.0F) {
               var12 = 1.0F - (var11 - 100) / 10.0F;
            }

            int var13 = (int)(220.0F * var12) << 24 | 1052704;
            drawRect(0, 0, var3, var4, var13);
            GlStateManager.LH();
            GlStateManager.enableDepth();
            this.mc.mcProfiler.endSection();
         }

         GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
         int var19 = var3 / 2 - 91;
         if (this.mc.thePlayer.isRidingHorse()) {
            this.renderHorseJumpBar(var2, var19);
         } else if (this.mc.playerController.gameIsSurvivalOrAdventure()) {
            this.renderExpBar(var2, var19);
         }

         if (this.mc.gameSettings.heldItemTooltips && !this.mc.playerController.isSpectator()) {
            this.renderSelectedItem(var2);
         } else if (this.mc.thePlayer.isSpectator()) {
            this.spectatorGui.renderSelectedItem(var2);
         }

         if (this.mc.Jg()) {
            this.renderDemo(var2);
         }

         if (this.mc.gameSettings.showDebugInfo) {
            this.overlayDebug.renderDebugInfo(var2);
         }

         if (this.recordPlayingUpFor > 0) {
            this.mc.mcProfiler.ff("overlayMessage");
            float var20 = this.recordPlayingUpFor - var1;
            int var22 = (int)(var20 * 255.0F / 20.0F);
            if (var22 > 255) {
               var22 = 255;
            }

            if (var22 > 8) {
               GlStateManager.pushMatrix();
               GlStateManager.translate(var3 / 2, var4 - 68, 0.0F);
               GlStateManager.RH();
               GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
               int var14 = 16777215;
               if (this.recordIsPlaying) {
                  var14 = MathHelper.hsvToRGB(var20 / 50.0F, 0.7F, 0.6F) & 16777215;
               }

               this.getFontRenderer()
                  .b(this.recordPlaying, -this.getFontRenderer().getStringWidth(this.recordPlaying) / 2, -4.0F, var14 + (var22 << 24 & 0xFF000000));
               GlStateManager.RG();
               GlStateManager.popMatrix();
            }

            this.mc.mcProfiler.endSection();
         }

         gb var21 = new gb();
         MoonClient.getInstance().getEventBus().publish(var21);
         if (!var21.cF() && this.titlesTimer > 0) {
            this.mc.mcProfiler.ff("titleAndSubtitle");
            float var23 = this.titlesTimer - var1;
            int var25 = 255;
            if (this.titlesTimer > this.titleFadeOut + this.titleDisplayTime) {
               float var15 = this.titleFadeIn + this.titleDisplayTime + this.titleFadeOut - var23;
               var25 = (int)(var15 * 255.0F / this.titleFadeIn);
            }

            if (this.titlesTimer <= this.titleFadeOut) {
               var25 = (int)(var23 * 255.0F / this.titleFadeOut);
            }

            var25 = MathHelper.H(var25, 0, 255);
            if (var25 > 8) {
               GlStateManager.pushMatrix();
               GlStateManager.translate(var3 / 2, var4 / 2, 0.0F);
               GlStateManager.RH();
               GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
               GlStateManager.pushMatrix();
               GlStateManager.scale(4.0F, 4.0F, 4.0F);
               int var28 = var25 << 24 & 0xFF000000;
               this.getFontRenderer()
                  .drawString(this.displayedTitle, -this.getFontRenderer().getStringWidth(this.displayedTitle) / 2, -10.0F, 16777215 | var28, true);
               GlStateManager.popMatrix();
               GlStateManager.pushMatrix();
               GlStateManager.scale(2.0F, 2.0F, 2.0F);
               this.getFontRenderer()
                  .drawString(this.displayedSubTitle, -this.getFontRenderer().getStringWidth(this.displayedSubTitle) / 2, 5.0F, 16777215 | var28, true);
               GlStateManager.popMatrix();
               GlStateManager.RG();
               GlStateManager.popMatrix();
            }

            this.mc.mcProfiler.endSection();
         }

         Scoreboard var24 = this.mc.theWorld.getScoreboard();
         ScoreObjective var27 = null;
         ScorePlayerTeam var29 = var24.getPlayersTeam(this.mc.thePlayer.getName());
         if (var29 != null) {
            EnumChatFormatting var16 = var29.getChatFormat();
            if (var16 != null) {
               int var17 = var16.getColorIndex();
               if (var17 >= 0) {
                  var27 = var24.getObjectiveInDisplaySlot(3 + var17);
               }
            }
         }

         ScoreObjective var30 = var27 != null ? var27 : var24.getObjectiveInDisplaySlot(1);
         if (var30 != null) {
            this.renderScoreboard(var30, var2);
         } else {
            ey var32 = new ey(null);
            MoonClient.getInstance().getEventBus().publish(var32);
         }

         GlStateManager.RH();
         GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
         GlStateManager.Rz();
         GlStateManager.pushMatrix();
         GlStateManager.translate(0.0F, var4 - 48, 0.0F);
         this.mc.mcProfiler.ff("chat");
         ex var33 = new ex();
         MoonClient.getInstance().getEventBus().publish(var33);
         if (!var33.cF()) {
            this.persistantChatGUI.drawChat(this.updateCounter);
         }

         this.mc.mcProfiler.endSection();
         GlStateManager.popMatrix();
         var30 = var24.getObjectiveInDisplaySlot(0);
         if (!this.mc.gameSettings.keyBindPlayerList.isKeyDown()
            || this.mc.isIntegratedServerRunning() && this.mc.thePlayer.sendQueue.getPlayerInfoMap().size() <= 1 && var30 == null) {
            this.overlayPlayerList.updatePlayerList(false);
         } else {
            this.overlayPlayerList.updatePlayerList(true);
            this.overlayPlayerList.renderPlayerlist(var3, var24, var30);
         }

         GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
         GlStateManager.disableLighting();
         GlStateManager.LH();
      }

      MoonClient.getInstance().getEventBus().publish(new OverlayRenderEvent(OverlayRenderEvent.Phase.POST));
   }

   protected void renderTooltip(ScaledResolution var1, float var2) {
      if (this.mc.getRenderViewEntity() instanceof EntityPlayer var3) {
         GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
         fu var8 = new fu();
         MoonClient.getInstance().getEventBus().publish(var8);
         if (!var8.cF()) {
            this.mc.getTextureManager().f(aig);
            int var5 = var1.getScaledWidth() / 2;
            float var6 = this.zLevel;
            this.zLevel = -90.0F;
            this.drawTexturedModalRect(var5 - 91, var1.getScaledHeight() - 22, 0, 0, 182, 22);
            this.drawTexturedModalRect(var5 - 91 - 1 + var3.inventory.currentItem * 20, var1.getScaledHeight() - 22 - 1, 0, 22, 24, 22);
            this.zLevel = var6;
         }

         GlStateManager.enableRescaleNormal();
         GlStateManager.RH();
         GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
         RenderHelper.enableGUIStandardItemLighting();

         for (int var9 = 0; var9 < 9; var9++) {
            int var10 = var1.getScaledWidth() / 2 - 90 + var9 * 20 + 2;
            int var7 = var1.getScaledHeight() - 16 - 3;
            this.renderHotbarItem(var9, var10, var7, var2, var3);
         }

         RenderHelper.disableStandardItemLighting();
         GlStateManager.disableRescaleNormal();
         GlStateManager.RG();
      }
   }

   public void renderHorseJumpBar(ScaledResolution var1, int var2) {
      this.mc.mcProfiler.ff("jumpBar");
      this.mc.getTextureManager().f(Gui.icons);
      float var3 = this.mc.thePlayer.getHorseJumpPower();
      short var4 = 182;
      int var5 = (int)(var3 * (var4 + 1));
      int var6 = var1.getScaledHeight() - 32 + 3;
      this.drawTexturedModalRect(var2, var6, 0, 84, var4, 5);
      if (var5 > 0) {
         this.drawTexturedModalRect(var2, var6, 0, 89, var5, 5);
      }

      this.mc.mcProfiler.endSection();
   }

   public void renderExpBar(ScaledResolution var1, int var2) {
      this.mc.mcProfiler.ff("expBar");
      this.mc.getTextureManager().f(Gui.icons);
      int var3 = this.mc.thePlayer.xpBarCap();
      if (var3 > 0) {
         short var4 = 182;
         int var5 = (int)(this.mc.thePlayer.experience * (var4 + 1));
         int var6 = var1.getScaledHeight() - 32 + 3;
         this.drawTexturedModalRect(var2, var6, 0, 64, var4, 5);
         if (var5 > 0) {
            this.drawTexturedModalRect(var2, var6, 0, 69, var5, 5);
         }
      }

      this.mc.mcProfiler.endSection();
      if (this.mc.thePlayer.experienceLevel > 0) {
         this.mc.mcProfiler.ff("expLevel");
         int var9 = 8453920;
         if (cak.axg()) {
            var9 = cnj.jm(var9);
         }

         String var10 = this.mc.thePlayer.experienceLevel + "";
         int var11 = (var1.getScaledWidth() - this.getFontRenderer().getStringWidth(var10)) / 2;
         int var7 = var1.getScaledHeight() - 31 - 4;
         boolean var8 = false;
         this.getFontRenderer().b(var10, var11 + 1, var7, 0);
         this.getFontRenderer().b(var10, var11 - 1, var7, 0);
         this.getFontRenderer().b(var10, var11, var7 + 1, 0);
         this.getFontRenderer().b(var10, var11, var7 - 1, 0);
         this.getFontRenderer().b(var10, var11, var7, var9);
         this.mc.mcProfiler.endSection();
      }
   }

   public void renderSelectedItem(ScaledResolution var1) {
      this.mc.mcProfiler.ff("selectedItemName");
      if (this.remainingHighlightTicks > 0 && this.highlightingItemStack != null) {
         Serializable var2 = this.highlightingItemStack.getDisplayName();
         if (this.highlightingItemStack.alH()) {
            var2 = EnumChatFormatting.ITALIC + var2;
         }

         int var3 = (var1.getScaledWidth() - this.getFontRenderer().getStringWidth(var2)) / 2;
         int var4 = var1.getScaledHeight() - 59;
         if (!this.mc.playerController.shouldDrawHUD()) {
            var4 += 14;
         }

         int var5 = (int)(this.remainingHighlightTicks * 256.0F / 10.0F);
         if (var5 > 255) {
            var5 = 255;
         }

         if (var5 > 0) {
            GlStateManager.pushMatrix();
            GlStateManager.RH();
            GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
            this.getFontRenderer().drawStringWithShadow(var2, var3, var4, 16777215 + (var5 << 24));
            GlStateManager.RG();
            GlStateManager.popMatrix();
         }
      }

      this.mc.mcProfiler.endSection();
   }

   public void renderDemo(ScaledResolution var1) {
      this.mc.mcProfiler.ff("demo");
      String var2 = "";
      if (this.mc.theWorld.getTotalWorldTime() >= 120500L) {
         var2 = I18n.format("demo.demoExpired");
      } else {
         var2 = I18n.format("demo.remainingTime", StringUtils.ticksToElapsedTime((int)(120500L - this.mc.theWorld.getTotalWorldTime())));
      }

      int var3 = this.getFontRenderer().getStringWidth(var2);
      this.getFontRenderer().drawStringWithShadow(var2, var1.getScaledWidth() - var3 - 10, 5.0F, 16777215);
      this.mc.mcProfiler.endSection();
   }

   public boolean showCrosshair() {
      if (this.mc.gameSettings.showDebugInfo && !this.mc.thePlayer.hasReducedDebug() && !this.mc.gameSettings.reducedDebugInfo) {
         return false;
      }

      if (this.mc.playerController.isSpectator()) {
         if (this.mc.pointedEntity != null) {
            return true;
         } else if (this.mc.objectMouseOver != null && this.mc.objectMouseOver.typeOfHit == MovingObjectPosition.MovingObjectType.BLOCK) {
            BlockPos var1 = this.mc.objectMouseOver.getBlockPos();
            return this.mc.theWorld.getTileEntity(var1) instanceof IInventory;
         } else {
            return false;
         }
      } else {
         return true;
      }
   }

   private void renderScoreboard(ScoreObjective var1, ScaledResolution var2) {
      ey var3 = new ey(var1);
      MoonClient.getInstance().getEventBus().publish(var3);
      if (!var3.cF()) {
         if (this.moduleCustomMinecraft == null) {
            this.moduleCustomMinecraft = MoonClient.getInstance().getModuleManager().getByClass(CustomMinecraft.class);
         }

         Scoreboard var4 = var1.getScoreboard();
         ArrayList var5 = var4.getSortedScores(var1);
         ArrayList var6 = Lists.newArrayList(
            var5.stream().filter(var0 -> var0.getPlayerName() != null && !var0.getPlayerName().startsWith("#")).collect(Collectors.toList())
         );
         if (var6.size() > 15) {
            var5 = Lists.newArrayList(Iterables.skip(var6, var5.size() - 15));
         } else {
            var5 = var6;
         }

         int var7 = this.getFontRenderer().getStringWidth(var1.getDisplayName());

         for (Score var9 : var5) {
            ScorePlayerTeam var10 = var4.getPlayersTeam(var9.getPlayerName());
            String var11 = ScorePlayerTeam.formatPlayerName(var10, var9.getPlayerName()) + ": " + EnumChatFormatting.RED + var9.getScorePoints();
            var7 = Math.max(var7, this.getFontRenderer().getStringWidth(var11));
         }

         int var22 = var5.size() * this.getFontRenderer().FONT_HEIGHT;
         int var23 = var2.getScaledHeight() / 2 + var22 / 3;
         var23 += this.a(var23 - var22 - this.getFontRenderer().FONT_HEIGHT - 1, var23, var2);
         byte var25 = 3;
         int var26 = var2.getScaledWidth() - var7 - var25;
         int var12 = 0;

         for (Score var14 : var5) {
            var12++;
            ScorePlayerTeam var15 = var4.getPlayersTeam(var14.getPlayerName());
            String var16 = ScorePlayerTeam.formatPlayerName(var15, var14.getPlayerName());
            String var17 = "" + EnumChatFormatting.RED + var14.getScorePoints();
            int var18 = var23 - var12 * this.getFontRenderer().FONT_HEIGHT;
            int var19 = var2.getScaledWidth() - var25 + 2;
            if (this.moduleCustomMinecraft.isEnabled() && this.moduleCustomMinecraft.kV().getValue()) {
               String var20 = this.moduleCustomMinecraft.kW().getValue();
               if (var16.replaceAll("§[0-9]", "").replaceAll("§[a-z]", "").replaceAll("[^\\x00-\\x7F]+", "").equals(var20)) {
                  var16 = "§9§lmoonclient.xyz";
               }
            }

            drawRect(var26 - 2, var18, var19, var18 + this.getFontRenderer().FONT_HEIGHT, 1342177280);
            this.getFontRenderer().b(var16, var26, var18, -1);
            if (!this.moduleCamera.isEnabled() || !this.moduleCamera.kz().getValue()) {
               this.getFontRenderer().b(var17, var19 - this.getFontRenderer().getStringWidth(var17), var18, -1);
            }

            if (var12 == var5.size()) {
               String var27 = var1.getDisplayName();
               drawRect(var26 - 2, var18 - this.getFontRenderer().FONT_HEIGHT - 1, var19, var18 - 1, 1610612736);
               drawRect(var26 - 2, var18 - 1, var19, var18, 1342177280);
               if (this.moduleCustomMinecraft.isEnabled()
                  && this.moduleCustomMinecraft.kV().getValue()
                  && var27.replaceAll("§[0-9]", "")
                     .replaceAll("§[a-z]", "")
                     .replaceAll("[^\\x00-\\x7F]+", "")
                     .equals(this.moduleCustomMinecraft.kW().getValue())) {
                  var27 = "§9§lmoonclient.xyz";
               }

               this.getFontRenderer()
                  .b(var27, var26 + var7 / 2 - this.getFontRenderer().getStringWidth(var27) / 2, var18 - this.getFontRenderer().FONT_HEIGHT, -1);
            }
         }
      }
   }

   private int a(int var1, int var2, ScaledResolution var3) {
      if (this.moduleHud == null) {
         this.moduleHud = MoonClient.getInstance().getModuleManager().getByClass(HUD.class);
      }

      if (this.scoreboardWorld != this.mc.theWorld) {
         this.scoreboardWorld = this.mc.theWorld;
         this.scoreboardArraylistBottom = 0;
      }

      if (this.moduleHud.isEnabled() && this.moduleHud.ov() != null) {
         this.scoreboardArraylistBottom = Math.max(this.scoreboardArraylistBottom, MathHelper.ceiling_float_int(this.moduleHud.ov().bottom()) + 2);
         int var4 = Math.max(0, this.scoreboardArraylistBottom - var1);
         return Math.min(var4, Math.max(0, var3.getScaledHeight() - var2));
      } else {
         this.scoreboardArraylistBottom = 0;
         return 0;
      }
   }

   private void renderPlayerStats(ScaledResolution var1) {
      if (this.mc.getRenderViewEntity() instanceof EntityPlayer var2) {
         int var34 = MathHelper.ceiling_float_int(var2.getHealth());
         boolean var4 = this.healthUpdateCounter > this.updateCounter && (this.healthUpdateCounter - this.updateCounter) / 3L % 2L == 1L;
         if (var34 < this.playerHealth && var2.hurtResistantTime > 0) {
            this.lastSystemTime = Minecraft.getSystemTime();
            this.healthUpdateCounter = this.updateCounter + 20;
         } else if (var34 > this.playerHealth && var2.hurtResistantTime > 0) {
            this.lastSystemTime = Minecraft.getSystemTime();
            this.healthUpdateCounter = this.updateCounter + 10;
         }

         if (Minecraft.getSystemTime() - this.lastSystemTime > 1000L) {
            this.playerHealth = var34;
            this.lastPlayerHealth = var34;
            this.lastSystemTime = Minecraft.getSystemTime();
         }

         this.playerHealth = var34;
         int var5 = this.lastPlayerHealth;
         this.rand.setSeed(this.updateCounter * 312871L);
         boolean var6 = false;
         FoodStats var7 = var2.getFoodStats();
         int var8 = var7.getFoodLevel();
         int var9 = var7.getPrevFoodLevel();
         IAttributeInstance var10 = var2.getEntityAttribute(SharedMonsterAttributes.maxHealth);
         int var11 = var1.getScaledWidth() / 2 - 91;
         int var12 = var1.getScaledWidth() / 2 + 91;
         int var13 = var1.getScaledHeight() - 39;
         float var14 = (float)var10.getAttributeValue();
         float var15 = var2.getAbsorptionAmount();
         int var16 = MathHelper.ceiling_float_int((var14 + var15) / 2.0F / 10.0F);
         int var17 = Math.max(10 - (var16 - 2), 3);
         int var18 = var13 - (var16 - 1) * var17 - 10;
         float var19 = var15;
         int var20 = var2.getTotalArmorValue();
         int var21 = -1;
         if (var2.isPotionActive(Potion.regeneration)) {
            var21 = this.updateCounter % MathHelper.ceiling_float_int(var14 + 5.0F);
         }

         this.mc.mcProfiler.ff("armor");

         for (int var22 = 0; var22 < 10; var22++) {
            if (var20 > 0) {
               int var23 = var11 + var22 * 8;
               if (var22 * 2 + 1 < var20) {
                  this.drawTexturedModalRect(var23, var18, 34, 9, 9, 9);
               }

               if (var22 * 2 + 1 == var20) {
                  this.drawTexturedModalRect(var23, var18, 25, 9, 9, 9);
               }

               if (var22 * 2 + 1 > var20) {
                  this.drawTexturedModalRect(var23, var18, 16, 9, 9, 9);
               }
            }
         }

         this.mc.mcProfiler.endStartSection("health");

         for (int var35 = MathHelper.ceiling_float_int((var14 + var15) / 2.0F) - 1; var35 >= 0; var35--) {
            byte var37 = 16;
            if (var2.isPotionActive(Potion.poison)) {
               var37 += 36;
            } else if (var2.isPotionActive(Potion.wither)) {
               var37 += 72;
            }

            byte var24 = 0;
            if (var4) {
               var24 = 1;
            }

            int var25 = MathHelper.ceiling_float_int((var35 + 1) / 10.0F) - 1;
            int var26 = var11 + var35 % 10 * 8;
            int var27 = var13 - var25 * var17;
            if (var34 <= 4) {
               var27 += this.rand.nextInt(2);
            }

            if (var35 == var21) {
               var27 -= 2;
            }

            byte var28 = 0;
            if (var2.worldObj.getWorldInfo().isHardcoreModeEnabled()) {
               var28 = 5;
            }

            this.drawTexturedModalRect(var26, var27, 16 + var24 * 9, 9 * var28, 9, 9);
            if (var4) {
               if (var35 * 2 + 1 < var5) {
                  this.drawTexturedModalRect(var26, var27, var37 + 54, 9 * var28, 9, 9);
               }

               if (var35 * 2 + 1 == var5) {
                  this.drawTexturedModalRect(var26, var27, var37 + 63, 9 * var28, 9, 9);
               }
            }

            if (var19 <= 0.0F) {
               if (var35 * 2 + 1 < var34) {
                  this.drawTexturedModalRect(var26, var27, var37 + 36, 9 * var28, 9, 9);
               }

               if (var35 * 2 + 1 == var34) {
                  this.drawTexturedModalRect(var26, var27, var37 + 45, 9 * var28, 9, 9);
               }
            } else {
               if (var19 == var15 && var15 % 2.0F == 1.0F) {
                  this.drawTexturedModalRect(var26, var27, var37 + 153, 9 * var28, 9, 9);
               } else {
                  this.drawTexturedModalRect(var26, var27, var37 + 144, 9 * var28, 9, 9);
               }

               var19 -= 2.0F;
            }
         }

         Entity var36 = var2.ridingEntity;
         if (var36 == null) {
            this.mc.mcProfiler.endStartSection("food");

            for (int var41 = 0; var41 < 10; var41++) {
               int var44 = var13;
               byte var47 = 16;
               byte var50 = 0;
               if (var2.isPotionActive(Potion.hunger)) {
                  var47 += 36;
                  var50 = 13;
               }

               if (var2.getFoodStats().getSaturationLevel() <= 0.0F && this.updateCounter % (var8 * 3 + 1) == 0) {
                  var44 = var13 + (this.rand.nextInt(3) - 1);
               }

               if (var6) {
                  var50 = 1;
               }

               int var52 = var12 - var41 * 8 - 9;
               this.drawTexturedModalRect(var52, var44, 16 + var50 * 9, 27, 9, 9);
               if (var6) {
                  if (var41 * 2 + 1 < var9) {
                     this.drawTexturedModalRect(var52, var44, var47 + 54, 27, 9, 9);
                  }

                  if (var41 * 2 + 1 == var9) {
                     this.drawTexturedModalRect(var52, var44, var47 + 63, 27, 9, 9);
                  }
               }

               if (var41 * 2 + 1 < var8) {
                  this.drawTexturedModalRect(var52, var44, var47 + 36, 27, 9, 9);
               }

               if (var41 * 2 + 1 == var8) {
                  this.drawTexturedModalRect(var52, var44, var47 + 45, 27, 9, 9);
               }
            }
         } else if (var36 instanceof EntityLivingBase var38) {
            this.mc.mcProfiler.endStartSection("mountHealth");
            int var40 = (int)Math.ceil(var38.getHealth());
            float var43 = var38.getMaxHealth();
            int var46 = (int)(var43 + 0.5F) / 2;
            if (var46 > 30) {
               var46 = 30;
            }

            int var49 = var13;

            for (byte var51 = 0; var46 > 0; var51 += 20) {
               int var29 = Math.min(var46, 10);
               var46 -= var29;

               for (int var30 = 0; var30 < var29; var30++) {
                  byte var31 = 52;
                  byte var32 = 0;
                  if (var6) {
                     var32 = 1;
                  }

                  int var33 = var12 - var30 * 8 - 9;
                  this.drawTexturedModalRect(var33, var49, var31 + var32 * 9, 9, 9, 9);
                  if (var30 * 2 + 1 + var51 < var40) {
                     this.drawTexturedModalRect(var33, var49, var31 + 36, 9, 9, 9);
                  }

                  if (var30 * 2 + 1 + var51 == var40) {
                     this.drawTexturedModalRect(var33, var49, var31 + 45, 9, 9, 9);
                  }
               }

               var49 -= 10;
            }
         }

         this.mc.mcProfiler.endStartSection("net/minecraft/block/BlockSeaLantern");
         if (var2.isInsideOfMaterial(Material.water)) {
            int var39 = this.mc.thePlayer.getAir();
            int var42 = MathHelper.ceiling_double_int((var39 - 2) * 10.0 / 300.0);
            int var45 = MathHelper.ceiling_double_int(var39 * 10.0 / 300.0) - var42;

            for (int var48 = 0; var48 < var42 + var45; var48++) {
               if (var48 < var42) {
                  this.drawTexturedModalRect(var12 - var48 * 8 - 9, var18, 16, 18, 9, 9);
               } else {
                  this.drawTexturedModalRect(var12 - var48 * 8 - 9, var18, 25, 18, 9, 9);
               }
            }
         }

         this.mc.mcProfiler.endSection();
      }
   }

   private void renderBossHealth() {
      if (BossStatus.bossName != null && BossStatus.statusBarTime > 0) {
         BossStatus.statusBarTime--;
         FontRenderer var1 = this.mc.fontRendererObj;
         ScaledResolution var2 = new ScaledResolution(this.mc);
         int var3 = var2.getScaledWidth();
         short var4 = 182;
         int var5 = var3 / 2 - var4 / 2;
         int var6 = (int)(BossStatus.healthScale * (var4 + 1));
         byte var7 = 12;
         this.drawTexturedModalRect(var5, var7, 0, 74, var4, 5);
         this.drawTexturedModalRect(var5, var7, 0, 74, var4, 5);
         if (var6 > 0) {
            this.drawTexturedModalRect(var5, var7, 0, 79, var6, 5);
         }

         String var8 = BossStatus.bossName;
         this.getFontRenderer().drawStringWithShadow(var8, var3 / 2 - this.getFontRenderer().getStringWidth(var8) / 2, var7 - 10, 16777215);
         GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
         this.mc.getTextureManager().f(icons);
      }
   }

   private void renderPumpkinOverlay(ScaledResolution var1) {
      GlStateManager.disableDepth();
      GlStateManager.depthMask(false);
      GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
      GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
      GlStateManager.Rz();
      this.mc.getTextureManager().f(aih);
      Tessellator var2 = Tessellator.getInstance();
      WorldRenderer var3 = var2.getWorldRenderer();
      var3.begin(7, DefaultVertexFormats.aqF);
      var3.pos(0.0, var1.getScaledHeight(), -90.0).tex(0.0, 1.0).endVertex();
      var3.pos(var1.getScaledWidth(), var1.getScaledHeight(), -90.0).tex(1.0, 1.0).endVertex();
      var3.pos(var1.getScaledWidth(), 0.0, -90.0).tex(1.0, 0.0).endVertex();
      var3.pos(0.0, 0.0, -90.0).tex(0.0, 0.0).endVertex();
      var2.draw();
      GlStateManager.depthMask(true);
      GlStateManager.enableDepth();
      GlStateManager.LH();
      GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
   }

   public void renderVignette(float var1, ScaledResolution var2) {
      if (!cak.awJ()) {
         GlStateManager.enableDepth();
         GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
      } else {
         var1 = 1.0F - var1;
         var1 = MathHelper.clamp_float(var1, 0.0F, 1.0F);
         WorldBorder var3 = this.mc.theWorld.getWorldBorder();
         float var4 = (float)var3.getClosestDistance(this.mc.thePlayer);
         double var5 = Math.min(var3.getResizeSpeed() * var3.getWarningTime() * 1000.0, Math.abs(var3.getTargetSize() - var3.getDiameter()));
         double var7 = Math.max(var3.getWarningDistance(), var5);
         if (var4 < var7) {
            var4 = 1.0F - (float)(var4 / var7);
         } else {
            var4 = 0.0F;
         }

         this.prevVignetteBrightness = (float)(this.prevVignetteBrightness + (var1 - this.prevVignetteBrightness) * 0.01);
         GlStateManager.disableDepth();
         GlStateManager.depthMask(false);
         GlStateManager.tryBlendFuncSeparate(0, 769, 1, 0);
         if (var4 > 0.0F) {
            GlStateManager.color(0.0F, var4, var4, 1.0F);
         } else {
            GlStateManager.color(this.prevVignetteBrightness, this.prevVignetteBrightness, this.prevVignetteBrightness, 1.0F);
         }

         this.mc.getTextureManager().f(aif);
         Tessellator var9 = Tessellator.getInstance();
         WorldRenderer var10 = var9.getWorldRenderer();
         var10.begin(7, DefaultVertexFormats.aqF);
         var10.pos(0.0, var2.getScaledHeight(), -90.0).tex(0.0, 1.0).endVertex();
         var10.pos(var2.getScaledWidth(), var2.getScaledHeight(), -90.0).tex(1.0, 1.0).endVertex();
         var10.pos(var2.getScaledWidth(), 0.0, -90.0).tex(1.0, 0.0).endVertex();
         var10.pos(0.0, 0.0, -90.0).tex(0.0, 0.0).endVertex();
         var9.draw();
         GlStateManager.depthMask(true);
         GlStateManager.enableDepth();
         GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
         GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
      }
   }

   private void renderPortal(float var1, ScaledResolution var2) {
      if (var1 < 1.0F) {
         var1 *= var1;
         var1 *= var1;
         var1 = var1 * 0.8F + 0.2F;
      }

      GlStateManager.Rz();
      GlStateManager.disableDepth();
      GlStateManager.depthMask(false);
      GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
      GlStateManager.color(1.0F, 1.0F, 1.0F, var1);
      this.mc.getTextureManager().f(TextureMap.locationBlocksTexture);
      TextureAtlasSprite var3 = this.mc.getBlockRendererDispatcher().getBlockModelShapes().getTexture(Blocks.portal.getDefaultState());
      float var4 = var3.getMinU();
      float var5 = var3.getMinV();
      float var6 = var3.getMaxU();
      float var7 = var3.getMaxV();
      Tessellator var8 = Tessellator.getInstance();
      WorldRenderer var9 = var8.getWorldRenderer();
      var9.begin(7, DefaultVertexFormats.aqF);
      var9.pos(0.0, var2.getScaledHeight(), -90.0).tex(var4, var7).endVertex();
      var9.pos(var2.getScaledWidth(), var2.getScaledHeight(), -90.0).tex(var6, var7).endVertex();
      var9.pos(var2.getScaledWidth(), 0.0, -90.0).tex(var6, var5).endVertex();
      var9.pos(0.0, 0.0, -90.0).tex(var4, var5).endVertex();
      var8.draw();
      GlStateManager.depthMask(true);
      GlStateManager.enableDepth();
      GlStateManager.LH();
      GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
   }

   private void renderHotbarItem(int var1, int var2, int var3, float var4, EntityPlayer var5) {
      ItemStack var6 = var5.inventory.mainInventory[var1];
      if (var6 != null) {
         float var7 = var6.animationsToGo - var4;
         if (var7 > 0.0F) {
            GlStateManager.pushMatrix();
            float var8 = 1.0F + var7 / 5.0F;
            GlStateManager.translate(var2 + 8, var3 + 12, 0.0F);
            GlStateManager.scale(1.0F / var8, (var8 + 1.0F) / 2.0F, 1.0F);
            GlStateManager.translate(-(var2 + 8), -(var3 + 12), 0.0F);
         }

         this.itemRenderer.b(var6, var2, var3);
         if (var7 > 0.0F) {
            GlStateManager.popMatrix();
         }

         this.itemRenderer.renderItemOverlays(this.mc.fontRendererObj, var6, var2, var3);
      }
   }

   public void updateTick() {
      if (this.recordPlayingUpFor > 0) {
         this.recordPlayingUpFor--;
      }

      if (this.titlesTimer > 0) {
         this.titlesTimer--;
         if (this.titlesTimer <= 0) {
            this.displayedTitle = "";
            this.displayedSubTitle = "";
         }
      }

      this.updateCounter++;
      if (this.mc.thePlayer != null) {
         ItemStack var1 = this.mc.thePlayer.inventory.getCurrentItem();
         if (var1 == null) {
            this.remainingHighlightTicks = 0;
         } else if (this.highlightingItemStack != null
            && var1.getItem() == this.highlightingItemStack.getItem()
            && ItemStack.areItemStackTagsEqual(var1, this.highlightingItemStack)
            && (var1.isItemStackDamageable() || var1.getMetadata() == this.highlightingItemStack.getMetadata())) {
            if (this.remainingHighlightTicks > 0) {
               this.remainingHighlightTicks--;
            }
         } else {
            this.remainingHighlightTicks = 40;
         }

         this.highlightingItemStack = var1;
      }
   }

   public void setRecordPlayingMessage(String var1) {
      this.setRecordPlaying(I18n.format("record.nowPlaying", var1), true);
   }

   public void setRecordPlaying(String var1, boolean var2) {
      this.recordPlaying = var1;
      this.recordPlayingUpFor = 60;
      this.recordIsPlaying = var2;
   }

   public void displayTitle(String var1, String var2, int var3, int var4, int var5) {
      if (var1 == null && var2 == null && var3 < 0 && var4 < 0 && var5 < 0) {
         this.displayedTitle = "";
         this.displayedSubTitle = "";
         this.titlesTimer = 0;
      } else if (var1 != null) {
         this.displayedTitle = var1;
         this.titlesTimer = this.titleFadeIn + this.titleDisplayTime + this.titleFadeOut;
      } else if (var2 != null) {
         this.displayedSubTitle = var2;
      } else {
         if (var3 >= 0) {
            this.titleFadeIn = var3;
         }

         if (var4 >= 0) {
            this.titleDisplayTime = var4;
         }

         if (var5 >= 0) {
            this.titleFadeOut = var5;
         }

         if (this.titlesTimer > 0) {
            this.titlesTimer = this.titleFadeIn + this.titleDisplayTime + this.titleFadeOut;
         }
      }
   }

   public void setRecordPlaying(IChatComponent var1, boolean var2) {
      this.setRecordPlaying(var1.azV(), var2);
   }

   public GuiNewChat getChatGUI() {
      return this.persistantChatGUI;
   }

   public int getUpdateCounter() {
      return this.updateCounter;
   }

   public FontRenderer getFontRenderer() {
      return this.mc.fontRendererObj;
   }

   public GuiSpectator getSpectatorGui() {
      return this.spectatorGui;
   }

   public GuiPlayerTabOverlay getTabList() {
      return this.overlayPlayerList;
   }

   public void resetPlayersOverlayFooterHeader() {
      this.overlayPlayerList.resetFooterHeader();
   }
}
