public enum UniformType {
   BOOL,
   INT,
   FLOAT,
   VEC2,
   VEC3,
   VEC4;

   public ShaderUniformBase makeShaderUniform(String text) {
      switch (this) {
         case BOOL:
         case INT:
            return new ShaderUniform1i(text);
         case FLOAT:
            return new ShaderUniform1f(text);
         case VEC2:
            return new ShaderUniform2f(text);
         case VEC3:
            return new ShaderUniform3f(text);
         case VEC4:
            return new ShaderUniform4f(text);
         default:
            throw new RuntimeException("Unknown uniform type: " + this);
      }
   }

   public void updateUniform(IExpression iExpression, ShaderUniformBase shaderUniformBase) {
      switch (this) {
         case BOOL:
            this.updateUniformBool((IExpressionBool)iExpression, (ShaderUniform1i)shaderUniformBase);
            return;
         case INT:
            this.updateUniformInt((IExpressionFloat)iExpression, (ShaderUniform1i)shaderUniformBase);
            return;
         case FLOAT:
            this.updateUniformFloat((IExpressionFloat)iExpression, (ShaderUniform1f)shaderUniformBase);
            return;
         case VEC2:
            this.updateUniformFloat2((IExpressionFloatArray)iExpression, (ShaderUniform2f)shaderUniformBase);
            return;
         case VEC3:
            this.updateUniformFloat3((IExpressionFloatArray)iExpression, (ShaderUniform3f)shaderUniformBase);
            return;
         case VEC4:
            this.updateUniformFloat4((IExpressionFloatArray)iExpression, (ShaderUniform4f)shaderUniformBase);
            return;
         default:
            throw new RuntimeException("Unknown uniform type: " + this);
      }
   }

   private void updateUniformBool(IExpressionBool iExpressionBool, ShaderUniform1i shaderUniform1i) {
      boolean flag = iExpressionBool.eval();
      int value = flag ? 1 : 0;
      shaderUniform1i.setValue(value);
   }

   private void updateUniformInt(IExpressionFloat iExpressionFloat, ShaderUniform1i shaderUniform1i) {
      int value = (int)iExpressionFloat.eval();
      shaderUniform1i.setValue(value);
   }

   private void updateUniformFloat(IExpressionFloat iExpressionFloat, ShaderUniform1f shaderUniform1f) {
      float floatValue = iExpressionFloat.eval();
      shaderUniform1f.setValue(floatValue);
   }

   private void updateUniformFloat2(IExpressionFloatArray iExpressionFloatArray, ShaderUniform2f shaderUniform2f) {
      float[] floatValueArray = iExpressionFloatArray.eval();
      if (floatValueArray.length != 2) {
         throw new RuntimeException("Value length is not 2, length: " + floatValueArray.length);
      }

      shaderUniform2f.setValue(floatValueArray[0], floatValueArray[1]);
   }

   private void updateUniformFloat3(IExpressionFloatArray iExpressionFloatArray, ShaderUniform3f shaderUniform3f) {
      float[] floatValueArray = iExpressionFloatArray.eval();
      if (floatValueArray.length != 3) {
         throw new RuntimeException("Value length is not 3, length: " + floatValueArray.length);
      }

      shaderUniform3f.setValue(floatValueArray[0], floatValueArray[1], floatValueArray[2]);
   }

   private void updateUniformFloat4(IExpressionFloatArray iExpressionFloatArray, ShaderUniform4f shaderUniform4f) {
      float[] floatValueArray = iExpressionFloatArray.eval();
      if (floatValueArray.length != 4) {
         throw new RuntimeException("Value length is not 4, length: " + floatValueArray.length);
      }

      shaderUniform4f.setValue(floatValueArray[0], floatValueArray[1], floatValueArray[2], floatValueArray[3]);
   }

   public boolean matchesExpressionType(ExpressionType expressionType) {
      switch (this) {
         case BOOL:
            return expressionType == ExpressionType.BOOL;
         case INT:
         case FLOAT:
            return expressionType == ExpressionType.FLOAT;
         case VEC2:
         case VEC3:
         case VEC4:
            return expressionType == ExpressionType.FLOAT_ARRAY;
         default:
            throw new RuntimeException("Unknown uniform type: " + this);
      }
   }

   public static UniformType parse(String text) {
      UniformType[] uniformTypeArray = values();

      for (UniformType uniformType : uniformTypeArray) {
         if (uniformType.name().toLowerCase().equals(text)) {
            return uniformType;
         }
      }

      return null;
   }
}
