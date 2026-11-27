import lombok.Generated;

public class SteppedShapeTemplate implements DrawCommand {
   private static final int Fs = 24;
   private final float Ft;
   private final float Fu;
   private final float Fv;
   private final float Fw;
   private final float Fx;
   private final float Fy;
   private final float Fz;
   private final float FA;
   private final boolean FB;
   private final boolean FC;
   private final float FD;
   private final float FE;
   private final float FF;
   private final float FG;
   private final float FH;
   private final float FI;
   private final int FJ;

   @Override
   public int writeVertices(VertexWriter vertexWriter, float floatValue, float floatValue2) {
      float floatValue3 = this.FH + this.FI + 2.0F;
      float floatValue4 = Math.min(this.Ft, Math.min(this.FB ? this.Fx : this.Ft, this.FC ? this.Fz : this.Ft)) - floatValue3;
      float floatValue5 = Math.max(this.Fv, Math.max(this.FB ? this.Fy : this.Fv, this.FC ? this.FA : this.Fv)) + floatValue3;
      float floatValue6 = this.FB ? this.Fu : this.Fu - floatValue3;
      float floatValue7 = this.FC ? this.Fw : this.Fw + floatValue3;
      float floatValue8 = floatValue4 / floatValue;
      float floatValue9 = floatValue5 / floatValue;
      float floatValue10 = floatValue6 / floatValue2;
      float floatValue11 = floatValue7 / floatValue2;
      this.a(vertexWriter, floatValue9, floatValue10, floatValue, floatValue2);
      this.a(vertexWriter, floatValue8, floatValue10, floatValue, floatValue2);
      this.a(vertexWriter, floatValue8, floatValue11, floatValue, floatValue2);
      this.a(vertexWriter, floatValue9, floatValue11, floatValue, floatValue2);
      return 4;
   }

   private void a(VertexWriter vertexWriter, float floatValue, float floatValue2, float floatValue3, float floatValue4) {
      vertexWriter.h(floatValue, floatValue2)
         .i(floatValue3, floatValue4)
         .al(this.Ft)
         .al(this.Fu)
         .al(this.Fv)
         .al(this.Fw)
         .al(this.Fx)
         .al(this.Fy)
         .al(this.Fz)
         .al(this.FA)
         .al(this.FD)
         .al(this.FE)
         .al(this.FF)
         .al(this.FG)
         .al(this.FB ? 1.0F : 0.0F)
         .al(this.FC ? 1.0F : 0.0F)
         .al(this.FH)
         .al(this.FI)
         .aa(this.FJ);
   }

   @Override
   public int bufferSize() {
      return 384;
   }

   @Generated
   SteppedShapeTemplate(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      float floatValue7,
      float floatValue8,
      boolean flag,
      boolean flag2,
      float floatValue9,
      float floatValue10,
      float floatValue11,
      float floatValue12,
      float floatValue13,
      float floatValue14,
      int value
   ) {
      this.Ft = floatValue;
      this.Fu = floatValue2;
      this.Fv = floatValue3;
      this.Fw = floatValue4;
      this.Fx = floatValue5;
      this.Fy = floatValue6;
      this.Fz = floatValue7;
      this.FA = floatValue8;
      this.FB = flag;
      this.FC = flag2;
      this.FD = floatValue9;
      this.FE = floatValue10;
      this.FF = floatValue11;
      this.FG = floatValue12;
      this.FH = floatValue13;
      this.FI = floatValue14;
      this.FJ = value;
   }

   @Generated
   public static SteppedShapeTemplate.SteppedShapeTemplateBuilder vj() {
      return new SteppedShapeTemplate.SteppedShapeTemplateBuilder();
   }

   @Generated
   public static class SteppedShapeTemplateBuilder {
      @Generated
      private float left;
      @Generated
      private float top;
      @Generated
      private float right;
      @Generated
      private float bottom;
      @Generated
      private float Fx;
      @Generated
      private float Fy;
      @Generated
      private float Fz;
      @Generated
      private float FA;
      @Generated
      private boolean FB;
      @Generated
      private boolean FC;
      @Generated
      private float FD;
      @Generated
      private float FE;
      @Generated
      private float FF;
      @Generated
      private float FG;
      @Generated
      private float Fa;
      @Generated
      private float FI;
      @Generated
      private int color;

