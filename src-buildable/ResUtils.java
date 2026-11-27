import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Properties;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import net.minecraft.client.resources.AbstractResourcePack;
import net.minecraft.client.resources.DefaultResourcePack;
import net.minecraft.client.resources.IResourcePack;
import net.minecraft.util.ResourceLocation;

public class ResUtils {
   public static String[] collectFiles(String text, String text2) {
      return collectFiles(new String[]{text}, new String[]{text2});
   }

   public static String[] collectFiles(String[] textArray, String[] textArray2) {
      LinkedHashSet linkedHashSet = new LinkedHashSet();
      IResourcePack[] iResourcePackArray = OptiFineConfig.awy();

      for (IResourcePack iResourcePack : iResourcePackArray) {
         String[] textArray3 = collectFiles(iResourcePack, textArray, textArray2, null);
         linkedHashSet.addAll(Arrays.asList(textArray3));
      }

      return (String[])linkedHashSet.toArray(new String[0]);
   }

   public static String[] collectFiles(IResourcePack iResourcePack, String text, String text2, String[] textArray) {
      return collectFiles(iResourcePack, new String[]{text}, new String[]{text2}, textArray);
   }

   public static String[] collectFiles(IResourcePack iResourcePack, String[] textArray, String[] textArray2) {
      return collectFiles(iResourcePack, textArray, textArray2, null);
   }

   public static String[] collectFiles(IResourcePack iResourcePack, String[] textArray, String[] textArray2, String[] textArray3) {
      if (iResourcePack instanceof DefaultResourcePack) {
         return collectFilesFixed(iResourcePack, textArray3);
      }

      if (iResourcePack instanceof AbstractResourcePack abstractResourcePack) {
         File file = abstractResourcePack.resourcePackFile;
         if (file == null) {
            return new String[0];
         }

         if (file.isDirectory()) {
            return collectFilesFolder(file, "", textArray, textArray2);
         }

         if (file.isFile()) {
            return collectFilesFromZip(file, textArray, textArray2);
         }

         OptiFineConfig.warn("Unknown resource pack file: " + file);
         return new String[0];
      } else {
         OptiFineConfig.warn("Unknown resource pack type: " + iResourcePack);
         return new String[0];
      }
   }

   private static String[] collectFilesFixed(IResourcePack iResourcePack, String[] textArray) {
      if (textArray == null) {
         return new String[0];
      }

      ArrayList list = new ArrayList();

      for (String text : textArray) {
         ResourceLocation location = new ResourceLocation(text);
         if (iResourcePack.resourceExists(location)) {
            list.add(text);
         }
      }

      return (String[])list.toArray(new String[0]);
   }

   private static String[] collectFilesFolder(File file, String text, String[] textArray, String[] textArray2) {
      ArrayList list = new ArrayList();
      String text2 = "assets/minecraft/";
      File[] fileArray = file.listFiles();
      if (fileArray == null) {
         return new String[0];
      }

      for (File file2 : fileArray) {
         if (file2.isFile()) {
            String text3 = text + file2.getName();
            if (text3.startsWith(text2)) {
               text3 = text3.substring(text2.length());
               if (StrUtils.startsWith(text3, textArray) && StrUtils.endsWith(text3, textArray2)) {
                  list.add(text3);
               }
            }
         } else if (file2.isDirectory()) {
            String text4 = text + file2.getName() + "/";
            String[] textArray3 = collectFilesFolder(file2, text4, textArray, textArray2);
            list.addAll(Arrays.asList(textArray3));
         }
      }

      return (String[])list.toArray(new String[0]);
   }

   private static String[] collectFilesFromZip(File file, String[] textArray, String[] textArray2) {
      ArrayList list = new ArrayList();
      String text = "assets/minecraft/";

      try {
         ZipFile zipFile = new ZipFile(file);
         Enumeration enumeration = zipFile.entries();

         while (enumeration.hasMoreElements()) {
            ZipEntry zipEntry = (ZipEntry)enumeration.nextElement();
            String text2 = zipEntry.getName();
            if (text2.startsWith(text)) {
               text2 = text2.substring(text.length());
               if (StrUtils.startsWith(text2, textArray) && StrUtils.endsWith(text2, textArray2)) {
                  list.add(text2);
               }
            }
         }

         zipFile.close();
         return (String[])list.toArray(new String[0]);
      } catch (IOException iOException) {
         iOException.printStackTrace();
         return new String[0];
      }
   }

   private static boolean isLowercase(String text) {
      return text.equals(text.toLowerCase(Locale.ROOT));
   }

   public static Properties readProperties(String text, String text2) {
      ResourceLocation location = new ResourceLocation(text);

      try {
         InputStream inputStream = OptiFineConfig.getResourceStream(location);
         if (inputStream == null) {
            return null;
         }

         PropertiesOrdered propertiesOrdered = new PropertiesOrdered();
         propertiesOrdered.load(inputStream);
         inputStream.close();
         OptiFineConfig.dbg(text2 + ": Loading " + text);
         return propertiesOrdered;
      } catch (FileNotFoundException fileNotFoundException) {
         return null;
      } catch (IOException iOException) {
         OptiFineConfig.warn(text2 + ": Error reading " + text);
         return null;
      }
   }

   public static Properties readProperties(InputStream inputStream, String text) {
      if (inputStream == null) {
         return null;
      }

      try {
         PropertiesOrdered propertiesOrdered = new PropertiesOrdered();
         propertiesOrdered.load(inputStream);
         inputStream.close();
         return propertiesOrdered;
      } catch (IOException iOException) {
         return null;
      }
   }
}
