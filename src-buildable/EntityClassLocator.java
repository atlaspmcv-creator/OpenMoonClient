import net.minecraft.util.ResourceLocation;

public class EntityClassLocator implements IObjectLocator {
   @Override
   public Object getObject(ResourceLocation location) {
      return EntityUtils.getEntityClassByName(location.getResourcePath());
   }
}
