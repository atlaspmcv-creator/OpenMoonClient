import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import org.apache.commons.io.IOUtils;

public class FontLoader {
   private static final Gson gson = new GsonBuilder().setPrettyPrinting().create();
   private static final String fontPath = "/assets/minecraft/bit/";

   public static BitmapFontData loadFontData(String text) {
      InputStream inputStream = FontLoader.class.getResourceAsStream("/assets/minecraft/bit/" + text + ".json");
      if (inputStream == null) {
         throw new RuntimeException("Failed to load font file " + text);
      }

      try {
         return (BitmapFontData)gson.fromJson(IOUtils.toString(inputStream, StandardCharsets.UTF_8), BitmapFontData.class);
      } catch (IOException iOException) {
         throw new RuntimeException(iOException);
      }
   }
}
