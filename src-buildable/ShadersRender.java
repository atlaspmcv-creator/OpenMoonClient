import java.nio.IntBuffer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.EntityRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.ItemRenderer;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.RenderGlobal;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.culling.ClippingHelper;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.culling.ICamera;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.Entity;
import net.minecraft.tileentity.TileEntityEndPortal;
import net.minecraft.util.EnumWorldBlockLayer;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.EXTFramebufferObject;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL30;

public class ShadersRender {
   private static final ResourceLocation box = new ResourceLocation("textures/entity/end_portal.png");

   public static void setFrustrumPosition(ICamera iCamera, double doubleValue, double doubleValue2, double doubleValue3) {
      iCamera.setPosition(doubleValue, doubleValue2, doubleValue3);
   }

   public static void setupTerrain(RenderGlobal renderGlobal, Entity entity, double doubleValue, ICamera iCamera, int value, boolean flag) {
      renderGlobal.setupTerrain(entity, doubleValue, iCamera, value, flag);
   }

   public static void beginTerrainSolid() {
      if (Shaders.bhi) {
         Shaders.bip = true;
         Shaders.useProgram(Shaders.bln);
      }
   }

   public static void beginTerrainCutoutMipped() {
      if (Shaders.bhi) {
         Shaders.useProgram(Shaders.bln);
      }
   }

   public static void beginTerrainCutout() {
      if (Shaders.bhi) {
         Shaders.useProgram(Shaders.bln);
      }
   }

   public static void endTerrain() {
      if (Shaders.bhi) {
         Shaders.useProgram(Shaders.blj);
      }
   }

   public static void beginTranslucent() {
      if (Shaders.bhi) {
         if (Shaders.usedDepthBuffers >= 2) {
            GlStateManager.setActiveTexture(33995);
            Shaders.checkGLError("pre copy depth");
            GL11.glCopyTexSubImage2D(3553, 0, 0, 0, 0, 0, Shaders.bhg, Shaders.bhh);
            Shaders.checkGLError("copy depth");
            GlStateManager.setActiveTexture(33984);
         }

         Shaders.useProgram(Shaders.ProgramWater);
      }
   }

   public static void endTranslucent() {
      if (Shaders.bhi) {
         Shaders.useProgram(Shaders.blj);
      }
   }

   public static void renderHand0(EntityRenderer entityRenderer, float floatValue, int value) {
      if (!Shaders.bhm) {
         boolean flag = Shaders.isItemToRenderMainTranslucent();
         boolean flag2 = Shaders.isItemToRenderOffTranslucent();
         if (!flag || !flag2) {
            Shaders.readCenterDepth();
            Shaders.beginHand(false);
            GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
            Shaders.setSkipRenderHands(flag, flag2);
            entityRenderer.a(floatValue, value, true, false, false);
            Shaders.endHand();
            Shaders.setHandsRendered(!flag, !flag2);
            Shaders.setSkipRenderHands(false, false);
         }
      }
   }

   public static void renderHand1(EntityRenderer entityRenderer, float floatValue, int value) {
      if (!Shaders.bhm && !Shaders.isBothHandsRendered()) {
         Shaders.readCenterDepth();
         GlStateManager.RH();
         Shaders.beginHand(true);
         GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
         Shaders.setSkipRenderHands(Shaders.isHandRenderedMain(), Shaders.isHandRenderedOff());
         entityRenderer.a(floatValue, value, true, false, true);
         Shaders.endHand();
         Shaders.setHandsRendered(true, true);
         Shaders.setSkipRenderHands(false, false);
      }
   }

