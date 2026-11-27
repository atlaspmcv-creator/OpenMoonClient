import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraft.util.EnumFacing;

public interface IVertexConsumer {
   VertexFormat getVertexFormat();

   void setQuadTint(int value);

   void setQuadOrientation(EnumFacing facing);

   void setQuadColored();

   void put(int value, float... floatValueArray);
}
