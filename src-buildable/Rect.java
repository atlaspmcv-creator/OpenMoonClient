import lombok.Generated;

public class Rect implements DrawCommand {
   private final float left;
   private final float top;
   private final float rectWidth;
   private final float rectHeight;
   private final int fillColor;

   @Override
   public int writeVertices(VertexWriter vertexWriter, float floatValue, float floatValue2) {
      float floatValue3 = this.left / floatValue;
      float floatValue4 = (this.left + this.rectWidth) / floatValue;
      float floatValue5 = this.top / floatValue2;
      float floatValue6 = (this.top + this.rectHeight) / floatValue2;
      vertexWriter.position2(floatValue4, floatValue5).pushColor(this.fillColor);
      vertexWriter.position2(floatValue3, floatValue5).pushColor(this.fillColor);
      vertexWriter.position2(floatValue3, floatValue6).pushColor(this.fillColor);
      vertexWriter.position2(floatValue4, floatValue6).pushColor(this.fillColor);
      return 4;
   }

   @Override
   public int bufferSize() {
      return 96;
   }

   @Generated
   public float x() {
      return this.left;
   }

   @Generated
   public float y() {
      return this.top;
   }

   @Generated
   public float width() {
      return this.rectWidth;
   }

   @Generated
   public float height() {
      return this.rectHeight;
   }

   @Generated
   public int color() {
      return this.fillColor;
   }

   @Generated
   private Rect(float floatValue, float floatValue2, float floatValue3, float floatValue4, int value) {
      this.left = floatValue;
      this.top = floatValue2;
      this.rectWidth = floatValue3;
      this.rectHeight = floatValue4;
      this.fillColor = value;
   }

   @Generated
   public static Rect create(float floatValue, float floatValue2, float floatValue3, float floatValue4, int value) {
      return new Rect(floatValue, floatValue2, floatValue3, floatValue4, value);
   }
}
