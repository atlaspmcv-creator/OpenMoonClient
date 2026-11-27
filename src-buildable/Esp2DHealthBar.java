import com.google.common.cache.Cache;
import com.google.common.cache.CacheBuilder;
import java.time.Duration;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.MathHelper;
import org.lwjgl.util.vector.m;

public class Esp2DHealthBar extends Esp2DElement {
   private final Cache<EntityLivingBase, Double> healthCache = CacheBuilder.newBuilder().expireAfterWrite(Duration.ofMinutes(2L)).build();

   public Esp2DHealthBar(ESP eSP) {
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
      if (entity instanceof EntityLivingBase entity2) {
         float floatValue7 = 2.0F;
         float floatValue8 = floatValue - this.inset - floatValue7;
         float floatValue9 = floatValue6;
         int value = this.getHealthColor(entity2);
         this.rectTask.addDrawCommand(Rect.create(floatValue8, floatValue2, 0.5F, floatValue9, Integer.MIN_VALUE));
         this.rectTask.addDrawCommand(Rect.create(floatValue8, floatValue2, floatValue7, 0.5F, Integer.MIN_VALUE));
         this.rectTask.addDrawCommand(Rect.create(floatValue8 + floatValue7 - this.inset, floatValue2, 0.5F, floatValue9, Integer.MIN_VALUE));
         this.rectTask.addDrawCommand(Rect.create(floatValue8, floatValue2 + floatValue9 - this.inset, floatValue7, 0.5F, Integer.MIN_VALUE));
         this.rectTask.addDrawCommand(Rect.create(floatValue8, floatValue2, floatValue7, floatValue9, Integer.MIN_VALUE));
         float floatValue10 = this.getAnimatedHealth(entity2, true);
         float floatValue11 = floatValue9 * floatValue10;
         if (this.getEsp().getTwoDHealthColorType().getValue() != ESP.HealthColorType.GRADIENT) {
            this.rectTask
               .addDrawCommand(
                  Rect.create(
                     floatValue8 + this.inset,
                     floatValue2 + this.inset + (floatValue9 - floatValue11),
                     floatValue7 - this.inset * 2.0F,
                     floatValue11 - this.inset * 2.0F,
                     this.getEsp().getTwoDHealthColorType().getValue() == ESP.HealthColorType.STATIC ? this.getEsp().getTwoDHealthColorOne().getValue() : value
                  )
               );
         } else {
            this.roundedRectTask
               .addDrawCommand(
                  GradientRect.of(
                     floatValue8 + this.inset,
                     floatValue2 + this.inset + (floatValue9 - floatValue11),
                     floatValue7 - this.inset * 2.0F,
                     floatValue11 - this.inset * 2.0F,
                     this.getEsp().getTwoDHealthColorOne().getValue(),
                     this.getEsp().getTwoDHealthColorTwo().getValue(),
                     true
                  )
               );
         }

         if (entity2.getHealth() < entity2.getMaxHealth() && this.getEsp().getTwoDShowHealth().getValue()) {
            String text = Math.round(MathHelper.clamp_float(entity2.getHealth() / entity2.getMaxHealth(), 0.0F, 1.0F) * 100.0F) + "";
            bitmapFont.drawOutline(this.textTask, text, floatValue8 + floatValue7 - bitmapFont.getWidth(text), floatValue2 + this.inset + (floatValue9 - floatValue11) - bitmapFont.height(), 1.0F, -1);
         }
      }
   }

   @Override
   public boolean shouldRender(Entity entity) {
      return this.getEsp().getTwoDHealthEnabled().getValue() && entity instanceof EntityLivingBase;
   }

   private int getHealthColor(EntityLivingBase entity) {
      return java.awt.Color.HSBtoRGB(Math.max(0.0F, Math.min(entity.getHealth(), entity.getMaxHealth()) / entity.getMaxHealth()) / 3.0F, 1.0F, 1.0F) | 0xFF000000;
   }

   private float getAnimatedHealth(EntityLivingBase entity, boolean flag) {
      Double doubleValue = (Double)this.healthCache.getIfPresent(entity);
      double doubleValue2 = Math.min(entity.getHealth() / entity.getMaxHealth(), 1.0F);
      if (doubleValue == null) {
         doubleValue = doubleValue2;
      }

      double doubleValue3 = flag ? Render2DUtils.lerp(doubleValue2, doubleValue, 0.1F) : doubleValue;
      this.healthCache.put(entity, doubleValue3);
      return (float)doubleValue3;
   }
}
