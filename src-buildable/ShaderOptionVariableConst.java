import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ShaderOptionVariableConst extends ShaderOptionVariable {
   private String type = null;
   private static final Pattern bqq = Pattern.compile("^\\s*const\\s*(float|int)\\s*([A-Za-z0-9_]+)\\s*=\\s*(-?[0-9.]+f?F?)\\s*;\\s*(//.*)?$");

   public ShaderOptionVariableConst(String text, String text2, String text3, String text4, String[] textArray, String text5) {
      super(text, text3, text4, textArray, text5);
      this.type = text2;
   }

   @Override
   public String getSourceLine() {
      return "const " + this.type + " " + this.getName() + " = " + this.getValue() + "; // Shader option " + this.getValue();
   }

   @Override
   public boolean matchesLine(String text) {
      Matcher matcher = bqq.matcher(text);
      if (!matcher.matches()) {
         return false;
      }

      String text2 = matcher.group(2);
      return text2.matches(this.getName());
   }

   public static ShaderOption parseOption(String text, String text2) {
      Matcher matcher = bqq.matcher(text);
      if (!matcher.matches()) {
         return null;
      }

      String text3 = matcher.group(1);
      String text4 = matcher.group(2);
      String text5 = matcher.group(3);
      String text6 = matcher.group(4);
      String text7 = StrUtils.getSegment(text6, "[", "]");
      if (text7 != null && text7.length() > 0) {
         text6 = text6.replace(text7, "").trim();
      }

      String[] textArray = parseValues(text5, text7);
      if (text4 != null && text4.length() > 0) {
         text2 = StrUtils.removePrefix(text2, "/shaders/");
         return new ShaderOptionVariableConst(text4, text3, text6, text5, textArray, text2);
      } else {
         return null;
      }
   }
}