   public static void renderItemFP(ItemRenderer itemRenderer, float floatValue, boolean flag) {
      Shaders.setRenderingFirstPersonHand(true);
      GlStateManager.depthMask(true);
      if (flag) {
         GlStateManager.depthFunc(519);
         GL11.glPushMatrix();
         IntBuffer intBuffer = Shaders.activeDrawBuffers;
         Shaders.setDrawBuffers(Shaders.bol);
         Shaders.bhu = true;
         itemRenderer.dF(floatValue);
         Shaders.bhu = false;
         Shaders.setDrawBuffers(intBuffer);
         GL11.glPopMatrix();
      }

      GlStateManager.depthFunc(515);
      GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
      itemRenderer.dF(floatValue);
      Shaders.setRenderingFirstPersonHand(false);
   }

   public static void renderFPOverlay(EntityRenderer entityRenderer, float floatValue, int value) {
      if (!Shaders.bhm) {
         Shaders.beginFPOverlay();
         entityRenderer.a(floatValue, value, false, true, false);
         Shaders.endFPOverlay();
      }
   }

   public static void beginBlockDamage() {
      if (Shaders.bhi) {
         Shaders.useProgram(Shaders.blr);
         if (Shaders.blr.getId() == Shaders.bln.getId()) {
            Shaders.setDrawBuffers(Shaders.bom);
            GlStateManager.depthMask(false);
         }
      }
   }

   public static void endBlockDamage() {
      if (Shaders.bhi) {
         GlStateManager.depthMask(true);
         Shaders.useProgram(Shaders.blj);
      }
   }

