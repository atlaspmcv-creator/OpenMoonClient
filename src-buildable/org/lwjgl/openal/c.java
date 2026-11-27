package org.lwjgl.openal;

import java.nio.IntBuffer;

public class c {
   public static final int bvN = 32769;
   public static final int bvO = 1;
   public static final int bvP = 4;
   public static final float bvQ = 0.0F;
   public static final int bvR = 3;
   public static final float bvS = 0.99F;
   public static final float bvT = 0.0F;
   public static final int bvU = 1;
   public static final float bvV = 0.207F;
   public static final float bvW = 0.0F;
   public static final int bvX = 4;
   public static final float bvY = 1.0F;
   public static final float bvZ = 0.0F;
   public static final int bwa = 2;
   public static final float bwb = 0.404F;
   public static final float bwc = -1.0F;
   public static final int bwd = 5;
   public static final float bwe = 1.0F;
   public static final int bwf = 1;
   public static final int bwg = 0;
   public static final int bwh = 1;
   public static final int bwi = 2;
   public static final int bwj = 9;
   public static final float bwk = 8000.0F;
   public static final int bwl = 1;
   public static final float bwm = 0.0F;
   public static final float bwn = 24000.0F;
   public static final int bwo = 2;
   public static final float bwp = 0.0F;
   public static final int bwq = 3;
   public static final int bwr = 32769;
   public static final int bws = 1;
   public static final int bwt = 1;
   public static final int bwu = 2;
   public static final int bwv = 0;
   public static final int bww = 0;
   public static final int bwx = 131078;
   public static final int bwy = 131077;
   public static final int bwz = 131075;
   public static final int bwA = 131073;
   public static final int bwB = 5;
   public static final int bwC = 2;
   public static final int bwD = 3;
   public static final int bwE = 0;
   public static final int bwF = 32768;
   public static final int bwG = 2;
   public static final int bwH = 3;
   public static final int bwI = 5;
   public static final int bwJ = 6;
   public static final int bwK = 7;
   public static final int bwL = 8;
   public static final int bwM = 10;
   public static final int bwN = 11;
   public static final int bwO = 12;

   public static int aRM() {
      return EXTEfx.alGenAuxiliaryEffectSlots();
   }

   public static int aRN() {
      return EXTEfx.alGenFilters();
   }

   public static void kV(int var0) {
      EXTEfx.alDeleteFilters(var0);
   }

   public static void at(int var0, int var1, int var2) {
      EXTEfx.alFilteri(var0, var1, var2);
   }

   public static void j(int var0, int var1, float var2) {
      EXTEfx.alFilterf(var0, var1, var2);
   }

   public static float cB(int var0, int var1) {
      return EXTEfx.alGetFilterf(var0, var1);
   }

   public static int aRO() {
      return EXTEfx.alGenEffects();
   }

   public static void kW(int var0) {
      EXTEfx.alDeleteAuxiliaryEffectSlots(var0);
   }

   public static void kX(int var0) {
      EXTEfx.alDeleteAuxiliaryEffectSlots(var0);
   }

   public static void au(int var0, int var1, int var2) {
      EXTEfx.alEffecti(var0, var1, var2);
   }

   public static float cC(int var0, int var1) {
      return EXTEfx.alGetEffectf(var0, var1);
   }

   public static int cD(int var0, int var1) {
      return EXTEfx.alGetEffecti(var0, var1);
   }

   public static void k(int var0, int var1, float var2) {
      EXTEfx.alEffectf(var0, var1, var2);
   }

   public static void av(int var0, int var1, int var2) {
      EXTEfx.alAuxiliaryEffectSloti(var0, var1, var2);
   }

   public static void g(IntBuffer var0) {
      EXTEfx.alGenAuxiliaryEffectSlots(var0);
   }

   public static void h(IntBuffer var0) {
      EXTEfx.alGenEffects(var0);
   }

   public static void i(IntBuffer var0) {
      EXTEfx.alDeleteEffects(var0);
   }

   public static void j(IntBuffer var0) {
      EXTEfx.alDeleteAuxiliaryEffectSlots(var0);
   }

   public static void k(IntBuffer var0) {
      EXTEfx.alGenFilters(var0);
   }

   public static void l(IntBuffer var0) {
      EXTEfx.alDeleteFilters(var0);
   }
}
