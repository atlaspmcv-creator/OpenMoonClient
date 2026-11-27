import com.google.common.cache.Cache;
import com.google.common.cache.CacheBuilder;
import java.time.Duration;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import org.lwjgl.util.vector.m;

public class Esp2DArmorBar extends Esp2DElement {
   private final Cache<EntityLivingBase, Double> armorCache = CacheBuilder.newBuilder().expireAfterWrite(Duration.ofMinutes(2L)).build();

   public Esp2DArmorBar(ESP eSP) {
      super(eSP);
   }

   @Override
   public void render(Entity entity) {
      m m = entity.acw();
      float floatValue = m.x;
      float floatValue2 = m.y;
      float floatValue3 = m.z;
      float floatValue4 = m.yG;
      float floatValue5 = floatValue3 - floatValue;
      float floatValue6 = floatValue4 - floatValue2;
      if (entity instanceof EntityLivingBase entity2) {
         float floatValue7 = 2.0F;
         float floatValue8 = floatValue2 + floatValue6 + this.inset;
         float floatValue9 = floatValue5;
         this.rectTask.addDrawCommand(Rect.create(floatValue, floatValue8, floatValue9, 0.5F, Integer.MIN_VALUE));
         this.rectTask.addDrawCommand(Rect.create(floatValue, floatValue8, 0.5F, floatValue7, Integer.MIN_VALUE));
         this.rectTask.addDrawCommand(Rect.create(floatValue + floatValue9 - this.inset, floatValue8, 0.5F, floatValue7, Integer.MIN_VALUE));
         this.rectTask.addDrawCommand(Rect.create(floatValue, floatValue8 + floatValue7 - this.inset, floatValue9, 0.5F, Integer.MIN_VALUE));
         this.rectTask.addDrawCommand(Rect.create(floatValue, floatValue8, floatValue9, floatValue7, Integer.MIN_VALUE));
         float floatValue10 = this.getInterpolatedArmor(entity2, true);
         float floatValue11 = floatValue9 * floatValue10;
         if (this.getEsp().getTwoDArmorColorType().getValue() != ESP.ArmorColorType.GRADIENT) {
            this.rectTask.addDrawCommand(Rect.create(floatValue + this.inset, floatValue8 + this.inset, floatValue11 - this.inset * 2.0F, floatValue7 - this.inset * 2.0F, this.getEsp().getTwoDArmorColorOne().getValue()));
         } else {
            this.roundedRectTask
               .addDrawCommand(
                  GradientRect.of(
                     floatValue + this.inset,
                     floatValue8 + this.inset,
                     floatValue11 - this.inset * 2.0F,
                     floatValue7 - this.inset * 2.0F,
                     this.getEsp().getTwoDArmorColorOne().getValue(),
                     this.getEsp().getTwoDArmorColorTwo().getValue(),
                     false
                  )
               );
         }
      }
   }

   @Override
   public boolean shouldRender(Entity entity) {
      return this.getEsp().getTwoDArmorEnabled().getValue() && entity instanceof EntityLivingBase;
   }

   private float getInterpolatedArmor(EntityLivingBase entity, boolean flag) {
      Double doubleValue = (Double)this.armorCache.getIfPresent(entity);
      double doubleValue2 = Math.min(entity.getTotalArmorValue() / 20.0F, 1.0F);
      if (doubleValue == null) {
         doubleValue = doubleValue2;
      }

      double doubleValue3 = flag ? Render2DUtils.lerp(doubleValue2, doubleValue, 0.1F) : doubleValue;
      this.armorCache.put(entity, doubleValue3);
      return (float)doubleValue3;
   }
}
