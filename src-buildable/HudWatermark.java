import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

public class HudWatermark implements HudComponent {
   private static final float zQ = 7.25F;
   private static final float zR = 8.25F;
   private static final float zS = 5.5F;
   private static final float zT = 5.85F;
   private final ResourceLocation zU = new ResourceLocation("logo.png");
   private HUD pr = null;
   private EffectsManager bg;
   private boolean zV = false;

   @Override
   public void e(RenderTask task) {
   }

   @Override
   public void f(RenderTask task) {
      if (this.bg == null) {
         this.bg = MoonClient.getInstance().getEffectsManager();
      }

      this.eo();
      Font font = this.pr.nb().getValue().supplier().get();
      Font font2 = MoonClient.getInstance().getMsdfFonts().a(FontType.MATERIAL_ICONS);
      if (this.pr.nK().getValue() && this.pr.nL().getValue() == HUD.WatermarkMode.INFORMATIVE) {
         String[] textArray = this.rr();
         String[] textArray2 = this.rs();
         String text = String.join("    §7·  §r", textArray);
         String text2 = String.join("", textArray2);
         float floatValue = font.a(text, 5.85F) + font2.a(text2, 5.85F) + 11.0F;
         float floatValue2 = font.M(5.85F) + 11.0F;
         int value = this.a(0.0F, this.pr, this.pr.nO().getValue(), this.pr.nP().getValue(), this.pr.nQ().getValue());
         task.a(RoundedRect.a(7.25F, 8.25F, floatValue, floatValue2, 6.5F, new Color(java.awt.Color.BLACK.getRGB()).cs(this.bg.pr() ? 0.275F : 0.4F).getRGB()));
      }
   }

   @Override
   public void g(RenderTask task) {
      this.eo();
      Font font = this.pr.nb().getValue().supplier().get();
      Font font2 = MoonClient.getInstance().getMsdfFonts().a(FontType.MATERIAL_ICONS);
      if (this.pr.nK().getValue() && this.pr.nL().getValue() == HUD.WatermarkMode.INFORMATIVE) {
         String[] textArray = this.rr();
         String[] textArray2 = this.rs();
         String text = String.join("    §7·  §r", textArray);
         String text2 = String.join("", textArray2);
         float floatValue = font.a(text, 5.85F) + font2.a(text2, 5.85F) + 11.0F;
         float floatValue2 = font.M(5.85F) + 11.0F;
         int value = this.a(0.0F, this.pr, this.pr.nO().getValue(), this.pr.nP().getValue(), this.pr.nQ().getValue());
         task.a(RoundedRect.a(7.0F, 8.0F, floatValue + 0.5F, floatValue2 + 0.5F, 6.5F, java.awt.Color.BLACK.getRGB()));
      }
   }

   @Override
   public void h(RenderTask task) {
      this.eo();
      MsdfFont msdfFont = (MsdfFont)this.pr.nb().getValue().supplier().get();
      MsdfFont msdfFont2 = (MsdfFont)MoonClient.getInstance().getMsdfFonts().a(FontType.MATERIAL_ICONS);
      if (this.pr.on() != null && this.pr.nK().getValue()) {
         switch ((HUD.WatermarkMode)this.pr.nL().getValue()) {
            case TEXT:
               if (this.pr.nN().getValue()) {
                  msdfFont.b(
                     this.pr.on(),
                     this.pr.nM().getValue().replace("&", "§"),
                     9.0F,
                     2.0F,
                     2.0F,
                     this.a(0.0F, this.pr, this.pr.nO().getValue(), this.pr.nP().getValue(), this.pr.nQ().getValue())
                  );
               }
               break;
            case INFORMATIVE:
               String[] textArray = this.rr();
               String[] textArray2 = this.rs();
               float floatValue = 0.0F;
               float floatValue2 = msdfFont.M(5.85F) + 11.0F;

               for (int value = 0; value < textArray.length; value++) {
                  String text = textArray[value];
                  boolean flag = value > 0;
                  boolean flag2 = value < textArray.length - 1;
                  int value2 = value - 1;
                  float floatValue3 = flag ? msdfFont2.a(textArray2[value2], 5.85F) : 0.0F;
                  float floatValue4 = flag2 ? msdfFont.a("  §7§l·§r  ", 5.85F) : 0.0F;
                  String text2 = flag2 ? "  §7§l·§r  " : "";
                  String text3 = flag ? "  " + text : text;
                  msdfFont.a(
                     this.pr.on(),
                     text3 + text2,
                     5.85F,
                     12.75F + floatValue + floatValue3,
                     8.25F + floatValue2 / 2.0F - msdfFont.M(5.85F) / 2.0F + 0.5F,
                     flag ? -1 : this.a(0.0F, this.pr, this.pr.nO().getValue(), this.pr.nP().getValue(), this.pr.nQ().getValue()),
                     true,
                     false,
                     0.0F,
                     -0.02F
                  );
                  if (flag) {
                     msdfFont2.a(
                        this.pr.op(), textArray2[value2], 5.85F, 12.75F + floatValue, 8.25F + floatValue2 / 2.0F - msdfFont2.b(textArray2[value2], 5.85F) / 4.0F, -3355444, true, false, 0.0F
                     );
                  }

                  floatValue += msdfFont.a(text3, 5.85F) + floatValue4 + floatValue3;
               }
         }
      }
   }

