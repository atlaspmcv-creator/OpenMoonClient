import net.minecraft.client.renderer.OpenGlHelper;
import org.lwjgl.opengl.GL11;

public final class BlurState {
   ViewportFramebuffer regionFramebuffer;
   ViewportFramebuffer shadowFramebuffer;
   KawaseBlur kawaseBlur;
   BlurState.BlurRegionKey shadowKey;
   long lastFrame = Long.MIN_VALUE;
   int blurTexture = -1;
   BlurRegion lastRegion;
   float progress;
   float lastCenterX;
   float lastCenterY;

   void init() {
      if (this.regionFramebuffer == null) {
         this.regionFramebuffer = new ViewportFramebuffer(true);
         this.shadowFramebuffer = new ViewportFramebuffer(false);
         this.kawaseBlur = new KawaseBlur(1, 0);
      }
   }

   boolean isCached(long longValue, BlurRegion blurRegion) {
      return longValue >= 0L && this.lastFrame == longValue && this.blurTexture >= 0 && blurRegion.equals(this.lastRegion);
   }

   void invalidate() {
      this.lastFrame = Long.MIN_VALUE;
      this.blurTexture = -1;
   }

   public void dispose() {
      if (this.regionFramebuffer != null) {
         int value = GL11.glGetInteger(36006);
         this.regionFramebuffer.deleteFramebuffer();
         this.shadowFramebuffer.deleteFramebuffer();
         this.kawaseBlur.dispose();
         OpenGlHelper.glBindFramebuffer(OpenGlHelper.aln, value);
         this.regionFramebuffer = null;
         this.shadowFramebuffer = null;
         this.kawaseBlur = null;
         this.shadowKey = null;
         this.lastRegion = null;
         this.invalidate();
      }
   }

   record BlurRegionKey(int regionWidth, int regionHeight, float relativeX, float relativeY, float width, float height, float radius, float strength) {
   }
}
