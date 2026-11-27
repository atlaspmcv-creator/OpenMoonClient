import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiChat;
import net.minecraft.client.gui.ScaledResolution;

public class HudInfo implements HudComponent {
   private static final int lineHeight = 9;
   private HUD hud;

   @Override
   public void renderRect(RenderTask task) {
   }

   @Override
   public void renderRoundedRect(RenderTask task) {
   }

   @Override
   public void renderOverlay(RenderTask task) {
   }

   @Override
   public void renderContent(RenderTask task) {
      this.ensureHud();
      if (this.shouldRender() && this.hud.getInfoCustomFont().getValue()) {
         Font font = this.hud.getCustomFontType().getValue().supplier().get();
         ScaledResolution scaledResolution = ScaledResolutionManager.getScaledResolution();
         scaledResolution.dd(1.0F / this.hud.getScale().getValue());
         String[] textArray = this.buildLeftLines();
         String[] textArray2 = this.buildRightLines();
         float floatValue = 0.0F;
         float floatValue2 = scaledResolution.getScaledHeight() - this.E(9);

         for (String text : textArray) {
            font.drawTextShadowed(
               this.hud.on(),
               text,
               9.0F,
               2.0F,
               floatValue2 - 1.0F - floatValue,
               this.getColor(0.0F, this.hud, this.hud.getInfoPrefixColor().getValue(), this.hud.getInfoPrefixColOne().getValue(), this.hud.getInfoPrefixColTwo().getValue())
            );
            floatValue += this.E(9);
         }

         floatValue = 0.0F;

         for (String text2 : textArray2) {
            font.drawTextShadowed(
               this.hud.on(),
               text2,
               9.0F,
               scaledResolution.getScaledWidth() - this.getTextWidth(text2, 9) - 2.0F,
               floatValue2 - 1.0F - floatValue,
               this.getColor(0.0F, this.hud, this.hud.getInfoPrefixColor().getValue(), this.hud.getInfoPrefixColOne().getValue(), this.hud.getInfoPrefixColTwo().getValue())
            );
            floatValue += this.E(9);
         }

         scaledResolution.si();
      }
   }

   @Override
   public void renderFallbackText() {
      this.ensureHud();
      if (this.shouldRender() && !this.hud.getInfoCustomFont().getValue()) {
         ScaledResolution scaledResolution = ScaledResolutionManager.getScaledResolution();
         scaledResolution.dd(1.0F / this.hud.getScale().getValue());
         String[] textArray = this.buildLeftLines();
         String[] textArray2 = this.buildRightLines();
         float floatValue = 0.0F;
         float floatValue2 = scaledResolution.getScaledHeight() - this.E(9);

         for (String text : textArray) {
            minecraft.fontRendererObj
               .drawStringWithShadow(
                  text, 2.0F, floatValue2 - 1.0F - floatValue, this.getColor(0.0F, this.hud, this.hud.getInfoPrefixColor().getValue(), this.hud.getInfoPrefixColOne().getValue(), this.hud.getInfoPrefixColTwo().getValue())
               );
            floatValue += this.E(9) + 1.0F;
         }

         floatValue = 0.0F;

         for (String text2 : textArray2) {
            minecraft.fontRendererObj
               .drawStringWithShadow(
                  text2,
                  scaledResolution.getScaledWidth() - this.getTextWidth(text2, 9) - 2.0F,
                  floatValue2 - 1.0F - floatValue,
                  this.getColor(0.0F, this.hud, this.hud.getInfoPrefixColor().getValue(), this.hud.getInfoPrefixColOne().getValue(), this.hud.getInfoPrefixColTwo().getValue())
               );
            floatValue += this.E(9);
         }

         scaledResolution.si();
      }
   }

   private String[] buildLeftLines() {
      String text = "";
      if (this.hud.getInfoFpsEnabled().getValue()) {
         text = text + "FPS§7: §f" + Minecraft.IC() + "\n";
      }

      if (this.hud.getInfoBpsEnabled().getValue()) {
         text = text + "BPS§7: §f" + MathUtil.round(MoonClient.getInstance().getStats().getSpeed(), 2);
      }

      if (this.hud.getInfoBpsEnabled().getValue()) {
      }

      return text.split("\n");
   }

   private String[] buildRightLines() {
      String text = "";
      if (this.hud.getInfoBuildEnabled().getValue()) {
         text = text + "§74.1.0 - §f" + "9e5f43429c1b7b5f6d732c36ec31bf5c24b940f2".substring(0, 7) + " §7- " + MoonClient.getInstance().getUsername();
      }

      return text.split("\n");
   }

   private boolean shouldRender() {
      return (this.hud.getInfoFpsEnabled().getValue() || this.hud.getInfoBpsEnabled().getValue() || this.hud.getInfoBuildEnabled().getValue()) && !(minecraft.currentScreen instanceof GuiChat);
   }

   private float getTextWidth(String text, int value) {
      if (this.hud.getInfoCustomFont().getValue()) {
         Font font = this.hud.getCustomFontType().getValue().supplier().get();
         return font.getStringWidth(text, value);
      } else {
         return minecraft.fontRendererObj.getStringWidth(text);
      }
   }

   private float E(int value) {
      if (this.hud.getInfoCustomFont().getValue()) {
         Font font = this.hud.getCustomFontType().getValue().supplier().get();
         return font.M(value);
      } else {
         return minecraft.fontRendererObj.FONT_HEIGHT;
      }
   }

   private void ensureHud() {
      if (this.hud == null) {
         this.hud = MoonClient.getInstance().getModuleManager().getByClass(HUD.class);
      }
   }
}
