package org.lwjgl.opengl;

import java.nio.ByteBuffer;
import java.nio.DoubleBuffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.nio.LongBuffer;
import java.nio.ShortBuffer;
import javax.annotation.Nullable;
import org.lwjgl.PointerBuffer;
import org.lwjgl.system.Checks;
import org.lwjgl.system.NativeType;

public class o extends GL14 {
   public static final int GL_FOG_COORD_SRC = 33872;
   public static final int GL_FOG_COORD = 33873;
   public static final int GL_CURRENT_FOG_COORD = 33875;
   public static final int GL_FOG_COORD_ARRAY_TYPE = 33876;
   public static final int GL_FOG_COORD_ARRAY_STRIDE = 33877;
   public static final int GL_FOG_COORD_ARRAY_POINTER = 33878;
   public static final int GL_FOG_COORD_ARRAY = 33879;
   public static final int GL_FOG_COORD_ARRAY_BUFFER_BINDING = 34973;
   public static final int GL_SRC0_RGB = 34176;
   public static final int GL_SRC1_RGB = 34177;
   public static final int GL_SRC2_RGB = 34178;
   public static final int GL_SRC0_ALPHA = 34184;
   public static final int GL_SRC1_ALPHA = 34185;
   public static final int GL_SRC2_ALPHA = 34186;
   public static final int GL_ARRAY_BUFFER = 34962;
   public static final int GL_ELEMENT_ARRAY_BUFFER = 34963;
   public static final int GL_ARRAY_BUFFER_BINDING = 34964;
   public static final int GL_ELEMENT_ARRAY_BUFFER_BINDING = 34965;
   public static final int GL_VERTEX_ARRAY_BUFFER_BINDING = 34966;
   public static final int GL_NORMAL_ARRAY_BUFFER_BINDING = 34967;
   public static final int GL_COLOR_ARRAY_BUFFER_BINDING = 34968;
   public static final int GL_INDEX_ARRAY_BUFFER_BINDING = 34969;
   public static final int GL_TEXTURE_COORD_ARRAY_BUFFER_BINDING = 34970;
   public static final int GL_EDGE_FLAG_ARRAY_BUFFER_BINDING = 34971;
   public static final int GL_SECONDARY_COLOR_ARRAY_BUFFER_BINDING = 34972;
   public static final int GL_FOG_COORDINATE_ARRAY_BUFFER_BINDING = 34973;
   public static final int GL_WEIGHT_ARRAY_BUFFER_BINDING = 34974;
   public static final int GL_VERTEX_ATTRIB_ARRAY_BUFFER_BINDING = 34975;
   public static final int GL_STREAM_DRAW = 35040;
   public static final int GL_STREAM_READ = 35041;
   public static final int GL_STREAM_COPY = 35042;
   public static final int GL_STATIC_DRAW = 35044;
   public static final int GL_STATIC_READ = 35045;
   public static final int GL_STATIC_COPY = 35046;
   public static final int GL_DYNAMIC_DRAW = 35048;
   public static final int GL_DYNAMIC_READ = 35049;
   public static final int GL_DYNAMIC_COPY = 35050;
   public static final int GL_READ_ONLY = 35000;
   public static final int GL_WRITE_ONLY = 35001;
   public static final int GL_READ_WRITE = 35002;
   public static final int GL_BUFFER_SIZE = 34660;
   public static final int GL_BUFFER_USAGE = 34661;
   public static final int GL_BUFFER_ACCESS = 35003;
   public static final int GL_BUFFER_MAPPED = 35004;
   public static final int GL_BUFFER_MAP_POINTER = 35005;
   public static final int GL_SAMPLES_PASSED = 35092;
   public static final int GL_QUERY_COUNTER_BITS = 34916;
   public static final int GL_CURRENT_QUERY = 34917;
   public static final int GL_QUERY_RESULT = 34918;
   public static final int GL_QUERY_RESULT_AVAILABLE = 34919;

   protected o() {
      throw new UnsupportedOperationException();
   }