   public static void renderShadowMap(EntityRenderer entityRenderer, int value, float floatValue, long longValue) {
      if (Shaders.usedShadowDepthBuffers > 0 && --Shaders.shadowPassCounter <= 0) {
         Minecraft mc = Minecraft.getMinecraft();
         mc.mcProfiler.endStartSection("shadow pass");
         RenderGlobal renderGlobal = mc.renderGlobal;
         Shaders.bhm = true;
         Shaders.shadowPassCounter = Shaders.bky;
         Shaders.preShadowPassThirdPersonView = mc.gameSettings.thirdPersonView;
         mc.gameSettings.thirdPersonView = 1;
         Shaders.checkGLError("pre shadow");
         GL11.glMatrixMode(5889);
         GL11.glPushMatrix();
         GL11.glMatrixMode(5888);
         GL11.glPushMatrix();
         mc.mcProfiler.endStartSection("shadow clear");
         EXTFramebufferObject.glBindFramebufferEXT(36160, Shaders.sfb);
         Shaders.checkGLError("shadow bind sfb");
         mc.mcProfiler.endStartSection("shadow camera");
         entityRenderer.setupCameraTransform(floatValue, 2);
         Shaders.setCameraShadow(floatValue);
         Shaders.checkGLError("shadow camera");
         Shaders.useProgram(Shaders.ble);
         GL20.glDrawBuffers(Shaders.bok);
         Shaders.checkGLError("shadow drawbuffers");
         GL11.glReadBuffer(0);
         Shaders.checkGLError("shadow readbuffer");
         EXTFramebufferObject.glFramebufferTexture2DEXT(36160, 36096, 3553, Shaders.boi.get(0), 0);
         if (Shaders.usedShadowColorBuffers != 0) {
            EXTFramebufferObject.glFramebufferTexture2DEXT(36160, 36064, 3553, Shaders.boh.get(0), 0);
         }

         Shaders.checkFramebufferStatus("shadow fb");
         GL11.glClearColor(1.0F, 1.0F, 1.0F, 1.0F);
         GL11.glClear(Shaders.usedShadowColorBuffers != 0 ? 16640 : 256);
         Shaders.checkGLError("shadow clear");
         mc.mcProfiler.endStartSection("shadow frustum");
         ClippingHelper clippingHelper = ClippingHelperShadow.getInstance();
         mc.mcProfiler.endStartSection("shadow culling");
         Frustum frustum = new Frustum(clippingHelper);
         Entity entity = mc.getRenderViewEntity();
         double doubleValue = entity.lastTickPosX + (entity.posX - entity.lastTickPosX) * floatValue;
         double doubleValue2 = entity.lastTickPosY + (entity.posY - entity.lastTickPosY) * floatValue;
         double doubleValue3 = entity.lastTickPosZ + (entity.posZ - entity.lastTickPosZ) * floatValue;
         frustum.setPosition(doubleValue, doubleValue2, doubleValue3);
         GlStateManager.shadeModel(7425);
         GlStateManager.enableDepth();
         GlStateManager.depthFunc(515);
         GlStateManager.depthMask(true);
         GlStateManager.colorMask(true, true, true, true);
         GlStateManager.disableCull();
         mc.mcProfiler.endStartSection("shadow prepareterrain");
         mc.getTextureManager().f(TextureMap.locationBlocksTexture);
         mc.mcProfiler.endStartSection("shadow setupterrain");
         int value2 = 0;
         value2 = entityRenderer.frameCount++;
         renderGlobal.setupTerrain(entity, floatValue, frustum, value2, mc.thePlayer.isSpectator());
         mc.mcProfiler.endStartSection("shadow updatechunks");
         mc.mcProfiler.endStartSection("shadow terrain");
         GlStateManager.matrixMode(5888);
         GlStateManager.pushMatrix();
         GlStateManager.Rz();
         renderGlobal.renderBlockLayer(EnumWorldBlockLayer.SOLID, floatValue, 2, entity);
         Shaders.checkGLError("shadow terrain solid");
         GlStateManager.LH();
         renderGlobal.renderBlockLayer(EnumWorldBlockLayer.CUTOUT_MIPPED, floatValue, 2, entity);
         Shaders.checkGLError("shadow terrain cutoutmipped");
         mc.getTextureManager().getTexture(TextureMap.locationBlocksTexture).setBlurMipmap(false, false);
         renderGlobal.renderBlockLayer(EnumWorldBlockLayer.CUTOUT, floatValue, 2, entity);
         Shaders.checkGLError("shadow terrain cutout");
         mc.getTextureManager().getTexture(TextureMap.locationBlocksTexture).restoreLastBlurMipmap();
         GlStateManager.shadeModel(7424);
         GlStateManager.alphaFunc(516, 0.1F);
         GlStateManager.matrixMode(5888);
         GlStateManager.popMatrix();
         GlStateManager.pushMatrix();
         mc.mcProfiler.endStartSection("shadow entities");
         renderGlobal.renderEntities(entity, frustum, floatValue);
         Shaders.checkGLError("shadow entities");
         GlStateManager.matrixMode(5888);
         GlStateManager.popMatrix();
         GlStateManager.depthMask(true);
         GlStateManager.RG();
         GlStateManager.enableCull();
         GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
         GlStateManager.alphaFunc(516, 0.1F);
         if (Shaders.usedShadowDepthBuffers >= 2) {
            GlStateManager.setActiveTexture(33989);
            Shaders.checkGLError("pre copy shadow depth");
            GL11.glCopyTexSubImage2D(3553, 0, 0, 0, 0, 0, Shaders.shadowMapWidth, Shaders.shadowMapHeight);
            Shaders.checkGLError("copy shadow depth");
            GlStateManager.setActiveTexture(33984);
         }

         GlStateManager.RG();
         GlStateManager.depthMask(true);
         mc.getTextureManager().f(TextureMap.locationBlocksTexture);
         GlStateManager.shadeModel(7425);
         Shaders.checkGLError("shadow pre-translucent");
         GL20.glDrawBuffers(Shaders.bok);
         Shaders.checkGLError("shadow drawbuffers pre-translucent");
         Shaders.checkFramebufferStatus("shadow pre-translucent");
         if (Shaders.isRenderShadowTranslucent()) {
            mc.mcProfiler.endStartSection("shadow translucent");
            renderGlobal.renderBlockLayer(EnumWorldBlockLayer.TRANSLUCENT, floatValue, 2, entity);
            Shaders.checkGLError("shadow translucent");
         }

         GlStateManager.shadeModel(7424);
         GlStateManager.depthMask(true);
         GlStateManager.enableCull();
         GlStateManager.RG();
         GL11.glFlush();
         Shaders.checkGLError("shadow flush");
         Shaders.bhm = false;
         mc.gameSettings.thirdPersonView = Shaders.preShadowPassThirdPersonView;
         mc.mcProfiler.endStartSection("shadow postprocess");
         if (Shaders.bhc) {
            if (Shaders.usedShadowDepthBuffers >= 1) {
               if (Shaders.shadowMipmapEnabled[0]) {
                  GlStateManager.setActiveTexture(33988);
                  GlStateManager.bindTexture(Shaders.boi.get(0));
                  GL30.glGenerateMipmap(3553);
                  GL11.glTexParameteri(3553, 10241, Shaders.shadowFilterNearest[0] ? 9984 : 9987);
               }

               if (Shaders.usedShadowDepthBuffers >= 2 && Shaders.shadowMipmapEnabled[1]) {
                  GlStateManager.setActiveTexture(33989);
                  GlStateManager.bindTexture(Shaders.boi.get(1));
                  GL30.glGenerateMipmap(3553);
                  GL11.glTexParameteri(3553, 10241, Shaders.shadowFilterNearest[1] ? 9984 : 9987);
               }

               GlStateManager.setActiveTexture(33984);
            }

            if (Shaders.usedShadowColorBuffers >= 1) {
               if (Shaders.shadowColorMipmapEnabled[0]) {
                  GlStateManager.setActiveTexture(33997);
                  GlStateManager.bindTexture(Shaders.boh.get(0));
                  GL30.glGenerateMipmap(3553);
                  GL11.glTexParameteri(3553, 10241, Shaders.shadowColorFilterNearest[0] ? 9984 : 9987);
               }

               if (Shaders.usedShadowColorBuffers >= 2 && Shaders.shadowColorMipmapEnabled[1]) {
                  GlStateManager.setActiveTexture(33998);
                  GlStateManager.bindTexture(Shaders.boh.get(1));
                  GL30.glGenerateMipmap(3553);
                  GL11.glTexParameteri(3553, 10241, Shaders.shadowColorFilterNearest[1] ? 9984 : 9987);
               }

               GlStateManager.setActiveTexture(33984);
            }
         }

         Shaders.checkGLError("shadow postprocess");
         EXTFramebufferObject.glBindFramebufferEXT(36160, Shaders.dfb);
         GL11.glViewport(0, 0, Shaders.bhg, Shaders.bhh);
         Shaders.activeDrawBuffers = null;
         mc.getTextureManager().f(TextureMap.locationBlocksTexture);
         Shaders.useProgram(Shaders.bln);
         GL11.glMatrixMode(5888);
         GL11.glPopMatrix();
         GL11.glMatrixMode(5889);
         GL11.glPopMatrix();
         GL11.glMatrixMode(5888);
         Shaders.checkGLError("shadow end");
      }
   }

