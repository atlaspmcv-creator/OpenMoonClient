import lombok.Generated;

public abstract class UniformBinder {
   public ShaderProgram shader;

   public abstract void apply(float floatValue, float floatValue2);

   public abstract void reset();

   @Generated
   public UniformBinder setShader(ShaderProgram shaderProgram) {
      this.shader = shaderProgram;
      return this;
   }
}
