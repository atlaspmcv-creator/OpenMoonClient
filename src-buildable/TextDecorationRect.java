import lombok.Generated;

public class TextDecorationRect implements DrawCommand {
   private final float minX;
   private final float minY;
   private final float maxX;
   private final float maxY;
   private final int color;

   @Override
   public int writeVertices(VertexWriter vertexWriter, float floatValue, float floatValue2) {
      float floatValue3 = this.minX / floatValue;
      float floatValue4 = this.maxX / floatValue;
      float floatValue5 = this.minY / floatValue2;
      float floatValue6 = this.maxY / floatValue2;
      vertexWriter.position2(floatValue4, floatValue5).vec2(-1.0F, -1.0F).pushFloat(1.0F).pushFloat(1.0F).pushColor(this.color);
      vertexWriter.position2(floatValue3, floatValue5).vec2(-1.0F, -1.0F).pushFloat(1.0F).pushFloat(1.0F).pushColor(this.color);
      vertexWriter.position2(floatValue3, floatValue6).vec2(-1.0F, -1.0F).pushFloat(1.0F).pushFloat(1.0F).pushColor(this.color);
      vertexWriter.position2(floatValue4, floatValue6).vec2(-1.0F, -1.0F).pushFloat(1.0F).pushFloat(1.0F).pushColor(this.color);
      return 4;
   }

   @Override
   public int bufferSize() {
      return 160;
   }

   @Generated
   private TextDecorationRect(float floatValue, float floatValue2, float floatValue3, float floatValue4, int value) {
      this.minX = floatValue;
      this.minY = floatValue2;
      this.maxX = floatValue3;
      this.maxY = floatValue4;
      this.color = value;
   }

   @Generated
   public static TextDecorationRect create(float floatValue, float floatValue2, float floatValue3, float floatValue4, int value) {
      return new TextDecorationRect(floatValue, floatValue2, floatValue3, floatValue4, value);
   }
}
