import java.util.ArrayList;
import java.util.Map;

public class CustomUniforms {
   private final CustomUniform[] brt;
   private final IExpressionCached[] bru;

   public CustomUniforms(CustomUniform[] customUniformArray, Map<String, IExpression> map) {
      this.brt = customUniformArray;
      ArrayList list = new ArrayList();

      for (String text : map.keySet()) {
         IExpression iExpression = (IExpression)map.get(text);
         if (iExpression instanceof IExpressionCached iExpressionCached) {
            list.add(iExpressionCached);
         }
      }

      this.bru = (IExpressionCached[])list.toArray(new IExpressionCached[0]);
   }

   public void setProgram(int value) {
      for (CustomUniform customUniform : this.brt) {
         customUniform.setProgram(value);
      }
   }

   public void update() {
      this.resetCache();

      for (CustomUniform customUniform : this.brt) {
         customUniform.update();
      }
   }

   private void resetCache() {
      for (IExpressionCached iExpressionCached : this.bru) {
         iExpressionCached.reset();
      }
   }

   public void reset() {
      for (CustomUniform customUniform : this.brt) {
         customUniform.reset();
      }
   }
}
