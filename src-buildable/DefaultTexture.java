import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.client.resources.IResourceManager;

public class DefaultTexture extends AbstractTexture {
   public DefaultTexture() {
      this.loadTexture(null);
   }

   public void loadTexture(IResourceManager iResourceManager) {
      int[] valueArray = ShadersTex.createAIntImage(1, -1);
      ShadersTex.setupTexture(this.VL(), valueArray, 1, 1, false, false);
   }
}
