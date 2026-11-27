package org.lwjgl.opengl;

import java.awt.Canvas;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import org.lwjgl.BufferUtils;
import org.lwjgl.glfw.Callbacks;
import org.lwjgl.glfw.GLFW;
import org.lwjgl.glfw.GLFWCharCallback;
import org.lwjgl.glfw.GLFWCursorEnterCallback;
import org.lwjgl.glfw.GLFWCursorPosCallback;
import org.lwjgl.glfw.GLFWFramebufferSizeCallback;
import org.lwjgl.glfw.GLFWKeyCallback;
import org.lwjgl.glfw.GLFWMouseButtonCallback;
import org.lwjgl.glfw.GLFWScrollCallback;
import org.lwjgl.glfw.GLFWVidMode;
import org.lwjgl.glfw.GLFWWindowFocusCallback;
import org.lwjgl.glfw.GLFWWindowIconifyCallback;
import org.lwjgl.glfw.GLFWWindowPosCallback;
import org.lwjgl.glfw.GLFWWindowRefreshCallback;
import org.lwjgl.glfw.GLFWWindowSizeCallback;
import org.lwjgl.glfw.GLFWImage.Buffer;

public class g {
   private static final long bxL = System.currentTimeMillis();
   private static String bxM = "Moon Client";
   private static p bxN;
   private static h bxO;
   private static boolean bxP = false;
   private static boolean bxQ = true;
   private static boolean bxR = true;
   private static boolean bxS = false;
   private static boolean bxT = false;
   private static i bxU;
   private static i aFQ;
   private static int bvh = 0;
   private static int bxV = -1;
   private static int bxW = -1;
   private static boolean bxX = false;
   private static int displayWidth = 854;
   private static int displayHeight = 480;
   private static int bxY = 0;
   private static int bxZ = 0;
   private static boolean bya = false;
   private static int byb = 0;
   private static int byc = 0;
   private static boolean byd = false;
   private static boolean bye = false;
   private static float byf;
   private static boolean byg;
   private static l byh;
   private static Canvas byi;
   private static Buffer byj;
   private static int byk;
   private static boolean byl = false;

   public static void lc(int var0) {
      synchronized (r.byM) {
         byk = var0;
         if (isCreated()) {
            byh.lc(byk);
         }
      }
   }

   private static void aSs() throws org.lwjgl.b {
      aRW();

      try {
         byh.aQp();
      } catch (t var1) {
         org.lwjgl.c.a("OpenGL error during context creation: " + var1.getMessage());
      }

      lc(byk);
   }

   private static void aSt() {
      byh.M(0.0F, 0.0F, 0.0F);
      jy();
   }

   private static void aSu() {
      if (!org.lwjgl.input.e.isCreated()) {
         try {
            org.lwjgl.input.e.create();
         } catch (org.lwjgl.b var2) {
            if (org.lwjgl.c.buN) {
               var2.printStackTrace(System.err);
            } else {
               org.lwjgl.c.a("Failed to create Mouse: " + var2);
            }
         }
      }

      if (!org.lwjgl.input.d.isCreated()) {
         try {
            org.lwjgl.input.d.create();
         } catch (org.lwjgl.b var1) {
            if (org.lwjgl.c.buN) {
               var1.printStackTrace(System.err);
            } else {
               org.lwjgl.c.a("Failed to create Keyboard: " + var1);
            }
         }
      }
   }

   private static void aSb() {
      try {
         c var0 = byh.aTd();
         if (var0 != null && var0.aRV()) {
            var0.aSa();
            var0.aSb();
         }
      } catch (org.lwjgl.b var1) {
         org.lwjgl.c.a("Exception occurred while trying to release context: " + var1);
      }
   }

   private static void aSv() {
      if (byg) {
         aSb();
         if (org.lwjgl.input.e.isCreated()) {
            org.lwjgl.input.e.destroy();
         }

         if (org.lwjgl.input.d.isCreated()) {
            org.lwjgl.input.d.destroy();
         }

         bxO.aSv();
         byg = false;
      }
   }

   private static void si() {
      bxO.aSR();
   }

