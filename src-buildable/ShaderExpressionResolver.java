import java.util.HashMap;
import java.util.Map;
import net.minecraft.world.biome.BiomeGenBase;

public class ShaderExpressionResolver implements IExpressionResolver {
   private final Map<String, IExpression> brv = new HashMap<>();

   public ShaderExpressionResolver(Map<String, IExpression> map) {
      this.registerExpressions();

      for (String text : map.keySet()) {
         IExpression iExpression = (IExpression)map.get(text);
         this.registerExpression(text, iExpression);
      }
   }

   private void registerExpressions() {
      ShaderParameterFloat[] shaderParameterFloatArray = ShaderParameterFloat.values();

      for (ShaderParameterFloat shaderParameterFloat : shaderParameterFloatArray) {
         this.addParameterFloat(this.brv, shaderParameterFloat);
      }

      ShaderParameterBool[] shaderParameterBoolArray = ShaderParameterBool.values();

      for (ShaderParameterBool shaderParameterBool : shaderParameterBoolArray) {
         this.brv.put(shaderParameterBool.getName(), shaderParameterBool);
      }

      for (BiomeGenBase biomeGenBase : BiomeGenBase.BIOME_ID_MAP.values()) {
         String text = biomeGenBase.biomeName.trim();
         text = "BIOME_" + text.toUpperCase().replace(' ', '_');
         int value = biomeGenBase.biomeID;
         ConstantFloat constantFloat = new ConstantFloat(value);
         this.registerExpression(text, constantFloat);
      }
   }

   private void addParameterFloat(Map<String, IExpression> map, ShaderParameterFloat shaderParameterFloat) {
      String[] textArray = shaderParameterFloat.getIndexNames1();
      if (textArray == null) {
         map.put(shaderParameterFloat.getName(), new ShaderParameterIndexed(shaderParameterFloat));
      } else {
         for (int value = 0; value < textArray.length; value++) {
            String text = textArray[value];
            String[] textArray2 = shaderParameterFloat.getIndexNames2();
            if (textArray2 == null) {
               map.put(shaderParameterFloat.getName() + "." + text, new ShaderParameterIndexed(shaderParameterFloat, value));
            } else {
               for (int value2 = 0; value2 < textArray2.length; value2++) {
                  String text2 = textArray2[value2];
                  map.put(shaderParameterFloat.getName() + "." + text + "." + text2, new ShaderParameterIndexed(shaderParameterFloat, value, value2));
               }
            }
         }
      }
   }

   public boolean registerExpression(String text, IExpression iExpression) {
      if (this.brv.containsKey(text)) {
         SMCLog.warning("Expression already defined: " + text);
         return false;
      } else {
         this.brv.put(text, iExpression);
         return true;
      }
   }

   @Override
   public IExpression getExpression(String text) {
      return this.brv.get(text);
   }

   public boolean hasExpression(String text) {
      return this.brv.containsKey(text);
   }
}
