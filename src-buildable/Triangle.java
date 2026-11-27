import lombok.Generated;

public class Triangle implements DrawCommand {
   private final float point1X;
   private final float point1Y;
   private final float point2X;
   private final float point2Y;
   private final float point3X;
   private final float point3Y;
   private final int color;

   @Override
   public int writeVertices(VertexWriter vertexWriter, float floatValue, float floatValue2) {
      vertexWriter.position2(this.point1X / floatValue, this.point1Y / floatValue2).pushColor(this.color);
      vertexWriter.position2(this.point2X / floatValue, this.point2Y / floatValue2).pushColor(this.color);
      vertexWriter.position2(this.point3X / floatValue, this.point3Y / floatValue2).pushColor(this.color);
      return 3;
   }

   @Override
   public int bufferSize() {
      return 72;
   }

   @Generated
   private Triangle(float floatValue, float floatValue2, float floatValue3, float floatValue4, float floatValue5, float floatValue6, int value) {
      this.point1X = floatValue;
      this.point1Y = floatValue2;
      this.point2X = floatValue3;
      this.point2Y = floatValue4;
      this.point3X = floatValue5;
      this.point3Y = floatValue6;
      this.color = value;
   }

   @Generated
   public static Triangle create(float floatValue, float floatValue2, float floatValue3, float floatValue4, float floatValue5, float floatValue6, int value) {
      return new Triangle(floatValue, floatValue2, floatValue3, floatValue4, floatValue5, floatValue6, value);
   }
}
