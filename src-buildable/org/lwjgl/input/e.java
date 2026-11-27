package org.lwjgl.input;

import java.util.function.Consumer;
import org.lwjgl.f;
import org.lwjgl.glfw.GLFW;
import org.lwjgl.opengl.g;

public class e {
   private static final b bvk = new b(32);
   private static final int[] bvl = new int[bvk.aRl()];
   private static final boolean[] bvm = new boolean[bvk.aRl()];
   private static final int[] bvn = new int[bvk.aRl()];
   private static final boolean[] bvo = new boolean[bvk.aRl()];
   private static final boolean[] bvp = new boolean[bvk.aRl()];
   private static final int[] bvq = new int[bvk.aRl()];
   private static final int[] bvr = new int[bvk.aRl()];
   private static final int[] bvs = new int[bvk.aRl()];
   private static final int[] bvt = new int[bvk.aRl()];
   private static final long[] bvu = new long[bvk.aRl()];
   private static boolean bvv = false;
   private static int bvw = 0;
   private static int bvx = 0;
   private static int bvy = 0;
   private static int bvz = 0;
   private static int x = 0;
   private static int y = 0;
   private static int deltaX = 0;
   private static int deltaY = 0;
   private static int bvA = 0;
   private static boolean bvB = true;
   private static boolean bvC = true;
   private static a bvD = null;
   private static int bvE;
   private static boolean bvF;
   public static Consumer<Runnable> bvG;

   public static void q(double var0, double var2) {
      bvy = (int)var0;
      bvz = g.Ee() - (int)var2;
      bvs[bvk.aRn()] = bvq[bvk.aRn()];
      bvt[bvk.aRn()] = bvr[bvk.aRn()];
      bvq[bvk.aRn()] = bvy;
      bvr[bvk.aRn()] = bvz;
      if (bvm[bvk.aRn()]) {
         bvl[bvk.aRn()] = -1;
      }

      if (bvp[bvk.aRn()]) {
         bvo[bvk.aRn()] = false;
      }

      bvn[bvk.aRn()] = 0;
      bvu[bvk.aRn()] = f.aRa();
      bvk.aRj();
   }

   public static void q(int var0, boolean var1) {
      bvs[bvk.aRn()] = bvq[bvk.aRn()];
      bvt[bvk.aRn()] = bvr[bvk.aRn()];
      bvq[bvk.aRn()] = bvy;
      bvr[bvk.aRn()] = bvz;
      bvl[bvk.aRn()] = var0;
      bvo[bvk.aRn()] = var1;
      bvm[bvk.aRn()] = false;
      bvp[bvk.aRn()] = false;
      bvn[bvk.aRn()] = 0;
      bvu[bvk.aRn()] = f.aRa();
      bvk.aRj();
   }

   public static void kT(int var0) {
      bvs[bvk.aRn()] = bvq[bvk.aRn()];
      bvt[bvk.aRn()] = bvr[bvk.aRn()];
      bvq[bvk.aRn()] = bvy;
      bvr[bvk.aRn()] = bvz;
      bvl[bvk.aRn()] = -1;
      bvo[bvk.aRn()] = false;
      bvn[bvk.aRn()] = var0;
      bvA = var0;
      bvu[bvk.aRn()] = f.aRa();
      bvk.aRj();
   }

   public static void es(boolean var0) {
      bvC = var0;
   }

   public static void sg() {
      bvw = x;
      bvx = y;
      if (!bvv && bvB) {
         if (bvy < 0) {
            bvy = 0;
         }

         if (bvz < 0) {
            bvz = 0;
         }

         if (bvy > g.Ef() - 1) {
            bvy = g.Ef() - 1;
         }

         if (bvz > g.Ee() - 1) {
            bvz = g.Ee() - 1;
         }
      }

      x = bvy;
      y = bvz;
      deltaX = x - bvw;
      deltaY = y - bvx;
   }

   public static void create() throws org.lwjgl.b {
   }

   public static boolean isCreated() {
      return g.isCreated();
   }

   public static boolean aRu() {
      return bvv;
   }

   public static void et(boolean var0) {
      bvG.accept(() -> {
         GLFW.glfwSetInputMode(g.aSy(), 208897, var0 ? 212995 : 212993);
         if (var0) {
            bvF = true;
         }

         bvv = var0;
      });
   }

   public static boolean kU(int var0) {
      return GLFW.glfwGetMouseButton(g.aSy(), var0) == 1;
   }

   public static boolean aRk() {
      return bvk.aRk();
   }

   public static int aRv() {
      return bvq[bvk.aRm()];
   }

   public static int aRw() {
      return bvr[bvk.aRm()];
   }

   public static int aRx() {
      return bvq[bvk.aRm()] - bvs[bvk.aRm()];
   }

   public static int aRy() {
      return bvr[bvk.aRm()] - bvt[bvk.aRm()];
   }

   public static long aRt() {
      return bvu[bvk.aRm()];
   }

   public static int aRz() {
      bvm[bvk.aRm()] = true;
      return bvl[bvk.aRm()];
   }

   public static boolean aRA() {
      bvp[bvk.aRm()] = true;
      return bvo[bvk.aRm()];
   }

   public static int aRB() {
      return bvn[bvk.aRm()];
   }

   public static int aoW() {
      return x;
   }

   public static int aoX() {
      return y;
   }

   public static int aRC() {
      return deltaX;
   }

   public static int aRD() {
      return deltaY;
   }

   public static int aRE() {
      int var0 = bvA;
      bvA = 0;
      return var0;
   }

   public static int aRF() {
      return 8;
   }

   public static boolean aRG() {
      return bvC;
   }

   public static void eu(boolean var0) {
      bvB = var0;
   }

   public static void cz(int var0, int var1) {
      bvG.accept(() -> GLFW.glfwSetCursorPos(g.aSy(), var0, var1));
   }

   public static a a(a var0) throws org.lwjgl.b {
      if (var0 == null) {
         GLFW.glfwSetCursor(g.aSy(), 0L);
         return null;
      } else {
         GLFW.glfwSetCursor(g.aSy(), var0.aRf());
         bvD = var0;
         return var0;
      }
   }

   public static a aRH() {
      return bvD;
   }

   public static a aRI() {
      return bvD;
   }

   public static boolean aRJ() {
      return true;
   }

   public static void destroy() {
   }

   public static boolean aRK() {
      return bvF;
   }

   public static void ev(boolean var0) {
      bvF = var0;
   }
}
