import java.util.Map;

public class MacroExpressionResolver implements IExpressionResolver {
   private Map<String, String> mapMacroValues = null;

   public MacroExpressionResolver(Map<String, String> map) {
      this.mapMacroValues = map;
   }

   @Override
   public IExpression getExpression(String text) {
      String text2 = "defined_";
      if (text.startsWith(text2)) {
         String text3 = text.substring(text2.length());
         return this.mapMacroValues.containsKey(text3) ? new FunctionBool(FunctionType.TRUE, null) : new FunctionBool(FunctionType.FALSE, null);
      }

      while (this.mapMacroValues.containsKey(text)) {
         String text4 = this.mapMacroValues.get(text);
         if (text4 == null || text4.equals(text)) {
            break;
         }

         text = text4;
      }

      int value = OptiFineConfig.parseInt(text, Integer.MIN_VALUE);
      if (value == Integer.MIN_VALUE) {
         OptiFineConfig.warn("Unknown macro value: " + text);
         return new ConstantFloat(0.0F);
      } else {
         return new ConstantFloat(value);
      }
   }
}
