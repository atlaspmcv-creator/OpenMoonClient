import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import lombok.Generated;
import net.minecraft.client.renderer.OpenGlHelper;
import org.lwjgl.util.vector.d;
import org.tinylog.Logger;
import org.tinylog.TaggedLogger;

public class RenderTaskState {
   private static final TaggedLogger logger = Logger.tag("engine/task/state");
   private final VertexWriter vertexWriter = new VertexWriter(2048);
   private final d transform = MatrixUtils.scale(1.0F, 1.0F, 1.0F);
   private final List<DrawCommand> drawCommands = new ArrayList<>();
   private final List<UniformBinder> uniformBinders = new ArrayList<>();
   private BitmapFont bitmapFont;
   private Font DA;
   private VertexBuffer DB;
   private VertexArrayObject DC;
   private ShaderDispatcher DD;
   private Map<ShaderDispatcher, VertexArrayObject> DE;
   private d DF;
   private d DG;
   private int DH;
   private int DI;
   private float width;
   private float height;
   private boolean compiled;
   private boolean DJ;
   private boolean DK;
   private int DL = 7;

   public RenderTaskState() {
      this.width = (float)ScaledResolutionManager.getScaledResolution().getScaledWidth_double();
      this.height = (float)ScaledResolutionManager.getScaledResolution().getScaledHeight_double();
   }

   public void addDrawCommand(DrawCommand drawCommand) {
      this.drawCommands.add(drawCommand);
   }

   public void writeFloat(float floatValue) {
      this.vertexWriter.pushFloat(floatValue);
      this.DI++;
   }

   public void addUniformBinder(UniformBinder uniformBinder) {
      this.uniformBinders.add(uniformBinder);
   }

   public void applyUniforms(ShaderProgram shaderProgram) {
      for (UniformBinder uniformBinder : this.uniformBinders) {
         uniformBinder.setShader(shaderProgram);
         uniformBinder.apply(this.width, this.height);
      }
   }

   public void unbindUniforms() {
      for (UniformBinder uniformBinder : this.uniformBinders) {
         uniformBinder.reset();
      }
   }

   public void prepareShader(ShaderDispatcher shaderDispatcher) {
   }

   public void to() {
      this.bitmapFont.begin(this.transform);
   }

   public void bindFontTexture() {
      this.DA.reloadTexture();
   }

   public void endText() {
      this.bitmapFont.end(this.transform);
   }

   public void writeVertices() {
      int value = 0;

      for (DrawCommand drawCommand : this.drawCommands) {
         value += drawCommand.bufferSize();
      }

      this.vertexWriter.Z(value);

      for (DrawCommand drawCommand2 : this.drawCommands) {
         this.DI = this.DI + drawCommand2.writeVertices(this.vertexWriter, this.width, this.height);
      }

      this.DJ = true;
   }

   public void compile() {
      if (!this.hasBuffers()) {
         logger.error("Illegal task compilation call, no buffers are being overridden");
      } else if (this.compiled) {
         logger.error("Illegal task compilation call, task is already compiled");
      } else {
         this.DB.bind(OpenGlHelper.amc);
         this.DB.allocate(OpenGlHelper.amc, this.vertexWriter.getOffset(), 35048);
         this.DB.upload(OpenGlHelper.amc, 0L, this.vertexWriter);
         this.compiled = true;
      }
   }

   public boolean bindShader(ShaderDispatcher shaderDispatcher) {
      if (this.DD != null && this.DD != shaderDispatcher) {
         if (this.DE == null) {
            this.DE = new IdentityHashMap<>(2);
         }

         VertexArrayObject vertexArrayObject = this.DE.get(shaderDispatcher);
         boolean flag = vertexArrayObject == null;
         if (flag) {
            vertexArrayObject = VertexArrayObject.create();
            this.DE.put(shaderDispatcher, vertexArrayObject);
         }

         vertexArrayObject.bind();
         return flag;
      } else {
         this.DC.bind();
         if (this.DD == null) {
            this.DD = shaderDispatcher;
            return true;
         } else {
            return false;
         }
      }
   }

   public void release() {
      if (this.hasBuffers()) {
         this.DB.dispose();
         this.DC.delete();
         if (this.DE != null) {
            for (VertexArrayObject vertexArrayObject : this.DE.values()) {
               vertexArrayObject.delete();
            }

            this.DE = null;
         }
      }

      this.vertexWriter.free();
   }

