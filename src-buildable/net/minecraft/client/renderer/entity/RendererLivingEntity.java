package net.minecraft.client.renderer.entity;

import com.google.common.collect.Lists;
import java.nio.FloatBuffer;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelSpider;
import net.minecraft.client.renderer.GLAllocation;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EnumPlayerModelParts;
import net.minecraft.scoreboard.ScorePlayerTeam;
import net.minecraft.scoreboard.Team;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.MathHelper;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.opengl.GL11;

public abstract class RendererLivingEntity<T extends EntityLivingBase> extends Render<T> {
   public static final boolean apf = Boolean.getBoolean("animate.model.living");
   private static final Logger logger = LogManager.getLogger();
   private static final DynamicTexture textureBrightness = new DynamicTexture(16, 16);
   public static float api = 64.0F;
   public static float apj = 32.0F;
   public ModelBase mainModel;
   public EntityLivingBase renderEntity;
   public float renderLimbSwing;
   public float renderLimbSwingAmount;
   public float renderAgeInTicks;
   public float renderHeadYaw;
   public float renderHeadPitch;
   public float renderScaleFactor;
   public float renderPartialTicks;
   protected FloatBuffer brightnessBuffer = GLAllocation.createDirectFloatBuffer(4);
   protected List<LayerRenderer<T>> layerRenderers = Lists.newArrayList();
   protected boolean renderOutlines = false;
   private boolean renderModelPushMatrix;
   private boolean renderLayersPushMatrix;
   private boolean brightnessCacheActive;
   private EntityLivingBase brightnessCacheEntity;
   private float brightnessCachePartialTicks;
   private float brightnessCacheValue;

   public RendererLivingEntity(RenderManager var1, ModelBase var2, float var3) {
      super(var1);
      this.mainModel = var2;
      this.shadowSize = var3;
      this.renderModelPushMatrix = this.mainModel instanceof ModelSpider;
   }

   public <V extends EntityLivingBase, U extends LayerRenderer<V>> boolean addLayer(U var1) {
      return this.layerRenderers.add(var1);
   }

   protected <V extends EntityLivingBase, U extends LayerRenderer<V>> boolean removeLayer(U var1) {
      return this.layerRenderers.remove(var1);
   }

   public ModelBase getMainModel() {
      return this.mainModel;
   }

   protected float interpolateRotation(float var1, float var2, float var3) {
      float var4 = var2 - var1;

      while (var4 < -180.0F) {
         var4 += 360.0F;
      }

      while (var4 >= 180.0F) {
         var4 -= 360.0F;
      }

      return var1 + var3 * var4;
   }

   public void transformHeldFull3DItemLayer() {
   }

