import java.util.List;
import lombok.Generated;
import org.tinylog.Logger;
import org.tinylog.TaggedLogger;

public class AttributeConverter<T> {
   private static final TaggedLogger ATTRIBUTE_LOGGER = Logger.tag("attributes/converter");
   private final AttributeFile<T> file;

   public T up() {
      try {
         AttributeTokenizer attributeTokenizer = new AttributeTokenizer<>(this.file);
         List list = attributeTokenizer.tokenize();
         AttributeCompiler attributeCompiler = new AttributeCompiler<>(list, this.file.result());
         return (T)attributeCompiler.compile();
      } catch (Exception exception) {
         ATTRIBUTE_LOGGER.error("Failed to convert attributes file {}", new Object[]{exception});
         return null;
      }
   }

   @Generated
   public AttributeConverter(AttributeFile<T> attributeFile) {
      this.file = attributeFile;
   }
}
