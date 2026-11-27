import com.moon.events.priority.Priority;
import com.moon.events.subscription.Subscribe;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import java.util.function.Supplier;
import lombok.Generated;
import net.minecraft.client.renderer.GlStateManager;

public class HUD extends Module {
   private static final ProfilerSection rebuildProfiler = Profiler.section("HUD rebuild");
   private static final ProfilerSection componentsProfiler = Profiler.gpuSection("HUD components");
   private boolean dirty = true;
   private final EnumSetting<HUD.HudFontType> customFontType = EnumSetting.builder("custom-font-type", HUD.HudFontType.class)
      .defaultValue("Font", HUD.HudFontType.ROBOTO)
      .tooltip("Font used by every HUD element that has Custom Font enabled")
      .build();
   private final FloatSetting scale = FloatSetting.builder("scale").range("Scale", 1.0F, 0.5F, 4.0F, 0.1F).onChange((floatValue, floatValue2) -> this.dirty = true).build();
   protected final BooleanSetting alEnabled = BooleanSetting.builder("al-enabled").defaultValue("Enabled", true).build();
   protected final MultiSelectSetting<ModuleCategory> shownCategories = MultiSelectSetting.builder("shown-categories", ModuleCategory.class)
      .defaults("Shown Categories", ModuleCategory.values())
      .visibility(() -> this.alEnabled.getValue())
      .onChange((map, map2) -> {
         for (ModuleCategory moduleCategory : map.keySet()) {
            boolean flag = (Boolean)map.get(moduleCategory);
            boolean flag2 = (Boolean)map2.get(moduleCategory);
            if (flag2 != flag) {
               MoonClient.getInstance().getEventBus().publish(new ModuleListEvent(moduleCategory, flag2));
               break;
            }
         }
      })
      .build();
   protected final BooleanSetting alCustomFont = BooleanSetting.builder("al-custom-font").defaultValue("Custom Font", true).build();
   protected final FloatSetting alFontSize = FloatSetting.builder("al-font-size")
      .range("Font Size", 9.0F, 5.0F, 14.0F, 0.25F)
      .visibility(() -> this.alCustomFont.getValue())
      .build();
   protected final BooleanSetting alTextShadow = BooleanSetting.builder("al-text-shadow").defaultValue("Shadow", true).build();
   protected final EnumSetting<HUD.NameFormatting> alModuleNameFormatting = EnumSetting.builder("al-module-name-formatting", HUD.NameFormatting.class)
      .defaultValue("Name Formatting", HUD.NameFormatting.NORMAL)
      .onChange((nameFormatting, nameFormatting2) -> minecraft.addScheduledTask(() -> MoonClient.getInstance().getEventBus().publish(new ArraylistUpdateEvent())))
      .build();
   protected final EnumSetting<HUD.SuffixStyle> alSuffixType = EnumSetting.builder("al-suffix-type", HUD.SuffixStyle.class)
      .defaultValue("Suffix Style", HUD.SuffixStyle.SPACE)
      .onChange((suffixStyle, suffixStyle2) -> minecraft.addScheduledTask(() -> MoonClient.getInstance().getEventBus().publish(new ArraylistUpdateEvent())))
      .build();
   protected final SettingGroup text = SettingGroup.builder()
      .settings("Text", this.alCustomFont, this.alFontSize, this.alTextShadow, this.alModuleNameFormatting, this.alSuffixType)
      .visibility(() -> this.alEnabled.getValue())
      .build();
   protected final EnumSetting<HUD.TextColorMode> alTextColor = EnumSetting.builder("al-text-color", HUD.TextColorMode.class)
      .defaultValue("Color Mode", HUD.TextColorMode.GRADIENT)
      .build();
   protected final BooleanSetting alClickguiColor = BooleanSetting.builder("al-clickgui-color")
      .defaultValue("Use Click GUI Color", false)
      .tooltip("Uses the click-gui accent as the primary color")
      .visibility(
         () -> this.alTextColor.getValue() != HUD.TextColorMode.INDIVIDUAL
            && this.alTextColor.getValue() != HUD.TextColorMode.MOON
            && this.alTextColor.getValue() != HUD.TextColorMode.ASTOLFO
      )
      .build();
   protected final ColorSetting alColorOne = ColorSetting.builder("al-color-one")
      .defaultValue("Color", -10295554)
      .visibility(() -> !this.alClickguiColor.getValue())
      .build();
   protected final ColorSetting alColorTwo = ColorSetting.builder("al-color-two")
      .defaultValue("Second Color", -7458050)
      .visibility(() -> this.alTextColor.getValue() == HUD.TextColorMode.GRADIENT)
      .build();
   protected final FloatSetting alFadeOffset = FloatSetting.builder("al-fade-offset")
      .range("Fade Offset", 0.8F, 0.1F, 1.5F, 0.1F)
      .visibility(() -> this.alTextColor.getValue() != HUD.TextColorMode.STATIC && this.alTextColor.getValue() != HUD.TextColorMode.INDIVIDUAL)
      .build();
   protected final SettingGroup colors = SettingGroup.builder()
      .settings("Colors", this.alTextColor, this.alClickguiColor, this.alColorOne, this.alColorTwo, this.alFadeOffset)
      .visibility(() -> this.alEnabled.getValue())
      .build();
   protected final BooleanSetting alBackground = BooleanSetting.builder("al-background").defaultValue("Enabled", true).build();
   protected final ColorSetting alBackgroundColor = ColorSetting.builder("al-background-color")
      .defaultValue("Color", -16777216)
      .visibility(() -> this.alBackground.getValue())
      .build();
   protected final IntegerSetting alBackgroundOpacity = IntegerSetting.builder("al-background-opacity")
      .range("Opacity", 80, 0, 255, 1)
      .visibility(() -> this.alBackground.getValue())
      .build();
   protected final BooleanSetting alBackgroundColoredGlow = BooleanSetting.builder("al-background-colored-glow")
      .defaultValue("Colored Glow", false)
      .tooltip("Tints the background glow with the text color")
      .visibility(() -> this.alBackground.getValue())
      .build();
   protected final BooleanSetting alRounded = BooleanSetting.builder("al-rounded").defaultValue("Rounded", false).build();
   protected final FloatSetting alRadius = FloatSetting.builder("al-radius")
      .range("Radius", 4.0F, 1.0F, 10.0F, 0.5F)
      .tooltip("Corner radius of the module list, limited by the row height")
      .visibility(() -> this.alRounded.getValue())
      .build();
   protected final SettingGroup background = SettingGroup.builder()
      .settings("Background", this.alBackground, this.alBackgroundColor, this.alBackgroundOpacity, this.alBackgroundColoredGlow, this.alRounded, this.alRadius)
      .visibility(() -> this.alEnabled.getValue())
      .build();
   protected final BooleanSetting alSidebar = BooleanSetting.builder("al-sidebar").defaultValue("Enabled", true).build();
   protected final EnumSetting<HUD.SidebarStyle> alSidebarType = EnumSetting.builder("al-sidebar-type", HUD.SidebarStyle.class)
      .defaultValue("Style", HUD.SidebarStyle.RIGHT)
      .visibility(() -> this.alSidebar.getValue())
      .build();
   protected final FloatSetting alOutlineWidth = FloatSetting.builder("al-outline-width")
      .range("Outline Width", 1.0F, 0.5F, 3.0F, 0.25F)
      .visibility(() -> this.alSidebar.getValue() && this.alSidebarType.getValue() == HUD.SidebarStyle.OUTLINE)
      .build();
   protected final EnumSetting<HUD.SidebarColorMode> alSidebarColor = EnumSetting.builder("al-sidebar-color", HUD.SidebarColorMode.class)
      .defaultValue("Color Mode", HUD.SidebarColorMode.SYNC)
      .visibility(() -> this.alSidebar.getValue())
      .build();
   protected final ColorSetting alColorOneSb = ColorSetting.builder("al-color-one-sb")
      .defaultValue("Color", -1)
      .visibility(() -> this.alSidebar.getValue() && this.alSidebarColor.getValue() != HUD.SidebarColorMode.SYNC)
      .build();
   protected final ColorSetting alColorTwoSb = ColorSetting.builder("al-color-two-sb")
      .defaultValue("Second Color", -1)
      .visibility(() -> this.alSidebar.getValue() && this.alSidebarColor.getValue() == HUD.SidebarColorMode.GRADIENT)
      .build();
   protected final FloatSetting alFadeOffsetSb = FloatSetting.builder("al-fade-offset-sb")
      .range("Fade Offset", 0.8F, 0.1F, 1.5F, 0.1F)
      .visibility(
         () -> this.alSidebar.getValue()
            && (this.alSidebarColor.getValue() == HUD.SidebarColorMode.GRADIENT || this.alSidebarColor.getValue() == HUD.SidebarColorMode.PULSING)
      )
      .build();
   protected final SettingGroup sidebar = SettingGroup.builder()
      .settings(
         "Sidebar", this.alSidebar, this.alSidebarType, this.alOutlineWidth, this.alSidebarColor, this.alColorOneSb, this.alColorTwoSb, this.alFadeOffsetSb
      )
      .visibility(() -> this.alEnabled.getValue())
      .build();
   protected final IntegerSetting alOffset = IntegerSetting.builder("al-offset")
      .range("Screen Offset", 0, 0, 10, 1)
      .tooltip("Distance between the module list and the screen corner")
      .build();
   protected final IntegerSetting alSpacing = IntegerSetting.builder("al-spacing").range("Vertical Spacing", 3, 1, 10, 1).build();
   protected final FloatSetting alHorSpacing = FloatSetting.builder("al-hor-spacing").range("Horizontal Spacing", 3.0F, 1.0F, 5.0F, 0.5F).build();
   protected final SettingGroup layout = SettingGroup.builder()
      .settings("Layout", this.alOffset, this.alSpacing, this.alHorSpacing)
      .visibility(() -> this.alEnabled.getValue())
      .build();
   private final SettingGroup moduleList = SettingGroup.builder()
      .settings("Module List", this.alEnabled, this.shownCategories, this.text, this.colors, this.background, this.sidebar, this.layout)
      .build();
   protected final BooleanSetting wmEnabled = BooleanSetting.builder("wm-enabled").defaultValue("Enabled", true).build();
   protected final EnumSetting<HUD.WatermarkMode> wmMode = EnumSetting.builder("wm-mode", HUD.WatermarkMode.class)
      .defaultValue("Mode", HUD.WatermarkMode.LOGO)
      .visibility(() -> this.wmEnabled.getValue())
      .build();
   protected final StringSetting wmClientname = StringSetting.builder("wm-clientname")
      .defaultValue("Client Name", "Moon x Adapt")
      .visibility(() -> this.wmEnabled.getValue() && this.wmMode.getValue() == HUD.WatermarkMode.TEXT)
      .build();
   protected final BooleanSetting wmCustomFont = BooleanSetting.builder("wm-custom-font")
      .defaultValue("Custom Font", true)
      .visibility(() -> this.wmEnabled.getValue() && this.wmMode.getValue() == HUD.WatermarkMode.TEXT)
      .build();
   protected final EnumSetting<HUD.ColorMode> wmColor = EnumSetting.builder("wm-color", HUD.ColorMode.class)
      .defaultValue("Color Mode", HUD.ColorMode.SYNC)
      .visibility(() -> this.wmEnabled.getValue())
      .build();
   protected final ColorSetting wmColorOne = ColorSetting.builder("wm-color-one")
      .defaultValue("Color", -1)
      .visibility(() -> this.wmEnabled.getValue() && this.wmColor.getValue() != HUD.ColorMode.SYNC)
      .build();
   protected final ColorSetting wmColorTwo = ColorSetting.builder("wm-color-two")
      .defaultValue("Second Color", -1)
      .visibility(() -> this.wmEnabled.getValue() && this.wmColor.getValue() == HUD.ColorMode.GRADIENT)
      .build();
   protected final SettingGroup watermark = SettingGroup.builder()
      .settings("Watermark", this.wmEnabled, this.wmMode, this.wmClientname, this.wmCustomFont, this.wmColor, this.wmColorOne, this.wmColorTwo)
      .build();
   protected final BooleanSetting infoFpsEnabled = BooleanSetting.builder("info-fps-enabled").defaultValue("Show FPS", true).build();
   protected final BooleanSetting infoBpsEnabled = BooleanSetting.builder("info-bps-enabled").defaultValue("Show BPS", true).build();
   protected final BooleanSetting infoBuildEnabled = BooleanSetting.builder("info-build-enabled").defaultValue("Show Build", true).build();
   protected final BooleanSetting infoCustomFont = BooleanSetting.builder("info-custom-font").defaultValue("Custom Font", true).build();
   protected final EnumSetting<HUD.ColorMode> infoPrefixColor = EnumSetting.builder("info-prefix-color", HUD.ColorMode.class)
      .defaultValue("Prefix Color Mode", HUD.ColorMode.SYNC)
      .build();
   protected final ColorSetting infoPrefixColOne = ColorSetting.builder("info-prefix-col-one")
      .defaultValue("Prefix Color", -1)
      .visibility(() -> this.infoPrefixColor.getValue() != HUD.ColorMode.SYNC)
      .build();
   protected final ColorSetting infoPrefixColTwo = ColorSetting.builder("info-prefix-col-two")
      .defaultValue("Second Prefix Color", -1)
      .visibility(() -> this.infoPrefixColor.getValue() == HUD.ColorMode.GRADIENT)
      .build();
   protected final SettingGroup information = SettingGroup.builder()
      .settings(
         "Information",
         this.infoFpsEnabled,
         this.infoBpsEnabled,
         this.infoBuildEnabled,
         this.infoCustomFont,
         this.infoPrefixColor,
         this.infoPrefixColOne,
         this.infoPrefixColTwo
      )
      .build();
   protected final BooleanSetting potEnabled = BooleanSetting.builder("pot-enabled").defaultValue("Enabled", true).build();
   protected final BooleanSetting potShowIcons = BooleanSetting.builder("pot-show-icons")
      .defaultValue("Show Icons", true)
      .visibility(() -> this.potEnabled.getValue())
      .build();
   protected final BooleanSetting potCustomFont = BooleanSetting.builder("pot-custom-font")
      .defaultValue("Custom Font", true)
      .visibility(() -> this.potEnabled.getValue())
      .build();
   protected final SettingGroup potions = SettingGroup.builder().settings("Potions", this.potEnabled, this.potShowIcons, this.potCustomFont).build();
   protected final BooleanSetting pitEventTracker = BooleanSetting.builder("pit-event-tracker").defaultValue("Enabled", false).build();
   protected final EnumSetting<HUD.PitEventTrackerStyle> pitEventTrackerStyle = EnumSetting.builder("pit-event-tracker-style", HUD.PitEventTrackerStyle.class)
      .defaultValue("Style", HUD.PitEventTrackerStyle.MODERN)
      .visibility(() -> this.pitEventTracker.getValue())
      .build();
   protected final BooleanSetting pitEventTrackerRunning = BooleanSetting.builder("pit-event-tracker-running")
      .defaultValue("Show Running Event", true)
      .visibility(() -> this.pitEventTracker.getValue())
      .build();
   protected final BooleanSetting pitEventTrackerMajor = BooleanSetting.builder("pit-event-tracker-major")
      .defaultValue("Only Major Events", false)
      .visibility(() -> this.pitEventTracker.getValue())
      .build();
   protected final BooleanSetting pitEventTrackerHideTitle = BooleanSetting.builder("pit-event-tracker-hide-title")
      .defaultValue("Hide Title", false)
      .visibility(() -> this.pitEventTracker.getValue())
      .build();
   protected final SettingGroup pitEventTracker2 = SettingGroup.builder()
      .settings(
         "Pit Event Tracker",
         this.pitEventTracker,
         this.pitEventTrackerStyle,
         this.pitEventTrackerRunning,
         this.pitEventTrackerMajor,
         this.pitEventTrackerHideTitle
      )
      .build();
   private RenderTask rectTask;
   private RenderTask backdropTask;
   private RenderTask backdropSteppedTask;
   private RenderTask roundedTask;
   private RenderTask steppedTask;
   private RenderTask fontTask;
   private RenderTask textTask;
   private RenderTask panelTask;
   private RenderTask iconTask;
   private RenderTask outlineTask;
   private final EffectBackdrop backdrop = new EffectBackdrop();
   private long rebuildCount;
   public final List<DraggableComponent> draggableComponents = new ArrayList<>();
   public final List<HudComponent> components = new ArrayList<>();
   private HudModuleList moduleListComponent;

