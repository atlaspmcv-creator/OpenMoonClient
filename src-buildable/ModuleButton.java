import java.util.ArrayList;
import java.util.List;
import lombok.Generated;
import net.minecraft.client.gui.ScaledResolution;
import org.lwjgl.input.d;
import org.lwjgl.opengl.GL11;

public class ModuleButton extends ClickGuiElement implements Expandable {
   public static final float Si = 23.0F;
   private static final float Sj = 8.25F;
   private static final float Sk = 5.75F;
   private static final long Sl = 450L;
   private final Animation Sm = new Animation(200L, Easing.EASE_IN_OUT_CUBIC);
   private final Animation Sn = new Animation(150L, Easing.EASE_IN_SINE_OUT);
   private final SmoothAnimation So = new SmoothAnimation();
   private final List<SettingComponent> Sp = new ArrayList<>();
   private final CategoryPanel Sq;
   private final Module Sr;
   private boolean Ss;
   private boolean St;
   private boolean An;
   private boolean Su;
   private ModuleTooltip Sv;
   private long Sw;
   private boolean Sx;
   private boolean Sy;

   public ModuleButton(CategoryPanel categoryPanel, Module module2, float floatValue, float floatValue2, float floatValue3, float floatValue4) {
      super(floatValue, floatValue2, floatValue3, floatValue4);
      this.Sq = categoryPanel;
      this.Sr = module2;
      this.Sm.EH();
      this.Sn.EH();
   }

   @Override
   public void init() {
      float floatValue = this.y() + 23.0F;
      boolean flag = this.Sp.stream().anyMatch(settingComponent -> "hide-in-arraylist".equals(settingComponent.AU().getId()));
      if (!flag) {
         BooleanSetting booleanSetting = BooleanSetting.builder("hide-in-arraylist")
            .defaultValue("Hide in ArrayList", this.module().isHidden())
            .tooltip("Hide from the ArrayList")
            .onChange((booleanValue, booleanValue2) -> this.module().setHidden(booleanValue2))
            .build();
         SettingComponent settingComponent2 = SettingWidgetFactory.a(this, booleanSetting, this.x(), floatValue, this.width());
         if (settingComponent2 != null) {
            this.Sp.add(settingComponent2);
            floatValue += settingComponent2.Bi();
         }
      }

      for (Setting setting : this.module().getSettings()) {
         if (!setting.isGrouped()) {
            SettingComponent settingComponent3 = SettingWidgetFactory.a(this, setting, this.x(), floatValue, this.width());
            if (settingComponent3 != null) {
               this.Sp.add(settingComponent3);
               floatValue += settingComponent3.Bi();
            }
         }
      }

      this.Sv = new ModuleTooltip(this);
      this.Sm.EH();
      super.init();
   }

   @Override
   public void renderShadow(int value, int value2) {
      if (!this.Sy) {
         float floatValue = this.Sm.EE();
         String text = this.Sr.fancyName();
         Font font = MoonClient.getInstance().getMsdfFonts().a(FontType.INTER_MEDIUM);
         RenderTask task = RenderTask.tf().b(ShaderType.MSDF).b(font).tm();
         font.c(task, text, 8.25F, this.bD(floatValue), TextUtil.a(font, 8.25F, this.y() + 11.5F), GuiColors.a(-16777216, floatValue * 0.5F));
         task.render();
         ScaledResolution scaledResolution = ScaledResolutionManager.getScaledResolution();
         float floatValue2 = scaledResolution.getScaledHeight();

         for (SettingComponent settingComponent : this.Sp) {
            if (settingComponent.Bg() > 0.0F || settingComponent.qL() && settingComponent.Bg() > 0.0F) {
               float floatValue3 = ClickGuiState.RF;
               float floatValue4 = settingComponent.y() / floatValue2 * (floatValue3 - settingComponent.Bg() * floatValue3);
               if (!this.isLowQuality()) {
                  RenderTransform.X(settingComponent.Bg());
                  RenderTransform.sI();
                  RenderTransform.e(floatValue3, settingComponent.Bg() * floatValue3, 1.0F);
                  RenderTransform.f(0.0F, floatValue4, 0.0F);
               }

               settingComponent.renderShadow(value, value2);
               if (!this.isLowQuality()) {
                  RenderTransform.sL();
                  RenderTransform.sI();
                  RenderTransform.e(floatValue3, floatValue3, 1.0F);
                  RenderTransform.sJ();
               }
            }
         }

         super.renderShadow(value, value2);
      }
   }

