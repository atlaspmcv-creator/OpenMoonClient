import java.nio.IntBuffer;
import java.util.Arrays;

public class Program {
   private final int index;
   private final String name;
   private final ProgramType programStage;
   private final Program programBackup;
   private GlAlphaState alphaState;
   private BlendState blendState;
   private RenderScale renderScale;
   private final Boolean[] buffersFlip = new Boolean[8];
   private int id;
   private int ref;
   private String drawBufSettings;
   private IntBuffer drawBuffers;
   private IntBuffer drawBuffersBuffer;
   private int compositeMipmapSetting;
   private int bfa;
   private final boolean[] bfb = new boolean[8];

   public Program(int value, String text, ProgramType programType, Program program) {
      this.index = value;
      this.name = text;
      this.programStage = programType;
      this.programBackup = program;
   }

   public Program(int value, String text, ProgramType programType, boolean flag) {
      this.index = value;
      this.name = text;
      this.programStage = programType;
      this.programBackup = flag ? this : null;
   }

   public void resetProperties() {
      this.alphaState = null;
      this.blendState = null;
      this.renderScale = null;
      Arrays.fill(this.buffersFlip, null);
   }

   public void resetId() {
      this.id = 0;
      this.ref = 0;
   }

   public void resetConfiguration() {
      this.drawBufSettings = null;
      this.compositeMipmapSetting = 0;
      this.bfa = 0;
      if (this.drawBuffersBuffer == null) {
         this.drawBuffersBuffer = Shaders.nextIntBuffer(8);
      }
   }

   public void copyFrom(Program program) {
      this.id = program.getId();
      this.alphaState = program.getAlphaState();
      this.blendState = program.getBlendState();
      this.renderScale = program.getRenderScale();
      System.arraycopy(program.getBuffersFlip(), 0, this.buffersFlip, 0, this.buffersFlip.length);
      this.drawBufSettings = program.getDrawBufSettings();
      this.drawBuffers = program.getDrawBuffers();
      this.compositeMipmapSetting = program.getCompositeMipmapSetting();
      this.bfa = program.getCountInstances();
      System.arraycopy(program.getToggleColorTextures(), 0, this.bfb, 0, this.bfb.length);
   }

   public int getIndex() {
      return this.index;
   }

   public String getName() {
      return this.name;
   }

   public ProgramType getProgramStage() {
      return this.programStage;
   }

   public Program getProgramBackup() {
      return this.programBackup;
   }

   public int getId() {
      return this.id;
   }

   public int getRef() {
      return this.ref;
   }

   public String getDrawBufSettings() {
      return this.drawBufSettings;
   }

   public IntBuffer getDrawBuffers() {
      return this.drawBuffers;
   }

   public IntBuffer getDrawBuffersBuffer() {
      return this.drawBuffersBuffer;
   }

   public int getCompositeMipmapSetting() {
      return this.compositeMipmapSetting;
   }

   public int getCountInstances() {
      return this.bfa;
   }

   public GlAlphaState getAlphaState() {
      return this.alphaState;
   }

   public BlendState getBlendState() {
      return this.blendState;
   }

   public RenderScale getRenderScale() {
      return this.renderScale;
   }

   public Boolean[] getBuffersFlip() {
      return this.buffersFlip;
   }

   public boolean[] getToggleColorTextures() {
      return this.bfb;
   }

   public void setId(int value) {
      this.id = value;
   }

   public void setRef(int value) {
      this.ref = value;
   }

   public void setDrawBufSettings(String text) {
      this.drawBufSettings = text;
   }

   public void setDrawBuffers(IntBuffer intBuffer) {
      this.drawBuffers = intBuffer;
   }

   public void setCompositeMipmapSetting(int value) {
      this.compositeMipmapSetting = value;
   }

   public void setCountInstances(int value) {
      this.bfa = value;
   }

   public void setAlphaState(GlAlphaState glAlphaState) {
      this.alphaState = glAlphaState;
   }

   public void setBlendState(BlendState blendState2) {
      this.blendState = blendState2;
   }

   public void setRenderScale(RenderScale renderScale2) {
      this.renderScale = renderScale2;
   }

   public String getRealProgramName() {
      if (this.id == 0) {
         return "none";
      }

      Program program;
      for (program = this; program.getRef() != this.id; program = program.getProgramBackup()) {
         if (program.getProgramBackup() == null || program.getProgramBackup() == program) {
            return "unknown";
         }
      }

      return program.getName();
   }

   @Override
   public String toString() {
      return "name: " + this.name + ", id: " + this.id + ", ref: " + this.ref + ", real: " + this.getRealProgramName();
   }
}