   public void doRender(T var1, double var2, double var4, double var6, float var8, float var9) {
      fw var10 = new fw(var1, var1.isRiding(), var1.isChild());
      MoonClient.getInstance().getEventBus().publish(var10);
      if (!var10.cF()) {
         if (apf) {
            var1.limbSwingAmount = 1.0F;
         }

         this.brightnessCacheEntity = null;
         this.brightnessCacheActive = true;
         GlStateManager.pushMatrix();
         GlStateManager.disableCull();
         this.mainModel.swingProgress = this.getSwingProgress((T)var1, var9);
         this.mainModel.isRiding = var10.dN();
         this.mainModel.isChild = var10.dO();

         try {
            float var11 = this.interpolateRotation(var1.prevRenderYawOffset, var1.renderYawOffset, var9);
            float var12 = this.interpolateRotation(var1.prevRotationYawHead, var1.rotationYawHead, var9);
            float var13 = var12 - var11;
            if (this.mainModel.isRiding && var1.ridingEntity instanceof EntityLivingBase var14) {
               var11 = this.interpolateRotation(var14.prevRenderYawOffset, var14.renderYawOffset, var9);
               var13 = var12 - var11;
               float var25 = MathHelper.wrapAngleTo180_float(var13);
               if (var25 < -85.0F) {
                  var25 = -85.0F;
               }

               if (var25 >= 85.0F) {
                  var25 = 85.0F;
               }

               var11 = var12 - var25;
               if (var25 * var25 > 2500.0F) {
                  var11 += var25 * 0.2F;
               }

               var13 = var12 - var11;
            }

            float var24 = var1.prevRotationPitch + (var1.rotationPitch - var1.prevRotationPitch) * var9;
            if (var1 == Minecraft.getMinecraft().thePlayer) {
               var24 = Minecraft.getMinecraft().thePlayer.lastRenderPitch
                  + (Minecraft.getMinecraft().thePlayer.renderPitch - Minecraft.getMinecraft().thePlayer.lastRenderPitch) * var9;
            }

            this.renderLivingAt((T)var1, var2, var4, var6);
            float var26 = this.handleRotationFloat((T)var1, var9);
            this.rotateCorpse((T)var1, var26, var11, var9);
            GlStateManager.enableRescaleNormal();
            GlStateManager.scale(-1.0F, -1.0F, 1.0F);
            this.preRenderCallback((T)var1, var9);
            float var16 = 0.0625F;
            GlStateManager.translate(0.0F, -1.5078125F, 0.0F);
            float var17 = var1.prevLimbSwingAmount + (var1.limbSwingAmount - var1.prevLimbSwingAmount) * var9;
            float var18 = var1.limbSwing - var1.limbSwingAmount * (1.0F - var9);
            if (var1.isChild()) {
               var18 *= 3.0F;
            }

            if (var17 > 1.0F) {
               var17 = 1.0F;
            }

            GlStateManager.LH();
            this.mainModel.setLivingAnimations(var1, var18, var17, var9);
            this.mainModel.setRotationAngles(var18, var17, var26, var13, var24, 0.0625F, var1);
            if (cpm.aIt()) {
               this.renderEntity = var1;
               this.renderLimbSwing = var18;
               this.renderLimbSwingAmount = var17;
               this.renderAgeInTicks = var26;
               this.renderHeadYaw = var13;
               this.renderHeadPitch = var24;
               this.renderScaleFactor = var16;
               this.renderPartialTicks = var9;
            }

            if (this.renderOutlines) {
               boolean var27 = this.setScoreTeamColor((T)var1);
               this.renderModel((T)var1, var18, var17, var26, var13, var24, 0.0625F);
               if (var27) {
                  this.unsetScoreTeamColor();
               }
            } else {
               boolean var19 = this.setDoRenderBrightness((T)var1, var9);
               if (cnz.aIt()) {
                  cnz.aJn();
               }

               if (this.renderModelPushMatrix) {
                  GlStateManager.pushMatrix();
               }

               this.renderModel((T)var1, var18, var17, var26, var13, var24, 0.0625F);
               if (this.renderModelPushMatrix) {
                  GlStateManager.popMatrix();
               }

               if (cnz.aIt()) {
                  if (cnz.aJo()) {
                     this.renderModelPushMatrix = true;
                     cnz.aJp();
                     GlStateManager.pushMatrix();
                     this.renderModel((T)var1, var18, var17, var26, var13, var24, var16);
                     GlStateManager.popMatrix();
                     cnz.aJq();
                  }

                  cnz.aJr();
               }

               if (var19) {
                  this.unsetBrightness();
               }

               GlStateManager.depthMask(true);
               fv var20 = new fv(var1);
               MoonClient.getInstance().getEventBus().publish(var20);
               if (!var20.cF() && (!(var1 instanceof EntityPlayer) || !((EntityPlayer)var1).isSpectator())) {
                  this.renderLayers((T)var1, var18, var17, var9, var26, var13, var24, 0.0625F);
               }
            }

            if (cpm.aIt()) {
               this.renderEntity = null;
            }

            GlStateManager.disableRescaleNormal();
         } catch (Exception var21) {
            logger.error("Couldn't render entity", var21);
         }

         this.brightnessCacheActive = false;
         this.brightnessCacheEntity = null;
         GlStateManager.setActiveTexture(OpenGlHelper.alC);
         GlStateManager.enableTexture2D();
         GlStateManager.setActiveTexture(OpenGlHelper.alB);
         GlStateManager.enableCull();
         GlStateManager.popMatrix();
         if (!this.renderOutlines) {
            super.doRender((T)var1, var2, var4, var6, var8, var9);
         }
      }
   }

