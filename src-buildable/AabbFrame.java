import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.culling.ICamera;
import net.minecraft.util.AxisAlignedBB;

public class AabbFrame extends AxisAlignedBB {
   private int frameCount = -1;
   private boolean inFrustumFully = false;

   public AabbFrame(double doubleValue, double doubleValue2, double doubleValue3, double doubleValue4, double doubleValue5, double doubleValue6) {
      super(doubleValue, doubleValue2, doubleValue3, doubleValue4, doubleValue5, doubleValue6);
   }

   public boolean isBoundingBoxInFrustumFully(ICamera iCamera, int value) {
      if (this.frameCount != value) {
         this.inFrustumFully = iCamera instanceof Frustum && ((Frustum)iCamera).c(this.minX, this.minY, this.minZ, this.maxX, this.maxY, this.maxZ);
         this.frameCount = value;
      }

      return this.inFrustumFully;
   }
}
