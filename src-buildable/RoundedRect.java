import lombok.Generated;

public class RoundedRect implements DrawCommand {
   private final float left;
   private final float top;
   private final float width;
   private final float height;
   private final float radius;
   private final int color;
   private boolean cornerTopLeft = true;
   private boolean cornerTopRight = true;
   private boolean cornerBottomLeft = true;
   private boolean cornerBottomRight = true;
   private boolean antialias = true;

   @Override
   public int writeVertices(VertexWriter vertexWriter, float floatValue, float floatValue2) {
      float floatValue3 = this.left + (this.antialias ? 0.0F : 0.5F);
      float floatValue4 = this.top + (this.antialias ? 0.0F : 0.5F);
      float floatValue5 = this.height - (this.antialias ? 0.0F : 1.0F);
      float floatValue6 = this.width - (this.antialias ? 0.0F : 1.0F);
      float floatValue7 = floatValue3 / floatValue;
      float floatValue8 = (floatValue3 + floatValue6) / floatValue;
      float floatValue9 = floatValue4 / floatValue2;
      float floatValue10 = (floatValue4 + floatValue5) / floatValue2;
      byte byteValue = 0;
      if (!this.cornerTopLeft) {
         byteValue |= 1;
      }

      if (!this.cornerTopRight) {
         byteValue |= 2;
      }

      if (!this.cornerBottomLeft) {
         byteValue |= 4;
      }

      if (!this.cornerBottomRight) {
         byteValue |= 8;
      }

      vertexWriter.position2(floatValue8, floatValue9).vec2(floatValue6, floatValue5).vec2(floatValue, floatValue2).position2(floatValue3, floatValue4).pushFloat(this.radius).pushFloat(byteValue).pushFloat(this.antialias ? 1.0F : 0.0F).pushColor(this.color);
      vertexWriter.position2(floatValue7, floatValue9).vec2(floatValue6, floatValue5).vec2(floatValue, floatValue2).position2(floatValue3, floatValue4).pushFloat(this.radius).pushFloat(byteValue).pushFloat(this.antialias ? 1.0F : 0.0F).pushColor(this.color);
      vertexWriter.position2(floatValue7, floatValue10).vec2(floatValue6, floatValue5).vec2(floatValue, floatValue2).position2(floatValue3, floatValue4).pushFloat(this.radius).pushFloat(byteValue).pushFloat(this.antialias ? 1.0F : 0.0F).pushColor(this.color);
      vertexWriter.position2(floatValue8, floatValue10).vec2(floatValue6, floatValue5).vec2(floatValue, floatValue2).position2(floatValue3, floatValue4).pushFloat(this.radius).pushFloat(byteValue).pushFloat(this.antialias ? 1.0F : 0.0F).pushColor(this.color);
      return 4;
   }

   @Override
   public int bufferSize() {
      return 240;
   }

   @Generated
   private RoundedRect(float floatValue, float floatValue2, float floatValue3, float floatValue4, float floatValue5, int value) {
      this.left = floatValue;
      this.top = floatValue2;
      this.width = floatValue3;
      this.height = floatValue4;
      this.radius = floatValue5;
      this.color = value;
   }

   @Generated
   public static RoundedRect of(float floatValue, float floatValue2, float floatValue3, float floatValue4, float floatValue5, int value) {
      return new RoundedRect(floatValue, floatValue2, floatValue3, floatValue4, floatValue5, value);
   }

   @Generated
   public RoundedRect U(boolean flag) {
      this.cornerTopLeft = flag;
      return this;
   }

   @Generated
   public RoundedRect V(boolean flag) {
      this.cornerTopRight = flag;
      return this;
   }

   @Generated
   public RoundedRect W(boolean flag) {
      this.cornerBottomLeft = flag;
      return this;
   }

   @Generated
   public RoundedRect X(boolean flag) {
      this.cornerBottomRight = flag;
      return this;
   }

   @Generated
   public RoundedRect Y(boolean flag) {
      this.antialias = flag;
      return this;
   }
}
