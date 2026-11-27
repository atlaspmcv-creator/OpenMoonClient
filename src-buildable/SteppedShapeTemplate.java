import lombok.Generated;

public class SteppedShapeTemplate implements DrawCommand {
   private static final int vertexFloats = 24;
   private final float left;
   private final float top;
   private final float right;
   private final float bottom;
   private final float prevLeft;
   private final float prevRight;
   private final float nextLeft;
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
      float floatValue4 = Math.min(this.left, Math.min(this.FB ? this.prevLeft : this.left, this.FC ? this.nextLeft : this.left)) - floatValue3;
      float floatValue5 = Math.max(this.right, Math.max(this.FB ? this.prevRight : this.right, this.FC ? this.FA : this.right)) + floatValue3;
      float floatValue6 = this.FB ? this.top : this.top - floatValue3;
      float floatValue7 = this.FC ? this.bottom : this.bottom + floatValue3;
      float floatValue8 = floatValue4 / floatValue;
      float floatValue9 = floatValue5 / floatValue;
      float floatValue10 = floatValue6 / floatValue2;
      float floatValue11 = floatValue7 / floatValue2;
      this.writeVertex(vertexWriter, floatValue9, floatValue10, floatValue, floatValue2);
      this.writeVertex(vertexWriter, floatValue8, floatValue10, floatValue, floatValue2);
      this.writeVertex(vertexWriter, floatValue8, floatValue11, floatValue, floatValue2);
      this.writeVertex(vertexWriter, floatValue9, floatValue11, floatValue, floatValue2);
      return 4;
   }

   private void writeVertex(VertexWriter vertexWriter, float floatValue, float floatValue2, float floatValue3, float floatValue4) {
      vertexWriter.position2(floatValue, floatValue2)
         .vec2(floatValue3, floatValue4)
         .pushFloat(this.left)
         .pushFloat(this.top)
         .pushFloat(this.right)
         .pushFloat(this.bottom)
         .pushFloat(this.prevLeft)
         .pushFloat(this.prevRight)
         .pushFloat(this.nextLeft)
         .pushFloat(this.FA)
         .pushFloat(this.FD)
         .pushFloat(this.FE)
         .pushFloat(this.FF)
         .pushFloat(this.FG)
         .pushFloat(this.FB ? 1.0F : 0.0F)
         .pushFloat(this.FC ? 1.0F : 0.0F)
         .pushFloat(this.FH)
         .pushFloat(this.FI)
         .pushColor(this.FJ);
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
      this.left = floatValue;
      this.top = floatValue2;
      this.right = floatValue3;
      this.bottom = floatValue4;
      this.prevLeft = floatValue5;
      this.prevRight = floatValue6;
      this.nextLeft = floatValue7;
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
   public static SteppedShapeTemplate.SteppedShapeTemplateBuilder builder() {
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
      private float prevLeft;
      @Generated
      private float prevRight;
      @Generated
      private float nextLeft;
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
      private float thickness;
      @Generated
      private float FI;
      @Generated
      private int color;

      @Generated
      SteppedShapeTemplateBuilder() {
      }

      @Generated
      public SteppedShapeTemplate.SteppedShapeTemplateBuilder setLeft(float floatValue) {
         this.left = floatValue;
         return this;
      }

      @Generated
      public SteppedShapeTemplate.SteppedShapeTemplateBuilder setTop(float floatValue) {
         this.top = floatValue;
         return this;
      }

      @Generated
      public SteppedShapeTemplate.SteppedShapeTemplateBuilder setRight(float floatValue) {
         this.right = floatValue;
         return this;
      }

      @Generated
      public SteppedShapeTemplate.SteppedShapeTemplateBuilder setBottom(float floatValue) {
         this.bottom = floatValue;
         return this;
      }

      @Generated
      public SteppedShapeTemplate.SteppedShapeTemplateBuilder setPrevLeft(float floatValue) {
         this.prevLeft = floatValue;
         return this;
      }

      @Generated
      public SteppedShapeTemplate.SteppedShapeTemplateBuilder setPrevRight(float floatValue) {
         this.prevRight = floatValue;
         return this;
      }

      @Generated
      public SteppedShapeTemplate.SteppedShapeTemplateBuilder setNextLeft(float floatValue) {
         this.nextLeft = floatValue;
         return this;
      }

      @Generated
      public SteppedShapeTemplate.SteppedShapeTemplateBuilder setNextRight(float floatValue) {
         this.FA = floatValue;
         return this;
      }

      @Generated
      public SteppedShapeTemplate.SteppedShapeTemplateBuilder Z(boolean flag) {
         this.FB = flag;
         return this;
      }

      @Generated
      public SteppedShapeTemplate.SteppedShapeTemplateBuilder setHasNext(boolean flag) {
         this.FC = flag;
         return this;
      }

      @Generated
      public SteppedShapeTemplate.SteppedShapeTemplateBuilder setTopLeftRadius(float floatValue) {
         this.FD = floatValue;
         return this;
      }

      @Generated
      public SteppedShapeTemplate.SteppedShapeTemplateBuilder setTopRightRadius(float floatValue) {
         this.FE = floatValue;
         return this;
      }

      @Generated
      public SteppedShapeTemplate.SteppedShapeTemplateBuilder setBottomLeftRadius(float floatValue) {
         this.FF = floatValue;
         return this;
      }

      @Generated
      public SteppedShapeTemplate.SteppedShapeTemplateBuilder setBottomRightRadius(float floatValue) {
         this.FG = floatValue;
         return this;
      }

      @Generated
      public SteppedShapeTemplate.SteppedShapeTemplateBuilder setThickness(float floatValue) {
         this.thickness = floatValue;
         return this;
      }

      @Generated
      public SteppedShapeTemplate.SteppedShapeTemplateBuilder setSpread(float floatValue) {
         this.FI = floatValue;
         return this;
      }

      @Generated
      public SteppedShapeTemplate.SteppedShapeTemplateBuilder setColor(int value) {
         this.color = value;
         return this;
      }

      @Generated
      public SteppedShapeTemplate build() {
         return new SteppedShapeTemplate(
            this.left,
            this.top,
            this.right,
            this.bottom,
            this.prevLeft,
            this.prevRight,
            this.nextLeft,
            this.FA,
            this.FB,
            this.FC,
            this.FD,
            this.FE,
            this.FF,
            this.FG,
            this.thickness,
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
            + this.prevLeft
            + ", prevRight="
            + this.prevRight
            + ", nextLeft="
            + this.nextLeft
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
            + this.thickness
            + ", spread="
            + this.FI
            + ", color="
            + this.color
            + ")";
      }
   }
}