   public HUD(String text2, String text3, String text4, ModuleCategory moduleCategory) {
      super(text2, text3, text4, moduleCategory);
   }

   @Subscribe
   public void onTick(TickEvent tickEvent) {
      this.x(true);
   }

   @Subscribe(priority = Priority.LOWEST)
   public void onHudDraw(HudDrawEvent hudDrawEvent) {
      try (RenderProfiler$Scope renderProfiler$Scope = rebuildProfiler.scope()) {
         Font font = this.customFontType.getValue().supplier().get();
         if (this.dirty) {
            this.dirty = false;
            this.rebuildCount++;
            if (this.rectTask != null) {
               this.rectTask.getState().release();
            }

            if (this.backdropTask != null) {
               this.backdropTask.getState().release();
            }

            if (this.backdropSteppedTask != null) {
               this.backdropSteppedTask.getState().release();
            }

            if (this.roundedTask != null) {
               this.roundedTask.getState().release();
            }

            if (this.steppedTask != null) {
               this.steppedTask.getState().release();
            }

            if (this.fontTask != null) {
               this.fontTask.getState().release();
            }

            if (this.panelTask != null) {
               this.panelTask.getState().release();
            }

            if (this.textTask != null) {
               this.textTask.getState().release();
            }

            if (this.iconTask != null) {
               this.iconTask.getState().release();
            }

            if (this.outlineTask != null) {
               this.outlineTask.getState().release();
            }

            this.rectTask = RenderTask.builder().shader(ShaderType.RECTANGLE).vertexBuffer().pipelineOption().build();
            this.roundedTask = RenderTask.builder().shader(ShaderType.ROUNDED_RECTANGLE).vertexBuffer().pipelineOption().build();
            this.steppedTask = RenderTask.builder().shader(ShaderType.STEPPED_SHAPE).vertexBuffer().pipelineOption().build();
            this.fontTask = RenderTask.builder().shader(ShaderType.MSDF).vertexBuffer().pipelineOption().font(font).build();
            this.iconTask = RenderTask.builder().shader(ShaderType.MSDF).vertexBuffer().pipelineOption().font(MoonClient.getInstance().getMsdfFonts().getFont(FontType.MATERIAL_ICONS)).build();
            this.backdropTask = RenderTask.builder().shader(ShaderType.ROUNDED_RECTANGLE).vertexBuffer().pipelineOption().build();
            this.backdropSteppedTask = RenderTask.builder().shader(ShaderType.STEPPED_SHAPE).vertexBuffer().pipelineOption().build();
            this.panelTask = RenderTask.builder().shader(ShaderType.ROUNDED_RECTANGLE).vertexBuffer().pipelineOption().build();
            this.textTask = RenderTask.builder().shader(ShaderType.MSDF).vertexBuffer().pipelineOption().font(font).build();
            this.outlineTask = RenderTask.builder().shader(ShaderType.OUTLINE_ROUNDED_RECTANGLE).vertexBuffer().pipelineOption().build();

            for (HudComponent hudComponent : this.components) {
               hudComponent.renderRect(this.rectTask);
               hudComponent.renderRoundedRect(this.roundedTask);
               hudComponent.renderOverlay(this.backdropTask);
               hudComponent.renderContent(this.fontTask);
            }

            for (DraggableComponent draggableComponent : this.draggableComponents) {
               if (draggableComponent.isEnabled()) {
                  DraggableComponentProperties draggableComponentProperties = draggableComponent.getProperties();
                  if (!draggableComponentProperties.isDisableTitle()) {
                     float floatValue = font.getStringWidth(draggableComponentProperties.title(), 12.0F);
                     font.drawTextShadowed(this.textTask, draggableComponentProperties.title(), 12.0F, draggableComponent.x() + draggableComponent.getWidth() / 2.0F - floatValue / 2.0F, draggableComponent.y() + 4.0F, -1);
                     draggableComponent.F(Math.max(draggableComponent.getWidth(), floatValue + 8.0F));
                  }

                  draggableComponent.G(Math.max(draggableComponent.getHeight(), draggableComponentProperties.isDisableTitle() ? 4.0F : 8.0F + font.M(12.0F)));
                  if (!draggableComponentProperties.isDisableBackground()) {
                     this.roundedTask.addDrawCommand(RoundedRect.of(draggableComponent.x() - 1.0F, draggableComponent.y() - 1.0F, draggableComponent.getWidth() + 2.0F, draggableComponent.getHeight() + 2.0F, 6.0F, Integer.MIN_VALUE));
                     this.backdropTask.addDrawCommand(RoundedRect.of(draggableComponent.x() - 1.0F, draggableComponent.y() - 1.0F, draggableComponent.getWidth() + 2.0F, draggableComponent.getHeight() + 2.0F, 6.0F, java.awt.Color.BLACK.getRGB()));
                  }

                  draggableComponent.H(draggableComponent.x() + 4.0F);
                  draggableComponent.I(draggableComponent.y() + (draggableComponentProperties.isDisableTitle() ? 4.0F : 8.0F + font.M(12.0F)));
                  draggableComponent.prepare(this.rectTask);
                  draggableComponent.renderShadow(this.backdropTask);
                  draggableComponent.renderBackground(this.roundedTask);
                  draggableComponent.renderContent(this.textTask);
               }
            }
         }
      }
   }

