package net.minecraft.client.shader;

import java.nio.ByteBuffer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.texture.TextureUtil;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import org.lwjgl.opengl.GL11;

public class Framebuffer {
   public int framebufferTextureWidth;
   public int framebufferTextureHeight;
   public int framebufferWidth;
   public int framebufferHeight;
   public boolean useDepth;
   public int framebufferObject;
   public int framebufferTexture;
   public int depthBufferTexture;
   public float[] framebufferColor;
   public int framebufferFilter;

   public Framebuffer(int var1, int var2, boolean var3) {
      this.useDepth = var3;
      this.framebufferObject = -1;
      this.framebufferTexture = -1;
      this.depthBufferTexture = -1;
      this.framebufferColor = new float[4];
      this.framebufferColor[0] = 1.0F;
      this.framebufferColor[1] = 1.0F;
      this.framebufferColor[2] = 1.0F;
      this.framebufferColor[3] = 0.0F;
      this.createBindFramebuffer(var1, var2);
   }

   public void createBindFramebuffer(int var1, int var2) {
      if (!OpenGlHelper.isFramebufferEnabled()) {
         this.framebufferWidth = var1;
         this.framebufferHeight = var2;
      } else {
         GlStateManager.enableDepth();
         if (this.framebufferObject >= 0) {
            this.deleteFramebuffer();
         }

         this.aF(var1, var2);
         this.checkFramebufferComplete();
         OpenGlHelper.glBindFramebuffer(OpenGlHelper.aln, 0);
      }
   }

   public void deleteFramebuffer() {
      if (OpenGlHelper.isFramebufferEnabled()) {
         this.unbindFramebufferTexture();
         this.unbindFramebuffer();
         if (this.depthBufferTexture > -1) {
            TextureUtil.deleteTexture(this.depthBufferTexture);
            this.depthBufferTexture = -1;
         }

         if (this.framebufferTexture > -1) {
            TextureUtil.deleteTexture(this.framebufferTexture);
            this.framebufferTexture = -1;
         }

         if (this.framebufferObject > -1) {
            OpenGlHelper.glBindFramebuffer(OpenGlHelper.aln, 0);
            OpenGlHelper.glDeleteFramebuffers(this.framebufferObject);
            this.framebufferObject = -1;
         }
      }
   }

   public void aF(int var1, int var2) {
      if (!OpenGlHelper.isFramebufferEnabled()) {
         this.framebufferWidth = var1;
         this.framebufferHeight = var2;
      } else {
         this.framebufferWidth = var1;
         this.framebufferHeight = var2;
         this.framebufferTextureWidth = var1;
         this.framebufferTextureHeight = var2;
         this.framebufferObject = OpenGlHelper.glGenFramebuffers();
         this.framebufferTexture = TextureUtil.glGenTextures();
         if (this.useDepth) {
            this.depthBufferTexture = TextureUtil.glGenTextures();
            GlStateManager.bindTexture(this.depthBufferTexture);
            GlStateManager.glTexParameteri(3553, 10240, 9728);
            GlStateManager.glTexParameteri(3553, 10241, 9728);
            GlStateManager.glTexParameteri(3553, 34892, 0);
            GlStateManager.glTexParameteri(3553, 10242, 33071);
            GlStateManager.glTexParameteri(3553, 10243, 33071);
            GlStateManager.glTexImage2D(3553, 0, 34041, this.framebufferTextureWidth, this.framebufferTextureHeight, 0, 6402, 5126, null);
         }

         this.setFramebufferFilter(9728);
         GlStateManager.bindTexture(this.framebufferTexture);
         GlStateManager.glTexParameteri(3553, 10242, 33071);
         GlStateManager.glTexParameteri(3553, 10243, 33071);
         GL11.glTexImage2D(3553, 0, 32856, this.framebufferTextureWidth, this.framebufferTextureHeight, 0, 6408, 5121, (ByteBuffer)null);
         OpenGlHelper.glBindFramebuffer(OpenGlHelper.aln, this.framebufferObject);
         OpenGlHelper.glFramebufferTexture2D(OpenGlHelper.aln, OpenGlHelper.alp, 3553, this.framebufferTexture, 0);
         if (this.useDepth) {
            OpenGlHelper.glFramebufferTexture2D(36160, 33306, 3553, this.depthBufferTexture, 0);
         }

         this.unbindFramebufferTexture();
      }
   }

   public void setFramebufferFilter(int var1) {
      if (OpenGlHelper.isFramebufferEnabled()) {
         this.framebufferFilter = var1;
         GlStateManager.bindTexture(this.framebufferTexture);
         GL11.glTexParameterf(3553, 10241, var1);
         GL11.glTexParameterf(3553, 10240, var1);
         GlStateManager.bindTexture(0);
      }
   }

   public void ej(int var1) {
      if (OpenGlHelper.isFramebufferEnabled()) {
         GlStateManager.bindTexture(this.framebufferTexture);
         GL11.glTexParameterf(3553, 10242, var1);
         GL11.glTexParameterf(3553, 10243, var1);
         GlStateManager.bindTexture(0);
      }
   }

