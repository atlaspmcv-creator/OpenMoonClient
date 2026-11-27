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
   private static final TaggedLogger Eg = Logger.tag("engine/task/dispatcher");
   public static final int Eh = 2048;
   private final FloatBuffer Ei = BufferUtils.createFloatBuffer(16);
   private final FloatBuffer Ej = BufferUtils.createFloatBuffer(16);
   private VertexArrayObject Ek;
   private VertexBuffer El;
   private AttributeSet Em;
   protected ShaderProgram shader;
   private final DispatcherStats En = Profiler.ax(this.getClass().getSimpleName());
   private final Uniform Eo = Uniform.xJ().aV("matrix.modelview").b(() -> this.shader).xL();
   private final Uniform Ep = Uniform.xJ().aV("matrix.projection").b(() -> this.shader).xL();

   public abstract ShaderDefinition getDefinition();

   public void te() {
      ShaderDefinition shaderDefinition = this.getDefinition();
      this.shader = new ShaderProgram(shaderDefinition.vd() + ".vert", shaderDefinition.vc() + ".frag", shaderDefinition.vf());
      this.uO();
      this.shader.xH();
      this.Em = AttributeSet.ul().aC(shaderDefinition.vb()).d(this.shader).uo();
      this.setupUniforms();
      this.Em.uh();
      this.Em.R(true);
      this.Ep.tU();
      this.Eo.tU();
      RenderBackend renderBackend = RenderBackendFactory.getBackend();
      if (!renderBackend.isCoreProfile()) {
         this.Em.uj();
      }

      o.glBindBuffer(34962, 0);
      renderBackend.unbindVertexArray();
      GL20.glUseProgram(0);
      Eg.info("Setup task dispatcher successful for {}", new Object[]{this.getClass()});
   }

   protected abstract void setupUniforms();

   protected abstract void updateUniforms();

   public ShaderDispatcher getFallbackDispatcher() {
      return null;
   }

   public boolean hasCustomSetup() {
      return this.getFallbackDispatcher() != null;
   }

   protected void uO() {
      this.Ek = VertexArrayObject.create();
      this.El = new VertexBuffer();
      this.Ek.bind();
      this.El.aw(34962);
      this.El.a(34962, 2048L, 35048);
   }

   protected void a(RenderTaskState renderTaskState) {
      VertexWriter vertexWriter = renderTaskState.ty();
      if (vertexWriter.uI() == 0) {
         vertexWriter.h(1.0F, 0.0F).h(1.0F, 1.0F);
         vertexWriter.h(0.0F, 0.0F).h(0.0F, 1.0F);
         vertexWriter.h(0.0F, 1.0F).h(0.0F, 0.0F);
         vertexWriter.h(1.0F, 1.0F).h(1.0F, 0.0F);
      }

      renderTaskState.L(4);
   }

   public void render(RenderTaskState renderTaskState) {
      long longValue = Profiler.aK();
      GlStateManager.alphaFunc(516, 0.0F);
      this.shader.xH();
      if (!renderTaskState.tN()) {
         renderTaskState.tr();
      }

      RenderBackend renderBackend = RenderBackendFactory.getBackend();
      boolean flag = renderBackend.isCoreProfile();
      if (renderTaskState.tt()) {
         boolean flag2 = renderTaskState.c(this) || !flag;
         if (!renderTaskState.tM()) {
            renderTaskState.ts();
         } else if (flag2) {
            renderTaskState.tE().aw(34962);
         }

         if (flag2) {
            this.Em.ui();
            this.Em.R(false);
         }
      } else {
         this.Ek.bind();
         this.El.aw(34962);
         this.El.a(34962, renderTaskState.ty().uI(), 35048);
         this.El.a(34962, 0L, renderTaskState.ty());
         if (!flag) {
            this.Em.ui();
            this.Em.R(false);
         }
      }

      if (renderTaskState.tv()) {
         renderTaskState.to();
      }

      if (renderTaskState.tw()) {
         renderTaskState.tp();
      }

      float floatValue = RenderTransform.sP();
      float floatValue2 = RenderTransform.sQ();
      float floatValue3 = RenderTransform.sR();
      float floatValue4 = RenderTransform.sS();
      float floatValue5 = RenderTransform.sT();
      float floatValue6 = RenderTransform.sU();
      float floatValue7 = RenderTransform.sV();
      float floatValue8 = RenderTransform.sW();
      float floatValue9 = RenderTransform.sX();
      float floatValue10 = RenderTransform.sY();
      if (RenderTransform.sM()) {
         renderTaskState.tz().h(new l(floatValue, floatValue2, floatValue3));
      }

      if (RenderTransform.sN()) {
         renderTaskState.tz().f(new l(floatValue4, floatValue5, floatValue6));
      }

      if (RenderTransform.sO()) {
         renderTaskState.tz().a(floatValue7, new l(floatValue8, floatValue9, floatValue10));
      }

      if (renderTaskState.tx()) {
         renderTaskState.a(this.shader);
      }

      this.updateUniforms();
      this.Ei.clear();
      this.Ej.clear();
      MatrixUtils.writeToBuffer(renderTaskState.tu() ? renderTaskState.tI() : renderTaskState.tz(), this.Ei);
      this.Eo.a(false, this.Ei);
      d d = MatrixUtils.ortho(0.0F, 1.0F, 1.0F, 0.0F, 0.0F, 1.0F);
      MatrixUtils.writeToBuffer(renderTaskState.tu() ? renderTaskState.tJ() : d, this.Ej);
      this.Ep.a(false, this.Ej);
      o.glDrawArrays(renderTaskState.tP(), 0, renderTaskState.tL());
      Profiler.a(this.En, renderTaskState.tL(), longValue);
      if (!flag) {
         this.Em.uj();
      }

      if (!renderTaskState.tO()) {
         renderTaskState.rV();
      }

      o.glBindBuffer(34962, 0);
      renderBackend.unbindVertexArray();
      GL20.glUseProgram(0);
      if (renderTaskState.tv()) {
         renderTaskState.tq();
      }

      if (renderTaskState.tw()) {
         GlStateManager.bindTexture(0);
      }

      if (RenderTransform.sM()) {
         renderTaskState.tz().h(new l(1.0F / floatValue, 1.0F / floatValue2, 1.0F / floatValue3));
      }

      if (RenderTransform.sN()) {
         renderTaskState.tz().f(new l(-floatValue4, -floatValue5, -floatValue6));
      }

      if (RenderTransform.sO()) {
         renderTaskState.tz().a(-floatValue7, new l(floatValue8, floatValue9, floatValue10));
      }

      if (renderTaskState.tx()) {
         renderTaskState.tn();
      }

      GlStateManager.alphaFunc(516, 0.1F);
   }

   @Generated
   public FloatBuffer uP() {
      return this.Ei;
   }

   @Generated
   public FloatBuffer uQ() {
      return this.Ej;
   }

   @Generated
   public VertexArrayObject uR() {
      return this.Ek;
   }

   @Generated
   public VertexBuffer uS() {
      return this.El;
   }

   @Generated
   public AttributeSet uT() {
      return this.Em;
   }

   @Generated
   public ShaderProgram tX() {
      return this.shader;
   }

   @Generated
   public DispatcherStats uU() {
      return this.En;
   }

   @Generated
   public Uniform uV() {
      return this.Eo;
   }

   @Generated
   public Uniform uW() {
      return this.Ep;
   }
}