   @Subscribe(priority = Priority.LOWEST)
   public void onHudRender(HudRenderEvent hudRenderEvent) {
      try (RenderProfiler$Scope renderProfiler$Scope = componentsProfiler.scope()) {
         if (minecraft.gameSettings.showDebugInfo) {
            return;
         }

         if (this.backdropTask != null) {
            this.backdrop.renderBackdrop(this.rebuildCount, this::renderBackdrop);
         }

         GlStateManager.disableDepth();
         GlStateManager.RH();
         GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
         RenderTransform.setScale(this.scale.getValue(), this.scale.getValue(), 1.0F);
         this.rectTask.render();
         this.roundedTask.render();
         this.steppedTask.render();
         this.outlineTask.render();
         this.panelTask.render();
         this.textTask.render();
         this.fontTask.render();
         this.iconTask.render();
         RenderTransform.resetScale();
         GlStateManager.enableTexture2D();
         GlStateManager.RH();
         GlStateManager.scale(this.scale.getValue(), this.scale.getValue(), 1.0F);

         for (HudComponent hudComponent : this.components) {
            hudComponent.renderFallbackText();
         }

         for (DraggableComponent draggableComponent : this.draggableComponents) {
            if (draggableComponent.isEnabled()) {
               draggableComponent.render();
            }
         }

         GlStateManager.scale(1.0F / this.scale.getValue(), 1.0F / this.scale.getValue(), 1.0F);
         GlStateManager.enableDepth();
      }
   }

