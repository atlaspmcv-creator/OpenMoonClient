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
   private static final float lineGap = 3.5F;
   private final List<Module> modules = new CopyOnWriteArrayList<>();
   private final List<Module> removedModules = new CopyOnWriteArrayList<>();
   private final Map<Module, Integer> moduleColors = new HashMap<>();
   private long lastUpdate = System.currentTimeMillis();
   private float bottom;
   private HUD hud = null;

   @Subscribe
   public void onModuleList(ModuleListEvent moduleListEvent) {
      for (Module module : MoonClient.getInstance().getModuleManager().getByCategory(moduleListEvent.getCategory())) {
         if (module.isEnabled() && !module.isHidden()) {
            boolean flag = !moduleListEvent.isEnabled();
            if (flag) {
               this.removedModules.add(module);
            } else {
               this.modules.add(module);
               module.getAnimation().setValue(0.0F);
            }
         }
      }
   }

   @Subscribe
   public void onModuleToggle(ModuleToggleEvent moduleToggleEvent) {
      this.ensureHud();
      Module module = moduleToggleEvent.module();
      if (!(module instanceof ClickGUI)) {
         if (!module.isHidden()) {
            if (moduleToggleEvent.isEnabled() && !this.modules.contains(module)) {
               if (this.hud.getShownCategories().isSelected(module.getCategory())) {
                  this.modules.add(module);
                  module.getAnimation().setValue(0.0F);
               }
            } else {
               module.getAnimation().setValue(module.getAnimation().EE());
            }

            this.sortModules();
         }
      }
   }

   @Subscribe
   public void onModuleHidden(ModuleHiddenEvent moduleHiddenEvent) {
      this.ensureHud();
      Module module = moduleHiddenEvent.module();
      if (!(module instanceof ClickGUI)) {
         if (!moduleHiddenEvent.isHidden() && moduleHiddenEvent.wasHidden() && !this.modules.contains(module)) {
            if (this.hud.getShownCategories().isSelected(module.getCategory())) {
               this.modules.add(module);
               module.getAnimation().setValue(0.0F);
            }
         } else if (moduleHiddenEvent.isHidden()) {
            this.removedModules.add(module);
         }

         this.sortModules();
      }
   }

   @Subscribe
   public void onArraylistUpdate(ArraylistUpdateEvent arraylistUpdateEvent) {
      this.ensureHud();
      this.sortModules();
   }

   @Subscribe
   public void onModuleSuffix(ModuleSuffixEvent moduleSuffixEvent) {
      this.ensureHud();
      this.sortModules();
   }

   private void sortModules() {
      this.modules.sort(Comparator.comparingDouble(module -> -this.textWidth(this.formattedName(module) + this.suffixText(module), this.hud.getAlFontSize().getValue())));
      this.hud.x(true);
   }

   @Override
   public void renderRect(RenderTask task) {
      this.ensureHud();
   }

   @Override
   public void renderRoundedRect(RenderTask task) {
      this.ensureHud();
      if (this.hud.getAlEnabled().getValue()) {
         if (System.currentTimeMillis() - this.lastUpdate < 250L) {
            this.hud.x(true);
         }

         this.renderEntries(task, false);
      }
   }

   @Override
   public void renderOverlay(RenderTask task) {
      this.ensureHud();
      if (this.hud.getAlEnabled().getValue()) {
         this.renderEntries(task, true);
      }
   }

   @Override
   public void renderContent(RenderTask task) {
      this.ensureHud();
      if (this.hud.getAlEnabled().getValue()) {
         if (this.hud.getAlCustomFont().getValue()) {
            Font font = this.hud.getCustomFontType().getValue().supplier().get();
            ScaledResolution scaledResolution = ScaledResolutionManager.getScaledResolution();
            scaledResolution.dd(1.0F / this.hud.getScale().getValue());
            float floatValue = 0.0F;
            int value = 0;
            float floatValue2 = this.hud.getAlSidebar().getValue() && this.hud.getAlSidebarType().getValue() == HUD.SidebarStyle.RIGHT ? 1.0F : 0.0F;

            for (Module module : this.modules) {
               int value2 = this.hud.getAlOffset().getValue();
               float floatValue3 = scaledResolution.getScaledWidth() - module.getX() - this.hud.getAlHorSpacing().getValue() - floatValue2 - value2 + 0.5F;
               float floatValue4 = floatValue + value2 + this.hud.getAlSpacing().getValue().intValue() / 2.0F - 0.5F;
               String text = this.suffixText(module);
               this.moduleColors.computeIfAbsent(module, module2 -> (Integer)module.getSetting("individual-module-color").getValue());
               int value3 = this.moduleColors.get(module);
               int value4 = HudColors.getTextColorMode() == HUD.TextColorMode.INDIVIDUAL ? value3 : this.N(value * HudColors.getFadeOffset());
               String text2 = this.formattedName(module);
               if (!this.hud.getAlTextShadow().getValue()) {
                  font.drawTextWithFormatting(task, text2, this.hud.getAlFontSize().getValue(), floatValue3, floatValue4 + 0.5F, value4, true);
                  if (!text.isEmpty()) {
                     font.drawTextWithFormatting(this.hud.on(), text, this.hud.getAlFontSize().getValue(), floatValue3 + font.getStringWidth(text2, this.hud.getAlFontSize().getValue()), floatValue4 + 0.5F, -1, true);
                  }
               } else {
                  font.drawTextWithFormatting(this.hud.on(), text2, this.hud.getAlFontSize().getValue(), floatValue3 + 0.5F, floatValue4 + 1.0F, Integer.MIN_VALUE, false);
                  font.drawTextWithFormatting(task, text2, this.hud.getAlFontSize().getValue(), floatValue3, floatValue4 + 0.5F, value4, false);
                  if (!text.isEmpty()) {
                     font.drawTextShadowed(this.hud.on(), text, this.hud.getAlFontSize().getValue(), floatValue3 + font.getStringWidth(text2, this.hud.getAlFontSize().getValue()), floatValue4 + 0.5F, -1);
                  }
               }

               floatValue += module.getY();
               value++;
            }

            scaledResolution.si();

            for (Module module3 : this.removedModules) {
               this.modules.remove(module3);
            }

            this.removedModules.clear();
         }
      }
   }

   @Override
   public void renderFallbackText() {
      this.ensureHud();
      if (this.hud.getAlEnabled().getValue()) {
         if (!this.hud.getAlCustomFont().getValue()) {
            ScaledResolution scaledResolution = ScaledResolutionManager.getScaledResolution();
            scaledResolution.dd(1.0F / this.hud.getScale().getValue());
            float floatValue = 0.0F;
            int value = 0;
            float floatValue2 = this.hud.getAlSidebar().getValue() && this.hud.getAlSidebarType().getValue() == HUD.SidebarStyle.RIGHT ? 1.0F : 0.0F;

            for (Module module : this.modules) {
               int value2 = this.hud.getAlOffset().getValue();
               float floatValue3 = scaledResolution.getScaledWidth() - module.getX() - this.hud.getAlHorSpacing().getValue() - floatValue2 - value2 + 0.5F;
               float floatValue4 = floatValue + value2 + this.hud.getAlSpacing().getValue().intValue() / 2.0F;
               String text = this.suffixText(module);
               this.moduleColors.computeIfAbsent(module, module2 -> (Integer)module.getSetting("individual-module-color").getValue());
               int value3 = this.moduleColors.get(module);
               int value4 = HudColors.getTextColorMode() == HUD.TextColorMode.INDIVIDUAL ? value3 : this.N(value * HudColors.getFadeOffset());
               String text2 = this.formattedName(module);
               if (!this.hud.getAlTextShadow().getValue()) {
                  minecraft.fontRendererObj.b(text2 + text, floatValue3, floatValue4 + 0.5F, value4);
               } else {
                  minecraft.fontRendererObj.drawStringWithShadow(text2 + text, floatValue3, floatValue4 + 0.5F, value4);
               }

               floatValue += module.getY();
               value++;
            }

            scaledResolution.si();

            for (Module module3 : this.removedModules) {
               this.modules.remove(module3);
            }

            this.removedModules.clear();
         }
      }
   }

   private void renderEntries(RenderTask task, boolean flag) {
      if (!this.hud.getAlEnabled().getValue()) {
         this.bottom = 0.0F;
      } else {
         ScaledResolution scaledResolution = ScaledResolutionManager.getScaledResolution();
         float floatValue = 1.0F / (scaledResolution.getScaleFactor() * this.hud.getScale().getValue());
         scaledResolution.dd(1.0F / this.hud.getScale().getValue());
         boolean flag2 = this.hud.getAlSidebar().getValue();
         HUD.SidebarStyle sidebarStyle = this.hud.getAlSidebarType().getValue();
         float floatValue2 = flag2 && sidebarStyle == HUD.SidebarStyle.RIGHT ? 1.0F : 0.0F;
         float floatValue3 = this.hud.getAlHorSpacing().getValue();
         int value = this.hud.getAlOffset().getValue();
         float floatValue4 = scaledResolution.getScaledWidth();
         float floatValue5 = -floatValue3 - floatValue2 - value;
         ArrayList list = new ArrayList(this.modules.size());
         float floatValue6 = 2.5F;
         float floatValue7 = 0.0F;

         for (Module module : this.modules) {
            if (!module.getAnimation().EB()) {
               this.lastUpdate = System.currentTimeMillis();
            }

            if (!module.isEnabled() && module.getAnimation().EB() && !this.removedModules.contains(module)) {
               this.removedModules.add(module);
            }

            if (!flag) {
               module.getAnimation().animateTo(0.0F, 1.0F, module.isEnabled());
            }

            float floatValue8 = (float)MathUtil.round(module.getAnimation().EE(), 2);
            String text = this.formattedName(module) + this.suffixText(module);
            float floatValue9 = this.textWidth(text, this.hud.getAlFontSize().getValue());
            float floatValue10 = this.M(this.hud.getAlFontSize().getValue());
            module.setX(floatValue9 * floatValue8);
            module.setY((floatValue10 + this.hud.getAlSpacing().getValue().intValue()) * Math.clamp(floatValue8, 0.0F, 1.0F));
            float floatValue11 = floatValue4 - module.getX() + floatValue5 + 1.0F;
            float floatValue12 = floatValue6 + value;
            float floatValue13 = floatValue12 - 3.5F + 0.5F;
            list.add(
               new HudModuleList.Entry(
                  module, floatValue11, floatValue12, floatValue9, snapToStep(floatValue11 - floatValue3 + 0.5F, floatValue), snapToStep(floatValue13, floatValue), snapToStep(floatValue11 + floatValue9 + floatValue3 - 0.5F, floatValue), snapToStep(floatValue13 + module.getY(), floatValue)
               )
            );
            floatValue6 += module.getY();
            if (module.isEnabled()) {
               floatValue7 += floatValue10 + this.hud.getAlSpacing().getValue().intValue();
            }
         }

         float floatValue14 = this.hud.getAlRounded().getValue() ? this.hud.getAlRadius().getValue() : 0.0F;
         float floatValue15 = flag2 && sidebarStyle == HUD.SidebarStyle.LEFT ? 0.0F : floatValue14;
         float floatValue16 = flag2 && sidebarStyle == HUD.SidebarStyle.RIGHT ? 0.0F : floatValue14;
         float floatValue17 = this.hud.getAlOutlineWidth().getValue();
         float floatValue18 = flag2 && sidebarStyle == HUD.SidebarStyle.OUTLINE ? floatValue17 : 0.0F;
         this.bottom = floatValue7 <= 0.0F ? 0.0F : (2.5F + value - 3.5F + 0.5F + floatValue7 + floatValue18) * this.hud.getScale().getValue();

         for (int value2 = 0; value2 < list.size(); value2++) {
            HudModuleList.Entry entry = (HudModuleList.Entry)list.get(value2);
            HudModuleList.Entry entry2 = value2 > 0 ? (HudModuleList.Entry)list.get(value2 - 1) : null;
            HudModuleList.Entry entry3 = value2 < list.size() - 1 ? (HudModuleList.Entry)list.get(value2 + 1) : null;
            float floatValue19 = cornerRadius(floatValue15, entry, entry2, true);
            float floatValue20 = cornerRadius(floatValue16, entry, entry2, false);
            float floatValue21 = cornerRadius(floatValue15, entry, entry3, true);
            float floatValue22 = cornerRadius(floatValue16, entry, entry3, false);
            int value3 = this.N(value2 * HudColors.getFadeOffset());
            if (this.hud.getAlBackground().getValue()) {
               if (flag) {
                  int value4 = this.hud.getAlBackgroundColoredGlow().getValue() ? value3 : java.awt.Color.BLACK.getRGB();
                  this.drawEntryCorners(
                     task,
                     entry,
                     entry2 != null && !(entry2.left() > entry.left()) ? 0.0F : floatValue19,
                     entry2 != null && !(entry2.right() < entry.right()) ? 0.0F : floatValue20,
                     entry3 != null && !(entry3.left() > entry.left()) ? 0.0F : floatValue21,
                     entry3 != null && !(entry3.right() < entry.right()) ? 0.0F : floatValue22,
                     value4
                  );
                  this.hud.getBackdropSteppedTask().addDrawCommand(this.createSteppedShape(entry, entry2, entry3, floatValue19, floatValue20, floatValue21, floatValue22, 0.0F, floatValue18, value4));
               } else {
                  int value5 = new Color(this.hud.getAlBackgroundColor().getValue()).withAlphaFloat(this.hud.getAlBackgroundOpacity().getValue().intValue() / 255.0F).getRGB();
                  this.hud.getSteppedTask().addDrawCommand(this.createSteppedShape(entry, entry2, entry3, floatValue19, floatValue20, floatValue21, floatValue22, 0.0F, floatValue18, value5));
               }
            }

            if (flag2 && !flag) {
               Module module2 = entry.module();
               this.moduleColors.computeIfAbsent(module2, module3 -> (Integer)module2.getSetting("individual-module-color").getValue());
               int value6 = this.moduleColors.get(module2);
               int value7 = HudColors.getTextColorMode() == HUD.TextColorMode.INDIVIDUAL ? value6 : value3;
               int value8 = this.hud.getAlSidebarColor().getValue() == HUD.SidebarColorMode.SYNC ? value7 : this.O(value2 * this.hud.getAlFadeOffsetSb().getValue());
               float floatValue23 = entry.bottom() - entry.top() + 1.0F;
               float floatValue24 = entry.top() - 0.5F;
               switch (sidebarStyle) {
                  case RIGHT:
                     RoundedRect roundedRect = RoundedRect.of(
                        entry.x() + entry.width() + floatValue3 - 1.5F, floatValue24, 2.0F, floatValue23, this.hud.getAlRounded().getValue() ? 1.0F : 0.0F, value8
                     );
                     roundedRect.U(false);
                     roundedRect.V(entry2 == null || entry2.right() < entry.right());
                     roundedRect.W(false);
                     roundedRect.X(entry3 == null || entry3.right() < entry.right());
                     roundedRect.Y(false);
                     this.hud.getPanelTask().addDrawCommand(roundedRect);
                     break;
                  case LEFT:
                     RoundedRect roundedRect2 = RoundedRect.of(entry.x() - floatValue3 - 1.0F, floatValue24, 2.0F, floatValue23, this.hud.getAlRounded().getValue() ? 2.0F : 0.0F, value8);
                     roundedRect2.V(false);
                     roundedRect2.U(entry2 == null || entry2.left() > entry.left());
                     roundedRect2.X(false);
                     roundedRect2.W(entry3 == null || entry3.left() > entry.left());
                     roundedRect2.Y(false);
                     this.hud.getPanelTask().addDrawCommand(roundedRect2);
                     break;
                  case OUTLINE:
                     this.hud.getSteppedTask().addDrawCommand(this.createSteppedShape(entry, entry2, entry3, floatValue19, floatValue20, floatValue21, floatValue22, floatValue17, 0.0F, value8));
               }
            }
         }

         scaledResolution.si();
      }
   }

   private SteppedShapeTemplate createSteppedShape(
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
      return SteppedShapeTemplate.builder()
         .setLeft(entry.left())
         .setTop(entry.top())
         .setRight(entry.right())
         .setBottom(entry.bottom())
         .Z(entry2 != null)
         .setPrevLeft(entry2 != null ? entry2.left() : entry.left())
         .setPrevRight(entry2 != null ? entry2.right() : entry.right())
         .setHasNext(entry3 != null)
         .setNextLeft(entry3 != null ? entry3.left() : entry.left())
         .setNextRight(entry3 != null ? entry3.right() : entry.right())
         .setTopLeftRadius(floatValue)
         .setTopRightRadius(floatValue2)
         .setBottomLeftRadius(floatValue3)
         .setBottomRightRadius(floatValue4)
         .setThickness(floatValue5)
         .setSpread(floatValue6)
         .setColor(value)
         .build();
   }

   private void drawEntryCorners(RenderTask task, HudModuleList.Entry entry, float floatValue, float floatValue2, float floatValue3, float floatValue4, int value) {
      float floatValue5 = (entry.left() + entry.right()) / 2.0F;
      float floatValue6 = (entry.top() + entry.bottom()) / 2.0F;
      this.drawCorner(task, entry.left(), entry.top(), floatValue5, floatValue6, floatValue, 0, value);
      this.drawCorner(task, floatValue5, entry.top(), entry.right(), floatValue6, floatValue2, 1, value);
      this.drawCorner(task, entry.left(), floatValue6, floatValue5, entry.bottom(), floatValue3, 2, value);
      this.drawCorner(task, floatValue5, floatValue6, entry.right(), entry.bottom(), floatValue4, 3, value);
   }

   private void drawCorner(RenderTask task, float floatValue, float floatValue2, float floatValue3, float floatValue4, float floatValue5, int value, int value2) {
      if (!(floatValue3 - floatValue <= 0.0F) && !(floatValue4 - floatValue2 <= 0.0F)) {
         RoundedRect roundedRect = RoundedRect.of(floatValue - 0.5F, floatValue2 - 0.5F, floatValue3 - floatValue + 1.0F, floatValue4 - floatValue2 + 1.0F, floatValue5, value2);
         roundedRect.U(value == 0);
         roundedRect.V(value == 1);
         roundedRect.W(value == 2);
         roundedRect.X(value == 3);
         roundedRect.Y(false);
         task.addDrawCommand(roundedRect);
      }
   }

   private static float cornerRadius(float floatValue, HudModuleList.Entry entry, HudModuleList.Entry entry2, boolean flag) {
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

   private static float snapToStep(float floatValue, float floatValue2) {
      return Math.round(floatValue / floatValue2) * floatValue2;
   }

   private float textWidth(String text, float floatValue) {
      if (this.hud.getAlCustomFont().getValue()) {
         Font font = this.hud.getCustomFontType().getValue().supplier().get();
         return font.getStringWidth(text, floatValue);
      } else {
         return minecraft.fontRendererObj.getStringWidth(text);
      }
   }

   private float M(float floatValue) {
      if (this.hud.getAlCustomFont().getValue()) {
         Font font = this.hud.getCustomFontType().getValue().supplier().get();
         return font.M(floatValue);
      } else {
         return minecraft.fontRendererObj.FONT_HEIGHT;
      }
   }

   public int N(float floatValue) {
      return this.getGradientColor(floatValue, 4500.0);
   }

   public int getGradientColor(float floatValue, double doubleValue) {
      int value = -1;
      long longValue = System.currentTimeMillis();
      int value2 = HudColors.getPrimaryColor();
      int value3 = HudColors.getSecondaryColor();
      switch (HudColors.getTextColorMode()) {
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
            return HudColors.getPrimaryColor();
      }

      return value;
   }

   public int O(float floatValue) {
      return this.getSidebarGradientColor(floatValue, 4500.0);
   }

   public int getSidebarGradientColor(float floatValue, double doubleValue) {
      int value = -1;
      long longValue = System.currentTimeMillis();
      int value2 = this.hud.getAlColorOneSb().getValue();
      int value3 = this.hud.getAlColorTwoSb().getValue();
      switch ((HUD.SidebarColorMode)this.hud.getAlSidebarColor().getValue()) {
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
            return HudColors.getPrimaryColor();
      }

      return value;
   }

   private String suffixText(Module module) {
      if (!module.getSuffix().isEmpty()) {
         String text = switch ((HUD.SuffixStyle)this.hud.getAlSuffixType().getValue()) {
            case DASH -> " §7- " + module.getSuffix();
            case SPACE -> " §7" + module.getSuffix();
            case BRACES -> " §7(" + module.getSuffix() + ")";
            case NONE -> "";
         };
         return this.hud.getAlModuleNameFormatting().getValue().formatter().apply(text);
      } else {
         return "";
      }
   }

   private String formattedName(Module module) {
      return this.hud.getAlModuleNameFormatting().getValue().formatter().apply(module.fancyName());
   }

   private void ensureHud() {
      if (this.hud == null) {
         this.hud = MoonClient.getInstance().getModuleManager().getByClass(HUD.class);
      }
   }

   @Generated
   public List<Module> getModules() {
      return this.modules;
   }

   @Generated
   public List<Module> getRemovedModules() {
      return this.removedModules;
   }

   @Generated
   public Map<Module, Integer> getModuleColors() {
      return this.moduleColors;
   }

   @Generated
   public long getLastUpdate() {
      return this.lastUpdate;
   }

   @Generated
   public float bottom() {
      return this.bottom;
   }

   @Generated
   public HUD getHud() {
      return this.hud;
   }

   private record Entry(Module module, float x, float y, float width, float left, float top, float right, float bottom) {
   }
}
