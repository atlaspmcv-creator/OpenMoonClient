package net.minecraft.profiler;

public interface IPlayerUsage {
   void addServerStatsToSnooper(PlayerUsageSnooper var1);

   void b(PlayerUsageSnooper var1);

   boolean isSnooperEnabled();
}
