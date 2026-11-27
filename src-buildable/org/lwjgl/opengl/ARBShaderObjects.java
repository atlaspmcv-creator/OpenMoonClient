package org.lwjgl.opengl;

import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import javax.annotation.Nullable;
import org.lwjgl.PointerBuffer;
import org.lwjgl.system.APIUtil;
import org.lwjgl.system.Checks;
import org.lwjgl.system.JNI;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.system.MemoryUtil;
import org.lwjgl.system.NativeType;

public class ARBShaderObjects {
   public static final int bwR = 35648;
   public static final int bwS = 35662;
   public static final int bwT = 35663;
   public static final int bwU = 35712;
   public static final int bwV = 35713;
   public static final int bwW = 35714;
   public static final int bwX = 35715;
   public static final int bwY = 35716;
   public static final int bwZ = 35717;
   public static final int bxa = 35718;
   public static final int bxb = 35719;
   public static final int bxc = 35720;
   public static final int bxd = 35656;
   public static final int bxe = 35664;
   public static final int bxf = 35665;
   public static final int bxg = 35666;
   public static final int bxh = 35667;
   public static final int bxi = 35668;
   public static final int bxj = 35669;
   public static final int bxk = 35670;
   public static final int bxl = 35671;
   public static final int bxm = 35672;
   public static final int bxn = 35673;
   public static final int bxo = 35674;
   public static final int bxp = 35675;
   public static final int bxq = 35676;
   public static final int bxr = 35677;
   public static final int bxs = 35678;
   public static final int bxt = 35679;
   public static final int bxu = 35680;
   public static final int bxv = 35681;
   public static final int bxw = 35682;
   public static final int bxx = 35683;
   public static final int bxy = 35684;

   protected ARBShaderObjects() {
      throw new UnsupportedOperationException();
   }

   static boolean isAvailable(GLCapabilities var0) {
      return Checks.checkFunctions(
         new long[]{
            var0.glDeleteObjectARB,
            var0.glGetHandleARB,
            var0.glDetachObjectARB,
            var0.glCreateShaderObjectARB,
            var0.glShaderSourceARB,
            var0.glCompileShaderARB,
            var0.glCreateProgramObjectARB,
            var0.glAttachObjectARB,
            var0.glLinkProgramARB,
            var0.glUseProgramObjectARB,
            var0.glValidateProgramARB,
            var0.glUniform1fARB,
            var0.glUniform2fARB,
            var0.glUniform3fARB,
            var0.glUniform4fARB,
            var0.glUniform1iARB,
            var0.glUniform2iARB,
            var0.glUniform3iARB,
            var0.glUniform4iARB,
            var0.glUniform1fvARB,
            var0.glUniform2fvARB,
            var0.glUniform3fvARB,
            var0.glUniform4fvARB,
            var0.glUniform1ivARB,
            var0.glUniform2ivARB,
            var0.glUniform3ivARB,
            var0.glUniform4ivARB,
            var0.glUniformMatrix2fvARB,
            var0.glUniformMatrix3fvARB,
            var0.glUniformMatrix4fvARB,
            var0.glGetObjectParameterfvARB,
            var0.glGetObjectParameterivARB,
            var0.glGetInfoLogARB,
            var0.glGetAttachedObjectsARB,
            var0.glGetUniformLocationARB,
            var0.glGetActiveUniformARB,
            var0.glGetUniformfvARB,
            var0.glGetUniformivARB,
            var0.glGetShaderSourceARB
         }
      );
   }

   public static void a(int var0, ByteBuffer var1) {
      byte[] var2 = new byte[var1.remaining()];
      var1.get(var2);
      a(var0, new String(var2));
   }

   public static void b(@NativeType("GLint") int var0, @NativeType("GLfloat const *") FloatBuffer var1) {
      f(var0, var1);
   }

   public static void c(@NativeType("GLint") int var0, @NativeType("GLfloat const *") FloatBuffer var1) {
      g(var0, var1);
   }

   public static void d(@NativeType("GLint") int var0, @NativeType("GLfloat const *") FloatBuffer var1) {
      h(var0, var1);
   }

   public static void e(@NativeType("GLint") int var0, @NativeType("GLfloat const *") FloatBuffer var1) {
      i(var0, var1);
   }