   private void renderBackdrop() {
      RenderTransform.setScale(this.scale.getValue(), this.scale.getValue(), 1.0F);
      this.backdropTask.render();
      this.backdropSteppedTask.render();
      RenderTransform.resetScale();
   }

   public void clearComponents(HudModuleList hudModuleList) {
      hudModuleList.getModuleColors().clear();
   }

   @Generated
   public EnumSetting<HUD.HudFontType> getCustomFontType() {
      return this.customFontType;
   }

   @Generated
   public FloatSetting getScale() {
      return this.scale;
   }

   @Generated
   public BooleanSetting getAlEnabled() {
      return this.alEnabled;
   }

   @Generated
   public MultiSelectSetting<ModuleCategory> getShownCategories() {
      return this.shownCategories;
   }

   @Generated
   public BooleanSetting getAlCustomFont() {
      return this.alCustomFont;
   }

   @Generated
   public FloatSetting getAlFontSize() {
      return this.alFontSize;
   }

   @Generated
   public BooleanSetting getAlTextShadow() {
      return this.alTextShadow;
   }

   @Generated
   public EnumSetting<HUD.NameFormatting> getAlModuleNameFormatting() {
      return this.alModuleNameFormatting;
   }

   @Generated
   public EnumSetting<HUD.SuffixStyle> getAlSuffixType() {
      return this.alSuffixType;
   }

