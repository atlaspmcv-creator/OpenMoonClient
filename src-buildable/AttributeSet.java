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

   public void uh() {
      String text = "/engine/attributes/" + this.data + ".attr";
      InputStream inputStream = this.getClass().getResourceAsStream(text);
      if (inputStream == null) {
         ATTRIBUTE_LOGGER.error("Unable to find attribute file {} in the engine package", new Object[]{text});
      } else {
         AttributeData attributeData = AttributeParser.parse(inputStream, AttributeData.class);
         if (attributeData == null) {
            ATTRIBUTE_LOGGER.error("Unable to parse attribute file {}", new Object[]{text});
         } else {
            for (AttributeDataPart attributeDataPart : attributeData.ue()) {
               this.attributes.add(Attribute.tV().az(attributeDataPart.name()).R(attributeDataPart.size()).a(attributeDataPart.ug()).ud());
            }

            int value = this.uk();
            int value2 = 0;

            for (Attribute attribute : this.attributes) {
               attribute.a(this);
               attribute.ay(attribute.path());
               attribute.b(this.shader);
               attribute.O(value);
               attribute.P(value2);
               attribute.tU();
               value2 += attribute.size() * attribute.tW().bytes();
            }
         }
      }
   }

   public void R(boolean flag) {
      for (Attribute attribute : this.attributes) {
         attribute.Q(flag);
      }
   }

   public void ui() {
      for (Attribute attribute : this.attributes) {
         attribute.dW();
      }
   }

   public void uj() {
      for (Attribute attribute : this.attributes) {
         attribute.disable();
      }
   }

   private int uk() {
      int value = 0;

      for (Attribute attribute : this.attributes) {
         value += attribute.size() * attribute.tW().bytes();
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
   public static AttributeSet.AttributeSetBuilder ul() {
      return new AttributeSet.AttributeSetBuilder();
   }

   @Generated
   public String um() {
      return this.data;
   }

   @Generated
   public ShaderProgram tX() {
      return this.shader;
   }

   @Generated
   public List<Attribute> un() {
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
      public AttributeSet.AttributeSetBuilder aC(String text) {
         this.data = text;
         return this;
      }

      @Generated
      public AttributeSet.AttributeSetBuilder d(ShaderProgram shaderProgram) {
         this.shader = shaderProgram;
         return this;
      }

      @Generated
      public AttributeSet.AttributeSetBuilder aD(String text) {
         this.path = text;
         return this;
      }

      @Generated
      public AttributeSet uo() {
         return new AttributeSet(this.data, this.shader, this.path);
      }

      @Generated
      @Override
      public String toString() {
         return "AttributeSet.AttributeSetBuilder(data=" + this.data + ", shader=" + this.shader + ", path=" + this.path + ")";
      }
   }
}
