import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.shader.Framebuffer;
import org.lwjgl.opengl.GL11;

public class ClickGuiLayer {
   private static final ProfilerSection RA = Profiler.gpuSection("ClickGUI layer redraw");
   private static final ProfilerSection RB = Profiler.gpuSection("ClickGUI layer composite");
   private static final ProfilerCounter RC = Profiler.counter("ClickGUI layer redraws");
   private static volatile boolean wj;
   private final Framebuffer RD = new Framebuffer(1, 1, true);
   private long nextRenderTime;
   private boolean dirty = true;

   public static boolean isRendering() {
      return wj;
   }

   public void invalidate() {
      this.dirty = true;
   }

   public void render(Runnable runnable) {
      Minecraft mc = Minecraft.getMinecraft();
      if (OpenGlHelper.isFramebufferEnabled() && !GlStateManager.Si()) {
         if (this.RD.aH(mc.displayWidth, mc.displayHeight)) {
            this.RD.setFramebufferColor(0.0F, 0.0F, 0.0F, 0.0F);
            this.RD.setFramebufferFilter(9728);
            this.dirty = true;
         }

         if (this.RD.framebufferWidth == mc.displayWidth && this.RD.framebufferHeight == mc.displayHeight) {
            long longValue = System.nanoTime();
            long longValue2 = RefreshRate.getFrameTimeNanos();
            if (this.dirty || longValue >= this.nextRenderTime) {
               if (longValue - this.nextRenderTime > longValue2) {
                  this.nextRenderTime = longValue;
               }

               this.nextRenderTime += longValue2;
               this.dirty = false;
               this.renderToFramebuffer(mc, runnable);
            }

            this.composite();
         } else {
            runnable.run();
         }
      } else {
         runnable.run();
      }
   }

   private void renderToFramebuffer(Minecraft mc, Runnable runnable) {
      try (RenderProfiler$Scope renderProfiler$Scope = RA.scope()) {
         RC.increment();
         Framebuffer framebuffer = mc.getFramebuffer();
         boolean flag = GlStateManager.RI();
         mc.c(this.RD);
         this.RD.bindFramebuffer(true);
         GL11.glColorMask(true, true, true, true);
         GlStateManager.colorMask(true, true, true, true);
         GL11.glDepthMask(true);
         GlStateManager.depthMask(true);
         GL11.glClearColor(0.0F, 0.0F, 0.0F, 0.0F);
         GL11.glClearDepth(1.0);
         GL11.glClearStencil(0);
         GL11.glClear(17664);
         GlStateManager.clearColor(0.0F, 0.0F, 0.0F, 0.0F);
         GlStateManager.clearDepth(1.0);
         GlStateManager.bq(true);
         wj = true;

         try {
            GlStateManager.RH();
            GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
            runnable.run();
         } finally {
            wj = false;
            GlStateManager.bq(flag);
            mc.c(framebuffer);
            framebuffer.bindFramebuffer(true);
         }
      }
   }

   private void composite() {
      try (RenderProfiler$Scope renderProfiler$Scope = RB.scope()) {
         GlStateManager.disableDepth();
         GlStateManager.Rz();
         GlStateManager.disableLighting();
         GlStateManager.enableTexture2D();
         GlStateManager.RH();
         GlStateManager.tryBlendFuncSeparate(1, 771, 1, 771);
         FramebufferBlit.blitToScreen(this.RD.framebufferTexture, 1.0F, 1.0F, 1.0F, 1.0F);
         GlStateManager.bindTexture(0);
         GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
         GlStateManager.LH();
         GlStateManager.enableDepth();
      }
   }
}
