import lombok.Generated;

public class RoundedTextureRect implements DrawCommand {
   private final float minX;
   private final float minY;
   private final float maxX;
   private final float maxY;
   private final float texU1;
   private final float texV1;
   private final float texU2;
   private final float texV2;
   private final float radius;
   private final int color;

   @Override
   public int writeVertices(VertexWriter vertexWriter, float floatValue, float floatValue2) {
      float floatValue3 = this.minX / floatValue;
      float floatValue4 = this.maxX / floatValue;
      float floatValue5 = this.minY / floatValue2;
      float floatValue6 = this.maxY / floatValue2;
      float floatValue7 = this.maxX - this.minX;
      float floatValue8 = this.maxY - this.minY;
      vertexWriter.position2(floatValue4, floatValue5).vec2(this.texU2, this.texV1).vec2(floatValue7, floatValue8).vec2(floatValue, floatValue2).position2(this.minX, this.minY).pushFloat(this.radius).pushColor(this.color);
      vertexWriter.position2(floatValue3, floatValue5).vec2(this.texU1, this.texV1).vec2(floatValue7, floatValue8).vec2(floatValue, floatValue2).position2(this.minX, this.minY).pushFloat(this.radius).pushColor(this.color);
      vertexWriter.position2(floatValue3, floatValue6).vec2(this.texU1, this.texV2).vec2(floatValue7, floatValue8).vec2(floatValue, floatValue2).position2(this.minX, this.minY).pushFloat(this.radius).pushColor(this.color);
      vertexWriter.position2(floatValue4, floatValue6).vec2(this.texU2, this.texV2).vec2(floatValue7, floatValue8).vec2(floatValue, floatValue2).position2(this.minX, this.minY).pushFloat(this.radius).pushColor(this.color);
      return 4;
   }

   @Override
   public int bufferSize() {
      return 240;
   }

   @Generated
   private RoundedTextureRect(float floatValue, float floatValue2, float floatValue3, float floatValue4, float floatValue5, float floatValue6, float floatValue7, float floatValue8, float floatValue9, int value) {
      this.minX = floatValue;
      this.minY = floatValue2;
      this.maxX = floatValue3;
      this.maxY = floatValue4;
      this.texU1 = floatValue5;
      this.texV1 = floatValue6;
      this.texU2 = floatValue7;
      this.texV2 = floatValue8;
      this.radius = floatValue9;
      this.color = value;
   }

   @Generated
   public static RoundedTextureRect create(float floatValue, float floatValue2, float floatValue3, float floatValue4, float floatValue5, float floatValue6, float floatValue7, float floatValue8, float floatValue9, int value) {
      return new RoundedTextureRect(floatValue, floatValue2, floatValue3, floatValue4, floatValue5, floatValue6, floatValue7, floatValue8, floatValue9, value);
   }
}
