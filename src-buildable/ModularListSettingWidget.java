import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.util.ChatAllowedCharacters;
import org.lwjgl.input.d;
import org.lwjgl.input.e;
import org.lwjgl.opengl.GL11;

public class ModularListSettingWidget extends SettingComponent {
   private static final float Tu = 17.0F;
   private static final float Tv = 31.5F;
   private final Animation Tw = new Animation(150L, Easing.EASE_IN_OUT_CUBIC);
   private final SmoothAnimation Tx = new SmoothAnimation();
   private final SmoothAnimation Ty = new SmoothAnimation();
   private final SmoothAnimation Tz = new SmoothAnimation();
   private final Map<Integer, Animation> TA = new HashMap<>();
   private final SmoothAnimation TB = new SmoothAnimation();
   private final SmoothAnimation TC = new SmoothAnimation();
   private final Map<String, SmoothAnimation> TD = new HashMap<>();
   private final ModularListSetting TE;
   private int TF = -1;
   private int TG = -1;
   private boolean St;
   private boolean TH;
   private String TI = "";
   private boolean TJ;
   private boolean TK;
   private long TL;
   private boolean TM;
   private boolean TN;

   public ModularListSettingWidget(Expandable expandable, ModularListSetting modularListSetting, float floatValue, float floatValue2, float floatValue3, float floatValue4) {
      super(expandable, floatValue, floatValue2, floatValue3, floatValue4);
      this.TE = modularListSetting;

      for (int value = 0; value < modularListSetting.getAvailableValues().size(); value++) {
         this.TA.put(value, new Animation(200L, Easing.EASE_IN_OUT_CUBIC));
      }

      this.Tw.EH();
   }

   @Override
   public void renderHighlight(int value, int value2) {
      this.Be();
      super.renderHighlight(value, value2);
   }

   @Override
   public void renderShadow(int value, int value2) {
      this.Be();
      float floatValue = this.x() + 8.0F;
      float floatValue2 = this.y() + 4.5F;
      float floatValue3 = this.width() - 16.0F;
      Font font = MoonClient.getInstance().getMsdfFonts().a(FontType.INTER_MEDIUM);
      RenderTask task = RenderTask.tf().b(ShaderType.TRIANGLE).tm();
      this.b(task, floatValue + floatValue3 - 7.0F, floatValue2 + 1.0F + font.M(7.0F) + 8.5F, 180.0F + 180.0F * this.Tw.EE(), java.awt.Color.BLACK.getRGB());
      GL11.glEnable(2881);
      task.render();
      GL11.glDisable(2881);
      super.renderShadow(value, value2);
   }