   public static void a(@NativeType("GLint") int var0, @NativeType("GLfloat const *") IntBuffer var1) {
      e(var0, var1);
   }

   public static void b(@NativeType("GLint") int var0, @NativeType("GLfloat const *") IntBuffer var1) {
      f(var0, var1);
   }

   public static void c(@NativeType("GLint") int var0, @NativeType("GLfloat const *") IntBuffer var1) {
      g(var0, var1);
   }

   public static void d(@NativeType("GLint") int var0, @NativeType("GLfloat const *") IntBuffer var1) {
      h(var0, var1);
   }

   public static void c(@NativeType("GLhandleARB") int var0, @NativeType("GLenum") int var1, @NativeType("GLint *") IntBuffer var2) {
      d(var0, var1, var2);
   }

   public static native void glDeleteObjectARB(@NativeType("GLhandleARB") int var0);

   @NativeType("GLhandleARB")
   public static native int glGetHandleARB(@NativeType("GLenum") int var0);

   public static native void glDetachObjectARB(@NativeType("GLhandleARB") int var0, @NativeType("GLhandleARB") int var1);

   @NativeType("GLhandleARB")
   public static native int glCreateShaderObjectARB(@NativeType("GLenum") int var0);

   public static native void nglShaderSourceARB(int var0, int var1, long var2, long var4);

   public static void a(
      @NativeType("GLhandleARB") int var0, @NativeType("GLcharARB const **") PointerBuffer var1, @Nullable @NativeType("GLint const *") IntBuffer var2
   ) {
      if (Checks.CHECKS) {
         Checks.checkSafe(var2, var1.remaining());
      }

      nglShaderSourceARB(var0, var1.remaining(), MemoryUtil.memAddress(var1), MemoryUtil.memAddressSafe(var2));
   }

   public static void a(@NativeType("GLhandleARB") int var0, @NativeType("GLcharARB const **") CharSequence... var1) {
      MemoryStack var2 = MemoryStack.stackGet();
      int var3 = var2.getPointer();

      try {
         long var4 = APIUtil.apiArrayi(var2, MemoryUtil::memUTF8, var1);
         nglShaderSourceARB(var0, var1.length, var4, var4 - ((long)var1.length << 2));
         APIUtil.apiArrayFree(var4, var1.length);
      } finally {
         var2.setPointer(var3);
      }
   }

   public static void a(@NativeType("GLhandleARB") int var0, @NativeType("GLcharARB const **") CharSequence var1) {
      MemoryStack var2 = MemoryStack.stackGet();
      int var3 = var2.getPointer();

      try {
         long var4 = APIUtil.apiArrayi(var2, MemoryUtil::memUTF8, new CharSequence[]{var1});
         nglShaderSourceARB(var0, 1, var4, var4 - 4L);
         APIUtil.apiArrayFree(var4, 1);
      } finally {
         var2.setPointer(var3);
      }
   }

   public static native void glCompileShaderARB(@NativeType("GLhandleARB") int var0);

   @NativeType("GLhandleARB")
   public static native int glCreateProgramObjectARB();

   public static native void glAttachObjectARB(@NativeType("GLhandleARB") int var0, @NativeType("GLhandleARB") int var1);

   public static native void glLinkProgramARB(@NativeType("GLhandleARB") int var0);

   public static native void glUseProgramObjectARB(@NativeType("GLhandleARB") int var0);

   public static native void glValidateProgramARB(@NativeType("GLhandleARB") int var0);

   public static native void glUniform1fARB(@NativeType("GLint") int var0, @NativeType("GLfloat") float var1);

   public static native void glUniform2fARB(@NativeType("GLint") int var0, @NativeType("GLfloat") float var1, @NativeType("GLfloat") float var2);

   public static native void glUniform3fARB(
      @NativeType("GLint") int var0, @NativeType("GLfloat") float var1, @NativeType("GLfloat") float var2, @NativeType("GLfloat") float var3
   );

   public static native void glUniform4fARB(
      @NativeType("GLint") int var0,
      @NativeType("GLfloat") float var1,
      @NativeType("GLfloat") float var2,
      @NativeType("GLfloat") float var3,
      @NativeType("GLfloat") float var4
   );

   public static native void glUniform1iARB(@NativeType("GLint") int var0, @NativeType("GLint") int var1);

