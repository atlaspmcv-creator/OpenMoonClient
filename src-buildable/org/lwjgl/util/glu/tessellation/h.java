package org.lwjgl.util.glu.tessellation;

public class h implements org.lwjgl.util.glu.d {
   public static final int bEJ = 100;
   private int state;
   private f bEK;
   g bEL;
   double[] bEM = new double[3];
   double[] bEN = new double[3];
   double[] bEO = new double[3];
   private double bEP;
   int bEQ;
   boolean bER;
   c bES;
   m bET;
   i bEU;
   boolean bEV;
   boolean bEW;
   e bEX;
   private boolean bEY;
   int bEZ;
   b[] bFa = new b[100];
   private Object bFb;
   private org.lwjgl.util.glu.e bFc;
   private org.lwjgl.util.glu.e bFd;
   private org.lwjgl.util.glu.e bFe;
   private org.lwjgl.util.glu.e bFf;
   private org.lwjgl.util.glu.e bFg;
   private org.lwjgl.util.glu.e bFh;
   private org.lwjgl.util.glu.e bFi;
   private org.lwjgl.util.glu.e bFj;
   private org.lwjgl.util.glu.e bFk;
   private org.lwjgl.util.glu.e bFl;
   private org.lwjgl.util.glu.e bFm;
   private org.lwjgl.util.glu.e bFn;
   private static final double bFo = 0.0;
   private static final org.lwjgl.util.glu.e bFp = new org.lwjgl.util.glu.f();

   public h() {
      this.state = 0;
      this.bEM[0] = 0.0;
      this.bEM[1] = 0.0;
      this.bEM[2] = 0.0;
      this.bEP = 0.0;
      this.bEQ = 100130;
      this.bEV = false;
      this.bEW = false;
      this.bFc = bFp;
      this.bFd = bFp;
      this.bFe = bFp;
      this.bFf = bFp;
      this.bFg = bFp;
      this.bFh = bFp;
      this.bFi = bFp;
      this.bFj = bFp;
      this.bFk = bFp;
      this.bFl = bFp;
      this.bFm = bFp;
      this.bFn = bFp;
      this.bFb = null;

      for (int var1 = 0; var1 < this.bFa.length; var1++) {
         this.bFa[var1] = new b();
      }
   }

   public static org.lwjgl.util.glu.d aTK() {
      return new h();
   }

   private void aTV() {
      if (this.bEL != null) {
         org.lwjgl.util.glu.tessellation.k.c(this.bEL);
      }

      this.state = 0;
      this.bEK = null;
      this.bEL = null;
   }

   private void lI(int var1) {
      if (this.state != var1) {
         this.lJ(var1);
      }
   }

   private void lJ(int var1) {
      while (this.state != var1) {
         if (this.state < var1) {
            if (this.state == 0) {
               this.lL(100151);
               this.Q(null);
            } else if (this.state == 1) {
               this.lL(100152);
               this.aTM();
            }
         } else if (this.state == 2) {
            this.lL(100154);
            this.aTN();
         } else if (this.state == 1) {
            this.lL(100153);
            this.aTV();
         }
      }
   }

   @Override
   public void aTL() {
      this.lI(0);
   }

   @Override
   public void a(int var1, double var2) {
      switch (var1) {
         case 100140:
            int var4 = (int)var2;
            if (var4 != var2) {
               break;
            }

            switch (var4) {
               case 100130:
               case 100131:
               case 100132:
               case 100133:
               case 100134:
                  this.bEQ = var4;
                  return;
            }
         case 100141:
            this.bEW = var2 != 0.0;
            return;
         case 100142:
            if (!(var2 < 0.0) && !(var2 > 1.0)) {
               this.bEP = var2;
               return;
            }
            break;
         default:
            this.lL(100900);
            return;
      }

      this.lL(100901);
   }

