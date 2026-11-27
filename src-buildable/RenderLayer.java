import net.minecraft.client.Minecraft;

public abstract class RenderLayer {
   protected static final Minecraft mc = Minecraft.getMinecraft();

   public abstract void renderLayer();

   public void prepareLayer() {
   }
}
