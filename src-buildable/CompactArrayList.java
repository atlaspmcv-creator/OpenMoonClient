import java.util.ArrayList;

public class CompactArrayList {
   private ArrayList bsd = null;
   private int bse = 0;
   private float bsf = 1.0F;
   private int bsg = 0;

   public CompactArrayList() {
      this(10, 0.75F);
   }

   public CompactArrayList(int value) {
      this(value, 0.75F);
   }

   public CompactArrayList(int value, float floatValue) {
      this.bsd = new ArrayList(value);
      this.bse = value;
      this.bsf = floatValue;
   }

   public void add(int value, Object object) {
      if (object != null) {
         this.bsg++;
      }

      this.bsd.add(value, object);
   }

   public boolean add(Object object) {
      if (object != null) {
         this.bsg++;
      }

      return this.bsd.add(object);
   }

   public Object set(int value, Object object) {
      Object object2 = this.bsd.set(value, object);
      if (object != object2) {
         if (object2 == null) {
            this.bsg++;
         }

         if (object == null) {
            this.bsg--;
         }
      }

      return object2;
   }

   public Object remove(int value) {
      Object object = this.bsd.remove(value);
      if (object != null) {
         this.bsg--;
      }

      return object;
   }

   public void clear() {
      this.bsd.clear();
      this.bsg = 0;
   }

   public void compact() {
      if (this.bsg <= 0 && this.bsd.size() == 0) {
         this.clear();
      } else if (this.bsd.size() > this.bse) {
         float floatValue = (float)this.bsg / this.bsd.size();
         if (floatValue <= this.bsf) {
            int value = 0;

            for (int value2 = 0; value2 < this.bsd.size(); value2++) {
               Object object = this.bsd.get(value2);
               if (object != null) {
                  if (value2 != value) {
                     this.bsd.set(value, object);
                  }

                  value++;
               }
            }

            if (this.bsd.size() > value) {
               this.bsd.subList(value, this.bsd.size()).clear();
            }
         }
      }
   }

   public boolean contains(Object object) {
      return this.bsd.contains(object);
   }

   public Object get(int value) {
      return this.bsd.get(value);
   }

   public boolean isEmpty() {
      return this.bsd.isEmpty();
   }

   public int size() {
      return this.bsd.size();
   }

   public int getCountValid() {
      return this.bsg;
   }
}