   @Override
   public void renderHighlight(int value, int value2) {
      if (this.Sy) {
         this.setHeight(0.0F);
      } else {
         ScaledResolution scaledResolution = ScaledResolutionManager.getScaledResolution();
         float floatValue = scaledResolution.getScaledHeight();
         this.AI();

         for (SettingComponent settingComponent : this.Sp) {
            if (settingComponent.Bg() > 0.0F || settingComponent.qL() && settingComponent.Bg() > 0.0F) {
               float floatValue2 = ClickGuiState.RF;
               float floatValue3 = settingComponent.y() / floatValue * (floatValue2 - settingComponent.Bg() * floatValue2);
               if (!this.isLowQuality()) {
                  RenderTransform.X(settingComponent.Bg());
                  RenderTransform.sI();
                  RenderTransform.e(floatValue2, settingComponent.Bg() * floatValue2, 1.0F);
                  RenderTransform.f(0.0F, floatValue3, 0.0F);
               }

               settingComponent.renderHighlight(value, value2);
               if (!this.isLowQuality()) {
                  RenderTransform.sL();
                  RenderTransform.sI();
                  RenderTransform.e(floatValue2, floatValue2, 1.0F);
                  RenderTransform.sJ();
               }
            }

            settingComponent.jy();
         }

         this.setHeight(23.0F + this.AH());
         super.renderHighlight(value, value2);
      }
   }

