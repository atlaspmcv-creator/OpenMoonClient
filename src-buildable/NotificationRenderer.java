import com.moon.events.subscription.Subscribe;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.renderer.GlStateManager;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.g;

public class NotificationRenderer {
   private static final ProfilerSection AK = Profiler.au("Notification upload");
   private static final ProfilerSection AL = Profiler.av("Notifications");
   public static final MsdfFont AM = (MsdfFont)MoonClient.getInstance().getMsdfFonts().a(FontType.INTER_MEDIUM);
   public static final MsdfFont AN = (MsdfFont)MoonClient.getInstance().getMsdfFonts().a(FontType.INTER_SEMI_BOLD);
   public static final MsdfFont AO = (MsdfFont)MoonClient.getInstance().getMsdfFonts().a(FontType.MATERIAL_ICONS);
   private final NotificationManager AP = MoonClient.getInstance().getNotifications();
   private final EffectsManager AQ = MoonClient.getInstance().getEffectsManager();
   private final FrameLimiter AR = new FrameLimiter();
   private boolean nX = true;
   private NotificationRenderer.Entry AS;
   private final List<NotificationRenderer.Entry> AT = new ArrayList<>();
   private long AU;
   private long zF;

   public NotificationRenderer() {
      Thread thread = new Thread(() -> {
         while (true) {
            this.AR.C(g.awX().aTa());
            this.nX = true;
         }
      }, "Moon Notification Ticker");
      thread.start();
   }

   @Subscribe
   public void a(EffectRenderEvent effectRenderEvent) {
      if (this.AS != null) {
         this.AS.Bd.render();
      }
   }

   @Subscribe
   public void b(HudDrawEvent hudDrawEvent) {
      try (RenderProfiler$Scope renderProfiler$Scope = AK.sr()) {
         if (this.nX) {
            if (this.AS != null) {
               this.AS.rV();
            }

            for (NotificationRenderer.Entry entry : this.AT) {
               entry.rV();
            }

            this.AT.clear();
            this.AU++;
            this.AS = new NotificationRenderer.Entry(null, this.AU);
            boolean flag = Settings.zn().zD().getValue();
            List list = this.AP.rW();
            ArrayList list2 = new ArrayList();
            float floatValue = 0.0F;

            for (Notification notification : (Iterable<Notification>)list) {
               if (notification.rO() < System.currentTimeMillis()) {
                  if (!notification.rP()) {
                     Animation animation = notification.rR();
                     animation.cw(animation.EE());
                  }

                  notification.G(true);
               }

               if (notification.rQ()) {
                  list2.add(notification);
               }

               NotificationRenderer.Entry entry2 = this.AS;
               if (flag && BlurTransition.B(notification.rR().EE())) {
                  entry2 = new NotificationRenderer.Entry(notification, this.AU);
                  this.AT.add(entry2);
               } else {
                  notification.rS().dispose();
               }

               notification.a(entry2.AY, entry2.AZ, entry2.Ba, entry2.Bb, entry2.Bc, entry2.Bd, floatValue, flag);
               if (!notification.rR().EB()) {
                  this.zF = System.currentTimeMillis();
               }

               floatValue -= notification.jX() + 4.0F;
            }

            for (Notification notification2 : (Iterable<Notification>)list2) {
               notification2.rS().dispose();
               this.AP.b(notification2);
            }

            if (System.currentTimeMillis() - this.zF < 250L) {
               this.AQ.pw().pJ();
               this.AQ.pv().y(true);
            }

            this.nX = false;
         }
      }
   }

   @Subscribe
   public void a(PostRenderEvent postRenderEvent) {
      try (RenderProfiler$Scope renderProfiler$Scope = AL.sr()) {
         if (this.AS == null) {
            return;
         }

         boolean flag = GL11.glIsEnabled(3042);
         if (!flag) {
            GlStateManager.RH();
         }

         this.AS.rU();

         for (NotificationRenderer.Entry entry : this.AT) {
            Notification notification = entry.AV;
            BlurTransition.a(notification.rS(), entry.AX, entry.AW, notification.x(), notification.y(), notification.width(), notification.height(), booleanValue -> entry.Bd.render(), entry::rU);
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
      private final RenderTask AY = RenderTask.tf().b(ShaderType.ROUNDED_RECTANGLE).tj().tl().tm();
      private final RenderTask AZ = RenderTask.tf().b(ShaderType.OUTLINE_ROUNDED_RECTANGLE).tj().tl().tm();
      private final RenderTask Ba = RenderTask.tf().b(ShaderType.MSDF).b(NotificationRenderer.AO).tj().tl().tm();
      private final RenderTask Bb = RenderTask.tf().b(ShaderType.MSDF).b(NotificationRenderer.AN).tj().tl().tm();
      private final RenderTask Bc = RenderTask.tf().b(ShaderType.MSDF).b(NotificationRenderer.AM).tj().tl().tm();
      private final RenderTask Bd = RenderTask.tf().b(ShaderType.ROUNDED_RECTANGLE).tj().tl().tm();

      private Entry(Notification notification, long longValue) {
         this.AV = notification;
         this.AX = longValue;
         this.AW = notification == null ? 1.0F : notification.rR().EE();
      }

      private void rU() {
         this.AY.render();
         this.AZ.render();
         this.Ba.render();
         this.Bb.render();
         this.Bc.render();
      }

      private void rV() {
         this.AY.tg().rV();
         this.AZ.tg().rV();
         this.Ba.tg().rV();
         this.Bb.tg().rV();
         this.Bc.tg().rV();
         this.Bd.tg().rV();
      }
   }
}