   @Override
   public void render(int value, int value2) {
      this.Be();
      float floatValue = this.x() + 8.0F;
      float floatValue2 = this.y() + 4.5F;
      float floatValue3 = this.width() - 16.0F;
      Font font = MoonClient.getInstance().getMsdfFonts().a(FontType.INTER_MEDIUM);
      RenderTask task = RenderTask.tf().b(ShaderType.ROUNDED_RECTANGLE).tm();
      RenderTask task2 = RenderTask.tf().b(ShaderType.MSDF).b(font).tm();
      if (!this.TH) {
         RenderTask task3 = RenderTask.tf().b(ShaderType.TRIANGLE).tm();
         float floatValue4 = floatValue2 + 1.0F + font.M(7.0F);
         float floatValue5 = this.Tw.EE();
         float floatValue6 = this.b(value, value2, floatValue - 0.5F, floatValue4, floatValue3 + 1.0F, 17.0F);
         this.a(task, floatValue - 0.5F, floatValue4, floatValue3 + 1.0F, 17.0F, floatValue5, floatValue6);
         this.b(task3, floatValue + floatValue3 - 7.0F, floatValue4 + 8.5F, 180.0F + 180.0F * floatValue5, this.p(floatValue5, floatValue6));
         font.c(task2, this.TE.displayName(), 7.0F, floatValue, floatValue2, -1);
         font.c(
            task2,
            this.TE.getValue(),
            7.0F,
            floatValue + 7.0F,
            floatValue2 + 1.5F + font.M(7.0F) + 8.5F - font.b(this.TE.getValue(), 7.0F) / 2.0F,
            this.a(-1644826, floatValue5, floatValue6)
         );
         task.render();
         task2.render();
         GL11.glEnable(2881);
         task3.render();
         GL11.glDisable(2881);
         float floatValue7 = floatValue + floatValue3 - 22.0F;
         float floatValue8 = floatValue2 + 15.0F;
         Font font2 = MoonClient.getInstance().getMsdfFonts().a(FontType.MATERIAL_ICONS);
         float floatValue9 = 8.25F;
         String text = "\ue147";
         RenderTask task4 = RenderTask.tf().b(ShaderType.MSDF).b(font2).tm();
         float floatValue10 = font2.a(text, floatValue9);
         float floatValue11 = font2.b(text, floatValue9);
         boolean flag = this.isInside(value, value2, floatValue7, floatValue8, floatValue10, floatValue11);
         this.Su = flag;
         this.Tx.d(flag ? 0.5F : 1.0F, 0.4F);
         font2.c(task4, text, floatValue9, floatValue7, floatValue8, new Color(-3355444).cs(this.Tx.Ey()).getRGB());
         task4.render();
         this.a(floatValue + floatValue3 - 32.5F, floatValue2 + 15.0F, value, value2);
      } else {
         this.o(floatValue, floatValue2);
         Font font3 = MoonClient.getInstance().getMsdfFonts().a(FontType.MATERIAL_ICONS);
         RenderTask task5 = RenderTask.tf().b(ShaderType.MSDF).b(font3).tm();
         float floatValue12 = floatValue + floatValue3 - 21.5F;
         float floatValue13 = floatValue2 + 15.0F;
         float floatValue14 = 8.25F;
         String text2 = "\ue5c9";
         float floatValue15 = font3.a(text2, floatValue14);
         float floatValue16 = font3.b(text2, floatValue14);
         boolean flag2 = this.isInside(value, value2, floatValue12, floatValue13, floatValue15, floatValue16);
         this.Su = flag2;
         this.Ty.d(flag2 ? 0.5F : 1.0F, 0.4F);
         font3.c(task5, text2, floatValue14, floatValue12, floatValue13, new Color(-3355444).cs(this.Ty.Ey()).getRGB());
         if (flag2 && e.kU(0) && !this.TN) {
            this.TH = false;
            this.TI = "";
            this.TM = true;
         }

         floatValue12 = floatValue + floatValue3 - 11.0F;
         floatValue13 = floatValue2 + 15.0F;
         floatValue14 = 8.25F;
         text2 = "\ue86c";
         floatValue15 = font3.a(text2, floatValue14);
         floatValue16 = font3.b(text2, floatValue14);
         flag2 = this.isInside(value, value2, floatValue12, floatValue13, floatValue15, floatValue16);
         this.Su = flag2;
         this.Tz.d(flag2 ? 0.5F : 1.0F, 0.4F);
         font3.c(task5, text2, floatValue14, floatValue12, floatValue13, new Color(-3355444).cs(this.Tz.Ey()).getRGB());
         if (flag2 && e.kU(0) && !this.TN) {
            this.TE.add(this.TI);
            this.Bf();
            this.TH = false;
            this.TI = "";
            this.TM = true;
         }

         task5.render();
      }

      if (!e.kU(0)) {
         this.TN = false;
      }

      this.x(value, value2);
      this.Tw.a(0.0F, 1.0F, this.St);
      float floatValue17 = 2.5F + this.TE.getAvailableValues().size() * 17.0F;
      this.TW = 31.5F + floatValue17 * this.Tw.EE();
      super.render(value, value2);
   }