      @Generated
      SteppedShapeTemplateBuilder() {
      }

      @Generated
      public SteppedShapeTemplate.SteppedShapeTemplateBuilder an(float floatValue) {
         this.left = floatValue;
         return this;
      }

      @Generated
      public SteppedShapeTemplate.SteppedShapeTemplateBuilder ao(float floatValue) {
         this.top = floatValue;
         return this;
      }

      @Generated
      public SteppedShapeTemplate.SteppedShapeTemplateBuilder ap(float floatValue) {
         this.right = floatValue;
         return this;
      }

      @Generated
      public SteppedShapeTemplate.SteppedShapeTemplateBuilder aq(float floatValue) {
         this.bottom = floatValue;
         return this;
      }

      @Generated
      public SteppedShapeTemplate.SteppedShapeTemplateBuilder ar(float floatValue) {
         this.Fx = floatValue;
         return this;
      }

      @Generated
      public SteppedShapeTemplate.SteppedShapeTemplateBuilder as(float floatValue) {
         this.Fy = floatValue;
         return this;
      }

      @Generated
      public SteppedShapeTemplate.SteppedShapeTemplateBuilder at(float floatValue) {
         this.Fz = floatValue;
         return this;
      }

      @Generated
      public SteppedShapeTemplate.SteppedShapeTemplateBuilder au(float floatValue) {
         this.FA = floatValue;
         return this;
      }

      @Generated
      public SteppedShapeTemplate.SteppedShapeTemplateBuilder Z(boolean flag) {
         this.FB = flag;
         return this;
      }

      @Generated
      public SteppedShapeTemplate.SteppedShapeTemplateBuilder aa(boolean flag) {
         this.FC = flag;
         return this;
      }

      @Generated
      public SteppedShapeTemplate.SteppedShapeTemplateBuilder av(float floatValue) {
         this.FD = floatValue;
         return this;
      }

      @Generated
      public SteppedShapeTemplate.SteppedShapeTemplateBuilder aw(float floatValue) {
         this.FE = floatValue;
         return this;
      }

      @Generated
      public SteppedShapeTemplate.SteppedShapeTemplateBuilder ax(float floatValue) {
         this.FF = floatValue;
         return this;
      }

      @Generated
      public SteppedShapeTemplate.SteppedShapeTemplateBuilder ay(float floatValue) {
         this.FG = floatValue;
         return this;
      }

      @Generated
      public SteppedShapeTemplate.SteppedShapeTemplateBuilder az(float floatValue) {
         this.Fa = floatValue;
         return this;
      }

      @Generated
      public SteppedShapeTemplate.SteppedShapeTemplateBuilder aA(float floatValue) {
         this.FI = floatValue;
         return this;
      }

      @Generated
      public SteppedShapeTemplate.SteppedShapeTemplateBuilder ae(int value) {
         this.color = value;
         return this;
      }

      @Generated
      public SteppedShapeTemplate vk() {
         return new SteppedShapeTemplate(
            this.left,
            this.top,
            this.right,
            this.bottom,
            this.Fx,
            this.Fy,
            this.Fz,
            this.FA,
            this.FB,
            this.FC,
            this.FD,
            this.FE,
            this.FF,
            this.FG,
            this.Fa,
            this.FI,
            this.color
         );
      }

      @Generated
      @Override
      public String toString() {
         return "SteppedShapeTemplate.SteppedShapeTemplateBuilder(left="
            + this.left
            + ", top="
            + this.top
            + ", right="
            + this.right
            + ", bottom="
            + this.bottom
            + ", prevLeft="
            + this.Fx
            + ", prevRight="
            + this.Fy
            + ", nextLeft="
            + this.Fz
            + ", nextRight="
            + this.FA
            + ", hasPrev="
            + this.FB
            + ", hasNext="
            + this.FC
            + ", topLeftRadius="
            + this.FD
            + ", topRightRadius="
            + this.FE
            + ", bottomLeftRadius="
            + this.FF
            + ", bottomRightRadius="
            + this.FG
            + ", thickness="
            + this.Fa
            + ", spread="
            + this.FI
            + ", color="
            + this.color
            + ")";
      }
   }
}
