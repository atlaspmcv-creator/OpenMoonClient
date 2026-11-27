import net.minecraft.client.renderer.vertex.VertexFormatElement;

public class SVertexAttrib {
   public int index;
   public int count;
   public VertexFormatElement.EnumType type;
   public int offset;

   public SVertexAttrib(int value, int value2, VertexFormatElement.EnumType enumType) {
      this.index = value;
      this.count = value2;
      this.type = enumType;
   }
}
