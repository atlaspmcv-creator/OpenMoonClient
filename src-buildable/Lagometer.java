import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiIngame;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.settings.GameSettings;
import org.lwjgl.opengl.GL11;

public class Lagometer {
   private static Minecraft minecraft;
   private static GameSettings gameSettings;
   private static net.minecraft.profiler.Profiler profiler;
   public static boolean active = false;
   public static Lagometer.FrameTimer timerTick = new Lagometer.FrameTimer();
   public static Lagometer.FrameTimer aUXX = new Lagometer.FrameTimer();
   public static Lagometer.FrameTimer timerChunkUpload = new Lagometer.FrameTimer();
   public static Lagometer.FrameTimer timerChunkUpdate = new Lagometer.FrameTimer();
   public static Lagometer.FrameTimer timerVisibility = new Lagometer.FrameTimer();
   public static Lagometer.FrameTimer timerTerrain = new Lagometer.FrameTimer();
   public static Lagometer.FrameTimer timerServer = new Lagometer.FrameTimer();
   private static final long[] timesFrame = new long[512];
   private static final long[] timesTick = new long[512];
   private static final long[] timesScheduledExecutables = new long[512];
   private static final long[] timesChunkUpload = new long[512];
   private static final long[] timesChunkUpdate = new long[512];
   private static final long[] timesVisibility = new long[512];
   private static final long[] timesTerrain = new long[512];
   private static final long[] timesServer = new long[512];
   private static final boolean[] gcs = new boolean[512];
   private static int numRecordedFrameTimes = 0;
   private static long prevFrameTimeNano = -1L;
   private static long renderTimeNano = 0L;

   public static void updateLagometer() {
      if (minecraft == null) {
         minecraft = Minecraft.getMinecraft();
         gameSettings = minecraft.gameSettings;
         profiler = minecraft.mcProfiler;
      }

      if (gameSettings.showDebugInfo && (gameSettings.ofLagometer || gameSettings.showLagometer)) {
         active = true;
         long longValue = System.nanoTime();
         if (prevFrameTimeNano == -1L) {
            prevFrameTimeNano = longValue;
         } else {
            int value = numRecordedFrameTimes & timesFrame.length - 1;
            numRecordedFrameTimes++;
            boolean flag = MemoryMonitor.isGcEvent();
            timesFrame[value] = longValue - prevFrameTimeNano - renderTimeNano;
            timesTick[value] = timerTick.elapsedNanos;
            timesScheduledExecutables[value] = aUXX.elapsedNanos;
            timesChunkUpload[value] = timerChunkUpload.elapsedNanos;
            timesChunkUpdate[value] = timerChunkUpdate.elapsedNanos;
            timesVisibility[value] = timerVisibility.elapsedNanos;
            timesTerrain[value] = timerTerrain.elapsedNanos;
            timesServer[value] = timerServer.elapsedNanos;
            gcs[value] = flag;
            timerTick.reset();
            aUXX.reset();
            timerVisibility.reset();
            timerChunkUpdate.reset();
            timerChunkUpload.reset();
            timerTerrain.reset();
            timerServer.reset();
            prevFrameTimeNano = System.nanoTime();
         }
      } else {
         active = false;
         prevFrameTimeNano = -1L;
      }
   }