   @Generated
   public SettingGroup getTextGroup() {
      return this.text;
   }

   @Generated
   public EnumSetting<HUD.TextColorMode> getAlTextColor() {
      return this.alTextColor;
   }

   @Generated
   public BooleanSetting getAlClickguiColor() {
      return this.alClickguiColor;
   }

   @Generated
   public ColorSetting getAlColorOne() {
      return this.alColorOne;
   }

   @Generated
   public ColorSetting getAlColorTwo() {
      return this.alColorTwo;
   }

   @Generated
   public FloatSetting getAlFadeOffset() {
      return this.alFadeOffset;
   }

   @Generated
   public SettingGroup getColorsGroup() {
      return this.colors;
   }

   @Generated
   public BooleanSetting getAlBackground() {
      return this.alBackground;
   }

   @Generated
   public ColorSetting getAlBackgroundColor() {
      return this.alBackgroundColor;
   }

   @Generated
   public IntegerSetting getAlBackgroundOpacity() {
      return this.alBackgroundOpacity;
   }

   @Generated
   public BooleanSetting getAlBackgroundColoredGlow() {
      return this.alBackgroundColoredGlow;
   }

   @Generated
   public BooleanSetting getAlRounded() {
      return this.alRounded;
   }

   @Generated
   public FloatSetting getAlRadius() {
      return this.alRadius;
   }

