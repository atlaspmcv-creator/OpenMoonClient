import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import org.lwjgl.util.vector.m;

public class Esp2DIndicators extends Esp2DElement {
   private final List<TargetFilter> filters = List.of(new TargetFilter() {
      @Override
      public boolean matches(Entity entity) {
         return entity instanceof EntityPlayer player && player.isBlocking() && Esp2DIndicators.this.getEsp().getTwoDIndicatorTypes().isSelected(ESP.IndicatorType.BLOCK);
      }

      @Override
      public String getLabel(Entity entity) {
         return "§aBLCK";
      }
   }, new TargetFilter() {
      @Override
      public boolean matches(Entity entity) {
         return entity instanceof EntityPlayer player && player.isSneaking() && Esp2DIndicators.this.getEsp().getTwoDIndicatorTypes().isSelected(ESP.IndicatorType.SNEAK);
      }

      @Override
      public String getLabel(Entity entity) {
         return "§cSNK";
      }
   }, new TargetFilter() {
      @Override
      public boolean matches(Entity entity) {
         return entity instanceof EntityPlayer player && player.getHealth() / player.getMaxHealth() < 0.25 && Esp2DIndicators.this.getEsp().getTwoDIndicatorTypes().isSelected(ESP.IndicatorType.LOW_HP);
      }

      @Override
      public String getLabel(Entity entity) {
         return "§4LOW";
      }
   });

   public Esp2DIndicators(ESP eSP) {
      super(eSP);
   }

   @Override
   public void render(Entity entity) {
      BitmapFont bitmapFont = MoonClient.getInstance().getBitmapFonts().getDefaultFont();
      m m = entity.acw();
      float floatValue = m.x;
      float floatValue2 = m.y;
      float floatValue3 = m.z;
      float floatValue4 = m.yG;
      float floatValue5 = floatValue3 - floatValue;
      float floatValue6 = floatValue4 - floatValue2;
      float floatValue7 = floatValue + floatValue5 + this.inset * 2.0F;
      float floatValue8 = floatValue2 + this.inset;
      float floatValue9 = 0.0F;

      for (TargetFilter targetFilter : this.filters) {
         if (targetFilter.matches(entity)) {
            String text = targetFilter.getLabel(entity);
            bitmapFont.drawOutline(this.textTask, text, floatValue7, floatValue8 + floatValue9, 1.0F, -1);
            floatValue9 += bitmapFont.height() + 2.0F;
         }
      }
   }

   @Override
   public boolean shouldRender(Entity entity) {
      return this.getEsp().getTwoDIndicatorEnabled().getValue();
   }
}
