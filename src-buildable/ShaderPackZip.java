import com.google.common.base.Joiner;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayDeque;
import java.util.Enumeration;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

public class ShaderPackZip implements IShaderPack {
   protected File bfw;
   protected ZipFile bfx;
   protected String bfy;

   public ShaderPackZip(String text, File file) {
      this.bfw = file;
      this.bfx = null;
      this.bfy = "";
   }

   @Override
   public void close() {
      if (this.bfx != null) {
         try {
            this.bfx.close();
         } catch (Exception exception) {
         }

         this.bfx = null;
      }
   }

   @Override
   public InputStream getResourceAsStream(String text) {
      try {
         if (this.bfx == null) {
            this.bfx = new ZipFile(this.bfw);
            this.bfy = this.detectBaseFolder(this.bfx);
         }

         String text2 = StrUtils.removePrefix(text, "/");
         if (text2.contains("..")) {
            text2 = this.resolveRelative(text2);
         }

         ZipEntry zipEntry = this.bfx.getEntry(this.bfy + text2);
         return zipEntry == null ? null : this.bfx.getInputStream(zipEntry);
      } catch (Exception exception) {
         return null;
      }
   }

   private String resolveRelative(String text) {
      ArrayDeque arrayDeque = new ArrayDeque();
      String[] textArray = OptiFineConfig.z(text, "/");

      for (String text2 : textArray) {
         if (text2.equals("..")) {
            if (arrayDeque.isEmpty()) {
               return "";
            }

            arrayDeque.removeLast();
         } else {
            arrayDeque.add(text2);
         }
      }

      return Joiner.on('/').join(arrayDeque);
   }

   private String detectBaseFolder(ZipFile zipFile) {
      ZipEntry zipEntry = zipFile.getEntry("shaders/");
      if (zipEntry == null || !zipEntry.isDirectory()) {
         Pattern pattern = Pattern.compile("([^/]+/)shaders/");
         Enumeration enumeration = zipFile.entries();

         while (enumeration.hasMoreElements()) {
            ZipEntry zipEntry2 = (ZipEntry)enumeration.nextElement();
            String text = zipEntry2.getName();
            Matcher matcher = pattern.matcher(text);
            if (matcher.matches()) {
               String text2 = matcher.group(1);
               if (text2 != null) {
                  if (text2.equals("shaders/")) {
                     return "";
                  }

                  return text2;
               }
            }
         }
      }

      return "";
   }

   @Override
   public boolean hasDirectory(String text) {
      try {
         if (this.bfx == null) {
            this.bfx = new ZipFile(this.bfw);
            this.bfy = this.detectBaseFolder(this.bfx);
         }

         String text2 = StrUtils.removePrefix(text, "/");
         ZipEntry zipEntry = this.bfx.getEntry(this.bfy + text2);
         return zipEntry != null;
      } catch (IOException iOException) {
         return false;
      }
   }

   @Override
   public String getName() {
      return this.bfw.getName();
   }
}
