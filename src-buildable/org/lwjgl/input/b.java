package org.lwjgl.input;

class b {
   private int buY = 32;
   private int buZ = -1;
   private int bva = 0;

   b(int var1) {
      this.buY = var1;
   }

   void aRj() {
      this.bva++;
      if (this.bva == this.buY) {
         this.bva = 0;
      }

      if (this.bva == this.buZ) {
         this.buZ++;
         if (this.buZ == this.buY) {
            this.buZ = 0;
         }
      }
   }

   boolean aRk() {
      if (this.buZ == this.bva - 1) {
         return false;
      }

      if (this.bva == 0 && this.buZ == this.buY - 1) {
         return false;
      }

      this.buZ++;
      if (this.buZ == this.buY) {
         this.buZ = 0;
      }

      return true;
   }

   int aRl() {
      return this.buY;
   }

   int aRm() {
      return this.buZ;
   }

   int aRn() {
      return this.bva;
   }
}
