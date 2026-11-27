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
   private static final TaggedLogger Du = Logger.tag("engine/task/state");
   private final VertexWriter Dv = new VertexWriter(2048);
   private final d Dw = MatrixUtils.scale(1.0F, 1.0F, 1.0F);
   private final List<DrawCommand> Dx = new ArrayList<>();
   private final List<UniformBinder> Dy = new ArrayList<>();
   private BitmapFont Dz;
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

   public void a(DrawCommand drawCommand) {
      this.Dx.add(drawCommand);
   }

   public void ai(float floatValue) {
      this.Dv.al(floatValue);
      this.DI++;
   }

   public void a(UniformBinder uniformBinder) {
      this.Dy.add(uniformBinder);
   }

   public void a(ShaderProgram shaderProgram) {
      for (UniformBinder uniformBinder : this.Dy) {
         uniformBinder.e(shaderProgram);
         uniformBinder.j(this.width, this.height);
      }
   }

   public void tn() {
      for (UniformBinder uniformBinder : this.Dy) {
         uniformBinder.xz();
      }
   }

   public void b(ShaderDispatcher shaderDispatcher) {
   }

   public void to() {
      this.Dz.begin(this.Dw);
   }

   public void tp() {
      this.DA.wC();
   }

   public void tq() {
      this.Dz.end(this.Dw);
   }

   public void tr() {
      int value = 0;

      for (DrawCommand drawCommand : this.Dx) {
         value += drawCommand.bufferSize();
      }

      this.Dv.Z(value);

      for (DrawCommand drawCommand2 : this.Dx) {
         this.DI = this.DI + drawCommand2.writeVertices(this.Dv, this.width, this.height);
      }

      this.DJ = true;
   }

   public void ts() {
      if (!this.tt()) {
         Du.error("Illegal task compilation call, no buffers are being overridden");
      } else if (this.compiled) {
         Du.error("Illegal task compilation call, task is already compiled");
      } else {
         this.DB.aw(OpenGlHelper.amc);
         this.DB.a(OpenGlHelper.amc, this.Dv.uI(), 35048);
         this.DB.a(OpenGlHelper.amc, 0L, this.Dv);
         this.compiled = true;
      }
   }

   public boolean c(ShaderDispatcher shaderDispatcher) {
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

   public void rV() {
      if (this.tt()) {
         this.DB.rV();
         this.DC.delete();
         if (this.DE != null) {
            for (VertexArrayObject vertexArrayObject : this.DE.values()) {
               vertexArrayObject.delete();
            }

            this.DE = null;
         }
      }

      this.Dv.uG();
   }

   public boolean tt() {
      return this.DC != null && this.DB != null;
   }

   public boolean tu() {
      return this.DF != null && this.DG != null;
   }

   public boolean tv() {
      return this.Dz != null;
   }

   public boolean tw() {
      return this.DA != null;
   }

   public boolean tx() {
      return !this.Dy.isEmpty();
   }

   @Generated
   public VertexWriter ty() {
      return this.Dv;
   }

   @Generated
   public d tz() {
      return this.Dw;
   }

   @Generated
   public List<DrawCommand> tA() {
      return this.Dx;
   }

   @Generated
   public List<UniformBinder> tB() {
      return this.Dy;
   }

   @Generated
   public BitmapFont tC() {
      return this.Dz;
   }

   @Generated
   public Font tD() {
      return this.DA;
   }

   @Generated
   public VertexBuffer tE() {
      return this.DB;
   }

   @Generated
   public VertexArrayObject tF() {
      return this.DC;
   }

   @Generated
   public ShaderDispatcher tG() {
      return this.DD;
   }

   @Generated
   public Map<ShaderDispatcher, VertexArrayObject> tH() {
      return this.DE;
   }

   @Generated
   public d tI() {
      return this.DF;
   }

   @Generated
   public d tJ() {
      return this.DG;
   }

   @Generated
   public int tK() {
      return this.DH;
   }

   @Generated
   public int tL() {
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
   public boolean tM() {
      return this.compiled;
   }

   @Generated
   public boolean tN() {
      return this.DJ;
   }

   @Generated
   public boolean tO() {
      return this.DK;
   }

   @Generated
   public int tP() {
      return this.DL;
   }

   @Generated
   public RenderTaskState b(BitmapFont bitmapFont) {
      this.Dz = bitmapFont;
      return this;
   }

   @Generated
   public RenderTaskState c(Font font) {
      this.DA = font;
      return this;
   }

   @Generated
   public RenderTaskState a(VertexBuffer vertexBuffer) {
      this.DB = vertexBuffer;
      return this;
   }

   @Generated
   public RenderTaskState a(VertexArrayObject vertexArrayObject) {
      this.DC = vertexArrayObject;
      return this;
   }

   @Generated
   public RenderTaskState d(ShaderDispatcher shaderDispatcher) {
      this.DD = shaderDispatcher;
      return this;
   }

   @Generated
   public RenderTaskState c(Map<ShaderDispatcher, VertexArrayObject> map) {
      this.DE = map;
      return this;
   }

   @Generated
   public RenderTaskState a(d d2) {
      this.DF = d2;
      return this;
   }

   @Generated
   public RenderTaskState b(d d2) {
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
   public RenderTaskState aj(float floatValue) {
      this.width = floatValue;
      return this;
   }

   @Generated
   public RenderTaskState ak(float floatValue) {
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
