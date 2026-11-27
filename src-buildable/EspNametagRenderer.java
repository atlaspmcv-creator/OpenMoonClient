import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import org.lwjgl.util.vector.m;

public class EspNametagRenderer extends Esp2DElement {
   public EspNametagRenderer(ESP eSP) {
      super(eSP);
   }

   @Override
   public void render(Entity entity) {
      Font font = MoonClient.getInstance().getMsdfFonts().a(FontType.VERDANA);
      m m = entity.acw();
      float floatValue = m.x;
      float floatValue2 = m.y;
      float floatValue3 = m.z;
      float floatValue4 = m.yG;
      float floatValue5 = floatValue3 - floatValue;
      float floatValue6 = floatValue4 - floatValue2;
      if (entity instanceof EntityLivingBase entity2 && entity2.getName() != null) {
         String text = entity2.aci();
         if (this.getEsp().lu().getValue()) {
            text = entity2.getName();
         }

         if (entity2 instanceof EntityPlayer player) {
            Friend friend = MoonClient.getInstance().getFriendManager().getFriend(player);
            Target target = MoonClient.getInstance().getTargetManager().getTarget(player);
            if (friend != null) {
               text = friend.dS().isEmpty() ? "§d§l" + friend.name() : "§d§l" + friend.dS();
            }

            if (target != null) {
               text = text + " §c§l[Target]";
            }
         }

         float floatValue7 = 5.25F;
         float floatValue8 = font.a(text, floatValue7);
         float floatValue9 = floatValue + floatValue5 / 2.0F - floatValue8 / 2.0F;
         float floatValue10 = floatValue2 - font.b(text, floatValue7) - this.inset;
         font.b(this.boldTextTask, text, floatValue7, floatValue9, floatValue10, this.getEsp().lu().getValue() ? this.getEsp().lv().getValue() : -1);
      }
   }

   @Override
   public boolean shouldRender(Entity entity) {
      return this.getEsp().lt().getValue() && entity instanceof EntityLivingBase;
   }
}