   public static native void glUniform2iARB(@NativeType("GLint") int var0, @NativeType("GLint") int var1, @NativeType("GLint") int var2);

   public static native void glUniform3iARB(
      @NativeType("GLint") int var0, @NativeType("GLint") int var1, @NativeType("GLint") int var2, @NativeType("GLint") int var3
   );

   public static native void glUniform4iARB(
      @NativeType("GLint") int var0, @NativeType("GLint") int var1, @NativeType("GLint") int var2, @NativeType("GLint") int var3, @NativeType("GLint") int var4
   );

   public static native void nglUniform1fvARB(int var0, int var1, long var2);

   public static void f(@NativeType("GLint") int var0, @NativeType("GLfloat const *") FloatBuffer var1) {
      nglUniform1fvARB(var0, var1.remaining(), MemoryUtil.memAddress(var1));
   }

   public static native void nglUniform2fvARB(int var0, int var1, long var2);

   public static void g(@NativeType("GLint") int var0, @NativeType("GLfloat const *") FloatBuffer var1) {
      nglUniform2fvARB(var0, var1.remaining() >> 1, MemoryUtil.memAddress(var1));
   }

   public static native void nglUniform3fvARB(int var0, int var1, long var2);

   public static void h(@NativeType("GLint") int var0, @NativeType("GLfloat const *") FloatBuffer var1) {
      nglUniform3fvARB(var0, var1.remaining() / 3, MemoryUtil.memAddress(var1));
   }

   public static native void nglUniform4fvARB(int var0, int var1, long var2);

   public static void i(@NativeType("GLint") int var0, @NativeType("GLfloat const *") FloatBuffer var1) {
      nglUniform4fvARB(var0, var1.remaining() >> 2, MemoryUtil.memAddress(var1));
   }

   public static native void nglUniform1ivARB(int var0, int var1, long var2);

   public static void e(@NativeType("GLint") int var0, @NativeType("GLint const *") IntBuffer var1) {
      nglUniform1ivARB(var0, var1.remaining(), MemoryUtil.memAddress(var1));
   }

   public static native void nglUniform2ivARB(int var0, int var1, long var2);

   public static void f(@NativeType("GLint") int var0, @NativeType("GLint const *") IntBuffer var1) {
      nglUniform2ivARB(var0, var1.remaining() >> 1, MemoryUtil.memAddress(var1));
   }

   public static native void nglUniform3ivARB(int var0, int var1, long var2);

   public static void g(@NativeType("GLint") int var0, @NativeType("GLint const *") IntBuffer var1) {
      nglUniform3ivARB(var0, var1.remaining() / 3, MemoryUtil.memAddress(var1));
   }

   public static native void nglUniform4ivARB(int var0, int var1, long var2);

   public static void h(@NativeType("GLint") int var0, @NativeType("GLint const *") IntBuffer var1) {
      nglUniform4ivARB(var0, var1.remaining() >> 2, MemoryUtil.memAddress(var1));
   }

   public static native void nglUniformMatrix2fvARB(int var0, int var1, boolean var2, long var3);

   public static void a(@NativeType("GLint") int var0, @NativeType("GLboolean") boolean var1, @NativeType("GLfloat const *") FloatBuffer var2) {
      nglUniformMatrix2fvARB(var0, var2.remaining() >> 2, var1, MemoryUtil.memAddress(var2));
   }

   public static native void nglUniformMatrix3fvARB(int var0, int var1, boolean var2, long var3);

   public static void b(@NativeType("GLint") int var0, @NativeType("GLboolean") boolean var1, @NativeType("GLfloat const *") FloatBuffer var2) {
      nglUniformMatrix3fvARB(var0, var2.remaining() / 9, var1, MemoryUtil.memAddress(var2));
   }

   public static native void nglUniformMatrix4fvARB(int var0, int var1, boolean var2, long var3);

   public static void c(@NativeType("GLint") int var0, @NativeType("GLboolean") boolean var1, @NativeType("GLfloat const *") FloatBuffer var2) {
      nglUniformMatrix4fvARB(var0, var2.remaining() >> 4, var1, MemoryUtil.memAddress(var2));
   }

   public static native void nglGetObjectParameterfvARB(int var0, int var1, long var2);

