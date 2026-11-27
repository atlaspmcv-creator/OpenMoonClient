package org.lwjgl.opengl;

import java.nio.ByteBuffer;
import java.nio.DoubleBuffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.nio.ShortBuffer;
import javax.annotation.Nullable;
import org.lwjgl.BufferUtils;
import org.lwjgl.PointerBuffer;
import org.lwjgl.system.Checks;
import org.lwjgl.system.MemoryUtil;
import org.lwjgl.system.NativeType;

public class GL20 extends o {
   public static final int GL_SHADING_LANGUAGE_VERSION = 35724;
   public static final int GL_CURRENT_PROGRAM = 35725;
   public static final int GL_SHADER_TYPE = 35663;
   public static final int GL_DELETE_STATUS = 35712;
   public static final int GL_COMPILE_STATUS = 35713;
   public static final int GL_LINK_STATUS = 35714;
   public static final int GL_VALIDATE_STATUS = 35715;
   public static final int GL_INFO_LOG_LENGTH = 35716;
   public static final int GL_ATTACHED_SHADERS = 35717;
   public static final int GL_ACTIVE_UNIFORMS = 35718;
   public static final int GL_ACTIVE_UNIFORM_MAX_LENGTH = 35719;
   public static final int GL_ACTIVE_ATTRIBUTES = 35721;
   public static final int GL_ACTIVE_ATTRIBUTE_MAX_LENGTH = 35722;
   public static final int GL_SHADER_SOURCE_LENGTH = 35720;
   public static final int GL_FLOAT_VEC2 = 35664;
   public static final int GL_FLOAT_VEC3 = 35665;
   public static final int GL_FLOAT_VEC4 = 35666;
   public static final int GL_INT_VEC2 = 35667;
   public static final int GL_INT_VEC3 = 35668;
   public static final int GL_INT_VEC4 = 35669;
   public static final int GL_BOOL = 35670;
   public static final int GL_BOOL_VEC2 = 35671;
   public static final int GL_BOOL_VEC3 = 35672;
   public static final int GL_BOOL_VEC4 = 35673;
   public static final int GL_FLOAT_MAT2 = 35674;
   public static final int GL_FLOAT_MAT3 = 35675;
   public static final int GL_FLOAT_MAT4 = 35676;
   public static final int GL_SAMPLER_1D = 35677;
   public static final int GL_SAMPLER_2D = 35678;
   public static final int GL_SAMPLER_3D = 35679;
   public static final int GL_SAMPLER_CUBE = 35680;
   public static final int GL_SAMPLER_1D_SHADOW = 35681;
   public static final int GL_SAMPLER_2D_SHADOW = 35682;
   public static final int GL_VERTEX_SHADER = 35633;
   public static final int GL_MAX_VERTEX_UNIFORM_COMPONENTS = 35658;
   public static final int GL_MAX_VARYING_FLOATS = 35659;
   public static final int GL_MAX_VERTEX_ATTRIBS = 34921;
   public static final int GL_MAX_TEXTURE_IMAGE_UNITS = 34930;
   public static final int GL_MAX_VERTEX_TEXTURE_IMAGE_UNITS = 35660;
   public static final int GL_MAX_COMBINED_TEXTURE_IMAGE_UNITS = 35661;
   public static final int GL_MAX_TEXTURE_COORDS = 34929;
   public static final int GL_VERTEX_PROGRAM_POINT_SIZE = 34370;
   public static final int GL_VERTEX_PROGRAM_TWO_SIDE = 34371;
   public static final int GL_VERTEX_ATTRIB_ARRAY_ENABLED = 34338;
   public static final int GL_VERTEX_ATTRIB_ARRAY_SIZE = 34339;
   public static final int GL_VERTEX_ATTRIB_ARRAY_STRIDE = 34340;
   public static final int GL_VERTEX_ATTRIB_ARRAY_TYPE = 34341;
   public static final int GL_VERTEX_ATTRIB_ARRAY_NORMALIZED = 34922;
   public static final int GL_CURRENT_VERTEX_ATTRIB = 34342;
   public static final int GL_VERTEX_ATTRIB_ARRAY_POINTER = 34373;
   public static final int GL_FRAGMENT_SHADER = 35632;
   public static final int GL_MAX_FRAGMENT_UNIFORM_COMPONENTS = 35657;
   public static final int GL_FRAGMENT_SHADER_DERIVATIVE_HINT = 35723;
   public static final int GL_MAX_DRAW_BUFFERS = 34852;
   public static final int GL_DRAW_BUFFER0 = 34853;
   public static final int GL_DRAW_BUFFER1 = 34854;
   public static final int GL_DRAW_BUFFER2 = 34855;
   public static final int GL_DRAW_BUFFER3 = 34856;
   public static final int GL_DRAW_BUFFER4 = 34857;
   public static final int GL_DRAW_BUFFER5 = 34858;
   public static final int GL_DRAW_BUFFER6 = 34859;
   public static final int GL_DRAW_BUFFER7 = 34860;
   public static final int GL_DRAW_BUFFER8 = 34861;
   public static final int GL_DRAW_BUFFER9 = 34862;
   public static final int GL_DRAW_BUFFER10 = 34863;
   public static final int GL_DRAW_BUFFER11 = 34864;
   public static final int GL_DRAW_BUFFER12 = 34865;
   public static final int GL_DRAW_BUFFER13 = 34866;
   public static final int GL_DRAW_BUFFER14 = 34867;
   public static final int GL_DRAW_BUFFER15 = 34868;
   public static final int GL_POINT_SPRITE = 34913;
   public static final int GL_COORD_REPLACE = 34914;
   public static final int GL_POINT_SPRITE_COORD_ORIGIN = 36000;
   public static final int GL_LOWER_LEFT = 36001;
   public static final int GL_UPPER_LEFT = 36002;
   public static final int GL_BLEND_EQUATION_RGB = 32777;
   public static final int GL_BLEND_EQUATION_ALPHA = 34877;
   public static final int GL_STENCIL_BACK_FUNC = 34816;
   public static final int GL_STENCIL_BACK_FAIL = 34817;
   public static final int GL_STENCIL_BACK_PASS_DEPTH_FAIL = 34818;
   public static final int GL_STENCIL_BACK_PASS_DEPTH_PASS = 34819;
   public static final int GL_STENCIL_BACK_REF = 36003;
   public static final int GL_STENCIL_BACK_VALUE_MASK = 36004;
   public static final int GL_STENCIL_BACK_WRITEMASK = 36005;

   protected GL20() {
      throw new UnsupportedOperationException();
   }

