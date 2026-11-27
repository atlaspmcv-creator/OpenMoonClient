import java.nio.ByteBuffer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.texture.TextureUtil;
import org.lwjgl.opengl.GL11;

public class MoonFramebuffer {
   public int framebufferTextureWidth;
   public int framebufferTextureHeight;
   public int framebufferWidth;
   public int framebufferHeight;
   public boolean useDepth;
   public int framebufferObject;
   public int framebufferTexture;
   public int depthBuffer;
   public int framebufferFilter;
   public int framebufferTextureFormat = 32859;
   public boolean useDepthTexture;

   public MoonFramebuffer(int value, int value2, boolean flag, int value3) {
      this(value, value2, flag, value3, false);
   }

   public MoonFramebuffer(int value, int value2, boolean flag, int value3, boolean flag2) {
      this.framebufferTextureFormat = value3;
      this.useDepthTexture = flag2;
      this.useDepth = flag;
      this.framebufferObject = -1;
      this.framebufferTexture = -1;
      this.depthBuffer = -1;
      this.createFramebuffer(value, value2);
   }

   public MoonFramebuffer(int value, int value2, boolean flag) {
      this.useDepth = flag;
      this.framebufferObject = -1;
      this.framebufferTexture = -1;
      this.depthBuffer = -1;
      this.createFramebuffer(value, value2);
   }

   public void createFramebuffer(int value, int value2) {
      if (!OpenGlHelper.isFramebufferEnabled()) {
         this.framebufferWidth = value;
         this.framebufferHeight = value2;
      } else {
         GlStateManager.enableDepth();
         if (this.framebufferObject >= 0) {
            this.deleteFramebuffers();
         }

         this.allocateFramebuffer(value, value2);
         this.checkFramebufferComplete();
         OpenGlHelper.glBindFramebuffer(OpenGlHelper.aln, 0);
      }
   }

