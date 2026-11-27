import lombok.Generated;
import net.minecraft.tileentity.TileEntity;

public class TileEntityRenderEvent extends CancellableEvent {
   private final TileEntity tileEntity;

   @Generated
   public TileEntity getTileEntity() {
      return this.tileEntity;
   }

   @Generated
   public TileEntityRenderEvent(TileEntity tileEntity2) {
      this.tileEntity = tileEntity2;
   }
}