   @Override
   public void render(int value, int value2) {
      if (this.Sy) {
         this.Su = false;
         this.Sw = 0L;
      } else {
         String text = this.Sr.fancyName();
         Font font = MoonClient.getInstance().getMsdfFonts().a(FontType.INTER_MEDIUM);
         Font font2 = MoonClient.getInstance().getMsdfFonts().a(FontType.INTER_SEMI_BOLD);
         float floatValue = this.Sm.EE();
         int value3 = this.getAccentColor();
         RenderTask task = RenderTask.tf().b(ShaderType.RECTANGLE).tm();
         RenderTask task2 = RenderTask.tf().b(ShaderType.ROUNDED_RECTANGLE).tm();
         RenderTask task3 = RenderTask.tf().b(ShaderType.MSDF).b(font).tm();
         RenderTask task4 = RenderTask.tf().b(ShaderType.MSDF).b(font2).tm();
         boolean flag = this.isInside(value, value2, this.x(), this.y(), this.width(), 23.0F) && this.Sq.J(value, value2);
         this.So.d(!flag && !this.Sx ? 0.0F : 1.0F, 0.35F);
         float floatValue2 = this.So.Ey();
         if (this.height() > 23.5F) {
            task.a(Rect.b(this.x(), this.y() + 23.0F, this.width(), this.height() - 23.0F, 704643072));
         }

         if (floatValue > 0.01F) {
            RenderTask task5 = RenderTask.tf().b(ShaderType.GRADIENT).tm();
            task5.a(GradientRect.a(this.x(), this.y(), this.width(), 23.0F, GuiColors.a(value3, 0.42F * floatValue), GuiColors.a(value3, 0.08F * floatValue), false));
            task.render();
            task = RenderTask.tf().b(ShaderType.RECTANGLE).tm();
            task5.render();
         }

         task.a(Rect.b(this.x(), this.y(), this.width(), 23.0F, GuiColors.a(-1, 0.06F * floatValue2)));
         int value4 = GuiColors.d(-6052957, -1, Math.max(floatValue, floatValue2 * 0.6F));
         font.c(task3, text, 8.25F, this.bD(floatValue), TextUtil.a(font, 8.25F, this.y() + 11.5F), value4);
         long longValue = System.currentTimeMillis();
         if (!flag || this.Sx) {
            this.Sw = 0L;
         } else if (this.Sw == 0L) {
            this.Sw = longValue;
         }

         this.Su = this.Sw != 0L && longValue - this.Sw >= 450L;
         if (this.Su) {
            this.getClickGui().kL().a(new TooltipRequest(this.Sv, value, value2));
         }

         boolean flag2 = this.Sp.stream().anyMatch(SettingComponent::qL);
         float floatValue3 = flag2 ? 19.0F : 8.0F;
         String text2 = this.Sx ? "Press a key..." : this.AG();
         if (!text2.isEmpty()) {
            float floatValue4 = font2.a(text2, 5.75F);
            float floatValue5 = 11.0F;
            float floatValue6 = floatValue4 + 8.0F;
            float floatValue7 = this.x() + this.width() - floatValue3 - floatValue6;
            float floatValue8 = this.y() + 11.5F - floatValue5 / 2.0F;
            int value5 = this.Sx ? GuiColors.a(value3, 0.35F + 0.15F * (float)Math.sin(longValue / 150.0)) : 1073741824;
            task2.a(RoundedRect.a(floatValue7, floatValue8, floatValue6, floatValue5, 3.0F, value5));
            font2.c(task4, text2, 5.75F, floatValue7 + 4.0F, TextUtil.a(font2, 5.75F, floatValue8 + floatValue5 / 2.0F), this.Sx ? -1 : GuiColors.a(-2039584, 0.85F));
         }

         task.render();
         task2.render();
         task3.render();
         task4.render();
         if (flag2) {
            float floatValue9 = 5.0F;
            float floatValue10 = -90.0F * this.Sn.EE();
            RenderTask task6 = RenderTask.tf().b(ShaderType.TRIANGLE).tm();
            org.lwjgl.util.vector.k k = new org.lwjgl.util.vector.k(this.x() + this.width() - 10.5F, this.y() + 11.5F);
            org.lwjgl.util.vector.k k2 = new org.lwjgl.util.vector.k(k.x + floatValue9 / 2.0F, k.y + floatValue9 / 2.0F);
            org.lwjgl.util.vector.k k3 = new org.lwjgl.util.vector.k(k.x - floatValue9 / 2.0F, k.y + floatValue9 / 2.0F);
            org.lwjgl.util.vector.k k4 = new org.lwjgl.util.vector.k(k.x, k.y - floatValue9 / 2.0F);
            org.lwjgl.util.vector.k k5 = this.a(k, k4, 180.0F + floatValue10);
            org.lwjgl.util.vector.k k6 = this.a(k, k3, 180.0F + floatValue10);
            org.lwjgl.util.vector.k k7 = this.a(k, k2, 180.0F + floatValue10);
            float floatValue11 = 0.35F + 0.65F * Math.max(Math.max(floatValue2, this.Sn.EE()), floatValue);
            task6.a(Triangle.create(k5.x, k5.y, k6.x, k6.y, k7.x, k7.y, GuiColors.a(-1, floatValue11)));
            GL11.glEnable(2881);
            task6.render();
            GL11.glDisable(2881);
         }

         if (this.Sr.isEnabled() != this.Ss) {
            this.Sm.cw(this.Ss ? 1.0F : 0.0F);
            this.Ss = this.Sr.isEnabled();
         }

         this.Sm.a(0.0F, 1.0F, this.Ss);
         ScaledResolution scaledResolution = ScaledResolutionManager.getScaledResolution();
         float floatValue12 = scaledResolution.getScaledHeight();
         this.AI();

         for (SettingComponent settingComponent : this.Sp) {
            if (settingComponent.Bg() > 0.0F || settingComponent.qL() && settingComponent.Bg() > 0.0F) {
               float floatValue13 = ClickGuiState.RF;
               float floatValue14 = settingComponent.y() / floatValue12 * (floatValue13 - settingComponent.Bg() * floatValue13);
               if (!this.isLowQuality()) {
                  RenderTransform.X(settingComponent.Bg());
                  RenderTransform.sI();
                  RenderTransform.e(floatValue13, settingComponent.Bg() * floatValue13, 1.0F);
                  RenderTransform.f(0.0F, floatValue14, 0.0F);
               }

               settingComponent.render(value, value2);
               if (!this.isLowQuality()) {
                  RenderTransform.sL();
                  RenderTransform.sI();
                  RenderTransform.e(floatValue13, floatValue13, 1.0F);
                  RenderTransform.sJ();
               }
            }
         }

         if (this.An != (this.St && flag2)) {
            this.Sn.cw(this.St && flag2 ? 1.0F : 0.0F);
            this.An = this.St && flag2;
         }

         this.Sn.a(0.0F, 1.0F, this.St && flag2);
         super.render(value, value2);
      }
   }

   @Override
   public void mouseClicked(int value, int value2, int value3) {
      if (!this.Sy) {
         boolean flag = this.isInside(value, value2, this.x(), this.y(), this.width(), 23.0F);
         if (this.Sx) {
            this.Sx = false;
            if (value3 >= 3) {
               this.Sr.setKey(value3);
               this.Sr.setInputSource(InputSource.MOUSE);
               return;
            }

            if (flag) {
               return;
            }
         }

         if (flag) {
            switch (value3) {
               case 0:
                  if (this.Sr.getClass() != ClickGUI.class) {
                     this.Sr.toggle();
                  }
                  break;
               case 1:
                  this.St = !this.St;
                  break;
               case 2:
                  this.Sx = true;
            }
         }

         if (this.St) {
            for (SettingComponent settingComponent : this.Sp) {
               if (settingComponent.qL()) {
                  settingComponent.mouseClicked(value, value2, value3);
               }
            }
         }

         super.mouseClicked(value, value2, value3);
      }
   }