   public static void a(@NativeType("GLhandleARB") int var0, @NativeType("GLenum") int var1, @NativeType("GLfloat *") FloatBuffer var2) {
      if (Checks.CHECKS) {
         Checks.check(var2, 1);
      }

      nglGetObjectParameterfvARB(var0, var1, MemoryUtil.memAddress(var2));
   }

   public static native void nglGetObjectParameterivARB(int var0, int var1, long var2);

   public static void d(@NativeType("GLhandleARB") int var0, @NativeType("GLenum") int var1, @NativeType("GLint *") IntBuffer var2) {
      if (Checks.CHECKS) {
         Checks.check(var2, 1);
      }

      nglGetObjectParameterivARB(var0, var1, MemoryUtil.memAddress(var2));
   }

   @NativeType("void")
   public static int cF(@NativeType("GLhandleARB") int var0, @NativeType("GLenum") int var1) {
      MemoryStack var2 = MemoryStack.stackGet();
      int var3 = var2.getPointer();

      try {
         IntBuffer var4 = var2.callocInt(1);
         nglGetObjectParameterivARB(var0, var1, MemoryUtil.memAddress(var4));
         return var4.get(0);
      } finally {
         var2.setPointer(var3);
      }
   }

   public static native void nglGetInfoLogARB(int var0, int var1, long var2, long var4);

   public static void a(@NativeType("GLhandleARB") int var0, @Nullable @NativeType("GLsizei *") IntBuffer var1, @NativeType("GLcharARB *") ByteBuffer var2) {
      if (Checks.CHECKS) {
         Checks.checkSafe(var1, 1);
      }

      nglGetInfoLogARB(var0, var2.remaining(), MemoryUtil.memAddressSafe(var1), MemoryUtil.memAddress(var2));
   }

   @NativeType("void")
   public static String cG(@NativeType("GLhandleARB") int var0, @NativeType("GLsizei") int var1) {
      MemoryStack var2 = MemoryStack.stackGet();
      int var3 = var2.getPointer();
      ByteBuffer var4 = MemoryUtil.memAlloc(var1);

      try {
         IntBuffer var5 = var2.ints(0);
         nglGetInfoLogARB(var0, var1, MemoryUtil.memAddress(var5), MemoryUtil.memAddress(var4));
         return MemoryUtil.memUTF8(var4, var5.get(0));
      } finally {
         MemoryUtil.memFree(var4);
         var2.setPointer(var3);
      }
   }

   @NativeType("void")
   public static String la(@NativeType("GLhandleARB") int var0) {
      return cG(var0, cF(var0, 35716));
   }

   public static native void nglGetAttachedObjectsARB(int var0, int var1, long var2, long var4);

   public static void b(@NativeType("GLhandleARB") int var0, @Nullable @NativeType("GLsizei *") IntBuffer var1, @NativeType("GLhandleARB *") IntBuffer var2) {
      if (Checks.CHECKS) {
         Checks.checkSafe(var1, 1);
      }

      nglGetAttachedObjectsARB(var0, var2.remaining(), MemoryUtil.memAddressSafe(var1), MemoryUtil.memAddress(var2));
   }

   public static native int nglGetUniformLocationARB(int var0, long var1);

   @NativeType("GLint")
   public static int b(@NativeType("GLhandleARB") int var0, @NativeType("GLcharARB const *") ByteBuffer var1) {
      if (Checks.CHECKS) {
         Checks.checkNT1(var1);
      }

      return nglGetUniformLocationARB(var0, MemoryUtil.memAddress(var1));
   }

   @NativeType("GLint")
   public static int b(@NativeType("GLhandleARB") int var0, @NativeType("GLcharARB const *") CharSequence var1) {
      MemoryStack var2 = MemoryStack.stackGet();
      int var3 = var2.getPointer();

      try {
         var2.nUTF8(var1, true);
         long var4 = var2.getPointerAddress();
         return nglGetUniformLocationARB(var0, var4);
      } finally {
         var2.setPointer(var3);
      }
   }

   public static native void nglGetActiveUniformARB(int var0, int var1, int var2, long var3, long var5, long var7, long var9);