   private static void aSw() throws org.lwjgl.b {
      if (!byg) {
         i var0 = aSB();
         bxO.a(byh, var0, null, 0, 0);
         byg = true;
         displayWidth = var0.Ef();
         displayHeight = var0.Ee();
         aSu();
         a(new ByteBuffer[]{org.lwjgl.c.buM, org.lwjgl.c.buL});
      }
   }

   public static void a(w var0, j var1) throws org.lwjgl.b {
      a(var0);

      try {
         byh.a(var0, null);

         try {
            aSw();

            try {
               ((org.lwjgl.opengl.k)byh).byF = new f(((org.lwjgl.opengl.k)byh).bxF, null, var1 != null ? ((org.lwjgl.opengl.k)var1).aRS() : null);

               try {
                  aSs();
                  aSt();
               } catch (org.lwjgl.b var3) {
                  throw var3;
               }
            } catch (org.lwjgl.b var4) {
               aSv();
               throw var4;
            }
         } catch (org.lwjgl.b var5) {
            byh.destroy();
            throw var5;
         }
      } catch (org.lwjgl.b var6) {
         bxO.aSR();
         throw var6;
      }
   }

   public static void a(w var0, d var1) throws org.lwjgl.b {
      a(var0);
   }

   public static void a(w var0) throws org.lwjgl.b {
      GLFW.glfwWindowHint(135178, var0.aTs());
      GLFW.glfwWindowHint(135172, var0.aTn());
      GLFW.glfwWindowHint(135179, var0.aTr());
      GLFW.glfwWindowHint(135173, var0.aTo());
      GLFW.glfwWindowHint(135181, var0.aTq());
      GLFW.glfwWindowHint(135174, var0.aTp());
      create();
   }

