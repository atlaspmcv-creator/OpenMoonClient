import lombok.Generated;
import org.lwjgl.opengl.o;

public class VertexBuffer {
   private final int KC = o.glGenBuffers();

   public void bind(int value) {
      o.glBindBuffer(value, this.KC);
   }

   public void allocate(int value, long longValue, int value2) {
      o.glBufferData(value, longValue, value2);
   }

   public void upload(int value, long longValue, VertexWriter vertexWriter) {
      o.nglBufferSubData(value, longValue, vertexWriter.offset, vertexWriter.pointer);
   }

   public void dispose() {
      o.glDeleteBuffers(this.KC);
   }

   @Generated
   public int getBufferId() {
      return this.KC;
   }
}
