import lombok.Generated;

public class RoundedRect implements DrawCommand {
   private final float Fh;
   private final float Fi;
   private final float Fj;
   private final float Fk;
   private final float Fl;
   private final int Fm;
   private boolean Fn = true;
   private boolean Fo = true;
   private boolean Fp = true;
   private boolean Fq = true;
   private boolean Fr = true;

   @Override
   public int writeVertices(VertexWriter vertexWriter, float floatValue, float floatValue2) {
      float floatValue3 = this.Fh + (this.Fr ? 0.0F : 0.5F);
      float floatValue4 = this.Fi + (this.Fr ? 0.0F : 0.5F);
      float floatValue5 = this.Fk - (this.Fr ? 0.0F : 1.0F);
      float floatValue6 = this.Fj - (this.Fr ? 0.0F : 1.0F);
      float floatValue7 = floatValue3 / floatValue;
      float floatValue8 = (floatValue3 + floatValue6) / floatValue;
      float floatValue9 = floatValue4 / floatValue2;
      float floatValue10 = (floatValue4 + floatValue5) / floatValue2;
      byte byteValue = 0;
      if (!this.Fn) {
         byteValue |= 1;
      }

      if (!this.Fo) {
         byteValue |= 2;
      }

      if (!this.Fp) {
         byteValue |= 4;
      }

      if (!this.Fq) {
         byteValue |= 8;
      }

      vertexWriter.h(floatValue8, floatValue9).i(floatValue6, floatValue5).i(floatValue, floatValue2).h(floatValue3, floatValue4).al(this.Fl).al(byteValue).al(this.Fr ? 1.0F : 0.0F).aa(this.Fm);
      vertexWriter.h(floatValue7, floatValue9).i(floatValue6, floatValue5).i(floatValue, floatValue2).h(floatValue3, floatValue4).al(this.Fl).al(byteValue).al(this.Fr ? 1.0F : 0.0F).aa(this.Fm);
      vertexWriter.h(floatValue7, floatValue10).i(floatValue6, floatValue5).i(floatValue, floatValue2).h(floatValue3, floatValue4).al(this.Fl).al(byteValue).al(this.Fr ? 1.0F : 0.0F).aa(this.Fm);
      vertexWriter.h(floatValue8, floatValue10).i(floatValue6, floatValue5).i(floatValue, floatValue2).h(floatValue3, floatValue4).al(this.Fl).al(byteValue).al(this.Fr ? 1.0F : 0.0F).aa(this.Fm);
      return 4;
   }

   @Override
   public int bufferSize() {
      return 240;
   }

   @Generated
   private RoundedRect(float floatValue, float floatValue2, float floatValue3, float floatValue4, float floatValue5, int value) {
      this.Fh = floatValue;
      this.Fi = floatValue2;
      this.Fj = floatValue3;
      this.Fk = floatValue4;
      this.Fl = floatValue5;
      this.Fm = value;
   }

   @Generated
   public static RoundedRect a(float floatValue, float floatValue2, float floatValue3, float floatValue4, float floatValue5, int value) {
      return new RoundedRect(floatValue, floatValue2, floatValue3, floatValue4, floatValue5, value);
   }

   @Generated
   public RoundedRect U(boolean flag) {
      this.Fn = flag;
      return this;
   }

   @Generated
   public RoundedRect V(boolean flag) {
      this.Fo = flag;
      return this;
   }

   @Generated
   public RoundedRect W(boolean flag) {
      this.Fp = flag;
      return this;
   }

   @Generated
   public RoundedRect X(boolean flag) {
      this.Fq = flag;
      return this;
   }

   @Generated
   public RoundedRect Y(boolean flag) {
      this.Fr = flag;
      return this;
   }
}
