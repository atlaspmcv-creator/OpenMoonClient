import java.nio.ByteBuffer;
import net.minecraft.client.renderer.GlStateManager;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;

public class HFNoiseTexture implements ICustomTexture {
   private int bei = GL11.glGenTextures();
   private final int bej = 15;

   public HFNoiseTexture(int value, int value2) {
      byte[] byteValueArray = this.genHFNoiseImage(value, value2);
      ByteBuffer byteBuffer = BufferUtils.createByteBuffer(byteValueArray.length);
      byteBuffer.put(byteValueArray);
      byteBuffer.flip();
      GlStateManager.bindTexture(this.bei);
      GL11.glTexImage2D(3553, 0, 6407, value, value2, 0, 6407, 5121, byteBuffer);
      GL11.glTexParameteri(3553, 10242, 10497);
      GL11.glTexParameteri(3553, 10243, 10497);
      GL11.glTexParameteri(3553, 10240, 9729);
      GL11.glTexParameteri(3553, 10241, 9729);
      GlStateManager.bindTexture(0);
   }

   public int getID() {
      return this.bei;
   }

   @Override
   public void deleteTexture() {
      GlStateManager.deleteTexture(this.bei);
      this.bei = 0;
   }

   private int random(int value) {
      value ^= value << 13;
      value ^= value >> 17;
      return value ^ value << 5;
   }

   private byte random(int value, int value2, int value3) {
      int value4 = (this.random(value) + this.random(value2 * 19)) * this.random(value3 * 23) - value3;
      return (byte)(this.random(value4) % 128);
   }

   private byte[] genHFNoiseImage(int value, int value2) {
      byte[] byteValueArray = new byte[value * value2 * 3];
      int value3 = 0;

      for (int value4 = 0; value4 < value2; value4++) {
         for (int value5 = 0; value5 < value; value5++) {
            for (int value6 = 1; value6 < 4; value6++) {
               byteValueArray[value3++] = this.random(value5, value4, value6);
            }
         }
      }

      return byteValueArray;
   }

   @Override
   public int getTextureId() {
      return this.bei;
   }

   @Override
   public int getTextureUnit() {
      return 15;
   }

   @Override
   public int getTarget() {
      return 3553;
   }
}
