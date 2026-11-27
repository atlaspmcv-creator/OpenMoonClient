public interface VertexArrayObject {
   static VertexArrayObject create() {
      return RenderBackendFactory.getBackend().createVertexArray();
   }

   void bind();

   void delete();
}
