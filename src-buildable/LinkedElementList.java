import java.util.Iterator;

public class LinkedElementList<T> implements Iterable<LinkedElementList.Element<T>> {
   private LinkedElementList.Element<T> bsr;
   private LinkedElementList.Element<T> bss;
   private int size;

   public void addFirst(LinkedElementList.Element<T> element) {
      this.checkNoParent(element);
      if (this.isEmpty()) {
         this.bsr = element;
         this.bss = element;
      } else {
         LinkedElementList.Element element2 = this.bsr;
         element.setNext(element2);
         element2.setPrevious(element);
         this.bsr = element;
      }

      element.setParent(this);
      this.size++;
   }

   public void addLast(LinkedElementList.Element<T> element) {
      this.checkNoParent(element);
      if (this.isEmpty()) {
         this.bsr = element;
         this.bss = element;
      } else {
         LinkedElementList.Element element2 = this.bss;
         element.setPrevious(element2);
         element2.setNext(element);
         this.bss = element;
      }

      element.setParent(this);
      this.size++;
   }

   public void insertAfter(LinkedElementList.Element<T> element, LinkedElementList.Element<T> element2) {
      if (element == null) {
         this.addFirst(element2);
      } else if (element == this.bss) {
         this.addLast(element2);
      } else {
         this.checkParent(element);
         this.checkNoParent(element2);
         LinkedElementList.Element element3 = element.getNext();
         element.setNext(element2);
         element2.setPrevious(element);
         element3.setPrevious(element2);
         element2.setNext(element3);
         element2.setParent(this);
         this.size++;
      }
   }

   public LinkedElementList.Element<T> remove(LinkedElementList.Element<T> element) {
      this.checkParent(element);
      LinkedElementList.Element element2 = element.getPrevious();
      LinkedElementList.Element element3 = element.getNext();
      if (element2 != null) {
         element2.setNext(element3);
      } else {
         this.bsr = element3;
      }

      if (element3 != null) {
         element3.setPrevious(element2);
      } else {
         this.bss = element2;
      }

      element.setPrevious(null);
      element.setNext(null);
      element.setParent(null);
      this.size--;
      return element;
   }

   public void moveAfter(LinkedElementList.Element<T> element, LinkedElementList.Element<T> element2) {
      this.remove(element2);
      this.insertAfter(element, element2);
   }

   public boolean isInSublist(LinkedElementList.Element<T> element, LinkedElementList.Element<T> element2, LinkedElementList.Element<T> element3) {
      this.checkParent(element2);
      if (element3 != null) {
         this.checkParent(element3);
      }

      LinkedElementList.Element element4;
      for (element4 = element2; element4 != null && element4 != element3; element4 = element4.getNext()) {
         if (element4 == element) {
            return true;
         }
      }

      if (element4 != element3) {
         throw new IllegalArgumentException("Sublist is not linked, from: " + element2 + ", to: " + element3);
      } else {
         return false;
      }
   }

   private void checkParent(LinkedElementList.Element<T> element) {
      if (element.bsx != this) {
         throw new IllegalArgumentException("Node has different parent, node: " + element + ", parent: " + element.bsx + ", this: " + this);
      }
   }

   private void checkNoParent(LinkedElementList.Element<T> element) {
      if (element.bsx != null) {
         throw new IllegalArgumentException("Node has different parent, node: " + element + ", parent: " + element.bsx + ", this: " + this);
      }
   }

   public boolean contains(LinkedElementList.Element<T> element) {
      return element.bsx == this;
   }

   public Iterator<LinkedElementList.Element<T>> iterator() {
      return new Iterator<LinkedElementList.Element<T>>() {
         LinkedElementList.Element<T> bdA = LinkedElementList.this.getFirst();

         @Override
         public boolean hasNext() {
            return this.bdA != null;
         }

         public LinkedElementList.Element<T> next() {
            LinkedElementList.Element element = this.bdA;
            if (this.bdA != null) {
               this.bdA = this.bdA.bsw;
            }

            return element;
         }

         @Override
         public void remove() {
            throw new UnsupportedOperationException("remove");
         }
      };
   }

   public LinkedElementList.Element<T> getFirst() {
      return this.bsr;
   }

   public LinkedElementList.Element<T> getLast() {
      return this.bss;
   }

   public int getSize() {
      return this.size;
   }

   public boolean isEmpty() {
      return this.size <= 0;
   }

   @Override
   public String toString() {
      StringBuilder stringBuilder = new StringBuilder();

      for (LinkedElementList.Element element : this) {
         if (stringBuilder.length() > 0) {
            stringBuilder.append(", ");
         }

         stringBuilder.append(element.getValue());
      }

      return this.size + " [" + stringBuilder + "]";
   }

   public static class Element<T> {
      private final T bsu;
      private LinkedElementList.Element<T> bsv;
      private LinkedElementList.Element<T> bsw;
      private LinkedElementList<T> bsx;

      public Element(T object) {
         this.bsu = (T)object;
      }

      public T getValue() {
         return this.bsu;
      }

      public LinkedElementList.Element<T> getPrevious() {
         return this.bsv;
      }

      public LinkedElementList.Element<T> getNext() {
         return this.bsw;
      }

      private void setPrevious(LinkedElementList.Element<T> element) {
         this.bsv = element;
      }

      private void setNext(LinkedElementList.Element<T> element) {
         this.bsw = element;
      }

      private void setParent(LinkedElementList<T> linkedElementList) {
         this.bsx = linkedElementList;
      }

      @Override
      public String toString() {
         return this.bsu + "";
      }
   }
}