   public void deleteFramebuffers() {
      if (OpenGlHelper.isFramebufferEnabled()) {
         GlStateManager.bindTexture(0);
         this.unbindFramebuffer();
         if (this.depthBuffer > -1) {
            if (this.useDepthTexture) {
               TextureUtil.deleteTexture(this.depthBuffer);
            } else {
               OpenGlHelper.glDeleteRenderbuffers(this.depthBuffer);
            }

            this.depthBuffer = -1;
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

   public void allocateFramebuffer(int value, int value2) {
      this.framebufferWidth = value;
      this.framebufferHeight = value2;
      this.framebufferTextureWidth = value;
      this.framebufferTextureHeight = value2;
      if (!OpenGlHelper.isFramebufferEnabled()) {
         this.clear();
      } else {
         this.framebufferObject = OpenGlHelper.glGenFramebuffers();
         this.framebufferTexture = TextureUtil.glGenTextures();
         if (this.useDepth) {
            this.depthBuffer = this.useDepthTexture ? TextureUtil.glGenTextures() : OpenGlHelper.glGenRenderbuffers();
         }

         this.setFramebufferFilter(9728);
         GlStateManager.bindTexture(this.framebufferTexture);
         GL11.glTexImage2D(3553, 0, this.framebufferTextureFormat, this.framebufferTextureWidth, this.framebufferTextureHeight, 0, 6408, 5121, (ByteBuffer)null);
         OpenGlHelper.glBindFramebuffer(OpenGlHelper.aln, this.framebufferObject);
         GlStateManager.bindTexture(this.framebufferTexture);
         RenderBackendFactory.getBackend().attachFramebufferTexture(36064, this.framebufferTexture);
         if (this.useDepth && this.useDepthTexture) {
            GlStateManager.bindTexture(this.depthBuffer);
            GL11.glTexParameteri(3553, 10241, 9728);
            GL11.glTexParameteri(3553, 10240, 9728);
            GL11.glTexParameteri(3553, 10242, 33071);
            GL11.glTexParameteri(3553, 10243, 33071);
            GL11.glTexImage2D(3553, 0, 33190, this.framebufferTextureWidth, this.framebufferTextureHeight, 0, 6402, 5126, (ByteBuffer)null);
            RenderBackendFactory.getBackend().attachFramebufferTexture(OpenGlHelper.alq, this.depthBuffer);
            GlStateManager.bindTexture(this.framebufferTexture);
         } else if (this.useDepth) {
            OpenGlHelper.glBindRenderbuffer(OpenGlHelper.alo, this.depthBuffer);
            OpenGlHelper.glRenderbufferStorage(OpenGlHelper.alo, 33190, this.framebufferTextureWidth, this.framebufferTextureHeight);
            OpenGlHelper.glFramebufferRenderbuffer(OpenGlHelper.aln, OpenGlHelper.alq, OpenGlHelper.alo, this.depthBuffer);
         }

         this.clear();
         GlStateManager.bindTexture(0);
         this.checkFramebufferComplete();
      }
   }

   public void setFramebufferFilter(int value) {
      if (OpenGlHelper.isFramebufferEnabled()) {
         this.framebufferFilter = value;
         GlStateManager.bindTexture(this.framebufferTexture);
         GL11.glTexParameterf(3553, 10241, value);
         GL11.glTexParameterf(3553, 10240, value);
         GL11.glTexParameterf(3553, 10242, 10496.0F);
         GL11.glTexParameterf(3553, 10243, 10496.0F);
         GlStateManager.bindTexture(0);
      }
   }

   public void setFramebufferWrap(int value) {
      if (OpenGlHelper.isFramebufferEnabled()) {
         GlStateManager.bindTexture(this.framebufferTexture);
         GL11.glTexParameterf(3553, 10242, value);
         GL11.glTexParameterf(3553, 10243, value);
         GlStateManager.bindTexture(0);
      }
   }

   public void checkFramebufferComplete() {
      int value = OpenGlHelper.glCheckFramebufferStatus(OpenGlHelper.aln);

      try {
         if (value != OpenGlHelper.alr) {
            if (value == OpenGlHelper.als) {
               throw new RuntimeException("GL_FRAMEBUFFER_INCOMPLETE_ATTACHMENT");
            }

            if (value == OpenGlHelper.alt) {
               throw new RuntimeException("GL_FRAMEBUFFER_INCOMPLETE_MISSING_ATTACHMENT");
            }

            if (value == OpenGlHelper.alu) {
               throw new RuntimeException("GL_FRAMEBUFFER_INCOMPLETE_DRAW_BUFFER");
            }

            if (value == OpenGlHelper.alv) {
               throw new RuntimeException("GL_FRAMEBUFFER_INCOMPLETE_READ_BUFFER");
            }

            throw new RuntimeException("glCheckFramebufferStatus returned unknown status:" + value);
         }
      } catch (Exception exception) {
         exception.printStackTrace();
      }
   }

   public void bindFramebufferTexture() {
      if (OpenGlHelper.isFramebufferEnabled()) {
         GlStateManager.bindTexture(this.framebufferTexture);
      }
   }

   public void bindFramebuffer(boolean flag) {
      if (OpenGlHelper.isFramebufferEnabled()) {
         OpenGlHelper.glBindFramebuffer(OpenGlHelper.aln, this.framebufferObject);
         if (flag) {
            GlStateManager.viewport(0, 0, this.framebufferWidth, this.framebufferHeight);
         }
      }
   }

   public void unbindFramebuffer() {
      if (OpenGlHelper.isFramebufferEnabled()) {
         OpenGlHelper.glBindFramebuffer(OpenGlHelper.aln, 0);
      }
   }

   public void clear() {
      GlStateManager.clearColor(0.0F, 0.0F, 0.0F, 0.0F);
      short shortValue = 16384;
      if (this.useDepth) {
         GlStateManager.clearDepth(1.0);
         shortValue |= 256;
      }

      GlStateManager.clear(shortValue);
   }

   public boolean resize(int value, int value2) {
      if (value <= 1 || value2 <= 1) {
         return false;
      }

      if (value == this.framebufferWidth && value2 == this.framebufferHeight) {
         return false;
      }

      this.deleteFramebuffers();
      this.allocateFramebuffer(value, value2);
      FramebufferAllocationStats.recordAllocation(value, value2, this.useDepth);
      return true;
   }
}