   static boolean isAvailable(GLCapabilities var0) {
      return Checks.checkFunctions(
         new long[]{
            var0.glCreateProgram,
            var0.glDeleteProgram,
            var0.glIsProgram,
            var0.glCreateShader,
            var0.glDeleteShader,
            var0.glIsShader,
            var0.glAttachShader,
            var0.glDetachShader,
            var0.glShaderSource,
            var0.glCompileShader,
            var0.glLinkProgram,
            var0.glUseProgram,
            var0.glValidateProgram,
            var0.glUniform1f,
            var0.glUniform2f,
            var0.glUniform3f,
            var0.glUniform4f,
            var0.glUniform1i,
            var0.glUniform2i,
            var0.glUniform3i,
            var0.glUniform4i,
            var0.glUniform1fv,
            var0.glUniform2fv,
            var0.glUniform3fv,
            var0.glUniform4fv,
            var0.glUniform1iv,
            var0.glUniform2iv,
            var0.glUniform3iv,
            var0.glUniform4iv,
            var0.glUniformMatrix2fv,
            var0.glUniformMatrix3fv,
            var0.glUniformMatrix4fv,
            var0.glGetShaderiv,
            var0.glGetProgramiv,
            var0.glGetShaderInfoLog,
            var0.glGetProgramInfoLog,
            var0.glGetAttachedShaders,
            var0.glGetUniformLocation,
            var0.glGetActiveUniform,
            var0.glGetUniformfv,
            var0.glGetUniformiv,
            var0.glGetShaderSource,
            var0.glVertexAttrib1f,
            var0.glVertexAttrib1s,
            var0.glVertexAttrib1d,
            var0.glVertexAttrib2f,
            var0.glVertexAttrib2s,
            var0.glVertexAttrib2d,
            var0.glVertexAttrib3f,
            var0.glVertexAttrib3s,
            var0.glVertexAttrib3d,
            var0.glVertexAttrib4f,
            var0.glVertexAttrib4s,
            var0.glVertexAttrib4d,
            var0.glVertexAttrib4Nub,
            var0.glVertexAttrib1fv,
            var0.glVertexAttrib1sv,
            var0.glVertexAttrib1dv,
            var0.glVertexAttrib2fv,
            var0.glVertexAttrib2sv,
            var0.glVertexAttrib2dv,
            var0.glVertexAttrib3fv,
            var0.glVertexAttrib3sv,
            var0.glVertexAttrib3dv,
            var0.glVertexAttrib4fv,
            var0.glVertexAttrib4sv,
            var0.glVertexAttrib4dv,
            var0.glVertexAttrib4iv,
            var0.glVertexAttrib4bv,
            var0.glVertexAttrib4ubv,
            var0.glVertexAttrib4usv,
            var0.glVertexAttrib4uiv,
            var0.glVertexAttrib4Nbv,
            var0.glVertexAttrib4Nsv,
            var0.glVertexAttrib4Niv,
            var0.glVertexAttrib4Nubv,
            var0.glVertexAttrib4Nusv,
            var0.glVertexAttrib4Nuiv,
            var0.glVertexAttribPointer,
            var0.glEnableVertexAttribArray,
            var0.glDisableVertexAttribArray,
            var0.glBindAttribLocation,
            var0.glGetActiveAttrib,
            var0.glGetAttribLocation,
            var0.glGetVertexAttribiv,
            var0.glGetVertexAttribfv,
            var0.glGetVertexAttribdv,
            var0.glGetVertexAttribPointerv,
            var0.glDrawBuffers,
            var0.glBlendEquationSeparate,
            var0.glStencilOpSeparate,
            var0.glStencilFuncSeparate,
            var0.glStencilMaskSeparate
         }
      );
   }

   public static void glVertexAttribPointer(int var0, int var1, boolean var2, boolean var3, int var4, ByteBuffer var5) {
      int var6 = var2 ? 5121 : 5120;
      glVertexAttribPointer(var0, var1, var6, var3, var4, var5);
   }

   public static void glVertexAttribPointer(int var0, int var1, boolean var2, boolean var3, int var4, ShortBuffer var5) {
      nglVertexAttribPointer(var0, var1, var2 ? 5123 : 5122, var3, var4, MemoryUtil.memAddress(var5));
   }

   public static void glVertexAttribPointer(int var0, int var1, boolean var2, boolean var3, int var4, IntBuffer var5) {
      nglVertexAttribPointer(var0, var1, var2 ? 5125 : 5124, var3, var4, MemoryUtil.memAddress(var5));
   }

   public static String glGetActiveAttrib(int var0, int var1, int var2, IntBuffer var3) {
      IntBuffer var4 = BufferUtils.createIntBuffer(1);
      String var5 = glGetActiveAttrib(var0, var1, var2, var3, var4);
      var3.put(var4.get(0));
      return var5;
   }

   public static String glGetActiveUniform(int var0, int var1, int var2, IntBuffer var3) {
      IntBuffer var4 = BufferUtils.createIntBuffer(1);
      String var5 = glGetActiveUniform(var0, var1, var2, var3, var4);
      var3.put(var4.get(0));
      return var5;
   }

   public static void glShaderSource(int var0, ByteBuffer var1) {
      byte[] var2 = new byte[var1.remaining()];
      var1.get(var2);
      glShaderSource(var0, new String(var2));
   }

   @Deprecated
   public static int glGetProgram(int var0, int var1) {
      return glGetProgrami(var0, var1);
   }

   public static void glGetProgram(int var0, int var1, IntBuffer var2) {
      glGetProgramiv(var0, var1, var2);
   }

   @Deprecated
   public static int glGetShader(int var0, int var1) {
      return glGetShaderi(var0, var1);
   }

   public static void glGetShader(int var0, int var1, IntBuffer var2) {
      glGetShaderiv(var0, var1, var2);
   }

   public static void glGetUniform(int var0, int var1, FloatBuffer var2) {
      glGetUniformfv(var0, var1, var2);
   }

   public static void glGetUniform(int var0, int var1, IntBuffer var2) {
      glGetUniformiv(var0, var1, var2);
   }

   public static void glGetVertexAttrib(int var0, int var1, DoubleBuffer var2) {
      glGetVertexAttribdv(var0, var1, var2);
   }

   public static void glGetVertexAttrib(int var0, int var1, FloatBuffer var2) {
      glGetVertexAttribfv(var0, var1, var2);
   }

   public static void glGetVertexAttrib(int var0, int var1, IntBuffer var2) {
      glGetVertexAttribiv(var0, var1, var2);
   }

   public static void glUniform1(int var0, FloatBuffer var1) {
      glUniform1fv(var0, var1);
   }

   public static void glUniform1(int var0, IntBuffer var1) {
      glUniform1iv(var0, var1);
   }

   public static void glUniform2(int var0, FloatBuffer var1) {
      glUniform2fv(var0, var1);
   }

   public static void glUniform2(int var0, IntBuffer var1) {
      glUniform2iv(var0, var1);
   }

   public static void glUniform3(int var0, FloatBuffer var1) {
      glUniform3fv(var0, var1);
   }

   public static void glUniform3(int var0, IntBuffer var1) {
      glUniform3iv(var0, var1);
   }

   public static void glUniform4(int var0, FloatBuffer var1) {
      glUniform4fv(var0, var1);
   }

   public static void glUniform4(int var0, IntBuffer var1) {
      glUniform4iv(var0, var1);
   }

   public static void glUniformMatrix2(int var0, boolean var1, FloatBuffer var2) {
      glUniformMatrix2fv(var0, var1, var2);
   }

   public static void glUniformMatrix3(int var0, boolean var1, FloatBuffer var2) {
      glUniformMatrix3fv(var0, var1, var2);
   }

   public static void glUniformMatrix4(int var0, boolean var1, FloatBuffer var2) {
      glUniformMatrix4fv(var0, var1, var2);
   }

   public static void glVertexAttribPointer(int var0, int var1, boolean var2, int var3, FloatBuffer var4) {
      glVertexAttribPointer(var0, var1, 5126, var2, var3, var4);
   }

   @NativeType("GLuint")
   public static int glCreateProgram() {
      return GL20C.glCreateProgram();
   }

   public static void glDeleteProgram(@NativeType("GLuint") int var0) {
      GL20C.glDeleteProgram(var0);
   }

   @NativeType("GLboolean")
   public static boolean glIsProgram(@NativeType("GLuint") int var0) {
      return GL20C.glIsProgram(var0);
   }

   @NativeType("GLuint")
   public static int glCreateShader(@NativeType("GLenum") int var0) {
      return GL20C.glCreateShader(var0);
   }

