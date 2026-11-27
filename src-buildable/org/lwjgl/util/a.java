package org.lwjgl.util;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;

public final class a<K, V> implements Map<K, V> {
   private static final boolean bAk = false;
   private static final String bAl = "ArrayMap";
   private static final int bAm = 4;
   private static final int bAn = 10;
   static final int[] bAo = new int[0];
   public static final a bAp = new a(true);
   static Object[] bAq;
   static int bAr;
   static Object[] bAs;
   static int bAt;
   int[] bAu;
   Object[] bAv;
   int bAw;
   f<K, V> bAx;

   int c(Object var1, int var2) {
      int var3 = this.bAw;
      if (var3 == 0) {
         return -1;
      }

      int var4 = b.d(this.bAu, var3, var2);
      if (var4 < 0) {
         return var4;
      }

      if (var1.equals(this.bAv[var4 << 1])) {
         return var4;
      }

      int var5;
      for (var5 = var4 + 1; var5 < var3 && this.bAu[var5] == var2; var5++) {
         if (var1.equals(this.bAv[var5 << 1])) {
            return var5;
         }
      }

      for (int var6 = var4 - 1; var6 >= 0 && this.bAu[var6] == var2; var6--) {
         if (var1.equals(this.bAv[var6 << 1])) {
            return var6;
         }
      }

      return ~var5;
   }

   int aTx() {
      int var1 = this.bAw;
      if (var1 == 0) {
         return -1;
      }

      int var2 = b.d(this.bAu, var1, 0);
      if (var2 < 0) {
         return var2;
      }

      if (null == this.bAv[var2 << 1]) {
         return var2;
      }

      int var3;
      for (var3 = var2 + 1; var3 < var1 && this.bAu[var3] == 0; var3++) {
         if (null == this.bAv[var3 << 1]) {
            return var3;
         }
      }

      for (int var4 = var2 - 1; var4 >= 0 && this.bAu[var4] == 0; var4--) {
         if (null == this.bAv[var4 << 1]) {
            return var4;
         }
      }

      return ~var3;
   }

   private void lr(int var1) {
      if (this.bAu == bAo) {
         throw new UnsupportedOperationException("ArrayMap is immutable");
      }

      if (var1 == 8) {
         synchronized (a.class) {
            if (bAs != null) {
               Object[] var3 = bAs;
               this.bAv = var3;
               bAs = (Object[])var3[0];
               this.bAu = (int[])var3[1];
               var3[0] = var3[1] = null;
               bAt--;
               return;
            }
         }
      } else if (var1 == 4) {
         synchronized (a.class) {
            if (bAq != null) {
               Object[] var9 = bAq;
               this.bAv = var9;
               bAq = (Object[])var9[0];
               this.bAu = (int[])var9[1];
               var9[0] = var9[1] = null;
               bAr--;
               return;
            }
         }
      }

      this.bAu = new int[var1];
      this.bAv = new Object[var1 << 1];
   }

   private static void a(int[] var0, Object[] var1, int var2) {
      if (var0.length == 8) {
         synchronized (a.class) {
            if (bAt < 10) {
               var1[0] = bAs;
               var1[1] = var0;

               for (int var4 = (var2 << 1) - 1; var4 >= 2; var4--) {
                  var1[var4] = null;
               }

               bAs = var1;
               bAt++;
            }
         }
      } else if (var0.length == 4) {
         synchronized (a.class) {
            if (bAr < 10) {
               var1[0] = bAq;
               var1[1] = var0;

               for (int var10 = (var2 << 1) - 1; var10 >= 2; var10--) {
                  var1[var10] = null;
               }

               bAq = var1;
               bAr++;
            }
         }
      }
   }

   public a() {
      this.bAu = d.bAL;
      this.bAv = d.bAN;
      this.bAw = 0;
   }

   public a(int var1) {
      if (var1 == 0) {
         this.bAu = d.bAL;
         this.bAv = d.bAN;
      } else {
         this.lr(var1);
      }

      this.bAw = 0;
   }

