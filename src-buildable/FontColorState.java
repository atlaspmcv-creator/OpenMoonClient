import lombok.Generated;

public class FontColorState {
   private boolean IG;
   private boolean IH;
   private boolean II;
   private boolean IJ;
   private boolean IK;

   public void reset() {
      this.IG = false;
      this.IH = false;
      this.II = false;
      this.IJ = false;
      this.IK = false;
   }

   @Generated
   public boolean isBold() {
      return this.IG;
   }

   @Generated
   public boolean isItalic() {
      return this.IH;
   }

   @Generated
   public boolean isObfuscated() {
      return this.II;
   }

   @Generated
   public boolean isStrikethrough() {
      return this.IJ;
   }

   @Generated
   public boolean isUnderlined() {
      return this.IK;
   }

   @Generated
   public FontColorState setBold(boolean flag) {
      this.IG = flag;
      return this;
   }

   @Generated
   public FontColorState setItalic(boolean flag) {
      this.IH = flag;
      return this;
   }

   @Generated
   public FontColorState setObfuscated(boolean flag) {
      this.II = flag;
      return this;
   }

   @Generated
   public FontColorState setStrikethrough(boolean flag) {
      this.IJ = flag;
      return this;
   }

   @Generated
   public FontColorState setUnderlined(boolean flag) {
      this.IK = flag;
      return this;
   }

   @Generated
   @Override
   public boolean equals(Object object) {
      if (object == this) {
         return true;
      } else if (!(object instanceof FontColorState fontColorState)) {
         return false;
      } else if (!fontColorState.canEqual(this)) {
         return false;
      } else if (this.isBold() != fontColorState.isBold()) {
         return false;
      } else if (this.isItalic() != fontColorState.isItalic()) {
         return false;
      } else if (this.isObfuscated() != fontColorState.isObfuscated()) {
         return false;
      } else {
         return this.isStrikethrough() != fontColorState.isStrikethrough() ? false : this.isUnderlined() == fontColorState.isUnderlined();
      }
   }

   @Generated
   protected boolean canEqual(Object object) {
      return object instanceof FontColorState;
   }

   @Generated
   @Override
   public int hashCode() {
      byte byteValue = 59;
      int value = 1;
      value = value * 59 + (this.isBold() ? 79 : 97);
      value = value * 59 + (this.isItalic() ? 79 : 97);
      value = value * 59 + (this.isObfuscated() ? 79 : 97);
      value = value * 59 + (this.isStrikethrough() ? 79 : 97);
      return value * 59 + (this.isUnderlined() ? 79 : 97);
   }

   @Generated
   @Override
   public String toString() {
      return "FontColorState(bold="
         + this.isBold()
         + ", italic="
         + this.isItalic()
         + ", obfuscated="
         + this.isObfuscated()
         + ", strikethrough="
         + this.isStrikethrough()
         + ", underlined="
         + this.isUnderlined()
         + ")";
   }
}