   public static void preRenderChunkLayer(EnumWorldBlockLayer enumWorldBlockLayer) {
      if (Shaders.isRenderBackFace(enumWorldBlockLayer)) {
         GlStateManager.disableCull();
      }

      if (OpenGlHelper.useVbo()) {
         GL11.glEnableClientState(32885);
         GL20.glEnableVertexAttribArray(Shaders.bir);
         GL20.glEnableVertexAttribArray(Shaders.bis);
         GL20.glEnableVertexAttribArray(Shaders.biq);
      }
   }

   public static void postRenderChunkLayer(EnumWorldBlockLayer enumWorldBlockLayer) {
      if (OpenGlHelper.useVbo()) {
         GL11.glDisableClientState(32885);
         GL20.glDisableVertexAttribArray(Shaders.bir);
         GL20.glDisableVertexAttribArray(Shaders.bis);
         GL20.glDisableVertexAttribArray(Shaders.biq);
      }

      if (Shaders.isRenderBackFace(enumWorldBlockLayer)) {
         GlStateManager.enableCull();
      }
   }

   public static void setupArrayPointersVbo() {
      byte byteValue = 14;
      GL11.glVertexPointer(3, 5126, 56, 0L);
      GL11.glColorPointer(4, 5121, 56, 12L);
      GL11.glTexCoordPointer(2, 5126, 56, 16L);
      OpenGlHelper.setClientActiveTexture(OpenGlHelper.alC);
      GL11.glTexCoordPointer(2, 5122, 56, 24L);
      OpenGlHelper.setClientActiveTexture(OpenGlHelper.alB);
      GL11.glNormalPointer(5120, 56, 28L);
      GL20.glVertexAttribPointer(Shaders.bir, 2, 5126, false, 56, 32L);
      GL20.glVertexAttribPointer(Shaders.bis, 4, 5122, false, 56, 40L);
      GL20.glVertexAttribPointer(Shaders.biq, 3, 5122, false, 56, 48L);
   }

