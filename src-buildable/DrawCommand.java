public interface DrawCommand {
   int Ew = 4;

   int writeVertices(VertexWriter vertexWriter, float floatValue, float floatValue2);

   int bufferSize();
}
