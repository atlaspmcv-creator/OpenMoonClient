public class ShaderUtils {
   public static ShaderOption getShaderOption(String text, ShaderOption[] shaderOptionArray) {
      if (shaderOptionArray != null) {
         for (ShaderOption shaderOption : shaderOptionArray) {
            if (shaderOption.getName().equals(text)) {
               return shaderOption;
            }
         }
      }

      return null;
   }

   public static ShaderProfile detectProfile(ShaderProfile[] shaderProfileArray, ShaderOption[] shaderOptionArray, boolean flag) {
      if (shaderProfileArray != null) {
         for (ShaderProfile shaderProfile : shaderProfileArray) {
            if (matchProfile(shaderProfile, shaderOptionArray, flag)) {
               return shaderProfile;
            }
         }
      }

      return null;
   }

   public static boolean matchProfile(ShaderProfile shaderProfile, ShaderOption[] shaderOptionArray, boolean flag) {
      if (shaderProfile == null) {
         return false;
      }

      if (shaderOptionArray == null) {
         return false;
      }

      String[] textArray = shaderProfile.getOptions();

      for (String text : textArray) {
         ShaderOption shaderOption = getShaderOption(text, shaderOptionArray);
         if (shaderOption != null) {
            String text2 = flag ? shaderOption.getValueDefault() : shaderOption.getValue();
            String text3 = shaderProfile.getValue(text);
            if (!OptiFineConfig.equals(text2, text3)) {
               return false;
            }
         }
      }

      return true;
   }
}