   static boolean isAvailable(GLCapabilities var0) {
      return Checks.checkFunctions(
         new long[]{
            var0.glBindBuffer,
            var0.glDeleteBuffers,
            var0.glGenBuffers,
            var0.glIsBuffer,
            var0.glBufferData,
            var0.glBufferSubData,
            var0.glGetBufferSubData,
            var0.glMapBuffer,
            var0.glUnmapBuffer,
            var0.glGetBufferParameteriv,
            var0.glGetBufferPointerv,
            var0.glGenQueries,
            var0.glDeleteQueries,
            var0.glIsQuery,
            var0.glBeginQuery,
            var0.glEndQuery,
            var0.glGetQueryiv,
            var0.glGetQueryObjectiv,
            var0.glGetQueryObjectuiv
         }
      );
   }

   public static void glBindBuffer(@NativeType("GLenum") int var0, @NativeType("GLuint") int var1) {
      e var2 = p.aTf();
      long var3 = var2.bxC.glDrawArrays;
      org.lwjgl.a.aj(var3);
      GL15C.glBindBuffer(var0, var1);
   }

   public static void nglDeleteBuffers(int var0, long var1) {
      GL15C.nglDeleteBuffers(var0, var1);
   }

   public static void glDeleteBuffers(@NativeType("GLuint const *") IntBuffer var0) {
      GL15C.glDeleteBuffers(var0);
   }

   public static void glDeleteBuffers(@NativeType("GLuint const *") int var0) {
      GL15C.glDeleteBuffers(var0);
   }

   public static void nglGenBuffers(int var0, long var1) {
      GL15C.nglGenBuffers(var0, var1);
   }

   public static void glGenBuffers(@NativeType("GLuint *") IntBuffer var0) {
      GL15C.glGenBuffers(var0);
   }

   @NativeType("void")
   public static int glGenBuffers() {
      return GL15C.glGenBuffers();
   }

   @NativeType("GLboolean")
   public static boolean glIsBuffer(@NativeType("GLuint") int var0) {
      return GL15C.glIsBuffer(var0);
   }

   public static void nglBufferData(int var0, long var1, long var3, int var5) {
      GL15C.nglBufferData(var0, var1, var3, var5);
   }

   public static void glBufferData(@NativeType("GLenum") int var0, @NativeType("GLsizeiptr") long var1, @NativeType("GLenum") int var3) {
      GL15C.glBufferData(var0, var1, var3);
   }

   public static void glBufferData(@NativeType("GLenum") int var0, @NativeType("void const *") ByteBuffer var1, @NativeType("GLenum") int var2) {
      GL15C.glBufferData(var0, var1, var2);
   }

   public static void glBufferData(@NativeType("GLenum") int var0, @NativeType("void const *") ShortBuffer var1, @NativeType("GLenum") int var2) {
      GL15C.glBufferData(var0, var1, var2);
   }

   public static void glBufferData(@NativeType("GLenum") int var0, @NativeType("void const *") IntBuffer var1, @NativeType("GLenum") int var2) {
      GL15C.glBufferData(var0, var1, var2);
   }

   public static void glBufferData(@NativeType("GLenum") int var0, @NativeType("void const *") LongBuffer var1, @NativeType("GLenum") int var2) {
      GL15C.glBufferData(var0, var1, var2);
   }

   public static void glBufferData(@NativeType("GLenum") int var0, @NativeType("void const *") FloatBuffer var1, @NativeType("GLenum") int var2) {
      GL15C.glBufferData(var0, var1, var2);
   }

   public static void glBufferData(@NativeType("GLenum") int var0, @NativeType("void const *") DoubleBuffer var1, @NativeType("GLenum") int var2) {
      GL15C.glBufferData(var0, var1, var2);
   }

   public static void nglBufferSubData(int var0, long var1, long var3, long var5) {
      GL15C.nglBufferSubData(var0, var1, var3, var5);
   }

   public static void glBufferSubData(@NativeType("GLenum") int var0, @NativeType("GLintptr") long var1, @NativeType("void const *") ByteBuffer var3) {
      GL15C.glBufferSubData(var0, var1, var3);
   }

   public static void glBufferSubData(@NativeType("GLenum") int var0, @NativeType("GLintptr") long var1, @NativeType("void const *") ShortBuffer var3) {
      GL15C.glBufferSubData(var0, var1, var3);
   }

