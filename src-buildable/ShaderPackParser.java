import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.CharArrayReader;
import java.io.CharArrayWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ShaderPackParser {
   private static final Pattern bqr = Pattern.compile("^\\s*#version\\s+.*$");
   private static final Pattern bqs = Pattern.compile("^\\s*#include\\s+\"([A-Za-z0-9_/.]+)\".*$");
   private static final Set<String> bqt = makeSetConstNames();
   private static final Map<String, Integer> bqu = makeMapAlphaFuncs();
   private static final Map<String, Integer> bqv = makeMapBlendFactors();

   public static ShaderOption[] parseShaderPackOptions(IShaderPack iShaderPack, String[] textArray, List<Integer> list) {
      if (iShaderPack == null) {
         return new ShaderOption[0];
      }

      HashMap map = new HashMap();
      collectShaderOptions(iShaderPack, "/shaders", textArray, map);

      for (int value : list) {
         String text = "/shaders/world" + value;
         collectShaderOptions(iShaderPack, text, textArray, map);
      }

      Collection collection = map.values();
      ShaderOption[] shaderOptionArray = (ShaderOption[])collection.toArray(new ShaderOption[0]);
      Comparator<ShaderOption> comparator = (shaderOption, shaderOption2) -> shaderOption.getName().compareToIgnoreCase(shaderOption2.getName());
      Arrays.sort(shaderOptionArray, comparator);
      return shaderOptionArray;
   }

   private static void collectShaderOptions(IShaderPack iShaderPack, String text, String[] textArray, Map<String, ShaderOption> map) {
      for (String text2 : textArray) {
         if (!text2.equals("")) {
            String text3 = text + "/" + text2 + ".vsh";
            String text4 = text + "/" + text2 + ".fsh";
            collectShaderOptions(iShaderPack, text3, map);
            collectShaderOptions(iShaderPack, text4, map);
         }
      }
   }

   private static void collectShaderOptions(IShaderPack iShaderPack, String text, Map<String, ShaderOption> map) {
      String[] textArray = getLines(iShaderPack, text);

      for (String text2 : textArray) {
         ShaderOption shaderOption = getShaderOption(text2, text);
         if (shaderOption != null && !shaderOption.getName().startsWith(ShaderMacros.getPrefixMacro()) && (!shaderOption.checkUsed() || isOptionUsed(shaderOption, textArray))) {
            String text3 = shaderOption.getName();
            ShaderOption shaderOption2 = (ShaderOption)map.get(text3);
            if (shaderOption2 != null) {
               if (!OptiFineConfig.equals(shaderOption2.getValueDefault(), shaderOption.getValueDefault())) {
                  OptiFineConfig.warn("Ambiguous shader option: " + shaderOption.getName());
                  OptiFineConfig.warn(" - in " + OptiFineConfig.arrayToString(shaderOption2.getPaths()) + ": " + shaderOption2.getValueDefault());
                  OptiFineConfig.warn(" - in " + OptiFineConfig.arrayToString(shaderOption.getPaths()) + ": " + shaderOption.getValueDefault());
                  shaderOption2.setEnabled(false);
               }

               if (shaderOption2.aaq() == null || shaderOption2.aaq().length() == 0) {
                  shaderOption2.setDescription(shaderOption.aaq());
               }

               shaderOption2.addPaths(shaderOption.getPaths());
            } else {
               map.put(text3, shaderOption);
            }
         }
      }
   }

   private static boolean isOptionUsed(ShaderOption shaderOption, String[] textArray) {
      for (String text : textArray) {
         if (shaderOption.isUsedInLine(text)) {
            return true;
         }
      }

      return false;
   }

   private static String[] getLines(IShaderPack iShaderPack, String text) {
      try {
         ArrayList list = new ArrayList();
         String text2 = loadFile(text, iShaderPack, 0, list, 0);
         if (text2 == null) {
            return new String[0];
         }

         ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(text2.getBytes());
         return OptiFineConfig.readLines(byteArrayInputStream);
      } catch (IOException iOException) {
         OptiFineConfig.dbg(iOException.getClass().getName() + ": " + iOException.getMessage());
         return new String[0];
      }
   }

   private static ShaderOption getShaderOption(String text, String text2) {
      ShaderOption shaderOption = null;
      if (shaderOption == null) {
         shaderOption = ShaderOptionSwitch.parseOption(text, text2);
      }

      if (shaderOption == null) {
         shaderOption = ShaderOptionVariable.parseOption(text, text2);
      }

      if (shaderOption != null) {
         return shaderOption;
      }

      if (shaderOption == null) {
         shaderOption = ShaderOptionSwitchConst.parseOption(text, text2);
      }

      if (shaderOption == null) {
         shaderOption = ShaderOptionVariableConst.parseOption(text, text2);
      }

      return shaderOption != null && bqt.contains(shaderOption.getName()) ? shaderOption : null;
   }

   private static Set<String> makeSetConstNames() {
      HashSet set = new HashSet();
      set.add("shadowMapResolution");
      set.add("shadowMapFov");
      set.add("shadowDistance");
      set.add("shadowDistanceRenderMul");
      set.add("shadowIntervalSize");
      set.add("generateShadowMipmap");
      set.add("generateShadowColorMipmap");
      set.add("shadowHardwareFiltering");
      set.add("shadowHardwareFiltering0");
      set.add("shadowHardwareFiltering1");
      set.add("shadowtex0Mipmap");
      set.add("shadowtexMipmap");
      set.add("shadowtex1Mipmap");
      set.add("shadowcolor0Mipmap");
      set.add("shadowColor0Mipmap");
      set.add("shadowcolor1Mipmap");
      set.add("shadowColor1Mipmap");
      set.add("shadowtex0Nearest");
      set.add("shadowtexNearest");
      set.add("shadow0MinMagNearest");
      set.add("shadowtex1Nearest");
      set.add("shadow1MinMagNearest");
      set.add("shadowcolor0Nearest");
      set.add("shadowColor0Nearest");
      set.add("shadowColor0MinMagNearest");
      set.add("shadowcolor1Nearest");
      set.add("shadowColor1Nearest");
      set.add("shadowColor1MinMagNearest");
      set.add("wetnessHalflife");
      set.add("drynessHalflife");
      set.add("eyeBrightnessHalflife");
      set.add("centerDepthHalflife");
      set.add("sunPathRotation");
      set.add("ambientOcclusionLevel");
      set.add("superSamplingLevel");
      set.add("noiseTextureResolution");
      return set;
   }

   public static ShaderProfile[] parseProfiles(Properties properties, ShaderOption[] shaderOptionArray) {
      String text = "profile.";
      ArrayList list = new ArrayList();

      for (String text2 : (Iterable<String>)(Iterable)properties.keySet()) {
         if (text2.startsWith(text)) {
            String text3 = text2.substring(text.length());
            properties.getProperty(text2);
            HashSet set = new HashSet();
            ShaderProfile shaderProfile = parseProfile(text3, properties, set, shaderOptionArray);
            if (shaderProfile != null) {
               list.add(shaderProfile);
            }
         }
      }

      return list.size() == 0 ? null : (ShaderProfile[])list.toArray(new ShaderProfile[0]);
   }

   public static Map<String, IExpressionBool> parseProgramConditions(Properties properties, ShaderOption[] shaderOptionArray) {
      String text = "program.";
      Pattern pattern = Pattern.compile("program\\.([^.]+)\\.enabled");
      HashMap map = new HashMap();

      for (String text2 : (Iterable<String>)(Iterable)properties.keySet()) {
         Matcher matcher = pattern.matcher(text2);
         if (matcher.matches()) {
            String text3 = matcher.group(1);
            String text4 = properties.getProperty(text2).trim();
            IExpressionBool iExpressionBool = parseOptionExpression(text4, shaderOptionArray);
            if (iExpressionBool == null) {
               SMCLog.severe("Error parsing program condition: " + text2);
            } else {
               map.put(text3, iExpressionBool);
            }
         }
      }

      return map;
   }

   private static IExpressionBool parseOptionExpression(String text, ShaderOption[] shaderOptionArray) {
      try {
         ShaderOptionResolver shaderOptionResolver = new ShaderOptionResolver(shaderOptionArray);
         ExpressionParser expressionParser = new ExpressionParser(shaderOptionResolver);
         return expressionParser.parseBool(text);
      } catch (ParseException parseException) {
         SMCLog.warning(parseException.getClass().getName() + ": " + parseException.getMessage());
         return null;
      }
   }

   public static Set<String> parseOptionSliders(Properties properties, ShaderOption[] shaderOptionArray) {
      HashSet set = new HashSet();
      String text = properties.getProperty("sliders");
      if (text != null) {
         String[] textArray = OptiFineConfig.z(text, " ");

         for (String text2 : textArray) {
            ShaderOption shaderOption = ShaderUtils.getShaderOption(text2, shaderOptionArray);
            if (shaderOption == null) {
               OptiFineConfig.warn("Invalid shader option: " + text2);
            } else {
               set.add(text2);
            }
         }
      }

      return set;
   }

   private static ShaderProfile parseProfile(String text, Properties properties, Set<String> set, ShaderOption[] shaderOptionArray) {
      String text2 = "profile.";
      String text3 = text2 + text;
      if (set.contains(text3)) {
         OptiFineConfig.warn("[Shaders] Profile already parsed: " + text);
         return null;
      }

      set.add(text);
      ShaderProfile shaderProfile = new ShaderProfile(text);
      String text4 = properties.getProperty(text3);
      String[] textArray = OptiFineConfig.z(text4, " ");

      for (String text5 : textArray) {
         if (text5.startsWith(text2)) {
            String text6 = text5.substring(text2.length());
            ShaderProfile shaderProfile2 = parseProfile(text6, properties, set, shaderOptionArray);
            if (shaderProfile != null) {
               shaderProfile.addOptionValues(shaderProfile2);
               shaderProfile.addDisabledPrograms(shaderProfile2.getDisabledPrograms());
            }
         } else {
            String[] textArray2 = OptiFineConfig.z(text5, ":=");
            if (textArray2.length == 1) {
               String text7 = textArray2[0];
               boolean flag = true;
               if (text7.startsWith("!")) {
                  flag = false;
                  text7 = text7.substring(1);
               }

               String text8 = "program.";
               if (text7.startsWith(text8)) {
                  String text9 = text7.substring(text8.length());
                  if (!Shaders.isProgramPath(text9)) {
                     OptiFineConfig.warn("Invalid program: " + text9 + " in profile: " + shaderProfile.getName());
                  } else if (flag) {
                     shaderProfile.removeDisabledProgram(text9);
                  } else {
                     shaderProfile.addDisabledProgram(text9);
                  }
               } else {
                  ShaderOption shaderOption = ShaderUtils.getShaderOption(text7, shaderOptionArray);
                  if (!(shaderOption instanceof ShaderOptionSwitch)) {
                     OptiFineConfig.warn("[Shaders] Invalid option: " + text7);
                  } else {
                     shaderProfile.addOptionValue(text7, String.valueOf(flag));
                     shaderOption.setVisible(true);
                  }
               }
            } else if (textArray2.length != 2) {
               OptiFineConfig.warn("[Shaders] Invalid option value: " + text5);
            } else {
               String text10 = textArray2[0];
               String text11 = textArray2[1];
               ShaderOption shaderOption2 = ShaderUtils.getShaderOption(text10, shaderOptionArray);
               if (shaderOption2 == null) {
                  OptiFineConfig.warn("[Shaders] Invalid option: " + text5);
               } else if (!shaderOption2.isValidValue(text11)) {
                  OptiFineConfig.warn("[Shaders] Invalid value: " + text5);
               } else {
                  shaderOption2.setVisible(true);
                  shaderProfile.addOptionValue(text10, text11);
               }
            }
         }
      }

      return shaderProfile;
   }

   public static Map<String, ShaderScreen> parseGuiScreens(Properties properties, ShaderProfile[] shaderProfileArray, ShaderOption[] shaderOptionArray) {
      HashMap map = new HashMap();
      parseGuiScreen("screen", properties, map, shaderProfileArray, shaderOptionArray);
      return map.isEmpty() ? null : map;
   }

   private static boolean parseGuiScreen(String text, Properties properties, Map<String, ShaderScreen> map, ShaderProfile[] shaderProfileArray, ShaderOption[] shaderOptionArray) {
      String text2 = properties.getProperty(text);
      if (text2 == null) {
         return false;
      }

      ArrayList list = new ArrayList();
      HashSet set = new HashSet();
      String[] textArray = OptiFineConfig.z(text2, " ");

      for (String text3 : textArray) {
         if (text3.equals("<empty>")) {
            list.add(null);
         } else if (set.contains(text3)) {
            OptiFineConfig.warn("[Shaders] Duplicate option: " + text3 + ", key: " + text);
         } else {
            set.add(text3);
            if (text3.equals("<profile>")) {
               if (shaderProfileArray == null) {
                  OptiFineConfig.warn("[Shaders] Option profile can not be used, no profiles defined: " + text3 + ", key: " + text);
               } else {
                  ShaderOptionProfile shaderOptionProfile = new ShaderOptionProfile(shaderProfileArray, shaderOptionArray);
                  list.add(shaderOptionProfile);
               }
            } else if (text3.equals("*")) {
               ShaderOptionRest shaderOptionRest = new ShaderOptionRest("<rest>");
               list.add(shaderOptionRest);
            } else if (text3.startsWith("[") && text3.endsWith("]")) {
               String text4 = StrUtils.removePrefixSuffix(text3, "[", "]");
               if (!text4.matches("^[a-zA-Z0-9_]+$")) {
                  OptiFineConfig.warn("[Shaders] Invalid screen: " + text3 + ", key: " + text);
               } else if (!parseGuiScreen("screen." + text4, properties, map, shaderProfileArray, shaderOptionArray)) {
                  OptiFineConfig.warn("[Shaders] Invalid screen: " + text3 + ", key: " + text);
               } else {
                  ShaderOptionScreen shaderOptionScreen = new ShaderOptionScreen(text4);
                  list.add(shaderOptionScreen);
               }
            } else {
               ShaderOption shaderOption = ShaderUtils.getShaderOption(text3, shaderOptionArray);
               if (shaderOption == null) {
                  OptiFineConfig.warn("[Shaders] Invalid option: " + text3 + ", key: " + text);
                  list.add(null);
               } else {
                  shaderOption.setVisible(true);
                  list.add(shaderOption);
               }
            }
         }
      }

      ShaderOption[] shaderOptionArray2 = (ShaderOption[])list.toArray(new ShaderOption[0]);
      String text5 = properties.getProperty(text + ".columns");
      int value = OptiFineConfig.parseInt(text5, 2);
      ShaderScreen shaderScreen = new ShaderScreen(text, shaderOptionArray2, value);
      map.put(text, shaderScreen);
      return true;
   }

   public static BufferedReader resolveIncludes(BufferedReader bufferedReader, String text, IShaderPack iShaderPack, int value, List<String> list, int value2) throws IOException {
      String text2 = "/";
      int value3 = text.lastIndexOf("/");
      if (value3 >= 0) {
         text2 = text.substring(0, value3);
      }

      CharArrayWriter charArrayWriter = new CharArrayWriter();
      int value4 = -1;
      LinkedHashSet linkedHashSet = new LinkedHashSet();
      int value5 = 1;

      while (true) {
         String text3 = bufferedReader.readLine();
         if (text3 == null) {
            char[] characterArray = charArrayWriter.toCharArray();
            if (value4 >= 0 && linkedHashSet.size() > 0) {
               StringBuilder stringBuilder = new StringBuilder();

               for (ShaderMacro shaderMacro : (Iterable<ShaderMacro>)linkedHashSet) {
                  stringBuilder.append("#define ");
                  stringBuilder.append(shaderMacro.getName());
                  stringBuilder.append(" ");
                  stringBuilder.append(shaderMacro.getValue());
                  stringBuilder.append("\n");
               }

               String text4 = stringBuilder.toString();
               StringBuilder stringBuilder2 = new StringBuilder(new String(characterArray));
               stringBuilder2.insert(value4, text4);
               String text5 = stringBuilder2.toString();
               characterArray = text5.toCharArray();
            }

            CharArrayReader charArrayReader = new CharArrayReader(characterArray);
            return new BufferedReader(charArrayReader);
         }

         if (value4 < 0) {
            Matcher matcher = bqr.matcher(text3);
            if (matcher.matches()) {
               String text6 = ShaderMacros.getFixedMacroLines() + ShaderMacros.getOptionMacroLines();
               String text7 = text3 + "\n" + text6;
               String text8 = "#line " + (value5 + 1) + " " + value;
               text3 = text7 + text8;
               value4 = charArrayWriter.size() + text7.length();
            }
         }

         Matcher matcher2 = bqs.matcher(text3);
         if (matcher2.matches()) {
            String text9 = matcher2.group(1);
            boolean flag = text9.startsWith("/");
            String text10 = flag ? "/shaders" + text9 : text2 + "/" + text9;
            if (!list.contains(text10)) {
               list.add(text10);
            }

            int value6 = list.indexOf(text10) + 1;
            text3 = loadFile(text10, iShaderPack, value6, list, value2);
            if (text3 == null) {
               throw new IOException("Included file not found: " + text);
            }

            if (text3.endsWith("\n")) {
               text3 = text3.substring(0, text3.length() - 1);
            }

            String text11 = "#line 1 " + value6 + "\n";
            if (text3.startsWith("#version ")) {
               text11 = "";
            }

            text3 = text11 + text3 + "\n#line " + (value5 + 1) + " " + value;
         }

         if (value4 >= 0 && text3.contains(ShaderMacros.getPrefixMacro())) {
            ShaderMacro[] shaderMacroArray = getUsedMacros(text3, ShaderMacros.getExtensions());
            linkedHashSet.addAll(Arrays.asList(shaderMacroArray));
         }

         charArrayWriter.write(text3);
         charArrayWriter.write("\n");
         value5++;
      }
   }

   private static ShaderMacro[] getUsedMacros(String text, ShaderMacro[] shaderMacroArray) {
      ArrayList list = new ArrayList();

      for (ShaderMacro shaderMacro : shaderMacroArray) {
         if (text.contains(shaderMacro.getName())) {
            list.add(shaderMacro);
         }
      }

      return (ShaderMacro[])list.toArray(new ShaderMacro[0]);
   }

   private static String loadFile(String text, IShaderPack iShaderPack, int value, List<String> list, int value2) throws IOException {
      if (value2 >= 10) {
         throw new IOException("#include depth exceeded: " + value2 + ", file: " + text);
      }

      value2++;
      InputStream inputStream = iShaderPack.getResourceAsStream(text);
      if (inputStream == null) {
         return null;
      }

      InputStreamReader inputStreamReader = new InputStreamReader(inputStream, StandardCharsets.US_ASCII);
      BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
      bufferedReader = resolveIncludes(bufferedReader, text, iShaderPack, value, list, value2);
      CharArrayWriter charArrayWriter = new CharArrayWriter();

      while (true) {
         String text2 = bufferedReader.readLine();
         if (text2 == null) {
            return charArrayWriter.toString();
         }

         charArrayWriter.write(text2);
         charArrayWriter.write("\n");
      }
   }

   public static CustomUniforms parseCustomUniforms(Properties properties) {
      String text = "uniform";
      String text2 = "variable";
      String text3 = text + ".";
      String text4 = text2 + ".";
      HashMap map = new HashMap();
      ArrayList list = new ArrayList();

      for (String text5 : (Iterable<String>)(Iterable)properties.keySet()) {
         String[] textArray = OptiFineConfig.z(text5, ".");
         if (textArray.length == 3) {
            String text6 = textArray[0];
            String text7 = textArray[1];
            String text8 = textArray[2];
            String text9 = properties.getProperty(text5).trim();
            if (map.containsKey(text8)) {
               SMCLog.warning("Expression already defined: " + text8);
            } else if (text6.equals(text) || text6.equals(text2)) {
               SMCLog.is("Custom " + text6 + ": " + text8);
               CustomUniform customUniform = parseCustomUniform(text6, text8, text7, text9, map);
               if (customUniform != null) {
                  map.put(text8, customUniform.getExpression());
                  if (!text6.equals(text2)) {
                     list.add(customUniform);
                  }
               }
            }
         }
      }

      if (list.size() == 0) {
         return null;
      }

      CustomUniform[] customUniformArray = (CustomUniform[])list.toArray(new CustomUniform[0]);
      return new CustomUniforms(customUniformArray, map);
   }

   private static CustomUniform parseCustomUniform(String text, String text2, String text3, String text4, Map<String, IExpression> map) {
      try {
         UniformType uniformType = UniformType.parse(text3);
         if (uniformType == null) {
            SMCLog.warning("Unknown " + text + " type: " + uniformType);
            return null;
         } else {
            ShaderExpressionResolver shaderExpressionResolver = new ShaderExpressionResolver(map);
            ExpressionParser expressionParser = new ExpressionParser(shaderExpressionResolver);
            IExpression iExpression = expressionParser.parse(text4);
            ExpressionType expressionType = iExpression.getExpressionType();
            if (!uniformType.matchesExpressionType(expressionType)) {
               SMCLog.warning("Expression type does not match " + text + " type, expression: " + expressionType + ", " + text + ": " + uniformType + " " + text2);
               return null;
            } else {
               iExpression = makeExpressionCached(iExpression);
               return new CustomUniform(text2, uniformType, iExpression);
            }
         }
      } catch (ParseException parseException) {
         SMCLog.warning(parseException.getClass().getName() + ": " + parseException.getMessage());
         return null;
      }
   }

   private static IExpression makeExpressionCached(IExpression iExpression) {
      return iExpression instanceof IExpressionFloat ? new ExpressionFloatCached((IExpressionFloat)iExpression) : (iExpression instanceof IExpressionFloatArray ? new ExpressionFloatArrayCached((IExpressionFloatArray)iExpression) : iExpression);
   }

   public static void parseAlphaStates(Properties properties) {
      for (String text : (Iterable<String>)(Iterable)properties.keySet()) {
         String[] textArray = OptiFineConfig.z(text, ".");
         if (textArray.length == 2) {
            String text2 = textArray[0];
            String text3 = textArray[1];
            if (text2.equals("alphaTest")) {
               Program program = Shaders.getProgram(text3);
               if (program == null) {
                  SMCLog.severe("Invalid program name: " + text3);
               } else {
                  String text4 = properties.getProperty(text).trim();
                  GlAlphaState glAlphaState = parseAlphaState(text4);
                  if (glAlphaState != null) {
                     program.setAlphaState(glAlphaState);
                  }
               }
            }
         }
      }
   }

   private static GlAlphaState parseAlphaState(String text) {
      String[] textArray = OptiFineConfig.z(text, " ");
      if (textArray.length == 1) {
         String text2 = textArray[0];
         if (text2.equals("off") || text2.equals("false")) {
            return new GlAlphaState(false);
         }
      } else if (textArray.length == 2) {
         String text3 = textArray[0];
         String text4 = textArray[1];
         Integer integerValue = bqu.get(text3);
         float floatValue = OptiFineConfig.parseFloat(text4, -1.0F);
         if (integerValue != null && floatValue >= 0.0F) {
            return new GlAlphaState(true, integerValue, floatValue);
         }
      }

      SMCLog.severe("Invalid alpha test: " + text);
      return null;
   }

   public static void parseBlendStates(Properties properties) {
      for (String text : (Iterable<String>)(Iterable)properties.keySet()) {
         String[] textArray = OptiFineConfig.z(text, ".");
         if (textArray.length == 2) {
            String text2 = textArray[0];
            String text3 = textArray[1];
            if (text2.equals("blend")) {
               Program program = Shaders.getProgram(text3);
               if (program == null) {
                  SMCLog.severe("Invalid program name: " + text3);
               } else {
                  String text4 = properties.getProperty(text).trim();
                  BlendState blendState = parseBlendState(text4);
                  if (blendState != null) {
                     program.setBlendState(blendState);
                  }
               }
            }
         }
      }
   }

   private static BlendState parseBlendState(String text) {
      String[] textArray = OptiFineConfig.z(text, " ");
      if (textArray.length == 1) {
         String text2 = textArray[0];
         if (text2.equals("off") || text2.equals("false")) {
            return new BlendState(false);
         }
      } else if (textArray.length == 2 || textArray.length == 4) {
         String text3 = textArray[0];
         String text4 = textArray[1];
         String text5 = text3;
         String text6 = text4;
         if (textArray.length == 4) {
            text5 = textArray[2];
            text6 = textArray[3];
         }

         Integer integerValue = bqv.get(text3);
         Integer integerValue2 = bqv.get(text4);
         Integer integerValue3 = bqv.get(text5);
         Integer integerValue4 = bqv.get(text6);
         if (integerValue != null && integerValue2 != null && integerValue3 != null && integerValue4 != null) {
            return new BlendState(true, integerValue, integerValue2, integerValue3, integerValue4);
         }
      }

      SMCLog.severe("Invalid blend mode: " + text);
      return null;
   }

   public static void parseRenderScales(Properties properties) {
      for (String text : (Iterable<String>)(Iterable)properties.keySet()) {
         String[] textArray = OptiFineConfig.z(text, ".");
         if (textArray.length == 2) {
            String text2 = textArray[0];
            String text3 = textArray[1];
            if (text2.equals("scale")) {
               Program program = Shaders.getProgram(text3);
               if (program == null) {
                  SMCLog.severe("Invalid program name: " + text3);
               } else {
                  String text4 = properties.getProperty(text).trim();
                  RenderScale renderScale = parseRenderScale(text4);
                  if (renderScale != null) {
                     program.setRenderScale(renderScale);
                  }
               }
            }
         }
      }
   }

   private static RenderScale parseRenderScale(String text) {
      String[] textArray = OptiFineConfig.z(text, " ");
      float floatValue = OptiFineConfig.parseFloat(textArray[0], -1.0F);
      float floatValue2 = 0.0F;
      float floatValue3 = 0.0F;
      if (textArray.length > 1) {
         if (textArray.length != 3) {
            SMCLog.severe("Invalid render scale: " + text);
            return null;
         }

         floatValue2 = OptiFineConfig.parseFloat(textArray[1], -1.0F);
         floatValue3 = OptiFineConfig.parseFloat(textArray[2], -1.0F);
      }

      if (OptiFineConfig.between(floatValue, 0.0F, 1.0F) && OptiFineConfig.between(floatValue2, 0.0F, 1.0F) && OptiFineConfig.between(floatValue3, 0.0F, 1.0F)) {
         return new RenderScale(floatValue, floatValue2, floatValue3);
      }

      SMCLog.severe("Invalid render scale: " + text);
      return null;
   }

   public static void parseBuffersFlip(Properties properties) {
      for (String text : (Iterable<String>)(Iterable)properties.keySet()) {
         String[] textArray = OptiFineConfig.z(text, ".");
         if (textArray.length == 3) {
            String text2 = textArray[0];
            String text3 = textArray[1];
            String text4 = textArray[2];
            if (text2.equals("flip")) {
               Program program = Shaders.getProgram(text3);
               if (program == null) {
                  SMCLog.severe("Invalid program name: " + text3);
               } else {
                  Boolean[] booleanValueArray = program.getBuffersFlip();
                  int value = Shaders.getBufferIndexFromString(text4);
                  if (value >= 0 && value < booleanValueArray.length) {
                     String text5 = properties.getProperty(text).trim();
                     Boolean booleanValue = OptiFineConfig.parseBooleanObject(text5, (Boolean)null);
                     if (booleanValue == null) {
                        SMCLog.severe("Invalid boolean value: " + text5);
                     } else {
                        booleanValueArray[value] = booleanValue;
                     }
                  } else {
                     SMCLog.severe("Invalid buffer name: " + text4);
                  }
               }
            }
         }
      }
   }

   private static Map<String, Integer> makeMapAlphaFuncs() {
      return Map.of("NEVER", 512, "LESS", 513, "EQUAL", 514, "LEQUAL", 515, "GREATER", 516, "NOTEQUAL", 517, "GEQUAL", 518, "ALWAYS", 519);
   }

   private static Map<String, Integer> makeMapBlendFactors() {
      return Map.ofEntries(
         Map.entry("ZERO", 0),
         Map.entry("ONE", 1),
         Map.entry("SRC_COLOR", 768),
         Map.entry("ONE_MINUS_SRC_COLOR", 769),
         Map.entry("DST_COLOR", 774),
         Map.entry("ONE_MINUS_DST_COLOR", 775),
         Map.entry("SRC_ALPHA", 770),
         Map.entry("ONE_MINUS_SRC_ALPHA", 771),
         Map.entry("DST_ALPHA", 772),
         Map.entry("ONE_MINUS_DST_ALPHA", 773),
         Map.entry("CONSTANT_COLOR", 32769),
         Map.entry("ONE_MINUS_CONSTANT_COLOR", 32770),
         Map.entry("CONSTANT_ALPHA", 32771),
         Map.entry("ONE_MINUS_CONSTANT_ALPHA", 32772),
         Map.entry("SRC_ALPHA_SATURATE", 776)
      );
   }
}
