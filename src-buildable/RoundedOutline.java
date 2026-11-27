import lombok.Generated;

public class RoundedOutline implements DrawCommand {
   private final float EV;
   private final float EW;
   private final float EX;
   private final float EY;
   private final float EZ;
   private final float Fa;
   private final int Fb;

   @Override
   public int writeVertices(VertexWriter vertexWriter, float floatValue, float floatValue2) {
      float floatValue3 = this.EV / floatValue;
      float floatValue4 = (this.EV + this.EX) / floatValue;
      float floatValue5 = this.EW / floatValue2;
      float floatValue6 = (this.EW + this.EY) / floatValue2;
      vertexWriter.h(floatValue4, floatValue5).i(this.EX, this.EY).i(floatValue, floatValue2).h(this.EV, this.EW).al(this.EZ).al(this.Fa).aa(this.Fb);
      vertexWriter.h(floatValue3, floatValue5).i(this.EX, this.EY).i(floatValue, floatValue2).h(this.EV, this.EW).al(this.EZ).al(this.Fa).aa(this.Fb);
      vertexWriter.h(floatValue3, floatValue6).i(this.EX, this.EY).i(floatValue, floatValue2).h(this.EV, this.EW).al(this.EZ).al(this.Fa).aa(this.Fb);
      vertexWriter.h(floatValue4, floatValue6).i(this.EX, this.EY).i(floatValue, floatValue2).h(this.EV, this.EW).al(this.EZ).al(this.Fa).aa(this.Fb);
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
      this.Fa = floatValue6;
      this.Fb = value;
   }

   @Generated
   public static RoundedOutline a(float floatValue, float floatValue2, float floatValue3, float floatValue4, float floatValue5, float floatValue6, int value) {
      return new RoundedOutline(floatValue, floatValue2, floatValue3, floatValue4, floatValue5, floatValue6, value);
   }
}
