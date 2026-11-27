import lombok.Generated;

public class GlyphQuad implements DrawCommand {
   private final float EC;
   private final float ED;
   private final float EE;
   private final float EF;
   private final float EG;
   private final float EH;
   private final float EI;
   private final float EJ;
   private final float EK;
   private final float EL;
   private final float EM;
   private final int EN;

   @Override
   public int writeVertices(VertexWriter vertexWriter, float floatValue, float floatValue2) {
      float floatValue3 = this.EC / floatValue;
      float floatValue4 = this.EE / floatValue;
      float floatValue5 = this.ED / floatValue2;
      float floatValue6 = this.EF / floatValue2;
      float floatValue7 = this.EM / floatValue;
      vertexWriter.position2(floatValue4 + floatValue7, floatValue5).vec2(this.EI, this.EH).pushFloat(this.EK).pushFloat(this.EL).pushColor(this.EN);
      vertexWriter.position2(floatValue3 + floatValue7, floatValue5).vec2(this.EG, this.EH).pushFloat(this.EK).pushFloat(this.EL).pushColor(this.EN);
      vertexWriter.position2(floatValue3 - floatValue7, floatValue6).vec2(this.EG, this.EJ).pushFloat(this.EK).pushFloat(this.EL).pushColor(this.EN);
      vertexWriter.position2(floatValue4 - floatValue7, floatValue6).vec2(this.EI, this.EJ).pushFloat(this.EK).pushFloat(this.EL).pushColor(this.EN);
      return 4;
   }

   @Override
   public int bufferSize() {
      return 160;
   }

   @Generated
   private GlyphQuad(
      float floatValue, float floatValue2, float floatValue3, float floatValue4, float floatValue5, float floatValue6, float floatValue7, float floatValue8, float floatValue9, float floatValue10, float floatValue11, int value
   ) {
      this.EC = floatValue;
      this.ED = floatValue2;
      this.EE = floatValue3;
      this.EF = floatValue4;
      this.EG = floatValue5;
      this.EH = floatValue6;
      this.EI = floatValue7;
      this.EJ = floatValue8;
      this.EK = floatValue9;
      this.EL = floatValue10;
      this.EM = floatValue11;
      this.EN = value;
   }

   @Generated
   public static GlyphQuad create(
      float floatValue, float floatValue2, float floatValue3, float floatValue4, float floatValue5, float floatValue6, float floatValue7, float floatValue8, float floatValue9, float floatValue10, float floatValue11, int value
   ) {
      return new GlyphQuad(floatValue, floatValue2, floatValue3, floatValue4, floatValue5, floatValue6, floatValue7, floatValue8, floatValue9, floatValue10, floatValue11, value);
   }
}
