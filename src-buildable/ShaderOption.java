import java.util.Arrays;
import java.util.List;

public abstract class ShaderOption {
   private String name = null;
   private String description = null;
   private String value = null;
   private String[] bqc = null;
   private String valueDefault = null;
   private String[] bqd = null;
   private boolean enabled = true;
   private boolean visible = true;
   public static final String bqe = "§a";
   public static final String bqf = "§c";
   public static final String bqg = "§9";

   public ShaderOption(String text, String text2, String text3, String[] textArray, String text4, String text5) {
      this.name = text;
      this.description = text2;
      this.value = text3;
      this.bqc = textArray;
      this.valueDefault = text4;
      if (text5 != null) {
         this.bqd = new String[]{text5};
      }
   }

   public String getName() {
      return this.name;
   }

   public String aaq() {
      return this.description;
   }

   public String getDescriptionText() {
      String text = OptiFineConfig.normalize(this.description);
      text = StrUtils.removePrefix(text, "//");
      return Shaders.translate("option." + this.getName() + ".comment", text);
   }

   public void setDescription(String text) {
      this.description = text;
   }

   public String getValue() {
      return this.value;
   }

   public boolean setValue(String text) {
      int value2 = getIndex(text, this.bqc);
      if (value2 < 0) {
         return false;
      }

      this.value = text;
      return true;
   }

   public String getValueDefault() {
      return this.valueDefault;
   }

   public void resetValue() {
      this.value = this.valueDefault;
   }

   public void nextValue() {
      int value2 = getIndex(this.value, this.bqc);
      if (value2 >= 0) {
         value2 = (value2 + 1) % this.bqc.length;
         this.value = this.bqc[value2];
      }
   }

   public void prevValue() {
      int value2 = getIndex(this.value, this.bqc);
      if (value2 >= 0) {
         value2 = (value2 - 1 + this.bqc.length) % this.bqc.length;
         this.value = this.bqc[value2];
      }
   }

   private static int getIndex(String text, String[] textArray) {
      for (int value2 = 0; value2 < textArray.length; value2++) {
         String text2 = textArray[value2];
         if (text2.equals(text)) {
            return value2;
         }
      }

      return -1;
   }

   public String[] getPaths() {
      return this.bqd;
   }

   public void addPaths(String[] textArray) {
      List list = Arrays.asList(this.bqd);

      for (String text : textArray) {
         if (!list.contains(text)) {
            this.bqd = (String[])OptiFineConfig.addObjectToArray(this.bqd, (Object)text);
         }
      }
   }

   public boolean isEnabled() {
      return this.enabled;
   }

   public void setEnabled(boolean flag) {
      this.enabled = flag;
   }

   public boolean isChanged() {
      return !OptiFineConfig.equals(this.value, this.valueDefault);
   }

   public boolean isVisible() {
      return this.visible;
   }

   public void setVisible(boolean flag) {
      this.visible = flag;
   }

   public boolean isValidValue(String text) {
      return getIndex(text, this.bqc) >= 0;
   }

   public String getNameText() {
      return Shaders.translate("option." + this.name, this.name);
   }

   public String getValueText(String text) {
      return Shaders.translate("value." + this.name + "." + text, text);
   }

   public String getValueColor(String text) {
      return "";
   }

   public boolean matchesLine(String text) {
      return false;
   }

   public boolean checkUsed() {
      return false;
   }

   public boolean isUsedInLine(String text) {
      return false;
   }

   public String getSourceLine() {
      return null;
   }

   public String[] getValues() {
      return (String[])this.bqc.clone();
   }

   public float getIndexNormalized() {
      if (this.bqc.length <= 1) {
         return 0.0F;
      }

      int value2 = getIndex(this.value, this.bqc);
      return value2 < 0 ? 0.0F : value2 / (this.bqc.length - 1.0F);
   }

   public void setIndexNormalized(float floatValue) {
      if (this.bqc.length > 1) {
         floatValue = OptiFineConfig.limit(floatValue, 0.0F, 1.0F);
         int value2 = Math.round(floatValue * (this.bqc.length - 1));
         this.value = this.bqc[value2];
      }
   }

   @Override
   public String toString() {
      return this.name + ", value: " + this.value + ", valueDefault: " + this.valueDefault + ", paths: " + OptiFineConfig.arrayToString(this.bqd);
   }
}
