import lombok.Generated;

public class DraggableComponentProperties {
   private final boolean disableBackground;
   private boolean disableTitle;
   private final String title;

   @Generated
   DraggableComponentProperties(boolean flag, boolean flag2, String text) {
      this.disableBackground = flag;
      this.disableTitle = flag2;
      this.title = text;
   }

   @Generated
   public static DraggableComponentProperties.DraggableComponentPropertiesBuilder builder() {
      return new DraggableComponentProperties.DraggableComponentPropertiesBuilder();
   }

   @Generated
   public boolean isDisableBackground() {
      return this.disableBackground;
   }

   @Generated
   public boolean isDisableTitle() {
      return this.disableTitle;
   }

   @Generated
   public String title() {
      return this.title;
   }

   @Generated
   public DraggableComponentProperties B(boolean flag) {
      this.disableTitle = flag;
      return this;
   }

   @Generated
   public static class DraggableComponentPropertiesBuilder {
      @Generated
      private boolean disableBackground;
      @Generated
      private boolean disableTitle;
      @Generated
      private String title;

      @Generated
      DraggableComponentPropertiesBuilder() {
      }

      @Generated
      public DraggableComponentProperties.DraggableComponentPropertiesBuilder C(boolean flag) {
         this.disableBackground = flag;
         return this;
      }

      @Generated
      public DraggableComponentProperties.DraggableComponentPropertiesBuilder D(boolean flag) {
         this.disableTitle = flag;
         return this;
      }

      @Generated
      public DraggableComponentProperties.DraggableComponentPropertiesBuilder setTitle(String text) {
         this.title = text;
         return this;
      }

      @Generated
      public DraggableComponentProperties build() {
         return new DraggableComponentProperties(this.disableBackground, this.disableTitle, this.title);
      }

      @Generated
      @Override
      public String toString() {
         return "DraggableComponentProperties.DraggableComponentPropertiesBuilder(disableBackground="
            + this.disableBackground
            + ", disableTitle="
            + this.disableTitle
            + ", title="
            + this.title
            + ")";
      }
   }
}