   public static void create() throws org.lwjgl.b {
      if (!byl) {
         byl = true;
         if (g.a.bym != 0L) {
            GLFW.glfwDestroyWindow(g.a.bym);
         }

         long var0 = GLFW.glfwGetPrimaryMonitor();
         GLFWVidMode var2 = GLFW.glfwGetVideoMode(var0);
         int var3 = var2.width();
         int var4 = var2.height();
         int var5 = var2.redBits() + var2.greenBits() + var2.blueBits();
         int var6 = var2.refreshRate();
         aFQ = new i(var3, var4, var5, var6);
         GLFW.glfwDefaultWindowHints();
         GLFW.glfwWindowHint(131076, 0);
         GLFW.glfwWindowHint(131075, bxT ? 1 : 0);
         GLFW.glfwWindowHint(139271, 1);
         GLFW.glfwWindowHint(143361, 0);
         GLFW.glfwWindowHint(208901, 1);
         g.a.bym = GLFW.glfwCreateWindow(854, 480, bxM, 0L, 0L);
         if (g.a.bym == 0L) {
            throw new org.lwjgl.b("Failed to create Display window");
         }

         int[] var7 = new int[1];
         int[] var8 = new int[1];
         GLFW.glfwGetMonitorPos(var0, var7, var8);
         g.a.byn = new GLFWKeyCallback() {
            public void invoke(long var1, int var3x, int var4x, int var5x, int var6x) {
               g.bvh = var3x;
               org.lwjgl.input.d.cy(var3x, var5x);
            }
         };
         g.a.byo = new GLFWCharCallback() {
            public void invoke(long var1, int var3x) {
               org.lwjgl.input.d.a(g.bvh, (char)var3x);
            }
         };
         g.a.byp = new GLFWCursorEnterCallback() {
            public void invoke(long var1, boolean var3x) {
               org.lwjgl.input.e.es(var3x);
            }
         };
         g.a.byq = new GLFWCursorPosCallback() {
            public void invoke(long var1, double var3x, double var5x) {
               org.lwjgl.input.e.q(var3x, var5x);
            }
         };
         g.a.byr = new GLFWMouseButtonCallback() {
            public void invoke(long var1, int var3x, int var4x, int var5x) {
               org.lwjgl.input.e.q(var3x, var4x == 1);
            }
         };
         g.a.bys = new GLFWWindowFocusCallback() {
            public void invoke(long var1, boolean var3) {
               g.bxQ = var3;
            }
         };
         g.a.byt = new GLFWWindowIconifyCallback() {
            public void invoke(long var1, boolean var3) {
               g.bxR = !var3;
            }
         };
         g.a.byu = new GLFWWindowSizeCallback() {
            public void invoke(long var1, int var3x, int var4x) {
               g.bya = true;
               g.byb = var3x;
               g.byc = var4x;
            }
         };
         g.a.byv = new GLFWWindowPosCallback() {
            public void invoke(long var1, int var3, int var4) {
               g.bxV = var3;
               g.bxW = var4;
            }
         };
         g.a.byw = new GLFWWindowRefreshCallback() {
            public void invoke(long var1) {
               g.bxS = true;
            }
         };
         g.a.byx = new GLFWFramebufferSizeCallback() {
            public void invoke(long var1, int var3, int var4) {
               g.bxY = var3;
               g.bxZ = var4;
            }
         };
         g.a.byy = new GLFWScrollCallback() {
            public void invoke(long var1, double var3, double var5) {
               org.lwjgl.input.e.kT((int)(var5 * 120.0));
            }
         };
         g.a.aSW();
         displayWidth = bxU.Ef();
         displayHeight = bxU.Ee();
         IntBuffer var9 = BufferUtils.createIntBuffer(1);
         IntBuffer var10 = BufferUtils.createIntBuffer(1);
         GLFW.glfwGetFramebufferSize(g.a.bym, var9, var10);
         bxY = var9.get(0);
         bxZ = var10.get(0);
         GLFW.glfwSetWindowPos(g.a.bym, var7[0] + (var3 - bxU.Ef()) / 2, var8[0] + (var4 - bxU.Ee()) / 2);
         if (bxV == -1) {
            bxV = (var3 - bxU.Ef()) / 2;
         }

         if (bxW == -1) {
            bxW = (var4 - bxU.Ee()) / 2;
         }

         org.lwjgl.opengl.k var11 = new org.lwjgl.opengl.k() {
            @Override
            public void destroy() {
               synchronized (r.byM) {
                  if (g.isCreated()) {
                     g.aSb();
                     super.destroy();
                     g.aSv();
                     g.si();
                  }
               }
            }
         };
         var11.byF = new f(null, null, null);
         var11.byF.aRW();
         byh = var11;
         bxN = p.aTe();
         GLFW.glfwSwapInterval(0);
         GLFW.glfwShowWindow(g.a.bym);
         org.lwjgl.input.e.create();
         org.lwjgl.input.d.create();
         bxO = new h() {
            @Override
            public void I(Object var1) throws org.lwjgl.b {
               try {
                  org.lwjgl.input.e.a((org.lwjgl.input.a)var1);
               } catch (ClassCastException var3x) {
                  throw new org.lwjgl.b("Handle is not an instance of cursor");
               }
            }

            @Override
            public void cz(int var1, int var2x) {
               org.lwjgl.input.e.cz(var1, var2x);
            }

            @Override
            public void d(ByteBuffer var1) {
            }

            @Override
            public void e(ByteBuffer var1) {
            }

            @Override
            public void a(IntBuffer var1, ByteBuffer var2x) {
            }

            @Override
            public void f(ByteBuffer var1) {
            }

            @Override
            public boolean aRG() {
               return false;
            }

            @Override
            public boolean aRJ() {
               return false;
            }

            @Override
            public void eI(boolean var1) {
               org.lwjgl.input.e.et(var1);
            }

            @Override
            public int aSM() {
               return 0;
            }

            @Override
            public int aRc() {
               return 0;
            }

            @Override
            public int aRd() {
               return 0;
            }

            @Override
            public int aRF() {
               return 0;
            }

            @Override
            public void aSN() {
            }

            @Override
            public void aSO() {
            }

            @Override
            public void J(Object var1) {
            }

            @Override
            public void aSP() throws org.lwjgl.b {
            }

            @Override
            public void aSQ() throws org.lwjgl.b {
            }

            @Override
            public Object a(int var1, int var2x, int var3x, int var4x, int var5x, IntBuffer var6x, IntBuffer var7x) throws org.lwjgl.b {
               return null;
            }

            @Override
            public boolean aSD() {
               return false;
            }

            @Override
            public void jy() {
               g.jy();
            }

            @Override
            public void c(i var1) throws org.lwjgl.b {
               g.a(var1);
            }

            @Override
            public void jU(String var1) {
               g.bxM = var1;
            }

            @Override
            public void eG(boolean var1) {
               g.eG(var1);
            }

            @Override
            public void a(v var1, int var2x, int var3x) {
            }

            @Override
            public int a(ByteBuffer[] var1) {
               g.a(var1);
               return 0;
            }

            @Override
            public void d(FloatBuffer var1) throws org.lwjgl.b {
            }

            @Override
            public void S(int var1, int var2x, int var3x, int var4x) {
            }

            @Override
            public void aSR() {
               try {
                  g.a(g.aFQ);
               } catch (org.lwjgl.b var2x) {
               }
            }

            @Override
            public void a(v var1, int var2x) {
            }

            @Override
            public boolean aPJ() {
               return g.bxR;
            }

            @Override
            public boolean aEg() {
               return g.bxS;
            }

            @Override
            public boolean aSG() {
               return GLFW.glfwWindowShouldClose(g.a.bym);
            }

            @Override
            public boolean a(v var1) {
               return false;
            }

            @Override
            public boolean aIt() {
               return g.bxQ;
            }

            @Override
            public i aSS() throws org.lwjgl.b {
               return g.aFQ;
            }

            @Override
            public int aoX() {
               return g.bxW;
            }

            @Override
            public int aoW() {
               return g.bxV;
            }

            @Override
            public int Ef() {
               return g.byb;
            }

            @Override
            public String IK() {
               return org.lwjgl.f.IK();
            }

            @Override
            public float aST() {
               return 0.0F;
            }

            @Override
            public int aSU() {
               return 0;
            }

            @Override
            public int Ee() {
               return g.byc;
            }

            @Override
            public int aSV() {
               return 0;
            }

            @Override
            public i[] aSC() throws org.lwjgl.b {
               return g.aSC();
            }

            @Override
            public String aSJ() {
               return g.aSJ();
            }

            @Override
            public void aSv() {
               g.destroy();
            }

            @Override
            public void a(l var1, i var2x, Canvas var3x, int var4x, int var5x) throws org.lwjgl.b {
            }

            @Override
            public v b(w var1, d var2x) throws org.lwjgl.b {
               return null;
            }

            @Override
            public v a(int var1, int var2x, w var3x, d var4x, IntBuffer var5x, IntBuffer var6x) throws org.lwjgl.b {
               return null;
            }

            @Override
            public void b(v var1, int var2x) {
            }
         };
         bxP = true;
      }
   }

