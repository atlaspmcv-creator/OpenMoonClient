import com.moon.events.priority.Priority;
import com.moon.events.subscription.Subscribe;
import lombok.Generated;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.shader.Framebuffer;

public class RenderProfiler extends Module {
   private static final ProfilerSection overlaySection = Profiler.gpuSection("Profiler overlay");
   private static final long refreshIntervalMs = 250L;
   private static final int[] sectionColumns = new int[]{0, 1, 2, 4, 7};
   private static final int[] dispatcherColumns = new int[]{0, 1, 2, 3};
   private static final int[] counterColumns = new int[]{0, 1, 2};
   private static final int panelX = 4;
   private static final int panelY = 4;
   private static final int columnGap = 10;
   private static final int rowGap = 6;
   private static final int backgroundColor = -1341124588;
   private static final int titleColor = -11141121;
   private static final int up = -6645082;
   private static final int rowColor = -1644821;
   private static final int heavyRowColor = -20400;
   private final BooleanSetting gpuTiming = BooleanSetting.builder("gpu-timing")
      .defaultValue("GPU Timing", true)
      .tooltip("Measures GPU time with timer queries, results arrive a few frames late")
      .onChange((booleanValue, booleanValue2) -> Profiler.L(booleanValue2))
      .build();
   private final IntegerSetting windowFrames = IntegerSetting.builder("window-frames").range("Average Frames", 120, 10, 240, 10).build();
   private final FloatSetting hideBelow = FloatSetting.builder("hide-below").range("Hide Below (ms)", 0.02F, 0.0F, 1.0F, 0.01F).build();
   private final BooleanSetting showDispatchers = BooleanSetting.builder("show-dispatchers").defaultValue("Show Dispatchers", true).build();
   private final BooleanSetting showCounters = BooleanSetting.builder("show-counters").defaultValue("Show Counters", true).build();
   private final FloatSetting overlayScale = FloatSetting.builder("overlay-scale").range("Overlay Scale", 0.75F, 0.5F, 1.0F, 0.05F).build();
   private final Framebuffer framebuffer = new Framebuffer(1, 1, false);
   private long lastUpdate;
   private boolean hasReported;

   public RenderProfiler(String text, String text2, String text3, ModuleCategory moduleCategory) {
      super(text, text2, text3, moduleCategory);
   }

   @Override
   public void onEnable() {
      Profiler.K(this.gpuTiming.getValue());
      this.hasReported = false;
   }

   @Override
   public void onDisable() {
      Profiler.disable();
      this.hasReported = false;
   }

   @Subscribe(priority = Priority.LOWEST)
   public void onPostRender(PostRenderEvent postRenderEvent) {
      try (RenderProfiler$Scope renderProfiler$Scope = overlaySection.scope()) {
         if (this.framebuffer.framebufferWidth != minecraft.displayWidth || this.framebuffer.framebufferHeight != minecraft.displayHeight) {
            FramebufferUtils.resize(this.framebuffer, minecraft.displayWidth, minecraft.displayHeight);
            this.hasReported = false;
         }

         long longValue = System.currentTimeMillis();
         if (!this.hasReported || longValue - this.lastUpdate >= 250L) {
            this.renderReport(Profiler.H(this.windowFrames.getValue()));
            this.lastUpdate = longValue;
            this.hasReported = true;
         }

         this.drawOverlay();
      }
   }

   private void renderReport(ProfilerReport profilerReport) {
      Framebuffer framebuffer = minecraft.getFramebuffer();
      this.framebuffer.bindFramebuffer(true);
      FramebufferUtils.clear();
      GlStateManager.bq(true);

      try {
         GlStateManager.RH();
         GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
         this.drawReport(profilerReport);
      } finally {
         GlStateManager.bq(false);
         framebuffer.bindFramebuffer(true);
      }
   }

   private void drawOverlay() {
      GlStateManager.disableDepth();
      GlStateManager.Rz();
      GlStateManager.RH();
      GlStateManager.enableTexture2D();
      GlStateManager.tryBlendFuncSeparate(1, 771, 1, 771);
      FramebufferBlit.blitToScreen(this.framebuffer.framebufferTexture, 1.0F, 1.0F, 1.0F, 1.0F);
      GlStateManager.bindTexture(0);
      GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
      GlStateManager.LH();
      GlStateManager.enableDepth();
   }

