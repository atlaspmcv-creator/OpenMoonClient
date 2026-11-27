import java.io.InputStream;

public interface IShaderPack {
   String getName();

   InputStream getResourceAsStream(String text);

   boolean hasDirectory(String text);

   void close();
}