   @Override
   public void mouseReleased(int value, int value2, int value3) {
      if (this.St) {
         for (SettingComponent settingComponent : this.Sp) {
            if (settingComponent.qL()) {
               settingComponent.mouseReleased(value, value2, value3);
            }
         }
      }

      super.mouseReleased(value, value2, value3);
   }

   @Override
   public void keyTyped(char character, int value) {
      if (this.Sx) {
         this.Sx = false;
         if (value == 211 || value == 14) {
            this.Sr.setKey(Integer.MIN_VALUE);
            this.Sr.setInputSource(InputSource.KEYBOARD);
         } else if (value > 0 && value != 1) {
            this.Sr.setKey(value);
            this.Sr.setInputSource(InputSource.KEYBOARD);
         }
      } else {
         if (this.St) {
            for (SettingComponent settingComponent : this.Sp) {
               if (settingComponent.qL()) {
                  settingComponent.keyTyped(character, value);
               }
            }
         }

         super.keyTyped(character, value);
      }
   }

   @Override
   public boolean isCapturingInput() {
      return this.Sx ? true : this.St && this.Sp.stream().anyMatch(settingComponent -> settingComponent.qL() && settingComponent.isCapturingInput());
   }

   public boolean bP(String text) {
      boolean flag = text.isEmpty() || this.Sr.fancyName().toLowerCase().contains(text) || this.Sr.name().toLowerCase().contains(text);
      this.Sy = !flag;
      if (this.Sy) {
         this.Sx = false;
         this.setHeight(0.0F);
      }

      return flag;
   }

   @Override
   public boolean isExpanded() {
      return this.St;
   }

   private String AG() {
      int value = this.Sr.getKey();
      if (value == Integer.MIN_VALUE) {
         return "";
      }

      if (this.Sr.getInputSource() == InputSource.MOUSE) {
         return "MB" + (value + 1);
      }

      String text = d.kS(value);
      return text != null && !text.equals("NONE") ? text : "";
   }

   private float bD(float floatValue) {
      return this.x() + 8.0F;
   }

   private float AH() {
      float floatValue = 0.0F;

      for (SettingComponent settingComponent : this.Sp) {
         floatValue += settingComponent.height();
      }

      return floatValue + 5.0F * this.Sn.EE();
   }

   private void AI() {
      float floatValue = this.y() + 23.0F;

      for (SettingComponent settingComponent : this.Sp) {
         settingComponent.setX(this.x());
         settingComponent.setY(floatValue);
         floatValue += settingComponent.height();
      }
   }

   private org.lwjgl.util.vector.k a(org.lwjgl.util.vector.k k, org.lwjgl.util.vector.k k2, float floatValue) {
      double doubleValue = Math.toRadians(floatValue);
      float floatValue2 = (float)Math.cos(doubleValue);
      float floatValue3 = (float)Math.sin(doubleValue);
      return new org.lwjgl.util.vector.k(
         k.x + (k2.x - k.x) * floatValue2 - (k2.y - k.y) * floatValue3, k.y + (k2.x - k.x) * floatValue3 + (k2.y - k.y) * floatValue2
      );
   }

   @Generated
   public Animation AJ() {
      return this.Sm;
   }

   @Generated
   public Animation AK() {
      return this.Sn;
   }

   @Generated
   public SmoothAnimation AL() {
      return this.So;
   }

   @Generated
   public List<SettingComponent> yB() {
      return this.Sp;
   }

   @Generated
   public CategoryPanel AM() {
      return this.Sq;
   }

   @Generated
   public Module module() {
      return this.Sr;
   }

   @Generated
   public boolean AN() {
      return this.Ss;
   }

   @Generated
   public boolean AO() {
      return this.An;
   }

   @Generated
   public ModuleTooltip AP() {
      return this.Sv;
   }

   @Generated
   public long AQ() {
      return this.Sw;
   }

   @Generated
   public boolean AR() {
      return this.Sx;
   }

   @Generated
   public boolean AS() {
      return this.Sy;
   }

   @Generated
   public boolean AT() {
      return this.Su;
   }
}