   @Override
   public void a(int var1, double[] var2, int var3) {
      switch (var1) {
         case 100140:
            assert this.bEQ == 100130 || this.bEQ == 100131 || this.bEQ == 100132 || this.bEQ == 100133 || this.bEQ == 100134;
            var2[var3] = this.bEQ;
            break;
         case 100141:
            assert this.bEW || !this.bEW;
            var2[var3] = this.bEW ? 1.0 : 0.0;
            break;
         case 100142:
            assert 0.0 <= this.bEP && this.bEP <= 1.0;
            var2[var3] = this.bEP;
            break;
         default:
            var2[var3] = 0.0;
            this.lL(100900);
      }
   }

   @Override
   public void Z(double var1, double var3, double var5) {
      this.bEM[0] = var1;
      this.bEM[1] = var3;
      this.bEM[2] = var5;
   }

   @Override
   public void a(int var1, org.lwjgl.util.glu.e var2) {
      switch (var1) {
         case 100100:
            this.bFc = var2 == null ? bFp : var2;
            return;
         case 100101:
            this.bFe = var2 == null ? bFp : var2;
            return;
         case 100102:
            this.bFf = var2 == null ? bFp : var2;
            return;
         case 100103:
            this.bFg = var2 == null ? bFp : var2;
            return;
         case 100104:
            this.bFd = var2 == null ? bFp : var2;
            this.bEV = var2 != null;
            return;
         case 100105:
            this.bFh = var2 == null ? bFp : var2;
            return;
         case 100106:
            this.bFi = var2 == null ? bFp : var2;
            return;
         case 100107:
            this.bFk = var2 == null ? bFp : var2;
            return;
         case 100108:
            this.bFl = var2 == null ? bFp : var2;
            return;
         case 100109:
            this.bFm = var2 == null ? bFp : var2;
            return;
         case 100110:
            this.bFj = this.bFc = var2 == null ? bFp : var2;
            this.bEV = var2 != null;
            return;
         case 100111:
            this.bFn = var2 == null ? bFp : var2;
            return;
         default:
            this.lL(100900);
      }
   }

   private boolean a(double[] var1, Object var2) {
      f var3 = this.bEK;
      if (var3 == null) {
         var3 = org.lwjgl.util.glu.tessellation.k.a(this.bEL);
         if (var3 == null) {
            return false;
         }

         if (!org.lwjgl.util.glu.tessellation.k.b(var3, var3.bEx)) {
            return false;
         }
      } else {
         if (org.lwjgl.util.glu.tessellation.k.g(var3) == null) {
            return false;
         }

         var3 = var3.bEz;
      }

      var3.bEA.bEk = var2;
      var3.bEA.bEj[0] = var1[0];
      var3.bEA.bEj[1] = var1[1];
      var3.bEA.bEj[2] = var1[2];
      var3.bED = 1;
      var3.bEx.bED = -1;
      this.bEK = var3;
      return true;
   }

   private void b(double[] var1, Object var2) {
      if (this.bFa[this.bEZ] == null) {
         this.bFa[this.bEZ] = new b();
      }

      b var3 = this.bFa[this.bEZ];
      var3.bEk = var2;
      var3.bEj[0] = var1[0];
      var3.bEj[1] = var1[1];
      var3.bEj[2] = var1[2];
      this.bEZ++;
   }

   private boolean aTW() {
      b[] var1 = this.bFa;
      this.bEL = org.lwjgl.util.glu.tessellation.k.aTY();
      if (this.bEL == null) {
         return false;
      }

      for (int var2 = 0; var2 < this.bEZ; var2++) {
         b var3 = var1[var2];
         if (!this.a(var3.bEj, var3.bEk)) {
            return false;
         }
      }

      this.bEZ = 0;
      this.bEY = false;
      return true;
   }