   private a(boolean var1) {
      this.bAu = var1 ? bAo : d.bAL;
      this.bAv = d.bAN;
      this.bAw = 0;
   }

   public a(a<K, V> var1) {
      this();
      if (var1 != null) {
         this.a(var1);
      }
   }

   @Override
   public void clear() {
      if (this.bAw > 0) {
         a(this.bAu, this.bAv, this.bAw);
         this.bAu = d.bAL;
         this.bAv = d.bAN;
         this.bAw = 0;
      }
   }

   public void aTy() {
      if (this.bAw > 0) {
         int var1 = this.bAw << 1;
         Object[] var2 = this.bAv;

         for (int var3 = 0; var3 < var1; var3++) {
            var2[var3] = null;
         }

         this.bAw = 0;
      }
   }

   public void ls(int var1) {
      if (this.bAu.length < var1) {
         int[] var2 = this.bAu;
         Object[] var3 = this.bAv;
         this.lr(var1);
         if (this.bAw > 0) {
            System.arraycopy(var2, 0, this.bAu, 0, this.bAw);
            System.arraycopy(var3, 0, this.bAv, 0, this.bAw << 1);
         }

         a(var2, var3, this.bAw);
      }
   }

   @Override
   public boolean containsKey(Object var1) {
      return this.K(var1) >= 0;
   }

   public int K(Object var1) {
      return var1 == null ? this.aTx() : this.c(var1, var1.hashCode());
   }

   int L(Object var1) {
      int var2 = this.bAw * 2;
      Object[] var3 = this.bAv;
      if (var1 == null) {
         for (byte var4 = 1; var4 < var2; var4 += 2) {
            if (var3[var4] == null) {
               return var4 >> 1;
            }
         }
      } else {
         for (byte var5 = 1; var5 < var2; var5 += 2) {
            if (var1.equals(var3[var5])) {
               return var5 >> 1;
            }
         }
      }

      return -1;
   }

   @Override
   public boolean containsValue(Object var1) {
      return this.L(var1) >= 0;
   }

   @Override
   public V get(Object var1) {
      int var2 = this.K(var1);
      return (V)(var2 >= 0 ? this.bAv[(var2 << 1) + 1] : null);
   }

   public K lt(int var1) {
      return (K)this.bAv[var1 << 1];
   }

   public V lu(int var1) {
      return (V)this.bAv[(var1 << 1) + 1];
   }

   public V f(int var1, V var2) {
      var1 = (var1 << 1) + 1;
      Object var3 = this.bAv[var1];
      this.bAv[var1] = var2;
      return (V)var3;
   }

   @Override
   public boolean isEmpty() {
      return this.bAw <= 0;
   }

   @Override
   public V put(K var1, V var2) {
      int var3;
      int var4;
      if (var1 == null) {
         var3 = 0;
         var4 = this.aTx();
      } else {
         var3 = var1.hashCode();
         var4 = this.c(var1, var3);
      }

      if (var4 >= 0) {
         var4 = (var4 << 1) + 1;
         Object var10 = this.bAv[var4];
         this.bAv[var4] = var2;
         return (V)var10;
      }

      var4 = ~var4;
      if (this.bAw >= this.bAu.length) {
         int var5 = this.bAw >= 8 ? this.bAw + (this.bAw >> 1) : (this.bAw >= 4 ? 8 : 4);
         int[] var6 = this.bAu;
         Object[] var7 = this.bAv;
         this.lr(var5);
         if (this.bAu.length > 0) {
            System.arraycopy(var6, 0, this.bAu, 0, var6.length);
            System.arraycopy(var7, 0, this.bAv, 0, var7.length);
         }

         a(var6, var7, this.bAw);
      }

      if (var4 < this.bAw) {
         System.arraycopy(this.bAu, var4, this.bAu, var4 + 1, this.bAw - var4);
         System.arraycopy(this.bAv, var4 << 1, this.bAv, var4 + 1 << 1, this.bAw - var4 << 1);
      }

      this.bAu[var4] = var3;
      this.bAv[var4 << 1] = var1;
      this.bAv[(var4 << 1) + 1] = var2;
      this.bAw++;
      return null;
   }

