import lombok.Generated;
import org.lwjgl.opengl.o;

public class VertexBuffer {
   private final int KC = o.glGenBuffers();

   public void aw(int value) {
      o.glBindBuffer(value, this.KC);
   }

   public void a(int value, long longValue, int value2) {
      o.glBufferData(value, longValue, value2);
   }

   public void a(int value, long longValue, VertexWriter vertexWriter) {
      o.nglBufferSubData(value, longValue, vertexWriter.oq, vertexWriter.Ef);
   }

   public void rV() {
      o.glDeleteBuffers(this.KC);
   }

   @Generated
   public int sH() {
      return this.KC;
   }
}
