import com.moon.events.subscription.Subscribe;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.network.play.server.S08PacketPlayerPosLook;

public class TimerBalance extends ModuleReference<Timer> {
   private HUD hud;
   private EffectsManager effectsManager;
   private boolean chargeMode;
   private boolean balanceMode;
   private long balanceMs;
   private long lastPacketTime;
   private float overlayX;
   private float overlayY;
   private float overlayWidth;
   private float overlayHeight;
   private String lastText = "";

   public TimerBalance() {
      super(Timer.class);
   }

   @Override
   public void onDisable() {
      minecraft.timer.timerSpeed = 1.0F;
   }

   @Subscribe
   public void onMouse(MouseEvent mouseEvent) {
      if (mouseEvent.getButton() == 2 && mouseEvent.isPressed()) {
         if (minecraft.gameSettings.keyBindSneak.isKeyDown()) {
            this.chargeMode = !this.chargeMode;
         } else {
            this.balanceMode = !this.balanceMode;
            this.chargeMode = false;
         }
      }
   }

   @Subscribe
   public void onUpdate(UpdateEvent updateEvent) {
      if (updateEvent.getPhase() == UpdateEvent.Phase.PRE) {
         if (minecraft.thePlayer.ticksExisted <= 1) {
            this.balanceMs = 0L;
         }

         if (this.chargeMode) {
            minecraft.timer.timerSpeed = this.module().getChargeSpeed().getValue();
         } else if (this.balanceMode && this.balanceMs <= -50L) {
            minecraft.timer.timerSpeed = minecraft.thePlayer.ticksExisted % this.module().getTicks().getValue() != 0.0F && this.module().getTickDelay().getValue()
               ? 1.0F
               : Math.max(Math.min(this.module().getSpeed().getValue(), (float)(-this.balanceMs) / 50.0F), 1.0F);
         } else {
            minecraft.timer.timerSpeed = 1.0F;
         }
      }
   }

   @Subscribe
   public void onPacket(PacketEvent packetEvent) {
      Packet packet = packetEvent.getPacket();
      if (packet instanceof S08PacketPlayerPosLook) {
         this.balanceMs -= 49L;
      } else if (packet instanceof C03PacketPlayer) {
         long longValue = System.currentTimeMillis();
         if (this.lastPacketTime != 0L) {
            long longValue2 = longValue - this.lastPacketTime;
            if (Math.abs(longValue2 - 50L) <= 2L) {
               longValue2 = 50L;
            }

            this.balanceMs += 50L - longValue2;
            this.balanceMs = Math.min(this.balanceMs, 0L);
         }

         this.lastPacketTime = longValue;
      }
   }

   @Subscribe
   public void onRender2D(Render2DEvent render2DEvent) {
      this.resolveModules();
      Font font = MoonClient.getInstance().getMsdfFonts().getFont(FontType.ROBOTO_MEDIUM);
      String text = "Balance " + this.balanceMs + "ms";
      float floatValue = font.getStringWidth(text, 10.0F);
      float floatValue2 = font.getStringWidth(this.lastText, 10.0F);
      if (floatValue != floatValue2) {
         this.effectsManager.getShadowRenderer().invalidate();
         this.effectsManager.getBlurRenderer().y(true);
      }
   }

   @Subscribe
   public void onEffectRender(EffectRenderEvent effectRenderEvent) {
      this.resolveModules();
      if (this.module().getBalanceOverlay().getValue()) {
         int value = HudColors.getPrimaryColor();
         RenderTask task = RenderTask.builder().shader(ShaderType.ROUNDED_RECTANGLE).build();
         task.addDrawCommand(
            RoundedRect.of(this.overlayX, this.overlayY, this.overlayWidth, this.overlayHeight, 4.0F, effectRenderEvent.isDarkBackground() ? (this.module().getColorfulBackground().getValue() ? value : java.awt.Color.BLACK.getRGB()) : -1)
         );
         task.render();
      }
   }

   @Subscribe
   public void onOverlayRender(OverlayRenderEvent overlayRenderEvent) {
      this.resolveModules();
      if (overlayRenderEvent.getPhase() == OverlayRenderEvent.Phase.POST && this.module().getBalanceOverlay().getValue()) {
         Font font = MoonClient.getInstance().getMsdfFonts().getFont(FontType.ROBOTO_MEDIUM);
         ScaledResolution scaledResolution = ScaledResolutionManager.getScaledResolution();
         String text = "Balance " + this.balanceMs + "ms";
         int value = HudColors.getPrimaryColor();
         float floatValue = font.getStringWidth(text, 10.0F);
         this.overlayX = scaledResolution.getScaledWidth() / 2.0F - floatValue / 2.0F - 4.0F;
         this.overlayY = scaledResolution.getScaledHeight() / 2.0F + 10.0F;
         this.overlayWidth = floatValue + 8.0F;
         this.overlayHeight = font.M(8.0F) + 8.0F;
         RenderTask task = RenderTask.builder().shader(ShaderType.ROUNDED_RECTANGLE).build();
         task.addDrawCommand(RoundedRect.of(this.overlayX, this.overlayY, this.overlayWidth, this.overlayHeight, 4.0F, new Color(-16777216).withAlphaFloat(0.4F).getRGB()));
         task.addDrawCommand(
            RoundedRect.of(
               this.overlayX, this.overlayY, this.overlayWidth, this.overlayHeight, 4.0F, new Color(this.module().getColorfulBackground().getValue() ? value : java.awt.Color.BLACK.getRGB()).withAlphaFloat(0.2F).getRGB()
            )
         );
         task.render();
         RenderTask task2 = RenderTask.builder().shader(ShaderType.MSDF).font(font).build();
         font.drawTextShadowed(task2, text, 10.0F, this.overlayX + 4.0F, this.overlayY + 3.5F, -1);
         task2.render();
         this.lastText = text;
      }
   }

   private void resolveModules() {
      if (this.hud == null || this.effectsManager == null) {
         this.hud = MoonClient.getInstance().getModuleManager().getByClass(HUD.class);
         this.effectsManager = MoonClient.getInstance().getEffectsManager();
      }
   }
}
