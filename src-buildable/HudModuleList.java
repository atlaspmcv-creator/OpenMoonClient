import com.moon.events.subscription.Subscribe;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import lombok.Generated;
import net.minecraft.client.gui.ScaledResolution;

public class HudModuleList implements HudComponent {
   private static final float zB = 3.5F;
   private final List<Module> zC = new CopyOnWriteArrayList<>();
   private final List<Module> zD = new CopyOnWriteArrayList<>();
   private final Map<Module, Integer> zE = new HashMap<>();
   private long zF = System.currentTimeMillis();
   private float bottom;
   private HUD pr = null;

   @Subscribe
   public void a(ModuleListEvent moduleListEvent) {
      for (Module module : MoonClient.getInstance().getModuleManager().getByCategory(moduleListEvent.getCategory())) {
         if (module.isEnabled() && !module.isHidden()) {
            boolean flag = !moduleListEvent.isEnabled();
            if (flag) {
               this.zD.add(module);
            } else {
               this.zC.add(module);
               module.getAnimation().cw(0.0F);
            }
         }
      }
   }

   @Subscribe
   public void a(ModuleToggleEvent moduleToggleEvent) {
      this.eo();
      Module module = moduleToggleEvent.module();
      if (!(module instanceof ClickGUI)) {
         if (!module.isHidden()) {
            if (moduleToggleEvent.isEnabled() && !this.zC.contains(module)) {
               if (this.pr.nd().isSelected(module.getCategory())) {
                  this.zC.add(module);
                  module.getAnimation().cw(0.0F);
               }
            } else {
               module.getAnimation().cw(module.getAnimation().EE());
            }

            this.rj();
         }
      }
   }

   @Subscribe
   public void a(ModuleHiddenEvent moduleHiddenEvent) {
      this.eo();
      Module module = moduleHiddenEvent.module();
      if (!(module instanceof ClickGUI)) {
         if (!moduleHiddenEvent.isHidden() && moduleHiddenEvent.wasHidden() && !this.zC.contains(module)) {
            if (this.pr.nd().isSelected(module.getCategory())) {
               this.zC.add(module);
               module.getAnimation().cw(0.0F);
            }
         } else if (moduleHiddenEvent.isHidden()) {
            this.zD.add(module);
         }

         this.rj();
      }
   }

   @Subscribe
   public void a(ArraylistUpdateEvent arraylistUpdateEvent) {
      this.eo();
      this.rj();
   }

   @Subscribe
   public void a(ModuleSuffixEvent moduleSuffixEvent) {
      this.eo();
      this.rj();
   }

   private void rj() {
      this.zC.sort(Comparator.comparingDouble(module -> -this.a(this.f(module) + this.e(module), this.pr.nf().getValue())));
      this.pr.x(true);
   }

   @Override
   public void e(RenderTask task) {
      this.eo();
   }

   @Override
   public void f(RenderTask task) {
      this.eo();
      if (this.pr.nc().getValue()) {
         if (System.currentTimeMillis() - this.zF < 250L) {
            this.pr.x(true);
         }

         this.b(task, false);
      }
   }

   @Override
   public void g(RenderTask task) {
      this.eo();
      if (this.pr.nc().getValue()) {
         this.b(task, true);
      }
   }

   @Override
   public void h(RenderTask task) {
      this.eo();
      if (this.pr.nc().getValue()) {
         if (this.pr.ne().getValue()) {
            Font font = this.pr.nb().getValue().supplier().get();
            ScaledResolution scaledResolution = ScaledResolutionManager.getScaledResolution();
            scaledResolution.dd(1.0F / this.pr.kg().getValue());
            float floatValue = 0.0F;
            int value = 0;
            float floatValue2 = this.pr.nx().getValue() && this.pr.ny().getValue() == HUD.SidebarStyle.RIGHT ? 1.0F : 0.0F;

            for (Module module : this.zC) {
               int value2 = this.pr.nF().getValue();
               float floatValue3 = scaledResolution.getScaledWidth() - module.getX() - this.pr.nH().getValue() - floatValue2 - value2 + 0.5F;
               float floatValue4 = floatValue + value2 + this.pr.nG().getValue().intValue() / 2.0F - 0.5F;
               String text = this.e(module);
               this.zE.computeIfAbsent(module, module2 -> (Integer)module.getSetting("individual-module-color").getValue());
               int value3 = this.zE.get(module);
               int value4 = HudColors.qX() == HUD.TextColorMode.INDIVIDUAL ? value3 : this.N(value * HudColors.qY());
               String text2 = this.f(module);
               if (!this.pr.ng().getValue()) {
                  font.a(task, text2, this.pr.nf().getValue(), floatValue3, floatValue4 + 0.5F, value4, true);
                  if (!text.isEmpty()) {
                     font.a(this.pr.on(), text, this.pr.nf().getValue(), floatValue3 + font.a(text2, this.pr.nf().getValue()), floatValue4 + 0.5F, -1, true);
                  }
               } else {
                  font.a(this.pr.on(), text2, this.pr.nf().getValue(), floatValue3 + 0.5F, floatValue4 + 1.0F, Integer.MIN_VALUE, false);
                  font.a(task, text2, this.pr.nf().getValue(), floatValue3, floatValue4 + 0.5F, value4, false);
                  if (!text.isEmpty()) {
                     font.b(this.pr.on(), text, this.pr.nf().getValue(), floatValue3 + font.a(text2, this.pr.nf().getValue()), floatValue4 + 0.5F, -1);
                  }
               }

               floatValue += module.getY();
               value++;
            }

            scaledResolution.si();

            for (Module module3 : this.zD) {
               this.zC.remove(module3);
            }

            this.zD.clear();
         }
      }
   }

