import lombok.Generated;

public class BorderRect implements DrawCommand {
   private final float minX;
   private final float minY;
   private final float maxX;
   private final float maxY;
   private final int borderColor;
   private final int innerColor;

   @Override
   public int writeVertices(VertexWriter vertexWriter, float floatValue, float floatValue2) {
      float floatValue3 = this.minX / floatValue;
      float floatValue4 = this.maxX / floatValue;
      float floatValue5 = this.minY / floatValue2;
      float floatValue6 = this.maxY / floatValue2;
      vertexWriter.position2(floatValue3, floatValue5).pushColor(this.borderColor);
      vertexWriter.position2(floatValue3, floatValue6).pushColor(this.borderColor);
      vertexWriter.position2(floatValue3 + 1.5F / floatValue, floatValue6).pushColor(this.borderColor);
      vertexWriter.position2(floatValue3 + 1.5F / floatValue, floatValue5).pushColor(this.borderColor);
      vertexWriter.position2(floatValue4 - 1.5F / floatValue, floatValue5).pushColor(this.borderColor);
      vertexWriter.position2(floatValue4 - 1.5F / floatValue, floatValue6).pushColor(this.borderColor);
      vertexWriter.position2(floatValue4, floatValue6).pushColor(this.borderColor);
      vertexWriter.position2(floatValue4, floatValue5).pushColor(this.borderColor);
      vertexWriter.position2(floatValue3 + 1.5F / floatValue, floatValue5).pushColor(this.borderColor);
      vertexWriter.position2(floatValue3 + 1.5F / floatValue, floatValue5 + 1.5F / floatValue2).pushColor(this.borderColor);
      vertexWriter.position2(floatValue4 - 1.5F / floatValue, floatValue5 + 1.5F / floatValue2).pushColor(this.borderColor);
      vertexWriter.position2(floatValue4 - 1.5F / floatValue, floatValue5).pushColor(this.borderColor);
      vertexWriter.position2(floatValue3 + 1.5F / floatValue, floatValue6 - 1.5F / floatValue2).pushColor(this.borderColor);
      vertexWriter.position2(floatValue3 + 1.5F / floatValue, floatValue6).pushColor(this.borderColor);
      vertexWriter.position2(floatValue4 - 1.5F / floatValue, floatValue6).pushColor(this.borderColor);
      vertexWriter.position2(floatValue4 - 1.5F / floatValue, floatValue6 - 1.5F / floatValue2).pushColor(this.borderColor);
      vertexWriter.position2(floatValue3 + 0.5F / floatValue, floatValue5 + 0.5F / floatValue2).pushColor(this.innerColor);
      vertexWriter.position2(floatValue3 + 0.5F / floatValue, floatValue6 - 0.5F / floatValue2).pushColor(this.innerColor);
      vertexWriter.position2(floatValue3 + 1.0F / floatValue, floatValue6 - 0.5F / floatValue2).pushColor(this.innerColor);
      vertexWriter.position2(floatValue3 + 1.0F / floatValue, floatValue5 + 0.5F / floatValue2).pushColor(this.innerColor);
      vertexWriter.position2(floatValue4 - 1.0F / floatValue, floatValue5 + 0.5F / floatValue2).pushColor(this.innerColor);
      vertexWriter.position2(floatValue4 - 1.0F / floatValue, floatValue6 - 0.5F / floatValue2).pushColor(this.innerColor);
      vertexWriter.position2(floatValue4 - 0.5F / floatValue, floatValue6 - 0.5F / floatValue2).pushColor(this.innerColor);
      vertexWriter.position2(floatValue4 - 0.5F / floatValue, floatValue5 + 0.5F / floatValue2).pushColor(this.innerColor);
      vertexWriter.position2(floatValue3 + 0.5F / floatValue, floatValue5 + 0.5F / floatValue2).pushColor(this.innerColor);
      vertexWriter.position2(floatValue3 + 0.5F / floatValue, floatValue5 + 1.0F / floatValue2).pushColor(this.innerColor);
      vertexWriter.position2(floatValue4 - 0.5F / floatValue, floatValue5 + 1.0F / floatValue2).pushColor(this.innerColor);
      vertexWriter.position2(floatValue4 - 0.5F / floatValue, floatValue5 + 0.5F / floatValue2).pushColor(this.innerColor);
      vertexWriter.position2(floatValue3 + 0.5F / floatValue, floatValue6 - 1.0F / floatValue2).pushColor(this.innerColor);
      vertexWriter.position2(floatValue3 + 0.5F / floatValue, floatValue6 - 0.5F / floatValue2).pushColor(this.innerColor);
      vertexWriter.position2(floatValue4 - 0.5F / floatValue, floatValue6 - 0.5F / floatValue2).pushColor(this.innerColor);
      vertexWriter.position2(floatValue4 - 0.5F / floatValue, floatValue6 - 1.0F / floatValue2).pushColor(this.innerColor);
      return 32;
   }

   @Override
   public int bufferSize() {
      return 768;
   }

   @Generated
   private BorderRect(float floatValue, float floatValue2, float floatValue3, float floatValue4, int value, int value2) {
      this.minX = floatValue;
      this.minY = floatValue2;
      this.maxX = floatValue3;
      this.maxY = floatValue4;
      this.borderColor = value;
      this.innerColor = value2;
   }

   @Generated
   public static BorderRect create(float floatValue, float floatValue2, float floatValue3, float floatValue4, int value, int value2) {
      return new BorderRect(floatValue, floatValue2, floatValue3, floatValue4, value, value2);
   }
}
