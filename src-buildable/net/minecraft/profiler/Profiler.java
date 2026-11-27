package net.minecraft.profiler;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Profiler {
   private static final Logger logger = LogManager.getLogger();
   private final List<String> sectionList = Lists.newArrayList();
   private final List<Long> timestampList = Lists.newArrayList();
   public boolean profilingEnabled;
   private String profilingSection = "";
   private final Map<String, Long> profilingMap = Maps.newHashMap();
   public boolean profilerGlobalEnabled = true;
   private boolean profilerLocalEnabled = this.profilerGlobalEnabled;
   private static final String aEC = "scheduledExecutables";
   private static final String aED = "tick";
   private static final String aEE = "preRenderErrors";
   private static final String aEF = "render";
   private static final String aEG = "display";
   private static final int aEH = "scheduledExecutables".hashCode();
   private static final int aEI = "tick".hashCode();
   private static final int aEJ = "preRenderErrors".hashCode();
   private static final int aEK = "render".hashCode();
   private static final int aEL = "display".hashCode();

   public void clearProfiling() {
      this.profilingMap.clear();
      this.profilingSection = "";
      this.sectionList.clear();
      this.profilerLocalEnabled = this.profilerGlobalEnabled;
   }

   public void ff(String var1) {
      if (coc.aIt()) {
         int var2 = var1.hashCode();
         if (var2 == aEH && var1.equals("scheduledExecutables")) {
            coc.aUXX.aJy();
         } else if (var2 == aEI && var1.equals("tick") && cak.avL()) {
            coc.aUXX.aJz();
            coc.aUW.aJy();
         } else if (var2 == aEJ && var1.equals("preRenderErrors")) {
            coc.aUW.aJz();
         }
      }

      if (this.profilerLocalEnabled && this.profilingEnabled) {
         if (this.profilingSection.length() > 0) {
            this.profilingSection = this.profilingSection + ".";
         }

         this.profilingSection = this.profilingSection + var1;
         this.sectionList.add(this.profilingSection);
         this.timestampList.add(System.nanoTime());
      }
   }

   public void endSection() {
      if (this.profilerLocalEnabled && this.profilingEnabled) {
         long var1 = System.nanoTime();
         long var3 = this.timestampList.remove(this.timestampList.size() - 1);
         this.sectionList.remove(this.sectionList.size() - 1);
         long var5 = var1 - var3;
         if (this.profilingMap.containsKey(this.profilingSection)) {
            this.profilingMap.put(this.profilingSection, this.profilingMap.get(this.profilingSection) + var5);
         } else {
            this.profilingMap.put(this.profilingSection, var5);
         }

         if (var5 > 100000000L) {
            logger.warn("Something's taking too long! '" + this.profilingSection + "' took aprox " + var5 / 1000000.0 + " ms");
         }

         this.profilingSection = !this.sectionList.isEmpty() ? this.sectionList.get(this.sectionList.size() - 1) : "";
      }
   }

   public List<net.minecraft.profiler.Profiler.Result> getProfilingData(String var1) {
      if (!this.profilingEnabled) {
         return null;
      }

      long var2 = this.profilingMap.getOrDefault("root", 0L);
      long var4 = this.profilingMap.getOrDefault(var1, -1L);
      ArrayList var6 = Lists.newArrayList();
      if (var1.length() > 0) {
         var1 = var1 + ".";
      }

      long var7 = 0L;

      for (String var10 : this.profilingMap.keySet()) {
         if (var10.length() > var1.length() && var10.startsWith(var1) && var10.indexOf(".", var1.length() + 1) < 0) {
            var7 += this.profilingMap.get(var10);
         }
      }

      float var19 = (float)var7;
      if (var7 < var4) {
         var7 = var4;
      }

      if (var2 < var7) {
         var2 = var7;
      }

      for (String var11 : this.profilingMap.keySet()) {
         if (var11.length() > var1.length() && var11.startsWith(var1) && var11.indexOf(".", var1.length() + 1) < 0) {
            long var12 = this.profilingMap.get(var11);
            double var14 = var12 * 100.0 / var7;
            double var16 = var12 * 100.0 / var2;
            String var18 = var11.substring(var1.length());
            var6.add(new net.minecraft.profiler.Profiler.Result(var18, var14, var16));
         }
      }

      this.profilingMap.replaceAll((var1x, var2x) -> this.profilingMap.get(var1x) * 950L / 1000L);
      if ((float)var7 > var19) {
         var6.add(new net.minecraft.profiler.Profiler.Result("unspecified", ((float)var7 - var19) * 100.0 / var7, ((float)var7 - var19) * 100.0 / var2));
      }

      Collections.sort(var6);
      var6.add(0, new net.minecraft.profiler.Profiler.Result(var1, 100.0, var7 * 100.0 / var2));
      return var6;
   }

   public void endStartSection(String var1) {
      if (this.profilerLocalEnabled) {
         this.endSection();
         this.ff(var1);
      }
   }

   public String getNameOfLastSection() {
      return this.sectionList.size() == 0 ? "[UNKNOWN]" : this.sectionList.get(this.sectionList.size() - 1);
   }

   public void o(Class<?> var1) {
      if (this.profilingEnabled) {
         this.ff(var1.getSimpleName());
      }
   }

   public static final class Result implements Comparable<net.minecraft.profiler.Profiler.Result> {
      public double field_76332_a;
      public double field_76330_b;
      public String field_76331_c;

      public Result(String var1, double var2, double var4) {
         this.field_76331_c = var1;
         this.field_76332_a = var2;
         this.field_76330_b = var4;
      }

      public int compareTo(net.minecraft.profiler.Profiler.Result var1) {
         return var1.field_76332_a < this.field_76332_a ? -1 : (var1.field_76332_a > this.field_76332_a ? 1 : var1.field_76331_c.compareTo(this.field_76331_c));
      }

      public int getColor() {
         return (this.field_76331_c.hashCode() & 11184810) + 4473924;
      }
   }
}