   public static void beaconBeamBegin() {
      Shaders.useProgram(Shaders.blt);
   }

   public static void beaconBeamStartQuad1() {
   }

   public static void beaconBeamStartQuad2() {
   }

   public static void beaconBeamDraw1() {
   }

   public static void beaconBeamDraw2() {
      GlStateManager.RG();
   }

   public static void renderEnchantedGlintBegin() {
      Shaders.useProgram(Shaders.blx);
   }

   public static void renderEnchantedGlintEnd() {
      if (Shaders.bhi) {
         if (Shaders.isRenderingFirstPersonHand() && Shaders.isRenderBothHands()) {
            Shaders.useProgram(Shaders.blz);
         } else {
            Shaders.useProgram(Shaders.blv);
         }
      } else {
         Shaders.useProgram(Shaders.bld);
      }
   }

   public static boolean renderEndPortal(TileEntityEndPortal tileEntityEndPortal, double doubleValue, double doubleValue2, double doubleValue3, float floatValue, int value, float floatValue2) {
      if (!Shaders.bhm && Shaders.activeProgram.getId() == 0) {
         return false;
      }

      GlStateManager.disableLighting();
      OptiFineConfig.getTextureManager().f(box);
      Tessellator tessellator = Tessellator.getInstance();
      WorldRenderer worldRenderer = tessellator.getWorldRenderer();
      worldRenderer.begin(7, DefaultVertexFormats.aqx);
      float floatValue3 = 0.5F;
      float floatValue4 = floatValue3 * 0.15F;
      float floatValue5 = floatValue3 * 0.3F;
      float floatValue6 = floatValue3 * 0.4F;
      float floatValue7 = 0.0F;
      float floatValue8 = 0.2F;
      float floatValue9 = (float)(System.currentTimeMillis() % 100000L) / 100000.0F;
      short shortValue = 240;
      worldRenderer.pos(doubleValue, doubleValue2 + floatValue2, doubleValue3 + 1.0).color(floatValue4, floatValue5, floatValue6, 1.0F).tex(floatValue7 + floatValue9, floatValue7 + floatValue9).lightmap(shortValue, shortValue).endVertex();
      worldRenderer.pos(doubleValue + 1.0, doubleValue2 + floatValue2, doubleValue3 + 1.0).color(floatValue4, floatValue5, floatValue6, 1.0F).tex(floatValue7 + floatValue9, floatValue8 + floatValue9).lightmap(shortValue, shortValue).endVertex();
      worldRenderer.pos(doubleValue + 1.0, doubleValue2 + floatValue2, doubleValue3).color(floatValue4, floatValue5, floatValue6, 1.0F).tex(floatValue8 + floatValue9, floatValue8 + floatValue9).lightmap(shortValue, shortValue).endVertex();
      worldRenderer.pos(doubleValue, doubleValue2 + floatValue2, doubleValue3).color(floatValue4, floatValue5, floatValue6, 1.0F).tex(floatValue8 + floatValue9, floatValue7 + floatValue9).lightmap(shortValue, shortValue).endVertex();
      tessellator.draw();
      GlStateManager.enableLighting();
      return true;
   }
}