   public static boolean isCreated() {
      return bxP;
   }

   public static boolean aIt() {
      return bxQ;
   }

   public static boolean aPJ() {
      return bxR;
   }

   public static p aSx() {
      return bxN;
   }

   public static void setLocation(int var0, int var1) {
      if (g.a.bym == 0L) {
         bxV = var0;
         bxW = var1;
      } else {
         GLFW.glfwSetWindowPos(g.a.bym, var0, var1);
      }
   }

   public static void ex(boolean var0) {
      byd = var0;
      GLFW.glfwSwapInterval(byd ? 1 : 0);
   }

   public static long aSy() {
      return g.a.bym;
   }

   public static void jy() {
      eF(true);
   }

   public static void eF(boolean var0) {
      try {
         aRU();
         bxS = false;
      } catch (org.lwjgl.b var2) {
         throw new RuntimeException(var2);
      }

      if (var0) {
         aSz();
      }
   }

   public static void aSz() {
      GLFW.glfwPollEvents();
      org.lwjgl.input.d.sg();
      org.lwjgl.input.e.sg();
      if (bya) {
         bya = false;
         bxX = true;
         displayWidth = byb;
         displayHeight = byc;
      } else {
         bxX = false;
      }
   }

   public static Canvas aSA() {
      return byi;
   }

