import java.nio.FloatBuffer;
import lombok.Generated;
import net.minecraft.client.renderer.GlStateManager;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.o;
import org.lwjgl.util.vector.d;
import org.lwjgl.util.vector.l;
import org.tinylog.Logger;
import org.tinylog.TaggedLogger;

public abstract class ShaderDispatcher {
   private static final TaggedLogger logger = Logger.tag("engine/task/dispatcher");
   public static final int maxVertices = 2048;
   private final FloatBuffer modelViewBuffer = BufferUtils.createFloatBuffer(16);
   private final FloatBuffer projectionBuffer = BufferUtils.createFloatBuffer(16);
   private VertexArrayObject vertexArray;
   private VertexBuffer vertexBuffer;
   private AttributeSet attributeSet;
   protected ShaderProgram shader;
   private final DispatcherStats stats = Profiler.dispatcherStats(this.getClass().getSimpleName());
   private final Uniform modelViewUniform = Uniform.builder().name("matrix.modelview").shader(() -> this.shader).build();
   private final Uniform projectionUniform = Uniform.builder().name("matrix.projection").shader(() -> this.shader).build();

   public abstract ShaderDefinition getDefinition();

   public void initialize() {
      ShaderDefinition shaderDefinition = this.getDefinition();
      this.shader = new ShaderProgram(shaderDefinition.getVertex() + ".vert", shaderDefinition.getFragment() + ".frag", shaderDefinition.isOptionalBuffer());
      this.createBuffers();
      this.shader.use();
      this.attributeSet = AttributeSet.builder().setData(shaderDefinition.getAttributes()).setShader(this.shader).build();
      this.setupUniforms();
      this.attributeSet.load();
      this.attributeSet.R(true);
      this.projectionUniform.link();
      this.modelViewUniform.link();
      RenderBackend renderBackend = RenderBackendFactory.getBackend();
      if (!renderBackend.isCoreProfile()) {
         this.attributeSet.disable();
      }

      o.glBindBuffer(34962, 0);
      renderBackend.unbindVertexArray();
      GL20.glUseProgram(0);
      logger.info("Setup task dispatcher successful for {}", new Object[]{this.getClass()});
   }

   protected abstract void setupUniforms();

   protected abstract void updateUniforms();

   public ShaderDispatcher getFallbackDispatcher() {
      return null;
   }

   public boolean hasCustomSetup() {
      return this.getFallbackDispatcher() != null;
   }

   protected void createBuffers() {
      this.vertexArray = VertexArrayObject.create();
      this.vertexBuffer = new VertexBuffer();
      this.vertexArray.bind();
      this.vertexBuffer.bind(34962);
      this.vertexBuffer.allocate(34962, 2048L, 35048);
   }

   protected void writeQuadVertices(RenderTaskState renderTaskState) {
      VertexWriter vertexWriter = renderTaskState.getVertexWriter();
      if (vertexWriter.getOffset() == 0) {
         vertexWriter.position2(1.0F, 0.0F).position2(1.0F, 1.0F);
         vertexWriter.position2(0.0F, 0.0F).position2(0.0F, 1.0F);
         vertexWriter.position2(0.0F, 1.0F).position2(0.0F, 0.0F);
         vertexWriter.position2(1.0F, 1.0F).position2(1.0F, 0.0F);
      }

      renderTaskState.L(4);
   }

