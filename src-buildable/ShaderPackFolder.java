import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;

public class ShaderPackFolder implements IShaderPack {
   protected File bfw;

   public ShaderPackFolder(String text, File file) {
      this.bfw = file;
   }

   @Override
   public void close() {
   }

   @Override
   public InputStream getResourceAsStream(String text) {
      try {
         String text2 = StrUtils.removePrefixSuffix(text, "/", "/");
         File file = new File(this.bfw, text2);
         return !file.exists() ? null : new BufferedInputStream(new FileInputStream(file));
      } catch (Exception exception) {
         return null;
      }
   }

   @Override
   public boolean hasDirectory(String text) {
      File file = new File(this.bfw, text.substring(1));
      return file.exists() && file.isDirectory();
   }

   @Override
   public String getName() {
      return this.bfw.getName();
   }
}
