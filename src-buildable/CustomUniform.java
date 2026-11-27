public class CustomUniform {
   private final String brp;
   private final UniformType brq;
   private final IExpression brr;
   private final ShaderUniformBase brs;

   public CustomUniform(String text, UniformType uniformType, IExpression iExpression) {
      this.brp = text;
      this.brq = uniformType;
      this.brr = iExpression;
      this.brs = uniformType.makeShaderUniform(text);
   }

   public void setProgram(int value) {
      this.brs.setProgram(value);
   }

   public void update() {
      if (this.brs.isDefined()) {
         try {
            this.brq.updateUniform(this.brr, this.brs);
         } catch (RuntimeException runtimeException) {
            SMCLog.severe("Error updating custom uniform: " + this.brs.getName());
            SMCLog.severe(runtimeException.getClass().getName() + ": " + runtimeException.getMessage());
            this.brs.disable();
            SMCLog.severe("Custom uniform disabled: " + this.brs.getName());
         }
      }
   }

   public void reset() {
      this.brs.reset();
   }

   public String getName() {
      return this.brp;
   }

   public UniformType getType() {
      return this.brq;
   }

   public IExpression getExpression() {
      return this.brr;
   }

   public ShaderUniformBase getShaderUniform() {
      return this.brs;
   }

   @Override
   public String toString() {
      return this.brq.name().toLowerCase() + " " + this.brp;
   }
}