   @Override
   public void qJ() {
      this.eo();
      if (this.pr.nK().getValue()) {
         switch ((HUD.WatermarkMode)this.pr.nL().getValue()) {
            case TEXT:
               if (!this.pr.nN().getValue()) {
                  yM.fontRendererObj
                     .drawStringWithShadow(
                        this.pr.nM().getValue().replace("&", "§"),
                        2.0F,
                        2.0F,
                        this.a(0.0F, this.pr, this.pr.nO().getValue(), this.pr.nP().getValue(), this.pr.nQ().getValue())
                     );
               }
               break;
            case LOGO:
               GlStateManager.enableTexture2D();
               Minecraft.getMinecraft().getTextureManager().f(this.zU);
               if (!this.zV) {
                  GL11.glTexParameteri(3553, 10241, 9729);
                  GL11.glTexParameteri(3553, 10240, 9729);
                  this.zV = true;
               }

               RenderTask task = RenderTask.tf().b(ShaderType.TEXTURE).tm();
               task.a(TintedTextureRect.create(4.0F, 4.0F, 68.0F, 68.0F, 0.0F, 0.0F, 1.0F, 1.0F, this.pr.nP().getValue()));
               int value = -1;
               int value2 = -1;
               if (this.pr.nO().getValue() != HUD.ColorMode.STATIC) {
                  switch ((HUD.ColorMode)this.pr.nO().getValue()) {
                     case GRADIENT:
                        value = this.pr.nP().getValue();
                        value2 = this.pr.nQ().getValue();
                        break;
                     case PULSING:
                        value = this.pr.nP().getValue();
                        value2 = new java.awt.Color(this.pr.nP().getValue()).darker().darker().getRGB();
                  }

                  task.a(GradientUniforms.a(value, value2, 1.0F, 0.0F, false));
               }

               if (this.pr.nO().getValue() == HUD.ColorMode.SYNC) {
                  switch (HudColors.qX()) {
                     case GRADIENT:
                        value = HudColors.qV();
                        value2 = HudColors.qW();
                        break;
                     case PULSING:
                        value = HudColors.qV();
                        value2 = new java.awt.Color(HudColors.qV()).darker().darker().getRGB();
                        break;
                     case MOON:
                     case ASTOLFO:
                        value = this.P(0.0F);
                        value2 = this.P(10.0F);
                  }

                  task.a(GradientUniforms.a(value, value2, 1.0F, 0.0F, false));
               }

               RenderTransform.e(this.pr.kg().getValue(), this.pr.kg().getValue(), 1.0F);
               task.render();
               RenderTransform.sI();
               GlStateManager.bindTexture(0);
         }
      }
   }

   public int P(float floatValue) {
      return this.c(floatValue, 4500.0);
   }

   public int c(float floatValue, double doubleValue) {
      int value = -1;
      long longValue = System.currentTimeMillis();
      switch (HudColors.qX()) {
         case MOON:
            long longValue2 = (long)(1.5 * doubleValue);
            int[] valueArray = new int[]{-7196417, -50248, -14423809, -7196417, -50248, -14423809};
            value = ColorUtils.getGradientColor(valueArray, (float)((longValue + (int)floatValue * -100L) % longValue2) / ((float)longValue2 / 2.0F));
            break;
         case ASTOLFO:
            long longValue3 = (long)(1.5 * doubleValue);
            int[] valueArray2 = new int[]{-295297, -8093701, -8523526, -8523526, -8093701, -295297};
            value = ColorUtils.getGradientColor(valueArray2, (float)((longValue + (int)floatValue * -100L) % longValue3) / ((float)longValue3 / 2.0F));
            break;
         default:
            return HudColors.qV();
      }

      return value;
   }

   private String[] rr() {
      String text = "Singleplayer";
      if (yM.getCurrentServerData() != null) {
         text = yM.getCurrentServerData().serverIP;
      }

      return new String[]{
         "moon", "9e5f43429c1b7b5f6d732c36ec31bf5c24b940f2".substring(0, 7), MoonClient.getInstance().getUsername(), text, Minecraft.IC() + " fps"
      };
   }

   private String[] rs() {
      return new String[]{"\ue86f", "\ue7fd", "\ue157", "\ue8e5"};
   }

   private void eo() {
      if (this.pr == null) {
         this.pr = MoonClient.getInstance().getModuleManager().getByClass(HUD.class);
      }
   }
}