   public static void a(
      @NativeType("GLhandleARB") int var0,
      @NativeType("GLuint") int var1,
      @Nullable @NativeType("GLsizei *") IntBuffer var2,
      @NativeType("GLint *") IntBuffer var3,
      @NativeType("GLenum *") IntBuffer var4,
      @NativeType("GLcharARB *") ByteBuffer var5
   ) {
      if (Checks.CHECKS) {
         Checks.checkSafe(var2, 1);
         Checks.check(var3, 1);
         Checks.check(var4, 1);
      }

      nglGetActiveUniformARB(
         var0, var1, var5.remaining(), MemoryUtil.memAddressSafe(var2), MemoryUtil.memAddress(var3), MemoryUtil.memAddress(var4), MemoryUtil.memAddress(var5)
      );
   }

   @NativeType("void")
   public static String c(
      @NativeType("GLhandleARB") int var0,
      @NativeType("GLuint") int var1,
      @NativeType("GLsizei") int var2,
      @NativeType("GLint *") IntBuffer var3,
      @NativeType("GLenum *") IntBuffer var4
   ) {
      if (Checks.CHECKS) {
         Checks.check(var3, 1);
         Checks.check(var4, 1);
      }

      MemoryStack var5 = MemoryStack.stackGet();
      int var6 = var5.getPointer();

      try {
         IntBuffer var7 = var5.ints(0);
         ByteBuffer var8 = var5.malloc(var2);
         nglGetActiveUniformARB(
            var0, var1, var2, MemoryUtil.memAddress(var7), MemoryUtil.memAddress(var3), MemoryUtil.memAddress(var4), MemoryUtil.memAddress(var8)
         );
         return MemoryUtil.memUTF8(var8, var7.get(0));
      } finally {
         var5.setPointer(var6);
      }
   }

   @NativeType("void")
   public static String a(
      @NativeType("GLhandleARB") int var0, @NativeType("GLuint") int var1, @NativeType("GLint *") IntBuffer var2, @NativeType("GLenum *") IntBuffer var3
   ) {
      return c(var0, var1, cF(var0, 35719), var2, var3);
   }

   public static native void nglGetUniformfvARB(int var0, int var1, long var2);

   public static void b(@NativeType("GLhandleARB") int var0, @NativeType("GLint") int var1, @NativeType("GLfloat *") FloatBuffer var2) {
      if (Checks.CHECKS) {
         Checks.check(var2, 1);
      }

      nglGetUniformfvARB(var0, var1, MemoryUtil.memAddress(var2));
   }

   @NativeType("void")
   public static float cH(@NativeType("GLhandleARB") int var0, @NativeType("GLint") int var1) {
      MemoryStack var2 = MemoryStack.stackGet();
      int var3 = var2.getPointer();

      try {
         FloatBuffer var4 = var2.callocFloat(1);
         nglGetUniformfvARB(var0, var1, MemoryUtil.memAddress(var4));
         return var4.get(0);
      } finally {
         var2.setPointer(var3);
      }
   }

   public static native void nglGetUniformivARB(int var0, int var1, long var2);

   public static void e(@NativeType("GLhandleARB") int var0, @NativeType("GLint") int var1, @NativeType("GLint *") IntBuffer var2) {
      if (Checks.CHECKS) {
         Checks.check(var2, 1);
      }

      nglGetUniformivARB(var0, var1, MemoryUtil.memAddress(var2));
   }

   @NativeType("void")
   public static int cI(@NativeType("GLhandleARB") int var0, @NativeType("GLint") int var1) {
      MemoryStack var2 = MemoryStack.stackGet();
      int var3 = var2.getPointer();

      try {
         IntBuffer var4 = var2.callocInt(1);
         nglGetUniformivARB(var0, var1, MemoryUtil.memAddress(var4));
         return var4.get(0);
      } finally {
         var2.setPointer(var3);
      }
   }

   public static native void nglGetShaderSourceARB(int var0, int var1, long var2, long var4);

   public static void b(@NativeType("GLhandleARB") int var0, @Nullable @NativeType("GLsizei *") IntBuffer var1, @NativeType("GLcharARB *") ByteBuffer var2) {
      if (Checks.CHECKS) {
         Checks.checkSafe(var1, 1);
      }

      nglGetShaderSourceARB(var0, var2.remaining(), MemoryUtil.memAddressSafe(var1), MemoryUtil.memAddress(var2));
   }