   public static void glDeleteShader(@NativeType("GLuint") int var0) {
      GL20C.glDeleteShader(var0);
   }

   @NativeType("GLboolean")
   public static boolean glIsShader(@NativeType("GLuint") int var0) {
      return GL20C.glIsShader(var0);
   }

   public static void glAttachShader(@NativeType("GLuint") int var0, @NativeType("GLuint") int var1) {
      GL20C.glAttachShader(var0, var1);
   }

   public static void glDetachShader(@NativeType("GLuint") int var0, @NativeType("GLuint") int var1) {
      GL20C.glDetachShader(var0, var1);
   }

   public static void nglShaderSource(int var0, int var1, long var2, long var4) {
      GL20C.nglShaderSource(var0, var1, var2, var4);
   }

   public static void glShaderSource(
      @NativeType("GLuint") int var0, @NativeType("GLchar const **") PointerBuffer var1, @Nullable @NativeType("GLint const *") IntBuffer var2
   ) {
      GL20C.glShaderSource(var0, var1, var2);
   }

   public static void glShaderSource(@NativeType("GLuint") int var0, @NativeType("GLchar const **") CharSequence... var1) {
      GL20C.glShaderSource(var0, var1);
   }

   public static void glShaderSource(@NativeType("GLuint") int var0, @NativeType("GLchar const **") CharSequence var1) {
      GL20C.glShaderSource(var0, var1);
   }

   public static void glCompileShader(@NativeType("GLuint") int var0) {
      GL20C.glCompileShader(var0);
   }

   public static void glLinkProgram(@NativeType("GLuint") int var0) {
      GL20C.glLinkProgram(var0);
   }

   public static void glUseProgram(@NativeType("GLuint") int var0) {
      GL20C.glUseProgram(var0);
   }

   public static void glValidateProgram(@NativeType("GLuint") int var0) {
      GL20C.glValidateProgram(var0);
   }

   public static void glUniform1f(@NativeType("GLint") int var0, @NativeType("GLfloat") float var1) {
      GL20C.glUniform1f(var0, var1);
   }

   public static void glUniform2f(@NativeType("GLint") int var0, @NativeType("GLfloat") float var1, @NativeType("GLfloat") float var2) {
      GL20C.glUniform2f(var0, var1, var2);
   }

   public static void glUniform3f(
      @NativeType("GLint") int var0, @NativeType("GLfloat") float var1, @NativeType("GLfloat") float var2, @NativeType("GLfloat") float var3
   ) {
      GL20C.glUniform3f(var0, var1, var2, var3);
   }

   public static void glUniform4f(
      @NativeType("GLint") int var0,
      @NativeType("GLfloat") float var1,
      @NativeType("GLfloat") float var2,
      @NativeType("GLfloat") float var3,
      @NativeType("GLfloat") float var4
   ) {
      GL20C.glUniform4f(var0, var1, var2, var3, var4);
   }

   public static void glUniform1i(@NativeType("GLint") int var0, @NativeType("GLint") int var1) {
      GL20C.glUniform1i(var0, var1);
   }

   public static void glUniform2i(@NativeType("GLint") int var0, @NativeType("GLint") int var1, @NativeType("GLint") int var2) {
      GL20C.glUniform2i(var0, var1, var2);
   }

   public static void glUniform3i(@NativeType("GLint") int var0, @NativeType("GLint") int var1, @NativeType("GLint") int var2, @NativeType("GLint") int var3) {
      GL20C.glUniform3i(var0, var1, var2, var3);
   }

   public static void glUniform4i(
      @NativeType("GLint") int var0, @NativeType("GLint") int var1, @NativeType("GLint") int var2, @NativeType("GLint") int var3, @NativeType("GLint") int var4
   ) {
      GL20C.glUniform4i(var0, var1, var2, var3, var4);
   }

   public static void nglUniform1fv(int var0, int var1, long var2) {
      GL20C.nglUniform1fv(var0, var1, var2);
   }

   public static void glUniform1fv(@NativeType("GLint") int var0, @NativeType("GLfloat const *") FloatBuffer var1) {
      GL20C.glUniform1fv(var0, var1);
   }

   public static void nglUniform2fv(int var0, int var1, long var2) {
      GL20C.nglUniform2fv(var0, var1, var2);
   }

   public static void glUniform2fv(@NativeType("GLint") int var0, @NativeType("GLfloat const *") FloatBuffer var1) {
      GL20C.glUniform2fv(var0, var1);
   }

   public static void nglUniform3fv(int var0, int var1, long var2) {
      GL20C.nglUniform3fv(var0, var1, var2);
   }

   public static void glUniform3fv(@NativeType("GLint") int var0, @NativeType("GLfloat const *") FloatBuffer var1) {
      GL20C.glUniform3fv(var0, var1);
   }

   public static void nglUniform4fv(int var0, int var1, long var2) {
      GL20C.nglUniform4fv(var0, var1, var2);
   }

   public static void glUniform4fv(@NativeType("GLint") int var0, @NativeType("GLfloat const *") FloatBuffer var1) {
      GL20C.glUniform4fv(var0, var1);
   }

   public static void nglUniform1iv(int var0, int var1, long var2) {
      GL20C.nglUniform1iv(var0, var1, var2);
   }

   public static void glUniform1iv(@NativeType("GLint") int var0, @NativeType("GLint const *") IntBuffer var1) {
      GL20C.glUniform1iv(var0, var1);
   }

   public static void nglUniform2iv(int var0, int var1, long var2) {
      GL20C.nglUniform2iv(var0, var1, var2);
   }

   public static void glUniform2iv(@NativeType("GLint") int var0, @NativeType("GLint const *") IntBuffer var1) {
      GL20C.glUniform2iv(var0, var1);
   }

   public static void nglUniform3iv(int var0, int var1, long var2) {
      GL20C.nglUniform3iv(var0, var1, var2);
   }

   public static void glUniform3iv(@NativeType("GLint") int var0, @NativeType("GLint const *") IntBuffer var1) {
      GL20C.glUniform3iv(var0, var1);
   }

   public static void nglUniform4iv(int var0, int var1, long var2) {
      GL20C.nglUniform4iv(var0, var1, var2);
   }

   public static void glUniform4iv(@NativeType("GLint") int var0, @NativeType("GLint const *") IntBuffer var1) {
      GL20C.glUniform4iv(var0, var1);
   }

   public static void nglUniformMatrix2fv(int var0, int var1, boolean var2, long var3) {
      GL20C.nglUniformMatrix2fv(var0, var1, var2, var3);
   }

   public static void glUniformMatrix2fv(@NativeType("GLint") int var0, @NativeType("GLboolean") boolean var1, @NativeType("GLfloat const *") FloatBuffer var2) {
      GL20C.glUniformMatrix2fv(var0, var1, var2);
   }

   public static void nglUniformMatrix3fv(int var0, int var1, boolean var2, long var3) {
      GL20C.nglUniformMatrix3fv(var0, var1, var2, var3);
   }

   public static void glUniformMatrix3fv(@NativeType("GLint") int var0, @NativeType("GLboolean") boolean var1, @NativeType("GLfloat const *") FloatBuffer var2) {
      GL20C.glUniformMatrix3fv(var0, var1, var2);
   }

   public static void nglUniformMatrix4fv(int var0, int var1, boolean var2, long var3) {
      GL20C.nglUniformMatrix4fv(var0, var1, var2, var3);
   }

   public static void glUniformMatrix4fv(@NativeType("GLint") int var0, @NativeType("GLboolean") boolean var1, @NativeType("GLfloat const *") FloatBuffer var2) {
      GL20C.glUniformMatrix4fv(var0, var1, var2);
   }

