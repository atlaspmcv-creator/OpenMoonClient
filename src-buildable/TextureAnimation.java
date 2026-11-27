import java.nio.ByteBuffer;
import java.util.Properties;
import net.minecraft.client.renderer.GLAllocation;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.texture.ITextureObject;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

public class TextureAnimation {
   private String srcTex = null;
   private String dstTex = null;
   ResourceLocation dstTexLoc = null;
   private int dstTextId = -1;
   private int dstX = 0;
   private int dstY = 0;
   private int frameWidth = 0;
   private int frameHeight = 0;
   private TextureAnimationFrame[] frames = null;
   private int currentFrameIndex = 0;
   private boolean interpolate = false;
   private int interpolateSkip = 0;
   private ByteBuffer interpolateData = null;
   byte[] srcData = null;
   private ByteBuffer imageData = null;
   private boolean active = true;
   private boolean valid = true;

   public TextureAnimation(String text, byte[] byteValueArray, String text2, ResourceLocation location, int value, int value2, int value3, int value4, Properties properties) {
      this.srcTex = text;
      this.dstTex = text2;
      this.dstTexLoc = location;
      this.dstX = value;
      this.dstY = value2;
      this.frameWidth = value3;
      this.frameHeight = value4;
      int value5 = value3 * value4 * 4;
      if (byteValueArray.length % value5 != 0) {
         OptiFineConfig.warn("Invalid animated texture length: " + byteValueArray.length + ", frameWidth: " + value3 + ", frameHeight: " + value4);
      }

      this.srcData = byteValueArray;
      int value6 = byteValueArray.length / value5;
      if (properties.get("tile.0") != null) {
         for (int value7 = 0; properties.get("tile." + value7) != null; value7++) {
            value6 = value7 + 1;
         }
      }

      String text3 = (String)properties.get("duration");
      int value8 = Math.max(OptiFineConfig.parseInt(text3, 1), 1);
      this.frames = new TextureAnimationFrame[value6];

      for (int value9 = 0; value9 < this.frames.length; value9++) {
         String text4 = (String)properties.get("tile." + value9);
         int value10 = OptiFineConfig.parseInt(text4, value9);
         String text5 = (String)properties.get("duration." + value9);
         int value11 = Math.max(OptiFineConfig.parseInt(text5, value8), 1);
         TextureAnimationFrame textureAnimationFrame = new TextureAnimationFrame(value10, value11);
         this.frames[value9] = textureAnimationFrame;
      }

      this.interpolate = OptiFineConfig.parseBoolean(properties.getProperty("interpolate"), false);
      this.interpolateSkip = OptiFineConfig.parseInt(properties.getProperty("skip"), 0);
      if (this.interpolate) {
         this.interpolateData = GLAllocation.createDirectByteBuffer(value5);
      }
   }

   public boolean nextFrame() {
      TextureAnimationFrame textureAnimationFrame = this.getCurrentFrame();
      if (textureAnimationFrame == null) {
         return false;
      }

      textureAnimationFrame.counter++;
      if (textureAnimationFrame.counter < textureAnimationFrame.duration) {
         return this.interpolate;
      }

      textureAnimationFrame.counter = 0;
      this.currentFrameIndex++;
      if (this.currentFrameIndex >= this.frames.length) {
         this.currentFrameIndex = 0;
      }

      return true;
   }

   public TextureAnimationFrame getCurrentFrame() {
      return this.getFrame(this.currentFrameIndex);
   }

   public TextureAnimationFrame getFrame(int value) {
      if (this.frames.length == 0) {
         return null;
      }

      if (value < 0 || value >= this.frames.length) {
         value = 0;
      }

      return this.frames[value];
   }

   public int getFrameCount() {
      return this.frames.length;
   }

   public void updateTexture() {
      if (this.valid) {
         if (this.dstTextId < 0) {
            ITextureObject iTextureObject = TextureUtils.getTexture(this.dstTexLoc);
            if (iTextureObject == null) {
               this.valid = false;
               return;
            }

            this.dstTextId = iTextureObject.getGlTextureId();
         }

         if (this.imageData == null) {
            this.imageData = GLAllocation.createDirectByteBuffer(this.srcData.length);
            this.imageData.put(this.srcData);
            this.imageData.flip();
            this.srcData = null;
         }

         this.active = !SmartAnimations.isActive() || SmartAnimations.isTextureRendered(this.dstTextId);
         if (this.nextFrame() && this.active) {
            int value = this.frameWidth * this.frameHeight * 4;
            TextureAnimationFrame textureAnimationFrame = this.getCurrentFrame();
            if (textureAnimationFrame != null) {
               int value2 = value * textureAnimationFrame.index;
               if (value2 + value <= this.imageData.limit()) {
                  if (!this.interpolate || textureAnimationFrame.counter <= 0) {
                     this.imageData.position(value2);
                     GlStateManager.bindTexture(this.dstTextId);
                     GL11.glTexSubImage2D(3553, 0, this.dstX, this.dstY, this.frameWidth, this.frameHeight, 6408, 5121, this.imageData);
                  } else if (this.interpolateSkip <= 1 || textureAnimationFrame.counter % this.interpolateSkip == 0) {
                     TextureAnimationFrame textureAnimationFrame2 = this.getFrame(this.currentFrameIndex + 1);
                     double doubleValue = (double)textureAnimationFrame.counter / textureAnimationFrame.duration;
                     this.updateTextureInerpolate(textureAnimationFrame, textureAnimationFrame2, doubleValue);
                  }
               }
            }
         }
      }
   }

   private void updateTextureInerpolate(TextureAnimationFrame textureAnimationFrame, TextureAnimationFrame textureAnimationFrame2, double doubleValue) {
      int value = this.frameWidth * this.frameHeight * 4;
      int value2 = value * textureAnimationFrame.index;
      if (value2 + value <= this.imageData.limit()) {
         int value3 = value * textureAnimationFrame2.index;
         if (value3 + value <= this.imageData.limit()) {
            this.interpolateData.clear();

            for (int value4 = 0; value4 < value; value4++) {
               int value5 = this.imageData.get(value2 + value4) & 255;
               int value6 = this.imageData.get(value3 + value4) & 255;
               int value7 = this.mix(value5, value6, doubleValue);
               byte byteValue = (byte)value7;
               this.interpolateData.put(byteValue);
            }

            this.interpolateData.flip();
            GlStateManager.bindTexture(this.dstTextId);
            GL11.glTexSubImage2D(3553, 0, this.dstX, this.dstY, this.frameWidth, this.frameHeight, 6408, 5121, this.interpolateData);
         }
      }
   }

   private int mix(int value, int value2, double doubleValue) {
      return (int)(value * (1.0 - doubleValue) + value2 * doubleValue);
   }

   public String getSrcTex() {
      return this.srcTex;
   }

   public String getDstTex() {
      return this.dstTex;
   }

   public ResourceLocation getDstTexLoc() {
      return this.dstTexLoc;
   }

   public boolean isActive() {
      return this.active;
   }
}
