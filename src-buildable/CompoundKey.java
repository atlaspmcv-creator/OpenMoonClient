public class CompoundKey {
   private final Object[] bsh;
   private int bsi = 0;

   public CompoundKey(Object[] objectArray) {
      this.bsh = (Object[])objectArray.clone();
   }

   public CompoundKey(Object object, Object object2) {
      this(new Object[]{object, object2});
   }

   public CompoundKey(Object object, Object object2, Object object3) {
      this(new Object[]{object, object2, object3});
   }

   @Override
   public int hashCode() {
      if (this.bsi == 0) {
         this.bsi = 7;

         for (Object object : this.bsh) {
            if (object != null) {
               this.bsi = 31 * this.bsi + object.hashCode();
            }
         }
      }

      return this.bsi;
   }

   @Override
   public boolean equals(Object object) {
      if (object == null) {
         return false;
      }

      if (object == this) {
         return true;
      }

      if (object instanceof CompoundKey compoundKey) {
         Object[] objectArray = compoundKey.getKeys();
         if (objectArray.length != this.bsh.length) {
            return false;
         }

         for (int value = 0; value < this.bsh.length; value++) {
            if (!compareKeys(this.bsh[value], objectArray[value])) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   private static boolean compareKeys(Object object, Object object2) {
      return object == object2 || object != null && object.equals(object2);
   }

   private Object[] getKeys() {
      return this.bsh;
   }

   public Object[] getKeysCopy() {
      return (Object[])this.bsh.clone();
   }

   @Override
   public String toString() {
      return "[" + OptiFineConfig.arrayToString(this.bsh) + "]";
   }
}
