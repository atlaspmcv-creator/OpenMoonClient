import lombok.Generated;

public class GradientRect implements DrawCommand {
   private final float EO;
   private final float EP;
   private final float EQ;
   private final float ER;
   private final int ES;
   private final int ET;
   private final boolean EU;

   @Override
   public int writeVertices(VertexWriter vertexWriter, float floatValue, float floatValue2) {
      float floatValue3 = this.EO / floatValue;
      float floatValue4 = (this.EO + this.EQ) / floatValue;
      float floatValue5 = this.EP / floatValue2;
      float floatValue6 = (this.EP + this.ER) / floatValue2;
      float floatValue7 = this.EU ? 1.0F : 0.0F;
      vertexWriter.position2(floatValue4, floatValue5).vec2(this.EQ, this.ER).position2(this.EO, this.EP).vec2(floatValue, floatValue2).pushFloat(floatValue7).pushColor(this.ES).pushColor(this.ET);
      vertexWriter.position2(floatValue3, floatValue5).vec2(this.EQ, this.ER).position2(this.EO, this.EP).vec2(floatValue, floatValue2).pushFloat(floatValue7).pushColor(this.ES).pushColor(this.ET);
      vertexWriter.position2(floatValue3, floatValue6).vec2(this.EQ, this.ER).position2(this.EO, this.EP).vec2(floatValue, floatValue2).pushFloat(floatValue7).pushColor(this.ES).pushColor(this.ET);
      vertexWriter.position2(floatValue4, floatValue6).vec2(this.EQ, this.ER).position2(this.EO, this.EP).vec2(floatValue, floatValue2).pushFloat(floatValue7).pushColor(this.ES).pushColor(this.ET);
      return 4;
   }

   @Override
   public int bufferSize() {
      return 272;
   }

   @Generated
   private GradientRect(float floatValue, float floatValue2, float floatValue3, float floatValue4, int value, int value2, boolean flag) {
      this.EO = floatValue;
      this.EP = floatValue2;
      this.EQ = floatValue3;
      this.ER = floatValue4;
      this.ES = value;
      this.ET = value2;
      this.EU = flag;
   }

   @Generated
   public static GradientRect of(float floatValue, float floatValue2, float floatValue3, float floatValue4, int value, int value2, boolean flag) {
      return new GradientRect(floatValue, floatValue2, floatValue3, floatValue4, value, value2, flag);
   }
}
