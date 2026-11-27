import org.lwjgl.opengl.GL30;

public class CoreVertexArray implements VertexArrayObject {
   private final int vertexArrayId = GL30.glGenVertexArrays();

   @Override
   public void bind() {
      GL30.glBindVertexArray(this.vertexArrayId);
   }

   @Override
   public void delete() {
      GL30.glDeleteVertexArrays(this.vertexArrayId);
   }
}