   public static void glBufferSubData(@NativeType("GLenum") int var0, @NativeType("GLintptr") long var1, @NativeType("void const *") IntBuffer var3) {
      GL15C.glBufferSubData(var0, var1, var3);
   }

   public static void glBufferSubData(@NativeType("GLenum") int var0, @NativeType("GLintptr") long var1, @NativeType("void const *") LongBuffer var3) {
      GL15C.glBufferSubData(var0, var1, var3);
   }

   public static void glBufferSubData(@NativeType("GLenum") int var0, @NativeType("GLintptr") long var1, @NativeType("void const *") FloatBuffer var3) {
      GL15C.glBufferSubData(var0, var1, var3);
   }

   public static void glBufferSubData(@NativeType("GLenum") int var0, @NativeType("GLintptr") long var1, @NativeType("void const *") DoubleBuffer var3) {
      GL15C.glBufferSubData(var0, var1, var3);
   }

   public static void nglGetBufferSubData(int var0, long var1, long var3, long var5) {
      GL15C.nglGetBufferSubData(var0, var1, var3, var5);
   }

   public static void glGetBufferSubData(@NativeType("GLenum") int var0, @NativeType("GLintptr") long var1, @NativeType("void *") ByteBuffer var3) {
      GL15C.glGetBufferSubData(var0, var1, var3);
   }

   public static void glGetBufferSubData(@NativeType("GLenum") int var0, @NativeType("GLintptr") long var1, @NativeType("void *") ShortBuffer var3) {
      GL15C.glGetBufferSubData(var0, var1, var3);
   }

   public static void glGetBufferSubData(@NativeType("GLenum") int var0, @NativeType("GLintptr") long var1, @NativeType("void *") IntBuffer var3) {
      GL15C.glGetBufferSubData(var0, var1, var3);
   }

   public static void glGetBufferSubData(@NativeType("GLenum") int var0, @NativeType("GLintptr") long var1, @NativeType("void *") LongBuffer var3) {
      GL15C.glGetBufferSubData(var0, var1, var3);
   }

   public static void glGetBufferSubData(@NativeType("GLenum") int var0, @NativeType("GLintptr") long var1, @NativeType("void *") FloatBuffer var3) {
      GL15C.glGetBufferSubData(var0, var1, var3);
   }

   public static void glGetBufferSubData(@NativeType("GLenum") int var0, @NativeType("GLintptr") long var1, @NativeType("void *") DoubleBuffer var3) {
      GL15C.glGetBufferSubData(var0, var1, var3);
   }

   public static long nglMapBuffer(int var0, int var1) {
      return GL15C.nglMapBuffer(var0, var1);
   }

   @Nullable
   @NativeType("void *")
   public static ByteBuffer glMapBuffer(@NativeType("GLenum") int var0, @NativeType("GLenum") int var1) {
      return GL15C.glMapBuffer(var0, var1);
   }

   @Nullable
   @NativeType("void *")
   public static ByteBuffer glMapBuffer(@NativeType("GLenum") int var0, @NativeType("GLenum") int var1, @Nullable ByteBuffer var2) {
      return GL15C.glMapBuffer(var0, var1, var2);
   }

   @Nullable
   @NativeType("void *")
   public static ByteBuffer glMapBuffer(@NativeType("GLenum") int var0, @NativeType("GLenum") int var1, long var2, @Nullable ByteBuffer var4) {
      return GL15C.glMapBuffer(var0, var1, var2, var4);
   }

   @NativeType("GLboolean")
   public static boolean glUnmapBuffer(@NativeType("GLenum") int var0) {
      return GL15C.glUnmapBuffer(var0);
   }

   public static void nglGetBufferParameteriv(int var0, int var1, long var2) {
      GL15C.nglGetBufferParameteriv(var0, var1, var2);
   }

   public static void glGetBufferParameteriv(@NativeType("GLenum") int var0, @NativeType("GLenum") int var1, @NativeType("GLint *") IntBuffer var2) {
      GL15C.glGetBufferParameteriv(var0, var1, var2);
   }

   @NativeType("void")
   public static int glGetBufferParameteri(@NativeType("GLenum") int var0, @NativeType("GLenum") int var1) {
      return GL15C.glGetBufferParameteri(var0, var1);
   }

