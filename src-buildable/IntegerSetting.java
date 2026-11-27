import com.google.gson.JsonObject;
import java.util.function.Supplier;
import net.minecraft.util.MathHelper;

public class IntegerSetting extends Setting<Integer> {
   private float floatValue;
   private int min;
   private int max;
   private int step;

   private IntegerSetting(String text) {
      super(text, SettingType.INTEGER);
   }

   public static IntegerSetting.a builder(String text) {
      return new IntegerSetting.a(text);
   }

   public float getFloatValue() {
      return this.floatValue;
   }

   public void setFloatValue(float floatValue) {
      this.floatValue = floatValue;
   }

   public int getMin() {
      return this.min;
   }

   public void setMin(int value) {
      this.min = value;
   }

   public int getMax() {
      return this.max;
   }

   public void setMax(int value) {
      this.max = value;
   }

   public int getStep() {
      return this.step;
   }

   public void setStep(int value) {
      this.step = value;
   }

   public void setValue(Integer integerValue) {
      integerValue = MathHelper.H(integerValue, this.min, this.max);
      int value = (int)MathUtil.round(MathHelper.P(this.step * Math.ceil(integerValue.floatValue() / this.step), this.min, this.max), 2);
      this.setFloatValue(integerValue.intValue());
      super.setValue(value);
   }

   public void setValueFromFloat(float floatValue) {
      floatValue = MathHelper.clamp_float(floatValue, this.min, this.max);
      int value = (int)MathUtil.round(MathHelper.P(this.step * Math.ceil(floatValue / this.step), this.min, this.max), 2);
      this.setFloatValue(floatValue);
      super.setValue(value);
   }

   @Override
   public JsonObject toJson() {
      JsonObject jsonObject = new JsonObject();
      jsonObject.addProperty("name", this.getId());
      jsonObject.addProperty("value", this.getValue());
      return jsonObject;
   }

   @Override
   public void fromJson(JsonObject jsonObject) {
      if (jsonObject.has("value")) {
         this.setValueFromFloat(jsonObject.get("value").getAsInt());
         this.setFloatValue(jsonObject.get("value").getAsInt());
      }
   }

   public static class a {
      private final IntegerSetting setting;

      public a(String text) {
         this.setting = new IntegerSetting(text);
      }

      public IntegerSetting.a range(String text, int value, int value2, int value3, int value4) {
         this.setting.displayName(text);
         this.setting.setMin(value2);
         this.setting.setMax(value3);
         this.setting.setStep(value4);
         this.setting.setValueFromFloat(value);
         this.setting.setFloatValue(value);
         return this;
      }

      public IntegerSetting.a onChange(SettingChangeListener<Integer> settingChangeListener) {
         this.setting.onChange(settingChangeListener);
         return this;
      }

      public IntegerSetting.a visibility(Supplier<Boolean> supplier) {
         this.setting.visibility(supplier);
         return this;
      }

      public IntegerSetting.a tooltip(String text) {
         this.setting.tooltip(text);
         return this;
      }

      public IntegerSetting build() {
         return this.setting;
      }
   }
}