   public void checkFramebufferComplete() {
      int var1 = OpenGlHelper.glCheckFramebufferStatus(OpenGlHelper.aln);

      try {
         if (var1 != OpenGlHelper.alr) {
            if (var1 == OpenGlHelper.als) {
               throw new RuntimeException("GL_FRAMEBUFFER_INCOMPLETE_ATTACHMENT");
            }

            if (var1 == OpenGlHelper.alt) {
               throw new RuntimeException("GL_FRAMEBUFFER_INCOMPLETE_MISSING_ATTACHMENT");
            }

            if (var1 == OpenGlHelper.alu) {
               throw new RuntimeException("GL_FRAMEBUFFER_INCOMPLETE_DRAW_BUFFER");
            }

            if (var1 == OpenGlHelper.alv) {
               throw new RuntimeException("GL_FRAMEBUFFER_INCOMPLETE_READ_BUFFER");
            }

            throw new RuntimeException("glCheckFramebufferStatus returned unknown status:" + var1);
         }
      } catch (Exception var3) {
      }
   }

   public void bindFramebufferTexture() {
      if (OpenGlHelper.isFramebufferEnabled()) {
         GlStateManager.bindTexture(this.framebufferTexture);
      }
   }

   public void unbindFramebufferTexture() {
      if (OpenGlHelper.isFramebufferEnabled()) {
         GlStateManager.bindTexture(0);
      }
   }

   public void bindFramebuffer(boolean var1) {
      if (OpenGlHelper.isFramebufferEnabled()) {
         OpenGlHelper.glBindFramebuffer(OpenGlHelper.aln, this.framebufferObject);
         if (var1) {
            GlStateManager.viewport(0, 0, this.framebufferWidth, this.framebufferHeight);
         }
      }
   }

   public void unbindFramebuffer() {
      if (OpenGlHelper.isFramebufferEnabled()) {
         OpenGlHelper.glBindFramebuffer(OpenGlHelper.aln, 0);
      }
   }

   public void setFramebufferColor(float var1, float var2, float var3, float var4) {
      this.framebufferColor[0] = var1;
      this.framebufferColor[1] = var2;
      this.framebufferColor[2] = var3;
      this.framebufferColor[3] = var4;
   }

   public void framebufferRender(int var1, int var2) {
      this.framebufferRenderExt(var1, var2, true);
   }

   public void framebufferRenderExt(int var1, int var2, boolean var3) {
      if (OpenGlHelper.isFramebufferEnabled()) {
         GlStateManager.colorMask(true, true, true, false);
         GlStateManager.disableDepth();
         GlStateManager.depthMask(false);
         GlStateManager.matrixMode(5889);
         GlStateManager.loadIdentity();
         GlStateManager.ortho(0.0, var1, var2, 0.0, 1000.0, 3000.0);
         GlStateManager.matrixMode(5888);
         GlStateManager.loadIdentity();
         GlStateManager.translate(0.0F, 0.0F, -2000.0F);
         GlStateManager.viewport(0, 0, var1, var2);
         GlStateManager.enableTexture2D();
         GlStateManager.disableLighting();
         GlStateManager.Rz();
         if (var3) {
            GlStateManager.RG();
            GlStateManager.enableColorMaterial();
         }

         GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
         this.bindFramebufferTexture();
         float var4 = var1;
         float var5 = var2;
         float var6 = (float)this.framebufferWidth / this.framebufferTextureWidth;
         float var7 = (float)this.framebufferHeight / this.framebufferTextureHeight;
         Tessellator var8 = Tessellator.getInstance();
         WorldRenderer var9 = var8.getWorldRenderer();
         var9.begin(7, DefaultVertexFormats.aqH);
         var9.pos(0.0, var5, 0.0).tex(0.0, 0.0).color(255, 255, 255, 255).endVertex();
         var9.pos(var4, var5, 0.0).tex(var6, 0.0).color(255, 255, 255, 255).endVertex();
         var9.pos(var4, 0.0, 0.0).tex(var6, var7).color(255, 255, 255, 255).endVertex();
         var9.pos(0.0, 0.0, 0.0).tex(0.0, var7).color(255, 255, 255, 255).endVertex();
         var8.draw();
         GlStateManager.depthMask(true);
         GlStateManager.colorMask(true, true, true, true);
         this.unbindFramebufferTexture();
      }
   }

   public void framebufferClear() {
      this.bindFramebuffer(true);
      GlStateManager.clearColor(this.framebufferColor[0], this.framebufferColor[1], this.framebufferColor[2], this.framebufferColor[3]);
      short var1 = 16384;
      if (this.useDepth) {
         GlStateManager.clearDepth(1.0);
         var1 |= 256;
      }

      GlStateManager.clear(var1);
      this.unbindFramebuffer();
   }

   public void Zi() {
      GlStateManager.clearColor(this.framebufferColor[0], this.framebufferColor[1], this.framebufferColor[2], this.framebufferColor[3]);
      short var1 = 16384;
      if (this.useDepth) {
         GlStateManager.clearDepth(1.0);
         var1 |= 256;
      }

      GlStateManager.clear(var1);
   }

   public boolean aH(int var1, int var2) {
      if (var1 <= 1 || var2 <= 1) {
         return false;
      }

      if (var1 == this.framebufferWidth && var2 == this.framebufferHeight) {
         return false;
      }

      this.deleteFramebuffer();
      this.aF(var1, var2);
      pj.a(var1, var2, this.useDepth);
      return true;
   }
}