   public static void nglGetBufferPointerv(int var0, int var1, long var2) {
      GL15C.nglGetBufferPointerv(var0, var1, var2);
   }

   public static void glGetBufferPointerv(@NativeType("GLenum") int var0, @NativeType("GLenum") int var1, @NativeType("void **") PointerBuffer var2) {
      GL15C.glGetBufferPointerv(var0, var1, var2);
   }

   @NativeType("void")
   public static long glGetBufferPointer(@NativeType("GLenum") int var0, @NativeType("GLenum") int var1) {
      return GL15C.glGetBufferPointer(var0, var1);
   }

   public static void nglGenQueries(int var0, long var1) {
      GL15C.nglGenQueries(var0, var1);
   }

   public static void glGenQueries(@NativeType("GLuint *") IntBuffer var0) {
      GL15C.glGenQueries(var0);
   }

   @NativeType("void")
   public static int glGenQueries() {
      return GL15C.glGenQueries();
   }

   public static void nglDeleteQueries(int var0, long var1) {
      GL15C.nglDeleteQueries(var0, var1);
   }

   public static void glDeleteQueries(@NativeType("GLuint const *") IntBuffer var0) {
      GL15C.glDeleteQueries(var0);
   }

   public static void glDeleteQueries(@NativeType("GLuint const *") int var0) {
      GL15C.glDeleteQueries(var0);
   }

   @NativeType("GLboolean")
   public static boolean glIsQuery(@NativeType("GLuint") int var0) {
      return GL15C.glIsQuery(var0);
   }

   public static void glBeginQuery(@NativeType("GLenum") int var0, @NativeType("GLuint") int var1) {
      GL15C.glBeginQuery(var0, var1);
   }

   public static void glEndQuery(@NativeType("GLenum") int var0) {
      GL15C.glEndQuery(var0);
   }

   public static void nglGetQueryiv(int var0, int var1, long var2) {
      GL15C.nglGetQueryiv(var0, var1, var2);
   }

   public static void glGetQueryiv(@NativeType("GLenum") int var0, @NativeType("GLenum") int var1, @NativeType("GLint *") IntBuffer var2) {
      GL15C.glGetQueryiv(var0, var1, var2);
   }

   @NativeType("void")
   public static int glGetQueryi(@NativeType("GLenum") int var0, @NativeType("GLenum") int var1) {
      return GL15C.glGetQueryi(var0, var1);
   }

   public static void nglGetQueryObjectiv(int var0, int var1, long var2) {
      GL15C.nglGetQueryObjectiv(var0, var1, var2);
   }

   public static void glGetQueryObjectiv(@NativeType("GLuint") int var0, @NativeType("GLenum") int var1, @NativeType("GLint *") IntBuffer var2) {
      GL15C.glGetQueryObjectiv(var0, var1, var2);
   }

   @NativeType("void")
   public static int glGetQueryObjecti(@NativeType("GLuint") int var0, @NativeType("GLenum") int var1) {
      return GL15C.glGetQueryObjecti(var0, var1);
   }

   public static void nglGetQueryObjectuiv(int var0, int var1, long var2) {
      GL15C.nglGetQueryObjectuiv(var0, var1, var2);
   }

   public static void glGetQueryObjectuiv(@NativeType("GLuint") int var0, @NativeType("GLenum") int var1, @NativeType("GLuint *") IntBuffer var2) {
      GL15C.glGetQueryObjectuiv(var0, var1, var2);
   }

   @NativeType("void")
   public static int glGetQueryObjectui(@NativeType("GLuint") int var0, @NativeType("GLenum") int var1) {
      return GL15C.glGetQueryObjectui(var0, var1);
   }

   public static void glDeleteBuffers(@NativeType("GLuint const *") int[] var0) {
      GL15C.glDeleteBuffers(var0);
   }

   public static void glGenBuffers(@NativeType("GLuint *") int[] var0) {
      GL15C.glGenBuffers(var0);
   }

   public static void glBufferData(@NativeType("GLenum") int var0, @NativeType("void const *") short[] var1, @NativeType("GLenum") int var2) {
      GL15C.glBufferData(var0, var1, var2);
   }

   public static void glBufferData(@NativeType("GLenum") int var0, @NativeType("void const *") int[] var1, @NativeType("GLenum") int var2) {
      GL15C.glBufferData(var0, var1, var2);
   }