   protected boolean setScoreTeamColor(T var1) {
      int var2 = 16777215;
      if (var1 instanceof EntityPlayer) {
         ScorePlayerTeam var3 = (ScorePlayerTeam)var1.getTeam();
         if (var3 != null) {
            String var4 = FontRenderer.getFormatFromString(var3.getColorPrefix());
            if (var4.length() >= 2) {
               var2 = this.getFontRendererFromRenderManager().h(var4.charAt(1));
            }
         }
      }

      float var6 = (var2 >> 16 & 0xFF) / 255.0F;
      float var7 = (var2 >> 8 & 0xFF) / 255.0F;
      float var5 = (var2 & 0xFF) / 255.0F;
      GlStateManager.disableLighting();
      GlStateManager.setActiveTexture(OpenGlHelper.alB);
      GlStateManager.color(var6, var7, var5, 1.0F);
      GlStateManager.disableTexture2D();
      GlStateManager.setActiveTexture(OpenGlHelper.alC);
      GlStateManager.disableTexture2D();
      GlStateManager.setActiveTexture(OpenGlHelper.alB);
      return true;
   }

   protected void unsetScoreTeamColor() {
      GlStateManager.enableLighting();
      GlStateManager.setActiveTexture(OpenGlHelper.alB);
      GlStateManager.enableTexture2D();
      GlStateManager.setActiveTexture(OpenGlHelper.alC);
      GlStateManager.enableTexture2D();
      GlStateManager.setActiveTexture(OpenGlHelper.alB);
   }

   protected void renderModel(T var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      boolean var8 = !var1.isInvisible();
      boolean var9 = !var8 && !var1.isInvisibleToPlayer(Minecraft.getMinecraft().thePlayer);
      if (var8 || var9) {
         if (!this.F((T)var1)) {
            return;
         }

         if (var9) {
            GlStateManager.pushMatrix();
            GlStateManager.color(1.0F, 1.0F, 1.0F, 0.15F);
            GlStateManager.depthMask(false);
            GlStateManager.RH();
            GlStateManager.blendFunc(770, 771);
            GlStateManager.alphaFunc(516, 0.003921569F);
         }

         fs var10 = new fs(var1, this.mainModel, var2, var3, var4, var5, var6, var7, true);
         MoonClient.getInstance().getEventBus().publish(var10);
         if (!var10.cF()) {
            this.mainModel.render(var1, var2, var3, var4, var5, var6, var7);
         }

         fs var11 = new fs(var1, this.mainModel, var2, var3, var4, var5, var6, var7, false);
         MoonClient.getInstance().getEventBus().publish(var11);
         if (var9) {
            GlStateManager.RG();
            GlStateManager.alphaFunc(516, 0.1F);
            GlStateManager.popMatrix();
            GlStateManager.depthMask(true);
         }
      }
   }

   protected boolean setDoRenderBrightness(T var1, float var2) {
      return this.setBrightness((T)var1, var2, true);
   }

