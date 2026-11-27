import java.nio.FloatBuffer;
import java.util.function.Supplier;
import lombok.Generated;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL30;
import org.tinylog.Logger;
import org.tinylog.TaggedLogger;

public class Uniform {
   private static final TaggedLogger logger = Logger.tag("engine/shaders");
   private final String uniformName;
   private final Supplier<ShaderProgram> shaderSupplier;
   private int location;

   public void link() {
      if (this.shaderSupplier.get() == null) {
         logger.error("Failed to link uniform location, Shader is null! (Did the shader compile successfully?)");
      } else {
         this.location = GL20.glGetUniformLocation(this.shaderSupplier.get().getProgramId(), this.uniformName);
         int value = GL11.glGetError();
         if (value != 0) {
            switch (value) {
               case 1281:
                  logger.error("Failed to link uniform location as the associated shader program is not known by OpenGL");
                  break;
               case 1282:
                  logger.error(
                     "Failed to link uniform location as the associated shader program does not contain this uniform or the program did not compile successfully!"
                  );
            }
         } else {
            logger.info("Successfully linked uniform location with name: {}", new Object[]{this.uniformName});
         }
      }
   }

   public void setMatrix4(boolean flag, FloatBuffer floatBuffer) {
      GL30.glUniformMatrix4fv(this.location, flag, floatBuffer);
   }

   public void setFloatArray(float[] floatValueArray) {
      GL30.glUniform1fv(this.location, floatValueArray);
   }

   public void set4f(float floatValue, float floatValue2, float floatValue3, float floatValue4) {
      GL30.glUniform4f(this.location, floatValue, floatValue2, floatValue3, floatValue4);
   }

   public void set2f(float floatValue, float floatValue2) {
      GL30.glUniform2f(this.location, floatValue, floatValue2);
   }

   public void set1f(float floatValue) {
      GL30.glUniform1f(this.location, floatValue);
   }

   public void setInt(int value) {
      GL30.glUniform1i(this.location, value);
   }

   public void setBoolean(boolean flag) {
      GL30.glUniform1i(this.location, flag ? 1 : 0);
   }

   @Generated
   Uniform(String text, Supplier<ShaderProgram> supplier, int value) {
      this.uniformName = text;
      this.shaderSupplier = supplier;
      this.location = value;
   }

   @Generated
   public static Uniform.UniformBuilder builder() {
      return new Uniform.UniformBuilder();
   }

   @Generated
   public String name() {
      return this.uniformName;
   }

   @Generated
   public Supplier<ShaderProgram> getShaderSupplier() {
      return this.shaderSupplier;
   }

   @Generated
   public int getLocation() {
      return this.location;
   }

   @Generated
   public Uniform withLocation(int value) {
      this.location = value;
      return this;
   }

   @Generated
   public static class UniformBuilder {
      @Generated
      private String name;
      @Generated
      private Supplier<ShaderProgram> shader;
      @Generated
      private int location;

      @Generated
      UniformBuilder() {
      }

      @Generated
      public Uniform.UniformBuilder name(String text) {
         this.name = text;
         return this;
      }

      @Generated
      public Uniform.UniformBuilder shader(Supplier<ShaderProgram> supplier) {
         this.shader = supplier;
         return this;
      }

      @Generated
      public Uniform.UniformBuilder location(int value) {
         this.location = value;
         return this;
      }

      @Generated
      public Uniform build() {
         return new Uniform(this.name, this.shader, this.location);
      }

      @Generated
      @Override
      public String toString() {
         return "Uniform.UniformBuilder(name=" + this.name + ", shader=" + this.shader + ", location=" + this.location + ")";
      }
   }
}
