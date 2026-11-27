import java.util.Properties;
import org.apache.commons.lang3.ArrayUtils;

public class Property {
   private int defaultValue = 0;
   private String propertyName = null;
   private String[] bpa = null;
   private String bpb = null;
   private String[] bpc = null;
   private int value = 0;

   public Property(String text, String[] textArray, String text2, String[] textArray2, int value2) {
      this.propertyName = text;
      this.bpa = textArray;
      this.bpb = text2;
      this.bpc = textArray2;
      this.defaultValue = value2;
      if (textArray.length != textArray2.length) {
         throw new IllegalArgumentException("Property and user values have different lengths: " + textArray.length + " != " + textArray2.length);
      }

      if (value2 >= 0 && value2 < textArray.length) {
         this.value = value2;
      } else {
         throw new IllegalArgumentException("Invalid default value: " + value2);
      }
   }

   public boolean setPropertyValue(String text) {
      if (text == null) {
         this.value = this.defaultValue;
         return false;
      }

      this.value = ArrayUtils.indexOf(this.bpa, text);
      if (this.value >= 0 && this.value < this.bpa.length) {
         return true;
      }

      this.value = this.defaultValue;
      return false;
   }

   public void nextValue(boolean flag) {
      byte byteValue = 0;
      int value2 = this.bpa.length - 1;
      this.value = OptiFineConfig.limit(this.value, byteValue, value2);
      if (flag) {
         this.value++;
         if (this.value > value2) {
            this.value = byteValue;
         }
      } else {
         this.value--;
         if (this.value < byteValue) {
            this.value = value2;
         }
      }
   }

   public void setValue(int value2) {
      this.value = value2;
      if (this.value < 0 || this.value >= this.bpa.length) {
         this.value = this.defaultValue;
      }
   }

   public int getValue() {
      return this.value;
   }

   public String getUserValue() {
      return this.bpc[this.value];
   }

   public String getPropertyValue() {
      return this.bpa[this.value];
   }

   public String getUserName() {
      return this.bpb;
   }

   public String getPropertyName() {
      return this.propertyName;
   }

   public void resetValue() {
      this.value = this.defaultValue;
   }

   public boolean loadFrom(Properties properties) {
      this.resetValue();
      if (properties == null) {
         return false;
      }

      String text = properties.getProperty(this.propertyName);
      return text != null && this.setPropertyValue(text);
   }

   public void saveTo(Properties properties) {
      if (properties != null) {
         properties.setProperty(this.getPropertyName(), this.getPropertyValue());
      }
   }

   @Override
   public String toString() {
      return this.propertyName + "=" + this.getPropertyValue() + " [" + OptiFineConfig.arrayToString(this.bpa) + "], value: " + this.value;
   }
}