   private void x(int value, int value2) {
      this.Be();
      float floatValue = this.x() + 8.0F;
      float floatValue2 = this.y() + 4.5F;
      float floatValue3 = this.width() - 16.0F;
      float floatValue4 = 3.0F + this.TE.getAvailableValues().size() * 17.0F;
      float floatValue5 = floatValue4 * this.Tw.EE();
      Font font = MoonClient.getInstance().getMsdfFonts().a(FontType.INTER_MEDIUM);
      Font font2 = MoonClient.getInstance().getMsdfFonts().a(FontType.MATERIAL_ICONS);
      StencilUniforms stencilUniforms = StencilUniforms.d(floatValue, floatValue2, floatValue3, this.TW);
      RenderTask task = RenderTask.tf().b(ShaderType.ROUNDED_RECTANGLE).tm();
      RenderTask task2 = RenderTask.tf().b(ShaderType.MSDF).b(font).tm();
      RenderTask task3 = RenderTask.tf().b(ShaderType.MSDF).b(font2).tm();
      task.a(RoundedRect.a(floatValue - 0.5F, floatValue2 + 29.0F, floatValue3 + 1.0F, floatValue5 - 3.0F, 3.0F, 1342177280));
      float floatValue6 = floatValue2 + 29.0F;
      boolean flag = false;
      if (this.St || this.Tw.EE() > 0.0F) {
         for (int value3 = 0; value3 < this.TE.getAvailableValues().size(); value3++) {
            Animation animation = this.TA.get(value3);
            String text = this.TE.getAvailableValues().get(value3);
            this.TD.putIfAbsent(text, new SmoothAnimation());
            SmoothAnimation smoothAnimation = this.TD.get(text);
            font.c(task2, text, 7.0F, floatValue + 7.0F, floatValue6 + value3 * 17.0F + 8.5F - font.b(text, 7.0F) / 2.0F + 0.5F, -1);
            font2.c(
               task3,
               "\ue5ca",
               7.0F,
               floatValue + floatValue3 - 8.5F - 4.0F,
               floatValue6 + value3 * 17.0F + 8.5F - font2.M(7.0F) / 2.0F + 1.0F,
               new Color(this.getAccentColor()).cs(Math.min(animation.EE(), 1.0F - smoothAnimation.Ey())).getRGB()
            );
            font2.c(
               task3,
               "\ue92b",
               8.0F,
               floatValue + floatValue3 - 8.5F - 4.0F,
               floatValue6 + value3 * 17.0F + 8.5F - font2.M(7.0F) / 2.0F + 0.5F,
               new Color(-1096636).cs(smoothAnimation.Ey()).getRGB()
            );
            if (text.equals(this.TE.getValue()) && this.TF != value3) {
               if (this.TF != -1) {
                  Animation animation2 = this.TA.get(this.TF);
                  animation2.cw(1.0F);
               }

               this.TF = value3;
               Animation animation3 = this.TA.get(value3);
               animation3.cw(0.0F);
            }

            if (animation.EB() && animation.EE() == 1.0F && this.TF != value3) {
               animation.cw(1.0F);
            }

            boolean flag2 = this.isInside(value, value2, floatValue, floatValue6 + value3 * 17.0F - 0.5F, floatValue3, 18.0F);
            smoothAnimation.d(flag2 ? 1.0F : 0.0F, 0.4F);
            if (flag2) {
               if (this.TG == -1) {
                  this.TB.bK(value3);
               }

               this.TG = value3;
               flag = true;
            }
         }
      }

      if (!flag) {
         this.TG = -1;
      }

      if (this.St) {
         task.a(RoundedRect.a(floatValue - 0.5F, floatValue6 + this.TB.Ey() * 17.0F, floatValue3 + 1.0F, 17.0F, 3.0F, new Color(-12500671).cs(this.TC.Ey() * 0.25F).getRGB()));
      }

      if (this.TG != -1) {
         this.TB.d(this.TG, 0.4F);
      }

      this.TC.d(this.TG != -1 ? 1.0F : 0.0F, 0.4F);
      task.a(stencilUniforms);
      task2.a(stencilUniforms);
      task3.a(stencilUniforms);
      task.render();
      task2.render();
      task3.render();

      for (Integer integerValue : this.TA.keySet()) {
         Animation animation4 = this.TA.get(integerValue);
         String text2 = this.TE.getAvailableValues().get(integerValue);
         animation4.a(0.0F, 1.0F, this.TE.getValue().equals(text2));
      }
   }

