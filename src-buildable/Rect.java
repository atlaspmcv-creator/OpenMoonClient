import lombok.Generated;

public class Rect implements DrawCommand {
   private final float Fc;
   private final float Fd;
   private final float Fe;
   private final float Ff;
   private final int Fg;

   @Override
   public int writeVertices(VertexWriter vertexWriter, float floatValue, float floatValue2) {
      float floatValue3 = this.Fc / floatValue;
      float floatValue4 = (this.Fc + this.Fe) / floatValue;
      float floatValue5 = this.Fd / floatValue2;
      float floatValue6 = (this.Fd + this.Ff) / floatValue2;
      vertexWriter.h(floatValue4, floatValue5).aa(this.Fg);
      vertexWriter.h(floatValue3, floatValue5).aa(this.Fg);
      vertexWriter.h(floatValue3, floatValue6).aa(this.Fg);
      vertexWriter.h(floatValue4, floatValue6).aa(this.Fg);
      return 4;
   }

   @Override
   public int bufferSize() {
      return 96;
   }

   @Generated
   public float x() {
      return this.Fc;
   }

   @Generated
   public float y() {
      return this.Fd;
   }

   @Generated
   public float qN() {
      return this.Fe;
   }

   @Generated
   public float qO() {
      return this.Ff;
   }

   @Generated
   public int color() {
      return this.Fg;
   }

   @Generated
   private Rect(float floatValue, float floatValue2, float floatValue3, float floatValue4, int value) {
      this.Fc = floatValue;
      this.Fd = floatValue2;
      this.Fe = floatValue3;
      this.Ff = floatValue4;
      this.Fg = value;
   }

   @Generated
   public static Rect b(float floatValue, float floatValue2, float floatValue3, float floatValue4, int value) {
      return new Rect(floatValue, floatValue2, floatValue3, floatValue4, value);
   }
}