   @Generated
   public SettingGroup getBackgroundGroup() {
      return this.background;
   }

   @Generated
   public BooleanSetting getAlSidebar() {
      return this.alSidebar;
   }

   @Generated
   public EnumSetting<HUD.SidebarStyle> getAlSidebarType() {
      return this.alSidebarType;
   }

   @Generated
   public FloatSetting getAlOutlineWidth() {
      return this.alOutlineWidth;
   }

   @Generated
   public EnumSetting<HUD.SidebarColorMode> getAlSidebarColor() {
      return this.alSidebarColor;
   }

   @Generated
   public ColorSetting getAlColorOneSb() {
      return this.alColorOneSb;
   }

   @Generated
   public ColorSetting getAlColorTwoSb() {
      return this.alColorTwoSb;
   }

   @Generated
   public FloatSetting getAlFadeOffsetSb() {
      return this.alFadeOffsetSb;
   }

   @Generated
   public SettingGroup getSidebarGroup() {
      return this.sidebar;
   }

   @Generated
   public IntegerSetting getAlOffset() {
      return this.alOffset;
   }

   @Generated
   public IntegerSetting getAlSpacing() {
      return this.alSpacing;
   }

   @Generated
   public FloatSetting getAlHorSpacing() {
      return this.alHorSpacing;
   }

