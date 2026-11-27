import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import lombok.Generated;
import org.tinylog.Logger;
import org.tinylog.TaggedLogger;

public class AttributeSet {
   private static final TaggedLogger ATTRIBUTE_LOGGER = Logger.tag("attributes/link");
   private static final String ATTRIBUTE_DATA_LOCATION = "/engine/attributes/";
   private final String data;
   private final ShaderProgram shader;
   private final List<Attribute> attributes = new ArrayList<>();
   private final String path;

   public void load() {
      String text = "/engine/attributes/" + this.data + ".attr";
      InputStream inputStream = this.getClass().getResourceAsStream(text);
      if (inputStream == null) {
         ATTRIBUTE_LOGGER.error("Unable to find attribute file {} in the engine package", new Object[]{text});
      } else {
         AttributeData attributeData = AttributeParser.parse(inputStream, AttributeData.class);
         if (attributeData == null) {
            ATTRIBUTE_LOGGER.error("Unable to parse attribute file {}", new Object[]{text});
         } else {
            for (AttributeDataPart attributeDataPart : attributeData.getData()) {
               this.attributes.add(Attribute.builder().setPath(attributeDataPart.name()).R(attributeDataPart.size()).setType(attributeDataPart.getDataType()).build());
            }

            int value = this.stride();
            int value2 = 0;

            for (Attribute attribute : this.attributes) {
               attribute.group(this);
               attribute.path(attribute.path());
               attribute.shader(this.shader);
               attribute.O(value);
               attribute.P(value2);
               attribute.link();
               value2 += attribute.size() * attribute.getType().bytes();
            }
         }
      }
   }

   public void R(boolean flag) {
      for (Attribute attribute : this.attributes) {
         attribute.Q(flag);
      }
   }

   public void enable() {
      for (Attribute attribute : this.attributes) {
         attribute.enable();
      }
   }

   public void disable() {
      for (Attribute attribute : this.attributes) {
         attribute.disable();
      }
   }

   private int stride() {
      int value = 0;

      for (Attribute attribute : this.attributes) {
         value += attribute.size() * attribute.getType().bytes();
      }

      return value;
   }

   @Generated
   AttributeSet(String text, ShaderProgram shaderProgram, String text2) {
      this.data = text;
      this.shader = shaderProgram;
      this.path = text2;
   }

   @Generated
   public static AttributeSet.AttributeSetBuilder builder() {
      return new AttributeSet.AttributeSetBuilder();
   }

   @Generated
   public String getData() {
      return this.data;
   }

   @Generated
   public ShaderProgram getShader() {
      return this.shader;
   }

   @Generated
   public List<Attribute> getAttributes() {
      return this.attributes;
   }

   @Generated
   public String path() {
      return this.path;
   }

   @Generated
   public static class AttributeSetBuilder {
      @Generated
      private String data;
      @Generated
      private ShaderProgram shader;
      @Generated
      private String path;

      @Generated
      AttributeSetBuilder() {
      }

      @Generated
      public AttributeSet.AttributeSetBuilder setData(String text) {
         this.data = text;
         return this;
      }

      @Generated
      public AttributeSet.AttributeSetBuilder setShader(ShaderProgram shaderProgram) {
         this.shader = shaderProgram;
         return this;
      }

      @Generated
      public AttributeSet.AttributeSetBuilder setPath(String text) {
         this.path = text;
         return this;
      }

      @Generated
      public AttributeSet build() {
         return new AttributeSet(this.data, this.shader, this.path);
      }

      @Generated
      @Override
      public String toString() {
         return "AttributeSet.AttributeSetBuilder(data=" + this.data + ", shader=" + this.shader + ", path=" + this.path + ")";
      }
   }
}