   public static void a(Canvas var0) throws org.lwjgl.b {
      if (byi != var0) {
         byi = var0;
      }
   }

   public static void aRU() throws org.lwjgl.b {
      GLFW.glfwSwapBuffers(g.a.bym);
   }

   public static void destroy() {
      g.a.aSX();
      GLFW.glfwDestroyWindow(g.a.bym);
      bxP = false;
   }

   public static i aSB() {
      return bxU;
   }

   public static void a(i var0) throws org.lwjgl.b {
      bxU = var0;
   }

   public static i[] aSC() throws org.lwjgl.b {
      org.lwjgl.glfw.GLFWVidMode.Buffer var0 = GLFW.glfwGetVideoModes(GLFW.glfwGetPrimaryMonitor());
      i[] var1 = new i[var0.capacity()];

      for (int var2 = 0; var2 < var0.capacity(); var2++) {
         var0.position(var2);
         int var3 = var0.width();
         int var4 = var0.height();
         int var5 = var0.redBits() + var0.greenBits() + var0.blueBits();
         int var6 = var0.refreshRate();
         var1[var2] = new i(var3, var4, var5, var6);
      }

      return var1;
   }

   public static i awX() {
      long var0 = GLFW.glfwGetPrimaryMonitor();
      GLFWVidMode var2 = GLFW.glfwGetVideoMode(var0);
      return new i(var2.width(), var2.height(), var2.redBits() + var2.greenBits() + var2.blueBits(), var2.refreshRate());
   }

   public static boolean aSD() {
      return bxX;
   }

   public static int aoW() {
      return bxV;
   }

   public static int aoX() {
      return bxW;
   }

   public static int Ef() {
      return displayWidth;
   }

   public static int Ee() {
      return displayHeight;
   }

   public static int aSE() {
      return bxY;
   }

   public static int aSF() {
      return bxZ;
   }

   public static void jU(String var0) {
      bxM = var0;
      if (g.a.bym != 0L) {
         GLFW.glfwSetWindowTitle(aSy(), bxM);
      }
   }

   public static String apq() {
      return bxM;
   }

   public static boolean aSG() {
      return GLFW.glfwWindowShouldClose(g.a.bym);
   }

   public static boolean aEg() {
      return bxS;
   }

   public static void N(float var0, float var1, float var2) {
      if (g.a.bym != 0L) {
         GL11.glClearColor(var0, var1, var2, 1.0F);
         GL11.glClear(16384);
      }
   }

   public static int a(ByteBuffer[] var0) {
      try {
         if (g.a.bym == 0L) {
            byj = new Buffer(var0[1]);
         } else {
            GLFW.glfwSetWindowIcon(g.a.bym, new Buffer(var0[0]));
         }
      } catch (NullPointerException var2) {
         org.lwjgl.c.a("Couldn't set icon");
         var2.printStackTrace();
      }

      return 0;
   }

   public static boolean aSH() {
      return bxT;
   }

   public static void eG(boolean var0) {
      bxT = var0;
      if (bxT ^ var0 && g.a.bym != 0L) {
         IntBuffer var1 = BufferUtils.createIntBuffer(1);
         IntBuffer var2 = BufferUtils.createIntBuffer(1);
         GLFW.glfwGetWindowSize(g.a.bym, var1, var2);
         var1.rewind();
         var2.rewind();
         GLFW.glfwDefaultWindowHints();
         GLFW.glfwWindowHint(131076, bxR ? 1 : 0);
         GLFW.glfwWindowHint(131075, bxT ? 1 : 0);
         GLFW.glfwWindowHint(139271, 1);
         GLFW.glfwSetWindowSize(g.a.bym, var1.get(), var2.get());
      }

      bxT = var0;
   }

   public static void b(i var0) throws org.lwjgl.b {
      bxU = var0;
      ak(GLFW.glfwCreateWindow(var0.Ef(), var0.Ee(), bxM, var0.aSY() ? GLFW.glfwGetPrimaryMonitor() : 0L, 0L));
   }

