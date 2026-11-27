import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ProfilerReportFormatter {
   private static final String emptyCell = "-";
   public static final double heavyThreshold = 1.0;

   private ProfilerReportFormatter() {
   }

   public static String formatSummary(ProfilerReport profilerReport) {
      return String.format(
         Locale.ROOT,
         "Frame %.2f ms (%.0f fps), worst %.2f ms, %d frame window, GPU %s",
         profilerReport.frameMillis(),
         profilerReport.framesPerSecond(),
         profilerReport.frameMaxMillis(),
         profilerReport.windowFrames(),
         profilerReport.gpuTiming() ? "timed" : "off"
      );
   }

   public static ProfilerReportFormatter.Table formatSections(ProfilerReport profilerReport, double doubleValue) {
      List list = profilerReport.sections();
      ArrayList list2 = new ArrayList();

      for (int value = 0; value < list.size(); value++) {
         if (isSectionVisible(list, value, doubleValue)) {
            ProfilerReport.SectionEntry sectionEntry = (ProfilerReport.SectionEntry)list.get(value);
            list2.add(
               new ProfilerReportFormatter.TableRow(
                  new String[]{
                     "  ".repeat(sectionEntry.depth()) + sectionEntry.name(),
                     formatMillis(sectionEntry.cpuMillis()),
                     formatMillis(sectionEntry.selfCpuMillis()),
                     formatMillis(sectionEntry.cpuMaxMillis()),
                     sectionEntry.hasGpu() ? formatMillis(sectionEntry.gpuMillis()) : "-",
                     sectionEntry.hasGpu() ? formatMillis(sectionEntry.gpuMaxMillis()) : "-",
                     formatCount(sectionEntry.calls()),
                     formatCount(sectionEntry.draws()),
                     formatCompact(sectionEntry.vertices())
                  },
                  sectionEntry.depth() > 0 && isSectionHeavy(sectionEntry, 1.0)
               )
            );
         }
      }

      return new ProfilerReportFormatter.Table(new String[]{"Section", "CPU ms", "Self ms", "CPU max", "GPU ms", "GPU max", "Calls", "Draws", "Vertices"}, list2);
   }

   public static ProfilerReportFormatter.Table formatDispatchers(ProfilerReport profilerReport) {
      ArrayList list = new ArrayList();

      for (ProfilerReport.DispatcherEntry dispatcherEntry : profilerReport.dispatchers()) {
         list.add(new ProfilerReportFormatter.TableRow(new String[]{dispatcherEntry.name(), formatMillis(dispatcherEntry.cpuMillis()), formatCount(dispatcherEntry.draws()), formatCompact(dispatcherEntry.vertices())}, dispatcherEntry.cpuMillis() >= 1.0));
      }

      return new ProfilerReportFormatter.Table(new String[]{"Dispatcher", "CPU ms", "Draws", "Vertices"}, list);
   }

   public static ProfilerReportFormatter.Table formatCounters(ProfilerReport profilerReport) {
      ArrayList list = new ArrayList();

      for (ProfilerReport.CounterEntry counterEntry : profilerReport.counters()) {
         list.add(new ProfilerReportFormatter.TableRow(new String[]{counterEntry.name(), formatCounter(counterEntry.unit(), counterEntry.average()), formatCounter(counterEntry.unit(), counterEntry.max())}, false));
      }

      return new ProfilerReportFormatter.Table(new String[]{"Counter", "Per frame", "Max"}, list);
   }

   private static boolean isSectionVisible(List<ProfilerReport.SectionEntry> list, int value, double doubleValue) {
      ProfilerReport.SectionEntry sectionEntry = (ProfilerReport.SectionEntry)list.get(value);
      if (sectionEntry.depth() != 0 && !isSectionHeavy(sectionEntry, doubleValue)) {
         for (int value2 = value + 1; value2 < list.size() && ((ProfilerReport.SectionEntry)list.get(value2)).depth() > sectionEntry.depth(); value2++) {
            if (isSectionHeavy((ProfilerReport.SectionEntry)list.get(value2), doubleValue)) {
               return true;
            }
         }

         return false;
      } else {
         return true;
      }
   }

   private static boolean isSectionHeavy(ProfilerReport.SectionEntry sectionEntry, double doubleValue) {
      return sectionEntry.cpuMillis() >= doubleValue || sectionEntry.gpuMillis() >= doubleValue;
   }

   private static String formatMillis(double doubleValue) {
      return String.format(Locale.ROOT, "%.3f", doubleValue);
   }

   private static String formatCount(double doubleValue) {
      return String.format(Locale.ROOT, "%.1f", doubleValue);
   }

   private static String formatCompact(double doubleValue) {
      if (doubleValue >= 1000000.0) {
         return String.format(Locale.ROOT, "%.2fM", doubleValue / 1000000.0);
      } else {
         return doubleValue >= 1000.0 ? String.format(Locale.ROOT, "%.1fk", doubleValue / 1000.0) : String.format(Locale.ROOT, "%.0f", doubleValue);
      }
   }

   private static String formatCounter(ProfilerCounter.Unit unit, double doubleValue) {
      return switch (unit) {
         case COUNT -> formatCount(doubleValue);
         case PIXELS -> String.format(Locale.ROOT, "%.2f Mpx", doubleValue / 1000000.0);
         case BYTES -> String.format(Locale.ROOT, "%.2f MB", doubleValue / 1048576.0);
      };
   }

   public record TableRow(String[] cells, boolean heavy) {
   }

   public record Table(String[] header, List<ProfilerReportFormatter.TableRow> rows) {
      public List<String> toText() {
         int[] valueArray = new int[this.header.length];

         for (int value = 0; value < this.header.length; value++) {
            valueArray[value] = this.header[value].length();
         }

         for (ProfilerReportFormatter.TableRow tableRow : this.rows) {
            for (int value2 = 0; value2 < tableRow.cells().length; value2++) {
               valueArray[value2] = Math.max(valueArray[value2], tableRow.cells()[value2].length());
            }
         }

         ArrayList list = new ArrayList();
         list.add(line(this.header, valueArray));

         for (ProfilerReportFormatter.TableRow tableRow2 : this.rows) {
            String text = line(tableRow2.cells(), valueArray);
            list.add(tableRow2.heavy() ? text + "  <" : text);
         }

         return list;
      }

      private static String line(String[] textArray, int[] valueArray) {
         StringBuilder stringBuilder = new StringBuilder();

         for (int value = 0; value < textArray.length; value++) {
            if (value == 0) {
               stringBuilder.append(String.format("%-" + valueArray[value] + "s", textArray[value]));
            } else {
               stringBuilder.append("  ").append(String.format("%" + valueArray[value] + "s", textArray[value]));
            }
         }

         return stringBuilder.toString();
      }
   }
}
