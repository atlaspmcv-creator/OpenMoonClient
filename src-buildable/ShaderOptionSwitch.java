import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ShaderOptionSwitch extends ShaderOption {
   private static final Pattern bqm = Pattern.compile("^\\s*(//)?\\s*#define\\s+([A-Za-z0-9_]+)\\s*(//.*)?$");
   private static final Pattern bqn = Pattern.compile("^\\s*#if(n)?def\\s+([A-Za-z0-9_]+)(\\s*)?$");

   public ShaderOptionSwitch(String text, String text2, String text3, String text4) {
      super(text, text2, text3, new String[]{"false", "true"}, text3, text4);
   }

   @Override
   public String getSourceLine() {
      return isTrue(this.getValue()) ? "#define " + this.getName() + " // Shader option ON" : "//#define " + this.getName() + " // Shader option OFF";
   }

   @Override
   public String getValueText(String text) {
      String text2 = super.getValueText(text);
      return text2 != text ? text2 : (isTrue(text) ? Lang.getOn() : Lang.getOff());
   }

   @Override
   public String getValueColor(String text) {
      return isTrue(text) ? "§a" : "§c";
   }

   public static ShaderOption parseOption(String text, String text2) {
      Matcher matcher = bqm.matcher(text);
      if (!matcher.matches()) {
         return null;
      } else {
         String text3 = matcher.group(1);
         String text4 = matcher.group(2);
         String text5 = matcher.group(3);
         if (text4 != null && text4.length() > 0) {
            boolean flag = OptiFineConfig.equals(text3, "//");
            boolean flag2 = !flag;
            text2 = StrUtils.removePrefix(text2, "/shaders/");
            return new ShaderOptionSwitch(text4, text5, String.valueOf(flag2), text2);
         } else {
            return null;
         }
      }
   }

   @Override
   public boolean matchesLine(String text) {
      Matcher matcher = bqm.matcher(text);
      if (!matcher.matches()) {
         return false;
      }

      String text2 = matcher.group(2);
      return text2.matches(this.getName());
   }

   @Override
   public boolean checkUsed() {
      return true;
   }

   @Override
   public boolean isUsedInLine(String text) {
      Matcher matcher = bqn.matcher(text);
      if (matcher.matches()) {
         String text2 = matcher.group(2);
         return text2.equals(this.getName());
      } else {
         return false;
      }
   }

   public static boolean isTrue(String text) {
      return Boolean.parseBoolean(text);
   }
}
