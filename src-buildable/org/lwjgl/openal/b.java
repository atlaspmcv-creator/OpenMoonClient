package org.lwjgl.openal;

import java.util.HashMap;

public final class b {
   final long bvL;
   private boolean kV;
   private final HashMap<Long, a> bvM = new HashMap<>();

   b(long var1) {
      this.bvL = var1;
      this.kV = true;
   }

   @Override
   public boolean equals(Object var1) {
      return var1 instanceof b ? ((b)var1).bvL == this.bvL : super.equals(var1);
   }

   void a(a var1) {
      synchronized (this.bvM) {
         this.bvM.put(var1.bvK, var1);
      }
   }

   void b(a var1) {
      synchronized (this.bvM) {
         this.bvM.remove(var1.bvK);
      }
   }

   void aRL() {
      this.kV = false;
      synchronized (this.bvM) {
         for (a var3 : this.bvM.values()) {
            var3.aRL();
         }
      }

      this.bvM.clear();
   }

   public boolean aJH() {
      return this.kV;
   }
}
