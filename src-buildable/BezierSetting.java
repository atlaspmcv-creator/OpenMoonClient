import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import java.util.function.Supplier;
import lombok.Generated;

public class BezierSetting extends Setting<Float> {
   private float curveStart;
   private float curveEnd;
   private float begin;
   private float end;
   private float[][] points;
   private float[] lookupTable;

   protected BezierSetting(String text) {
      super(text, SettingType.BEZIER);
   }

   @Override
   public JsonObject toJson() {
      JsonObject jsonObject = new JsonObject();
      jsonObject.addProperty("name", this.getId());
      jsonObject.addProperty("begin", this.begin);
      jsonObject.addProperty("end", this.end);
      JsonArray jsonArray = new JsonArray();

      for (float[] floatValueArray : this.points) {
         JsonObject jsonObject2 = new JsonObject();
         jsonObject2.addProperty("ClientboundLocationPacket", floatValueArray[0]);
         jsonObject2.addProperty("ClientboundPitEventsPacket", floatValueArray[1]);
         jsonArray.add(jsonObject2);
      }

      jsonObject.add("points", jsonArray);
      return jsonObject;
   }

   @Override
   public void fromJson(JsonObject jsonObject) {
      if (jsonObject.has("begin") && jsonObject.has("end") && jsonObject.has("points")) {
         this.setBegin(jsonObject.get("begin").getAsFloat());
         this.setEnd(jsonObject.get("end").getAsFloat());
         JsonArray jsonArray = jsonObject.get("points").getAsJsonArray();
         float[][] floatValueArray = new float[2][2];

         for (int value = 0; value < jsonArray.size(); value++) {
            JsonObject jsonObject2 = jsonArray.get(value).getAsJsonObject();
            floatValueArray[value] = new float[]{jsonObject2.get("ClientboundLocationPacket").getAsFloat(), jsonObject2.get("ClientboundPitEventsPacket").getAsFloat()};
         }

         this.setPoints(floatValueArray);
      }
   }

   public void setCurveStart(float floatValue) {
      this.curveStart = floatValue;
      this.rebuildTable();
   }

   public void setCurveEnd(float floatValue) {
      this.curveEnd = floatValue;
      this.rebuildTable();
   }

   public void setBegin(float floatValue) {
      this.begin = floatValue;
      this.rebuildTable();
   }

   public void setEnd(float floatValue) {
      this.end = floatValue;
      this.rebuildTable();
   }

   public void setPoints(float[]... floatValueArray) {
      this.points = floatValueArray;
      this.rebuildTable();
   }

   private void rebuildTable() {
      if (this.points != null) {
         float[][] floatValueArray = new float[200000][2];

         for (int value = 0; value < floatValueArray.length; value++) {
            floatValueArray[value] = this.evaluate((float)value / floatValueArray.length);
         }

         int[] valueArray = new int[101];
         float[] floatValueArray2 = new float[101];

         for (float[] floatValueArray3 : floatValueArray) {
            if (!(floatValueArray3[0] > 1.0) && !(floatValueArray3[0] < 0.0)) {
               float floatValue = floatValueArray3[1];
               int value2 = (int)(floatValueArray3[0] * 100.0F);
               valueArray[value2]++;
               floatValueArray2[value2] += (floatValue - floatValueArray2[value2]) / valueArray[value2];
            }
         }

         this.lookupTable = floatValueArray2;
      }
   }

   public float[] evaluate(float floatValue) {
      float floatValue2 = 1.0F - floatValue;
      float floatValue3 = floatValue * floatValue;
      float floatValue4 = floatValue2 * floatValue2;
      float floatValue5 = floatValue4 * floatValue2;
      float floatValue6 = floatValue3 * floatValue;
      double doubleValue = 3.0F * floatValue4 * floatValue * this.points[0][0] + 3.0F * floatValue2 * floatValue3 * this.points[1][0] + floatValue6;
      double doubleValue2 = floatValue5 * this.begin + 3.0F * floatValue4 * floatValue * this.points[0][1] + 3.0F * floatValue2 * floatValue3 * this.points[1][1] + floatValue6 * this.end;
      return new float[]{(float)doubleValue, (float)doubleValue2};
   }

   public static BezierSetting.a builder(String text) {
      return new BezierSetting.a(text);
   }

   @Generated
   public float getCurveStart() {
      return this.curveStart;
   }

   @Generated
   public float getCurveEnd() {
      return this.curveEnd;
   }

   @Generated
   public float getBegin() {
      return this.begin;
   }

   @Generated
   public float getEnd() {
      return this.end;
   }

   @Generated
   public float[][] getPoints() {
      return this.points;
   }

   @Generated
   public float[] getLookupTable() {
      return this.lookupTable;
   }

   public static class a {
      private final BezierSetting OX;

      public a(String text) {
         this.OX = new BezierSetting(text);
      }

      public BezierSetting.a range(String text, float floatValue, float floatValue2) {
         this.OX.displayName(text);
         this.OX.setBegin(floatValue);
         this.OX.setEnd(floatValue2);
         return this;
      }

      public BezierSetting.a points(float[]... floatValueArray) {
         this.OX.setPoints(floatValueArray);
         return this;
      }

      public BezierSetting.a onChange(SettingChangeListener<Float> settingChangeListener) {
         this.OX.onChange(settingChangeListener);
         return this;
      }

      public BezierSetting.a visibility(Supplier<Boolean> supplier) {
         this.OX.visibility(supplier);
         return this;
      }

      public BezierSetting.a tooltip(String text) {
         this.OX.tooltip(text);
         return this;
      }

      public BezierSetting build() {
         return this.OX;
      }
   }
}
