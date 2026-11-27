import lombok.Generated;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.Entity;

public abstract class Esp2DElement {
   protected static final Minecraft minecraft = Minecraft.getMinecraft();
   private final ESP esp;
   protected RenderTask rectTask;
   protected RenderTask boldTextTask;
   protected RenderTask roundedRectTask;
   protected RenderTask textTask;
   protected float inset = 0.5F;

   public abstract void render(Entity entity);

   public abstract boolean shouldRender(Entity entity);

   @Generated
   public Esp2DElement setRectTask(RenderTask task) {
      this.rectTask = task;
      return this;
   }

   @Generated
   public Esp2DElement setBoldTextTask(RenderTask task) {
      this.boldTextTask = task;
      return this;
   }

   @Generated
   public Esp2DElement setRoundedRectTask(RenderTask task) {
      this.roundedRectTask = task;
      return this;
   }

   @Generated
   public Esp2DElement setTextTask(RenderTask task) {
      this.textTask = task;
      return this;
   }

   @Generated
   public Esp2DElement setInset(float floatValue) {
      this.inset = floatValue;
      return this;
   }

   @Generated
   public ESP getEsp() {
      return this.esp;
   }

   @Generated
   public RenderTask getRectTask() {
      return this.rectTask;
   }

   @Generated
   public RenderTask getBoldTextTask() {
      return this.boldTextTask;
   }

   @Generated
   public RenderTask getRoundedRectTask() {
      return this.roundedRectTask;
   }

   @Generated
   public RenderTask getTextTask() {
      return this.textTask;
   }

   @Generated
   public float getInset() {
      return this.inset;
   }

   @Generated
   public Esp2DElement(ESP eSP) {
      this.esp = eSP;
   }
}
