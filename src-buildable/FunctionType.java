import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.util.MathHelper;

public enum FunctionType {
   PLUS(10, ExpressionType.FLOAT, "+", ExpressionType.FLOAT, ExpressionType.FLOAT),
   MINUS(10, ExpressionType.FLOAT, "-", ExpressionType.FLOAT, ExpressionType.FLOAT),
   MUL(11, ExpressionType.FLOAT, "*", ExpressionType.FLOAT, ExpressionType.FLOAT),
   DIV(11, ExpressionType.FLOAT, "/", ExpressionType.FLOAT, ExpressionType.FLOAT),
   MOD(11, ExpressionType.FLOAT, "%", ExpressionType.FLOAT, ExpressionType.FLOAT),
   NEG(12, ExpressionType.FLOAT, "neg", ExpressionType.FLOAT),
   PI(ExpressionType.FLOAT, "pi"),
   SIN(ExpressionType.FLOAT, "sin", ExpressionType.FLOAT),
   COS(ExpressionType.FLOAT, "cos", ExpressionType.FLOAT),
   ASIN(ExpressionType.FLOAT, "asin", ExpressionType.FLOAT),
   ACOS(ExpressionType.FLOAT, "acos", ExpressionType.FLOAT),
   TAN(ExpressionType.FLOAT, "tan", ExpressionType.FLOAT),
   ATAN(ExpressionType.FLOAT, "atan", ExpressionType.FLOAT),
   ATAN2(ExpressionType.FLOAT, "atan2", ExpressionType.FLOAT, ExpressionType.FLOAT),
   TORAD(ExpressionType.FLOAT, "torad", ExpressionType.FLOAT),
   TODEG(ExpressionType.FLOAT, "todeg", ExpressionType.FLOAT),
   MIN(ExpressionType.FLOAT, "min", new ParametersVariable().first(ExpressionType.FLOAT).repeat(ExpressionType.FLOAT)),
   MAX(ExpressionType.FLOAT, "max", new ParametersVariable().first(ExpressionType.FLOAT).repeat(ExpressionType.FLOAT)),
   CLAMP(ExpressionType.FLOAT, "clamp", ExpressionType.FLOAT, ExpressionType.FLOAT, ExpressionType.FLOAT),
   ABS(ExpressionType.FLOAT, "abs", ExpressionType.FLOAT),
   FLOOR(ExpressionType.FLOAT, "floor", ExpressionType.FLOAT),
   CEIL(ExpressionType.FLOAT, "ceil", ExpressionType.FLOAT),
   EXP(ExpressionType.FLOAT, "exp", ExpressionType.FLOAT),
   FRAC(ExpressionType.FLOAT, "frac", ExpressionType.FLOAT),
   LOG(ExpressionType.FLOAT, "log", ExpressionType.FLOAT),
   POW(ExpressionType.FLOAT, "pow", ExpressionType.FLOAT, ExpressionType.FLOAT),
   RANDOM(ExpressionType.FLOAT, "random"),
   ROUND(ExpressionType.FLOAT, "round", ExpressionType.FLOAT),
   SIGNUM(ExpressionType.FLOAT, "signum", ExpressionType.FLOAT),
   SQRT(ExpressionType.FLOAT, "sqrt", ExpressionType.FLOAT),
   FMOD(ExpressionType.FLOAT, "fmod", ExpressionType.FLOAT, ExpressionType.FLOAT),
   TIME(ExpressionType.FLOAT, "time"),
   IF(ExpressionType.FLOAT, "WTapBlatant", new ParametersVariable().first(ExpressionType.BOOL, ExpressionType.FLOAT).repeat(ExpressionType.BOOL, ExpressionType.FLOAT).last(ExpressionType.FLOAT)),
   NOT(12, ExpressionType.BOOL, "!", ExpressionType.BOOL),
   AND(3, ExpressionType.BOOL, "&&", ExpressionType.BOOL, ExpressionType.BOOL),
   OR(2, ExpressionType.BOOL, "||", ExpressionType.BOOL, ExpressionType.BOOL),
   GREATER(8, ExpressionType.BOOL, ">", ExpressionType.FLOAT, ExpressionType.FLOAT),
   GREATER_OR_EQUAL(8, ExpressionType.BOOL, ">=", ExpressionType.FLOAT, ExpressionType.FLOAT),
   SMALLER(8, ExpressionType.BOOL, "<", ExpressionType.FLOAT, ExpressionType.FLOAT),
   SMALLER_OR_EQUAL(8, ExpressionType.BOOL, "<=", ExpressionType.FLOAT, ExpressionType.FLOAT),
   EQUAL(7, ExpressionType.BOOL, "==", ExpressionType.FLOAT, ExpressionType.FLOAT),
   NOT_EQUAL(7, ExpressionType.BOOL, "!=", ExpressionType.FLOAT, ExpressionType.FLOAT),
   BETWEEN(7, ExpressionType.BOOL, "between", ExpressionType.FLOAT, ExpressionType.FLOAT, ExpressionType.FLOAT),
   EQUALS(7, ExpressionType.BOOL, "equals", ExpressionType.FLOAT, ExpressionType.FLOAT, ExpressionType.FLOAT),
   IN(ExpressionType.BOOL, "in", new ParametersVariable().first(ExpressionType.FLOAT).repeat(ExpressionType.FLOAT).last(ExpressionType.FLOAT)),
   SMOOTH(ExpressionType.FLOAT, "smooth", new ParametersVariable().first(ExpressionType.FLOAT).repeat(ExpressionType.FLOAT).maxCount(4)),
   TRUE(ExpressionType.BOOL, "true"),
   FALSE(ExpressionType.BOOL, "false"),
   VEC2(ExpressionType.FLOAT_ARRAY, "vec2", ExpressionType.FLOAT, ExpressionType.FLOAT),
   VEC3(ExpressionType.FLOAT_ARRAY, "vec3", ExpressionType.FLOAT, ExpressionType.FLOAT, ExpressionType.FLOAT),
   VEC4(ExpressionType.FLOAT_ARRAY, "vec4", ExpressionType.FLOAT, ExpressionType.FLOAT, ExpressionType.FLOAT, ExpressionType.FLOAT);