   @Override
   public void qJ() {
      this.eo();
      if (this.pr.nc().getValue()) {
         if (!this.pr.ne().getValue()) {
            ScaledResolution scaledResolution = ScaledResolutionManager.getScaledResolution();
            scaledResolution.dd(1.0F / this.pr.kg().getValue());
            float floatValue = 0.0F;
            int value = 0;
            float floatValue2 = this.pr.nx().getValue() && this.pr.ny().getValue() == HUD.SidebarStyle.RIGHT ? 1.0F : 0.0F;

            for (Module module : this.zC) {
               int value2 = this.pr.nF().getValue();
               float floatValue3 = scaledResolution.getScaledWidth() - module.getX() - this.pr.nH().getValue() - floatValue2 - value2 + 0.5F;
               float floatValue4 = floatValue + value2 + this.pr.nG().getValue().intValue() / 2.0F;
               String text = this.e(module);
               this.zE.computeIfAbsent(module, module2 -> (Integer)module.getSetting("individual-module-color").getValue());
               int value3 = this.zE.get(module);
               int value4 = HudColors.qX() == HUD.TextColorMode.INDIVIDUAL ? value3 : this.N(value * HudColors.qY());
               String text2 = this.f(module);
               if (!this.pr.ng().getValue()) {
                  yM.fontRendererObj.b(text2 + text, floatValue3, floatValue4 + 0.5F, value4);
               } else {
                  yM.fontRendererObj.drawStringWithShadow(text2 + text, floatValue3, floatValue4 + 0.5F, value4);
               }

               floatValue += module.getY();
               value++;
            }

            scaledResolution.si();

            for (Module module3 : this.zD) {
               this.zC.remove(module3);
            }

            this.zD.clear();
         }
      }
   }

