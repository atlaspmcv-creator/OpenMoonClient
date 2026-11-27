import lombok.Generated;

public class FontColorState {
   private boolean IG;
   private boolean IH;
   private boolean II;
   private boolean IJ;
   private boolean IK;

   public void si() {
      this.IG = false;
      this.IH = false;
      this.II = false;
      this.IJ = false;
      this.IK = false;
   }

   @Generated
   public boolean wq() {
      return this.IG;
   }

   @Generated
   public boolean wr() {
      return this.IH;
   }

   @Generated
   public boolean ws() {
      return this.II;
   }

   @Generated
   public boolean wt() {
      return this.IJ;
   }

   @Generated
   public boolean wu() {
      return this.IK;
   }

   @Generated
   public FontColorState ab(boolean flag) {
      this.IG = flag;
      return this;
   }

   @Generated
   public FontColorState ac(boolean flag) {
      this.IH = flag;
      return this;
   }

   @Generated
   public FontColorState ad(boolean flag) {
      this.II = flag;
      return this;
   }

   @Generated
   public FontColorState ae(boolean flag) {
      this.IJ = flag;
      return this;
   }

   @Generated
   public FontColorState af(boolean flag) {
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
      } else if (!fontColorState.b(this)) {
         return false;
      } else if (this.wq() != fontColorState.wq()) {
         return false;
      } else if (this.wr() != fontColorState.wr()) {
         return false;
      } else if (this.ws() != fontColorState.ws()) {
         return false;
      } else {
         return this.wt() != fontColorState.wt() ? false : this.wu() == fontColorState.wu();
      }
   }

   @Generated
   protected boolean b(Object object) {
      return object instanceof FontColorState;
   }

   @Generated
   @Override
   public int hashCode() {
      byte byteValue = 59;
      int value = 1;
      value = value * 59 + (this.wq() ? 79 : 97);
      value = value * 59 + (this.wr() ? 79 : 97);
      value = value * 59 + (this.ws() ? 79 : 97);
      value = value * 59 + (this.wt() ? 79 : 97);
      return value * 59 + (this.wu() ? 79 : 97);
   }

   @Generated
   @Override
   public String toString() {
      return "FontColorState(bold="
         + this.wq()
         + ", italic="
         + this.wr()
         + ", obfuscated="
         + this.ws()
         + ", strikethrough="
         + this.wt()
         + ", underlined="
         + this.wu()
         + ")";
   }
}