   @Override
   public void a(double[] var1, int var2, Object var3) {
      boolean var5 = false;
      double[] var8 = new double[3];
      this.lI(2);
      if (this.bEY) {
         if (!this.aTW()) {
            this.lL(100902);
            return;
         }

         this.bEK = null;
      }

      for (int var4 = 0; var4 < 3; var4++) {
         double var6 = var1[var4 + var2];
         if (var6 < -1.0E150) {
            var6 = -1.0E150;
            var5 = true;
         }

         if (var6 > 1.0E150) {
            var6 = 1.0E150;
            var5 = true;
         }

         var8[var4] = var6;
      }

      if (var5) {
         this.lL(100155);
      }

      if (this.bEL == null) {
         if (this.bEZ < 100) {
            this.b(var8, var3);
            return;
         }

         if (!this.aTW()) {
            this.lL(100902);
            return;
         }
      }

      if (!this.a(var8, var3)) {
         this.lL(100902);
      }
   }

   @Override
   public void Q(Object var1) {
      this.lI(0);
      this.state = 1;
      this.bEZ = 0;
      this.bEY = false;
      this.bEL = null;
      this.bFb = var1;
   }

   @Override
   public void aTM() {
      this.lI(1);
      this.state = 2;
      this.bEK = null;
      if (this.bEZ > 0) {
         this.bEY = true;
      }
   }

   @Override
   public void aTN() {
      this.lI(2);
      this.state = 1;
   }

   @Override
   public void aTO() {
      try {
         this.lI(1);
         this.state = 0;
         if (this.bEL == null) {
            if (!this.bEV && p.c(this)) {
               this.bFb = null;
               return;
            }

            if (!this.aTW()) {
               throw new RuntimeException();
            }
         }

         l.b(this);
         if (!q.j(this)) {
            throw new RuntimeException();
         }

         g var1 = this.bEL;
         if (!this.bER) {
            boolean var2 = true;
            if (this.bEW) {
               var2 = r.a(var1, 1, true);
            } else {
               var2 = r.f(var1);
            }

            if (!var2) {
               throw new RuntimeException();
            }

            org.lwjgl.util.glu.tessellation.k.d(var1);
            if (this.bFc != bFp
               || this.bFf != bFp
               || this.bFe != bFp
               || this.bFd != bFp
               || this.bFi != bFp
               || this.bFl != bFp
               || this.bFk != bFp
               || this.bFj != bFp) {
               if (this.bEW) {
                  p.b(this, var1);
               } else {
                  p.a(this, var1);
               }
            }
         }

         org.lwjgl.util.glu.tessellation.k.c(var1);
         this.bFb = null;
         Object var4 = null;
      } catch (Exception var3) {
         var3.printStackTrace();
         this.lL(100902);
      }
   }

   @Override
   public void aTP() {
      this.Q(null);
      this.aTM();
   }

   @Override
   public void lA(int var1) {
      this.aTN();
      this.aTM();
   }

   @Override
   public void aTQ() {
      this.aTN();
      this.aTO();
   }

   void lK(int var1) {
      if (this.bFi != bFp) {
         this.bFi.h(var1, this.bFb);
      } else {
         this.bFc.lB(var1);
      }
   }

   void T(Object var1) {
      if (this.bFk != bFp) {
         this.bFk.h(var1, this.bFb);
      } else {
         this.bFe.R(var1);
      }
   }

   void eP(boolean var1) {
      if (this.bFj != bFp) {
         this.bFj.a(var1, this.bFb);
      } else {
         this.bFd.eN(var1);
      }
   }

   void aTX() {
      if (this.bFl != bFp) {
         this.bFl.S(this.bFb);
      } else {
         this.bFf.aJz();
      }
   }

   void b(double[] var1, Object[] var2, float[] var3, Object[] var4) {
      if (this.bFn != bFp) {
         this.bFn.a(var1, var2, var3, var4, this.bFb);
      } else {
         this.bFh.a(var1, var2, var3, var4);
      }
   }

   void lL(int var1) {
      if (this.bFm != bFp) {
         this.bFm.i(var1, this.bFb);
      } else {
         this.bFg.lC(var1);
      }
   }
}
