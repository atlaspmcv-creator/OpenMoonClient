package net.minecraft.client.renderer;

import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.util.ArrayList;
import net.minecraft.client.Minecraft;
import net.minecraft.client.settings.GameSettings;
import org.lwjgl.opengl.ARBCopyBuffer;
import org.lwjgl.opengl.ARBFramebufferObject;
import org.lwjgl.opengl.ARBMultitexture;
import org.lwjgl.opengl.ARBShaderObjects;
import org.lwjgl.opengl.ARBVertexBufferObject;
import org.lwjgl.opengl.ARBVertexShader;
import org.lwjgl.opengl.EXTBlendFuncSeparate;
import org.lwjgl.opengl.EXTFramebufferObject;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL13;
import org.lwjgl.opengl.GL14;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL30;
import org.lwjgl.opengl.GL31;
import org.lwjgl.opengl.e;
import org.lwjgl.opengl.o;
import org.lwjgl.opengl.p;
import oshi.SystemInfo;
import oshi.hardware.Processor;

public class OpenGlHelper {
   public static final int alj = 7;
   public static final int alk = 4;
   public static boolean all;
   public static boolean alm;
   public static int aln;
   public static int alo;
   public static int alp;
   public static int alq;
   public static int alr;
   public static int als;
   public static int alt;
   public static int alu;
   public static int alv;
   public static boolean alw;
   public static int alx;
   public static int aly;
   public static int alz;
   public static int alA;
   public static int alB;
   public static int alC;
   public static int alD;
   public static int alE;
   public static int alF;
   public static int alG;
   public static int alH;
   public static int alI;
   public static int alJ;
   public static int alK;
   public static int alL;
   public static int alM;
   public static int alN;
   public static int alO;
   public static int alP;
   public static int alQ;
   public static int alR;
   public static int alS;
   public static int alT;
   public static int alU;
   public static int alV;
   public static int alW;
   public static boolean alX;
   public static boolean alY;
   public static boolean alZ;
   public static boolean ama;
   public static boolean amb;
   public static int amc;
   public static int amd;
   public static float lastBrightnessX = 0.0F;
   public static float lastBrightnessY = 0.0F;
   public static boolean amg;
   public static boolean amh;
   public static int ami;
   public static int amj;
   private static int amk;
   private static boolean aml;
   private static boolean amm;
   private static boolean amn;
   private static boolean amo;
   private static boolean amp;
   private static String logText = "";
   private static String cpu;
   private static boolean ams;

