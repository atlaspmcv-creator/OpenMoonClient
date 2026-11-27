import net.minecraft.client.renderer.ActiveRenderInfo;

public class RenderTaskBuilder {
   private static final ProfilerCounter Ds = Profiler.aw("Render tasks built");
   private final RenderTask Dt = new RenderTask();

   public RenderTaskBuilder b(ShaderType shaderType) {
      this.Dt.a(ShaderRegistry.c(shaderType));
      return this;
   }

   public RenderTaskBuilder a(BitmapFont bitmapFont) {
      this.Dt.tg().b(bitmapFont);
      return this;
   }

   public RenderTaskBuilder b(Font font) {
      this.Dt.tg().c(font);
      return this;
   }

   public RenderTaskBuilder tj() {
      this.Dt.tg().a(new VertexBuffer());
      this.Dt.tg().a(VertexArrayObject.create());
      return this;
   }

   public RenderTaskBuilder tk() {
      this.Dt.tg().a(MatrixUtils.readFromBuffer(ActiveRenderInfo.ajY.duplicate()));
      this.Dt.tg().b(MatrixUtils.readFromBuffer(ActiveRenderInfo.ajZ.duplicate()));
      return this;
   }

   public RenderTaskBuilder tl() {
      this.Dt.tg().P(true);
      return this;
   }

   public RenderTaskBuilder J(int value) {
      this.Dt.tg().M(value);
      return this;
   }

   public RenderTask tm() {
      Ds.ss();
      this.Dt.te();
      return this.Dt;
   }
}
