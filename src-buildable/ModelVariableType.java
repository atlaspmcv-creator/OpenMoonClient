import net.minecraft.client.model.ModelRenderer;

public enum ModelVariableType {
   POS_X("tx"),
   POS_Y("ty"),
   POS_Z("tz"),
   ANGLE_X("rx"),
   ANGLE_Y("ry"),
   ANGLE_Z("rz"),
   OFFSET_X("BasicTargetHudRenderer"),
   OFFSET_Y("MoonTargetHudRenderer"),
   OFFSET_Z("Notification"),
   SCALE_X("sx"),
   SCALE_Y("sy"),
   SCALE_Z("sz");

   private final String name;
   public static ModelVariableType[] VALUES = values();

   ModelVariableType(String text) {
      this.name = text;
   }

   public String getName() {
      return this.name;
   }

   public float getFloat(ModelRenderer modelRenderer) {
      switch (this) {
         case POS_X:
            return modelRenderer.rotationPointX;
         case POS_Y:
            return modelRenderer.rotationPointY;
         case POS_Z:
            return modelRenderer.rotationPointZ;
         case ANGLE_X:
            return modelRenderer.rotateAngleX;
         case ANGLE_Y:
            return modelRenderer.rotateAngleY;
         case ANGLE_Z:
            return modelRenderer.rotateAngleZ;
         case OFFSET_X:
            return modelRenderer.offsetX;
         case OFFSET_Y:
            return modelRenderer.offsetY;
         case OFFSET_Z:
            return modelRenderer.offsetZ;
         case SCALE_X:
            return modelRenderer.scaleX;
         case SCALE_Y:
            return modelRenderer.scaleY;
         case SCALE_Z:
            return modelRenderer.scaleZ;
         default:
            OptiFineConfig.warn("GetFloat not supported for: " + this);
            return 0.0F;
      }
   }

   public void setFloat(ModelRenderer modelRenderer, float floatValue) {
      switch (this) {
         case POS_X:
            modelRenderer.rotationPointX = floatValue;
            return;
         case POS_Y:
            modelRenderer.rotationPointY = floatValue;
            return;
         case POS_Z:
            modelRenderer.rotationPointZ = floatValue;
            return;
         case ANGLE_X:
            modelRenderer.rotateAngleX = floatValue;
            return;
         case ANGLE_Y:
            modelRenderer.rotateAngleY = floatValue;
            return;
         case ANGLE_Z:
            modelRenderer.rotateAngleZ = floatValue;
            return;
         case OFFSET_X:
            modelRenderer.offsetX = floatValue;
            return;
         case OFFSET_Y:
            modelRenderer.offsetY = floatValue;
            return;
         case OFFSET_Z:
            modelRenderer.offsetZ = floatValue;
            return;
         case SCALE_X:
            modelRenderer.scaleX = floatValue;
            return;
         case SCALE_Y:
            modelRenderer.scaleY = floatValue;
            return;
         case SCALE_Z:
            modelRenderer.scaleZ = floatValue;
            return;
         default:
            OptiFineConfig.warn("SetFloat not supported for: " + this);
      }
   }

   public static ModelVariableType parse(String text) {
      for (ModelVariableType modelVariableType : VALUES) {
         if (modelVariableType.getName().equals(text)) {
            return modelVariableType;
         }
      }

      return null;
   }
}