   private void b(RenderTask task, boolean flag) {
      if (!this.pr.nc().getValue()) {
         this.bottom = 0.0F;
      } else {
         ScaledResolution scaledResolution = ScaledResolutionManager.getScaledResolution();
         float floatValue = 1.0F / (scaledResolution.getScaleFactor() * this.pr.kg().getValue());
         scaledResolution.dd(1.0F / this.pr.kg().getValue());
         boolean flag2 = this.pr.nx().getValue();
         HUD.SidebarStyle sidebarStyle = this.pr.ny().getValue();
         float floatValue2 = flag2 && sidebarStyle == HUD.SidebarStyle.RIGHT ? 1.0F : 0.0F;
         float floatValue3 = this.pr.nH().getValue();
         int value = this.pr.nF().getValue();
         float floatValue4 = scaledResolution.getScaledWidth();
         float floatValue5 = -floatValue3 - floatValue2 - value;
         ArrayList list = new ArrayList(this.zC.size());
         float floatValue6 = 2.5F;
         float floatValue7 = 0.0F;

         for (Module module : this.zC) {
            if (!module.getAnimation().EB()) {
               this.zF = System.currentTimeMillis();
            }

            if (!module.isEnabled() && module.getAnimation().EB() && !this.zD.contains(module)) {
               this.zD.add(module);
            }

            if (!flag) {
               module.getAnimation().a(0.0F, 1.0F, module.isEnabled());
            }

            float floatValue8 = (float)MathUtil.round(module.getAnimation().EE(), 2);
            String text = this.f(module) + this.e(module);
            float floatValue9 = this.a(text, this.pr.nf().getValue());
            float floatValue10 = this.M(this.pr.nf().getValue());
            module.setX(floatValue9 * floatValue8);
            module.setY((floatValue10 + this.pr.nG().getValue().intValue()) * Math.clamp(floatValue8, 0.0F, 1.0F));
            float floatValue11 = floatValue4 - module.getX() + floatValue5 + 1.0F;
            float floatValue12 = floatValue6 + value;
            float floatValue13 = floatValue12 - 3.5F + 0.5F;
            list.add(
               new HudModuleList.Entry(
                  module, floatValue11, floatValue12, floatValue9, g(floatValue11 - floatValue3 + 0.5F, floatValue), g(floatValue13, floatValue), g(floatValue11 + floatValue9 + floatValue3 - 0.5F, floatValue), g(floatValue13 + module.getY(), floatValue)
               )
            );
            floatValue6 += module.getY();
            if (module.isEnabled()) {
               floatValue7 += floatValue10 + this.pr.nG().getValue().intValue();
            }
         }

         float floatValue14 = this.pr.nu().getValue() ? this.pr.nv().getValue() : 0.0F;
         float floatValue15 = flag2 && sidebarStyle == HUD.SidebarStyle.LEFT ? 0.0F : floatValue14;
         float floatValue16 = flag2 && sidebarStyle == HUD.SidebarStyle.RIGHT ? 0.0F : floatValue14;
         float floatValue17 = this.pr.nz().getValue();
         float floatValue18 = flag2 && sidebarStyle == HUD.SidebarStyle.OUTLINE ? floatValue17 : 0.0F;
         this.bottom = floatValue7 <= 0.0F ? 0.0F : (2.5F + value - 3.5F + 0.5F + floatValue7 + floatValue18) * this.pr.kg().getValue();

         for (int value2 = 0; value2 < list.size(); value2++) {
            HudModuleList.Entry entry = (HudModuleList.Entry)list.get(value2);
            HudModuleList.Entry entry2 = value2 > 0 ? (HudModuleList.Entry)list.get(value2 - 1) : null;
            HudModuleList.Entry entry3 = value2 < list.size() - 1 ? (HudModuleList.Entry)list.get(value2 + 1) : null;
            float floatValue19 = a(floatValue15, entry, entry2, true);
            float floatValue20 = a(floatValue16, entry, entry2, false);
            float floatValue21 = a(floatValue15, entry, entry3, true);
            float floatValue22 = a(floatValue16, entry, entry3, false);
            int value3 = this.N(value2 * HudColors.qY());
            if (this.pr.nq().getValue()) {
               if (flag) {
                  int value4 = this.pr.nt().getValue() ? value3 : java.awt.Color.BLACK.getRGB();
                  this.a(
                     task,
                     entry,
                     entry2 != null && !(entry2.left() > entry.left()) ? 0.0F : floatValue19,
                     entry2 != null && !(entry2.right() < entry.right()) ? 0.0F : floatValue20,
                     entry3 != null && !(entry3.left() > entry.left()) ? 0.0F : floatValue21,
                     entry3 != null && !(entry3.right() < entry.right()) ? 0.0F : floatValue22,
                     value4
                  );
                  this.pr.ok().a(this.a(entry, entry2, entry3, floatValue19, floatValue20, floatValue21, floatValue22, 0.0F, floatValue18, value4));
               } else {
                  int value5 = new Color(this.pr.nr().getValue()).cs(this.pr.ns().getValue().intValue() / 255.0F).getRGB();
                  this.pr.om().a(this.a(entry, entry2, entry3, floatValue19, floatValue20, floatValue21, floatValue22, 0.0F, floatValue18, value5));
               }
            }

            if (flag2 && !flag) {
               Module module2 = entry.module();
               this.zE.computeIfAbsent(module2, module3 -> (Integer)module2.getSetting("individual-module-color").getValue());
               int value6 = this.zE.get(module2);
               int value7 = HudColors.qX() == HUD.TextColorMode.INDIVIDUAL ? value6 : value3;
               int value8 = this.pr.nA().getValue() == HUD.SidebarColorMode.SYNC ? value7 : this.O(value2 * this.pr.nD().getValue());
               float floatValue23 = entry.bottom() - entry.top() + 1.0F;
               float floatValue24 = entry.top() - 0.5F;
               switch (sidebarStyle) {
                  case RIGHT:
                     RoundedRect roundedRect = RoundedRect.a(
                        entry.x() + entry.width() + floatValue3 - 1.5F, floatValue24, 2.0F, floatValue23, this.pr.nu().getValue() ? 1.0F : 0.0F, value8
                     );
                     roundedRect.U(false);
                     roundedRect.V(entry2 == null || entry2.right() < entry.right());
                     roundedRect.W(false);
                     roundedRect.X(entry3 == null || entry3.right() < entry.right());
                     roundedRect.Y(false);
                     this.pr.oo().a(roundedRect);
                     break;
                  case LEFT:
                     RoundedRect roundedRect2 = RoundedRect.a(entry.x() - floatValue3 - 1.0F, floatValue24, 2.0F, floatValue23, this.pr.nu().getValue() ? 2.0F : 0.0F, value8);
                     roundedRect2.V(false);
                     roundedRect2.U(entry2 == null || entry2.left() > entry.left());
                     roundedRect2.X(false);
                     roundedRect2.W(entry3 == null || entry3.left() > entry.left());
                     roundedRect2.Y(false);
                     this.pr.oo().a(roundedRect2);
                     break;
                  case OUTLINE:
                     this.pr.om().a(this.a(entry, entry2, entry3, floatValue19, floatValue20, floatValue21, floatValue22, floatValue17, 0.0F, value8));
               }
            }
         }

         scaledResolution.si();
      }
   }

