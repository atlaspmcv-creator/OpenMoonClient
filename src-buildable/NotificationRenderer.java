import com.moon.events.subscription.Subscribe;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.renderer.GlStateManager;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.g;

public class NotificationRenderer {
   private static final ProfilerSection AK = Profiler.section("Notification upload");
   private static final ProfilerSection AL = Profiler.gpuSection("Notifications");
   public static final MsdfFont AM = (MsdfFont)MoonClient.getInstance().getMsdfFonts().getFont(FontType.INTER_MEDIUM);
   public static final MsdfFont AN = (MsdfFont)MoonClient.getInstance().getMsdfFonts().getFont(FontType.INTER_SEMI_BOLD);
   public static final MsdfFont AO = (MsdfFont)MoonClient.getInstance().getMsdfFonts().getFont(FontType.MATERIAL_ICONS);
   private final NotificationManager AP = MoonClient.getInstance().getNotifications();
   private final EffectsManager AQ = MoonClient.getInstance().getEffectsManager();
   private final FrameLimiter AR = new FrameLimiter();
   private boolean dirty = true;
   private NotificationRenderer.Entry AS;
   private final List<NotificationRenderer.Entry> AT = new ArrayList<>();
   private long AU;
   private long lastActivityTime;

   public NotificationRenderer() {
      Thread thread = new Thread(() -> {
         while (true) {
            this.AR.C(g.awX().aTa());
            this.dirty = true;
         }
      }, "Moon Notification Ticker");
      thread.start();
   }

   @Subscribe
   public void onEffectRender(EffectRenderEvent effectRenderEvent) {
      if (this.AS != null) {
         this.AS.blurTask.render();
      }
   }

   @Subscribe
   public void onHudDraw(HudDrawEvent hudDrawEvent) {
      try (RenderProfiler$Scope renderProfiler$Scope = AK.scope()) {
         if (this.dirty) {
            if (this.AS != null) {
               this.AS.dispose();
            }

            for (NotificationRenderer.Entry entry : this.AT) {
               entry.dispose();
            }

            this.AT.clear();
            this.AU++;
            this.AS = new NotificationRenderer.Entry(null, this.AU);
            boolean flag = Settings.getEffects().getNotificationBlurAnimation().getValue();
            List list = this.AP.getNotifications();
            ArrayList list2 = new ArrayList();
            float floatValue = 0.0F;

            for (Notification notification : (Iterable<Notification>)list) {
               if (notification.getExpirationTime() < System.currentTimeMillis()) {
                  if (!notification.isExpired()) {
                     Animation animation = notification.getAnimation();
                     animation.setValue(animation.EE());
                  }

                  notification.G(true);
               }

               if (notification.isFinished()) {
                  list2.add(notification);
               }

               NotificationRenderer.Entry entry2 = this.AS;
               if (flag && BlurTransition.B(notification.getAnimation().EE())) {
                  entry2 = new NotificationRenderer.Entry(notification, this.AU);
                  this.AT.add(entry2);
               } else {
                  notification.getBlurState().dispose();
               }

               notification.render(entry2.AY, entry2.AZ, entry2.iconTask, entry2.titleTask, entry2.bodyTask, entry2.blurTask, floatValue, flag);
               if (!notification.getAnimation().EB()) {
                  this.lastActivityTime = System.currentTimeMillis();
               }

               floatValue -= notification.getVisibleHeight() + 4.0F;
            }

            for (Notification notification2 : (Iterable<Notification>)list2) {
               notification2.getBlurState().dispose();
               this.AP.remove(notification2);
            }

            if (System.currentTimeMillis() - this.lastActivityTime < 250L) {
               this.AQ.getShadowRenderer().invalidate();
               this.AQ.getBlurRenderer().y(true);
            }

            this.dirty = false;
         }
      }
   }

   @Subscribe
   public void onPostRender(PostRenderEvent postRenderEvent) {
      try (RenderProfiler$Scope renderProfiler$Scope = AL.scope()) {
         if (this.AS == null) {
            return;
         }

         boolean flag = GL11.glIsEnabled(3042);
         if (!flag) {
            GlStateManager.RH();
         }

         this.AS.render();

         for (NotificationRenderer.Entry entry : this.AT) {
            Notification notification = entry.AV;
            BlurTransition.renderTransition(notification.getBlurState(), entry.AX, entry.AW, notification.x(), notification.y(), notification.width(), notification.height(), booleanValue -> entry.blurTask.render(), entry::render);
         }

         if (!flag) {
            GlStateManager.RG();
         }
      }
   }

   private static final class Entry {
      private final Notification AV;
      private final float AW;
      private final long AX;
      private final RenderTask AY = RenderTask.builder().shader(ShaderType.ROUNDED_RECTANGLE).vertexBuffer().pipelineOption().build();
      private final RenderTask AZ = RenderTask.builder().shader(ShaderType.OUTLINE_ROUNDED_RECTANGLE).vertexBuffer().pipelineOption().build();
      private final RenderTask iconTask = RenderTask.builder().shader(ShaderType.MSDF).font(NotificationRenderer.AO).vertexBuffer().pipelineOption().build();
      private final RenderTask titleTask = RenderTask.builder().shader(ShaderType.MSDF).font(NotificationRenderer.AN).vertexBuffer().pipelineOption().build();
      private final RenderTask bodyTask = RenderTask.builder().shader(ShaderType.MSDF).font(NotificationRenderer.AM).vertexBuffer().pipelineOption().build();
      private final RenderTask blurTask = RenderTask.builder().shader(ShaderType.ROUNDED_RECTANGLE).vertexBuffer().pipelineOption().build();

      private Entry(Notification notification, long longValue) {
         this.AV = notification;
         this.AX = longValue;
         this.AW = notification == null ? 1.0F : notification.getAnimation().EE();
      }

      private void render() {
         this.AY.render();
         this.AZ.render();
         this.iconTask.render();
         this.titleTask.render();
         this.bodyTask.render();
      }

      private void dispose() {
         this.AY.getState().release();
         this.AZ.getState().release();
         this.iconTask.getState().release();
         this.titleTask.getState().release();
         this.bodyTask.getState().release();
         this.blurTask.getState().release();
      }
   }
}