   public static boolean aSI() {
      return bye;
   }

   public static void eH(boolean var0) throws org.lwjgl.b {
      if (aSI() || var0) {
         i var1 = aSB();
         int var2 = var0 ? 0 : aFQ.Ef() / 2 - var1.Ef() / 2;
         int var3 = var0 ? 0 : aFQ.Ee() / 2 - var1.Ee() / 2;
         GLFW.glfwSetWindowMonitor(aSy(), var0 ? GLFW.glfwGetPrimaryMonitor() : 0L, var2, var3, var1.Ef(), var1.Ee(), var1.aTa());
         bye = var0;
      }
   }

   public static void aRX() throws org.lwjgl.b {
      GLFW.glfwMakeContextCurrent(0L);
   }

   public static boolean aRV() throws org.lwjgl.b {
      return GLFW.glfwGetCurrentContext() == g.a.bym;
   }

   public static void aRW() throws org.lwjgl.b {
      if (!aRV()) {
      }
   }

   public static String aSJ() {
      return "GeNotSupportedAdapter";
   }

   public static String IK() {
      return "1.0 NOT SUPPORTED";
   }

   public static void C(int var0) {
      aa.C(var0);
   }

   public static j aSK() {
      return byh;
   }

   static h aSL() {
      return bxO;
   }

   private static void ak(long var0) {
      if (g.a.bym != 0L) {
         GLFW.glfwDestroyWindow(g.a.bym);
      }

      g.a.bym = var0;

      try {
         org.lwjgl.input.e.a(org.lwjgl.input.e.aRH());
      } catch (org.lwjgl.b var3) {
         System.err.println("Failed to set new window cursor!");
         var3.printStackTrace();
      }

      GLFW.glfwSetWindowTitle(var0, bxM);
      g.a.aSW();
      bxN = p.aTe();
      GLFW.glfwSwapInterval(0);
      GLFW.glfwShowWindow(g.a.bym);
   }

   static {
      org.lwjgl.f.aJi();
      long var0 = GLFW.glfwGetPrimaryMonitor();
      GLFWVidMode var2 = GLFW.glfwGetVideoMode(var0);
      int var3 = displayWidth = bxY = var2.width();
      int var4 = displayHeight = bxZ = var2.height();
      bxV = var3 / 2 - 427;
      bxW = var4 / 2 - 240;
   }

   static class a {
      static long bym;
      static GLFWKeyCallback byn;
      static GLFWCharCallback byo;
      static GLFWCursorEnterCallback byp;
      static GLFWCursorPosCallback byq;
      static GLFWMouseButtonCallback byr;
      static GLFWWindowFocusCallback bys;
      static GLFWWindowIconifyCallback byt;
      static GLFWWindowSizeCallback byu;
      static GLFWWindowPosCallback byv;
      static GLFWWindowRefreshCallback byw;
      static GLFWFramebufferSizeCallback byx;
      static GLFWScrollCallback byy;

      public static void aSW() {
         GLFW.glfwSetKeyCallback(bym, byn);
         GLFW.glfwSetCharCallback(bym, byo);
         GLFW.glfwSetCursorEnterCallback(bym, byp);
         GLFW.glfwSetCursorPosCallback(bym, byq);
         GLFW.glfwSetMouseButtonCallback(bym, byr);
         GLFW.glfwSetWindowFocusCallback(bym, bys);
         GLFW.glfwSetWindowIconifyCallback(bym, byt);
         GLFW.glfwSetWindowSizeCallback(bym, byu);
         GLFW.glfwSetWindowPosCallback(bym, byv);
         GLFW.glfwSetWindowRefreshCallback(bym, byw);
         GLFW.glfwSetFramebufferSizeCallback(bym, byx);
         GLFW.glfwSetScrollCallback(bym, byy);
      }

      public static void aSX() {
         Callbacks.glfwFreeCallbacks(bym);
         byn = null;
         byo = null;
         byp = null;
         byq = null;
         byr = null;
         bys = null;
         byt = null;
         byu = null;
         byv = null;
         byw = null;
         byx = null;
         byy = null;
      }
   }
}
