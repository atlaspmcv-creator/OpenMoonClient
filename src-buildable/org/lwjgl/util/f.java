package org.lwjgl.util;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;

abstract class f<K, V> {
   f<K, V>.b bAR;
   f<K, V>.c bAS;
   f<K, V>.e bAT;

   public static <K, V> boolean a(Map<K, V> var0, Collection<?> var1) {
      for (Object var3 : var1) {
         if (!var0.containsKey(var3)) {
            return false;
         }
      }

      return true;
   }

   public static <K, V> boolean b(Map<K, V> var0, Collection<?> var1) {
      int var2 = var0.size();

      for (Object var4 : var1) {
         var0.remove(var4);
      }

      return var2 != var0.size();
   }

   public static <K, V> boolean c(Map<K, V> var0, Collection<?> var1) {
      int var2 = var0.size();
      var0.keySet().removeIf(var1x -> !var1.contains(var1x));
      return var2 != var0.size();
   }

   public Object[] lx(int var1) {
      int var2 = this.aTA();
      Object[] var3 = new Object[var2];

      for (int var4 = 0; var4 < var2; var4++) {
         var3[var4] = this.cM(var4, var1);
      }

      return var3;
   }

   public <T> T[] c(T[] var1, int var2) {
      int var3 = this.aTA();
      if (var1.length < var3) {
         Object[] var4 = (Object[])Array.newInstance(var1.getClass().getComponentType(), var3);
         var1 = var4;
      }

      for (int var5 = 0; var5 < var3; var5++) {
         var1[var5] = this.cM(var5, var2);
      }

      if (var1.length > var3) {
         var1[var3] = null;
      }

      return (T[])var1;
   }

   public static <T> boolean a(Set<T> var0, Object var1) {
      if (var0 == var1) {
         return true;
      }

      if (var1 instanceof Set var2) {
         try {
            return var0.size() == var2.size() && var0.containsAll(var2);
         } catch (NullPointerException | ClassCastException var4) {
            return false;
         }
      } else {
         return false;
      }
   }

   public Set<Entry<K, V>> aTD() {
      if (this.bAR == null) {
         this.bAR = new f.b();
      }

      return this.bAR;
   }

   public Set<K> amk() {
      if (this.bAS == null) {
         this.bAS = new f.c();
      }

      return this.bAS;
   }

   public Collection<V> aTE() {
      if (this.bAT == null) {
         this.bAT = new f.e();
      }

      return this.bAT;
   }

   protected abstract int aTA();

   protected abstract Object cM(int var1, int var2);

   protected abstract int M(Object var1);

   protected abstract int N(Object var1);

   protected abstract Map<K, V> aTB();

   protected abstract void f(K var1, V var2);

   protected abstract V g(int var1, V var2);

   protected abstract void lw(int var1);

   protected abstract void aTC();

   final class a<T> implements Iterator<T> {
      final int bAU;
      int bAw;
      int bAV;
      boolean bAW = false;

      a(int var2) {
         this.bAU = var2;
         this.bAw = f.this.aTA();
      }

      @Override
      public boolean hasNext() {
         return this.bAV < this.bAw;
      }

      @Override
      public T next() {
         Object var1 = f.this.cM(this.bAV, this.bAU);
         this.bAV++;
         this.bAW = true;
         return (T)var1;
      }

      @Override
      public void remove() {
         if (!this.bAW) {
            throw new IllegalStateException();
         }

         this.bAV--;
         this.bAw--;
         this.bAW = false;
         f.this.lw(this.bAV);
      }
   }

   final class b implements Set<Entry<K, V>> {
      public boolean b(Entry<K, V> var1) {
         throw new UnsupportedOperationException();
      }

      @Override
      public boolean addAll(Collection<? extends Entry<K, V>> var1) {
         int var2 = f.this.aTA();

         for (Entry var4 : var1) {
            f.this.f((K)var4.getKey(), (V)var4.getValue());
         }

         return var2 != f.this.aTA();
      }

      @Override
      public void clear() {
         f.this.aTC();
      }

      @Override
      public boolean contains(Object var1) {
         if (var1 instanceof Entry var2) {
            int var3 = f.this.M(var2.getKey());
            if (var3 < 0) {
               return false;
            }

            Object var4 = f.this.cM(var3, 1);
            return g.g(var4, var2.getValue());
         } else {
            return false;
         }
      }

      @Override
      public boolean containsAll(Collection<?> var1) {
         for (Object var3 : var1) {
            if (!this.contains(var3)) {
               return false;
            }
         }

         return true;
      }

      @Override
      public boolean isEmpty() {
         return f.this.aTA() == 0;
      }

      @Override
      public Iterator<Entry<K, V>> iterator() {
         return f.this.new d();
      }

      @Override
      public boolean remove(Object var1) {
         throw new UnsupportedOperationException();
      }

      @Override
      public boolean removeAll(Collection<?> var1) {
         throw new UnsupportedOperationException();
      }

      @Override
      public boolean retainAll(Collection<?> var1) {
         throw new UnsupportedOperationException();
      }

      @Override
      public int size() {
         return f.this.aTA();
      }

      @Override
      public Object[] toArray() {
         throw new UnsupportedOperationException();
      }

      @Override
      public <T> T[] toArray(T[] var1) {
         throw new UnsupportedOperationException();
      }

      @Override
      public boolean equals(Object var1) {
         return f.a(this, var1);
      }

      @Override
      public int hashCode() {
         int var1 = 0;

         for (int var2 = f.this.aTA() - 1; var2 >= 0; var2--) {
            Object var3 = f.this.cM(var2, 0);
            Object var4 = f.this.cM(var2, 1);
            var1 += (var3 == null ? 0 : var3.hashCode()) ^ (var4 == null ? 0 : var4.hashCode());
         }

         return var1;
      }
   }

