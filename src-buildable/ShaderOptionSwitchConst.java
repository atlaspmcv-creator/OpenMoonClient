import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ShaderOptionSwitchConst extends ShaderOptionSwitch {
   private static final Pattern bqo = Pattern.compile("^\\s*const\\s*bool\\s*([A-Za-z0-9_]+)\\s*=\\s*(true|false)\\s*;\\s*(//.*)?$");

   public ShaderOptionSwitchConst(String text, String text2, String text3, String text4) {
      super(text, text2, text3, text4);
   }

   @Override
   public String getSourceLine() {
      return "const bool " + this.getName() + " = " + this.getValue() + "; // Shader option " + this.getValue();
   }

   public static ShaderOption parseOption(String text, String text2) {
      Matcher matcher = bqo.matcher(text);
      if (!matcher.matches()) {
         return null;
      } else {
         String text3 = matcher.group(1);
         String text4 = matcher.group(2);
         String text5 = matcher.group(3);
         if (text3 != null && text3.length() > 0) {
            text2 = StrUtils.removePrefix(text2, "/shaders/");
            ShaderOptionSwitchConst shaderOptionSwitchConst = new ShaderOptionSwitchConst(text3, text5, text4, text2);
            shaderOptionSwitchConst.setVisible(false);
            return shaderOptionSwitchConst;
         } else {
            return null;
         }
      }
   }

   @Override
   public boolean matchesLine(String text) {
      Matcher matcher = bqo.matcher(text);
      if (!matcher.matches()) {
         return false;
      }

      String text2 = matcher.group(1);
      return text2.matches(this.getName());
   }

   @Override
   public boolean checkUsed() {
      return false;
   }
}
