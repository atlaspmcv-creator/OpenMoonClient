import lombok.Generated;

public class RoundedOutline implements DrawCommand {
   private final float EV;
   private final float EW;
   private final float EX;
   private final float EY;
   private final float EZ;
   private final float thickness;
   private final int color;

   @Override
   public int writeVertices(VertexWriter vertexWriter, float floatValue, float floatValue2) {
      float floatValue3 = this.EV / floatValue;
      float floatValue4 = (this.EV + this.EX) / floatValue;
      float floatValue5 = this.EW / floatValue2;
      float floatValue6 = (this.EW + this.EY) / floatValue2;
      vertexWriter.position2(floatValue4, floatValue5).vec2(this.EX, this.EY).vec2(floatValue, floatValue2).position2(this.EV, this.EW).pushFloat(this.EZ).pushFloat(this.thickness).pushColor(this.color);
      vertexWriter.position2(floatValue3, floatValue5).vec2(this.EX, this.EY).vec2(floatValue, floatValue2).position2(this.EV, this.EW).pushFloat(this.EZ).pushFloat(this.thickness).pushColor(this.color);
      vertexWriter.position2(floatValue3, floatValue6).vec2(this.EX, this.EY).vec2(floatValue, floatValue2).position2(this.EV, this.EW).pushFloat(this.EZ).pushFloat(this.thickness).pushColor(this.color);
      vertexWriter.position2(floatValue4, floatValue6).vec2(this.EX, this.EY).vec2(floatValue, floatValue2).position2(this.EV, this.EW).pushFloat(this.EZ).pushFloat(this.thickness).pushColor(this.color);
      return 4;
   }

   @Override
   public int bufferSize() {
      return 224;
   }

   @Generated
   private RoundedOutline(float floatValue, float floatValue2, float floatValue3, float floatValue4, float floatValue5, float floatValue6, int value) {
      this.EV = floatValue;
      this.EW = floatValue2;
      this.EX = floatValue3;
      this.EY = floatValue4;
      this.EZ = floatValue5;
      this.thickness = floatValue6;
      this.color = value;
   }

   @Generated
   public static RoundedOutline create(float floatValue, float floatValue2, float floatValue3, float floatValue4, float floatValue5, float floatValue6, int value) {
      return new RoundedOutline(floatValue, floatValue2, floatValue3, floatValue4, floatValue5, floatValue6, value);
   }
}
