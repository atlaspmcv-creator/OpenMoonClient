import java.util.ArrayList;
import java.util.Arrays;

public class ParametersVariable implements IParameters {
   private final ExpressionType[] first;
   private final ExpressionType[] repeat;
   private final ExpressionType[] last;
   private int maxCount = Integer.MAX_VALUE;
   private static final ExpressionType[] EMPTY = new ExpressionType[0];

   public ParametersVariable() {
      this(null, null, null);
   }

   public ParametersVariable(ExpressionType[] expressionTypeArray, ExpressionType[] expressionTypeArray2, ExpressionType[] expressionTypeArray3) {
      this(expressionTypeArray, expressionTypeArray2, expressionTypeArray3, Integer.MAX_VALUE);
   }

   public ParametersVariable(ExpressionType[] expressionTypeArray, ExpressionType[] expressionTypeArray2, ExpressionType[] expressionTypeArray3, int value) {
      this.first = normalize(expressionTypeArray);
      this.repeat = normalize(expressionTypeArray2);
      this.last = normalize(expressionTypeArray3);
      this.maxCount = value;
   }

   private static ExpressionType[] normalize(ExpressionType[] expressionTypeArray) {
      return expressionTypeArray == null ? EMPTY : expressionTypeArray;
   }

   public ExpressionType[] getFirst() {
      return this.first;
   }

   public ExpressionType[] getRepeat() {
      return this.repeat;
   }

   public ExpressionType[] getLast() {
      return this.last;
   }

   public int getCountRepeat() {
      return this.first == null ? 0 : this.first.length;
   }

   @Override
   public ExpressionType[] getParameterTypes(IExpression[] iExpressionArray) {
      int value = this.first.length + this.last.length;
      int value2 = iExpressionArray.length - value;
      int value3 = 0;

      for (int value4 = 0; value4 + this.repeat.length <= value2 && value + value4 + this.repeat.length <= this.maxCount; value4 += this.repeat.length) {
         value3++;
      }

      ArrayList list = new ArrayList<>(Arrays.asList(this.first));

      for (int value5 = 0; value5 < value3; value5++) {
         list.addAll(Arrays.asList(this.repeat));
      }

      list.addAll(Arrays.asList(this.last));
      return (ExpressionType[])list.toArray(new ExpressionType[0]);
   }

   public ParametersVariable first(ExpressionType... expressionTypeArray) {
      return new ParametersVariable(expressionTypeArray, this.repeat, this.last);
   }

   public ParametersVariable repeat(ExpressionType... expressionTypeArray) {
      return new ParametersVariable(this.first, expressionTypeArray, this.last);
   }

   public ParametersVariable last(ExpressionType... expressionTypeArray) {
      return new ParametersVariable(this.first, this.repeat, expressionTypeArray);
   }

   public ParametersVariable maxCount(int value) {
      return new ParametersVariable(this.first, this.repeat, this.last, value);
   }
}
