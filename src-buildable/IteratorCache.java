import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;

public class IteratorCache {
   private static final Deque<IteratorCache.PooledIterator<Object>> bsq = new ArrayDeque<>();

   public static Iterator<Object> getReadOnly(List list) {
      synchronized (bsq) {
         IteratorCache.PooledIterator pooledIterator = bsq.pollFirst();
         if (pooledIterator == null) {
            pooledIterator = new IteratorCache.CachedIterator();
         }

         pooledIterator.reset(list);
         return pooledIterator;
      }
   }

   private static void finished(IteratorCache.PooledIterator<Object> pooledIterator) {
      synchronized (bsq) {
         if (bsq.size() <= 1000) {
            pooledIterator.reset(null);
            bsq.addLast(pooledIterator);
         }
      }
   }

   static {
      for (int value = 0; value < 1000; value++) {
         IteratorCache.CachedIterator cachedIterator = new IteratorCache.CachedIterator();
         bsq.add(cachedIterator);
      }
   }

   public static class CachedIterator implements IteratorCache.PooledIterator<Object> {
      private List<Object> list;
      private int index;
      private boolean hasMore;

      @Override
      public void reset(List<Object> list2) {
         if (this.hasMore) {
            throw new RuntimeException("Iterator still used, oldList: " + this.list + ", newList: " + list2);
         }

         this.list = list2;
         this.index = 0;
         this.hasMore = list2 != null && this.index < list2.size();
      }

      @Override
      public Object next() {
         if (!this.hasMore) {
            return null;
         }

         Object object = this.list.get(this.index);
         this.index++;
         this.hasMore = this.index < this.list.size();
         return object;
      }

      @Override
      public boolean hasNext() {
         if (!this.hasMore) {
            IteratorCache.finished(this);
            return false;
         } else {
            return this.hasMore;
         }
      }

      @Override
      public void remove() {
         throw new UnsupportedOperationException("remove");
      }
   }

   public interface PooledIterator<E> extends Iterator<E> {
      void reset(List<E> list);
   }
}
