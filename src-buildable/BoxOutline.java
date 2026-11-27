import lombok.Generated;
import net.minecraft.util.AxisAlignedBB;

public class BoxOutline implements DrawCommand {
   private final AxisAlignedBB boundingBox;
   private final int outlineColor;

   @Override
   public int writeVertices(VertexWriter vertexWriter, float floatValue, float floatValue2) {
      double doubleValue = this.boundingBox.minX;
      double doubleValue2 = this.boundingBox.maxX;
      double doubleValue3 = this.boundingBox.minY;
      double doubleValue4 = this.boundingBox.maxY;
      double doubleValue5 = this.boundingBox.minZ;
      double doubleValue6 = this.boundingBox.maxZ;
      vertexWriter.position3d(doubleValue, doubleValue3, doubleValue5).pushColor(this.outlineColor);
      vertexWriter.position3d(doubleValue, doubleValue4, doubleValue5).pushColor(this.outlineColor);
      vertexWriter.position3d(doubleValue2, doubleValue3, doubleValue5).pushColor(this.outlineColor);
      vertexWriter.position3d(doubleValue2, doubleValue4, doubleValue5).pushColor(this.outlineColor);
      vertexWriter.position3d(doubleValue2, doubleValue3, doubleValue6).pushColor(this.outlineColor);
      vertexWriter.position3d(doubleValue2, doubleValue4, doubleValue6).pushColor(this.outlineColor);
      vertexWriter.position3d(doubleValue, doubleValue3, doubleValue6).pushColor(this.outlineColor);
      vertexWriter.position3d(doubleValue, doubleValue4, doubleValue6).pushColor(this.outlineColor);
      vertexWriter.position3d(doubleValue2, doubleValue4, doubleValue5).pushColor(this.outlineColor);
      vertexWriter.position3d(doubleValue2, doubleValue3, doubleValue5).pushColor(this.outlineColor);
      vertexWriter.position3d(doubleValue, doubleValue4, doubleValue5).pushColor(this.outlineColor);
      vertexWriter.position3d(doubleValue, doubleValue3, doubleValue5).pushColor(this.outlineColor);
      vertexWriter.position3d(doubleValue, doubleValue4, doubleValue6).pushColor(this.outlineColor);
      vertexWriter.position3d(doubleValue, doubleValue3, doubleValue6).pushColor(this.outlineColor);
      vertexWriter.position3d(doubleValue2, doubleValue4, doubleValue6).pushColor(this.outlineColor);
      vertexWriter.position3d(doubleValue2, doubleValue3, doubleValue6).pushColor(this.outlineColor);
      vertexWriter.position3d(doubleValue, doubleValue4, doubleValue5).pushColor(this.outlineColor);
      vertexWriter.position3d(doubleValue2, doubleValue4, doubleValue5).pushColor(this.outlineColor);
      vertexWriter.position3d(doubleValue2, doubleValue4, doubleValue6).pushColor(this.outlineColor);
      vertexWriter.position3d(doubleValue, doubleValue4, doubleValue6).pushColor(this.outlineColor);
      vertexWriter.position3d(doubleValue, doubleValue4, doubleValue5).pushColor(this.outlineColor);
      vertexWriter.position3d(doubleValue, doubleValue4, doubleValue6).pushColor(this.outlineColor);
      vertexWriter.position3d(doubleValue2, doubleValue4, doubleValue6).pushColor(this.outlineColor);
      vertexWriter.position3d(doubleValue2, doubleValue4, doubleValue5).pushColor(this.outlineColor);
      vertexWriter.position3d(doubleValue, doubleValue3, doubleValue5).pushColor(this.outlineColor);
      vertexWriter.position3d(doubleValue2, doubleValue3, doubleValue5).pushColor(this.outlineColor);
      vertexWriter.position3d(doubleValue2, doubleValue3, doubleValue6).pushColor(this.outlineColor);
      vertexWriter.position3d(doubleValue, doubleValue3, doubleValue6).pushColor(this.outlineColor);
      vertexWriter.position3d(doubleValue, doubleValue3, doubleValue5).pushColor(this.outlineColor);
      vertexWriter.position3d(doubleValue, doubleValue3, doubleValue6).pushColor(this.outlineColor);
      vertexWriter.position3d(doubleValue2, doubleValue3, doubleValue6).pushColor(this.outlineColor);
      vertexWriter.position3d(doubleValue2, doubleValue3, doubleValue5).pushColor(this.outlineColor);
      vertexWriter.position3d(doubleValue, doubleValue3, doubleValue5).pushColor(this.outlineColor);
      vertexWriter.position3d(doubleValue, doubleValue4, doubleValue5).pushColor(this.outlineColor);
      vertexWriter.position3d(doubleValue, doubleValue3, doubleValue6).pushColor(this.outlineColor);
      vertexWriter.position3d(doubleValue, doubleValue4, doubleValue6).pushColor(this.outlineColor);
      vertexWriter.position3d(doubleValue2, doubleValue3, doubleValue6).pushColor(this.outlineColor);
      vertexWriter.position3d(doubleValue2, doubleValue4, doubleValue6).pushColor(this.outlineColor);
      vertexWriter.position3d(doubleValue2, doubleValue3, doubleValue5).pushColor(this.outlineColor);
      vertexWriter.position3d(doubleValue2, doubleValue4, doubleValue5).pushColor(this.outlineColor);
      vertexWriter.position3d(doubleValue, doubleValue4, doubleValue6).pushColor(this.outlineColor);
      vertexWriter.position3d(doubleValue, doubleValue3, doubleValue6).pushColor(this.outlineColor);
      vertexWriter.position3d(doubleValue, doubleValue4, doubleValue5).pushColor(this.outlineColor);
      vertexWriter.position3d(doubleValue, doubleValue3, doubleValue5).pushColor(this.outlineColor);
      vertexWriter.position3d(doubleValue2, doubleValue4, doubleValue5).pushColor(this.outlineColor);
      vertexWriter.position3d(doubleValue2, doubleValue3, doubleValue5).pushColor(this.outlineColor);
      vertexWriter.position3d(doubleValue2, doubleValue4, doubleValue6).pushColor(this.outlineColor);
      vertexWriter.position3d(doubleValue2, doubleValue3, doubleValue6).pushColor(this.outlineColor);
      return 48;
   }

   @Override
   public int bufferSize() {
      return 1344;
   }

   @Generated
   public AxisAlignedBB getBoundingBox() {
      return this.boundingBox;
   }

   @Generated
   public int color() {
      return this.outlineColor;
   }

   @Generated
   private BoxOutline(AxisAlignedBB box, int value) {
      this.boundingBox = box;
      this.outlineColor = value;
   }

   @Generated
   public static BoxOutline create(AxisAlignedBB box, int value) {
      return new BoxOutline(box, value);
   }
}
