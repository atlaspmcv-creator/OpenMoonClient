package net.minecraft.util;

import net.minecraft.client.Minecraft;

public class Timer {
   public int elapsedTicks;
   public float renderPartialTicks;
   public float timerSpeed = 1.0F;
   public float elapsedPartialTicks;
   public float ticksPerSecond;
   private double lastHRTime;
   private long lastSyncSysClock;
   private long lastSyncHRClock;
   private long counter;
   private double timeSyncAdjustment = 1.0;
   private double requestedPauseTicksStack = 0.0;

   public Timer(float var1) {
      this.ticksPerSecond = var1;
      this.lastSyncSysClock = Minecraft.getSystemTime();
      this.lastSyncHRClock = System.nanoTime() / 1000000L;
   }

   public void updateTimer() {
      long var1 = Minecraft.getSystemTime();
      long var3 = var1 - this.lastSyncSysClock;
      long var5 = System.nanoTime() / 1000000L;
      double var7 = var5 / 1000.0;
      eu var9 = new eu(this.requestedPauseTicksStack);
      MoonClient.getInstance().getEventBus().publish(var9);
      if (var3 <= 1000L && var3 >= 0L) {
         this.counter += var3;
         if (this.counter > 1000L) {
            long var10 = var5 - this.lastSyncHRClock;
            double var12 = (double)this.counter / var10;
            this.timeSyncAdjustment = this.timeSyncAdjustment + (var12 - this.timeSyncAdjustment) * 0.2F;
            this.lastSyncHRClock = var5;
            this.counter = 0L;
         }

         if (this.counter < 0L) {
            this.lastSyncHRClock = var5;
         }
      } else {
         this.lastHRTime = var7;
      }

      this.lastSyncSysClock = var1;
      double var14 = (var7 - this.lastHRTime) * this.timeSyncAdjustment;
      this.lastHRTime = var7;
      var14 = MathHelper.P(var14, 0.0, 1.0);
      this.elapsedPartialTicks = (float)(this.elapsedPartialTicks + var14 * this.timerSpeed * this.ticksPerSecond);
      if (this.requestedPauseTicksStack > this.elapsedPartialTicks) {
         this.requestedPauseTicksStack = this.requestedPauseTicksStack - this.elapsedPartialTicks;
         this.elapsedPartialTicks = 0.0F;
      } else {
         this.elapsedPartialTicks = (float)(this.elapsedPartialTicks - this.requestedPauseTicksStack);
         this.requestedPauseTicksStack = 0.0;
      }

      this.elapsedPartialTicks = this.elapsedPartialTicks + var9.dp();
      this.requestedPauseTicksStack = Math.max(var9.dq(), this.requestedPauseTicksStack);
      this.elapsedTicks = (int)this.elapsedPartialTicks;
      this.elapsedPartialTicks = this.elapsedPartialTicks - this.elapsedTicks;
      if (this.elapsedTicks > 10 + var9.dp()) {
         this.elapsedTicks = 10 + var9.dp();
      }

      this.renderPartialTicks = this.elapsedPartialTicks;
   }
}
