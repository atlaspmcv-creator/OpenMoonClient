import com.google.common.base.Splitter;
import com.google.common.collect.Iterables;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.regex.Pattern;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.resources.IResourcePack;
import net.minecraft.util.ResourceLocation;
import org.apache.commons.io.IOUtils;

public class Lang {
   private static final Splitter splitter = Splitter.on('=').limit(2);
   private static final Pattern pattern = Pattern.compile("%(\\d+\\$)?[\\d.]*[df]");

   public static void resourcesReloaded() {
      Map map = I18n.Xi();
      ArrayList list = new ArrayList();
      String text = "optifine/lang/";
      String text2 = "en_US";
      String text3 = ".lang";
      list.add(text + text2 + text3);
      if (!OptiFineConfig.axq().language.equals(text2)) {
         list.add(text + OptiFineConfig.axq().language + text3);
      }

      String[] textArray = (String[])list.toArray(new String[0]);
      loadResources(OptiFineConfig.getDefaultResourcePack(), textArray, map);
      IResourcePack[] iResourcePackArray = OptiFineConfig.awy();

      for (IResourcePack iResourcePack : iResourcePackArray) {
         loadResources(iResourcePack, textArray, map);
      }
   }

   private static void loadResources(IResourcePack iResourcePack, String[] textArray, Map map) {
      try {
         for (String text : textArray) {
            ResourceLocation location = new ResourceLocation(text);
            if (iResourcePack.resourceExists(location)) {
               InputStream inputStream = iResourcePack.getInputStream(location);
               if (inputStream != null) {
                  loadLocaleData(inputStream, map);
               }
            }
         }
      } catch (IOException iOException) {
         iOException.printStackTrace();
      }
   }

   public static void loadLocaleData(InputStream inputStream, Map map) throws IOException {
      Iterator iterator = IOUtils.readLines(inputStream, StandardCharsets.UTF_8).iterator();
      inputStream.close();

      while (iterator.hasNext()) {
         String text = (String)iterator.next();
         if (!text.isEmpty() && text.charAt(0) != '#') {
            String[] textArray = (String[])Iterables.toArray(splitter.split(text), String.class);
            if (textArray.length == 2) {
               String text2 = textArray[0];
               String text3 = pattern.matcher(textArray[1]).replaceAll("%$1s");
               map.put(text2, text3);
            }
         }
      }
   }

   public static String get(String text) {
      return I18n.format(text);
   }

   public static String get(String text, String text2) {
      String text3 = I18n.format(text);
      return text3 != null && !text3.equals(text) ? text3 : text2;
   }

   public static String getOn() {
      return I18n.format("options.on");
   }

   public static String getOff() {
      return I18n.format("options.off");
   }

   public static String getFast() {
      return I18n.format("options.graphics.fast");
   }

   public static String getFancy() {
      return I18n.format("options.graphics.fancy");
   }

   public static String getDefault() {
      return I18n.format("generator.default");
   }
}