   public static void nglGetShaderiv(int var0, int var1, long var2) {
      GL20C.nglGetShaderiv(var0, var1, var2);
   }

   public static void glGetShaderiv(@NativeType("GLuint") int var0, @NativeType("GLenum") int var1, @NativeType("GLint *") IntBuffer var2) {
      GL20C.glGetShaderiv(var0, var1, var2);
   }

   @NativeType("void")
   public static int glGetShaderi(@NativeType("GLuint") int var0, @NativeType("GLenum") int var1) {
      return GL20C.glGetShaderi(var0, var1);
   }

   public static void nglGetProgramiv(int var0, int var1, long var2) {
      GL20C.nglGetProgramiv(var0, var1, var2);
   }

   public static void glGetProgramiv(@NativeType("GLuint") int var0, @NativeType("GLenum") int var1, @NativeType("GLint *") IntBuffer var2) {
      GL20C.glGetProgramiv(var0, var1, var2);
   }

   @NativeType("void")
   public static int glGetProgrami(@NativeType("GLuint") int var0, @NativeType("GLenum") int var1) {
      return GL20C.glGetProgrami(var0, var1);
   }

   public static void nglGetShaderInfoLog(int var0, int var1, long var2, long var4) {
      GL20C.nglGetShaderInfoLog(var0, var1, var2, var4);
   }

   public static void glGetShaderInfoLog(
      @NativeType("GLuint") int var0, @Nullable @NativeType("GLsizei *") IntBuffer var1, @NativeType("GLchar *") ByteBuffer var2
   ) {
      GL20C.glGetShaderInfoLog(var0, var1, var2);
   }

   @NativeType("void")
   public static String glGetShaderInfoLog(@NativeType("GLuint") int var0, @NativeType("GLsizei") int var1) {
      return GL20C.glGetShaderInfoLog(var0, var1);
   }

   @NativeType("void")
   public static String glGetShaderInfoLog(@NativeType("GLuint") int var0) {
      return glGetShaderInfoLog(var0, glGetShaderi(var0, 35716));
   }

   public static void nglGetProgramInfoLog(int var0, int var1, long var2, long var4) {
      GL20C.nglGetProgramInfoLog(var0, var1, var2, var4);
   }

   public static void glGetProgramInfoLog(
      @NativeType("GLuint") int var0, @Nullable @NativeType("GLsizei *") IntBuffer var1, @NativeType("GLchar *") ByteBuffer var2
   ) {
      GL20C.glGetProgramInfoLog(var0, var1, var2);
   }

   @NativeType("void")
   public static String glGetProgramInfoLog(@NativeType("GLuint") int var0, @NativeType("GLsizei") int var1) {
      return GL20C.glGetProgramInfoLog(var0, var1);
   }

   @NativeType("void")
   public static String glGetProgramInfoLog(@NativeType("GLuint") int var0) {
      return glGetProgramInfoLog(var0, glGetProgrami(var0, 35716));
   }

   public static void nglGetAttachedShaders(int var0, int var1, long var2, long var4) {
      GL20C.nglGetAttachedShaders(var0, var1, var2, var4);
   }

   public static void glGetAttachedShaders(
      @NativeType("GLuint") int var0, @Nullable @NativeType("GLsizei *") IntBuffer var1, @NativeType("GLuint *") IntBuffer var2
   ) {
      GL20C.glGetAttachedShaders(var0, var1, var2);
   }

   public static int nglGetUniformLocation(int var0, long var1) {
      return GL20C.nglGetUniformLocation(var0, var1);
   }

   @NativeType("GLint")
   public static int glGetUniformLocation(@NativeType("GLuint") int var0, @NativeType("GLchar const *") ByteBuffer var1) {
      return GL20C.glGetUniformLocation(var0, var1);
   }

   @NativeType("GLint")
   public static int glGetUniformLocation(@NativeType("GLuint") int var0, @NativeType("GLchar const *") CharSequence var1) {
      return GL20C.glGetUniformLocation(var0, var1);
   }

   public static void nglGetActiveUniform(int var0, int var1, int var2, long var3, long var5, long var7, long var9) {
      GL20C.nglGetActiveUniform(var0, var1, var2, var3, var5, var7, var9);
   }

   public static void glGetActiveUniform(
      @NativeType("GLuint") int var0,
      @NativeType("GLuint") int var1,
      @Nullable @NativeType("GLsizei *") IntBuffer var2,
      @NativeType("GLint *") IntBuffer var3,
      @NativeType("GLenum *") IntBuffer var4,
      @NativeType("GLchar *") ByteBuffer var5
   ) {
      GL20C.glGetActiveUniform(var0, var1, var2, var3, var4, var5);
   }

   @NativeType("void")
   public static String glGetActiveUniform(
      @NativeType("GLuint") int var0,
      @NativeType("GLuint") int var1,
      @NativeType("GLsizei") int var2,
      @NativeType("GLint *") IntBuffer var3,
      @NativeType("GLenum *") IntBuffer var4
   ) {
      return GL20C.glGetActiveUniform(var0, var1, var2, var3, var4);
   }

   @NativeType("void")
   public static String glGetActiveUniform(
      @NativeType("GLuint") int var0, @NativeType("GLuint") int var1, @NativeType("GLint *") IntBuffer var2, @NativeType("GLenum *") IntBuffer var3
   ) {
      return glGetActiveUniform(var0, var1, glGetProgrami(var0, 35719), var2, var3);
   }

   public static void nglGetUniformfv(int var0, int var1, long var2) {
      GL20C.nglGetUniformfv(var0, var1, var2);
   }

   public static void glGetUniformfv(@NativeType("GLuint") int var0, @NativeType("GLint") int var1, @NativeType("GLfloat *") FloatBuffer var2) {
      GL20C.glGetUniformfv(var0, var1, var2);
   }

   @NativeType("void")
   public static float glGetUniformf(@NativeType("GLuint") int var0, @NativeType("GLint") int var1) {
      return GL20C.glGetUniformf(var0, var1);
   }

   public static void nglGetUniformiv(int var0, int var1, long var2) {
      GL20C.nglGetUniformiv(var0, var1, var2);
   }

   public static void glGetUniformiv(@NativeType("GLuint") int var0, @NativeType("GLint") int var1, @NativeType("GLint *") IntBuffer var2) {
      GL20C.glGetUniformiv(var0, var1, var2);
   }

   @NativeType("void")
   public static int glGetUniformi(@NativeType("GLuint") int var0, @NativeType("GLint") int var1) {
      return GL20C.glGetUniformi(var0, var1);
   }

   public static void nglGetShaderSource(int var0, int var1, long var2, long var4) {
      GL20C.nglGetShaderSource(var0, var1, var2, var4);
   }

   public static void glGetShaderSource(
      @NativeType("GLuint") int var0, @Nullable @NativeType("GLsizei *") IntBuffer var1, @NativeType("GLchar *") ByteBuffer var2
   ) {
      GL20C.glGetShaderSource(var0, var1, var2);
   }

   @NativeType("void")
   public static String glGetShaderSource(@NativeType("GLuint") int var0, @NativeType("GLsizei") int var1) {
      return GL20C.glGetShaderSource(var0, var1);
   }

   @NativeType("void")
   public static String glGetShaderSource(@NativeType("GLuint") int var0) {
      return glGetShaderSource(var0, glGetShaderi(var0, 35720));
   }

   public static void glVertexAttrib1f(@NativeType("GLuint") int var0, @NativeType("GLfloat") float var1) {
      GL20C.glVertexAttrib1f(var0, var1);
   }

