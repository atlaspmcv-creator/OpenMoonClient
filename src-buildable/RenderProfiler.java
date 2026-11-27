import com.moon.events.priority.Priority;
import com.moon.events.subscription.Subscribe;
import lombok.Generated;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.shader.Framebuffer;

public class RenderProfiler extends Module {
   private static final ProfilerSection ue = Profiler.av("Profiler overlay");
   private static final long uf = 250L;
   private static final int[] ug = new int[]{0, 1, 2, 4, 7};
   private static final int[] uh = new int[]{0, 1, 2, 3};
   private static final int[] ui = new int[]{0, 1, 2};
   private static final int uj = 4;
   private static final int uk = 4;
   private static final int ul = 10;
   private static final int um = 6;
   private static final int un = -1341124588;
   private static final int uo = -11141121;
   private static final int up = -6645082;
   private static final int uq = -1644821;
   private static final int ur = -20400;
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
   private final Framebuffer uy = new Framebuffer(1, 1, false);
   private long uz;
   private boolean uA;

   public RenderProfiler(String text, String text2, String text3, ModuleCategory moduleCategory) {
      super(text, text2, text3, moduleCategory);
   }

   @Override
   public void onEnable() {
      Profiler.K(this.gpuTiming.getValue());
      this.uA = false;
   }

   @Override
   public void onDisable() {
      Profiler.disable();
      this.uA = false;
   }

   @Subscribe(priority = Priority.LOWEST)
   public void a(PostRenderEvent postRenderEvent) {
      try (RenderProfiler$Scope renderProfiler$Scope = ue.sr()) {
         if (this.uy.framebufferWidth != mc.displayWidth || this.uy.framebufferHeight != mc.displayHeight) {
            FramebufferUtils.resize(this.uy, mc.displayWidth, mc.displayHeight);
            this.uA = false;
         }

         long longValue = System.currentTimeMillis();
         if (!this.uA || longValue - this.uz >= 250L) {
            this.a(Profiler.H(this.windowFrames.getValue()));
            this.uz = longValue;
            this.uA = true;
         }

         this.oH();
      }
   }

   private void a(ProfilerReport profilerReport) {
      Framebuffer framebuffer = mc.getFramebuffer();
      this.uy.bindFramebuffer(true);
      FramebufferUtils.clear();
      GlStateManager.bq(true);

      try {
         GlStateManager.RH();
         GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
         this.b(profilerReport);
      } finally {
         GlStateManager.bq(false);
         framebuffer.bindFramebuffer(true);
      }
   }

   private void oH() {
      GlStateManager.disableDepth();
      GlStateManager.Rz();
      GlStateManager.RH();
      GlStateManager.enableTexture2D();
      GlStateManager.tryBlendFuncSeparate(1, 771, 1, 771);
      FramebufferBlit.a(this.uy.framebufferTexture, 1.0F, 1.0F, 1.0F, 1.0F);
      GlStateManager.bindTexture(0);
      GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
      GlStateManager.LH();
      GlStateManager.enableDepth();
   }

   private void b(ProfilerReport profilerReport) {
      FontRenderer fontRenderer = mc.fontRendererObj;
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
      value = Math.max(value, this.a(fontRenderer, table, ug));
      value2 += 6 + this.a(fontRenderer, table);
      if (this.showDispatchers.getValue() && !table2.rows().isEmpty()) {
         value = Math.max(value, this.a(fontRenderer, table2, uh));
         value2 += 6 + this.a(fontRenderer, table2);
      }

      if (this.showCounters.getValue() && !table3.rows().isEmpty()) {
         value = Math.max(value, this.a(fontRenderer, table3, ui));
         value2 += 6 + this.a(fontRenderer, table3);
      }

      Gui.drawRect(4, 4, 4 + value + 8, 4 + value2 + 8, -1341124588);
      byte byteValue = 8;
      int value3 = 8;
      fontRenderer.drawStringWithShadow(text, byteValue, value3, -11141121);
      value3 += fontRenderer.FONT_HEIGHT + 6;
      value3 = this.a(fontRenderer, table, ug, byteValue, value3);
      if (this.showDispatchers.getValue() && !table2.rows().isEmpty()) {
         value3 = this.a(fontRenderer, table2, uh, byteValue, value3 + 6);
      }

      if (this.showCounters.getValue() && !table3.rows().isEmpty()) {
         this.a(fontRenderer, table3, ui, byteValue, value3 + 6);
      }

      GlStateManager.enableDepth();
      GlStateManager.popMatrix();
   }

   private int a(FontRenderer fontRenderer, ProfilerReportFormatter.Table table, int[] valueArray, int value, int value2) {
      int[] valueArray2 = this.b(fontRenderer, table, valueArray);
      this.a(fontRenderer, table.header(), valueArray, valueArray2, value, value2, -6645082);
      value2 += fontRenderer.FONT_HEIGHT + 1;

      for (ProfilerReportFormatter.TableRow tableRow : table.rows()) {
         this.a(fontRenderer, tableRow.cells(), valueArray, valueArray2, value, value2, tableRow.heavy() ? -20400 : -1644821);
         value2 += fontRenderer.FONT_HEIGHT + 1;
      }

      return value2;
   }

   private void a(FontRenderer fontRenderer, String[] textArray, int[] valueArray, int[] valueArray2, int value, int value2, int value3) {
      int value4 = value;

      for (int value5 = 0; value5 < valueArray.length; value5++) {
         String text = textArray[valueArray[value5]];
         int value6 = value5 == 0 ? value4 : value4 + valueArray2[value5] - fontRenderer.getStringWidth(text);
         fontRenderer.drawStringWithShadow(text, value6, value2, value3);
         value4 += valueArray2[value5] + 10;
      }
   }

   private int a(FontRenderer fontRenderer, ProfilerReportFormatter.Table table, int[] valueArray) {
      int value = 0;

      for (int value2 : this.b(fontRenderer, table, valueArray)) {
         value += value2;
      }

      return value + 10 * (valueArray.length - 1);
   }

   private int a(FontRenderer fontRenderer, ProfilerReportFormatter.Table table) {
      return (table.rows().size() + 1) * (fontRenderer.FONT_HEIGHT + 1);
   }

   private int[] b(FontRenderer fontRenderer, ProfilerReportFormatter.Table table, int[] valueArray) {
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
   public BooleanSetting oI() {
      return this.gpuTiming;
   }

   @Generated
   public IntegerSetting oJ() {
      return this.windowFrames;
   }

   @Generated
   public FloatSetting oK() {
      return this.hideBelow;
   }

   @Generated
   public BooleanSetting oL() {
      return this.showDispatchers;
   }

   @Generated
   public BooleanSetting oM() {
      return this.showCounters;
   }

   @Generated
   public FloatSetting oN() {
      return this.overlayScale;
   }

   @Generated
   public Framebuffer oO() {
      return this.uy;
   }

   @Generated
   public long oP() {
      return this.uz;
   }

   @Generated
   public boolean oQ() {
      return this.uA;
   }
}
