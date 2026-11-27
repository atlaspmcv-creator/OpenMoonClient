import net.minecraft.entity.Entity;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityChest;
import net.minecraft.tileentity.TileEntityEnderChest;
import org.lwjgl.util.vector.m;

public class Esp2DBox extends Esp2DElement {
   private final StorageEsp storageEsp;

   public Esp2DBox(ESP eSP, StorageEsp storageEsp2) {
      super(eSP);
      this.storageEsp = storageEsp2;
   }

   @Override
   public void render(Entity entity) {
      m m = entity.acw();
      float floatValue = m.x;
      float floatValue2 = m.y;
      float floatValue3 = m.z;
      float floatValue4 = m.yG;
      float floatValue5 = floatValue3 - floatValue;
      float floatValue6 = floatValue4 - floatValue2;
      int value = java.awt.Color.BLACK.getRGB();
      int value2 = this.getEsp().ln().getValue();
      if (this.getEsp().lo().getValue()) {
         this.rectTask.a(Rect.b(floatValue + 1.0F, floatValue2 + 1.0F, floatValue5 - 2.0F, floatValue6 - 2.0F, Integer.MIN_VALUE));
      }

      if (this.getEsp().lp().getValue()) {
         float floatValue7 = (floatValue3 - floatValue) / this.getEsp().lq().getValue();
         float floatValue8 = this.getEsp().lr().getValue() ? (floatValue4 - floatValue2) / this.getEsp().lq().getValue() : floatValue7;
         this.rectTask.a(Rect.b(floatValue, floatValue2, floatValue7, 1.5F, value));
         this.rectTask.a(Rect.b(floatValue, floatValue2, 1.5F, floatValue8, value));
         this.rectTask.a(Rect.b(floatValue3 - floatValue7, floatValue2, floatValue7, 1.5F, value));
         this.rectTask.a(Rect.b(floatValue3 - 1.5F, floatValue2, 1.5F, floatValue8, value));
         this.rectTask.a(Rect.b(floatValue, floatValue4 - 1.5F, floatValue7, 1.5F, value));
         this.rectTask.a(Rect.b(floatValue, floatValue4 - floatValue8, 1.5F, floatValue8, value));
         this.rectTask.a(Rect.b(floatValue3 - floatValue7, floatValue4 - 1.5F, floatValue7, 1.5F, value));
         this.rectTask.a(Rect.b(floatValue3 - 1.5F, floatValue4 - floatValue8, 1.5F, floatValue8, value));
         this.rectTask.a(Rect.b(floatValue + 0.5F, floatValue2 + 0.5F, floatValue7 - 1.0F, 0.5F, value2));
         this.rectTask.a(Rect.b(floatValue + 0.5F, floatValue2 + 0.5F, 0.5F, floatValue8 - 1.0F, value2));
         this.rectTask.a(Rect.b(floatValue3 - floatValue7 + 0.5F, floatValue2 + 0.5F, floatValue7 - 1.0F, 0.5F, value2));
         this.rectTask.a(Rect.b(floatValue3 - 1.0F, floatValue2 + 0.5F, 0.5F, floatValue8 - 1.0F, value2));
         this.rectTask.a(Rect.b(floatValue + 0.5F, floatValue4 - 1.0F, floatValue7 - 1.0F, 0.5F, value2));
         this.rectTask.a(Rect.b(floatValue + 0.5F, floatValue4 - floatValue8 + 0.5F, 0.5F, floatValue8 - 1.0F, value2));
         this.rectTask.a(Rect.b(floatValue3 - floatValue7 + 0.5F, floatValue4 - 1.0F, floatValue7 - 1.0F, 0.5F, value2));
         this.rectTask.a(Rect.b(floatValue3 - 1.0F, floatValue4 - floatValue8 + 0.5F, 0.5F, floatValue8 - 1.0F, value2));
      } else {
         this.rectTask.a(BorderRect.create(floatValue, floatValue2, floatValue3, floatValue4, value, value2));
      }
   }

