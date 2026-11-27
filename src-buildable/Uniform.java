import java.nio.FloatBuffer;
import java.util.function.Supplier;
import lombok.Generated;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL30;
import org.tinylog.Logger;
import org.tinylog.TaggedLogger;

public class Uniform {
   private static final TaggedLogger Kp = Logger.tag("engine/shaders");
   private final String Kq;
   private final Supplier<ShaderProgram> Kr;
   private int location;

   public void tU() {
      if (this.Kr.get() == null) {
         Kp.error("Failed to link uniform location, Shader is null! (Did the shader compile successfully?)");
      } else {
         this.location = GL20.glGetUniformLocation(this.Kr.get().xI(), this.Kq);
         int value = GL11.glGetError();
         if (value != 0) {
            switch (value) {
               case 1281:
                  Kp.error("Failed to link uniform location as the associated shader program is not known by OpenGL");
                  break;
               case 1282:
                  Kp.error(
                     "Failed to link uniform location as the associated shader program does not contain this uniform or the program did not compile successfully!"
                  );
            }
         } else {
            Kp.info("Successfully linked uniform location with name: {}", new Object[]{this.Kq});
         }
      }
   }

   public void a(boolean flag, FloatBuffer floatBuffer) {
      GL30.glUniformMatrix4fv(this.location, flag, floatBuffer);
   }

   public void a(float[] floatValueArray) {
      GL30.glUniform1fv(this.location, floatValueArray);
   }

   public void e(float floatValue, float floatValue2, float floatValue3, float floatValue4) {
      GL30.glUniform4f(this.location, floatValue, floatValue2, floatValue3, floatValue4);
   }

   public void k(float floatValue, float floatValue2) {
      GL30.glUniform2f(this.location, floatValue, floatValue2);
   }

   public void bk(float floatValue) {
      GL30.glUniform1f(this.location, floatValue);
   }

   public void at(int value) {
      GL30.glUniform1i(this.location, value);
   }

   public void ai(boolean flag) {
      GL30.glUniform1i(this.location, flag ? 1 : 0);
   }

   @Generated
   Uniform(String text, Supplier<ShaderProgram> supplier, int value) {
      this.Kq = text;
      this.Kr = supplier;
      this.location = value;
   }

   @Generated
   public static Uniform.UniformBuilder xJ() {
      return new Uniform.UniformBuilder();
   }

   @Generated
   public String name() {
      return this.Kq;
   }

   @Generated
   public Supplier<ShaderProgram> xK() {
      return this.Kr;
   }

   @Generated
   public int uc() {
      return this.location;
   }

   @Generated
   public Uniform au(int value) {
      this.location = value;
      return this;
   }

   @Generated
   public static class UniformBuilder {
      @Generated
      private String name;
      @Generated
      private Supplier<ShaderProgram> Kr;
      @Generated
      private int location;

      @Generated
      UniformBuilder() {
      }

      @Generated
      public Uniform.UniformBuilder aV(String text) {
         this.name = text;
         return this;
      }

      @Generated
      public Uniform.UniformBuilder b(Supplier<ShaderProgram> supplier) {
         this.Kr = supplier;
         return this;
      }

      @Generated
      public Uniform.UniformBuilder av(int value) {
         this.location = value;
         return this;
      }

      @Generated
      public Uniform xL() {
         return new Uniform(this.name, this.Kr, this.location);
      }

      @Generated
      @Override
      public String toString() {
         return "Uniform.UniformBuilder(name=" + this.name + ", shader=" + this.Kr + ", location=" + this.location + ")";
      }
   }
}
