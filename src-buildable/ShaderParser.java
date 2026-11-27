import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ShaderParser {
   public static Pattern bqw = Pattern.compile("\\s*uniform\\s+\\w+\\s+(\\w+).*");
   public static Pattern bqx = Pattern.compile("\\s*attribute\\s+\\w+\\s+(\\w+).*");
   public static Pattern bqy = Pattern.compile("\\s*const\\s+int\\s+(\\w+)\\s*=\\s*([-+.\\w]+)\\s*;.*");
   public static Pattern bqz = Pattern.compile("\\s*const\\s+float\\s+(\\w+)\\s*=\\s*([-+.\\w]+)\\s*;.*");
   public static Pattern PATTERN_CONST_VEC4 = Pattern.compile("\\s*const\\s+vec4\\s+(\\w+)\\s*=\\s*(.+)\\s*;.*");
   public static Pattern PATTERN_CONST_BOOL = Pattern.compile("\\s*const\\s+bool\\s+(\\w+)\\s*=\\s*(\\w+)\\s*;.*");
   public static Pattern PATTERN_PROPERTY = Pattern.compile("\\s*(/\\*|//)?\\s*([A-Z]+):\\s*(\\w+)\\s*(\\*/.*|\\s*)");
   public static Pattern PATTERN_EXTENSION = Pattern.compile("\\s*#\\s*extension\\s+(\\w+)\\s*:\\s*(\\w+).*");
   public static Pattern PATTERN_DEFERRED_FSH = Pattern.compile(".*deferred[0-9]*\\.fsh");
   public static Pattern PATTERN_COMPOSITE_FSH = Pattern.compile(".*composite[0-9]*\\.fsh");
   public static Pattern PATTERN_FINAL_FSH = Pattern.compile(".*final\\.fsh");
   public static Pattern PATTERN_DRAW_BUFFERS = Pattern.compile("[0-7N]*");

   public static ShaderLine parseLine(String text) {
      Matcher matcher = bqw.matcher(text);
      if (matcher.matches()) {
         return new ShaderLine(1, matcher.group(1), "", text);
      }

      Matcher matcher2 = bqx.matcher(text);
      if (matcher2.matches()) {
         return new ShaderLine(2, matcher2.group(1), "", text);
      }

      Matcher matcher3 = PATTERN_PROPERTY.matcher(text);
      if (matcher3.matches()) {
         return new ShaderLine(6, matcher3.group(2), matcher3.group(3), text);
      }

      Matcher matcher4 = bqy.matcher(text);
      if (matcher4.matches()) {
         return new ShaderLine(3, matcher4.group(1), matcher4.group(2), text);
      }

      Matcher matcher5 = bqz.matcher(text);
      if (matcher5.matches()) {
         return new ShaderLine(4, matcher5.group(1), matcher5.group(2), text);
      }

      Matcher matcher6 = PATTERN_CONST_BOOL.matcher(text);
      if (matcher6.matches()) {
         return new ShaderLine(5, matcher6.group(1), matcher6.group(2), text);
      }

      Matcher matcher7 = PATTERN_EXTENSION.matcher(text);
      if (matcher7.matches()) {
         return new ShaderLine(7, matcher7.group(1), matcher7.group(2), text);
      }

      Matcher matcher8 = PATTERN_CONST_VEC4.matcher(text);
      return matcher8.matches() ? new ShaderLine(8, matcher8.group(1), matcher8.group(2), text) : null;
   }

   public static int getIndex(String text, String text2, int value, int value2) {
      if (text.length() != text2.length() + 1) {
         return -1;
      }

      if (!text.startsWith(text2)) {
         return -1;
      }

      int value3 = text.charAt(text2.length()) - '0';
      return value3 >= value && value3 <= value2 ? value3 : -1;
   }

   public static int getShadowDepthIndex(String text) {
      return text.equals("shadow") ? 0 : (text.equals("watershadow") ? 1 : getIndex(text, "shadowtex", 0, 1));
   }

   public static int getShadowColorIndex(String text) {
      return text.equals("shadowcolor") ? 0 : getIndex(text, "shadowcolor", 0, 1);
   }

   public static int getDepthIndex(String text) {
      return getIndex(text, "depthtex", 0, 2);
   }

   public static int getColorIndex(String text) {
      int value = getIndex(text, "gaux", 1, 4);
      return value > 0 ? value + 3 : getIndex(text, "colortex", 4, 7);
   }

   public static boolean isDeferred(String text) {
      return PATTERN_DEFERRED_FSH.matcher(text).matches();
   }

   public static boolean isComposite(String text) {
      return PATTERN_COMPOSITE_FSH.matcher(text).matches();
   }

   public static boolean isFinal(String text) {
      return PATTERN_FINAL_FSH.matcher(text).matches();
   }

   public static boolean isValidDrawBuffers(String text) {
      return PATTERN_DRAW_BUFFERS.matcher(text).matches();
   }
}
