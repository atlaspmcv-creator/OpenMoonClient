import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public final class ProfilerReportWriter {
   private static final DateTimeFormatter fileTimestampFormat = DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");
   private static final DateTimeFormatter headerTimestampFormat = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

   private ProfilerReportWriter() {
   }

   public static Path writeReport(ProfilerReport profilerReport, Path path) throws IOException {
      LocalDateTime localDateTime = LocalDateTime.now();
      Files.createDirectories(path);
      Path path2 = path.resolve("render-" + fileTimestampFormat.format(localDateTime) + ".txt");
      Files.write(path2, buildReportLines(profilerReport, localDateTime), StandardCharsets.UTF_8);
      return path2;
   }

   private static List<String> buildReportLines(ProfilerReport profilerReport, LocalDateTime localDateTime) {
      ArrayList list = new ArrayList();
      list.add("Moon render profile - " + headerTimestampFormat.format(localDateTime));
      list.add(ProfilerReportFormatter.formatSummary(profilerReport));
      if (profilerReport.gpuTiming()) {
         list.add("GPU times are averaged over the last " + profilerReport.gpuWindowFrames() + " frames with resolved timer queries");
      }

      list.add("");
      list.add("Sections (per frame averages, CPU times are inclusive unless marked self, < marks sections above 1.0 ms)");
      list.addAll(ProfilerReportFormatter.formatSections(profilerReport, 0.0).toText());
      list.add("");
      list.add("Draw calls by dispatcher (per frame averages)");
      list.addAll(ProfilerReportFormatter.formatDispatchers(profilerReport).toText());
      list.add("");
      list.add("Counters");
      list.addAll(ProfilerReportFormatter.formatCounters(profilerReport).toText());
      return list;
   }
}