   public void e(K var1, V var2) {
      int var3 = this.bAw;
      int var4 = var1 == null ? 0 : var1.hashCode();
      if (var3 >= this.bAu.length) {
         throw new IllegalStateException("Array is full");
      }

      if (var3 > 0 && this.bAu[var3 - 1] > var4) {
         RuntimeException var5 = new RuntimeException("here");
         var5.fillInStackTrace();
         System.out.println("New hash " + var4 + " is before end of array hash " + this.bAu[var3 - 1] + " at index " + var3 + " key " + var1);
         var5.printStackTrace();
         this.put((K)var1, (V)var2);
      } else {
         this.bAw = var3 + 1;
         this.bAu[var3] = var4;
         var3 <<= 1;
         this.bAv[var3] = var1;
         this.bAv[var3 + 1] = var2;
      }
   }

   public void ayz() {
      int var1 = this.bAw;
      if (var1 > 1) {
         int var2 = this.bAu[0];
         int var3 = 0;

         for (int var4 = 1; var4 < var1; var4++) {
            int var5 = this.bAu[var4];
            if (var5 != var2) {
               var2 = var5;
               var3 = var4;
            } else {
               Object var6 = this.bAv[var4 << 1];

               for (int var7 = var4 - 1; var7 >= var3; var7--) {
                  Object var8 = this.bAv[var7 << 1];
                  if (var6 == var8) {
                     throw new IllegalArgumentException("Duplicate key in ArrayMap: " + var6);
                  }

                  if (var6 != null && var6.equals(var8)) {
                     throw new IllegalArgumentException("Duplicate key in ArrayMap: " + var6);
                  }
               }
            }
         }
      }
   }

   public void a(a<? extends K, ? extends V> var1) {
      int var2 = var1.bAw;
      this.ls(this.bAw + var2);
      if (this.bAw == 0) {
         if (var2 > 0) {
            System.arraycopy(var1.bAu, 0, this.bAu, 0, var2);
            System.arraycopy(var1.bAv, 0, this.bAv, 0, var2 << 1);
            this.bAw = var2;
         }
      } else {
         for (int var3 = 0; var3 < var2; var3++) {
            this.put((K)var1.lt(var3), (V)var1.lu(var3));
         }
      }
   }

   @Override
   public V remove(Object var1) {
      int var2 = this.K(var1);
      return var2 >= 0 ? this.lv(var2) : null;
   }

   public V lv(int var1) {
      Object var2 = this.bAv[(var1 << 1) + 1];
      if (this.bAw <= 1) {
         a(this.bAu, this.bAv, this.bAw);
         this.bAu = d.bAL;
         this.bAv = d.bAN;
         this.bAw = 0;
      } else if (this.bAu.length > 8 && this.bAw < this.bAu.length / 3) {
         int var3 = this.bAw > 8 ? this.bAw + (this.bAw >> 1) : 8;
         int[] var4 = this.bAu;
         Object[] var5 = this.bAv;
         this.lr(var3);
         this.bAw--;
         if (var1 > 0) {
            System.arraycopy(var4, 0, this.bAu, 0, var1);
            System.arraycopy(var5, 0, this.bAv, 0, var1 << 1);
         }

         if (var1 < this.bAw) {
            System.arraycopy(var4, var1 + 1, this.bAu, var1, this.bAw - var1);
            System.arraycopy(var5, var1 + 1 << 1, this.bAv, var1 << 1, this.bAw - var1 << 1);
         }
      } else {
         this.bAw--;
         if (var1 < this.bAw) {
            System.arraycopy(this.bAu, var1 + 1, this.bAu, var1, this.bAw - var1);
            System.arraycopy(this.bAv, var1 + 1 << 1, this.bAv, var1 << 1, this.bAw - var1 << 1);
         }

         this.bAv[this.bAw << 1] = null;
         this.bAv[(this.bAw << 1) + 1] = null;
      }

      return (V)var2;
   }

