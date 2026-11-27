import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.net.URLConnection;
import java.util.Objects;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ResourceLocation;

class ResourcePackUrlConnection extends URLConnection {
   ResourcePackUrlConnection(<unrepresentable> var1, URL var2, ResourceLocation var3) {
      super.val$p_148612_0_ = var3;
      Objects.requireNonNull(var1);
      super(var2);
   }

   @Override
   public void connect() throws IOException {
   }

   @Override
   public InputStream getInputStream() throws IOException {
      return Minecraft.getMinecraft().getResourceManager().getResource(super.val$p_148612_0_).getInputStream();
   }
}
