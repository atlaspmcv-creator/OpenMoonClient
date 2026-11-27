import com.moon.events.priority.Priority;
import com.moon.events.subscription.Subscribe;
import lombok.Generated;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import org.lwjgl.opengl.g;

public class EspRenderer {
   private static final Minecraft minecraft = Minecraft.getMinecraft();
   private final FrameLimiter frameLimiter = new FrameLimiter();
   private volatile boolean qz = true;
   private volatile int xd = 60;
   private long lastFramerateRefresh;
   private final EspGlowEntityPass glowEntityPass;
   private final EspGlowRenderer glowRenderer;
   private final EspOutlineRenderer outlineRenderer;
   private final Esp2DRenderer twoDRenderer;
   private final EspBoxRenderer boxRenderer;
   private final MoonFramebuffer framebuffer = new MoonFramebuffer(1, 1, false);
   private final ESP esp;
   private final StorageEsp storageEsp;

   public EspRenderer(ESP eSP, StorageEsp storageEsp2) {
      this.esp = eSP;
      this.storageEsp = storageEsp2;
      this.glowEntityPass = new EspGlowEntityPass(eSP, storageEsp2, eSP::isTarget);
      this.glowRenderer = new EspGlowRenderer(eSP, this.glowEntityPass);
      this.outlineRenderer = new EspOutlineRenderer(eSP, this.glowEntityPass);
      this.twoDRenderer = new Esp2DRenderer(eSP, storageEsp2);
      this.boxRenderer = new EspBoxRenderer(eSP, storageEsp2);
      Thread thread = new Thread(() -> {
         while (true) {
            if (!this.esp.isEnabled() && !this.storageEsp.isEnabled()) {
               try {
                  Thread.sleep(100L);
               } catch (InterruptedException interruptedException) {
                  return;
               }

               this.qz = true;
            } else {
               this.frameLimiter.C(this.getTargetFramerate());
               this.qz = true;
            }
         }
      }, "Moon Entity Ticking");
      thread.setDaemon(true);
      thread.start();
   }

   @Subscribe
   public void onWorldRender(WorldRenderEvent worldRenderEvent) {
      if (worldRenderEvent.getPhase() == WorldRenderEvent.a.POST
         && this.glowEntityPass.isVisible()
         && (this.qz || minecraft.gameSettings.enableVsync || minecraft.gameSettings.limitFramerate < 260)
         && (this.isOutlineEnabled() || this.isGlowEnabled())) {
         this.glowEntityPass.clearRenderTasks();
      }
   }

   @Subscribe(priority = Priority.HIGHEST)
   public void onPostBlurRender(PostBlurRenderEvent postBlurRenderEvent) {
      this.refreshTargetFramerate();
      GlStateManager.disableDepth();
      if (this.qz || minecraft.gameSettings.enableVsync || minecraft.gameSettings.limitFramerate < 260) {
         if (this.glowRenderer.isVisible() && this.isGlowEnabled()) {
            this.glowRenderer.buildRenderTasks();
         }

         if (this.outlineRenderer.isVisible() && this.isOutlineEnabled()) {
            this.outlineRenderer.buildRenderTasks();
         }

         if (this.boxRenderer.isVisible() && this.isBoxEnabled()) {
            this.boxRenderer.buildRenderTasks();
         }

         if (this.twoDRenderer.isVisible() && this.isTwoDEnabled()) {
            this.twoDRenderer.buildRenderTasks();
         }
      }

      minecraft.getFramebuffer().bindFramebuffer(false);
      GlStateManager.disableLighting();
      GlStateManager.RH();
      GlStateManager.disableDepth();
      if (this.glowRenderer.isVisible() && this.isGlowEnabled()) {
         this.glowRenderer.render();
      }

      if (this.outlineRenderer.isVisible() && this.isOutlineEnabled()) {
         this.outlineRenderer.render();
      }

      if (this.boxRenderer.isVisible() && this.isBoxEnabled()) {
         this.boxRenderer.render();
      }

      if (this.twoDRenderer.isVisible() && this.isTwoDEnabled()) {
         this.twoDRenderer.render();
      }

      this.qz = false;
      GlStateManager.enableDepth();
   }

   private boolean isGlowEnabled() {
      return this.esp.isEnabled() && this.esp.getGlow().getValue() || this.storageEsp.isEnabled() && this.storageEsp.getGlow().getValue();
   }

   private boolean isOutlineEnabled() {
      return this.esp.isEnabled() && this.esp.getOutline().getValue() || this.storageEsp.isEnabled() && this.storageEsp.getOutline().getValue();
   }

   private boolean isTwoDEnabled() {
      return this.esp.isEnabled() && this.esp.getTwoD().getValue() || this.storageEsp.isEnabled() && this.storageEsp.getTwoD().getValue();
   }

   private boolean isBoxEnabled() {
      return this.esp.isEnabled() && this.esp.getBox().getValue() || this.storageEsp.isEnabled() && this.storageEsp.getBox().getValue();
   }

   public int getTargetFramerate() {
      return Math.max(Minecraft.IC() / 5, this.xd);
   }

   private void refreshTargetFramerate() {
      long longValue = System.currentTimeMillis();
      if (longValue - this.lastFramerateRefresh > 5000L) {
         this.lastFramerateRefresh = longValue;
         this.xd = g.awX().aTa();
      }
   }

   @Generated
   public MoonFramebuffer getFramebuffer() {
      return this.framebuffer;
   }
}