   @Override
   public int size() {
      return this.bAw;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof Map var2)) {
         return false;
      } else {
         if (this.size() != var2.size()) {
            return false;
         }

         try {
            for (int var3 = 0; var3 < this.bAw; var3++) {
               Object var4 = this.lt(var3);
               Object var5 = this.lu(var3);
               Object var6 = var2.get(var4);
               if (var5 == null) {
                  if (var6 != null || !var2.containsKey(var4)) {
                     return false;
                  }
               } else if (!var5.equals(var6)) {
                  return false;
               }
            }

            return true;
         } catch (NullPointerException | ClassCastException var7) {
            return false;
         }
      }
   }

   @Override
   public int hashCode() {
      int[] var1 = this.bAu;
      Object[] var2 = this.bAv;
      int var3 = 0;
      int var4 = 0;
      byte var5 = 1;

      for (int var6 = this.bAw; var4 < var6; var5 += 2) {
         Object var7 = var2[var5];
         var3 += var1[var4] ^ (var7 == null ? 0 : var7.hashCode());
         var4++;
      }

      return var3;
   }

   @Override
   public String toString() {
      if (this.isEmpty()) {
         return "{}";
      }

      StringBuilder var1 = new StringBuilder(this.bAw * 28);
      var1.append('{');

      for (int var2 = 0; var2 < this.bAw; var2++) {
         if (var2 > 0) {
            var1.append(", ");
         }

         Object var3 = this.lt(var2);
         if (var3 != this) {
            var1.append(var3);
         } else {
            var1.append("(this Map)");
         }

         var1.append('=');
         Object var4 = this.lu(var2);
         if (var4 != this) {
            var1.append(var4);
         } else {
            var1.append("(this Map)");
         }
      }

      var1.append('}');
      return var1.toString();
   }

   private f<K, V> aTz() {
      if (this.bAx == null) {
         this.bAx = new f<K, V>() {
            @Override
            protected int aTA() {
               return a.this.bAw;
            }

            @Override
            protected Object cM(int var1, int var2) {
               return a.this.bAv[(var1 << 1) + var2];
            }

            @Override
            protected int M(Object var1) {
               return a.this.K(var1);
            }

            @Override
            protected int N(Object var1) {
               return a.this.L(var1);
            }

            @Override
            protected Map<K, V> aTB() {
               return a.this;
            }

            @Override
            protected void f(K var1, V var2) {
               a.this.put(var1, var2);
            }

            @Override
            protected V g(int var1, V var2) {
               return (V)a.this.f(var1, var2);
            }

            @Override
            protected void lw(int var1) {
               a.this.lv(var1);
            }

            @Override
            protected void aTC() {
               a.this.clear();
            }
         };
      }

      return this.bAx;
   }

   public boolean containsAll(Collection<?> var1) {
      return f.a(this, var1);
   }

   @Override
   public void putAll(Map<? extends K, ? extends V> var1) {
      this.ls(this.bAw + var1.size());

      for (Entry var3 : var1.entrySet()) {
         this.put((K)var3.getKey(), (V)var3.getValue());
      }
   }

   public boolean removeAll(Collection<?> var1) {
      return f.b(this, var1);
   }

   public boolean retainAll(Collection<?> var1) {
      return f.c(this, var1);
   }

   @Override
   public Set<Entry<K, V>> entrySet() {
      return this.aTz().aTD();
   }

   @Override
   public Set<K> keySet() {
      return this.aTz().amk();
   }

   @Override
   public Collection<V> values() {
      return this.aTz().aTE();
   }
}