   public static void glVertexAttrib1s(@NativeType("GLuint") int var0, @NativeType("GLshort") short var1) {
      GL20C.glVertexAttrib1s(var0, var1);
   }

   public static void glVertexAttrib1d(@NativeType("GLuint") int var0, @NativeType("GLdouble") double var1) {
      GL20C.glVertexAttrib1d(var0, var1);
   }

   public static void glVertexAttrib2f(@NativeType("GLuint") int var0, @NativeType("GLfloat") float var1, @NativeType("GLfloat") float var2) {
      GL20C.glVertexAttrib2f(var0, var1, var2);
   }

   public static void glVertexAttrib2s(@NativeType("GLuint") int var0, @NativeType("GLshort") short var1, @NativeType("GLshort") short var2) {
      GL20C.glVertexAttrib2s(var0, var1, var2);
   }

   public static void glVertexAttrib2d(@NativeType("GLuint") int var0, @NativeType("GLdouble") double var1, @NativeType("GLdouble") double var3) {
      GL20C.glVertexAttrib2d(var0, var1, var3);
   }

   public static void glVertexAttrib3f(
      @NativeType("GLuint") int var0, @NativeType("GLfloat") float var1, @NativeType("GLfloat") float var2, @NativeType("GLfloat") float var3
   ) {
      GL20C.glVertexAttrib3f(var0, var1, var2, var3);
   }

   public static void glVertexAttrib3s(
      @NativeType("GLuint") int var0, @NativeType("GLshort") short var1, @NativeType("GLshort") short var2, @NativeType("GLshort") short var3
   ) {
      GL20C.glVertexAttrib3s(var0, var1, var2, var3);
   }

   public static void glVertexAttrib3d(
      @NativeType("GLuint") int var0, @NativeType("GLdouble") double var1, @NativeType("GLdouble") double var3, @NativeType("GLdouble") double var5
   ) {
      GL20C.glVertexAttrib3d(var0, var1, var3, var5);
   }

   public static void glVertexAttrib4f(
      @NativeType("GLuint") int var0,
      @NativeType("GLfloat") float var1,
      @NativeType("GLfloat") float var2,
      @NativeType("GLfloat") float var3,
      @NativeType("GLfloat") float var4
   ) {
      GL20C.glVertexAttrib4f(var0, var1, var2, var3, var4);
   }

   public static void glVertexAttrib4s(
      @NativeType("GLuint") int var0,
      @NativeType("GLshort") short var1,
      @NativeType("GLshort") short var2,
      @NativeType("GLshort") short var3,
      @NativeType("GLshort") short var4
   ) {
      GL20C.glVertexAttrib4s(var0, var1, var2, var3, var4);
   }

   public static void glVertexAttrib4d(
      @NativeType("GLuint") int var0,
      @NativeType("GLdouble") double var1,
      @NativeType("GLdouble") double var3,
      @NativeType("GLdouble") double var5,
      @NativeType("GLdouble") double var7
   ) {
      GL20C.glVertexAttrib4d(var0, var1, var3, var5, var7);
   }

   public static void glVertexAttrib4Nub(
      @NativeType("GLuint") int var0,
      @NativeType("GLubyte") byte var1,
      @NativeType("GLubyte") byte var2,
      @NativeType("GLubyte") byte var3,
      @NativeType("GLubyte") byte var4
   ) {
      GL20C.glVertexAttrib4Nub(var0, var1, var2, var3, var4);
   }

   public static void nglVertexAttrib1fv(int var0, long var1) {
      GL20C.nglVertexAttrib1fv(var0, var1);
   }

   public static void glVertexAttrib1fv(@NativeType("GLuint") int var0, @NativeType("GLfloat const *") FloatBuffer var1) {
      GL20C.glVertexAttrib1fv(var0, var1);
   }

   public static void nglVertexAttrib1sv(int var0, long var1) {
      GL20C.nglVertexAttrib1sv(var0, var1);
   }

   public static void glVertexAttrib1sv(@NativeType("GLuint") int var0, @NativeType("GLshort const *") ShortBuffer var1) {
      GL20C.glVertexAttrib1sv(var0, var1);
   }

   public static void nglVertexAttrib1dv(int var0, long var1) {
      GL20C.nglVertexAttrib1dv(var0, var1);
   }

   public static void glVertexAttrib1dv(@NativeType("GLuint") int var0, @NativeType("GLdouble const *") DoubleBuffer var1) {
      GL20C.glVertexAttrib1dv(var0, var1);
   }

   public static void nglVertexAttrib2fv(int var0, long var1) {
      GL20C.nglVertexAttrib2fv(var0, var1);
   }

   public static void glVertexAttrib2fv(@NativeType("GLuint") int var0, @NativeType("GLfloat const *") FloatBuffer var1) {
      GL20C.glVertexAttrib2fv(var0, var1);
   }

   public static void nglVertexAttrib2sv(int var0, long var1) {
      GL20C.nglVertexAttrib2sv(var0, var1);
   }

   public static void glVertexAttrib2sv(@NativeType("GLuint") int var0, @NativeType("GLshort const *") ShortBuffer var1) {
      GL20C.glVertexAttrib2sv(var0, var1);
   }

   public static void nglVertexAttrib2dv(int var0, long var1) {
      GL20C.nglVertexAttrib2dv(var0, var1);
   }

   public static void glVertexAttrib2dv(@NativeType("GLuint") int var0, @NativeType("GLdouble const *") DoubleBuffer var1) {
      GL20C.glVertexAttrib2dv(var0, var1);
   }

   public static void nglVertexAttrib3fv(int var0, long var1) {
      GL20C.nglVertexAttrib3fv(var0, var1);
   }

   public static void glVertexAttrib3fv(@NativeType("GLuint") int var0, @NativeType("GLfloat const *") FloatBuffer var1) {
      GL20C.glVertexAttrib3fv(var0, var1);
   }

   public static void nglVertexAttrib3sv(int var0, long var1) {
      GL20C.nglVertexAttrib3sv(var0, var1);
   }

   public static void glVertexAttrib3sv(@NativeType("GLuint") int var0, @NativeType("GLshort const *") ShortBuffer var1) {
      GL20C.glVertexAttrib3sv(var0, var1);
   }

   public static void nglVertexAttrib3dv(int var0, long var1) {
      GL20C.nglVertexAttrib3dv(var0, var1);
   }

   public static void glVertexAttrib3dv(@NativeType("GLuint") int var0, @NativeType("GLdouble const *") DoubleBuffer var1) {
      GL20C.glVertexAttrib3dv(var0, var1);
   }

   public static void nglVertexAttrib4fv(int var0, long var1) {
      GL20C.nglVertexAttrib4fv(var0, var1);
   }

   public static void glVertexAttrib4fv(@NativeType("GLuint") int var0, @NativeType("GLfloat const *") FloatBuffer var1) {
      GL20C.glVertexAttrib4fv(var0, var1);
   }

   public static void nglVertexAttrib4sv(int var0, long var1) {
      GL20C.nglVertexAttrib4sv(var0, var1);
   }

   public static void glVertexAttrib4sv(@NativeType("GLuint") int var0, @NativeType("GLshort const *") ShortBuffer var1) {
      GL20C.glVertexAttrib4sv(var0, var1);
   }

   public static void nglVertexAttrib4dv(int var0, long var1) {
      GL20C.nglVertexAttrib4dv(var0, var1);
   }

   public static void glVertexAttrib4dv(@NativeType("GLuint") int var0, @NativeType("GLdouble const *") DoubleBuffer var1) {
      GL20C.glVertexAttrib4dv(var0, var1);
   }