   public static void initializeTextures() {
      cak.avx();
      e var0 = p.aTf();
      amn = var0.GL_ARB_multitexture && !var0.OpenGL13;
      amo = var0.GL_ARB_texture_env_combine && !var0.OpenGL13;
      amg = var0.OpenGL31;
      ami = 36662;
      amj = 36663;
      boolean var1 = amg || var0.GL_ARB_copy_buffer;
      boolean var2 = var0.OpenGL14;
      amh = var1 && var2;
      if (!amh) {
         ArrayList var3 = new ArrayList();
         if (!var1) {
            var3.add("OpenGL 1.3, ARB_copy_buffer");
         }

         if (!var2) {
            var3.add("OpenGL 1.4");
         }

         String var4 = "VboRegions not supported, missing: " + cak.E(var3);
         cak.fM(var4);
         logText = logText + var4 + "\n";
      }

      if (amn) {
         logText = logText + "Using ARB_multitexture.\n";
      } else {
         logText = logText + "Using GL 1.3 multitexturing.\n";
      }

      alB = 33984;
      alC = 33985;
      alD = 33986;
      if (amo) {
         logText = logText + "Using ARB_texture_env_combine.\n";
      } else {
         logText = logText + "Using GL 1.3 texture combiners.\n";
      }

      alE = 34160;
      alF = 34165;
      alG = 34167;
      alH = 34166;
      alI = 34168;
      alJ = 34161;
      alK = 34176;
      alL = 34177;
      alM = 34178;
      alN = 34192;
      alO = 34193;
      alP = 34194;
      alQ = 34162;
      alR = 34184;
      alS = 34185;
      alT = 34186;
      alU = 34200;
      alV = 34201;
      alW = 34202;
      alX = var0.GL_EXT_blend_func_separate && !var0.OpenGL14;
      amp = var0.OpenGL14 || var0.GL_EXT_blend_func_separate;
      alw = amp && (var0.GL_ARB_framebuffer_object || var0.GL_EXT_framebuffer_object || var0.OpenGL30);
      if (alw) {
         logText = logText + "Using framebuffer objects because ";
         if (var0.OpenGL30) {
            logText = logText + "OpenGL 3.0 is supported and separate blending is supported.\n";
            amk = 0;
            aln = 36160;
            alo = 36161;
            alp = 36064;
            alq = 36096;
            alr = 36053;
            als = 36054;
            alt = 36055;
            alu = 36059;
            alv = 36060;
         } else if (var0.GL_ARB_framebuffer_object) {
            logText = logText + "ARB_framebuffer_object is supported and separate blending is supported.\n";
            amk = 1;
            aln = 36160;
            alo = 36161;
            alp = 36064;
            alq = 36096;
            alr = 36053;
            alt = 36055;
            als = 36054;
            alu = 36059;
            alv = 36060;
         } else if (var0.GL_EXT_framebuffer_object) {
            logText = logText + "EXT_framebuffer_object is supported.\n";
            amk = 2;
            aln = 36160;
            alo = 36161;
            alp = 36064;
            alq = 36096;
            alr = 36053;
            alt = 36055;
            als = 36054;
            alu = 36059;
            alv = 36060;
         }
      } else {
         logText = logText + "Not using framebuffer objects because ";
         logText = logText + "OpenGL 1.4 is " + (var0.OpenGL14 ? "" : "not ") + "supported, ";
         logText = logText + "EXT_blend_func_separate is " + (var0.GL_EXT_blend_func_separate ? "" : "not ") + "supported, ";
         logText = logText + "OpenGL 3.0 is " + (var0.OpenGL30 ? "" : "not ") + "supported, ";
         logText = logText + "ARB_framebuffer_object is " + (var0.GL_ARB_framebuffer_object ? "" : "not ") + "supported, and ";
         logText = logText + "EXT_framebuffer_object is " + (var0.GL_EXT_framebuffer_object ? "" : "not ") + "supported.\n";
      }

      alY = var0.OpenGL21;
      aml = alY || var0.GL_ARB_vertex_shader && var0.GL_ARB_fragment_shader && var0.GL_ARB_shader_objects;
      logText = logText + "Shaders are " + (aml ? "" : "not ") + "available because ";
      if (aml) {
         if (var0.OpenGL21) {
            logText = logText + "OpenGL 2.1 is supported.\n";
            amm = false;
         } else {
            logText = logText + "ARB_shader_objects, ARB_vertex_shader, and ARB_fragment_shader are supported.\n";
            amm = true;
         }

         alx = 35714;
         aly = 35713;
         alz = 35633;
         alA = 35632;
      } else {
         logText = logText + "OpenGL 2.1 is " + (var0.OpenGL21 ? "" : "not ") + "supported, ";
         logText = logText + "ARB_shader_objects is " + (var0.GL_ARB_shader_objects ? "" : "not ") + "supported, ";
         logText = logText + "ARB_vertex_shader is " + (var0.GL_ARB_vertex_shader ? "" : "not ") + "supported, and ";
         logText = logText + "ARB_fragment_shader is " + (var0.GL_ARB_fragment_shader ? "" : "not ") + "supported.\n";
      }

      alZ = alw && aml;
      String var6 = GL11.glGetString(7936).toLowerCase();
      all = var6.contains("nvidia");
      ams = !var0.OpenGL15 && var0.GL_ARB_vertex_buffer_object;
      ama = var0.OpenGL15 || ams;
      logText = logText + "VBOs are " + (ama ? "" : "not ") + "available because ";
      if (ama) {
         if (ams) {
            logText = logText + "ARB_vertex_buffer_object is supported.\n";
         } else {
            logText = logText + "OpenGL 1.5 is supported.\n";
         }

         amd = 35044;
         amc = 34962;
      }

      alm = var6.contains("net/minecraft/client/particle/EntityReddustFX");
      if (alm) {
         if (ama) {
            amb = true;
         } else {
            GameSettings.Options.RENDER_DISTANCE.setValueMax(16.0F);
         }
      }

      try {
         Processor[] var7 = new SystemInfo().getHardware().getProcessors();
         cpu = String.format("%dx %s", var7.length, var7[0]).replaceAll("\\s+", " ");
      } catch (Throwable var5) {
      }
   }

