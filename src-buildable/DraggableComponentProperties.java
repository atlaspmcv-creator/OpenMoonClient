import lombok.Generated;

public class DraggableComponentProperties {
   private final boolean yK;
   private boolean yL;
   private final String title;

   @Generated
   DraggableComponentProperties(boolean flag, boolean flag2, String text) {
      this.yK = flag;
      this.yL = flag2;
      this.title = text;
   }

   @Generated
   public static DraggableComponentProperties.DraggableComponentPropertiesBuilder qR() {
      return new DraggableComponentProperties.DraggableComponentPropertiesBuilder();
   }

   @Generated
   public boolean qS() {
      return this.yK;
   }

   @Generated
   public boolean qT() {
      return this.yL;
   }

   @Generated
   public String title() {
      return this.title;
   }

   @Generated
   public DraggableComponentProperties B(boolean flag) {
      this.yL = flag;
      return this;
   }

   @Generated
   public static class DraggableComponentPropertiesBuilder {
      @Generated
      private boolean yK;
      @Generated
      private boolean yL;
      @Generated
      private String title;

      @Generated
      DraggableComponentPropertiesBuilder() {
      }

      @Generated
      public DraggableComponentProperties.DraggableComponentPropertiesBuilder C(boolean flag) {
         this.yK = flag;
         return this;
      }

      @Generated
      public DraggableComponentProperties.DraggableComponentPropertiesBuilder D(boolean flag) {
         this.yL = flag;
         return this;
      }

      @Generated
      public DraggableComponentProperties.DraggableComponentPropertiesBuilder ap(String text) {
         this.title = text;
         return this;
      }

      @Generated
      public DraggableComponentProperties qU() {
         return new DraggableComponentProperties(this.yK, this.yL, this.title);
      }

      @Generated
      @Override
      public String toString() {
         return "DraggableComponentProperties.DraggableComponentPropertiesBuilder(disableBackground="
            + this.yK
            + ", disableTitle="
            + this.yL
            + ", title="
            + this.title
            + ")";
      }
   }
}
