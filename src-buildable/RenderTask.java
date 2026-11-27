import lombok.Generated;
import org.tinylog.Logger;
import org.tinylog.TaggedLogger;

public class RenderTask {
   private static final TaggedLogger logger = Logger.tag("engine/task");
   private final RenderTaskState state = new RenderTaskState();
   private ShaderDispatcher dispatcher;
   private boolean rendering;

   public void setup() {
      if (this.dispatcher == null) {
         logger.error("Illegal task setup call (dispatcher == NULL)");
      } else {
         if (this.dispatcher.getDefinition().getMode() != 0) {
            this.state.M(this.dispatcher.getDefinition().getMode());
         }

         if (this.state.hasBuffers()) {
            this.state.prepareShader(this.dispatcher);
         }
      }
   }

   public void addDrawCommand(DrawCommand drawCommand) {
      this.state.addDrawCommand(drawCommand);
   }

   public void addUniformBinder(UniformBinder uniformBinder) {
      this.state.addUniformBinder(uniformBinder);
   }

   public void render() {
      if (this.rendering) {
         logger.error("Cannot render a task twice at once!");
      } else if (this.dispatcher == null) {
         logger.error("Cannot render a task (dispatcher == NULL)");
      } else {
         ShaderDispatcher shaderDispatcher = SdfShadow.resolveDispatcher(this.dispatcher);
         if (shaderDispatcher == null) {
            if (!this.state.isKeepAlive()) {
               this.state.release();
            }
         } else {
            this.rendering = true;
            shaderDispatcher.render(this.state);
            this.rendering = false;
         }
      }
   }

   public static RenderTaskBuilder builder() {
      return new RenderTaskBuilder();
   }

   @Generated
   public RenderTaskState getState() {
      return this.state;
   }

   @Generated
   public ShaderDispatcher getDispatcher() {
      return this.dispatcher;
   }

   @Generated
   public boolean isRendering() {
      return this.rendering;
   }

   @Generated
   public RenderTask setDispatcher(ShaderDispatcher shaderDispatcher) {
      this.dispatcher = shaderDispatcher;
      return this;
   }

   @Generated
   public RenderTask M(boolean flag) {
      this.rendering = flag;
      return this;
   }
}
