package org.lwjgl;

public abstract class e implements d {
   protected final long buQ;

   protected e(long var1) {
      this.buQ = var1;
   }

   public boolean aJH() {
      return this.buQ != 0L;
   }

   public final void aQY() {
      if (c.buN && !this.aJH()) {
         throw new IllegalStateException("This " + this.getClass().getSimpleName() + " pointer is not valid.");
      }
   }

   @Override
   public final long aQX() {
      this.aQY();
      return this.buQ;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else {
         return var1 instanceof e var2 ? this.buQ == var2.buQ : false;
      }
   }

   @Override
   public int hashCode() {
      return (int)(this.buQ ^ this.buQ >>> 32);
   }

   @Override
   public String toString() {
      return this.getClass().getSimpleName() + " pointer (0x" + Long.toHexString(this.buQ).toUpperCase() + ")";
   }
}