   protected boolean setBrightness(T var1, float var2, boolean var3) {
      if (Minecraft.getMinecraft().getRenderManager().Vx()) {
         return false;
      }

      float var4;
      if (var1 == this.brightnessCacheEntity && var2 == this.brightnessCachePartialTicks) {
         var4 = this.brightnessCacheValue;
      } else {
         var4 = var1.getBrightness(var2);
         if (this.brightnessCacheActive) {
            this.brightnessCacheEntity = var1;
            this.brightnessCachePartialTicks = var2;
            this.brightnessCacheValue = var4;
         }
      }

      int var5 = this.getColorMultiplier((T)var1, var4, var2);
      boolean var6 = (var5 >> 24 & 0xFF) > 0;
      boolean var7 = var1.hurtTime > 0 && !Minecraft.getMinecraft().getRenderManager().Vx()
         || var1.deathTime > 0 && !Minecraft.getMinecraft().getRenderManager().Vx();
      if (!var6 && !var7) {
         return false;
      }

      if (!var6 && !var3) {
         return false;
      }

      GlStateManager.setActiveTexture(OpenGlHelper.alB);
      GlStateManager.enableTexture2D();
      GL11.glTexEnvi(8960, 8704, OpenGlHelper.alE);
      GL11.glTexEnvi(8960, OpenGlHelper.alJ, 8448);
      GL11.glTexEnvi(8960, OpenGlHelper.alK, OpenGlHelper.alB);
      GL11.glTexEnvi(8960, OpenGlHelper.alL, OpenGlHelper.alG);
      GL11.glTexEnvi(8960, OpenGlHelper.alN, 768);
      GL11.glTexEnvi(8960, OpenGlHelper.alO, 768);
      GL11.glTexEnvi(8960, OpenGlHelper.alQ, 7681);
      GL11.glTexEnvi(8960, OpenGlHelper.alR, OpenGlHelper.alB);
      GL11.glTexEnvi(8960, OpenGlHelper.alU, 770);
      GlStateManager.setActiveTexture(OpenGlHelper.alC);
      GlStateManager.enableTexture2D();
      GL11.glTexEnvi(8960, 8704, OpenGlHelper.alE);
      GL11.glTexEnvi(8960, OpenGlHelper.alJ, OpenGlHelper.alF);
      GL11.glTexEnvi(8960, OpenGlHelper.alK, OpenGlHelper.alH);
      GL11.glTexEnvi(8960, OpenGlHelper.alL, OpenGlHelper.alI);
      GL11.glTexEnvi(8960, OpenGlHelper.alM, OpenGlHelper.alH);
      GL11.glTexEnvi(8960, OpenGlHelper.alN, 768);
      GL11.glTexEnvi(8960, OpenGlHelper.alO, 768);
      GL11.glTexEnvi(8960, OpenGlHelper.alP, 770);
      GL11.glTexEnvi(8960, OpenGlHelper.alQ, 7681);
      GL11.glTexEnvi(8960, OpenGlHelper.alR, OpenGlHelper.alI);
      GL11.glTexEnvi(8960, OpenGlHelper.alU, 770);
      this.brightnessBuffer.position(0);
      if (var7) {
         this.brightnessBuffer.put(1.0F);
         this.brightnessBuffer.put(0.0F);
         this.brightnessBuffer.put(0.0F);
         this.brightnessBuffer.put(0.3F);
         if (cak.axp()) {
            cwl.u(1.0F, 0.0F, 0.0F, 0.3F);
         }
      } else {
         float var8 = (var5 >> 24 & 0xFF) / 255.0F;
         float var9 = (var5 >> 16 & 0xFF) / 255.0F;
         float var10 = (var5 >> 8 & 0xFF) / 255.0F;
         float var11 = (var5 & 0xFF) / 255.0F;
         this.brightnessBuffer.put(var9);
         this.brightnessBuffer.put(var10);
         this.brightnessBuffer.put(var11);
         this.brightnessBuffer.put(1.0F - var8);
         if (cak.axp()) {
            cwl.u(var9, var10, var11, 1.0F - var8);
         }
      }

      this.brightnessBuffer.flip();
      GL11.glTexEnv(8960, 8705, this.brightnessBuffer);
      GlStateManager.setActiveTexture(OpenGlHelper.alD);
      GlStateManager.enableTexture2D();
      GlStateManager.bindTexture(textureBrightness.getGlTextureId());
      GL11.glTexEnvi(8960, 8704, OpenGlHelper.alE);
      GL11.glTexEnvi(8960, OpenGlHelper.alJ, 8448);
      GL11.glTexEnvi(8960, OpenGlHelper.alK, OpenGlHelper.alI);
      GL11.glTexEnvi(8960, OpenGlHelper.alL, OpenGlHelper.alC);
      GL11.glTexEnvi(8960, OpenGlHelper.alN, 768);
      GL11.glTexEnvi(8960, OpenGlHelper.alO, 768);
      GL11.glTexEnvi(8960, OpenGlHelper.alQ, 7681);
      GL11.glTexEnvi(8960, OpenGlHelper.alR, OpenGlHelper.alI);
      GL11.glTexEnvi(8960, OpenGlHelper.alU, 770);
      GlStateManager.setActiveTexture(OpenGlHelper.alB);
      return true;
   }

