import java.io.BufferedReader;
import java.io.InputStreamReader;

public class TestExpressions {
   public static void main(String[] textArray) throws Exception {
      ExpressionParser expressionParser = new ExpressionParser(null);

      while (true) {
         try {
            InputStreamReader inputStreamReader = new InputStreamReader(System.in);
            BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
            String text = bufferedReader.readLine();
            if (text.length() == 0) {
               return;
            }

            IExpression iExpression = expressionParser.parse(text);
            if (iExpression instanceof IExpressionFloat iExpressionFloat) {
               float floatValue = iExpressionFloat.eval();
               System.out.println(floatValue + "");
            }

            if (iExpression instanceof IExpressionBool iExpressionBool) {
               boolean flag = iExpressionBool.eval();
               System.out.println(flag + "");
            }
         } catch (Exception exception) {
            exception.printStackTrace();
         }
      }
   }
}
