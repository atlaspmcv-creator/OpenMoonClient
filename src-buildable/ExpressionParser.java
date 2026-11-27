import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Deque;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

public class ExpressionParser {
   private final IExpressionResolver expressionResolver;

   public ExpressionParser(IExpressionResolver iExpressionResolver) {
      this.expressionResolver = iExpressionResolver;
   }

   public IExpressionFloat parseFloat(String text) throws ParseException {
      IExpression iExpression = this.parse(text);
      if (!(iExpression instanceof IExpressionFloat)) {
         throw new ParseException("Not a float expression: " + iExpression.getExpressionType());
      } else {
         return (IExpressionFloat)iExpression;
      }
   }

   public IExpressionBool parseBool(String text) throws ParseException {
      IExpression iExpression = this.parse(text);
      if (!(iExpression instanceof IExpressionBool)) {
         throw new ParseException("Not a boolean expression: " + iExpression.getExpressionType());
      } else {
         return (IExpressionBool)iExpression;
      }
   }

   public IExpression parse(String text) throws ParseException {
      try {
         Token[] tokenArray = TokenParser.parse(text);
         if (tokenArray == null) {
            return null;
         }

         ArrayDeque arrayDeque = new ArrayDeque<>(Arrays.asList(tokenArray));
         return this.parseInfix(arrayDeque);
      } catch (IOException iOException) {
         throw new ParseException(iOException.getMessage(), iOException);
      }
   }

   private IExpression parseInfix(Deque<Token> deque) throws ParseException {
      if (deque.isEmpty()) {
         return null;
      }

      LinkedList linkedList = new LinkedList();
      LinkedList linkedList2 = new LinkedList();
      IExpression iExpression = this.parseExpression(deque);
      checkNull(iExpression, "Missing expression");
      linkedList.add(iExpression);

      while (true) {
         Token token = (Token)deque.poll();
         if (token == null) {
            return this.makeInfix(linkedList, linkedList2);
         }

         if (token.getType() != TokenType.OPERATOR) {
            throw new ParseException("Invalid operator: " + token);
         }

         IExpression iExpression2 = this.parseExpression(deque);
         checkNull(iExpression2, "Missing expression");
         linkedList2.add(token);
         linkedList.add(iExpression2);
      }
   }

   private IExpression makeInfix(List<IExpression> list, List<Token> list2) throws ParseException {
      LinkedList linkedList = new LinkedList();

      for (Token token : list2) {
         FunctionType functionType = FunctionType.parse(token.getText());
         checkNull(functionType, "Invalid operator: " + token);
         linkedList.add(functionType);
      }

      return this.makeInfixFunc(list, linkedList);
   }

   private IExpression makeInfixFunc(List<IExpression> list, List<FunctionType> list2) throws ParseException {
      if (list.size() != list2.size() + 1) {
         throw new ParseException("Invalid infix expression, expressions: " + list.size() + ", operators: " + list2.size());
      }

      if (list.size() == 1) {
         return (IExpression)list.get(0);
      }

      int value = Integer.MAX_VALUE;
      int value2 = Integer.MIN_VALUE;

      for (FunctionType functionType : list2) {
         value = Math.min(functionType.getPrecedence(), value);
         value2 = Math.max(functionType.getPrecedence(), value2);
      }

      if (value2 >= value && value2 - value <= 10) {
         for (int value3 = value2; value3 >= value; value3--) {
            this.mergeOperators(list, list2, value3);
         }

         if (list.size() == 1 && list2.size() == 0) {
            return (IExpression)list.get(0);
         } else {
            throw new ParseException("Error merging operators, expressions: " + list.size() + ", operators: " + list2.size());
         }
      } else {
         throw new ParseException("Invalid infix precedence, min: " + value + ", max: " + value2);
      }
   }

   private void mergeOperators(List<IExpression> list, List<FunctionType> list2, int value) throws ParseException {
      for (int value2 = 0; value2 < list2.size(); value2++) {
         FunctionType functionType = (FunctionType)list2.get(value2);
         if (functionType.getPrecedence() == value) {
            list2.remove(value2);
            IExpression iExpression = (IExpression)list.remove(value2);
            IExpression iExpression2 = (IExpression)list.remove(value2);
            IExpression iExpression3 = makeFunction(functionType, new IExpression[]{iExpression, iExpression2});
            list.add(value2, iExpression3);
            value2--;
         }
      }
   }

   private IExpression parseExpression(Deque<Token> deque) throws ParseException {
      Token token = (Token)deque.poll();
      checkNull(token, "Missing expression");
      switch (token.getType()) {
         case NUMBER:
            return parseNumber(token);
         case IDENTIFIER:
            FunctionType functionType = this.getFunctionType(token, deque);
            if (functionType != null) {
               return this.parseFunction(functionType, deque);
            }

            return this.parseVariable(token);
         case BRACKET_OPEN:
            return this.parseGroup(token, deque);
         case OPERATOR:
            FunctionType functionType2 = FunctionType.parse(token.getText());
            checkNull(functionType2, "Invalid operator: " + token);
            if (functionType2 == FunctionType.PLUS) {
               return this.parseExpression(deque);
            } else if (functionType2 == FunctionType.MINUS) {
               IExpression iExpression = this.parseExpression(deque);
               return makeFunction(FunctionType.NEG, new IExpression[]{iExpression});
            } else if (functionType2 == FunctionType.NOT) {
               IExpression iExpression2 = this.parseExpression(deque);
               return makeFunction(FunctionType.NOT, new IExpression[]{iExpression2});
            }
         default:
            throw new ParseException("Invalid expression: " + token);
      }
   }

