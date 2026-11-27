import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import org.tinylog.Logger;
import org.tinylog.TaggedLogger;

public class CookieFileParser {
   private static final TaggedLogger logger = Logger.tag("cookies/parser");

   public static CookieData parse(File file) {
      try {
         CookieData cookieData = new CookieData();
         String text = Files.readString(file.toPath());
         String[] textArray = text.split("\n");

         for (String text2 : textArray) {
            String[] textArray2 = text2.split("\t");
            if (textArray2.length != 7) {
               logger.error("The cookie file provided has an unsupported format!");
               return null;
            }

            String text3 = textArray2[5].replaceAll("\n", "");
            String text4 = textArray2[6].replace("\r", "").replace("\n", "");
            cookieData.getCookies().put(text3, text4);
         }

         return cookieData;
      } catch (IOException iOException) {
         logger.error(iOException, "Failed to parse cookie alt file");
         return null;
      }
   }
}