   private final int precedence;
   private final ExpressionType expressionType;
   private final String name;
   private final IParameters parameters;
   public static FunctionType[] VALUES = values();
   private static final Map<Integer, Float> mapSmooth = new HashMap<>();

   FunctionType(ExpressionType expressionType2, String text, ExpressionType... expressionTypeArray) {
      this(0, expressionType2, text, expressionTypeArray);
   }

   FunctionType(int value, ExpressionType expressionType2, String text, ExpressionType... expressionTypeArray) {
      this(value, expressionType2, text, new Parameters(expressionTypeArray));
   }

   FunctionType(ExpressionType expressionType2, String text, IParameters iParameters) {
      this(0, expressionType2, text, iParameters);
   }

   FunctionType(int value, ExpressionType expressionType2, String text, IParameters iParameters) {
      this.precedence = value;
      this.expressionType = expressionType2;
      this.name = text;
      this.parameters = iParameters;
   }

   public String getName() {
      return this.name;
   }

   public int getPrecedence() {
      return this.precedence;
   }

   public ExpressionType getExpressionType() {
      return this.expressionType;
   }

   public IParameters getParameters() {
      return this.parameters;
   }

   public int getParameterCount(IExpression[] iExpressionArray) {
      return this.parameters.getParameterTypes(iExpressionArray).length;
   }

   public ExpressionType[] getParameterTypes(IExpression[] iExpressionArray) {
      return this.parameters.getParameterTypes(iExpressionArray);
   }

