import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiChat;
import net.minecraft.client.gui.ScaledResolution;

public class HudInfo implements HudComponent {
   private static final int zK = 9;
   private HUD pr;

   @Override
   public void e(RenderTask task) {
   }

   @Override
   public void f(RenderTask task) {
   }

   @Override
   public void g(RenderTask task) {
   }

   @Override
   public void h(RenderTask task) {
      this.eo();
      if (this.rq() && this.pr.nV().getValue()) {
         Font font = this.pr.nb().getValue().supplier().get();
         ScaledResolution scaledResolution = ScaledResolutionManager.getScaledResolution();
         scaledResolution.dd(1.0F / this.pr.kg().getValue());
         String[] textArray = this.ro();
         String[] textArray2 = this.rp();
         float floatValue = 0.0F;
         float floatValue2 = scaledResolution.getScaledHeight() - this.E(9);

         for (String text : textArray) {
            font.b(
               this.pr.on(),
               text,
               9.0F,
               2.0F,
               floatValue2 - 1.0F - floatValue,
               this.a(0.0F, this.pr, this.pr.nW().getValue(), this.pr.nX().getValue(), this.pr.nY().getValue())
            );
            floatValue += this.E(9);
         }

         floatValue = 0.0F;

         for (String text2 : textArray2) {
            font.b(
               this.pr.on(),
               text2,
               9.0F,
               scaledResolution.getScaledWidth() - this.b(text2, 9) - 2.0F,
               floatValue2 - 1.0F - floatValue,
               this.a(0.0F, this.pr, this.pr.nW().getValue(), this.pr.nX().getValue(), this.pr.nY().getValue())
            );
            floatValue += this.E(9);
         }

         scaledResolution.si();
      }
   }

   @Override
   public void qJ() {
      this.eo();
      if (this.rq() && !this.pr.nV().getValue()) {
         ScaledResolution scaledResolution = ScaledResolutionManager.getScaledResolution();
         scaledResolution.dd(1.0F / this.pr.kg().getValue());
         String[] textArray = this.ro();
         String[] textArray2 = this.rp();
         float floatValue = 0.0F;
         float floatValue2 = scaledResolution.getScaledHeight() - this.E(9);

         for (String text : textArray) {
            yM.fontRendererObj
               .drawStringWithShadow(
                  text, 2.0F, floatValue2 - 1.0F - floatValue, this.a(0.0F, this.pr, this.pr.nW().getValue(), this.pr.nX().getValue(), this.pr.nY().getValue())
               );
            floatValue += this.E(9) + 1.0F;
         }

         floatValue = 0.0F;

         for (String text2 : textArray2) {
            yM.fontRendererObj
               .drawStringWithShadow(
                  text2,
                  scaledResolution.getScaledWidth() - this.b(text2, 9) - 2.0F,
                  floatValue2 - 1.0F - floatValue,
                  this.a(0.0F, this.pr, this.pr.nW().getValue(), this.pr.nX().getValue(), this.pr.nY().getValue())
               );
            floatValue += this.E(9);
         }

         scaledResolution.si();
      }
   }

   private String[] ro() {
      String text = "";
      if (this.pr.nS().getValue()) {
         text = text + "FPS§7: §f" + Minecraft.IC() + "\n";
      }

      if (this.pr.nT().getValue()) {
         text = text + "BPS§7: §f" + MathUtil.round(MoonClient.getInstance().getStats().getSpeed(), 2);
      }

      if (this.pr.nT().getValue()) {
      }

      return text.split("\n");
   }

   private String[] rp() {
      String text = "";
      if (this.pr.nU().getValue()) {
         text = text + "§74.1.0 - §f" + "9e5f43429c1b7b5f6d732c36ec31bf5c24b940f2".substring(0, 7) + " §7- " + MoonClient.getInstance().getUsername();
      }

      return text.split("\n");
   }

   private boolean rq() {
      return (this.pr.nS().getValue() || this.pr.nT().getValue() || this.pr.nU().getValue()) && !(yM.currentScreen instanceof GuiChat);
   }

   private float b(String text, int value) {
      if (this.pr.nV().getValue()) {
         Font font = this.pr.nb().getValue().supplier().get();
         return font.a(text, value);
      } else {
         return yM.fontRendererObj.getStringWidth(text);
      }
   }

   private float E(int value) {
      if (this.pr.nV().getValue()) {
         Font font = this.pr.nb().getValue().supplier().get();
         return font.M(value);
      } else {
         return yM.fontRendererObj.FONT_HEIGHT;
      }
   }

   private void eo() {
      if (this.pr == null) {
         this.pr = MoonClient.getInstance().getModuleManager().getByClass(HUD.class);
      }
   }
}
