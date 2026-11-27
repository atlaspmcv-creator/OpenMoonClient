public interface RenderBackend {
   String name();

   String getShaderSource(int value, String text);

   void bindShaderLocations(int value, boolean flag);

   VertexArrayObject createVertexArray();

   void unbindVertexArray();

   boolean isCoreProfile();

   void attachFramebufferTexture(int value, int value2);

   int getGlslVersion();

   String getVersionDirective();
}