   private SteppedShapeTemplate a(
      HudModuleList.Entry entry,
      HudModuleList.Entry entry2,
      HudModuleList.Entry entry3,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      int value
   ) {
      return SteppedShapeTemplate.vj()
         .an(entry.left())
         .ao(entry.top())
         .ap(entry.right())
         .aq(entry.bottom())
         .Z(entry2 != null)
         .ar(entry2 != null ? entry2.left() : entry.left())
         .as(entry2 != null ? entry2.right() : entry.right())
         .aa(entry3 != null)
         .at(entry3 != null ? entry3.left() : entry.left())
         .au(entry3 != null ? entry3.right() : entry.right())
         .av(floatValue)
         .aw(floatValue2)
         .ax(floatValue3)
         .ay(floatValue4)
         .az(floatValue5)
         .aA(floatValue6)
         .ae(value)
         .vk();
   }

   private void a(RenderTask task, HudModuleList.Entry entry, float floatValue, float floatValue2, float floatValue3, float floatValue4, int value) {
      float floatValue5 = (entry.left() + entry.right()) / 2.0F;
      float floatValue6 = (entry.top() + entry.bottom()) / 2.0F;
      this.a(task, entry.left(), entry.top(), floatValue5, floatValue6, floatValue, 0, value);
      this.a(task, floatValue5, entry.top(), entry.right(), floatValue6, floatValue2, 1, value);
      this.a(task, entry.left(), floatValue6, floatValue5, entry.bottom(), floatValue3, 2, value);
      this.a(task, floatValue5, floatValue6, entry.right(), entry.bottom(), floatValue4, 3, value);
   }

   private void a(RenderTask task, float floatValue, float floatValue2, float floatValue3, float floatValue4, float floatValue5, int value, int value2) {
      if (!(floatValue3 - floatValue <= 0.0F) && !(floatValue4 - floatValue2 <= 0.0F)) {
         RoundedRect roundedRect = RoundedRect.a(floatValue - 0.5F, floatValue2 - 0.5F, floatValue3 - floatValue + 1.0F, floatValue4 - floatValue2 + 1.0F, floatValue5, value2);
         roundedRect.U(value == 0);
         roundedRect.V(value == 1);
         roundedRect.W(value == 2);
         roundedRect.X(value == 3);
         roundedRect.Y(false);
         task.a(roundedRect);
      }
   }

   private static float a(float floatValue, HudModuleList.Entry entry, HudModuleList.Entry entry2, boolean flag) {
      if (floatValue <= 0.0F) {
         return 0.0F;
      }

      float floatValue2 = Math.min(entry.bottom() - entry.top(), entry.right() - entry.left());
      if (entry2 != null) {
         float floatValue3 = flag ? Math.abs(entry.left() - entry2.left()) : Math.abs(entry.right() - entry2.right());
         floatValue2 = Math.min(Math.min(floatValue2, floatValue3), Math.min(entry2.bottom() - entry2.top(), entry2.right() - entry2.left()));
      }

      return Math.clamp(floatValue, 0.0F, floatValue2 / 2.0F);
   }

   private static float g(float floatValue, float floatValue2) {
      return Math.round(floatValue / floatValue2) * floatValue2;
   }

   private float a(String text, float floatValue) {
      if (this.pr.ne().getValue()) {
         Font font = this.pr.nb().getValue().supplier().get();
         return font.a(text, floatValue);
      } else {
         return yM.fontRendererObj.getStringWidth(text);
      }
   }