   private void drawReport(ProfilerReport profilerReport) {
      FontRenderer fontRenderer = minecraft.fontRendererObj;
      float floatValue = this.overlayScale.getValue();
      GlStateManager.pushMatrix();
      GlStateManager.scale(floatValue, floatValue, 1.0F);
      GlStateManager.disableDepth();
      GlStateManager.RH();
      String text = ProfilerReportFormatter.formatSummary(profilerReport);
      ProfilerReportFormatter.Table table = ProfilerReportFormatter.formatSections(profilerReport, this.hideBelow.getValue().floatValue());
      ProfilerReportFormatter.Table table2 = ProfilerReportFormatter.formatDispatchers(profilerReport);
      ProfilerReportFormatter.Table table3 = ProfilerReportFormatter.formatCounters(profilerReport);
      int value = fontRenderer.getStringWidth(text);
      int value2 = fontRenderer.FONT_HEIGHT;
      value = Math.max(value, this.measureTableWidth(fontRenderer, table, sectionColumns));
      value2 += 6 + this.tableHeight(fontRenderer, table);
      if (this.showDispatchers.getValue() && !table2.rows().isEmpty()) {
         value = Math.max(value, this.measureTableWidth(fontRenderer, table2, dispatcherColumns));
         value2 += 6 + this.tableHeight(fontRenderer, table2);
      }

      if (this.showCounters.getValue() && !table3.rows().isEmpty()) {
         value = Math.max(value, this.measureTableWidth(fontRenderer, table3, counterColumns));
         value2 += 6 + this.tableHeight(fontRenderer, table3);
      }

      Gui.drawRect(4, 4, 4 + value + 8, 4 + value2 + 8, -1341124588);
      byte byteValue = 8;
      int value3 = 8;
      fontRenderer.drawStringWithShadow(text, byteValue, value3, -11141121);
      value3 += fontRenderer.FONT_HEIGHT + 6;
      value3 = this.drawTable(fontRenderer, table, sectionColumns, byteValue, value3);
      if (this.showDispatchers.getValue() && !table2.rows().isEmpty()) {
         value3 = this.drawTable(fontRenderer, table2, dispatcherColumns, byteValue, value3 + 6);
      }

      if (this.showCounters.getValue() && !table3.rows().isEmpty()) {
         this.drawTable(fontRenderer, table3, counterColumns, byteValue, value3 + 6);
      }

      GlStateManager.enableDepth();
      GlStateManager.popMatrix();
   }

   private int drawTable(FontRenderer fontRenderer, ProfilerReportFormatter.Table table, int[] valueArray, int value, int value2) {
      int[] valueArray2 = this.measureColumnWidths(fontRenderer, table, valueArray);
      this.drawRow(fontRenderer, table.header(), valueArray, valueArray2, value, value2, -6645082);
      value2 += fontRenderer.FONT_HEIGHT + 1;

      for (ProfilerReportFormatter.TableRow tableRow : table.rows()) {
         this.drawRow(fontRenderer, tableRow.cells(), valueArray, valueArray2, value, value2, tableRow.heavy() ? -20400 : -1644821);
         value2 += fontRenderer.FONT_HEIGHT + 1;
      }

      return value2;
   }

   private void drawRow(FontRenderer fontRenderer, String[] textArray, int[] valueArray, int[] valueArray2, int value, int value2, int value3) {
      int value4 = value;

      for (int value5 = 0; value5 < valueArray.length; value5++) {
         String text = textArray[valueArray[value5]];
         int value6 = value5 == 0 ? value4 : value4 + valueArray2[value5] - fontRenderer.getStringWidth(text);
         fontRenderer.drawStringWithShadow(text, value6, value2, value3);
         value4 += valueArray2[value5] + 10;
      }
   }

   private int measureTableWidth(FontRenderer fontRenderer, ProfilerReportFormatter.Table table, int[] valueArray) {
      int value = 0;

      for (int value2 : this.measureColumnWidths(fontRenderer, table, valueArray)) {
         value += value2;
      }

      return value + 10 * (valueArray.length - 1);
   }

   private int tableHeight(FontRenderer fontRenderer, ProfilerReportFormatter.Table table) {
      return (table.rows().size() + 1) * (fontRenderer.FONT_HEIGHT + 1);
   }

   private int[] measureColumnWidths(FontRenderer fontRenderer, ProfilerReportFormatter.Table table, int[] valueArray) {
      int[] valueArray2 = new int[valueArray.length];

      for (int value = 0; value < valueArray.length; value++) {
         valueArray2[value] = fontRenderer.getStringWidth(table.header()[valueArray[value]]);

         for (ProfilerReportFormatter.TableRow tableRow : table.rows()) {
            valueArray2[value] = Math.max(valueArray2[value], fontRenderer.getStringWidth(tableRow.cells()[valueArray[value]]));
         }
      }

      return valueArray2;
   }

   @Generated
   public BooleanSetting getGpuTiming() {
      return this.gpuTiming;
   }

   @Generated
   public IntegerSetting getWindowFrames() {
      return this.windowFrames;
   }

   @Generated
   public FloatSetting getHideBelow() {
      return this.hideBelow;
   }

   @Generated
   public BooleanSetting getShowDispatchers() {
      return this.showDispatchers;
   }

   @Generated
   public BooleanSetting getShowCounters() {
      return this.showCounters;
   }

   @Generated
   public FloatSetting getOverlayScale() {
      return this.overlayScale;
   }

   @Generated
   public Framebuffer getFramebuffer() {
      return this.framebuffer;
   }

   @Generated
   public long getLastUpdate() {
      return this.lastUpdate;
   }

   @Generated
   public boolean hasReport() {
      return this.hasReported;
   }
}
