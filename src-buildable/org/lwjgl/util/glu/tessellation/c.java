package org.lwjgl.util.glu.tessellation;

class c {
   d bEl;
   Object bEm;
   c.a bEn;

   private c() {
   }

   static c a(Object var0, c.a var1) {
      c var2 = new c();
      var2.bEl = new d();
      var2.bEl.bEo = null;
      var2.bEl.bEp = var2.bEl;
      var2.bEl.bEq = var2.bEl;
      var2.bEm = var0;
      var2.bEn = var1;
      return var2;
   }

   static void a(c var0) {
      var0.bEl = null;
      var0.bEm = null;
      var0.bEn = null;
   }

   static d a(c var0, Object var1) {
      return a(var0, var0.bEl, var1);
   }

   static d a(c var0, d var1, Object var2) {
      do {
         var1 = var1.bEq;
      } while (var1.bEo != null && !var0.bEn.leq(var0.bEm, var1.bEo, var2));

      d var3 = new d();
      var3.bEo = var2;
      var3.bEp = var1.bEp;
      var1.bEp.bEq = var3;
      var3.bEq = var1;
      var1.bEp = var3;
      return var3;
   }

   static Object a(d var0) {
      return var0.bEo;
   }

   static d b(d var0) {
      return var0.bEp;
   }

   static d c(d var0) {
      return var0.bEq;
   }

   static d b(c var0) {
      return var0.bEl.bEp;
   }

   static d c(c var0) {
      return var0.bEl.bEq;
   }

   static void a(c var0, d var1) {
      var1.bEp.bEq = var1.bEq;
      var1.bEq.bEp = var1.bEp;
   }

   static d b(c var0, Object var1) {
      d var2 = var0.bEl;

      do {
         var2 = var2.bEp;
      } while (var2.bEo != null && !var0.bEn.leq(var0.bEm, var1, var2.bEo));

      return var2;
   }

   public interface a {
      boolean leq(Object var1, Object var2, Object var3);
   }
}