   public static void nglVertexAttrib4iv(int var0, long var1) {
      GL20C.nglVertexAttrib4iv(var0, var1);
   }

   public static void glVertexAttrib4iv(@NativeType("GLuint") int var0, @NativeType("GLint const *") IntBuffer var1) {
      GL20C.glVertexAttrib4iv(var0, var1);
   }

   public static void nglVertexAttrib4bv(int var0, long var1) {
      GL20C.nglVertexAttrib4bv(var0, var1);
   }

   public static void glVertexAttrib4bv(@NativeType("GLuint") int var0, @NativeType("GLbyte const *") ByteBuffer var1) {
      GL20C.glVertexAttrib4bv(var0, var1);
   }

   public static void nglVertexAttrib4ubv(int var0, long var1) {
      GL20C.nglVertexAttrib4ubv(var0, var1);
   }

   public static void glVertexAttrib4ubv(@NativeType("GLuint") int var0, @NativeType("GLubyte const *") ByteBuffer var1) {
      GL20C.glVertexAttrib4ubv(var0, var1);
   }

   public static void nglVertexAttrib4usv(int var0, long var1) {
      GL20C.nglVertexAttrib4usv(var0, var1);
   }

   public static void glVertexAttrib4usv(@NativeType("GLuint") int var0, @NativeType("GLushort const *") ShortBuffer var1) {
      GL20C.glVertexAttrib4usv(var0, var1);
   }

   public static void nglVertexAttrib4uiv(int var0, long var1) {
      GL20C.nglVertexAttrib4uiv(var0, var1);
   }

   public static void glVertexAttrib4uiv(@NativeType("GLuint") int var0, @NativeType("GLuint const *") IntBuffer var1) {
      GL20C.glVertexAttrib4uiv(var0, var1);
   }

   public static void nglVertexAttrib4Nbv(int var0, long var1) {
      GL20C.nglVertexAttrib4Nbv(var0, var1);
   }

   public static void glVertexAttrib4Nbv(@NativeType("GLuint") int var0, @NativeType("GLbyte const *") ByteBuffer var1) {
      GL20C.glVertexAttrib4Nbv(var0, var1);
   }

   public static void nglVertexAttrib4Nsv(int var0, long var1) {
      GL20C.nglVertexAttrib4Nsv(var0, var1);
   }

   public static void glVertexAttrib4Nsv(@NativeType("GLuint") int var0, @NativeType("GLshort const *") ShortBuffer var1) {
      GL20C.glVertexAttrib4Nsv(var0, var1);
   }

   public static void nglVertexAttrib4Niv(int var0, long var1) {
      GL20C.nglVertexAttrib4Niv(var0, var1);
   }

   public static void glVertexAttrib4Niv(@NativeType("GLuint") int var0, @NativeType("GLint const *") IntBuffer var1) {
      GL20C.glVertexAttrib4Niv(var0, var1);
   }

   public static void nglVertexAttrib4Nubv(int var0, long var1) {
      GL20C.nglVertexAttrib4Nubv(var0, var1);
   }

   public static void glVertexAttrib4Nubv(@NativeType("GLuint") int var0, @NativeType("GLubyte const *") ByteBuffer var1) {
      GL20C.glVertexAttrib4Nubv(var0, var1);
   }

   public static void nglVertexAttrib4Nusv(int var0, long var1) {
      GL20C.nglVertexAttrib4Nusv(var0, var1);
   }

   public static void glVertexAttrib4Nusv(@NativeType("GLuint") int var0, @NativeType("GLushort const *") ShortBuffer var1) {
      GL20C.glVertexAttrib4Nusv(var0, var1);
   }

   public static void nglVertexAttrib4Nuiv(int var0, long var1) {
      GL20C.nglVertexAttrib4Nuiv(var0, var1);
   }

   public static void glVertexAttrib4Nuiv(@NativeType("GLuint") int var0, @NativeType("GLuint const *") IntBuffer var1) {
      GL20C.glVertexAttrib4Nuiv(var0, var1);
   }

   public static void nglVertexAttribPointer(int var0, int var1, int var2, boolean var3, int var4, long var5) {
      GL20C.nglVertexAttribPointer(var0, var1, var2, var3, var4, var5);
   }

   public static void glVertexAttribPointer(
      @NativeType("GLuint") int var0,
      @NativeType("GLint") int var1,
      @NativeType("GLenum") int var2,
      @NativeType("GLboolean") boolean var3,
      @NativeType("GLsizei") int var4,
      @NativeType("void const *") ByteBuffer var5
   ) {
      GL20C.glVertexAttribPointer(var0, var1, var2, var3, var4, var5);
   }

   public static void glVertexAttribPointer(
      @NativeType("GLuint") int var0,
      @NativeType("GLint") int var1,
      @NativeType("GLenum") int var2,
      @NativeType("GLboolean") boolean var3,
      @NativeType("GLsizei") int var4,
      @NativeType("void const *") long var5
   ) {
      GL20C.glVertexAttribPointer(var0, var1, var2, var3, var4, var5);
   }

   public static void glVertexAttribPointer(
      @NativeType("GLuint") int var0,
      @NativeType("GLint") int var1,
      @NativeType("GLenum") int var2,
      @NativeType("GLboolean") boolean var3,
      @NativeType("GLsizei") int var4,
      @NativeType("void const *") ShortBuffer var5
   ) {
      GL20C.glVertexAttribPointer(var0, var1, var2, var3, var4, var5);
   }

   public static void glVertexAttribPointer(
      @NativeType("GLuint") int var0,
      @NativeType("GLint") int var1,
      @NativeType("GLenum") int var2,
      @NativeType("GLboolean") boolean var3,
      @NativeType("GLsizei") int var4,
      @NativeType("void const *") IntBuffer var5
   ) {
      GL20C.glVertexAttribPointer(var0, var1, var2, var3, var4, var5);
   }

   public static void glVertexAttribPointer(
      @NativeType("GLuint") int var0,
      @NativeType("GLint") int var1,
      @NativeType("GLenum") int var2,
      @NativeType("GLboolean") boolean var3,
      @NativeType("GLsizei") int var4,
      @NativeType("void const *") FloatBuffer var5
   ) {
      GL20C.glVertexAttribPointer(var0, var1, var2, var3, var4, var5);
   }

   public static void glEnableVertexAttribArray(@NativeType("GLuint") int var0) {
      GL20C.glEnableVertexAttribArray(var0);
   }

   public static void glDisableVertexAttribArray(@NativeType("GLuint") int var0) {
      GL20C.glDisableVertexAttribArray(var0);
   }

   public static void nglBindAttribLocation(int var0, int var1, long var2) {
      GL20C.nglBindAttribLocation(var0, var1, var2);
   }

   public static void glBindAttribLocation(@NativeType("GLuint") int var0, @NativeType("GLuint") int var1, @NativeType("GLchar const *") ByteBuffer var2) {
      GL20C.glBindAttribLocation(var0, var1, var2);
   }

   public static void glBindAttribLocation(@NativeType("GLuint") int var0, @NativeType("GLuint") int var1, @NativeType("GLchar const *") CharSequence var2) {
      GL20C.glBindAttribLocation(var0, var1, var2);
   }

   public static void nglGetActiveAttrib(int var0, int var1, int var2, long var3, long var5, long var7, long var9) {
      GL20C.nglGetActiveAttrib(var0, var1, var2, var3, var5, var7, var9);
   }

