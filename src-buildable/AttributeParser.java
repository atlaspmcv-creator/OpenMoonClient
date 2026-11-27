import java.io.IOException;
import java.io.InputStream;

public class AttributeParser {
   public static <T> T parse(InputStream inputStream, Class<T> clazz) {
      try {
         String text = new String(inputStream.readAllBytes());
         return parse(text, clazz);
      } catch (IOException iOException) {
         throw new RuntimeException(iOException);
      }
   }

   public static <T> T parse(String text, Class<T> clazz) {
      return new AttributeConverter<>(new AttributeFile<>(text, clazz)).up();
   }
}