   private void o(float floatValue, float floatValue2) {
      float floatValue3 = this.width() - 16.0F;
      Font font = MoonClient.getInstance().getMsdfFonts().a(FontType.INTER_MEDIUM);
      RenderTask task = RenderTask.tf().b(ShaderType.ROUNDED_RECTANGLE).tm();
      RenderTask task2 = RenderTask.tf().b(ShaderType.MSDF).b(font).tm();
      RenderTask task3 = RenderTask.tf().b(ShaderType.MSDF).b(font).tm();
      StencilUniforms stencilUniforms = StencilUniforms.d(floatValue + 4.0F, floatValue2 + 1.0F + font.M(7.0F), floatValue3 - 8.0F, 17.0F);
      task.a(RoundedRect.a(floatValue - 0.5F, floatValue2 + 1.0F + font.M(7.0F), floatValue3 + 1.0F, 17.0F, 3.0F, 1342177280));
      float floatValue4 = font.a(this.TI, 7.0F);
      float floatValue5 = floatValue4 - floatValue3 + 28.0F;
      font.c(task2, this.TE.displayName(), 7.0F, floatValue, floatValue2, -1);
      font.c(task3, this.TI, 7.0F, floatValue + 4.0F + (floatValue5 > 0.0F ? -floatValue5 : 0.0F), floatValue2 + 1.0F + font.M(7.0F) + 8.5F - font.M(7.0F) / 2.0F + 0.5F, -1);
      if (this.TK) {
         float floatValue6 = Math.min(floatValue4 + 4.0F, floatValue3 - 24.0F);
         task.a(RoundedRect.a(floatValue + 2.0F, floatValue2 + 3.0F + font.M(7.0F), floatValue6, 13.0F, 2.0F, 1354480571));
      }

      if (System.currentTimeMillis() - this.TL > 500L) {
         this.TJ = !this.TJ;
         this.TL = System.currentTimeMillis();
      }

      float floatValue7 = floatValue4 + 4.0F;
      float floatValue8 = floatValue4 - floatValue3 + 28.0F;
      if (floatValue8 > 0.0F) {
         floatValue7 -= floatValue8;
      }

      if (this.TJ) {
         task.a(RoundedRect.a(floatValue + floatValue7, floatValue2 + 4.0F + font.M(7.0F), 2.0F, 11.0F, 0.5F, -1));
      }

      task.render();
      task2.render();
      task3.a(stencilUniforms);
      task3.render();
   }

