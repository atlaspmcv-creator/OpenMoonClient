import lombok.Generated;

public class ShaderDefinition {
   private Class<? extends DrawCommand> commandClass;
   private String attributes;
   private String fragment;
   private String vertex;
   private int mode;
   private boolean optionalBuffer;

   @Generated
   ShaderDefinition(Class<? extends DrawCommand> clazz, String text, String text2, String text3, int value, boolean flag) {
      this.commandClass = clazz;
      this.attributes = text;
      this.fragment = text2;
      this.vertex = text3;
      this.mode = value;
      this.optionalBuffer = flag;
   }

   @Generated
   public static ShaderDefinition.Builder builder() {
      return new ShaderDefinition.Builder();
   }

   @Generated
   public Class<? extends DrawCommand> getCommandClass() {
      return this.commandClass;
   }

   @Generated
   public String getAttributes() {
      return this.attributes;
   }

   @Generated
   public String getFragment() {
      return this.fragment;
   }

   @Generated
   public String getVertex() {
      return this.vertex;
   }

   @Generated
   public int getMode() {
      return this.mode;
   }

   @Generated
   public boolean isOptionalBuffer() {
      return this.optionalBuffer;
   }

   @Generated
   public static class Builder {
      @Generated
      private Class<? extends DrawCommand> commandClass;
      @Generated
      private String attributes;
      @Generated
      private String fragment;
      @Generated
      private String vertex;
      @Generated
      private int mode;
      @Generated
      private boolean optionalBuffer;

      @Generated
      Builder() {
      }

      @Generated
      public ShaderDefinition.Builder setCommandClass(Class<? extends DrawCommand> clazz) {
         this.commandClass = clazz;
         return this;
      }

      @Generated
      public ShaderDefinition.Builder setAttributes(String text) {
         this.attributes = text;
         return this;
      }

      @Generated
      public ShaderDefinition.Builder setFragment(String text) {
         this.fragment = text;
         return this;
      }

      @Generated
      public ShaderDefinition.Builder setVertex(String text) {
         this.vertex = text;
         return this;
      }

      @Generated
      public ShaderDefinition.Builder setMode(int value) {
         this.mode = value;
         return this;
      }

      @Generated
      public ShaderDefinition.Builder T(boolean flag) {
         this.optionalBuffer = flag;
         return this;
      }

      @Generated
      public ShaderDefinition build() {
         return new ShaderDefinition(this.commandClass, this.attributes, this.fragment, this.vertex, this.mode, this.optionalBuffer);
      }

      @Generated
      @Override
      public String toString() {
         return "TaskDispatcherConfiguration.TaskDispatcherConfigurationBuilder(allowed="
            + this.commandClass
            + ", attributes="
            + this.attributes
            + ", fragment="
            + this.fragment
            + ", vertex="
            + this.vertex
            + ", mode="
            + this.mode
            + ", optionalBuffer="
            + this.optionalBuffer
            + ")";
      }
   }
}