   protected void unsetBrightness() {
      GlStateManager.setActiveTexture(OpenGlHelper.alB);
      GlStateManager.enableTexture2D();
      GL11.glTexEnvi(8960, 8704, OpenGlHelper.alE);
      GL11.glTexEnvi(8960, OpenGlHelper.alJ, 8448);
      GL11.glTexEnvi(8960, OpenGlHelper.alK, OpenGlHelper.alB);
      GL11.glTexEnvi(8960, OpenGlHelper.alL, OpenGlHelper.alG);
      GL11.glTexEnvi(8960, OpenGlHelper.alN, 768);
      GL11.glTexEnvi(8960, OpenGlHelper.alO, 768);
      GL11.glTexEnvi(8960, OpenGlHelper.alQ, 8448);
      GL11.glTexEnvi(8960, OpenGlHelper.alR, OpenGlHelper.alB);
      GL11.glTexEnvi(8960, OpenGlHelper.alS, OpenGlHelper.alG);
      GL11.glTexEnvi(8960, OpenGlHelper.alU, 770);
      GL11.glTexEnvi(8960, OpenGlHelper.alV, 770);
      GlStateManager.setActiveTexture(OpenGlHelper.alC);
      GL11.glTexEnvi(8960, 8704, OpenGlHelper.alE);
      GL11.glTexEnvi(8960, OpenGlHelper.alJ, 8448);
      GL11.glTexEnvi(8960, OpenGlHelper.alN, 768);
      GL11.glTexEnvi(8960, OpenGlHelper.alO, 768);
      GL11.glTexEnvi(8960, OpenGlHelper.alK, 5890);
      GL11.glTexEnvi(8960, OpenGlHelper.alL, OpenGlHelper.alI);
      GL11.glTexEnvi(8960, OpenGlHelper.alQ, 8448);
      GL11.glTexEnvi(8960, OpenGlHelper.alU, 770);
      GL11.glTexEnvi(8960, OpenGlHelper.alR, 5890);
      GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
      GlStateManager.setActiveTexture(OpenGlHelper.alD);
      GlStateManager.disableTexture2D();
      GlStateManager.bindTexture(0);
      GL11.glTexEnvi(8960, 8704, OpenGlHelper.alE);
      GL11.glTexEnvi(8960, OpenGlHelper.alJ, 8448);
      GL11.glTexEnvi(8960, OpenGlHelper.alN, 768);
      GL11.glTexEnvi(8960, OpenGlHelper.alO, 768);
      GL11.glTexEnvi(8960, OpenGlHelper.alK, 5890);
      GL11.glTexEnvi(8960, OpenGlHelper.alL, OpenGlHelper.alI);
      GL11.glTexEnvi(8960, OpenGlHelper.alQ, 8448);
      GL11.glTexEnvi(8960, OpenGlHelper.alU, 770);
      GL11.glTexEnvi(8960, OpenGlHelper.alR, 5890);
      GlStateManager.setActiveTexture(OpenGlHelper.alB);
      if (cak.axp()) {
         cwl.u(0.0F, 0.0F, 0.0F, 0.0F);
      }
   }

