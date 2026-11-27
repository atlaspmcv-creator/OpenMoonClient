package org.lwjgl.opengl;

public final class i {
   private final int byz;
   private final int byA;
   private final int byB;
   private final int byC;
   private final boolean byD;

   public i(int var1, int var2) {
      this(var1, var2, 0, 0, false);
   }

   i(int var1, int var2, int var3, int var4) {
      this(var1, var2, var3, var4, true);
   }

   private i(int var1, int var2, int var3, int var4, boolean var5) {
      this.byz = var1;
      this.byA = var2;
      this.byB = var3;
      this.byC = var4;
      this.byD = var5;
   }

   public boolean aSY() {
      return this.byD;
   }

   public int Ef() {
      return this.byz;
   }

   public int Ee() {
      return this.byA;
   }

   public int aSZ() {
      return this.byB;
   }

   public int aTa() {
      return this.byC;
   }

   @Override
   public boolean equals(Object var1) {
      return !(var1 instanceof i var2) ? false : var2.byz == this.byz && var2.byA == this.byA && var2.byB == this.byB && var2.byC == this.byC;
   }

   @Override
   public int hashCode() {
      return this.byz ^ this.byA ^ this.byC ^ this.byB;
   }

   @Override
   public String toString() {
      return this.byz + " x " + this.byA + " x " + this.byB + " @" + this.byC + "Hz";
   }
}
