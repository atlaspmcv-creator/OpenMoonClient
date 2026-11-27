import lombok.Generated;

public class QuadTextureTemplate implements DrawCommand {
   private final float FY;
   private final float FZ;
   private final float Ga;
   private final float Gb;
   private final float Gc;
   private final float Gd;
   private final float Ge;
   private final float Gf;
   private final float Gg;
   private final float Gh;
   private final float Gi;
   private final float Gj;
   private final int Gk;

   @Override
   public int writeVertices(VertexWriter vertexWriter, float floatValue, float floatValue2) {
      vertexWriter.h(this.Ga / floatValue, this.Gb / floatValue2).i(this.Gi, this.Gh).aa(this.Gk);
      vertexWriter.h(this.FY / floatValue, this.FZ / floatValue2).i(this.Gg, this.Gh).aa(this.Gk);
      vertexWriter.h(this.Ge / floatValue, this.Gf / floatValue2).i(this.Gg, this.Gj).aa(this.Gk);
      vertexWriter.h(this.Gc / floatValue, this.Gd / floatValue2).i(this.Gi, this.Gj).aa(this.Gk);
      return 4;
   }

   @Override
   public int bufferSize() {
      return 128;
   }

   @Generated
   QuadTextureTemplate(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      float floatValue7,
      float floatValue8,
      float floatValue9,
      float floatValue10,
      float floatValue11,
      float floatValue12,
      int value
   ) {
      this.FY = floatValue;
      this.FZ = floatValue2;
      this.Ga = floatValue3;
      this.Gb = floatValue4;
      this.Gc = floatValue5;
      this.Gd = floatValue6;
      this.Ge = floatValue7;
      this.Gf = floatValue8;
      this.Gg = floatValue9;
      this.Gh = floatValue10;
      this.Gi = floatValue11;
      this.Gj = floatValue12;
      this.Gk = value;
   }

   @Generated
   public static QuadTextureTemplate.QuadTextureTemplateBuilder vl() {
      return new QuadTextureTemplate.QuadTextureTemplateBuilder();
   }

   @Generated
   public static class QuadTextureTemplateBuilder {
      @Generated
      private float FY;
      @Generated
      private float FZ;
      @Generated
      private float Ga;
      @Generated
      private float Gb;
      @Generated
      private float Gc;
      @Generated
      private float Gd;
      @Generated
      private float Ge;
      @Generated
      private float Gf;
      @Generated
      private float EG;
      @Generated
      private float EH;
      @Generated
      private float EI;
      @Generated
      private float EJ;
      @Generated
      private int color;

      @Generated
      QuadTextureTemplateBuilder() {
      }

      @Generated
      public QuadTextureTemplate.QuadTextureTemplateBuilder aB(float floatValue) {
         this.FY = floatValue;
         return this;
      }

      @Generated
      public QuadTextureTemplate.QuadTextureTemplateBuilder aC(float floatValue) {
         this.FZ = floatValue;
         return this;
      }

      @Generated
      public QuadTextureTemplate.QuadTextureTemplateBuilder aD(float floatValue) {
         this.Ga = floatValue;
         return this;
      }

      @Generated
      public QuadTextureTemplate.QuadTextureTemplateBuilder aE(float floatValue) {
         this.Gb = floatValue;
         return this;
      }

      @Generated
      public QuadTextureTemplate.QuadTextureTemplateBuilder aF(float floatValue) {
         this.Gc = floatValue;
         return this;
      }

      @Generated
      public QuadTextureTemplate.QuadTextureTemplateBuilder aG(float floatValue) {
         this.Gd = floatValue;
         return this;
      }

      @Generated
      public QuadTextureTemplate.QuadTextureTemplateBuilder aH(float floatValue) {
         this.Ge = floatValue;
         return this;
      }

      @Generated
      public QuadTextureTemplate.QuadTextureTemplateBuilder aI(float floatValue) {
         this.Gf = floatValue;
         return this;
      }

      @Generated
      public QuadTextureTemplate.QuadTextureTemplateBuilder aJ(float floatValue) {
         this.EG = floatValue;
         return this;
      }

      @Generated
      public QuadTextureTemplate.QuadTextureTemplateBuilder aK(float floatValue) {
         this.EH = floatValue;
         return this;
      }

      @Generated
      public QuadTextureTemplate.QuadTextureTemplateBuilder aL(float floatValue) {
         this.EI = floatValue;
         return this;
      }

      @Generated
      public QuadTextureTemplate.QuadTextureTemplateBuilder aM(float floatValue) {
         this.EJ = floatValue;
         return this;
      }

      @Generated
      public QuadTextureTemplate.QuadTextureTemplateBuilder af(int value) {
         this.color = value;
         return this;
      }

      @Generated
      public QuadTextureTemplate vm() {
         return new QuadTextureTemplate(this.FY, this.FZ, this.Ga, this.Gb, this.Gc, this.Gd, this.Ge, this.Gf, this.EG, this.EH, this.EI, this.EJ, this.color);
      }

      @Generated
      @Override
      public String toString() {
         return "QuadTextureTemplate.QuadTextureTemplateBuilder(topLeftX="
            + this.FY
            + ", topLeftY="
            + this.FZ
            + ", topRightX="
            + this.Ga
            + ", topRightY="
            + this.Gb
            + ", bottomRightX="
            + this.Gc
            + ", bottomRightY="
            + this.Gd
            + ", bottomLeftX="
            + this.Ge
            + ", bottomLeftY="
            + this.Gf
            + ", s0="
            + this.EG
            + ", t0="
            + this.EH
            + ", s1="
            + this.EI
            + ", t1="
            + this.EJ
            + ", color="
            + this.color
            + ")";
      }
   }
}