   final class c implements Set<K> {
      @Override
      public boolean add(K var1) {
         throw new UnsupportedOperationException();
      }

      @Override
      public boolean addAll(Collection<? extends K> var1) {
         throw new UnsupportedOperationException();
      }

      @Override
      public void clear() {
         f.this.aTC();
      }

      @Override
      public boolean contains(Object var1) {
         return f.this.M(var1) >= 0;
      }

      @Override
      public boolean containsAll(Collection<?> var1) {
         return f.a(f.this.aTB(), var1);
      }

      @Override
      public boolean isEmpty() {
         return f.this.aTA() == 0;
      }

      @Override
      public Iterator<K> iterator() {
         return f.this.new a<>(0);
      }

      @Override
      public boolean remove(Object var1) {
         int var2 = f.this.M(var1);
         if (var2 >= 0) {
            f.this.lw(var2);
            return true;
         } else {
            return false;
         }
      }

      @Override
      public boolean removeAll(Collection<?> var1) {
         return f.b(f.this.aTB(), var1);
      }

      @Override
      public boolean retainAll(Collection<?> var1) {
         return f.c(f.this.aTB(), var1);
      }

      @Override
      public int size() {
         return f.this.aTA();
      }

      @Override
      public Object[] toArray() {
         return f.this.lx(0);
      }

      @Override
      public <T> T[] toArray(T[] var1) {
         return (T[])f.this.c(var1, 0);
      }

      @Override
      public boolean equals(Object var1) {
         return f.a(this, var1);
      }

      @Override
      public int hashCode() {
         byte var1 = 0;

         for (int var2 = f.this.aTA() - 1; var2 >= 0; var2--) {
            Object var3 = f.this.cM(var2, 0);
            var1 += var3 == null ? 0 : var3.hashCode();
         }

         return var1;
      }
   }

   final class d implements Iterator<Entry<K, V>>, Entry<K, V> {
      int bBa;
      int bAV;
      boolean bBb = false;

      d() {
         this.bBa = f.this.aTA() - 1;
         this.bAV = -1;
      }

      @Override
      public boolean hasNext() {
         return this.bAV < this.bBa;
      }

      public Entry<K, V> aTF() {
         this.bAV++;
         this.bBb = true;
         return this;
      }

      @Override
      public void remove() {
         if (!this.bBb) {
            throw new IllegalStateException();
         }

         f.this.lw(this.bAV);
         this.bAV--;
         this.bBa--;
         this.bBb = false;
      }

      @Override
      public K getKey() {
         if (!this.bBb) {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
         } else {
            return (K)f.this.cM(this.bAV, 0);
         }
      }

      @Override
      public V getValue() {
         if (!this.bBb) {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
         } else {
            return (V)f.this.cM(this.bAV, 1);
         }
      }

      @Override
      public V setValue(V var1) {
         if (!this.bBb) {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
         } else {
            return f.this.g(this.bAV, (V)var1);
         }
      }

      @Override
      public boolean equals(Object var1) {
         if (!this.bBb) {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
         } else {
            return !(var1 instanceof Entry var2) ? false : g.g(var2.getKey(), f.this.cM(this.bAV, 0)) && g.g(var2.getValue(), f.this.cM(this.bAV, 1));
         }
      }

      @Override
      public int hashCode() {
         if (!this.bBb) {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
         }

         Object var1 = f.this.cM(this.bAV, 0);
         Object var2 = f.this.cM(this.bAV, 1);
         return (var1 == null ? 0 : var1.hashCode()) ^ (var2 == null ? 0 : var2.hashCode());
      }

      @Override
      public String toString() {
         return this.getKey() + "=" + this.getValue();
      }
   }

   final class e implements Collection<V> {
      @Override
      public boolean add(V var1) {
         throw new UnsupportedOperationException();
      }

      @Override
      public boolean addAll(Collection<? extends V> var1) {
         throw new UnsupportedOperationException();
      }

      @Override
      public void clear() {
         f.this.aTC();
      }

      @Override
      public boolean contains(Object var1) {
         return f.this.N(var1) >= 0;
      }

      @Override
      public boolean containsAll(Collection<?> var1) {
         for (Object var3 : var1) {
            if (!this.contains(var3)) {
               return false;
            }
         }

         return true;
      }

      @Override
      public boolean isEmpty() {
         return f.this.aTA() == 0;
      }

      @Override
      public Iterator<V> iterator() {
         return f.this.new a<>(1);
      }

      @Override
      public boolean remove(Object var1) {
         int var2 = f.this.N(var1);
         if (var2 >= 0) {
            f.this.lw(var2);
            return true;
         } else {
            return false;
         }
      }

      @Override
      public boolean removeAll(Collection<?> var1) {
         int var2 = f.this.aTA();
         boolean var3 = false;

         for (int var4 = 0; var4 < var2; var4++) {
            Object var5 = f.this.cM(var4, 1);
            if (var1.contains(var5)) {
               f.this.lw(var4);
               var4--;
               var2--;
               var3 = true;
            }
         }

         return var3;
      }

      @Override
      public boolean retainAll(Collection<?> var1) {
         int var2 = f.this.aTA();
         boolean var3 = false;

         for (int var4 = 0; var4 < var2; var4++) {
            Object var5 = f.this.cM(var4, 1);
            if (!var1.contains(var5)) {
               f.this.lw(var4);
               var4--;
               var2--;
               var3 = true;
            }
         }

         return var3;
      }

      @Override
      public int size() {
         return f.this.aTA();
      }

      @Override
      public Object[] toArray() {
         return f.this.lx(1);
      }

      @Override
      public <T> T[] toArray(T[] var1) {
         return (T[])f.this.c(var1, 1);
      }
   }
}
