package net.minecraft.util;

import java.util.Random;

public class EnchantmentNameParts {
   private static final EnchantmentNameParts instance = new EnchantmentNameParts();
   private final Random rand = new Random();
   private final String[] namePartsArray = "the elder scrolls klaatu berata niktu xyzzy bless curse light darkness fire air earth water hot dry cold wet ignite snuff embiggen twist shorten stretch fiddle destroy imbue galvanize enchant free limited range of towards inside sphere cube self other ball mental physical grow shrink demon elemental spirit animal creature beast humanoid undead fresh stale "
      .split(" ");

   public static EnchantmentNameParts getInstance() {
      return instance;
   }

   public String generateNewRandomName() {
      int var1 = this.rand.nextInt(2) + 3;
      StringBuilder var2 = new StringBuilder();

      for (int var3 = 0; var3 < var1; var3++) {
         if (var3 > 0) {
            var2.append(" ");
         }

         var2.append(this.namePartsArray[this.rand.nextInt(this.namePartsArray.length)]);
      }

      return var2.toString();
   }

   public void reseedRandomGenerator(long var1) {
      this.rand.setSeed(var1);
   }
}
