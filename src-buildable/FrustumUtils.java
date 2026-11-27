import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.entity.Entity;
import net.minecraft.util.AxisAlignedBB;

public class FrustumUtils {
   private static final Frustum frustum = new Frustum();

   public static boolean isEntityVisible(Entity entity) {
      return isBoundingBoxVisible(entity.getEntityBoundingBox()) || entity.ignoreFrustumCheck;
   }

   public static boolean isBoundingBoxVisible(AxisAlignedBB box) {
      return getFrustum().isBoundingBoxInFrustum(box);
   }

   public static Frustum getFrustum() {
      Entity entity = Minecraft.getMinecraft().getRenderViewEntity();
      frustum.setPosition(entity.posX, entity.posY, entity.posZ);
      return frustum;
   }
}