   public float evalFloat(IExpression[] iExpressionArray) {
      switch (this) {
         case PLUS:
            return evalFloat(iExpressionArray, 0) + evalFloat(iExpressionArray, 1);
         case MINUS:
            return evalFloat(iExpressionArray, 0) - evalFloat(iExpressionArray, 1);
         case MUL:
            return evalFloat(iExpressionArray, 0) * evalFloat(iExpressionArray, 1);
         case DIV:
            return evalFloat(iExpressionArray, 0) / evalFloat(iExpressionArray, 1);
         case MOD:
            float floatValue = evalFloat(iExpressionArray, 0);
            float floatValue2 = evalFloat(iExpressionArray, 1);
            return floatValue - floatValue2 * (int)(floatValue / floatValue2);
         case NEG:
            return -evalFloat(iExpressionArray, 0);
         case PI:
            return MathHelper.aJq;
         case SIN:
            return MathHelper.eS(evalFloat(iExpressionArray, 0));
         case COS:
            return MathHelper.cos(evalFloat(iExpressionArray, 0));
         case ASIN:
            return MathUtils.asin(evalFloat(iExpressionArray, 0));
         case ACOS:
            return MathUtils.acos(evalFloat(iExpressionArray, 0));
         case TAN:
            return (float)Math.tan(evalFloat(iExpressionArray, 0));
         case ATAN:
            return (float)Math.atan(evalFloat(iExpressionArray, 0));
         case ATAN2:
            return MathHelper.O(evalFloat(iExpressionArray, 0), evalFloat(iExpressionArray, 1));
         case TORAD:
            return MathUtils.toRad(evalFloat(iExpressionArray, 0));
         case TODEG:
            return MathUtils.toDeg(evalFloat(iExpressionArray, 0));
         case MIN:
            return this.getMin(iExpressionArray);
         case MAX:
            return this.getMax(iExpressionArray);
         case CLAMP:
            return MathHelper.clamp_float(evalFloat(iExpressionArray, 0), evalFloat(iExpressionArray, 1), evalFloat(iExpressionArray, 2));
         case ABS:
            return MathHelper.abs(evalFloat(iExpressionArray, 0));
         case FLOOR:
            return MathHelper.floor_float(evalFloat(iExpressionArray, 0));
         case CEIL:
            return MathHelper.ceiling_float_int(evalFloat(iExpressionArray, 0));
         case EXP:
            return (float)Math.exp(evalFloat(iExpressionArray, 0));
         case FRAC:
            return (float)MathHelper.func_181162_h(evalFloat(iExpressionArray, 0));
         case LOG:
            return (float)Math.log(evalFloat(iExpressionArray, 0));
         case POW:
            return (float)Math.pow(evalFloat(iExpressionArray, 0), evalFloat(iExpressionArray, 1));
         case RANDOM:
            return (float)Math.random();
         case ROUND:
            return Math.round(evalFloat(iExpressionArray, 0));
         case SIGNUM:
            return Math.signum(evalFloat(iExpressionArray, 0));
         case SQRT:
            return MathHelper.sqrt_float(evalFloat(iExpressionArray, 0));
         case FMOD:
            float floatValue3 = evalFloat(iExpressionArray, 0);
            float floatValue4 = evalFloat(iExpressionArray, 1);
            return floatValue3 - floatValue4 * MathHelper.floor_float(floatValue3 / floatValue4);
         case TIME:
            Minecraft mc = Minecraft.getMinecraft();
            WorldClient worldClient = mc.theWorld;
            if (worldClient == null) {
               return 0.0F;
            }

            return (float)(worldClient.getTotalWorldTime() % 24000L) + OptiFineConfig.renderPartialTicks;
         case IF:
            int value = (iExpressionArray.length - 1) / 2;

            for (int value2 = 0; value2 < value; value2++) {
               int value3 = value2 * 2;
               if (evalBool(iExpressionArray, value3)) {
                  return evalFloat(iExpressionArray, value3 + 1);
               }
            }

            return evalFloat(iExpressionArray, value * 2);
         case NOT:
         case AND:
         case OR:
         case GREATER:
         case GREATER_OR_EQUAL:
         case SMALLER:
         case SMALLER_OR_EQUAL:
         case EQUAL:
         case NOT_EQUAL:
         case BETWEEN:
         case EQUALS:
         case IN:
         default:
            OptiFineConfig.warn("Unknown function type: " + this);
            return 0.0F;
         case SMOOTH:
            int value4 = (int)evalFloat(iExpressionArray, 0);
            float floatValue5 = evalFloat(iExpressionArray, 1);
            float floatValue6 = iExpressionArray.length > 2 ? evalFloat(iExpressionArray, 2) : 1.0F;
            float floatValue7 = iExpressionArray.length > 3 ? evalFloat(iExpressionArray, 3) : floatValue6;
            return Smoother.getSmoothValue(value4, floatValue5, floatValue6, floatValue7);
      }
   }

