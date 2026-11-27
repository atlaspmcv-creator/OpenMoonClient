public interface DrawCommand {
   int VERTEX_COUNT = 4;

   int writeVertices(VertexWriter vertexWriter, float floatValue, float floatValue2);

   int bufferSize();
}
