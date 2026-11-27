import net.minecraft.enchantment.Enchantment;

public class ParserEnchantmentId implements IParserInt {
   @Override
   public int parse(String text, int value) {
      Enchantment enchantment = Enchantment.getEnchantmentByLocation(text);
      return enchantment == null ? value : enchantment.effectId;
   }
}
