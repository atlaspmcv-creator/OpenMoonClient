import java.util.function.BiPredicate;
import lombok.Generated;
import net.minecraft.client.Minecraft;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.Potion;

public enum ThePitItemType implements DisplayNameProvider {
   GOLDEN_HEAD(
      "Golden head",
      397,
      (mc, stack) -> mc.thePlayer.getAbsorptionAmount() <= 0.0F && mc.thePlayer.getHealth() <= 16.0F && !stack.getDisplayName().contains("Pizza")
   ),
   AAA_RATED_STEAK(
      "AAA rated steak",
      423,
      (mc, stack) -> (!mc.thePlayer.isPotionActive(Potion.moveSpeed) || !mc.thePlayer.isPotionActive(Potion.resistance))
         && mc.thePlayer.getHealth() <= 19.0F
   ),
   FRACTURED_SOUL("Fractured soul", 378, (mc, stack) -> mc.thePlayer.getAbsorptionAmount() <= 0.0F && mc.thePlayer.getHealth() <= 12.0F),
   RAGE_POTATO(
      "Rage potato",
      393,
      (mc, stack) -> (!mc.thePlayer.isPotionActive(Potion.moveSpeed) || !mc.thePlayer.isPotionActive(Potion.resistance))
         && mc.thePlayer.getHealth() <= 18.0F
         && mc.thePlayer.getAbsorptionAmount() <= 0.0F
   );

   private final String displayName;
   private final int itemId;
   private final BiPredicate<Minecraft, ItemStack> predicate;

   @Override
   public String displayName() {
      return this.displayName;
   }

   @Generated
   public int itemId() {
      return this.itemId;
   }

   @Generated
   public BiPredicate<Minecraft, ItemStack> predicate() {
      return this.predicate;
   }

   @Generated
   ThePitItemType(String text, int value, BiPredicate<Minecraft, ItemStack> biPredicate) {
      this.displayName = text;
      this.itemId = value;
      this.predicate = biPredicate;
   }
}