   @Generated
   public SettingGroup getLayoutGroup() {
      return this.layout;
   }

   @Generated
   public SettingGroup getModuleListGroup() {
      return this.moduleList;
   }

   @Generated
   public BooleanSetting getWmEnabled() {
      return this.wmEnabled;
   }

   @Generated
   public EnumSetting<HUD.WatermarkMode> getWmMode() {
      return this.wmMode;
   }

   @Generated
   public StringSetting getWmClientname() {
      return this.wmClientname;
   }

   @Generated
   public BooleanSetting getWmCustomFont() {
      return this.wmCustomFont;
   }

   @Generated
   public EnumSetting<HUD.ColorMode> getWmColor() {
      return this.wmColor;
   }

   @Generated
   public ColorSetting getWmColorOne() {
      return this.wmColorOne;
   }

   @Generated
   public ColorSetting getWmColorTwo() {
      return this.wmColorTwo;
   }

   @Generated
   public SettingGroup getWatermarkGroup() {
      return this.watermark;
   }

   @Generated
   public BooleanSetting getInfoFpsEnabled() {
      return this.infoFpsEnabled;
   }

   @Generated
   public BooleanSetting getInfoBpsEnabled() {
      return this.infoBpsEnabled;
   }

   @Generated
   public BooleanSetting getInfoBuildEnabled() {
      return this.infoBuildEnabled;
   }

   @Generated
   public BooleanSetting getInfoCustomFont() {
      return this.infoCustomFont;
   }

   @Generated
   public EnumSetting<HUD.ColorMode> getInfoPrefixColor() {
      return this.infoPrefixColor;
   }

   @Generated
   public ColorSetting getInfoPrefixColOne() {
      return this.infoPrefixColOne;
   }

   @Generated
   public ColorSetting getInfoPrefixColTwo() {
      return this.infoPrefixColTwo;
   }

   @Generated
   public SettingGroup getInformationGroup() {
      return this.information;
   }

   @Generated
   public BooleanSetting getPotEnabled() {
      return this.potEnabled;
   }

   @Generated
   public BooleanSetting getPotShowIcons() {
      return this.potShowIcons;
   }

   @Generated
   public BooleanSetting getPotCustomFont() {
      return this.potCustomFont;
   }

   @Generated
   public SettingGroup getPotionsGroup() {
      return this.potions;
   }

   @Generated
   public BooleanSetting getPitEventTracker() {
      return this.pitEventTracker;
   }

   @Generated
   public EnumSetting<HUD.PitEventTrackerStyle> getPitEventTrackerStyle() {
      return this.pitEventTrackerStyle;
   }

   @Generated
   public BooleanSetting getPitEventTrackerRunning() {
      return this.pitEventTrackerRunning;
   }

   @Generated
   public BooleanSetting getPitEventTrackerMajor() {
      return this.pitEventTrackerMajor;
   }

   @Generated
   public BooleanSetting getPitEventTrackerHideTitle() {
      return this.pitEventTrackerHideTitle;
   }

   @Generated
   public SettingGroup getPitEventTrackerGroup() {
      return this.pitEventTracker2;
   }

   @Generated
   public RenderTask getRectTask() {
      return this.rectTask;
   }

   @Generated
   public RenderTask getBackdropTask() {
      return this.backdropTask;
   }

   @Generated
   public RenderTask getBackdropSteppedTask() {
      return this.backdropSteppedTask;
   }

   @Generated
   public RenderTask getRoundedTask() {
      return this.roundedTask;
   }

   @Generated
   public RenderTask getSteppedTask() {
      return this.steppedTask;
   }

   @Generated
   public RenderTask getFontTask() {
      return this.fontTask;
   }

   @Generated
   public RenderTask on() {
      return this.textTask;
   }

   @Generated
   public RenderTask getPanelTask() {
      return this.panelTask;
   }

   @Generated
   public RenderTask getIconTask() {
      return this.iconTask;
   }

   @Generated
   public RenderTask getOutlineTask() {
      return this.outlineTask;
   }

   @Generated
   public EffectBackdrop getBackdrop() {
      return this.backdrop;
   }

   @Generated
   public long getRebuildCount() {
      return this.rebuildCount;
   }

   @Generated
   public List<DraggableComponent> getDraggableComponents() {
      return this.draggableComponents;
   }

   @Generated
   public List<HudComponent> getComponents() {
      return this.components;
   }