   public boolean hasBuffers() {
      return this.DC != null && this.DB != null;
   }

   public boolean hasMatrices() {
      return this.DF != null && this.DG != null;
   }

   public boolean hasBitmapFont() {
      return this.bitmapFont != null;
   }

   public boolean hasFont() {
      return this.DA != null;
   }

   public boolean hasUniformBinders() {
      return !this.uniformBinders.isEmpty();
   }

   @Generated
   public VertexWriter getVertexWriter() {
      return this.vertexWriter;
   }

   @Generated
   public d getTransform() {
      return this.transform;
   }

   @Generated
   public List<DrawCommand> getDrawCommands() {
      return this.drawCommands;
   }

   @Generated
   public List<UniformBinder> getUniformBinders() {
      return this.uniformBinders;
   }

   @Generated
   public BitmapFont getBitmapFont() {
      return this.bitmapFont;
   }

   @Generated
   public Font getFont() {
      return this.DA;
   }

   @Generated
   public VertexBuffer getVertexBuffer() {
      return this.DB;
   }

   @Generated
   public VertexArrayObject getVertexArrayObject() {
      return this.DC;
   }

   @Generated
   public ShaderDispatcher getShaderDispatcher() {
      return this.DD;
   }

   @Generated
   public Map<ShaderDispatcher, VertexArrayObject> getShaderVertexArrays() {
      return this.DE;
   }

   @Generated
   public d getModelViewMatrix() {
      return this.DF;
   }

   @Generated
   public d getProjectionMatrix() {
      return this.DG;
   }

   @Generated
   public int getVertexDataSize() {
      return this.DH;
   }

   @Generated
   public int getVertexCount() {
      return this.DI;
   }

   @Generated
   public float width() {
      return this.width;
   }

   @Generated
   public float height() {
      return this.height;
   }

   @Generated
   public boolean isCompiled() {
      return this.compiled;
   }

   @Generated
   public boolean hasWrittenVertices() {
      return this.DJ;
   }

   @Generated
   public boolean isKeepAlive() {
      return this.DK;
   }

   @Generated
   public int getPrimitiveMode() {
      return this.DL;
   }

   @Generated
   public RenderTaskState setBitmapFont(BitmapFont bitmapFont) {
      this.bitmapFont = bitmapFont;
      return this;
   }

   @Generated
   public RenderTaskState setFont(Font font) {
      this.DA = font;
      return this;
   }

   @Generated
   public RenderTaskState setVertexBuffer(VertexBuffer vertexBuffer) {
      this.DB = vertexBuffer;
      return this;
   }

   @Generated
   public RenderTaskState setVertexArrayObject(VertexArrayObject vertexArrayObject) {
      this.DC = vertexArrayObject;
      return this;
   }

   @Generated
   public RenderTaskState setShaderDispatcher(ShaderDispatcher shaderDispatcher) {
      this.DD = shaderDispatcher;
      return this;
   }

   @Generated
   public RenderTaskState setShaderVertexArrays(Map<ShaderDispatcher, VertexArrayObject> map) {
      this.DE = map;
      return this;
   }

   @Generated
   public RenderTaskState setModelViewMatrix(d d2) {
      this.DF = d2;
      return this;
   }

   @Generated
   public RenderTaskState setProjectionMatrix(d d2) {
      this.DG = d2;
      return this;
   }

   @Generated
   public RenderTaskState K(int value) {
      this.DH = value;
      return this;
   }

   @Generated
   public RenderTaskState L(int value) {
      this.DI = value;
      return this;
   }

   @Generated
   public RenderTaskState setWidth(float floatValue) {
      this.width = floatValue;
      return this;
   }

   @Generated
   public RenderTaskState setHeight(float floatValue) {
      this.height = floatValue;
      return this;
   }

   @Generated
   public RenderTaskState N(boolean flag) {
      this.compiled = flag;
      return this;
   }

   @Generated
   public RenderTaskState O(boolean flag) {
      this.DJ = flag;
      return this;
   }

   @Generated
   public RenderTaskState P(boolean flag) {
      this.DK = flag;
      return this;
   }

   @Generated
   public RenderTaskState M(int value) {
      this.DL = value;
      return this;
   }
}
