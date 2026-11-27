import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ShaderOptionVariable extends ShaderOption {
   private static final Pattern bqp = Pattern.compile("^\\s*#define\\s+(\\w+)\\s+(-?[0-9.Ff]+|\\w+)\\s*(//.*)?$");

   public ShaderOptionVariable(String text, String text2, String text3, String[] textArray, String text4) {
      super(text, text2, text3, textArray, text3, text4);
      this.setVisible(this.getValues().length > 1);
   }

   @Override
   public String getSourceLine() {
      return "#define " + this.getName() + " " + this.getValue() + " // Shader option " + this.getValue();
   }

   @Override
   public String getValueText(String text) {
      String text2 = Shaders.translate("prefix." + this.getName(), "");
      String text3 = super.getValueText(text);
      String text4 = Shaders.translate("suffix." + this.getName(), "");
      return text2 + text3 + text4;
   }

   @Override
   public String getValueColor(String text) {
      String text2 = text.toLowerCase();
      return !text2.equals("false") && !text2.equals("off") ? "§a" : "§c";
   }

   @Override
   public boolean matchesLine(String text) {
      Matcher matcher = bqp.matcher(text);
      if (!matcher.matches()) {
         return false;
      }

      String text2 = matcher.group(1);
      return text2.matches(this.getName());
   }

   public static ShaderOption parseOption(String text, String text2) {
      Matcher matcher = bqp.matcher(text);
      if (!matcher.matches()) {
         return null;
      }

      String text3 = matcher.group(1);
      String text4 = matcher.group(2);
      String text5 = matcher.group(3);
      String text6 = StrUtils.getSegment(text5, "[", "]");
      if (text6 != null && text6.length() > 0) {
         text5 = text5.replace(text6, "").trim();
      }

      String[] textArray = parseValues(text4, text6);
      if (text3 != null && text3.length() > 0) {
         text2 = StrUtils.removePrefix(text2, "/shaders/");
         return new ShaderOptionVariable(text3, text5, text4, textArray, text2);
      } else {
         return null;
      }
   }

   public static String[] parseValues(String text, String text2) {
      String[] textArray = new String[]{text};
      if (text2 == null) {
         return textArray;
      }

      text2 = text2.trim();
      text2 = StrUtils.removePrefix(text2, "[");
      text2 = StrUtils.removeSuffix(text2, "]");
      text2 = text2.trim();
      if (text2.length() == 0) {
         return textArray;
      }

      String[] textArray2 = OptiFineConfig.z(text2, " ");
      if (textArray2.length == 0) {
         return textArray;
      }

      if (!Arrays.asList(textArray2).contains(text)) {
         textArray2 = (String[])OptiFineConfig.addObjectToArray(textArray2, text, 0);
      }

      return textArray2;
   }
}
