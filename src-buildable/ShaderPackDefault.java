import java.io.InputStream;

public class ShaderPackDefault implements IShaderPack {
   @Override
   public void close() {
   }

   @Override
   public InputStream getResourceAsStream(String text) {
      return ShaderPackDefault.class.getResourceAsStream(text);
   }

   @Override
   public String getName() {
      return "(internal)";
   }

   @Override
   public boolean hasDirectory(String text) {
      return false;
   }
}
