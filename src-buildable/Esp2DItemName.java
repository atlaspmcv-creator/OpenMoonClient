import java.util.regex.Pattern;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import org.lwjgl.util.vector.m;

public class Esp2DItemName extends Esp2DElement {
   private static final Pattern colorCodePattern = Pattern.compile("§[0-9]");
   private static final Pattern formatCodePattern = Pattern.compile("§[a-z]");

   public Esp2DItemName(ESP eSP) {
      super(eSP);
   }

   @Override
   public void render(Entity entity) {
      BitmapFont bitmapFont = MoonClient.getInstance().getBitmapFonts().getDefaultFont();
      m m = entity.acw();
      if (m != null) {
         float floatValue = m.x;
         float floatValue2 = m.y;
         float floatValue3 = m.z;
         float floatValue4 = m.yG;
         float floatValue5 = floatValue3 - floatValue;
         float floatValue6 = floatValue4 - floatValue2;
         if (this.getEsp().getTwoDItemName().getValue() && entity instanceof EntityPlayer player && player.getHeldItem() != null) {
            String text = formatCodePattern.matcher(colorCodePattern.matcher(player.getHeldItem().getDisplayName().toUpperCase()).replaceAll("")).replaceAll("");
            float floatValue7 = floatValue + floatValue5 / 2.0F - bitmapFont.getWidth(text) / 2.0F;
            float floatValue8 = floatValue2 + floatValue6 + this.inset * 2.0F + (this.getEsp().getTwoDArmorEnabled().getValue() ? 2.5F : 0.0F);
            bitmapFont.drawOutline(this.textTask, text, floatValue7, floatValue8, 1.0F, -1);
         }
      }
   }

   @Override
   public boolean shouldRender(Entity entity) {
      return this.getEsp().getTwoDItemEnabled().getValue() && entity instanceof EntityPlayer;
   }
}
