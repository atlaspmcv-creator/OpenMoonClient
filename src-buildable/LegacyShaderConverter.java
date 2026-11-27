import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class LegacyShaderConverter {
   private static final String versionHeader = "#version 120\n#extension GL_EXT_gpu_shader4 : enable\n";
   private static final Pattern versionLinePattern = Pattern.compile("^\\s*#version\\b.*$");
   private static final Pattern layoutQualifierPattern = Pattern.compile("\\blayout\\s*\\([^)]*\\)\\s*");
   private static final Pattern stageDeclarationPattern = Pattern.compile("^(\\s*)((?:flat|smooth|noperspective)\\s+)?(in|out)\\s+(.*;\\s*)$");
   private static final Pattern varyingDeclarationPattern = Pattern.compile("^\\s*\\w+\\s+(\\w+)\\s*;\\s*$");
   private static final Pattern textureCallPattern = Pattern.compile("(?<![\\w.])texture(\\s*\\()");
   private static final Pattern roundCallPattern = Pattern.compile("(?<![\\w.])round\\s*\\(");
   private static final Pattern arrayDeclarationPattern = Pattern.compile("\\b(float|int|vec[234]|ivec[234]|mat[234])\\s*\\[\\s*(\\w+)\\s*]\\s+(\\w+)\\s*;");

   public static String convert(int value, String text) {
      if (text == null) {
         return null;
      }

      boolean flag = value == 35632;
      LinkedHashMap linkedHashMap = new LinkedHashMap();
      StringBuilder stringBuilder = new StringBuilder(text.length() + 256);

      for (String text2 : text.split("\\r?\\n", -1)) {
         if (!versionLinePattern.matcher(text2).matches()) {
            text2 = layoutQualifierPattern.matcher(text2).replaceAll("");
            Matcher matcher = stageDeclarationPattern.matcher(text2);
            if (matcher.matches()) {
               String text3 = matcher.group(1);
               String text4 = matcher.group(2) == null ? "" : matcher.group(2);
               boolean flag2 = matcher.group(3).equals("in");
               String text5 = matcher.group(4);
               if (flag && !flag2) {
                  Matcher matcher2 = varyingDeclarationPattern.matcher(text5);
                  if (matcher2.matches()) {
                     linkedHashMap.put(matcher2.group(1), linkedHashMap.size());
                     continue;
                  }
               }

               String text6 = !flag && flag2 ? "attribute " : "varying ";
               text2 = text3 + text4 + text6 + text5;
            }

            text2 = arrayDeclarationPattern.matcher(text2).replaceAll("$1 $3[$2];");
            text2 = textureCallPattern.matcher(text2).replaceAll("texture2D$1");
            stringBuilder.append(text2).append('\n');
         }
      }

      StringBuilder stringBuilder2 = new StringBuilder(stringBuilder.length() + 256).append("#version 120\n#extension GL_EXT_gpu_shader4 : enable\n");
      if (roundCallPattern.matcher(stringBuilder).find()) {
         stringBuilder2.append("#define round(x) floor((x) + 0.5)\n");
      }

      for (Entry entry : (Iterable<Entry>)assignFragDataIndices(linkedHashMap).entrySet()) {
         stringBuilder2.append("#define ").append((String)entry.getKey()).append(" gl_FragData[").append(entry.getValue()).append("]\n");
      }

      return stringBuilder2.append(stringBuilder).toString();
   }

   private static Map<String, Integer> assignFragDataIndices(Map<String, Integer> map) {
      LinkedHashMap linkedHashMap = new LinkedHashMap();
      int value = 0;

      for (String text : map.keySet()) {
         if (text.equals("fragColor")) {
            linkedHashMap.put(text, 0);
         } else if (text.equals("optionalColor")) {
            linkedHashMap.put(text, 1);
         }
      }

      for (String text2 : map.keySet()) {
         if (!linkedHashMap.containsKey(text2)) {
            while (linkedHashMap.containsValue(value)) {
               value++;
            }

            linkedHashMap.put(text2, value);
         }
      }

      return linkedHashMap;
   }
}
