import java.util.HashMap;
import java.util.Map;

public class ShaderOptionResolver implements IExpressionResolver {
   private final Map<String, ExpressionShaderOptionSwitch> bql = new HashMap<>();

   public ShaderOptionResolver(ShaderOption[] shaderOptionArray) {
      for (ShaderOption shaderOption : shaderOptionArray) {
         if (shaderOption instanceof ShaderOptionSwitch shaderOptionSwitch) {
            ExpressionShaderOptionSwitch expressionShaderOptionSwitch = new ExpressionShaderOptionSwitch(shaderOptionSwitch);
            this.bql.put(shaderOption.getName(), expressionShaderOptionSwitch);
         }
      }
   }

   @Override
   public IExpression getExpression(String text) {
      return this.bql.get(text);
   }
}