   public static boolean areShadersSupported() {
      return alZ;
   }

   public static String getLogText() {
      return logText;
   }

   public static int glGetProgrami(int var0, int var1) {
      return amm ? ARBShaderObjects.cF(var0, var1) : GL20.glGetProgrami(var0, var1);
   }

   public static void glAttachShader(int var0, int var1) {
      if (amm) {
         ARBShaderObjects.glAttachObjectARB(var0, var1);
      } else {
         GL20.glAttachShader(var0, var1);
      }
   }

   public static void glDeleteShader(int var0) {
      if (amm) {
         ARBShaderObjects.glDeleteObjectARB(var0);
      } else {
         GL20.glDeleteShader(var0);
      }
   }

   public static int glCreateShader(int var0) {
      return amm ? ARBShaderObjects.glCreateShaderObjectARB(var0) : GL20.glCreateShader(var0);
   }

   public static void glShaderSource(int var0, ByteBuffer var1) {
      if (amm) {
         ARBShaderObjects.a(var0, var1);
      } else {
         GL20.glShaderSource(var0, var1);
      }
   }

   public static void glCompileShader(int var0) {
      if (amm) {
         ARBShaderObjects.glCompileShaderARB(var0);
      } else {
         GL20.glCompileShader(var0);
      }
   }

   public static int glGetShaderi(int var0, int var1) {
      return amm ? ARBShaderObjects.cF(var0, var1) : GL20.glGetShaderi(var0, var1);
   }

   public static String glGetShaderInfoLog(int var0, int var1) {
      return amm ? ARBShaderObjects.cG(var0, var1) : GL20.glGetShaderInfoLog(var0, var1);
   }

   public static String glGetProgramInfoLog(int var0, int var1) {
      return amm ? ARBShaderObjects.cG(var0, var1) : GL20.glGetProgramInfoLog(var0, var1);
   }

   public static void glUseProgram(int var0) {
      if (amm) {
         ARBShaderObjects.glUseProgramObjectARB(var0);
      } else {
         GL20.glUseProgram(var0);
      }
   }

   public static int glCreateProgram() {
      return amm ? ARBShaderObjects.glCreateProgramObjectARB() : GL20.glCreateProgram();
   }

   public static void glDeleteProgram(int var0) {
      if (amm) {
         ARBShaderObjects.glDeleteObjectARB(var0);
      } else {
         GL20.glDeleteProgram(var0);
      }
   }

   public static void glLinkProgram(int var0) {
      if (amm) {
         ARBShaderObjects.glLinkProgramARB(var0);
      } else {
         GL20.glLinkProgram(var0);
      }
   }

   public static int glGetUniformLocation(int var0, CharSequence var1) {
      return amm ? ARBShaderObjects.b(var0, var1) : GL20.glGetUniformLocation(var0, var1);
   }

   public static void glUniform1(int var0, IntBuffer var1) {
      if (amm) {
         ARBShaderObjects.a(var0, var1);
      } else {
         GL20.glUniform1(var0, var1);
      }
   }

   public static void glUniform1i(int var0, int var1) {
      if (amm) {
         ARBShaderObjects.glUniform1iARB(var0, var1);
      } else {
         GL20.glUniform1i(var0, var1);
      }
   }

   public static void glUniform1(int var0, FloatBuffer var1) {
      if (amm) {
         ARBShaderObjects.b(var0, var1);
      } else {
         GL20.glUniform1(var0, var1);
      }
   }

   public static void glUniform2(int var0, IntBuffer var1) {
      if (amm) {
         ARBShaderObjects.b(var0, var1);
      } else {
         GL20.glUniform2(var0, var1);
      }
   }

   public static void glUniform2(int var0, FloatBuffer var1) {
      if (amm) {
         ARBShaderObjects.c(var0, var1);
      } else {
         GL20.glUniform2(var0, var1);
      }
   }

   public static void glUniform3(int var0, IntBuffer var1) {
      if (amm) {
         ARBShaderObjects.c(var0, var1);
      } else {
         GL20.glUniform3(var0, var1);
      }
   }

   public static void glUniform3(int var0, FloatBuffer var1) {
      if (amm) {
         ARBShaderObjects.d(var0, var1);
      } else {
         GL20.glUniform3(var0, var1);
      }
   }

   public static void glUniform4(int var0, IntBuffer var1) {
      if (amm) {
         ARBShaderObjects.d(var0, var1);
      } else {
         GL20.glUniform4(var0, var1);
      }
   }

