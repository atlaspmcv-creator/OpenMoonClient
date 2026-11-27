import com.google.gson.JsonObject;
import java.util.function.Supplier;
import net.minecraft.util.MathHelper;

public class FloatSetting extends Setting<Float> {
   private float Pd;
   private float min;
   private float max;
   private float step;
   private float Pf;

   public FloatSetting(String text) {
      super(text, SettingType.FLOAT);
   }

   public static FloatSetting.a builder(String text) {
      return new FloatSetting.a(text);
   }

   public float yP() {
      return this.Pd;
   }

   public void bs(float floatValue) {
      this.Pd = floatValue;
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

   public float yR() {
      return this.Pf;
   }

   public void bu(float floatValue) {
      this.Pf = floatValue;
   }

   public void setValue(Float floatValue) {
      floatValue = MathHelper.clamp_float(floatValue, this.min, this.max);
      double doubleValue = MathUtil.round(MathHelper.P(this.step * Math.ceil(floatValue / this.step), this.min, this.max), 3);
      this.bs(floatValue);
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
         this.bs(jsonObject.get("value").getAsFloat());
         this.setValue(jsonObject.get("value").getAsFloat());
      }
   }

   public static class a {
      private final FloatSetting Pg;

      public a(String text) {
         this.Pg = new FloatSetting(text);
      }

      public FloatSetting.a range(String text, float floatValue, float floatValue2, float floatValue3, float floatValue4) {
         this.Pg.displayName(text);
         this.Pg.setMin(floatValue2);
         this.Pg.bu(floatValue2);
         this.Pg.setMax(floatValue3);
         this.Pg.setStep(floatValue4);
         this.Pg.setValue(floatValue);
         this.Pg.bs(floatValue);
         return this;
      }

      public FloatSetting.a onChange(SettingChangeListener<Float> settingChangeListener) {
         this.Pg.onChange(settingChangeListener);
         return this;
      }

      public FloatSetting.a visibility(Supplier<Boolean> supplier) {
         this.Pg.visibility(supplier);
         return this;
      }

      public FloatSetting.a tooltip(String text) {
         this.Pg.tooltip(text);
         return this;
      }

      public FloatSetting build() {
         return this.Pg;
      }
   }
}
