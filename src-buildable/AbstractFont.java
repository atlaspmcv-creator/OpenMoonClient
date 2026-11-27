import org.lwjgl.util.vector.d;

public abstract class AbstractFont {
   public abstract void drawString(RenderTask task, String text, float floatValue, float floatValue2, int value, boolean flag);

   public abstract void bindTexture(d d);

   public abstract void unbindTexture(d d);

   public abstract float getStringWidth(String text);

   public abstract float height();
}
