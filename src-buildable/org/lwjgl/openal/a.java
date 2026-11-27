package org.lwjgl.openal;

import java.nio.IntBuffer;
import org.lwjgl.BufferUtils;

public final class a {
   final long bvK;
   private boolean kV;

   a(long var1) {
      this.bvK = var1;
      this.kV = true;
   }

   @Override
   public boolean equals(Object var1) {
      return var1 instanceof a ? ((a)var1).bvK == this.bvK : super.equals(var1);
   }

   static IntBuffer as(int var0, int var1, int var2) {
      IntBuffer var3 = BufferUtils.createIntBuffer(7);
      var3.put(4103);
      var3.put(var0);
      var3.put(4104);
      var3.put(var1);
      var3.put(4105);
      var3.put(var2);
      var3.put(0);
      return var3;
   }

   void aRL() {
      this.kV = false;
   }

   public boolean aJH() {
      return this.kV;
   }
}
