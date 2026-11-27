import java.util.Arrays;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagByte;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagDouble;
import net.minecraft.nbt.NBTTagFloat;
import net.minecraft.nbt.NBTTagInt;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagLong;
import net.minecraft.nbt.NBTTagShort;
import net.minecraft.nbt.NBTTagString;
import org.apache.commons.text.StringEscapeUtils;

public class NbtTagValue {
   private String[] parents = null;
   private String name = null;
   private boolean negative = false;
   private int type = 0;
   private String value = null;
   private int valueFormat = 0;
   private Pattern cachedPattern = null;
   private static final int TYPE_TEXT = 0;
   private static final int TYPE_PATTERN = 1;
   private static final int TYPE_IPATTERN = 2;
   private static final int TYPE_REGEX = 3;
   private static final int TYPE_IREGEX = 4;
   private static final String PREFIX_PATTERN = "pattern:";
   private static final String PREFIX_IPATTERN = "ipattern:";
   private static final String PREFIX_REGEX = "regex:";
   private static final String PREFIX_IREGEX = "iregex:";
   private static final int FORMAT_DEFAULT = 0;
   private static final int FORMAT_HEX_COLOR = 1;
   private static final String PREFIX_HEX_COLOR = "#";
   private static final Pattern PATTERN_HEX_COLOR = Pattern.compile("^#[0-9a-f]{6}+$");

   public NbtTagValue(String text, String text2) {
      String[] textArray = OptiFineConfig.z(text, ".");
      this.parents = Arrays.copyOfRange(textArray, 0, textArray.length - 1);
      this.name = textArray[textArray.length - 1];
      if (text2.startsWith("!")) {
         this.negative = true;
         text2 = text2.substring(1);
      }

      if (text2.startsWith("pattern:")) {
         this.type = 1;
         text2 = text2.substring("pattern:".length());
      } else if (text2.startsWith("ipattern:")) {
         this.type = 2;
         text2 = text2.substring("ipattern:".length()).toLowerCase();
      } else if (text2.startsWith("regex:")) {
         this.type = 3;
         text2 = text2.substring("regex:".length());
      } else if (text2.startsWith("iregex:")) {
         this.type = 4;
         text2 = text2.substring("iregex:".length()).toLowerCase();
      } else {
         this.type = 0;
      }

      text2 = StringEscapeUtils.unescapeJava(text2);
      if (this.type == 0 && PATTERN_HEX_COLOR.matcher(text2).matches()) {
         this.valueFormat = 1;
      }

      this.value = text2;
      if (this.type == 3 || this.type == 4) {
         try {
            this.cachedPattern = Pattern.compile(text2);
         } catch (PatternSyntaxException patternSyntaxException) {
         }
      }
   }

   public boolean matches(NBTTagCompound nBTTagCompound) {
      return this.negative != this.matchesCompound(nBTTagCompound);
   }

   public boolean matchesCompound(NBTTagCompound nBTTagCompound) {
      if (nBTTagCompound == null) {
         return false;
      }

      NBTBase nBTBase = nBTTagCompound;

      for (String text : this.parents) {
         nBTBase = getChildTag(nBTBase, text);
         if (nBTBase == null) {
            return false;
         }
      }

      if (this.name.equals("*")) {
         return this.matchesAnyChild(nBTBase);
      }

      nBTBase = getChildTag(nBTBase, this.name);
      return nBTBase == null ? false : this.matchesBase(nBTBase);
   }

   private boolean matchesAnyChild(NBTBase nBTBase) {
      if (nBTBase instanceof NBTTagCompound nBTTagCompound) {
         for (String text : nBTTagCompound.getKeySet()) {
            NBTBase nBTBase2 = nBTTagCompound.getTag(text);
            if (this.matchesBase(nBTBase2)) {
               return true;
            }
         }
      }

      if (nBTBase instanceof NBTTagList nBTTagList) {
         int value2 = nBTTagList.tagCount();

         for (int value3 = 0; value3 < value2; value3++) {
            NBTBase nBTBase3 = nBTTagList.get(value3);
            if (this.matchesBase(nBTBase3)) {
               return true;
            }
         }
      }

      return false;
   }

   private static NBTBase getChildTag(NBTBase nBTBase, String text) {
      if (nBTBase instanceof NBTTagCompound nBTTagCompound) {
         return nBTTagCompound.getTag(text);
      } else if (nBTBase instanceof NBTTagList nBTTagList) {
         if (text.equals("count")) {
            return new NBTTagInt(nBTTagList.tagCount());
         }

         int value2 = OptiFineConfig.parseInt(text, -1);
         return value2 >= 0 && value2 < nBTTagList.tagCount() ? nBTTagList.get(value2) : null;
      } else {
         return null;
      }
   }

   public boolean matchesBase(NBTBase nBTBase) {
      if (nBTBase == null) {
         return false;
      }

      String text = getNbtString(nBTBase, this.valueFormat);
      return this.matchesValue(text);
   }

   public boolean matchesValue(String text) {
      if (text == null) {
         return false;
      }

      switch (this.type) {
         case 0:
            return text.equals(this.value);
         case 1:
            return this.matchesPattern(text, this.value);
         case 2:
            return this.matchesPattern(text.toLowerCase(), this.value);
         case 3:
            return this.matchesRegex(text, this.value);
         case 4:
            return this.matchesRegex(text.toLowerCase(), this.value);
         default:
            throw new IllegalArgumentException("Unknown NbtTagValue type: " + this.type);
      }
   }

   private boolean matchesPattern(String text, String text2) {
      return StrUtils.equalsMask(text, text2, '*', '?');
   }

   private boolean matchesRegex(String text, String text2) {
      return this.cachedPattern != null ? this.cachedPattern.matcher(text).matches() : text.matches(text2);
   }

   private static String getNbtString(NBTBase nBTBase, int value2) {
      if (nBTBase == null) {
         return null;
      } else if (nBTBase instanceof NBTTagString nBTTagString) {
         return nBTTagString.getString();
      } else if (nBTBase instanceof NBTTagInt nBTTagInt) {
         return value2 == 1 ? "#" + StrUtils.fillLeft(Integer.toHexString(nBTTagInt.getInt()), 6, '0') : Integer.toString(nBTTagInt.getInt());
      } else if (nBTBase instanceof NBTTagByte nBTTagByte) {
         return Byte.toString(nBTTagByte.getByte());
      } else if (nBTBase instanceof NBTTagShort nBTTagShort) {
         return Short.toString(nBTTagShort.getShort());
      } else if (nBTBase instanceof NBTTagLong nBTTagLong) {
         return Long.toString(nBTTagLong.getLong());
      } else if (nBTBase instanceof NBTTagFloat nBTTagFloat) {
         return Float.toString(nBTTagFloat.getFloat());
      } else {
         return nBTBase instanceof NBTTagDouble nBTTagDouble ? Double.toString(nBTTagDouble.getDouble()) : nBTBase.toString();
      }
   }

   @Override
   public String toString() {
      StringBuilder stringBuilder = new StringBuilder();

      for (int value2 = 0; value2 < this.parents.length; value2++) {
         String text = this.parents[value2];
         if (value2 > 0) {
            stringBuilder.append(".");
         }

         stringBuilder.append(text);
      }

      if (stringBuilder.length() > 0) {
         stringBuilder.append(".");
      }

      stringBuilder.append(this.name);
      stringBuilder.append(" = ");
      stringBuilder.append(this.value);
      return stringBuilder.toString();
   }
}