   public static void glBufferData(@NativeType("GLenum") int var0, @NativeType("void const *") long[] var1, @NativeType("GLenum") int var2) {
      GL15C.glBufferData(var0, var1, var2);
   }

   public static void glBufferData(@NativeType("GLenum") int var0, @NativeType("void const *") float[] var1, @NativeType("GLenum") int var2) {
      GL15C.glBufferData(var0, var1, var2);
   }

   public static void glBufferData(@NativeType("GLenum") int var0, @NativeType("void const *") double[] var1, @NativeType("GLenum") int var2) {
      GL15C.glBufferData(var0, var1, var2);
   }

   public static void glBufferSubData(@NativeType("GLenum") int var0, @NativeType("GLintptr") long var1, @NativeType("void const *") short[] var3) {
      GL15C.glBufferSubData(var0, var1, var3);
   }

   public static void glBufferSubData(@NativeType("GLenum") int var0, @NativeType("GLintptr") long var1, @NativeType("void const *") int[] var3) {
      GL15C.glBufferSubData(var0, var1, var3);
   }

   public static void glBufferSubData(@NativeType("GLenum") int var0, @NativeType("GLintptr") long var1, @NativeType("void const *") long[] var3) {
      GL15C.glBufferSubData(var0, var1, var3);
   }

   public static void glBufferSubData(@NativeType("GLenum") int var0, @NativeType("GLintptr") long var1, @NativeType("void const *") float[] var3) {
      GL15C.glBufferSubData(var0, var1, var3);
   }

   public static void glBufferSubData(@NativeType("GLenum") int var0, @NativeType("GLintptr") long var1, @NativeType("void const *") double[] var3) {
      GL15C.glBufferSubData(var0, var1, var3);
   }

   public static void glGetBufferSubData(@NativeType("GLenum") int var0, @NativeType("GLintptr") long var1, @NativeType("void *") short[] var3) {
      GL15C.glGetBufferSubData(var0, var1, var3);
   }

   public static void glGetBufferSubData(@NativeType("GLenum") int var0, @NativeType("GLintptr") long var1, @NativeType("void *") int[] var3) {
      GL15C.glGetBufferSubData(var0, var1, var3);
   }

   public static void glGetBufferSubData(@NativeType("GLenum") int var0, @NativeType("GLintptr") long var1, @NativeType("void *") long[] var3) {
      GL15C.glGetBufferSubData(var0, var1, var3);
   }

   public static void glGetBufferSubData(@NativeType("GLenum") int var0, @NativeType("GLintptr") long var1, @NativeType("void *") float[] var3) {
      GL15C.glGetBufferSubData(var0, var1, var3);
   }

   public static void glGetBufferSubData(@NativeType("GLenum") int var0, @NativeType("GLintptr") long var1, @NativeType("void *") double[] var3) {
      GL15C.glGetBufferSubData(var0, var1, var3);
   }

   public static void glGetBufferParameteriv(@NativeType("GLenum") int var0, @NativeType("GLenum") int var1, @NativeType("GLint *") int[] var2) {
      GL15C.glGetBufferParameteriv(var0, var1, var2);
   }

   public static void glGenQueries(@NativeType("GLuint *") int[] var0) {
      GL15C.glGenQueries(var0);
   }

   public static void glDeleteQueries(@NativeType("GLuint const *") int[] var0) {
      GL15C.glDeleteQueries(var0);
   }

   public static void glGetQueryiv(@NativeType("GLenum") int var0, @NativeType("GLenum") int var1, @NativeType("GLint *") int[] var2) {
      GL15C.glGetQueryiv(var0, var1, var2);
   }

   public static void glGetQueryObjectiv(@NativeType("GLuint") int var0, @NativeType("GLenum") int var1, @NativeType("GLint *") int[] var2) {
      GL15C.glGetQueryObjectiv(var0, var1, var2);
   }

   public static void glGetQueryObjectuiv(@NativeType("GLuint") int var0, @NativeType("GLenum") int var1, @NativeType("GLuint *") int[] var2) {
      GL15C.glGetQueryObjectuiv(var0, var1, var2);
   }

   static {
      GL.initialize();
   }
}