   @NativeType("void")
   public static String cJ(@NativeType("GLhandleARB") int var0, @NativeType("GLsizei") int var1) {
      MemoryStack var2 = MemoryStack.stackGet();
      int var3 = var2.getPointer();
      ByteBuffer var4 = MemoryUtil.memAlloc(var1);

      try {
         IntBuffer var5 = var2.ints(0);
         nglGetShaderSourceARB(var0, var1, MemoryUtil.memAddress(var5), MemoryUtil.memAddress(var4));
         return MemoryUtil.memUTF8(var4, var5.get(0));
      } finally {
         MemoryUtil.memFree(var4);
         var2.setPointer(var3);
      }
   }

   @NativeType("void")
   public static String lb(@NativeType("GLhandleARB") int var0) {
      return cJ(var0, cF(var0, 35720));
   }

   public static void a(
      @NativeType("GLhandleARB") int var0, @NativeType("GLcharARB const **") PointerBuffer var1, @Nullable @NativeType("GLint const *") int[] var2
   ) {
      long var3 = GL.getICD().glShaderSourceARB;
      if (Checks.CHECKS) {
         Checks.check(var3);
         Checks.checkSafe(var2, var1.remaining());
      }

      JNI.callPPV(var0, var1.remaining(), MemoryUtil.memAddress(var1), var2, var3);
   }

   public static void b(@NativeType("GLint") int var0, @NativeType("GLfloat const *") float[] var1) {
      long var2 = GL.getICD().glUniform1fvARB;
      if (Checks.CHECKS) {
         Checks.check(var2);
      }

      JNI.callPV(var0, var1.length, var1, var2);
   }

   public static void c(@NativeType("GLint") int var0, @NativeType("GLfloat const *") float[] var1) {
      long var2 = GL.getICD().glUniform2fvARB;
      if (Checks.CHECKS) {
         Checks.check(var2);
      }

      JNI.callPV(var0, var1.length >> 1, var1, var2);
   }

   public static void d(@NativeType("GLint") int var0, @NativeType("GLfloat const *") float[] var1) {
      long var2 = GL.getICD().glUniform3fvARB;
      if (Checks.CHECKS) {
         Checks.check(var2);
      }

      JNI.callPV(var0, var1.length / 3, var1, var2);
   }

   public static void e(@NativeType("GLint") int var0, @NativeType("GLfloat const *") float[] var1) {
      long var2 = GL.getICD().glUniform4fvARB;
      if (Checks.CHECKS) {
         Checks.check(var2);
      }

      JNI.callPV(var0, var1.length >> 2, var1, var2);
   }

   public static void f(@NativeType("GLint") int var0, @NativeType("GLint const *") int[] var1) {
      long var2 = GL.getICD().glUniform1ivARB;
      if (Checks.CHECKS) {
         Checks.check(var2);
      }

      JNI.callPV(var0, var1.length, var1, var2);
   }

   public static void g(@NativeType("GLint") int var0, @NativeType("GLint const *") int[] var1) {
      long var2 = GL.getICD().glUniform2ivARB;
      if (Checks.CHECKS) {
         Checks.check(var2);
      }

      JNI.callPV(var0, var1.length >> 1, var1, var2);
   }

   public static void h(@NativeType("GLint") int var0, @NativeType("GLint const *") int[] var1) {
      long var2 = GL.getICD().glUniform3ivARB;
      if (Checks.CHECKS) {
         Checks.check(var2);
      }

      JNI.callPV(var0, var1.length / 3, var1, var2);
   }

   public static void i(@NativeType("GLint") int var0, @NativeType("GLint const *") int[] var1) {
      long var2 = GL.getICD().glUniform4ivARB;
      if (Checks.CHECKS) {
         Checks.check(var2);
      }

      JNI.callPV(var0, var1.length >> 2, var1, var2);
   }

   public static void a(@NativeType("GLint") int var0, @NativeType("GLboolean") boolean var1, @NativeType("GLfloat const *") float[] var2) {
      long var3 = GL.getICD().glUniformMatrix2fvARB;
      if (Checks.CHECKS) {
         Checks.check(var3);
      }

      JNI.callPV(var0, var2.length >> 2, var1, var2, var3);
   }

   public static void b(@NativeType("GLint") int var0, @NativeType("GLboolean") boolean var1, @NativeType("GLfloat const *") float[] var2) {
      long var3 = GL.getICD().glUniformMatrix3fvARB;
      if (Checks.CHECKS) {
         Checks.check(var3);
      }

      JNI.callPV(var0, var2.length / 9, var1, var2, var3);
   }

