import net.minecraft.client.renderer.ActiveRenderInfo;

public class RenderTaskBuilder {
   private static final ProfilerCounter buildCounter = Profiler.counter("Render tasks built");
   private final RenderTask task = new RenderTask();

   public RenderTaskBuilder shader(ShaderType shaderType) {
      this.task.setDispatcher(ShaderRegistry.getDispatcher(shaderType));
      return this;
   }

   public RenderTaskBuilder bitmapFont(BitmapFont bitmapFont) {
      this.task.getState().setBitmapFont(bitmapFont);
      return this;
   }

   public RenderTaskBuilder font(Font font) {
      this.task.getState().setFont(font);
      return this;
   }

   public RenderTaskBuilder vertexBuffer() {
      this.task.getState().setVertexBuffer(new VertexBuffer());
      this.task.getState().setVertexArrayObject(VertexArrayObject.create());
      return this;
   }

   public RenderTaskBuilder matrices() {
      this.task.getState().setModelViewMatrix(MatrixUtils.readFromBuffer(ActiveRenderInfo.ajY.duplicate()));
      this.task.getState().setProjectionMatrix(MatrixUtils.readFromBuffer(ActiveRenderInfo.ajZ.duplicate()));
      return this;
   }

   public RenderTaskBuilder pipelineOption() {
      this.task.getState().P(true);
      return this;
   }

   public RenderTaskBuilder J(int value) {
      this.task.getState().M(value);
      return this;
   }

   public RenderTask build() {
      buildCounter.increment();
      this.task.setup();
      return this.task;
   }
}
