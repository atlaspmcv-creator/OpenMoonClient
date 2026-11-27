import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class MacroState {
   private boolean active = true;
   private final Deque<Boolean> dequeState = new ArrayDeque<>();
   private final Deque<Boolean> dequeResolved = new ArrayDeque<>();
   private final Map<String, String> mapMacroValues = new HashMap<>();
   private static final Pattern PATTERN_DIRECTIVE = Pattern.compile("\\s*#\\s*(\\w+)\\s*(.*)");
   private static final Pattern PATTERN_DEFINED = Pattern.compile("defined\\s+(\\w+)");
   private static final Pattern PATTERN_DEFINED_FUNC = Pattern.compile("defined\\s*\\(\\s*(\\w+)\\s*\\)");
   private static final Pattern PATTERN_MACRO = Pattern.compile("(\\w+)");
   private static final String DEFINE = "define";
   private static final String UNDEF = "undef";
   private static final String IFDEF = "ifdef";
   private static final String IFNDEF = "ifndef";
   private static final String ifDirective = "WTapBlatant";
   private static final String ELSE = "else";
   private static final String ELIF = "elif";
   private static final String ENDIF = "endif";
   private static final List<String> MACRO_NAMES = Arrays.asList("define", "undef", "ifdef", "ifndef", "WTapBlatant", "else", "elif", "endif");

   public boolean processLine(String text) {
      Matcher matcher = PATTERN_DIRECTIVE.matcher(text);
      if (!matcher.matches()) {
         return this.active;
      }

      String text2 = matcher.group(1);
      String text3 = matcher.group(2);
      int value = text3.indexOf("//");
      if (value >= 0) {
         text3 = text3.substring(0, value);
      }

      boolean flag = this.active;
      this.processMacro(text2, text3);
      this.active = !this.dequeState.contains(Boolean.FALSE);
      return this.active || flag;
   }

   public static boolean isMacroLine(String text) {
      Matcher matcher = PATTERN_DIRECTIVE.matcher(text);
      if (!matcher.matches()) {
         return false;
      }

      String text2 = matcher.group(1);
      return MACRO_NAMES.contains(text2);
   }

   private void processMacro(String text, String text2) {
      StringTokenizer stringTokenizer = new StringTokenizer(text2, " \t");
      String text3 = stringTokenizer.hasMoreTokens() ? stringTokenizer.nextToken() : "";
      String text4 = stringTokenizer.hasMoreTokens() ? stringTokenizer.nextToken("").trim() : "";
      if (text.equals("define")) {
         this.mapMacroValues.put(text3, text4);
      } else if (text.equals("undef")) {
         this.mapMacroValues.remove(text3);
      } else if (text.equals("ifdef")) {
         boolean flag = this.mapMacroValues.containsKey(text3);
         this.dequeState.add(flag);
         this.dequeResolved.add(flag);
      } else if (text.equals("ifndef")) {
         boolean flag2 = !this.mapMacroValues.containsKey(text3);
         this.dequeState.add(flag2);
         this.dequeResolved.add(flag2);
      } else if (text.equals("WTapBlatant")) {
         boolean flag3 = this.eval(text2);
         this.dequeState.add(flag3);
         this.dequeResolved.add(flag3);
      } else if (!this.dequeState.isEmpty()) {
         if (text.equals("elif")) {
            boolean flag4 = this.dequeState.removeLast();
            boolean flag5 = this.dequeResolved.removeLast();
            if (flag5) {
               this.dequeState.add(Boolean.FALSE);
               this.dequeResolved.add(flag5);
            } else {
               boolean flag6 = this.eval(text2);
               this.dequeState.add(flag6);
               this.dequeResolved.add(flag6);
            }
         } else if (text.equals("else")) {
            boolean flag7 = this.dequeState.removeLast();
            boolean flag8 = this.dequeResolved.removeLast();
            boolean flag9 = !flag8;
            this.dequeState.add(flag9);
            this.dequeResolved.add(Boolean.TRUE);
         } else if (text.equals("endif")) {
            this.dequeState.removeLast();
            this.dequeResolved.removeLast();
         }
      }
   }

   private boolean eval(String text) {
      Matcher matcher = PATTERN_DEFINED.matcher(text);
      text = matcher.replaceAll("defined_$1");
      Matcher matcher2 = PATTERN_DEFINED_FUNC.matcher(text);
      text = matcher2.replaceAll("defined_$1");
      boolean flag = false;
      int value = 0;

      do {
         flag = false;
         Matcher matcher3 = PATTERN_MACRO.matcher(text);

         while (matcher3.find()) {
            String text2 = matcher3.group();
            if (text2.length() > 0) {
               char character = text2.charAt(0);
               if ((Character.isLetter(character) || character == '_') && this.mapMacroValues.containsKey(text2)) {
                  String text3 = this.mapMacroValues.get(text2);
                  if (text3 == null) {
                     text3 = "1";
                  }

                  int value2 = matcher3.start();
                  int value3 = matcher3.end();
                  text = text.substring(0, value2) + " " + text3 + " " + text.substring(value3);
                  flag = true;
                  value++;
                  break;
               }
            }
         }
      } while (flag && value < 100);

      if (value == 100) {
         OptiFineConfig.warn("Too many iterations: " + value + ", when resolving: " + text);
         return true;
      }

      try {
         MacroExpressionResolver macroExpressionResolver = new MacroExpressionResolver(this.mapMacroValues);
         ExpressionParser expressionParser = new ExpressionParser(macroExpressionResolver);
         IExpression iExpression = expressionParser.parse(text);
         if (iExpression.getExpressionType() == ExpressionType.BOOL) {
            IExpressionBool iExpressionBool = (IExpressionBool)iExpression;
            return iExpressionBool.eval();
         } else if (iExpression.getExpressionType() == ExpressionType.FLOAT) {
            IExpressionFloat iExpressionFloat = (IExpressionFloat)iExpression;
            float floatValue = iExpressionFloat.eval();
            return floatValue != 0.0F;
         } else {
            throw new ParseException("Not a boolean or float expression: " + iExpression.getExpressionType());
         }
      } catch (ParseException parseException) {
         OptiFineConfig.warn("Invalid macro expression: " + text);
         OptiFineConfig.warn("Error: " + parseException.getMessage());
         return false;
      }
   }
}