   public static void c(@NativeType("GLint") int var0, @NativeType("GLboolean") boolean var1, @NativeType("GLfloat const *") float[] var2) {
      long var3 = GL.getICD().glUniformMatrix4fvARB;
      if (Checks.CHECKS) {
         Checks.check(var3);
      }

      JNI.callPV(var0, var2.length >> 4, var1, var2, var3);
   }

   public static void a(@NativeType("GLhandleARB") int var0, @NativeType("GLenum") int var1, @NativeType("GLfloat *") float[] var2) {
      long var3 = GL.getICD().glGetObjectParameterfvARB;
      if (Checks.CHECKS) {
         Checks.check(var3);
         Checks.check(var2, 1);
      }

      JNI.callPV(var0, var1, var2, var3);
   }

   public static void a(@NativeType("GLhandleARB") int var0, @NativeType("GLenum") int var1, @NativeType("GLint *") int[] var2) {
      long var3 = GL.getICD().glGetObjectParameterivARB;
      if (Checks.CHECKS) {
         Checks.check(var3);
         Checks.check(var2, 1);
      }

      JNI.callPV(var0, var1, var2, var3);
   }

   public static void a(@NativeType("GLhandleARB") int var0, @Nullable @NativeType("GLsizei *") int[] var1, @NativeType("GLcharARB *") ByteBuffer var2) {
      long var3 = GL.getICD().glGetInfoLogARB;
      if (Checks.CHECKS) {
         Checks.check(var3);
         Checks.checkSafe(var1, 1);
      }

      JNI.callPPV(var0, var2.remaining(), var1, MemoryUtil.memAddress(var2), var3);
   }

   public static void a(@NativeType("GLhandleARB") int var0, @Nullable @NativeType("GLsizei *") int[] var1, @NativeType("GLhandleARB *") int[] var2) {
      long var3 = GL.getICD().glGetAttachedObjectsARB;
      if (Checks.CHECKS) {
         Checks.check(var3);
         Checks.checkSafe(var1, 1);
      }

      JNI.callPPV(var0, var2.length, var1, var2, var3);
   }

   public static void a(
      @NativeType("GLhandleARB") int var0,
      @NativeType("GLuint") int var1,
      @Nullable @NativeType("GLsizei *") int[] var2,
      @NativeType("GLint *") int[] var3,
      @NativeType("GLenum *") int[] var4,
      @NativeType("GLcharARB *") ByteBuffer var5
   ) {
      long var6 = GL.getICD().glGetActiveUniformARB;
      if (Checks.CHECKS) {
         Checks.check(var6);
         Checks.checkSafe(var2, 1);
         Checks.check(var3, 1);
         Checks.check(var4, 1);
      }

      JNI.callPPPPV(var0, var1, var5.remaining(), var2, var3, var4, MemoryUtil.memAddress(var5), var6);
   }

   public static void b(@NativeType("GLhandleARB") int var0, @NativeType("GLint") int var1, @NativeType("GLfloat *") float[] var2) {
      long var3 = GL.getICD().glGetUniformfvARB;
      if (Checks.CHECKS) {
         Checks.check(var3);
         Checks.check(var2, 1);
      }

      JNI.callPV(var0, var1, var2, var3);
   }

   public static void b(@NativeType("GLhandleARB") int var0, @NativeType("GLint") int var1, @NativeType("GLint *") int[] var2) {
      long var3 = GL.getICD().glGetUniformivARB;
      if (Checks.CHECKS) {
         Checks.check(var3);
         Checks.check(var2, 1);
      }

      JNI.callPV(var0, var1, var2, var3);
   }

   public static void b(@NativeType("GLhandleARB") int var0, @Nullable @NativeType("GLsizei *") int[] var1, @NativeType("GLcharARB *") ByteBuffer var2) {
      long var3 = GL.getICD().glGetShaderSourceARB;
      if (Checks.CHECKS) {
         Checks.check(var3);
         Checks.checkSafe(var1, 1);
      }

      JNI.callPPV(var0, var2.remaining(), var1, MemoryUtil.memAddress(var2), var3);
   }

   static {
      GL.initialize();
   }
}