   public static void glUniform4(int var0, FloatBuffer var1) {
      if (amm) {
         ARBShaderObjects.e(var0, var1);
      } else {
         GL20.glUniform4(var0, var1);
      }
   }

   public static void glUniformMatrix2(int var0, boolean var1, FloatBuffer var2) {
      if (amm) {
         ARBShaderObjects.a(var0, var1, var2);
      } else {
         GL20.glUniformMatrix2(var0, var1, var2);
      }
   }

   public static void glUniformMatrix3(int var0, boolean var1, FloatBuffer var2) {
      if (amm) {
         ARBShaderObjects.b(var0, var1, var2);
      } else {
         GL20.glUniformMatrix3(var0, var1, var2);
      }
   }

   public static void glUniformMatrix4(int var0, boolean var1, FloatBuffer var2) {
      if (amm) {
         ARBShaderObjects.c(var0, var1, var2);
      } else {
         GL20.glUniformMatrix4(var0, var1, var2);
      }
   }

   public static int glGetAttribLocation(int var0, CharSequence var1) {
      return amm ? ARBVertexShader.glGetAttribLocationARB(var0, var1) : GL20.glGetAttribLocation(var0, var1);
   }

   public static int glGenBuffers() {
      return ams ? ARBVertexBufferObject.glGenBuffersARB() : o.glGenBuffers();
   }

   public static void glBindBuffer(int var0, int var1) {
      if (ams) {
         ARBVertexBufferObject.glBindBufferARB(var0, var1);
      } else {
         o.glBindBuffer(var0, var1);
      }
   }

   public static void glBufferData(int var0, ByteBuffer var1, int var2) {
      if (ams) {
         ARBVertexBufferObject.glBufferDataARB(var0, var1, var2);
      } else {
         o.glBufferData(var0, var1, var2);
      }
   }

   public static void glDeleteBuffers(int var0) {
      if (ams) {
         ARBVertexBufferObject.glDeleteBuffersARB(var0);
      } else {
         o.glDeleteBuffers(var0);
      }
   }

   public static boolean useVbo() {
      return !cak.TF() && (!cak.axO() || amh) && ama && Minecraft.getMinecraft().gameSettings.useVbo;
   }

   public static void glBindFramebuffer(int var0, int var1) {
      if (alw) {
         switch (amk) {
            case 0:
               GL30.glBindFramebuffer(var0, var1);
               break;
            case 1:
               ARBFramebufferObject.glBindFramebuffer(var0, var1);
               break;
            case 2:
               EXTFramebufferObject.glBindFramebufferEXT(var0, var1);
         }
      }
   }

   public static void glBindRenderbuffer(int var0, int var1) {
      if (alw) {
         switch (amk) {
            case 0:
               GL30.glBindRenderbuffer(var0, var1);
               break;
            case 1:
               ARBFramebufferObject.glBindRenderbuffer(var0, var1);
               break;
            case 2:
               EXTFramebufferObject.glBindRenderbufferEXT(var0, var1);
         }
      }
   }

   public static void glDeleteRenderbuffers(int var0) {
      if (alw) {
         switch (amk) {
            case 0:
               GL30.glDeleteRenderbuffers(var0);
               break;
            case 1:
               ARBFramebufferObject.glDeleteRenderbuffers(var0);
               break;
            case 2:
               EXTFramebufferObject.glDeleteRenderbuffersEXT(var0);
         }
      }
   }

   public static void glDeleteFramebuffers(int var0) {
      if (alw) {
         switch (amk) {
            case 0:
               GL30.glDeleteFramebuffers(var0);
               break;
            case 1:
               ARBFramebufferObject.glDeleteFramebuffers(var0);
               break;
            case 2:
               EXTFramebufferObject.glDeleteFramebuffersEXT(var0);
         }
      }
   }

   public static int glGenFramebuffers() {
      if (!alw) {
         return -1;
      }

      switch (amk) {
         case 0:
            return GL30.glGenFramebuffers();
         case 1:
            return ARBFramebufferObject.glGenFramebuffers();
         case 2:
            return EXTFramebufferObject.glGenFramebuffersEXT();
         default:
            return -1;
      }
   }

