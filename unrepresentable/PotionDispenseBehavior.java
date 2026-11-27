import java.util.Objects;
import net.minecraft.dispenser.BehaviorProjectileDispense;
import net.minecraft.dispenser.IPosition;
import net.minecraft.entity.IProjectile;
import net.minecraft.entity.projectile.EntityPotion;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

class PotionDispenseBehavior extends BehaviorProjectileDispense {
   PotionDispenseBehavior(<unrepresentable> var1, ItemStack var2) {
      super.val$stack = var2;
      Objects.requireNonNull(var1);
      super();
   }

   protected IProjectile a(World var1, IPosition var2) {
      return new EntityPotion(var1, var2.getX(), var2.getY(), var2.getZ(), super.val$stack.copy());
   }

   protected float aaS() {
      return super.func_82498_a() * 0.5F;
   }

   protected float aaT() {
      return super.func_82500_b() * 1.25F;
   }
}