   public static void glGetActiveAttrib(
      @NativeType("GLuint") int var0,
      @NativeType("GLuint") int var1,
      @Nullable @NativeType("GLsizei *") IntBuffer var2,
      @NativeType("GLint *") IntBuffer var3,
      @NativeType("GLenum *") IntBuffer var4,
      @NativeType("GLchar *") ByteBuffer var5
   ) {
      GL20C.glGetActiveAttrib(var0, var1, var2, var3, var4, var5);
   }

   @NativeType("void")
   public static String glGetActiveAttrib(
      @NativeType("GLuint") int var0,
      @NativeType("GLuint") int var1,
      @NativeType("GLsizei") int var2,
      @NativeType("GLint *") IntBuffer var3,
      @NativeType("GLenum *") IntBuffer var4
   ) {
      return GL20C.glGetActiveAttrib(var0, var1, var2, var3, var4);
   }

   @NativeType("void")
   public static String glGetActiveAttrib(
      @NativeType("GLuint") int var0, @NativeType("GLuint") int var1, @NativeType("GLint *") IntBuffer var2, @NativeType("GLenum *") IntBuffer var3
   ) {
      return glGetActiveAttrib(var0, var1, glGetProgrami(var0, 35722), var2, var3);
   }

   public static int nglGetAttribLocation(int var0, long var1) {
      return GL20C.nglGetAttribLocation(var0, var1);
   }

   @NativeType("GLint")
   public static int glGetAttribLocation(@NativeType("GLuint") int var0, @NativeType("GLchar const *") ByteBuffer var1) {
      return GL20C.glGetAttribLocation(var0, var1);
   }

   @NativeType("GLint")
   public static int glGetAttribLocation(@NativeType("GLuint") int var0, @NativeType("GLchar const *") CharSequence var1) {
      return GL20C.glGetAttribLocation(var0, var1);
   }

   public static void nglGetVertexAttribiv(int var0, int var1, long var2) {
      GL20C.nglGetVertexAttribiv(var0, var1, var2);
   }

   public static void glGetVertexAttribiv(@NativeType("GLuint") int var0, @NativeType("GLenum") int var1, @NativeType("GLint *") IntBuffer var2) {
      GL20C.glGetVertexAttribiv(var0, var1, var2);
   }

   @NativeType("void")
   public static int glGetVertexAttribi(@NativeType("GLuint") int var0, @NativeType("GLenum") int var1) {
      return GL20C.glGetVertexAttribi(var0, var1);
   }

   public static void nglGetVertexAttribfv(int var0, int var1, long var2) {
      GL20C.nglGetVertexAttribfv(var0, var1, var2);
   }

   public static void glGetVertexAttribfv(@NativeType("GLuint") int var0, @NativeType("GLenum") int var1, @NativeType("GLfloat *") FloatBuffer var2) {
      GL20C.glGetVertexAttribfv(var0, var1, var2);
   }

   public static void nglGetVertexAttribdv(int var0, int var1, long var2) {
      GL20C.nglGetVertexAttribdv(var0, var1, var2);
   }

   public static void glGetVertexAttribdv(@NativeType("GLuint") int var0, @NativeType("GLenum") int var1, @NativeType("GLdouble *") DoubleBuffer var2) {
      GL20C.glGetVertexAttribdv(var0, var1, var2);
   }

   public static void nglGetVertexAttribPointerv(int var0, int var1, long var2) {
      GL20C.nglGetVertexAttribPointerv(var0, var1, var2);
   }

   public static void glGetVertexAttribPointerv(@NativeType("GLuint") int var0, @NativeType("GLenum") int var1, @NativeType("void **") PointerBuffer var2) {
      GL20C.glGetVertexAttribPointerv(var0, var1, var2);
   }

   @NativeType("void")
   public static long glGetVertexAttribPointer(@NativeType("GLuint") int var0, @NativeType("GLenum") int var1) {
      return GL20C.glGetVertexAttribPointer(var0, var1);
   }

   public static void nglDrawBuffers(int var0, long var1) {
      GL20C.nglDrawBuffers(var0, var1);
   }

   public static void glDrawBuffers(@NativeType("GLenum const *") IntBuffer var0) {
      GL20C.glDrawBuffers(var0);
   }

   public static void glDrawBuffers(@NativeType("GLenum const *") int var0) {
      GL20C.glDrawBuffers(var0);
   }

   public static void glBlendEquationSeparate(@NativeType("GLenum") int var0, @NativeType("GLenum") int var1) {
      GL20C.glBlendEquationSeparate(var0, var1);
   }

   public static void glStencilOpSeparate(
      @NativeType("GLenum") int var0, @NativeType("GLenum") int var1, @NativeType("GLenum") int var2, @NativeType("GLenum") int var3
   ) {
      GL20C.glStencilOpSeparate(var0, var1, var2, var3);
   }

   public static void glStencilFuncSeparate(
      @NativeType("GLenum") int var0, @NativeType("GLenum") int var1, @NativeType("GLint") int var2, @NativeType("GLuint") int var3
   ) {
      GL20C.glStencilFuncSeparate(var0, var1, var2, var3);
   }

   public static void glStencilMaskSeparate(@NativeType("GLenum") int var0, @NativeType("GLuint") int var1) {
      GL20C.glStencilMaskSeparate(var0, var1);
   }

   public static void glShaderSource(
      @NativeType("GLuint") int var0, @NativeType("GLchar const **") PointerBuffer var1, @Nullable @NativeType("GLint const *") int[] var2
   ) {
      GL20C.glShaderSource(var0, var1, var2);
   }

   public static void glUniform1fv(@NativeType("GLint") int var0, @NativeType("GLfloat const *") float[] var1) {
      GL20C.glUniform1fv(var0, var1);
   }

   public static void glUniform2fv(@NativeType("GLint") int var0, @NativeType("GLfloat const *") float[] var1) {
      GL20C.glUniform2fv(var0, var1);
   }

   public static void glUniform3fv(@NativeType("GLint") int var0, @NativeType("GLfloat const *") float[] var1) {
      GL20C.glUniform3fv(var0, var1);
   }

   public static void glUniform4fv(@NativeType("GLint") int var0, @NativeType("GLfloat const *") float[] var1) {
      GL20C.glUniform4fv(var0, var1);
   }

   public static void glUniform1iv(@NativeType("GLint") int var0, @NativeType("GLint const *") int[] var1) {
      GL20C.glUniform1iv(var0, var1);
   }

   public static void glUniform2iv(@NativeType("GLint") int var0, @NativeType("GLint const *") int[] var1) {
      GL20C.glUniform2iv(var0, var1);
   }

   public static void glUniform3iv(@NativeType("GLint") int var0, @NativeType("GLint const *") int[] var1) {
      GL20C.glUniform3iv(var0, var1);
   }

   public static void glUniform4iv(@NativeType("GLint") int var0, @NativeType("GLint const *") int[] var1) {
      GL20C.glUniform4iv(var0, var1);
   }

   public static void glUniformMatrix2fv(@NativeType("GLint") int var0, @NativeType("GLboolean") boolean var1, @NativeType("GLfloat const *") float[] var2) {
      GL20C.glUniformMatrix2fv(var0, var1, var2);
   }

   public static void glUniformMatrix3fv(@NativeType("GLint") int var0, @NativeType("GLboolean") boolean var1, @NativeType("GLfloat const *") float[] var2) {
      GL20C.glUniformMatrix3fv(var0, var1, var2);
   }

   public static void glUniformMatrix4fv(@NativeType("GLint") int var0, @NativeType("GLboolean") boolean var1, @NativeType("GLfloat const *") float[] var2) {
      GL20C.glUniformMatrix4fv(var0, var1, var2);
   }