   @Override
   public void mouseClicked(int value, int value2, int value3) {
      float floatValue = this.x() + 8.0F;
      float floatValue2 = this.y() + 4.5F;
      float floatValue3 = this.width() - 16.0F;
      Font font = MoonClient.getInstance().getMsdfFonts().a(FontType.INTER_MEDIUM);
      Font font2 = MoonClient.getInstance().getMsdfFonts().a(FontType.MATERIAL_ICONS);
      if (this.TM) {
         this.TM = false;
      } else {
         float floatValue4 = floatValue + floatValue3 - 22.0F;
         float floatValue5 = floatValue2 + 15.0F;
         Font font3 = MoonClient.getInstance().getMsdfFonts().a(FontType.MATERIAL_ICONS);
         float floatValue6 = 8.25F;
         String text = "\ue147";
         float floatValue7 = font3.a(text, floatValue6);
         float floatValue8 = font3.b(text, floatValue6);
         boolean flag = this.isInside(value, value2, floatValue4, floatValue5, floatValue7, floatValue8);
         if (flag) {
            this.TN = true;
            this.TH = true;
            this.TI = "";
            if (!this.St) {
               this.Tw.cw(0.0F);
            }

            this.St = true;
         } else {
            if (this.isInside(value, value2, floatValue - 0.5F, floatValue2 + 3.0F + font.M(7.0F), floatValue3 + 1.0F, 17.0F) && !this.TH) {
               this.Tw.cw(this.St ? 1.0F : 0.0F);
               this.St = !this.St;
            }

            if (this.St) {
               float floatValue9 = floatValue2 + 29.0F;
               List list = this.TE.getAvailableValues();

               for (int value4 = 0; value4 < list.size(); value4++) {
                  String text2 = (String)list.get(value4);
                  float floatValue10 = floatValue9 + value4 * 17.0F;
                  String text3 = "\ue92b";
                  float floatValue11 = font2.a(text3, 8.0F);
                  float floatValue12 = font2.b(text3, 8.0F) - 6.0F;
                  if (this.isInside(value, value2, floatValue + floatValue3 - 8.5F - 4.0F, floatValue9 + value4 * 17.0F + 8.5F - font2.M(7.0F) / 2.0F + 0.5F, floatValue11, floatValue12)) {
                     boolean flag2 = text2.equals(this.TE.getValue());
                     if (list.size() == 1) {
                        MoonClient.getInstance()
                           .getNotifications()
                           .a(Notification.rK().ar("Settings").as("You cannot delete the last list element!").j(2000L).a(NotificationType.ERROR).rT());
                        return;
                     }

                     this.TD.remove(text2);
                     list.remove(value4);
                     if (flag2) {
                        this.TE.setValue((String)list.get(0));
                     }

                     this.TF = 0;
                     break;
                  }

                  if (this.isInside(value, value2, floatValue - 0.5F, floatValue10, floatValue3 + 1.0F, 17.0F) && value3 == 0) {
                     this.TE.setValue(this.c(list.get(value4)));
                     break;
                  }
               }
            }

            super.mouseClicked(value, value2, value3);
         }
      }
   }

   @Override
   public void keyTyped(char character, int value) {
      if (this.TH) {
         if (aF(value)) {
            d.er(false);
            this.TK = true;
            return;
         }

         if (value == 14) {
            if (!this.TE.getValue().isEmpty()) {
               d.er(true);
               this.TI = this.TK ? "" : this.TI.substring(0, Math.max(this.TI.length() - 1, 0));
               this.TK = false;
            }

            return;
         }

         if (ChatAllowedCharacters.isAllowedCharacter(character)) {
            if (this.TK) {
               this.TI = "";
               this.TK = false;
            }

            this.TI = this.TI + character;
         }

         d.er(false);
      }
   }

   public static boolean aF(int value) {
      return value == 30 && GuiScreen.isCtrlKeyDown() && !GuiScreen.isShiftKeyDown() && !GuiScreen.isAltKeyDown();
   }

   @Override
   public boolean isCapturingInput() {
      return this.TH;
   }

   @Override
   public boolean qL() {
      return this.TE.isVisible();
   }

   @Override
   public Setting AU() {
      return this.TE;
   }

   private void Be() {
      if (this.TA.size() != this.TE.getAvailableValues().size()) {
         this.Bf();
      }
   }

   private void Bf() {
      this.TA.clear();

      for (int value = 0; value < this.TE.getAvailableValues().size(); value++) {
         this.TA.put(value, new Animation(200L, Easing.EASE_IN_OUT_CUBIC));
      }

      for (Integer integerValue : this.TA.keySet()) {
         Animation animation = this.TA.get(integerValue);
         String text = this.TE.getAvailableValues().get(integerValue);
         boolean flag = this.TE.getValue().equals(text);
         animation.a(0.0F, 1.0F, !flag);
         animation.EH();
      }
   }
}