   public void render(RenderTaskState renderTaskState) {
      long longValue = Profiler.nanoTime();
      GlStateManager.alphaFunc(516, 0.0F);
      this.shader.use();
      if (!renderTaskState.hasWrittenVertices()) {
         renderTaskState.writeVertices();
      }

      RenderBackend renderBackend = RenderBackendFactory.getBackend();
      boolean flag = renderBackend.isCoreProfile();
      if (renderTaskState.hasBuffers()) {
         boolean flag2 = renderTaskState.bindShader(this) || !flag;
         if (!renderTaskState.isCompiled()) {
            renderTaskState.compile();
         } else if (flag2) {
            renderTaskState.getVertexBuffer().bind(34962);
         }

         if (flag2) {
            this.attributeSet.enable();
            this.attributeSet.R(false);
         }
      } else {
         this.vertexArray.bind();
         this.vertexBuffer.bind(34962);
         this.vertexBuffer.allocate(34962, renderTaskState.getVertexWriter().getOffset(), 35048);
         this.vertexBuffer.upload(34962, 0L, renderTaskState.getVertexWriter());
         if (!flag) {
            this.attributeSet.enable();
            this.attributeSet.R(false);
         }
      }

      if (renderTaskState.hasBitmapFont()) {
         renderTaskState.to();
      }

      if (renderTaskState.hasFont()) {
         renderTaskState.bindFontTexture();
      }

      float floatValue = RenderTransform.getScaleX();
      float floatValue2 = RenderTransform.getScaleY();
      float floatValue3 = RenderTransform.getScaleZ();
      float floatValue4 = RenderTransform.getTranslationX();
      float floatValue5 = RenderTransform.getTranslationY();
      float floatValue6 = RenderTransform.getTranslationZ();
      float floatValue7 = RenderTransform.getRotationX();
      float floatValue8 = RenderTransform.getRotationY();
      float floatValue9 = RenderTransform.getRotationZ();
      float floatValue10 = RenderTransform.getRotationW();
      if (RenderTransform.isScaled()) {
         renderTaskState.getTransform().h(new l(floatValue, floatValue2, floatValue3));
      }

      if (RenderTransform.isTranslated()) {
         renderTaskState.getTransform().f(new l(floatValue4, floatValue5, floatValue6));
      }

      if (RenderTransform.isRotated()) {
         renderTaskState.getTransform().a(floatValue7, new l(floatValue8, floatValue9, floatValue10));
      }

      if (renderTaskState.hasUniformBinders()) {
         renderTaskState.applyUniforms(this.shader);
      }

      this.updateUniforms();
      this.modelViewBuffer.clear();
      this.projectionBuffer.clear();
      MatrixUtils.writeToBuffer(renderTaskState.hasMatrices() ? renderTaskState.getModelViewMatrix() : renderTaskState.getTransform(), this.modelViewBuffer);
      this.modelViewUniform.setMatrix4(false, this.modelViewBuffer);
      d d = MatrixUtils.ortho(0.0F, 1.0F, 1.0F, 0.0F, 0.0F, 1.0F);
      MatrixUtils.writeToBuffer(renderTaskState.hasMatrices() ? renderTaskState.getProjectionMatrix() : d, this.projectionBuffer);
      this.projectionUniform.setMatrix4(false, this.projectionBuffer);
      o.glDrawArrays(renderTaskState.getPrimitiveMode(), 0, renderTaskState.getVertexCount());
      Profiler.recordDispatcher(this.stats, renderTaskState.getVertexCount(), longValue);
      if (!flag) {
         this.attributeSet.disable();
      }

      if (!renderTaskState.isKeepAlive()) {
         renderTaskState.release();
      }

      o.glBindBuffer(34962, 0);
      renderBackend.unbindVertexArray();
      GL20.glUseProgram(0);
      if (renderTaskState.hasBitmapFont()) {
         renderTaskState.endText();
      }

      if (renderTaskState.hasFont()) {
         GlStateManager.bindTexture(0);
      }

      if (RenderTransform.isScaled()) {
         renderTaskState.getTransform().h(new l(1.0F / floatValue, 1.0F / floatValue2, 1.0F / floatValue3));
      }

      if (RenderTransform.isTranslated()) {
         renderTaskState.getTransform().f(new l(-floatValue4, -floatValue5, -floatValue6));
      }

      if (RenderTransform.isRotated()) {
         renderTaskState.getTransform().a(-floatValue7, new l(floatValue8, floatValue9, floatValue10));
      }

      if (renderTaskState.hasUniformBinders()) {
         renderTaskState.unbindUniforms();
      }

      GlStateManager.alphaFunc(516, 0.1F);
   }

   @Generated
   public FloatBuffer getModelViewBuffer() {
      return this.modelViewBuffer;
   }

   @Generated
   public FloatBuffer getProjectionBuffer() {
      return this.projectionBuffer;
   }

   @Generated
   public VertexArrayObject getVertexArrayObject() {
      return this.vertexArray;
   }

   @Generated
   public VertexBuffer getVertexBuffer() {
      return this.vertexBuffer;
   }

   @Generated
   public AttributeSet getAttributeSet() {
      return this.attributeSet;
   }

   @Generated
   public ShaderProgram getShaderProgram() {
      return this.shader;
   }

   @Generated
   public DispatcherStats getStats() {
      return this.stats;
   }

   @Generated
   public Uniform getModelViewUniform() {
      return this.modelViewUniform;
   }

   @Generated
   public Uniform getProjectionUniform() {
      return this.projectionUniform;
   }
}
