import java.nio.ByteBuffer;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL12;

public class CustomTextureRaw implements ICustomTexture {
   private final TextureType bea;
   private final int beb;
   private int textureId;

   public CustomTextureRaw(TextureType textureType, InternalFormat internalFormat, int value, int value2, int value3, PixelFormat pixelFormat, PixelType pixelType, ByteBuffer byteBuffer, int value4, boolean flag, boolean flag2) {
      this.bea = textureType;
      this.beb = value4;
      this.textureId = GL11.glGenTextures();
      GL11.glBindTexture(this.getTarget(), this.textureId);
      int value5 = flag2 ? 33071 : 10497;
      int value6 = flag ? 9729 : 9728;
      switch (textureType) {
         case TEXTURE_1D:
            GL11.glTexImage1D(3552, 0, internalFormat.getId(), value, 0, pixelFormat.getId(), pixelType.getId(), byteBuffer);
            GL11.glTexParameteri(3552, 10242, value5);
            GL11.glTexParameteri(3552, 10240, value6);
            GL11.glTexParameteri(3552, 10241, value6);
            break;
         case TEXTURE_2D:
            GL11.glTexImage2D(3553, 0, internalFormat.getId(), value, value2, 0, pixelFormat.getId(), pixelType.getId(), byteBuffer);
            GL11.glTexParameteri(3553, 10242, value5);
            GL11.glTexParameteri(3553, 10243, value5);
            GL11.glTexParameteri(3553, 10240, value6);
            GL11.glTexParameteri(3553, 10241, value6);
            break;
         case TEXTURE_3D:
            GL12.glTexImage3D(32879, 0, internalFormat.getId(), value, value2, value3, 0, pixelFormat.getId(), pixelType.getId(), byteBuffer);
            GL11.glTexParameteri(32879, 10242, value5);
            GL11.glTexParameteri(32879, 10243, value5);
            GL11.glTexParameteri(32879, 32882, value5);
            GL11.glTexParameteri(32879, 10240, value6);
            GL11.glTexParameteri(32879, 10241, value6);
            break;
         case TEXTURE_RECTANGLE:
            GL11.glTexImage2D(34037, 0, internalFormat.getId(), value, value2, 0, pixelFormat.getId(), pixelType.getId(), byteBuffer);
            GL11.glTexParameteri(34037, 10242, value5);
            GL11.glTexParameteri(34037, 10243, value5);
            GL11.glTexParameteri(34037, 10240, value6);
            GL11.glTexParameteri(34037, 10241, value6);
      }

      GL11.glBindTexture(this.getTarget(), 0);
   }

   @Override
   public int getTarget() {
      return this.bea.getId();
   }

   @Override
   public int getTextureId() {
      return this.textureId;
   }

   @Override
   public int getTextureUnit() {
      return this.beb;
   }

   @Override
   public void deleteTexture() {
      if (this.textureId > 0) {
         GL11.glDeleteTextures(this.textureId);
         this.textureId = 0;
      }
   }
}
