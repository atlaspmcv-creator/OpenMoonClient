package net.minecraft.client.renderer.chunk;

import java.util.Set;
import net.minecraft.util.EnumFacing;

public class SetVisibility {
   private static final int COUNT_FACES = EnumFacing.values().length;
   private long bits;

   public void setManyVisible(Set<EnumFacing> var1) {
      for (EnumFacing var3 : var1) {
         for (EnumFacing var5 : var1) {
            this.setVisible(var3, var5, true);
         }
      }
   }

   public void setVisible(EnumFacing var1, EnumFacing var2, boolean var3) {
      this.e(var1.ordinal() + var2.ordinal() * COUNT_FACES, var3);
      this.e(var2.ordinal() + var1.ordinal() * COUNT_FACES, var3);
   }

   public void setAllVisible(boolean var1) {
      if (var1) {
         this.bits = -1L;
      } else {
         this.bits = 0L;
      }
   }

   public boolean isVisible(EnumFacing var1, EnumFacing var2) {
      return this.dC(var1.ordinal() + var2.ordinal() * COUNT_FACES);
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(' ');

      for (EnumFacing var5 : EnumFacing.values()) {
         var1.append(' ').append(var5.toString().toUpperCase().charAt(0));
      }

      var1.append('\n');

      for (EnumFacing var14 : EnumFacing.values()) {
         var1.append(var14.toString().toUpperCase().charAt(0));

         for (EnumFacing var9 : EnumFacing.values()) {
            if (var14 == var9) {
               var1.append("  ");
            } else {
               boolean var10 = this.isVisible(var14, var9);
               var1.append(' ').append((char)(var10 ? 'Y' : 'n'));
            }
         }

         var1.append('\n');
      }

      return var1.toString();
   }

   private boolean dC(int var1) {
      return (this.bits & 1L << var1) != 0L;
   }

   private void e(int var1, boolean var2) {
      if (var2) {
         this.dD(var1);
      } else {
         this.dE(var1);
      }
   }

   private void dD(int var1) {
      this.bits |= 1L << var1;
   }

   private void dE(int var1) {
      this.bits &= ~(1L << var1);
   }
}
