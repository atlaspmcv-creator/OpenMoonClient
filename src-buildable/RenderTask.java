import lombok.Generated;
import org.tinylog.Logger;
import org.tinylog.TaggedLogger;

public class RenderTask {
   private static final TaggedLogger Dp = Logger.tag("engine/task");
   private final RenderTaskState Dq = new RenderTaskState();
   private ShaderDispatcher Dr;
   private boolean wj;

   public void te() {
      if (this.Dr == null) {
         Dp.error("Illegal task setup call (dispatcher == NULL)");
      } else {
         if (this.Dr.getDefinition().ve() != 0) {
            this.Dq.M(this.Dr.getDefinition().ve());
         }

         if (this.Dq.tt()) {
            this.Dq.b(this.Dr);
         }
      }
   }

   public void a(DrawCommand drawCommand) {
      this.Dq.a(drawCommand);
   }

   public void a(UniformBinder uniformBinder) {
      this.Dq.a(uniformBinder);
   }

   public void render() {
      if (this.wj) {
         Dp.error("Cannot render a task twice at once!");
      } else if (this.Dr == null) {
         Dp.error("Cannot render a task (dispatcher == NULL)");
      } else {
         ShaderDispatcher shaderDispatcher = SdfShadow.e(this.Dr);
         if (shaderDispatcher == null) {
            if (!this.Dq.tO()) {
               this.Dq.rV();
            }
         } else {
            this.wj = true;
            shaderDispatcher.render(this.Dq);
            this.wj = false;
         }
      }
   }

   public static RenderTaskBuilder tf() {
      return new RenderTaskBuilder();
   }

   @Generated
   public RenderTaskState tg() {
      return this.Dq;
   }

   @Generated
   public ShaderDispatcher th() {
      return this.Dr;
   }

   @Generated
   public boolean ti() {
      return this.wj;
   }

   @Generated
   public RenderTask a(ShaderDispatcher shaderDispatcher) {
      this.Dr = shaderDispatcher;
      return this;
   }

   @Generated
   public RenderTask M(boolean flag) {
      this.wj = flag;
      return this;
   }
}
