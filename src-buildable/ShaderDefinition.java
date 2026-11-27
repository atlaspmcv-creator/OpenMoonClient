import lombok.Generated;

public class ShaderDefinition {
   private Class<? extends DrawCommand> Eq;
   private String Er;
   private String Es;
   private String Et;
   private int mode;
   private boolean Eu;

   @Generated
   ShaderDefinition(Class<? extends DrawCommand> clazz, String text, String text2, String text3, int value, boolean flag) {
      this.Eq = clazz;
      this.Er = text;
      this.Es = text2;
      this.Et = text3;
      this.mode = value;
      this.Eu = flag;
   }

   @Generated
   public static ShaderDefinition.Builder uZ() {
      return new ShaderDefinition.Builder();
   }

   @Generated
   public Class<? extends DrawCommand> va() {
      return this.Eq;
   }

   @Generated
   public String vb() {
      return this.Er;
   }

   @Generated
   public String vc() {
      return this.Es;
   }

   @Generated
   public String vd() {
      return this.Et;
   }

   @Generated
   public int ve() {
      return this.mode;
   }

   @Generated
   public boolean vf() {
      return this.Eu;
   }

   @Generated
   public static class Builder {
      @Generated
      private Class<? extends DrawCommand> Eq;
      @Generated
      private String Er;
      @Generated
      private String Es;
      @Generated
      private String Et;
      @Generated
      private int mode;
      @Generated
      private boolean Eu;

      @Generated
      Builder() {
      }

      @Generated
      public ShaderDefinition.Builder g(Class<? extends DrawCommand> clazz) {
         this.Eq = clazz;
         return this;
      }

      @Generated
      public ShaderDefinition.Builder aI(String text) {
         this.Er = text;
         return this;
      }

      @Generated
      public ShaderDefinition.Builder aJ(String text) {
         this.Es = text;
         return this;
      }

      @Generated
      public ShaderDefinition.Builder aK(String text) {
         this.Et = text;
         return this;
      }

      @Generated
      public ShaderDefinition.Builder ad(int value) {
         this.mode = value;
         return this;
      }

      @Generated
      public ShaderDefinition.Builder T(boolean flag) {
         this.Eu = flag;
         return this;
      }

      @Generated
      public ShaderDefinition vg() {
         return new ShaderDefinition(this.Eq, this.Er, this.Es, this.Et, this.mode, this.Eu);
      }

      @Generated
      @Override
      public String toString() {
         return "TaskDispatcherConfiguration.TaskDispatcherConfigurationBuilder(allowed="
            + this.Eq
            + ", attributes="
            + this.Er
            + ", fragment="
            + this.Es
            + ", vertex="
            + this.Et
            + ", mode="
            + this.mode
            + ", optionalBuffer="
            + this.Eu
            + ")";
      }
   }
}