   private static IExpression parseNumber(Token token) throws ParseException {
      float floatValue = OptiFineConfig.parseFloat(token.getText(), Float.NaN);
      if (Float.isNaN(floatValue)) {
         throw new ParseException("Invalid float value: " + token);
      } else {
         return new ConstantFloat(floatValue);
      }
   }

   private FunctionType getFunctionType(Token token, Deque<Token> deque) throws ParseException {
      Token token2 = (Token)deque.peek();
      if (token2 != null && token2.getType() == TokenType.BRACKET_OPEN) {
         FunctionType functionType = FunctionType.parse(token2.getText());
         checkNull(functionType, "Unknown function: " + token2.getType());
         return functionType;
      } else {
         FunctionType functionType2 = FunctionType.parse(token.getText());
         if (functionType2 == null) {
            return null;
         } else if (functionType2.getParameterCount(new IExpression[0]) > 0) {
            throw new ParseException("Missing arguments: " + functionType2);
         } else {
            return functionType2;
         }
      }
   }

   private IExpression parseFunction(FunctionType functionType, Deque<Token> deque) throws ParseException {
      if (functionType.getParameterCount(new IExpression[0]) == 0) {
         Token token = (Token)deque.peek();
         if (token == null || token.getType() != TokenType.BRACKET_OPEN) {
            return makeFunction(functionType, new IExpression[0]);
         }
      }

      Token token2 = (Token)deque.poll();
      Deque deque2 = getGroup(deque, TokenType.BRACKET_CLOSE, true);
      IExpression[] iExpressionArray = this.parseExpressions(deque2);
      return makeFunction(functionType, iExpressionArray);
   }

   private IExpression[] parseExpressions(Deque<Token> deque) throws ParseException {
      ArrayList list = new ArrayList();

      while (true) {
         Deque deque2 = getGroup(deque, TokenType.COMMA, false);
         IExpression iExpression = this.parseInfix(deque2);
         if (iExpression == null) {
            return (IExpression[])list.toArray(new IExpression[0]);
         }

         list.add(iExpression);
      }
   }

   private static IExpression makeFunction(FunctionType functionType, IExpression[] iExpressionArray) throws ParseException {
      ExpressionType[] expressionTypeArray = functionType.getParameterTypes(iExpressionArray);
      if (iExpressionArray.length != expressionTypeArray.length) {
         throw new ParseException("Invalid number of arguments, function: \"" + functionType.getName() + "\", count arguments: " + iExpressionArray.length + ", should be: " + expressionTypeArray.length);
      }

      for (int value = 0; value < iExpressionArray.length; value++) {
         IExpression iExpression = iExpressionArray[value];
         ExpressionType expressionType = iExpression.getExpressionType();
         ExpressionType expressionType2 = expressionTypeArray[value];
         if (expressionType != expressionType2) {
            throw new ParseException("Invalid argument type, function: \"" + functionType.getName() + "\", index: " + value + ", type: " + expressionType + ", should be: " + expressionType2);
         }
      }

      if (functionType.getExpressionType() == ExpressionType.FLOAT) {
         return new FunctionFloat(functionType, iExpressionArray);
      } else if (functionType.getExpressionType() == ExpressionType.BOOL) {
         return new FunctionBool(functionType, iExpressionArray);
      } else if (functionType.getExpressionType() == ExpressionType.FLOAT_ARRAY) {
         return new FunctionFloatArray(functionType, iExpressionArray);
      } else {
         throw new ParseException("Unknown function type: " + functionType.getExpressionType() + ", function: " + functionType.getName());
      }
   }

   private IExpression parseVariable(Token token) throws ParseException {
      if (this.expressionResolver == null) {
         throw new ParseException("Model variable not found: " + token);
      } else {
         IExpression iExpression = this.expressionResolver.getExpression(token.getText());
         if (iExpression == null) {
            throw new ParseException("Model variable not found: " + token);
         } else {
            return iExpression;
         }
      }
   }

   private IExpression parseGroup(Token token, Deque<Token> deque) throws ParseException {
      Deque deque2 = getGroup(deque, TokenType.BRACKET_CLOSE, true);
      return this.parseInfix(deque2);
   }

   private static Deque<Token> getGroup(Deque<Token> deque, TokenType tokenType, boolean flag) throws ParseException {
      ArrayDeque arrayDeque = new ArrayDeque();
      int value = 0;
      Iterator iterator = deque.iterator();

      while (iterator.hasNext()) {
         Token token = (Token)iterator.next();
         iterator.remove();
         if (value == 0 && token.getType() == tokenType) {
            return arrayDeque;
         }

         arrayDeque.add(token);
         if (token.getType() == TokenType.BRACKET_OPEN) {
            value++;
         }

         if (token.getType() == TokenType.BRACKET_CLOSE) {
            value--;
         }
      }

      if (flag) {
         throw new ParseException("Missing end token: " + tokenType);
      } else {
         return arrayDeque;
      }
   }

   private static void checkNull(Object object, String text) throws ParseException {
      if (object == null) {
         throw new ParseException(text);
      }
   }
}
