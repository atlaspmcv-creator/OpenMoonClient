import java.util.ArrayList;

public class ShaderOptionProfile extends ShaderOption {
   private ShaderProfile[] bqh = null;
   private ShaderOption[] bqi = null;
   private static final String bqj = "<profile>";
   private static final String bqk = "<custom>";

   public ShaderOptionProfile(ShaderProfile[] shaderProfileArray, ShaderOption[] shaderOptionArray) {
      super("<profile>", "", detectProfileName(shaderProfileArray, shaderOptionArray), getProfileNames(shaderProfileArray), detectProfileName(shaderProfileArray, shaderOptionArray, true), null);
      this.bqh = shaderProfileArray;
      this.bqi = shaderOptionArray;
   }

   @Override
   public void nextValue() {
      super.nextValue();
      if (this.getValue().equals("<custom>")) {
         super.nextValue();
      }

      this.applyProfileOptions();
   }

   public void updateProfile() {
      ShaderProfile shaderProfile = this.getProfile(this.getValue());
      if (!ShaderUtils.matchProfile(shaderProfile, this.bqi, false)) {
         String text = detectProfileName(this.bqh, this.bqi);
         this.setValue(text);
      }
   }

   private void applyProfileOptions() {
      ShaderProfile shaderProfile = this.getProfile(this.getValue());
      if (shaderProfile != null) {
         String[] textArray = shaderProfile.getOptions();

         for (String text : textArray) {
            ShaderOption shaderOption = this.getOption(text);
            if (shaderOption != null) {
               String text2 = shaderProfile.getValue(text);
               shaderOption.setValue(text2);
            }
         }
      }
   }

   private ShaderOption getOption(String text) {
      for (ShaderOption shaderOption : this.bqi) {
         if (shaderOption.getName().equals(text)) {
            return shaderOption;
         }
      }

      return null;
   }

   private ShaderProfile getProfile(String text) {
      for (ShaderProfile shaderProfile : this.bqh) {
         if (shaderProfile.getName().equals(text)) {
            return shaderProfile;
         }
      }

      return null;
   }

   @Override
   public String getNameText() {
      return Lang.get("of.shaders.profile");
   }

   @Override
   public String getValueText(String text) {
      return text.equals("<custom>") ? Lang.get("of.general.custom", "<custom>") : Shaders.translate("profile." + text, text);
   }

   @Override
   public String getValueColor(String text) {
      return text.equals("<custom>") ? "§c" : "§a";
   }

   @Override
   public String getDescriptionText() {
      String text = Shaders.translate("profile.comment", null);
      if (text != null) {
         return text;
      }

      StringBuilder stringBuilder = new StringBuilder();

      for (ShaderProfile shaderProfile : this.bqh) {
         String text2 = shaderProfile.getName();
         if (text2 != null) {
            String text3 = Shaders.translate("profile." + text2 + ".comment", null);
            if (text3 != null) {
               stringBuilder.append(text3);
               if (!text3.endsWith(". ")) {
                  stringBuilder.append(". ");
               }
            }
         }
      }

      return stringBuilder.toString();
   }

   private static String detectProfileName(ShaderProfile[] shaderProfileArray, ShaderOption[] shaderOptionArray) {
      return detectProfileName(shaderProfileArray, shaderOptionArray, false);
   }

   private static String detectProfileName(ShaderProfile[] shaderProfileArray, ShaderOption[] shaderOptionArray, boolean flag) {
      ShaderProfile shaderProfile = ShaderUtils.detectProfile(shaderProfileArray, shaderOptionArray, flag);
      return shaderProfile == null ? "<custom>" : shaderProfile.getName();
   }

   private static String[] getProfileNames(ShaderProfile[] shaderProfileArray) {
      ArrayList list = new ArrayList();

      for (ShaderProfile shaderProfile : shaderProfileArray) {
         list.add(shaderProfile.getName());
      }

      list.add("<custom>");
      return (String[])list.toArray(new String[0]);
   }
}