   public static void glGetShaderiv(@NativeType("GLuint") int var0, @NativeType("GLenum") int var1, @NativeType("GLint *") int[] var2) {
      GL20C.glGetShaderiv(var0, var1, var2);
   }

   public static void glGetProgramiv(@NativeType("GLuint") int var0, @NativeType("GLenum") int var1, @NativeType("GLint *") int[] var2) {
      GL20C.glGetProgramiv(var0, var1, var2);
   }

   public static void glGetShaderInfoLog(@NativeType("GLuint") int var0, @Nullable @NativeType("GLsizei *") int[] var1, @NativeType("GLchar *") ByteBuffer var2) {
      GL20C.glGetShaderInfoLog(var0, var1, var2);
   }

   public static void glGetProgramInfoLog(
      @NativeType("GLuint") int var0, @Nullable @NativeType("GLsizei *") int[] var1, @NativeType("GLchar *") ByteBuffer var2
   ) {
      GL20C.glGetProgramInfoLog(var0, var1, var2);
   }

   public static void glGetAttachedShaders(@NativeType("GLuint") int var0, @Nullable @NativeType("GLsizei *") int[] var1, @NativeType("GLuint *") int[] var2) {
      GL20C.glGetAttachedShaders(var0, var1, var2);
   }

   public static void glGetActiveUniform(
      @NativeType("GLuint") int var0,
      @NativeType("GLuint") int var1,
      @Nullable @NativeType("GLsizei *") int[] var2,
      @NativeType("GLint *") int[] var3,
      @NativeType("GLenum *") int[] var4,
      @NativeType("GLchar *") ByteBuffer var5
   ) {
      GL20C.glGetActiveUniform(var0, var1, var2, var3, var4, var5);
   }

   public static void glGetUniformfv(@NativeType("GLuint") int var0, @NativeType("GLint") int var1, @NativeType("GLfloat *") float[] var2) {
      GL20C.glGetUniformfv(var0, var1, var2);
   }

   public static void glGetUniformiv(@NativeType("GLuint") int var0, @NativeType("GLint") int var1, @NativeType("GLint *") int[] var2) {
      GL20C.glGetUniformiv(var0, var1, var2);
   }

   public static void glGetShaderSource(@NativeType("GLuint") int var0, @Nullable @NativeType("GLsizei *") int[] var1, @NativeType("GLchar *") ByteBuffer var2) {
      GL20C.glGetShaderSource(var0, var1, var2);
   }

   public static void glVertexAttrib1fv(@NativeType("GLuint") int var0, @NativeType("GLfloat const *") float[] var1) {
      GL20C.glVertexAttrib1fv(var0, var1);
   }

   public static void glVertexAttrib1sv(@NativeType("GLuint") int var0, @NativeType("GLshort const *") short[] var1) {
      GL20C.glVertexAttrib1sv(var0, var1);
   }

   public static void glVertexAttrib1dv(@NativeType("GLuint") int var0, @NativeType("GLdouble const *") double[] var1) {
      GL20C.glVertexAttrib1dv(var0, var1);
   }

   public static void glVertexAttrib2fv(@NativeType("GLuint") int var0, @NativeType("GLfloat const *") float[] var1) {
      GL20C.glVertexAttrib2fv(var0, var1);
   }

   public static void glVertexAttrib2sv(@NativeType("GLuint") int var0, @NativeType("GLshort const *") short[] var1) {
      GL20C.glVertexAttrib2sv(var0, var1);
   }

   public static void glVertexAttrib2dv(@NativeType("GLuint") int var0, @NativeType("GLdouble const *") double[] var1) {
      GL20C.glVertexAttrib2dv(var0, var1);
   }

   public static void glVertexAttrib3fv(@NativeType("GLuint") int var0, @NativeType("GLfloat const *") float[] var1) {
      GL20C.glVertexAttrib3fv(var0, var1);
   }

   public static void glVertexAttrib3sv(@NativeType("GLuint") int var0, @NativeType("GLshort const *") short[] var1) {
      GL20C.glVertexAttrib3sv(var0, var1);
   }

   public static void glVertexAttrib3dv(@NativeType("GLuint") int var0, @NativeType("GLdouble const *") double[] var1) {
      GL20C.glVertexAttrib3dv(var0, var1);
   }

   public static void glVertexAttrib4fv(@NativeType("GLuint") int var0, @NativeType("GLfloat const *") float[] var1) {
      GL20C.glVertexAttrib4fv(var0, var1);
   }

   public static void glVertexAttrib4sv(@NativeType("GLuint") int var0, @NativeType("GLshort const *") short[] var1) {
      GL20C.glVertexAttrib4sv(var0, var1);
   }

   public static void glVertexAttrib4dv(@NativeType("GLuint") int var0, @NativeType("GLdouble const *") double[] var1) {
      GL20C.glVertexAttrib4dv(var0, var1);
   }

   public static void glVertexAttrib4iv(@NativeType("GLuint") int var0, @NativeType("GLint const *") int[] var1) {
      GL20C.glVertexAttrib4iv(var0, var1);
   }

   public static void glVertexAttrib4usv(@NativeType("GLuint") int var0, @NativeType("GLushort const *") short[] var1) {
      GL20C.glVertexAttrib4usv(var0, var1);
   }

   public static void glVertexAttrib4uiv(@NativeType("GLuint") int var0, @NativeType("GLuint const *") int[] var1) {
      GL20C.glVertexAttrib4uiv(var0, var1);
   }

   public static void glVertexAttrib4Nsv(@NativeType("GLuint") int var0, @NativeType("GLshort const *") short[] var1) {
      GL20C.glVertexAttrib4Nsv(var0, var1);
   }

   public static void glVertexAttrib4Niv(@NativeType("GLuint") int var0, @NativeType("GLint const *") int[] var1) {
      GL20C.glVertexAttrib4Niv(var0, var1);
   }

   public static void glVertexAttrib4Nusv(@NativeType("GLuint") int var0, @NativeType("GLushort const *") short[] var1) {
      GL20C.glVertexAttrib4Nusv(var0, var1);
   }

   public static void glVertexAttrib4Nuiv(@NativeType("GLuint") int var0, @NativeType("GLuint const *") int[] var1) {
      GL20C.glVertexAttrib4Nuiv(var0, var1);
   }

   public static void glGetActiveAttrib(
      @NativeType("GLuint") int var0,
      @NativeType("GLuint") int var1,
      @Nullable @NativeType("GLsizei *") int[] var2,
      @NativeType("GLint *") int[] var3,
      @NativeType("GLenum *") int[] var4,
      @NativeType("GLchar *") ByteBuffer var5
   ) {
      GL20C.glGetActiveAttrib(var0, var1, var2, var3, var4, var5);
   }

   public static void glGetVertexAttribiv(@NativeType("GLuint") int var0, @NativeType("GLenum") int var1, @NativeType("GLint *") int[] var2) {
      GL20C.glGetVertexAttribiv(var0, var1, var2);
   }

   public static void glGetVertexAttribfv(@NativeType("GLuint") int var0, @NativeType("GLenum") int var1, @NativeType("GLfloat *") float[] var2) {
      GL20C.glGetVertexAttribfv(var0, var1, var2);
   }

   public static void glGetVertexAttribdv(@NativeType("GLuint") int var0, @NativeType("GLenum") int var1, @NativeType("GLdouble *") double[] var2) {
      GL20C.glGetVertexAttribdv(var0, var1, var2);
   }

   public static void glDrawBuffers(@NativeType("GLenum const *") int[] var0) {
      GL20C.glDrawBuffers(var0);
   }

   static {
      GL.initialize();
   }
}
