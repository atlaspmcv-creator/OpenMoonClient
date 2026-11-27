import com.google.gson.JsonObject;
import java.util.function.Supplier;
import net.minecraft.util.MathHelper;

public class FloatSetting extends Setting<Float> {
   private float rawValue;
   private float min;
   private float max;
   private float step;
   private float minBound;

   public FloatSetting(String text) {
      super(text, SettingType.FLOAT);
   }

   public static FloatSetting.a builder(String text) {
      return new FloatSetting.a(text);
   }

   public float getRawValue() {
      return this.rawValue;
   }

   public void setRawValue(float floatValue) {
      this.rawValue = floatValue;
   }

   public float getMin() {
      return this.min;
   }

   public void setMin(float floatValue) {
      this.min = floatValue;
   }

   public float getMax() {
      return this.max;
   }

   public void setMax(float floatValue) {
      this.max = floatValue;
   }

   public float getStep() {
      return this.step;
   }

   public void setStep(float floatValue) {
      this.step = floatValue;
   }

   public float getMinBound() {
      return this.minBound;
   }

   public void setMinBound(float floatValue) {
      this.minBound = floatValue;
   }

   public void setValue(Float floatValue) {
      floatValue = MathHelper.clamp_float(floatValue, this.min, this.max);
      double doubleValue = MathUtil.round(MathHelper.P(this.step * Math.ceil(floatValue / this.step), this.min, this.max), 3);
      this.setRawValue(floatValue);
      super.setValue((float)doubleValue);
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
         this.setRawValue(jsonObject.get("value").getAsFloat());
         this.setValue(jsonObject.get("value").getAsFloat());
      }
   }

   public static class a {
      private final FloatSetting setting;

      public a(String text) {
         this.setting = new FloatSetting(text);
      }

      public FloatSetting.a range(String text, float floatValue, float floatValue2, float floatValue3, float floatValue4) {
         this.setting.displayName(text);
         this.setting.setMin(floatValue2);
         this.setting.setMinBound(floatValue2);
         this.setting.setMax(floatValue3);
         this.setting.setStep(floatValue4);
         this.setting.setValue(floatValue);
         this.setting.setRawValue(floatValue);
         return this;
      }

      public FloatSetting.a onChange(SettingChangeListener<Float> settingChangeListener) {
         this.setting.onChange(settingChangeListener);
         return this;
      }

      public FloatSetting.a visibility(Supplier<Boolean> supplier) {
         this.setting.visibility(supplier);
         return this;
      }

      public FloatSetting.a tooltip(String text) {
         this.setting.tooltip(text);
         return this;
      }

      public FloatSetting build() {
         return this.setting;
      }
   }
}