   private float M(float floatValue) {
      if (this.pr.ne().getValue()) {
         Font font = this.pr.nb().getValue().supplier().get();
         return font.M(floatValue);
      } else {
         return yM.fontRendererObj.FONT_HEIGHT;
      }
   }

   public int N(float floatValue) {
      return this.a(floatValue, 4500.0);
   }

   public int a(float floatValue, double doubleValue) {
      int value = -1;
      long longValue = System.currentTimeMillis();
      int value2 = HudColors.qV();
      int value3 = HudColors.qW();
      switch (HudColors.qX()) {
         case PULSING:
            long longValue2 = (long)(1.5 * doubleValue);
            int value4 = new java.awt.Color(value2).darker().darker().getRGB();
            int[] valueArray = new int[]{value2, value4, value2, value4, value2, value4, value2};
            value = ColorUtils.getGradientColor(valueArray, (float)((longValue + (int)floatValue * -100L) % longValue2) / ((float)longValue2 / 2.0F));
            break;
         case GRADIENT:
            long longValue3 = (long)(1.5 * doubleValue);
            int[] valueArray2 = new int[]{value2, value3, value2, value3, value2, value3, value2};
            value = ColorUtils.getGradientColor(valueArray2, (float)((longValue + (int)floatValue * -100L) % longValue3) / ((float)longValue3 / 2.0F));
            break;
         case MOON:
            long longValue4 = (long)(1.5 * doubleValue);
            int[] valueArray3 = new int[]{-7196417, -50248, -14423809, -7196417, -50248, -14423809};
            value = ColorUtils.getGradientColor(valueArray3, (float)((longValue + (int)floatValue * -100L) % longValue4) / ((float)longValue4 / 2.0F));
            break;
         case ASTOLFO:
            long longValue5 = (long)(1.5 * doubleValue);
            int[] valueArray4 = new int[]{-295297, -8093701, -8523526, -8523526, -8093701, -295297};
            value = ColorUtils.getGradientColor(valueArray4, (float)((longValue + (int)floatValue * -100L) % longValue5) / ((float)longValue5 / 2.0F));
            break;
         default:
            return HudColors.qV();
      }

      return value;
   }

   public int O(float floatValue) {
      return this.b(floatValue, 4500.0);
   }

   public int b(float floatValue, double doubleValue) {
      int value = -1;
      long longValue = System.currentTimeMillis();
      int value2 = this.pr.nB().getValue();
      int value3 = this.pr.nC().getValue();
      switch ((HUD.SidebarColorMode)this.pr.nA().getValue()) {
         case PULSING:
            long longValue2 = (long)(1.5 * doubleValue);
            int value4 = new java.awt.Color(value2).darker().darker().getRGB();
            int[] valueArray = new int[]{value2, value4, value2, value4, value2, value4, value2};
            value = ColorUtils.getGradientColor(valueArray, (float)((longValue + (int)floatValue * -100L) % longValue2) / ((float)longValue2 / 2.0F));
            break;
         case GRADIENT:
            long longValue3 = (long)(1.5 * doubleValue);
            int[] valueArray2 = new int[]{value2, value3, value2, value3, value2, value3, value2};
            value = ColorUtils.getGradientColor(valueArray2, (float)((longValue + (int)floatValue * -100L) % longValue3) / ((float)longValue3 / 2.0F));
            break;
         case STATIC:
            return value2;
         default:
            return HudColors.qV();
      }

      return value;
   }

   private String e(Module module) {
      if (!module.getSuffix().isEmpty()) {
         String text = switch ((HUD.SuffixStyle)this.pr.ni().getValue()) {
            case DASH -> " §7- " + module.getSuffix();
            case SPACE -> " §7" + module.getSuffix();
            case BRACES -> " §7(" + module.getSuffix() + ")";
            case NONE -> "";
         };
         return this.pr.nh().getValue().formatter().apply(text);
      } else {
         return "";
      }
   }

   private String f(Module module) {
      return this.pr.nh().getValue().formatter().apply(module.fancyName());
   }

   private void eo() {
      if (this.pr == null) {
         this.pr = MoonClient.getInstance().getModuleManager().getByClass(HUD.class);
      }
   }

   @Generated
   public List<Module> rk() {
      return this.zC;
   }

   @Generated
   public List<Module> rl() {
      return this.zD;
   }

   @Generated
   public Map<Module, Integer> rm() {
      return this.zE;
   }

   @Generated
   public long rn() {
      return this.zF;
   }

   @Generated
   public float bottom() {
      return this.bottom;
   }

   @Generated
   public HUD qM() {
      return this.pr;
   }

   private record Entry(Module module, float x, float y, float width, float left, float top, float right, float bottom) {
   }
}