   public static void showLagometer(ScaledResolution scaledResolution) {
      if (gameSettings != null && (gameSettings.ofLagometer || gameSettings.showLagometer)) {
         long longValue = System.nanoTime();
         GlStateManager.clear(256);
         GlStateManager.matrixMode(5889);
         GlStateManager.pushMatrix();
         GlStateManager.enableColorMaterial();
         GlStateManager.loadIdentity();
         GlStateManager.ortho(0.0, minecraft.displayWidth, minecraft.displayHeight, 0.0, 1000.0, 3000.0);
         GlStateManager.matrixMode(5888);
         GlStateManager.pushMatrix();
         GlStateManager.loadIdentity();
         GlStateManager.translate(0.0F, 0.0F, -2000.0F);
         GL11.glLineWidth(1.0F);
         GlStateManager.disableTexture2D();
         Tessellator tessellator = Tessellator.getInstance();
         WorldRenderer worldRenderer = tessellator.getWorldRenderer();
         worldRenderer.begin(1, DefaultVertexFormats.aqE);

         for (int value = 0; value < timesFrame.length; value++) {
            int value2 = (value - numRecordedFrameTimes & timesFrame.length - 1) * 100 / timesFrame.length;
            value2 += 155;
            float floatValue = minecraft.displayHeight;
            long longValue2 = 0L;
            if (gcs[value]) {
               renderTime(value, timesFrame[value], value2, value2 / 2, 0, floatValue, worldRenderer);
            } else {
               renderTime(value, timesFrame[value], value2, value2, value2, floatValue, worldRenderer);
               floatValue -= (float)renderTime(value, timesServer[value], value2 / 2, value2 / 2, value2 / 2, floatValue, worldRenderer);
               floatValue -= (float)renderTime(value, timesTerrain[value], 0, value2, 0, floatValue, worldRenderer);
               floatValue -= (float)renderTime(value, timesVisibility[value], value2, value2, 0, floatValue, worldRenderer);
               floatValue -= (float)renderTime(value, timesChunkUpdate[value], value2, 0, 0, floatValue, worldRenderer);
               floatValue -= (float)renderTime(value, timesChunkUpload[value], value2, 0, value2, floatValue, worldRenderer);
               floatValue -= (float)renderTime(value, timesScheduledExecutables[value], 0, 0, value2, floatValue, worldRenderer);
               float floatValue2 = floatValue - (float)renderTime(value, timesTick[value], 0, value2, value2, floatValue, worldRenderer);
            }
         }

         renderTimeDivider(0, timesFrame.length, 33333333L, 196, 196, 196, minecraft.displayHeight, worldRenderer);
         renderTimeDivider(0, timesFrame.length, 16666666L, 196, 196, 196, minecraft.displayHeight, worldRenderer);
         tessellator.draw();
         GlStateManager.enableTexture2D();
         int value3 = minecraft.displayHeight - 80;
         int value4 = minecraft.displayHeight - 160;
         minecraft.fontRendererObj.b("30", 2.0F, value4 + 1, -8947849);
         minecraft.fontRendererObj.b("30", 1.0F, value4, -3881788);
         minecraft.fontRendererObj.b("60", 2.0F, value3 + 1, -8947849);
         minecraft.fontRendererObj.b("60", 1.0F, value3, -3881788);
         GlStateManager.matrixMode(5889);
         GlStateManager.popMatrix();
         GlStateManager.matrixMode(5888);
         GlStateManager.popMatrix();
         GlStateManager.enableTexture2D();
         float floatValue3 = 1.0F - (float)((System.currentTimeMillis() - MemoryMonitor.getStartTimeMs()) / 1000.0);
         floatValue3 = OptiFineConfig.limit(floatValue3, 0.0F, 1.0F);
         int value5 = (int)(170.0F + floatValue3 * 85.0F);
         int value6 = (int)(100.0F + floatValue3 * 55.0F);
         int value7 = (int)(10.0F + floatValue3 * 10.0F);
         int value8 = value5 << 16 | value6 << 8 | value7;
         int value9 = 512 / scaledResolution.getScaleFactor() + 2;
         int value10 = minecraft.displayHeight / scaledResolution.getScaleFactor() - 8;
         GuiIngame guiIngame = minecraft.ingameGUI;
         GuiIngame.drawRect(value9 - 1, value10 - 1, value9 + 50, value10 + 10, -1605349296);
         minecraft.fontRendererObj.b(" " + MemoryMonitor.getAllocationRateMb() + " MB/s", value9, value10, value8);
         renderTimeNano = System.nanoTime() - longValue;
      }
   }

   private static long renderTime(int value, long longValue, int value2, int value3, int value4, float floatValue, WorldRenderer worldRenderer) {
      long longValue2 = longValue / 200000L;
      if (longValue2 < 3L) {
         return 0L;
      }

      worldRenderer.pos(value + 0.5F, floatValue - (float)longValue2 + 0.5F, 0.0).color(value2, value3, value4, 255).endVertex();
      worldRenderer.pos(value + 0.5F, floatValue + 0.5F, 0.0).color(value2, value3, value4, 255).endVertex();
      return longValue2;
   }

   private static long renderTimeDivider(int value, int value2, long longValue, int value3, int value4, int value5, float floatValue, WorldRenderer worldRenderer) {
      long longValue2 = longValue / 200000L;
      if (longValue2 < 3L) {
         return 0L;
      }

      worldRenderer.pos(value + 0.5F, floatValue - (float)longValue2 + 0.5F, 0.0).color(value3, value4, value5, 255).endVertex();
      worldRenderer.pos(value2 + 0.5F, floatValue - (float)longValue2 + 0.5F, 0.0).color(value3, value4, value5, 255).endVertex();
      return longValue2;
   }

   public static boolean isActive() {
      return active;
   }

   public static class FrameTimer {
      public long startNanos = 0L;
      public long elapsedNanos = 0L;

      public void start() {
         if (Lagometer.active && this.startNanos == 0L) {
            this.startNanos = System.nanoTime();
         }
      }

      public void stop() {
         if (Lagometer.active && this.startNanos != 0L) {
            this.elapsedNanos = this.elapsedNanos + (System.nanoTime() - this.startNanos);
            this.startNanos = 0L;
         }
      }

      private void reset() {
         this.elapsedNanos = 0L;
         this.startNanos = 0L;
      }
   }
}
