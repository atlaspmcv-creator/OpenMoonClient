import java.util.ArrayList;
import java.util.StringTokenizer;

public class StrUtils {
   public static boolean equalsMask(String text, String text2, char character, char character2) {
      if (text2 == null || text == null) {
         return text2 == text;
      }

      if (text2.indexOf(character) < 0) {
         return text2.indexOf(character2) < 0 ? text2.equals(text) : equalsMaskSingle(text, text2, character2);
      }

      int value = text2.indexOf(character);
      int value2 = text2.lastIndexOf(character);
      int value3 = text2.length() - value2 - 1;
      if (text.length() >= value && regionMatchesMasked(text, 0, text2, 0, value, character2)) {
         if (text.length() >= value3 && regionMatchesMasked(text, text.length() - value3, text2, value2 + 1, text2.length(), character2)) {
            int value4 = 0;
            int value5 = 0;

            while (value5 <= text2.length()) {
               int value6 = text2.indexOf(character, value5);
               if (value6 < 0) {
                  value6 = text2.length();
               }

               if (value6 > value5) {
                  int value7 = indexOfMasked(text, value4, text2, value5, value6, character2);
                  if (value7 < 0) {
                     return false;
                  }

                  value4 = value7 + (value6 - value5);
               }

               value5 = value6 + 1;
            }

            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private static boolean regionMatchesMasked(String text, int value, String text2, int value2, int value3, char character) {
      for (int value4 = value2; value4 < value3; value4++) {
         char character2 = text2.charAt(value4);
         if (character2 != character && text.charAt(value + value4 - value2) != character2) {
            return false;
         }
      }

      return true;
   }

   private static int indexOfMasked(String text, int value, String text2, int value2, int value3, char character) {
      int value4 = value3 - value2;

      for (int value5 = value; value5 + value4 <= text.length(); value5++) {
         if (regionMatchesMasked(text, value5, text2, value2, value3, character)) {
            return value5;
         }
      }

      return -1;
   }

   private static boolean equalsMaskSingle(String text, String text2, char character) {
      if (text != null && text2 != null) {
         if (text.length() != text2.length()) {
            return false;
         }

         for (int value = 0; value < text2.length(); value++) {
            char character2 = text2.charAt(value);
            if (character2 != character && text.charAt(value) != character2) {
               return false;
            }
         }

         return true;
      } else {
         return text == text2;
      }
   }

   public static boolean equalsMask(String text, String[] textArray, char character) {
      for (String text2 : textArray) {
         if (equalsMask(text, text2, character)) {
            return true;
         }
      }

      return false;
   }

   public static boolean equalsMask(String text, String text2, char character) {
      if (text2 != null && text != null) {
         if (text2.indexOf(character) < 0) {
            return text2.equals(text);
         }

         ArrayList list = new ArrayList();
         String text3 = character + "";
         if (text2.startsWith(text3)) {
            list.add("");
         }

         StringTokenizer stringTokenizer = new StringTokenizer(text2, text3);

         while (stringTokenizer.hasMoreElements()) {
            list.add(stringTokenizer.nextToken());
         }

         if (text2.endsWith(text3)) {
            list.add("");
         }

         String text4 = (String)list.get(0);
         if (!text.startsWith(text4)) {
            return false;
         }

         String text5 = (String)list.get(list.size() - 1);
         if (!text.endsWith(text5)) {
            return false;
         }

         int value = 0;

         for (int value2 = 0; value2 < list.size(); value2++) {
            String text6 = (String)list.get(value2);
            if (text6.length() > 0) {
               int value3 = text.indexOf(text6, value);
               if (value3 < 0) {
                  return false;
               }

               value = value3 + text6.length();
            }
         }

         return true;
      } else {
         return text2 == text;
      }
   }

   public static String[] split(String text, String text2) {
      if (text != null && text.length() > 0) {
         if (text2 == null) {
            return new String[]{text};
         }

         ArrayList list = new ArrayList();
         int value = 0;

         for (int value2 = 0; value2 < text.length(); value2++) {
            char character = text.charAt(value2);
            if (equals(character, text2)) {
               list.add(text.substring(value, value2));
               value = value2 + 1;
            }
         }

         list.add(text.substring(value));
         return (String[])list.toArray(new String[0]);
      } else {
         return new String[0];
      }
   }

   private static boolean equals(char character, String text) {
      for (int value = 0; value < text.length(); value++) {
         if (text.charAt(value) == character) {
            return true;
         }
      }

      return false;
   }

   public static boolean equalsTrim(String text, String text2) {
      if (text != null) {
         text = text.trim();
      }

      if (text2 != null) {
         text2 = text2.trim();
      }

      return equals(text, text2);
   }

   public static boolean isEmpty(String text) {
      return text == null || text.trim().length() == 0;
   }

   public static String stringInc(String text) {
      int value = parseInt(text, -1);
      if (value == -1) {
         return "";
      }

      String text2 = ++value + "";
      return text2.length() > text.length() ? "" : fillLeft(value + "", text.length(), '0');
   }

   public static int parseInt(String text, int value) {
      if (text == null) {
         return value;
      }

      try {
         return Integer.parseInt(text);
      } catch (NumberFormatException numberFormatException) {
         return value;
      }
   }

   public static boolean isFilled(String text) {
      return !isEmpty(text);
   }

   public static String addIfNotContains(String text, String text2) {
      StringBuilder stringBuilder = new StringBuilder(text);

      for (int value = 0; value < text2.length(); value++) {
         if (stringBuilder.toString().indexOf(text2.charAt(value)) < 0) {
            stringBuilder.append(text2.charAt(value));
         }
      }

      return stringBuilder.toString();
   }

   public static String fillLeft(String text, int value, char character) {
      if (text == null) {
         text = "";
      }

      if (text.length() >= value) {
         return text;
      }

      StringBuilder stringBuilder = new StringBuilder();
      int value2 = value - text.length();

      while (stringBuilder.length() < value2) {
         stringBuilder.append(character);
      }

      return stringBuilder + text;
   }

   public static String fillRight(String text, int value, char character) {
      if (text == null) {
         text = "";
      }

      if (text.length() >= value) {
         return text;
      }

      StringBuilder stringBuilder = new StringBuilder(text);

      while (stringBuilder.length() < value) {
         stringBuilder.append(character);
      }

      return stringBuilder.toString();
   }

   public static boolean equals(Object object, Object object2) {
      return object == object2 || object != null && object.equals(object2) || object2 != null && object2.equals(object);
   }

   public static boolean startsWith(String text, String[] textArray) {
      if (text == null) {
         return false;
      }

      if (textArray == null) {
         return false;
      }

      for (String text2 : textArray) {
         if (text.startsWith(text2)) {
            return true;
         }
      }

      return false;
   }

   public static boolean endsWith(String text, String[] textArray) {
      if (text == null) {
         return false;
      }

      if (textArray == null) {
         return false;
      }

      for (String text2 : textArray) {
         if (text.endsWith(text2)) {
            return true;
         }
      }

      return false;
   }

   public static String removePrefix(String text, String text2) {
      if (text != null && text2 != null && text.startsWith(text2)) {
         text = text.substring(text2.length());
      }

      return text;
   }

   public static String removeSuffix(String text, String text2) {
      if (text != null && text2 != null && text.endsWith(text2)) {
         text = text.substring(0, text.length() - text2.length());
      }

      return text;
   }

   public static String replaceSuffix(String text, String text2, String text3) {
      if (text == null || text2 == null) {
         return text;
      }

      if (!text.endsWith(text2)) {
         return text;
      }

      if (text3 == null) {
         text3 = "";
      }

      text = text.substring(0, text.length() - text2.length());
      return text + text3;
   }

   public static String replacePrefix(String text, String text2, String text3) {
      if (text == null || text2 == null) {
         return text;
      }

      if (!text.startsWith(text2)) {
         return text;
      }

      if (text3 == null) {
         text3 = "";
      }

      text = text.substring(text2.length());
      return text3 + text;
   }

   public static int findPrefix(String[] textArray, String text) {
      if (textArray != null && text != null) {
         for (int value = 0; value < textArray.length; value++) {
            String text2 = textArray[value];
            if (text2.startsWith(text)) {
               return value;
            }
         }
      }

      return -1;
   }

   public static int findSuffix(String[] textArray, String text) {
      if (textArray != null && text != null) {
         for (int value = 0; value < textArray.length; value++) {
            String text2 = textArray[value];
            if (text2.endsWith(text)) {
               return value;
            }
         }
      }

      return -1;
   }

   public static String[] remove(String[] textArray, int value, int value2) {
      if (textArray == null) {
         return textArray;
      }

      if (value2 > 0 && value < textArray.length) {
         if (value >= value2) {
            return textArray;
         }

         ArrayList list = new ArrayList(textArray.length);

         for (int value3 = 0; value3 < textArray.length; value3++) {
            String text = textArray[value3];
            if (value3 < value || value3 >= value2) {
               list.add(text);
            }
         }

         return (String[])list.toArray(new String[0]);
      } else {
         return textArray;
      }
   }

   public static String removeSuffix(String text, String[] textArray) {
      if (text != null && textArray != null) {
         int value = text.length();

         for (String text2 : textArray) {
            text = removeSuffix(text, text2);
            if (text.length() != value) {
               break;
            }
         }
      }

      return text;
   }

   public static String removePrefix(String text, String[] textArray) {
      if (text != null && textArray != null) {
         int value = text.length();

         for (String text2 : textArray) {
            text = removePrefix(text, text2);
            if (text.length() != value) {
               break;
            }
         }
      }

      return text;
   }

   public static String removePrefixSuffix(String text, String[] textArray, String[] textArray2) {
      text = removePrefix(text, textArray);
      return removeSuffix(text, textArray2);
   }

   public static String removePrefixSuffix(String text, String text2, String text3) {
      return removePrefixSuffix(text, new String[]{text2}, new String[]{text3});
   }

   public static String getSegment(String text, String text2, String text3) {
      if (text != null && text2 != null && text3 != null) {
         int value = text.indexOf(text2);
         if (value < 0) {
            return null;
         }

         int value2 = text.indexOf(text3, value);
         return value2 < 0 ? null : text.substring(value, value2 + text3.length());
      } else {
         return null;
      }
   }

   public static String addSuffixCheck(String text, String text2) {
      return text != null && text2 != null ? (text.endsWith(text2) ? text : text + text2) : text;
   }

   public static String addPrefixCheck(String text, String text2) {
      return text != null && text2 != null ? (text.endsWith(text2) ? text : text2 + text) : text;
   }

   public static String trim(String text, String text2) {
      if (text != null && text2 != null) {
         text = trimLeading(text, text2);
         text = trimTrailing(text, text2);
      }

      return text;
   }

   public static String trimLeading(String text, String text2) {
      if (text != null && text2 != null) {
         int value = text.length();

         for (int value2 = 0; value2 < value; value2++) {
            char character = text.charAt(value2);
            if (text2.indexOf(character) < 0) {
               return text.substring(value2);
            }
         }

         return "";
      } else {
         return text;
      }
   }

   public static String trimTrailing(String text, String text2) {
      if (text != null && text2 != null) {
         int value = text.length();

         int value2;
         for (value2 = value; value2 > 0; value2--) {
            char character = text.charAt(value2 - 1);
            if (text2.indexOf(character) < 0) {
               break;
            }
         }

         return value2 == value ? text : text.substring(0, value2);
      } else {
         return text;
      }
   }
}