   protected void renderLivingAt(T var1, double var2, double var4, double var6) {
      GlStateManager.translate((float)var2, (float)var4, (float)var6);
   }

   protected void rotateCorpse(T var1, float var2, float var3, float var4) {
      GlStateManager.rotate(180.0F - var3, 0.0F, 1.0F, 0.0F);
      if (var1.deathTime > 0) {
         float var5 = (var1.deathTime + var4 - 1.0F) / 20.0F * 1.6F;
         var5 = MathHelper.sqrt_float(var5);
         if (var5 > 1.0F) {
            var5 = 1.0F;
         }

         GlStateManager.rotate(var5 * this.getDeathMaxRotation((T)var1), 0.0F, 0.0F, 1.0F);
      } else if (dq(var1.getName()) && (!(var1 instanceof EntityPlayer) || ((EntityPlayer)var1).isWearing(EnumPlayerModelParts.CAPE))) {
         GlStateManager.translate(0.0F, var1.height + 0.1F, 0.0F);
         GlStateManager.rotate(180.0F, 0.0F, 0.0F, 1.0F);
      }
   }

   private static boolean dq(String var0) {
      if (var0 == null) {
         return false;
      }

      if (var0.indexOf(167) >= 0) {
         var0 = EnumChatFormatting.getTextWithoutFormattingCodes(var0);
         if (var0 == null) {
            return false;
         }
      }

      return var0.equals("Dinnerbone") || var0.equals("Grumm");
   }

   protected float getSwingProgress(T var1, float var2) {
      return var1.getSwingProgress(var2);
   }

   protected float handleRotationFloat(T var1, float var2) {
      return var1.ticksExisted + var2;
   }

   protected void renderLayers(T var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      net.minecraft.profiler.Profiler var9 = Minecraft.getMinecraft().mcProfiler;
      boolean var10 = ayx.p(var1);

      for (LayerRenderer var12 : this.layerRenderers) {
         if (!var10 || !ayx.c(var12)) {
            var9.o(var12.getClass());

            try {
               this.a(var12, (T)var1, var2, var3, var4, var5, var6, var7, var8);
            } finally {
               var9.endSection();
            }
         }
      }
   }

   private void a(LayerRenderer<T> var1, T var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9) {
      boolean var10 = this.setBrightness((T)var2, var5, var1.shouldCombineTextures());
      if (cnz.aIt()) {
         cnz.aJn();
      }

      if (this.renderLayersPushMatrix) {
         GlStateManager.pushMatrix();
      }

      var1.doRenderLayer(var2, var3, var4, var5, var6, var7, var8, var9);
      if (this.renderLayersPushMatrix) {
         GlStateManager.popMatrix();
      }

      if (cnz.aIt()) {
         if (cnz.aJo()) {
            this.renderLayersPushMatrix = true;
            cnz.aJp();
            GlStateManager.pushMatrix();
            var1.doRenderLayer(var2, var3, var4, var5, var6, var7, var8, var9);
            GlStateManager.popMatrix();
            cnz.aJq();
         }

         cnz.aJr();
      }

      if (var10) {
         this.unsetBrightness();
      }
   }

   protected float getDeathMaxRotation(T var1) {
      return 90.0F;
   }

   protected int getColorMultiplier(T var1, float var2, float var3) {
      return 0;
   }

   protected void preRenderCallback(T var1, float var2) {
   }

