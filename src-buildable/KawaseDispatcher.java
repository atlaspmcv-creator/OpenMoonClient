import lombok.Generated;

public abstract class KawaseDispatcher extends ShaderDispatcher {
   protected final Uniform Hq = Uniform.xJ().aV("kawase.texture").b(() -> this.shader).xL();
   protected final Uniform Hr = Uniform.xJ().aV("kawase.offset").b(() -> this.shader).xL();
   protected final Uniform Hs = Uniform.xJ().aV("kawase.texelSize").b(() -> this.shader).xL();
   protected final Uniform Ht = Uniform.xJ().aV("kawase.alpha").b(() -> this.shader).xL();

   @Override
   protected void setupUniforms() {
      this.Hq.tU();
      this.Hr.tU();
      this.Hs.tU();
      this.Ht.tU();
   }

   @Override
   public void render(RenderTaskState renderTaskState) {
      this.a(renderTaskState);
      super.render(renderTaskState);
   }

   @Generated
   public Uniform vq() {
      return this.Hq;
   }

   @Generated
   public Uniform vK() {
      return this.Hr;
   }

   @Generated
   public Uniform vp() {
      return this.Hs;
   }

   @Generated
   public Uniform vL() {
      return this.Ht;
   }
}