   public void renderTileEntity(TileEntity tileEntity) {
      m m = tileEntity.acw();
      float floatValue = m.x;
      float floatValue2 = m.y;
      float floatValue3 = m.z;
      float floatValue4 = m.yG;
      float floatValue5 = floatValue3 - floatValue;
      float floatValue6 = floatValue4 - floatValue2;
      int value = java.awt.Color.BLACK.getRGB();
      int value2 = this.getBoxColor(tileEntity);
      if (this.storageEsp.lo().getValue()) {
         this.rectTask.a(Rect.b(floatValue + 1.0F, floatValue2 + 1.0F, floatValue5 - 2.0F, floatValue6 - 2.0F, Integer.MIN_VALUE));
      }

      if (this.storageEsp.lp().getValue()) {
         float floatValue7 = (floatValue3 - floatValue) / this.storageEsp.lq().getValue();
         float floatValue8 = this.storageEsp.lr().getValue() ? (floatValue4 - floatValue2) / this.storageEsp.lq().getValue() : floatValue7;
         this.rectTask.a(Rect.b(floatValue, floatValue2, floatValue7, 1.5F, value));
         this.rectTask.a(Rect.b(floatValue, floatValue2, 1.5F, floatValue8, value));
         this.rectTask.a(Rect.b(floatValue3 - floatValue7, floatValue2, floatValue7, 1.5F, value));
         this.rectTask.a(Rect.b(floatValue3 - 1.5F, floatValue2, 1.5F, floatValue8, value));
         this.rectTask.a(Rect.b(floatValue, floatValue4 - 1.5F, floatValue7, 1.5F, value));
         this.rectTask.a(Rect.b(floatValue, floatValue4 - floatValue8, 1.5F, floatValue8, value));
         this.rectTask.a(Rect.b(floatValue3 - floatValue7, floatValue4 - 1.5F, floatValue7, 1.5F, value));
         this.rectTask.a(Rect.b(floatValue3 - 1.5F, floatValue4 - floatValue8, 1.5F, floatValue8, value));
         this.rectTask.a(Rect.b(floatValue + 0.5F, floatValue2 + 0.5F, floatValue7 - 1.0F, 0.5F, value2));
         this.rectTask.a(Rect.b(floatValue + 0.5F, floatValue2 + 0.5F, 0.5F, floatValue8 - 1.0F, value2));
         this.rectTask.a(Rect.b(floatValue3 - floatValue7 + 0.5F, floatValue2 + 0.5F, floatValue7 - 1.0F, 0.5F, value2));
         this.rectTask.a(Rect.b(floatValue3 - 1.0F, floatValue2 + 0.5F, 0.5F, floatValue8 - 1.0F, value2));
         this.rectTask.a(Rect.b(floatValue + 0.5F, floatValue4 - 1.0F, floatValue7 - 1.0F, 0.5F, value2));
         this.rectTask.a(Rect.b(floatValue + 0.5F, floatValue4 - floatValue8 + 0.5F, 0.5F, floatValue8 - 1.0F, value2));
         this.rectTask.a(Rect.b(floatValue3 - floatValue7 + 0.5F, floatValue4 - 1.0F, floatValue7 - 1.0F, 0.5F, value2));
         this.rectTask.a(Rect.b(floatValue3 - 1.0F, floatValue4 - floatValue8 + 0.5F, 0.5F, floatValue8 - 1.0F, value2));
      } else {
         this.rectTask.a(BorderRect.create(floatValue, floatValue2, floatValue3, floatValue4, value, value2));
      }
   }

   @Override
   public boolean shouldRender(Entity entity) {
      return this.getEsp().lm().getValue();
   }

   public int getBoxColor(TileEntity tileEntity) {
      if (tileEntity instanceof TileEntityChest tileEntityChest) {
         return tileEntityChest.getChestType() == 1 ? this.storageEsp.oS().getValue() : this.storageEsp.oR().getValue();
      } else {
         return tileEntity instanceof TileEntityEnderChest ? this.storageEsp.oT().getValue() : -1;
      }
   }
}
