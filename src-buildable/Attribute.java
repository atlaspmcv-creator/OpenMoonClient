import lombok.Generated;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL20;
import org.tinylog.Logger;
import org.tinylog.TaggedLogger;

public class Attribute {
   private static final TaggedLogger ATTRIBUTE_LINK_LOGGER = Logger.tag("attributes/link");
   private static final TaggedLogger ATTRIBUTE_SPECIFY_LOGGER = Logger.tag("attributes/specify");
   private final int size;
   private final AttributeType type;
   private String path;
   private ShaderProgram shader;
   private int cachedLocation;
   private int stride;
   private int pointer;
   private AttributeSet group;
   private int location;

   public void link() {
      if (this.shader == null) {
         ATTRIBUTE_LINK_LOGGER.error("Failed to link attribute location, Shader is null! (Did the shader compile successfully?)");
      } else {
         this.location = GL20.glGetAttribLocation(this.shader.getProgramId(), this.path);
         if (this.location < 0) {
            ATTRIBUTE_LINK_LOGGER.info("Attribute {} is inactive in this shader program, skipping it", new Object[]{this.path});
         } else {
            GL20.glEnableVertexAttribArray(this.location);
            int value = GL11.glGetError();
            if (value != 0) {
               ATTRIBUTE_LINK_LOGGER.error(
                  "Failed to link attribute location as the associated shader program does not contain this attribute or the program did not compile successfully!"
               );
            } else {
               ATTRIBUTE_LINK_LOGGER.info("Successfully linked attribute location with path: {}", new Object[]{this.path});
            }
         }
      }
   }

   public void enable() {
      if (this.location >= 0) {
         GL20.glEnableVertexAttribArray(this.location);
      }
   }

   public void disable() {
      if (this.location >= 0) {
         GL20.glDisableVertexAttribArray(this.location);
      }
   }

   public void Q(boolean flag) {
      if (this.location >= 0) {
         GL20.glVertexAttribPointer(this.location, this.size, this.type.glType(), false, this.stride, this.pointer);
         if (flag) {
            int value = GL11.glGetError();
            if (value != 0) {
               switch (value) {
                  case 1280:
                     ATTRIBUTE_SPECIFY_LOGGER.error(
                        "Failed to specify attribute pointer for the attribute with path: {} as type is not an accepted value [type: {}]",
                        new Object[]{this.path, this.type}
                     );
                     break;
                  case 1281:
                     ATTRIBUTE_SPECIFY_LOGGER.error(
                        "Failed to specify attribute pointer for the attribute with path: {} as the generated index, size or stride was wrongly defined (index higher than GL_MAX_VERTEX_ATTRIBS, type not an accepted value, stride is negative) [type: {}, stride: {}]",
                        new Object[]{this.path, this.type, this.stride}
                     );
                     break;
                  case 1282:
                     ATTRIBUTE_SPECIFY_LOGGER.error(
                        "Failed to specify attribute pointer for the attribute with path: {} as the size or type is invalid [size: {}, type: {}, stride: {}, pointer: {}]",
                        new Object[]{this.path, this.size, this.type, this.stride, this.pointer}
                     );
               }
            }
         }
      }
   }

   @Generated
   Attribute(int value, AttributeType attributeType, String text, ShaderProgram shaderProgram, int value2, int value3, int value4, AttributeSet attributeSet, int value5) {
      this.size = value;
      this.type = attributeType;
      this.path = text;
      this.shader = shaderProgram;
      this.cachedLocation = value2;
      this.stride = value3;
      this.pointer = value4;
      this.group = attributeSet;
      this.location = value5;
   }

   @Generated
   public static Attribute.AttributeBuilder builder() {
      return new Attribute.AttributeBuilder();
   }

   @Generated
   public int size() {
      return this.size;
   }

   @Generated
   public AttributeType getType() {
      return this.type;
   }

   @Generated
   public String path() {
      return this.path;
   }

   @Generated
   public ShaderProgram getShader() {
      return this.shader;
   }

   @Generated
   public int getCachedLocation() {
      return this.cachedLocation;
   }

   @Generated
   public int getStride() {
      return this.stride;
   }

   @Generated
   public int getPointer() {
      return this.pointer;
   }

   @Generated
   public AttributeSet getGroup() {
      return this.group;
   }

   @Generated
   public int getLocation() {
      return this.location;
   }

   @Generated
   public Attribute path(String text) {
      this.path = text;
      return this;
   }

   @Generated
   public Attribute shader(ShaderProgram shaderProgram) {
      this.shader = shaderProgram;
      return this;
   }

   @Generated
   public Attribute N(int value) {
      this.cachedLocation = value;
      return this;
   }

   @Generated
   public Attribute O(int value) {
      this.stride = value;
      return this;
   }

   @Generated
   public Attribute P(int value) {
      this.pointer = value;
      return this;
   }

   @Generated
   public Attribute group(AttributeSet attributeSet) {
      this.group = attributeSet;
      return this;
   }

   @Generated
   public Attribute Q(int value) {
      this.location = value;
      return this;
   }

   @Generated
   public static class AttributeBuilder {
      @Generated
      private int size;
      @Generated
      private AttributeType type;
      @Generated
      private String path;
      @Generated
      private ShaderProgram shader;
      @Generated
      private int cachedLocation;
      @Generated
      private int stride;
      @Generated
      private int pointer;
      @Generated
      private AttributeSet group;
      @Generated
      private int location;

      @Generated
      AttributeBuilder() {
      }

      @Generated
      public Attribute.AttributeBuilder R(int value) {
         this.size = value;
         return this;
      }

      @Generated
      public Attribute.AttributeBuilder setType(AttributeType attributeType) {
         this.type = attributeType;
         return this;
      }

      @Generated
      public Attribute.AttributeBuilder setPath(String text) {
         this.path = text;
         return this;
      }

      @Generated
      public Attribute.AttributeBuilder setShader(ShaderProgram shaderProgram) {
         this.shader = shaderProgram;
         return this;
      }

      @Generated
      public Attribute.AttributeBuilder S(int value) {
         this.cachedLocation = value;
         return this;
      }

      @Generated
      public Attribute.AttributeBuilder T(int value) {
         this.stride = value;
         return this;
      }

      @Generated
      public Attribute.AttributeBuilder U(int value) {
         this.pointer = value;
         return this;
      }

      @Generated
      public Attribute.AttributeBuilder setGroup(AttributeSet attributeSet) {
         this.group = attributeSet;
         return this;
      }

      @Generated
      public Attribute.AttributeBuilder V(int value) {
         this.location = value;
         return this;
      }

      @Generated
      public Attribute build() {
         return new Attribute(this.size, this.type, this.path, this.shader, this.cachedLocation, this.stride, this.pointer, this.group, this.location);
      }

      @Generated
      @Override
      public String toString() {
         return "Attribute.AttributeBuilder(size="
            + this.size
            + ", type="
            + this.type
            + ", path="
            + this.path
            + ", shader="
            + this.shader
            + ", cachedLocation="
            + this.cachedLocation
            + ", stride="
            + this.stride
            + ", pointer="
            + this.pointer
            + ", group="
            + this.group
            + ", location="
            + this.location
            + ")";
      }
   }
}
