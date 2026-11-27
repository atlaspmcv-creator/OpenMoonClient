import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class LinkedListTest {
   public static void main(String[] textArray) throws Exception {
      LinkedElementList linkedElementList = new LinkedElementList();
      ArrayList list = new ArrayList();
      ArrayList list2 = new ArrayList();
      Random random = new Random();
      byte byteValue = 100;

      for (int value = 0; value < byteValue; value++) {
         VboRange vboRange = new VboRange();
         vboRange.y(value);
         list.add(vboRange);
      }

      for (int value2 = 0; value2 < 100000; value2++) {
         checkLists(list, list2, byteValue);
         checkLinkedList(linkedElementList, list2.size());
         if (value2 % 5 == 0) {
            dbgLinkedList(linkedElementList);
         }

         if (random.nextBoolean()) {
            if (!list.isEmpty()) {
               VboRange vboRange2 = (VboRange)list.get(random.nextInt(list.size()));
               LinkedElementList.Element element = vboRange2.getNode();
               if (random.nextBoolean()) {
                  linkedElementList.addFirst(element);
                  dbg("Add first: " + vboRange2.getPosition());
               } else if (random.nextBoolean()) {
                  linkedElementList.addLast(element);
                  dbg("Add last: " + vboRange2.getPosition());
               } else {
                  if (list2.isEmpty()) {
                     continue;
                  }

                  VboRange vboRange3 = (VboRange)list2.get(random.nextInt(list2.size()));
                  LinkedElementList.Element element2 = vboRange3.getNode();
                  linkedElementList.insertAfter(element2, element);
                  dbg("Add after: " + vboRange3.getPosition() + ", " + vboRange2.getPosition());
               }

               list.remove(vboRange2);
               list2.add(vboRange2);
            }
         } else if (!list2.isEmpty()) {
            VboRange vboRange4 = (VboRange)list2.get(random.nextInt(list2.size()));
            LinkedElementList.Element element3 = vboRange4.getNode();
            linkedElementList.remove(element3);
            dbg("Remove: " + vboRange4.getPosition());
            list2.remove(vboRange4);
            list.add(vboRange4);
         }
      }
   }

   private static void dbgLinkedList(LinkedElementList<VboRange> linkedElementList) {
      StringBuffer stringBuffer = new StringBuffer();
      linkedElementList.iterator().forEachRemaining(element -> {
         if (element.getValue() != null) {
            VboRange vboRange = (VboRange)element.getValue();
            if (stringBuffer.length() > 0) {
               stringBuffer.append(", ");
            }

            stringBuffer.append(vboRange.getPosition());
         }
      });
      dbg("List: " + stringBuffer);
   }

   private static void checkLinkedList(LinkedElementList<VboRange> linkedElementList, int value) {
      if (linkedElementList.getSize() != value) {
         throw new RuntimeException("Wrong size, linked: " + linkedElementList.getSize() + ", used: " + value);
      }

      int value2 = 0;

      for (LinkedElementList.Element element = linkedElementList.getFirst(); element != null; element = element.getNext()) {
         value2++;
      }

      if (linkedElementList.getSize() != value2) {
         throw new RuntimeException("Wrong count, linked: " + linkedElementList.getSize() + ", count: " + value2);
      }

      int value3 = 0;

      for (LinkedElementList.Element element2 = linkedElementList.getLast(); element2 != null; element2 = element2.getPrevious()) {
         value3++;
      }

      if (linkedElementList.getSize() != value3) {
         throw new RuntimeException("Wrong count back, linked: " + linkedElementList.getSize() + ", count: " + value3);
      }
   }

   private static void checkLists(List<VboRange> list, List<VboRange> list2, int value) {
      int value2 = list.size() + list2.size();
      if (value2 != value) {
         throw new RuntimeException("Total size: " + value2);
      }
   }

   private static void dbg(String text) {
      System.out.println(text);
   }
}
