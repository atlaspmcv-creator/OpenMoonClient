import java.io.InputStream;

public class ShaderPackNone implements IShaderPack {
   @Override
   public void close() {
   }

   @Override
   public InputStream getResourceAsStream(String text) {
      return null;
   }

   @Override
   public boolean hasDirectory(String text) {
      return false;
   }

   @Override
   public String getName() {
      return "OFF";
   }
}
