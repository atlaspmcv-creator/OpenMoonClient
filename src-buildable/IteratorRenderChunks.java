import java.util.Iterator;
import net.minecraft.client.renderer.ViewFrustum;
import net.minecraft.client.renderer.chunk.RenderChunk;
import net.minecraft.util.BlockPos;

public class IteratorRenderChunks implements Iterator<RenderChunk> {
   private final ViewFrustum viewFrustum;
   private final Iterator3d Iterator3d;
   private final BlockPosM posBlock = new BlockPosM(0, 0, 0);

   public IteratorRenderChunks(ViewFrustum viewFrustum2, BlockPos pos, BlockPos pos2, int value, int value2) {
      this.viewFrustum = viewFrustum2;
      this.Iterator3d = new Iterator3d(pos, pos2, value, value2);
   }

   @Override
   public boolean hasNext() {
      return this.Iterator3d.hasNext();
   }

   public RenderChunk next() {
      BlockPos pos = this.Iterator3d.next();
      this.posBlock.setXyz(pos.getX() << 4, pos.getY() << 4, pos.getZ() << 4);
      return this.viewFrustum.getRenderChunk(this.posBlock);
   }

   @Override
   public void remove() {
      throw new RuntimeException("Not implemented");
   }
}
