import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.StringReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

public class MacroProcessor {
   public static InputStream process(InputStream inputStream, String text) throws IOException {
      String text2 = OptiFineConfig.readTextFromStream(inputStream, "ASCII");
      String text3 = getMacroHeader(text2);
      if (!text3.isEmpty()) {
         text2 = text3 + text2;
         if (Shaders.bnq) {
            String text4 = text.replace(':', '/') + ".pre";
            Shaders.saveShader(text4, text2);
         }

         text2 = process(text2);
      }

      if (Shaders.bnq) {
         String text5 = text.replace(':', '/');
         Shaders.saveShader(text5, text2);
      }

      byte[] byteValueArray = text2.getBytes(StandardCharsets.US_ASCII);
      return new ByteArrayInputStream(byteValueArray);
   }

   public static String process(String text) throws IOException {
      StringReader stringReader = new StringReader(text);
      BufferedReader bufferedReader = new BufferedReader(stringReader);
      MacroState macroState = new MacroState();
      StringBuilder stringBuilder = new StringBuilder();

      while (true) {
         String text2 = bufferedReader.readLine();
         if (text2 == null) {
            return stringBuilder.toString();
         }

         if (macroState.processLine(text2) && !MacroState.isMacroLine(text2)) {
            stringBuilder.append(text2);
            stringBuilder.append("\n");
         }
      }
   }

   private static String getMacroHeader(String text) throws IOException {
      StringBuilder stringBuilder = new StringBuilder();
      Object object = null;
      ArrayList list = null;
      StringReader stringReader = new StringReader(text);
      BufferedReader bufferedReader = new BufferedReader(stringReader);

      while (true) {
         String text2 = bufferedReader.readLine();
         if (text2 == null) {
            return stringBuilder.toString();
         }

         if (MacroState.isMacroLine(text2)) {
            if (stringBuilder.length() == 0) {
               stringBuilder.append(ShaderMacros.getFixedMacroLines());
            }

            if (list == null) {
               list = new ArrayList<>(Arrays.asList(ShaderMacros.getExtensions()));
            }

            Iterator iterator = list.iterator();

            while (iterator.hasNext()) {
               ShaderMacro shaderMacro = (ShaderMacro)iterator.next();
               if (text2.contains(shaderMacro.getName())) {
                  stringBuilder.append(shaderMacro.getSourceLine());
                  stringBuilder.append("\n");
                  iterator.remove();
               }
            }
         }
      }
   }

   private static List<ShaderOption> getMacroOptions() {
      ArrayList list = new ArrayList();
      ShaderOption[] shaderOptionArray = Shaders.getShaderPackOptions();

      for (ShaderOption shaderOption : shaderOptionArray) {
         String text = shaderOption.getSourceLine();
         if (text != null && text.startsWith("#")) {
            list.add(shaderOption);
         }
      }

      return list;
   }
}
