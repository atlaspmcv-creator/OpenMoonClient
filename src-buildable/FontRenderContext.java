import java.util.Arrays;
import lombok.Generated;

public class FontRenderContext {
   protected static final char IL = '§';
   private static final int[] IM = new int[32];
   private final FontColorState IO = new FontColorState();
   private final char[] IP;
   private final int IQ;
   private int IR;
   private boolean IS;

   public boolean am(int value) {
      if (this.IR == 0) {
         this.IR = this.IQ;
      }

      char character = this.IP[value];
      if (character == 167 && value + 1 < this.IP.length) {
         int value2 = "0123456789abcdefklmnor".indexOf(this.IP[value + 1]);
         if (value2 < 16) {
            this.IO.ad(false);
            this.IO.ab(false);
            this.IO.ae(false);
            this.IO.af(false);
            this.IO.ac(false);
            if (value2 < 0) {
               value2 = 15;
            }

            int value3 = this.IQ >> 24 & 0xFF;
            this.IR = IM[value2] + (value3 << 24);
         } else {
            switch (value2) {
               case 16:
                  this.IO.ad(true);
                  break;
               case 17:
                  this.IO.ab(true);
                  break;
               case 18:
                  this.IO.ae(true);
                  break;
               case 19:
                  this.IO.af(true);
                  break;
               case 20:
                  this.IO.ac(true);
                  break;
               case 21:
                  this.IR = this.IQ;
                  this.IO.si();
            }
         }

         return true;
      } else {
         return false;
      }
   }

   @Generated
   FontRenderContext(char[] characterArray, int value, int value2, boolean flag) {
      this.IP = characterArray;
      this.IQ = value;
      this.IR = value2;
      this.IS = flag;
   }

   @Generated
   public static FontRenderContext.FontRenderContextBuilder wv() {
      return new FontRenderContext.FontRenderContextBuilder();
   }

   @Generated
   public FontColorState ww() {
      return this.IO;
   }

   @Generated
   public char[] wx() {
      return this.IP;
   }

   @Generated
   public int wy() {
      return this.IQ;
   }

   @Generated
   public int wz() {
      return this.IR;
   }

   @Generated
   public boolean wA() {
      return this.IS;
   }

   @Generated
   public FontRenderContext ag(boolean flag) {
      this.IS = flag;
      return this;
   }

   static {
      for (int value = 0; value < 32; value++) {
         int value2 = (value >> 3 & 1) * 85;
         int value3 = (value >> 2 & 1) * 170 + value2;
         int value4 = (value >> 1 & 1) * 170 + value2;
         int value5 = (value & 1) * 170 + value2;
         if (value == 6) {
            value3 += 85;
         }

         if (value >= 16) {
            value3 /= 4;
            value4 /= 4;
            value5 /= 4;
         }

         IM[value] = (value3 & 0xFF) << 16 | (value4 & 0xFF) << 8 | value5 & 0xFF;
      }
   }

   @Generated
   public static class FontRenderContextBuilder {
      @Generated
      private char[] IP;
      @Generated
      private int IQ;
      @Generated
      private int IR;
      @Generated
      private boolean IS;

      @Generated
      FontRenderContextBuilder() {
      }

      @Generated
      public FontRenderContext.FontRenderContextBuilder a(char[] characterArray) {
         this.IP = characterArray;
         return this;
      }

      @Generated
      public FontRenderContext.FontRenderContextBuilder an(int value) {
         this.IQ = value;
         return this;
      }

      @Generated
      public FontRenderContext.FontRenderContextBuilder ao(int value) {
         this.IR = value;
         return this;
      }

      @Generated
      public FontRenderContext.FontRenderContextBuilder ah(boolean flag) {
         this.IS = flag;
         return this;
      }

      @Generated
      public FontRenderContext wB() {
         return new FontRenderContext(this.IP, this.IQ, this.IR, this.IS);
      }

      @Generated
      @Override
      public String toString() {
         return "FontRenderContext.FontRenderContextBuilder(characters="
            + Arrays.toString(this.IP)
            + ", initialColor="
            + this.IQ
            + ", renderedColor="
            + this.IR
            + ", applyColorCodes="
            + this.IS
            + ")";
      }
   }
}