   public void renderName(T var1, double var2, double var4, double var6) {
      if (Minecraft.getMinecraft().getRenderManager().VA()) {
         fx var8 = new fx(var1);
         MoonClient.getInstance().getEventBus().publish(var8);
         if (!var8.cF()) {
            if (this.canRenderName((T)var1)) {
               double var9 = var1.getDistanceSqToEntity(this.renderManager.livingPlayer);
               float var11 = var1.isSneaking() ? apj : api;
               if (var9 < var11 * var11) {
                  String var12 = var1.ach();
                  float var13 = 0.02666667F;
                  GlStateManager.alphaFunc(516, 0.1F);
                  if (var1.isSneaking()) {
                     FontRenderer var14 = this.getFontRendererFromRenderManager();
                     GlStateManager.pushMatrix();
                     GlStateManager.translate((float)var2, (float)var4 + var1.height + 0.5F - (var1.isChild() ? var1.height / 2.0F : 0.0F), (float)var6);
                     GL11.glNormal3f(0.0F, 1.0F, 0.0F);
                     GlStateManager.rotate(-this.renderManager.playerViewY, 0.0F, 1.0F, 0.0F);
                     GlStateManager.rotate(this.renderManager.playerViewX, 1.0F, 0.0F, 0.0F);
                     GlStateManager.scale(-0.02666667F, -0.02666667F, 0.02666667F);
                     GlStateManager.translate(0.0F, 9.374999F, 0.0F);
                     GlStateManager.disableLighting();
                     GlStateManager.depthMask(false);
                     GlStateManager.RH();
                     GlStateManager.disableTexture2D();
                     GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
                     int var15 = var14.getStringWidth(var12) / 2;
                     Tessellator var16 = Tessellator.getInstance();
                     WorldRenderer var17 = var16.getWorldRenderer();
                     var17.begin(7, DefaultVertexFormats.aqE);
                     var17.pos(-var15 - 1, -1.0, 0.0).color(0.0F, 0.0F, 0.0F, 0.25F).endVertex();
                     var17.pos(-var15 - 1, 8.0, 0.0).color(0.0F, 0.0F, 0.0F, 0.25F).endVertex();
                     var17.pos(var15 + 1, 8.0, 0.0).color(0.0F, 0.0F, 0.0F, 0.25F).endVertex();
                     var17.pos(var15 + 1, -1.0, 0.0).color(0.0F, 0.0F, 0.0F, 0.25F).endVertex();
                     var16.draw();
                     GlStateManager.enableTexture2D();
                     GlStateManager.depthMask(true);
                     var14.b(var12, -var15, 0.0F, 553648127);
                     GlStateManager.enableLighting();
                     GlStateManager.RG();
                     GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
                     GlStateManager.popMatrix();
                  } else {
                     this.renderOffsetLivingLabel((T)var1, var2, var4 - (var1.isChild() ? var1.height / 2.0F : 0.0), var6, var12, 0.02666667F, var9);
                  }
               }
            }
         }
      }
   }

   protected boolean canRenderName(T var1) {
      EntityPlayerSP var2 = Minecraft.getMinecraft().thePlayer;
      if (var1 instanceof EntityPlayer && var1 != var2) {
         Team var3 = var1.getTeam();
         Team var4 = var2.getTeam();
         if (var3 != null) {
            Team.EnumVisible var5 = var3.getNameTagVisibility();
            switch (var5) {
               case NEVER:
                  return false;
               case HIDE_FOR_OTHER_TEAMS:
                  return var4 == null || var3.isSameTeam(var4);
               case HIDE_FOR_OWN_TEAM:
                  return var4 == null || !var3.isSameTeam(var4);
               default:
                  return true;
            }
         }
      }

      return Minecraft.Iv() && var1 != this.renderManager.livingPlayer && !var1.isInvisibleToPlayer(var2) && var1.riddenByEntity == null;
   }

   public void setRenderOutlines(boolean var1) {
      this.renderOutlines = var1;
   }

   public List<LayerRenderer<T>> VH() {
      return this.layerRenderers;
   }

   static {
      int[] var0 = textureBrightness.getTextureData();

      for (int var1 = 0; var1 < 256; var1++) {
         var0[var1] = -1;
      }

      textureBrightness.updateDynamicTexture();
   }
}