   @Generated
   public HudModuleList getModuleListComponent() {
      return this.moduleListComponent;
   }

   @Generated
   public HUD x(boolean flag) {
      this.dirty = flag;
      return this;
   }

   @Generated
   public boolean isDirty() {
      return this.dirty;
   }

   @Generated
   public HUD setModuleListComponent(HudModuleList hudModuleList) {
      this.moduleListComponent = hudModuleList;
      return this;
   }

   public enum ColorMode implements DisplayNameProvider {
      SYNC("Sync with Modules"),
      STATIC("Static"),
      GRADIENT("Gradient"),
      PULSING("Pulsing");

      private final String displayName;

      @Override
      public String displayName() {
         return this.displayName;
      }

      @Generated
      ColorMode(String text) {
         this.displayName = text;
      }
   }

   public enum HudFontType implements DisplayNameProvider {
      ROBOTO("Roboto", () -> MoonClient.getInstance().getMsdfFonts().getFont(FontType.ROBOTO_MEDIUM)),
      PRODUCT_SANS("Product Sans", () -> MoonClient.getInstance().getMsdfFonts().getFont(FontType.PRODUCT_SANS)),
      SF_UI("San Francisco", () -> MoonClient.getInstance().getMsdfFonts().getFont(FontType.SF_UI)),
      VOLTE("Volte", () -> MoonClient.getInstance().getMsdfFonts().getFont(FontType.VOLTE_SEMI_BOLD));

      private final String displayName;
      private final Supplier<Font> supplier;

      @Generated
      @Override
      public String displayName() {
         return this.displayName;
      }

      @Generated
      public Supplier<Font> supplier() {
         return this.supplier;
      }

      @Generated
      HudFontType(String text, Supplier<Font> supplier2) {
         this.displayName = text;
         this.supplier = supplier2;
      }
   }

   public enum NameFormatting implements DisplayNameProvider {
      NORMAL("Normal", text -> text),
      LOWER("Lower", String::toLowerCase);

      private final String displayName;
      private final Function<String, String> formatter;

      @Generated
      @Override
      public String displayName() {
         return this.displayName;
      }

      @Generated
      public Function<String, String> formatter() {
         return this.formatter;
      }

      @Generated
      NameFormatting(String text, Function<String, String> function) {
         this.displayName = text;
         this.formatter = function;
      }
   }

   public enum PitEventTrackerStyle implements DisplayNameProvider {
      MODERN("Modern"),
      VANILLA("Vanilla");

      private final String displayName;

      @Generated
      @Override
      public String displayName() {
         return this.displayName;
      }

      @Generated
      PitEventTrackerStyle(String text) {
         this.displayName = text;
      }
   }

   public enum SidebarColorMode implements DisplayNameProvider {
      SYNC("Sync"),
      STATIC("Static"),
      GRADIENT("Gradient"),
      PULSING("Pulsing");

      private final String displayName;

      @Override
      public String displayName() {
         return this.displayName;
      }

      @Generated
      SidebarColorMode(String text) {
         this.displayName = text;
      }
   }

   public enum SidebarStyle implements DisplayNameProvider {
      RIGHT("Right"),
      LEFT("Left"),
      OUTLINE("Outline");

      private final String displayName;

      @Generated
      @Override
      public String displayName() {
         return this.displayName;
      }

      @Generated
      SidebarStyle(String text) {
         this.displayName = text;
      }
   }

   public enum SuffixStyle implements DisplayNameProvider {
      SPACE("Space"),
      DASH("Dash (-)"),
      BRACES("Braces ()"),
      NONE("None");

      private final String displayName;

      @Override
      public String displayName() {
         return this.displayName;
      }

      @Generated
      SuffixStyle(String text) {
         this.displayName = text;
      }
   }

   public enum TextColorMode implements DisplayNameProvider {
      STATIC("Static"),
      GRADIENT("Gradient"),
      PULSING("Pulsing"),
      INDIVIDUAL("Individual"),
      MOON("Moon"),
      ASTOLFO("Astolfo");

      private final String displayName;

      @Override
      public String displayName() {
         return this.displayName;
      }

      @Generated
      TextColorMode(String text) {
         this.displayName = text;
      }
   }

   public enum WatermarkMode implements DisplayNameProvider {
      TEXT("Text"),
      LOGO("Logo"),
      INFORMATIVE("Informative");

      private final String displayName;

      @Generated
      @Override
      public String displayName() {
         return this.displayName;
      }

      @Generated
      WatermarkMode(String text) {
         this.displayName = text;
      }
   }
}
