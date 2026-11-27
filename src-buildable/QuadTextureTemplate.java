import lombok.Generated;

public class QuadTextureTemplate implements DrawCommand {
   private final float FY;
   private final float FZ;
   private final float topRightX;
   private final float topRightY;
   private final float bottomRightX;
   private final float bottomRightY;
   private final float bottomLeftX;
   private final float bottomLeftY;
   private final float leftU;
   private final float topV;
   private final float rightU;
   private final float bottomV;
   private final int color;

   @Override
   public int writeVertices(VertexWriter vertexWriter, float floatValue, float floatValue2) {
      vertexWriter.position2(this.topRightX / floatValue, this.topRightY / floatValue2).vec2(this.rightU, this.topV).pushColor(this.color);
      vertexWriter.position2(this.FY / floatValue, this.FZ / floatValue2).vec2(this.leftU, this.topV).pushColor(this.color);
      vertexWriter.position2(this.bottomLeftX / floatValue, this.bottomLeftY / floatValue2).vec2(this.leftU, this.bottomV).pushColor(this.color);
      vertexWriter.position2(this.bottomRightX / floatValue, this.bottomRightY / floatValue2).vec2(this.rightU, this.bottomV).pushColor(this.color);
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
      this.topRightX = floatValue3;
      this.topRightY = floatValue4;
      this.bottomRightX = floatValue5;
      this.bottomRightY = floatValue6;
      this.bottomLeftX = floatValue7;
      this.bottomLeftY = floatValue8;
      this.leftU = floatValue9;
      this.topV = floatValue10;
      this.rightU = floatValue11;
      this.bottomV = floatValue12;
      this.color = value;
   }

   @Generated
   public static QuadTextureTemplate.QuadTextureTemplateBuilder builder() {
      return new QuadTextureTemplate.QuadTextureTemplateBuilder();
   }

   @Generated
   public static class QuadTextureTemplateBuilder {
      @Generated
      private float FY;
      @Generated
      private float FZ;
      @Generated
      private float topRightX;
      @Generated
      private float topRightY;
      @Generated
      private float bottomRightX;
      @Generated
      private float bottomRightY;
      @Generated
      private float bottomLeftX;
      @Generated
      private float bottomLeftY;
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
      public QuadTextureTemplate.QuadTextureTemplateBuilder topLeftX(float floatValue) {
         this.FY = floatValue;
         return this;
      }

      @Generated
      public QuadTextureTemplate.QuadTextureTemplateBuilder topLeftY(float floatValue) {
         this.FZ = floatValue;
         return this;
      }

      @Generated
      public QuadTextureTemplate.QuadTextureTemplateBuilder topRightX(float floatValue) {
         this.topRightX = floatValue;
         return this;
      }

      @Generated
      public QuadTextureTemplate.QuadTextureTemplateBuilder topRightY(float floatValue) {
         this.topRightY = floatValue;
         return this;
      }

      @Generated
      public QuadTextureTemplate.QuadTextureTemplateBuilder bottomRightX(float floatValue) {
         this.bottomRightX = floatValue;
         return this;
      }

      @Generated
      public QuadTextureTemplate.QuadTextureTemplateBuilder bottomRightY(float floatValue) {
         this.bottomRightY = floatValue;
         return this;
      }

      @Generated
      public QuadTextureTemplate.QuadTextureTemplateBuilder bottomLeftX(float floatValue) {
         this.bottomLeftX = floatValue;
         return this;
      }

      @Generated
      public QuadTextureTemplate.QuadTextureTemplateBuilder bottomLeftY(float floatValue) {
         this.bottomLeftY = floatValue;
         return this;
      }

      @Generated
      public QuadTextureTemplate.QuadTextureTemplateBuilder leftU(float floatValue) {
         this.EG = floatValue;
         return this;
      }

      @Generated
      public QuadTextureTemplate.QuadTextureTemplateBuilder topV(float floatValue) {
         this.EH = floatValue;
         return this;
      }

      @Generated
      public QuadTextureTemplate.QuadTextureTemplateBuilder rightU(float floatValue) {
         this.EI = floatValue;
         return this;
      }

      @Generated
      public QuadTextureTemplate.QuadTextureTemplateBuilder bottomV(float floatValue) {
         this.EJ = floatValue;
         return this;
      }

      @Generated
      public QuadTextureTemplate.QuadTextureTemplateBuilder color(int value) {
         this.color = value;
         return this;
      }

      @Generated
      public QuadTextureTemplate build() {
         return new QuadTextureTemplate(this.FY, this.FZ, this.topRightX, this.topRightY, this.bottomRightX, this.bottomRightY, this.bottomLeftX, this.bottomLeftY, this.EG, this.EH, this.EI, this.EJ, this.color);
      }

      @Generated
      @Override
      public String toString() {
         return "QuadTextureTemplate.QuadTextureTemplateBuilder(topLeftX="
            + this.FY
            + ", topLeftY="
            + this.FZ
            + ", topRightX="
            + this.topRightX
            + ", topRightY="
            + this.topRightY
            + ", bottomRightX="
            + this.bottomRightX
            + ", bottomRightY="
            + this.bottomRightY
            + ", bottomLeftX="
            + this.bottomLeftX
            + ", bottomLeftY="
            + this.bottomLeftY
            + ", leftU="
            + this.EG
            + ", topV="
            + this.EH
            + ", rightU="
            + this.EI
            + ", bottomV="
            + this.EJ
            + ", color="
            + this.color
            + ")";
      }
   }
}
