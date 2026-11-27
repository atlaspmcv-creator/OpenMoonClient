import lombok.Generated;

public abstract class UniformBinder {
   public ShaderProgram shader;

   public abstract void j(float floatValue, float floatValue2);

   public abstract void xz();

   @Generated
   public UniformBinder e(ShaderProgram shaderProgram) {
      this.shader = shaderProgram;
      return this;
   }
}