   public static int glGenRenderbuffers() {
      if (!alw) {
         return -1;
      }

      switch (amk) {
         case 0:
            return GL30.glGenRenderbuffers();
         case 1:
            return ARBFramebufferObject.glGenRenderbuffers();
         case 2:
            return EXTFramebufferObject.glGenRenderbuffersEXT();
         default:
            return -1;
      }
   }

   public static void glRenderbufferStorage(int var0, int var1, int var2, int var3) {
      if (alw) {
         switch (amk) {
            case 0:
               GL30.glRenderbufferStorage(var0, var1, var2, var3);
               break;
            case 1:
               ARBFramebufferObject.glRenderbufferStorage(var0, var1, var2, var3);
               break;
            case 2:
               EXTFramebufferObject.glRenderbufferStorageEXT(var0, var1, var2, var3);
         }
      }
   }

   public static void glFramebufferRenderbuffer(int var0, int var1, int var2, int var3) {
      if (alw) {
         switch (amk) {
            case 0:
               GL30.glFramebufferRenderbuffer(var0, var1, var2, var3);
               break;
            case 1:
               ARBFramebufferObject.glFramebufferRenderbuffer(var0, var1, var2, var3);
               break;
            case 2:
               EXTFramebufferObject.glFramebufferRenderbufferEXT(var0, var1, var2, var3);
         }
      }
   }

   public static int glCheckFramebufferStatus(int var0) {
      if (!alw) {
         return -1;
      }

      switch (amk) {
         case 0:
            return GL30.glCheckFramebufferStatus(var0);
         case 1:
            return ARBFramebufferObject.glCheckFramebufferStatus(var0);
         case 2:
            return EXTFramebufferObject.glCheckFramebufferStatusEXT(var0);
         default:
            return -1;
      }
   }

   public static void glFramebufferTexture2D(int var0, int var1, int var2, int var3, int var4) {
      if (alw) {
         switch (amk) {
            case 0:
               GL30.glFramebufferTexture2D(var0, var1, var2, var3, var4);
               break;
            case 1:
               ARBFramebufferObject.glFramebufferTexture2D(var0, var1, var2, var3, var4);
               break;
            case 2:
               EXTFramebufferObject.glFramebufferTexture2DEXT(var0, var1, var2, var3, var4);
         }
      }
   }

   public static void setActiveTexture(int var0) {
      if (amn) {
         ARBMultitexture.glActiveTextureARB(var0);
      } else {
         GL13.glActiveTexture(var0);
      }
   }

   public static void setClientActiveTexture(int var0) {
      if (amn) {
         ARBMultitexture.glClientActiveTextureARB(var0);
      } else {
         GL13.glClientActiveTexture(var0);
      }
   }

   public static void setLightmapTextureCoords(int var0, float var1, float var2) {
      if (amn) {
         ARBMultitexture.glMultiTexCoord2fARB(var0, var1, var2);
      } else {
         GL13.glMultiTexCoord2f(var0, var1, var2);
      }

      if (var0 == alC) {
         lastBrightnessX = var1;
         lastBrightnessY = var2;
      }
   }

   public static void glBlendFunc(int var0, int var1, int var2, int var3) {
      if (amp) {
         if (alX) {
            EXTBlendFuncSeparate.glBlendFuncSeparateEXT(var0, var1, var2, var3);
         } else {
            GL14.glBlendFuncSeparate(var0, var1, var2, var3);
         }
      } else {
         GL11.glBlendFunc(var0, var1);
      }
   }

   public static boolean isFramebufferEnabled() {
      return !cak.awS() && alw && Minecraft.getMinecraft().gameSettings.fboEnable;
   }

   public static void glBufferData(int var0, long var1, int var3) {
      if (ams) {
         ARBVertexBufferObject.glBufferDataARB(var0, var1, var3);
      } else {
         o.glBufferData(var0, var1, var3);
      }
   }

   public static void glBufferSubData(int var0, long var1, ByteBuffer var3) {
      if (ams) {
         ARBVertexBufferObject.glBufferSubDataARB(var0, var1, var3);
      } else {
         o.glBufferSubData(var0, var1, var3);
      }
   }

   public static void a(int var0, int var1, long var2, long var4, long var6) {
      if (amg) {
         GL31.glCopyBufferSubData(var0, var1, var2, var4, var6);
      } else {
         ARBCopyBuffer.glCopyBufferSubData(var0, var1, var2, var4, var6);
      }
   }

   public static String SA() {
      return cpu == null ? "<unknown>" : cpu;
   }
}