   private float getMin(IExpression[] iExpressionArray) {
      if (iExpressionArray.length == 2) {
         return Math.min(evalFloat(iExpressionArray, 0), evalFloat(iExpressionArray, 1));
      }

      float floatValue = evalFloat(iExpressionArray, 0);

      for (int value = 1; value < iExpressionArray.length; value++) {
         float floatValue2 = evalFloat(iExpressionArray, value);
         if (floatValue2 < floatValue) {
            floatValue = floatValue2;
         }
      }

      return floatValue;
   }

   private float getMax(IExpression[] iExpressionArray) {
      if (iExpressionArray.length == 2) {
         return Math.max(evalFloat(iExpressionArray, 0), evalFloat(iExpressionArray, 1));
      }

      float floatValue = evalFloat(iExpressionArray, 0);

      for (int value = 1; value < iExpressionArray.length; value++) {
         float floatValue2 = evalFloat(iExpressionArray, value);
         if (floatValue2 > floatValue) {
            floatValue = floatValue2;
         }
      }

      return floatValue;
   }

   private static float evalFloat(IExpression[] iExpressionArray, int value) {
      IExpressionFloat iExpressionFloat = (IExpressionFloat)iExpressionArray[value];
      return iExpressionFloat.eval();
   }

   public boolean evalBool(IExpression[] iExpressionArray) {
      switch (this) {
         case NOT:
            return !evalBool(iExpressionArray, 0);
         case AND:
            return evalBool(iExpressionArray, 0) && evalBool(iExpressionArray, 1);
         case OR:
            return evalBool(iExpressionArray, 0) || evalBool(iExpressionArray, 1);
         case GREATER:
            return evalFloat(iExpressionArray, 0) > evalFloat(iExpressionArray, 1);
         case GREATER_OR_EQUAL:
            return evalFloat(iExpressionArray, 0) >= evalFloat(iExpressionArray, 1);
         case SMALLER:
            return evalFloat(iExpressionArray, 0) < evalFloat(iExpressionArray, 1);
         case SMALLER_OR_EQUAL:
            return evalFloat(iExpressionArray, 0) <= evalFloat(iExpressionArray, 1);
         case EQUAL:
            return evalFloat(iExpressionArray, 0) == evalFloat(iExpressionArray, 1);
         case NOT_EQUAL:
            return evalFloat(iExpressionArray, 0) != evalFloat(iExpressionArray, 1);
         case BETWEEN:
            float floatValue = evalFloat(iExpressionArray, 0);
            return floatValue >= evalFloat(iExpressionArray, 1) && floatValue <= evalFloat(iExpressionArray, 2);
         case EQUALS:
            float floatValue2 = evalFloat(iExpressionArray, 0) - evalFloat(iExpressionArray, 1);
            float floatValue3 = evalFloat(iExpressionArray, 2);
            return Math.abs(floatValue2) <= floatValue3;
         case IN:
            float floatValue4 = evalFloat(iExpressionArray, 0);

            for (int value = 1; value < iExpressionArray.length; value++) {
               float floatValue5 = evalFloat(iExpressionArray, value);
               if (floatValue4 == floatValue5) {
                  return true;
               }
            }

            return false;
         case SMOOTH:
         default:
            OptiFineConfig.warn("Unknown function type: " + this);
            return false;
         case TRUE:
            return true;
         case FALSE:
            return false;
      }
   }

   private static boolean evalBool(IExpression[] iExpressionArray, int value) {
      IExpressionBool iExpressionBool = (IExpressionBool)iExpressionArray[value];
      return iExpressionBool.eval();
   }

   public float[] evalFloatArray(IExpression[] iExpressionArray) {
      switch (this) {
         case VEC2:
            return new float[]{evalFloat(iExpressionArray, 0), evalFloat(iExpressionArray, 1)};
         case VEC3:
            return new float[]{evalFloat(iExpressionArray, 0), evalFloat(iExpressionArray, 1), evalFloat(iExpressionArray, 2)};
         case VEC4:
            return new float[]{evalFloat(iExpressionArray, 0), evalFloat(iExpressionArray, 1), evalFloat(iExpressionArray, 2), evalFloat(iExpressionArray, 3)};
         default:
            OptiFineConfig.warn("Unknown function type: " + this);
            return null;
      }
   }

   public static FunctionType parse(String text) {
      for (FunctionType functionType : VALUES) {
         if (functionType.getName().equals(text)) {
            return functionType;
         }
      }

      return null;
   }
}
