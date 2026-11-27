package org.lwjgl.openal;

import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import java.util.HashSet;
import java.util.StringTokenizer;
import javax.annotation.Nullable;
import org.lwjgl.BufferUtils;
import org.lwjgl.system.APIUtil;
import org.lwjgl.system.Checks;
import org.lwjgl.system.FunctionProvider;
import org.lwjgl.system.JNI;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.system.MemoryUtil;
import org.lwjgl.system.ThreadLocalUtil;
import org.lwjgl.system.APIUtil.APIVersion;

public final class AL {
   static long alContext;
   static org.lwjgl.openal.b alcDevice;
   static ALCCapabilities alContextCaps;
   static ALCapabilities alCaps;
   private static boolean created_lwjgl2 = false;
   @Nullable
   private static FunctionProvider functionProvider;
   @Nullable
   private static ALCapabilities processCaps;
   private static final ThreadLocal<ALCapabilities> capabilitiesTLS = new ThreadLocal<>();
   private static AL.a icd = new AL.b();

   public static void create() throws org.lwjgl.b {
      if (alContext == 0L) {
         long var0 = ALC10.alcOpenDevice((ByteBuffer)null);
         if (var0 == 0L) {
            throw new org.lwjgl.b("Cannot open the device");
         }

         IntBuffer var2 = BufferUtils.createIntBuffer(16);
         var2.put(4103);
         var2.put(44100);
         var2.put(4104);
         var2.put(60);
         var2.put(4105);
         var2.put(0);
         var2.put(0);
         var2.flip();
         long var3 = ALC10.alcCreateContext(var0, var2);
         ALC10.alcMakeContextCurrent(var3);
         alContext = ALC10.alcCreateContext(var3, (IntBuffer)null);
         alContextCaps = ALC.createCapabilities(alContext);
         alCaps = createCapabilities(alContextCaps);
         alcDevice = new org.lwjgl.openal.b(var0);
         created_lwjgl2 = true;
      }
   }

   public static boolean isCreated() {
      return created_lwjgl2;
   }

   public static org.lwjgl.openal.b getDevice() {
      return alcDevice;
   }

   private AL() {
   }

   static void init() {
      functionProvider = new FunctionProvider() {
         private final long bvH = ALC.getFunctionProvider().getFunctionAddress("alGetProcAddress");

         public long getFunctionAddress(ByteBuffer var1) {
            long var2 = JNI.invokePP(MemoryUtil.memAddress(var1), this.bvH);
            if (var2 == 0L && Checks.DEBUG_FUNCTIONS) {
               APIUtil.apiLog("Failed to locate address for AL function " + MemoryUtil.memASCII(var1));
            }

            return var2;
         }
      };
   }

   public static void destroy() {
      if (functionProvider != null) {
         if (created_lwjgl2) {
            ALC10.alcMakeContextCurrent(0L);
            ALC10.alcDestroyContext(alContext);
            ALC10.alcCloseDevice(alcDevice.bvL);
            alContext = -1L;
            alcDevice = null;
            created_lwjgl2 = false;
         }

         setCurrentProcess(null);
         functionProvider = null;
      }
   }

   public static void setCurrentProcess(@Nullable ALCapabilities var0) {
      processCaps = var0;
      capabilitiesTLS.set(null);
      icd.a(var0);
   }

   public static void setCurrentThread(@Nullable ALCapabilities var0) {
      capabilitiesTLS.set(var0);
      icd.a(var0);
   }

   public static ALCapabilities getCapabilities() {
      ALCapabilities var0 = capabilitiesTLS.get();
      if (var0 == null) {
         var0 = processCaps;
      }

      return checkCapabilities(var0);
   }

   private static ALCapabilities checkCapabilities(@Nullable ALCapabilities var0) {
      if (var0 == null) {
         throw new IllegalStateException(
            "No ALCapabilities instance set for the current thread or process. Possible solutions:\n\ta) Call AL.createCapabilities() after making a context current.\n\tb) Call AL.setCurrentProcess() or AL.setCurrentThread() if an ALCapabilities instance already exists."
         );
      } else {
         return var0;
      }
   }

   public static ALCapabilities createCapabilities(ALCCapabilities var0) {
      FunctionProvider var1 = (FunctionProvider)ALC.check(functionProvider);
      ALCapabilities var2 = null;

      try {
         long var3 = var1.getFunctionAddress("alGetString");
         long var5 = var1.getFunctionAddress("alGetError");
         long var7 = var1.getFunctionAddress("alIsExtensionPresent");
         if (var3 != 0L && var5 != 0L && var7 != 0L) {
            String var9 = MemoryUtil.memASCIISafe(JNI.invokeP(45058, var3));
            if (var9 != null && JNI.invokeI(var5) == 0) {
               APIVersion var10 = APIUtil.apiParseVersion(var9);
               int var11 = var10.major;
               int var12 = var10.minor;
               int[][] var13 = new int[][]{{0, 1}};
               HashSet var14 = new HashSet(32);

               for (int var15 = 1; var15 <= var13.length; var15++) {
                  int[] var16 = var13[var15 - 1];

                  for (int var20 : var16) {
                     if (var15 < var11 || var15 == var11 && var20 <= var12) {
                        var14.add("OpenAL" + var15 + var20);
                     }
                  }
               }

               String var29 = MemoryUtil.memASCIISafe(JNI.invokeP(45060, var3));
               if (var29 != null) {
                  MemoryStack var30 = MemoryStack.stackGet();
                  StringTokenizer var31 = new StringTokenizer(var29);

                  while (var31.hasMoreTokens()) {
                     String var32 = var31.nextToken();
                     MemoryStack var33 = var30.push();

                     try {
                        if (JNI.invokePZ(MemoryUtil.memAddress(var33.ASCII(var32, true)), var7)) {
                           var14.add(var32);
                        }
                     } catch (Throwable var27) {
                        if (var33 != null) {
                           try {
                              var33.close();
                           } catch (Throwable var26) {
                              var27.addSuppressed(var26);
                           }
                        }

                        throw var27;
                     }

                     if (var33 != null) {
                        var33.close();
                     }
                  }
               }

               if (var0.ALC_EXT_EFX) {
                  var14.add("ALC_EXT_EFX");
               }

               return var2 = new ALCapabilities(var1, var14, BufferUtils::createPointerBuffer);
            } else {
               throw new IllegalStateException("There is no OpenAL context current in the current thread or process.");
            }
         } else {
            throw new IllegalStateException("Core OpenAL functions could not be found. Make sure that the OpenAL library has been loaded correctly.");
         }
      } finally {
         if (var0.ALC_EXT_thread_local_context && EXTThreadLocalContext.alcGetThreadContext() != 0L) {
            setCurrentThread(var2);
         } else {
            setCurrentProcess(var2);
         }
      }
   }

   static ALCapabilities getICD() {
      return (ALCapabilities)ALC.check(icd.get());
   }

   private interface a {
      default void a(@Nullable ALCapabilities var1) {
      }

      @Nullable
      ALCapabilities get();
   }

   private static class b implements AL.a {
      @Nullable
      private static ALCapabilities bvI;

      @Override
      public void a(@Nullable ALCapabilities var1) {
         if (bvI == null) {
            bvI = var1;
         } else if (var1 != null && var1 != bvI && ThreadLocalUtil.areCapabilitiesDifferent(bvI.addresses, var1.addresses)) {
            APIUtil.apiLog("[WARNING] Incompatible context detected. Falling back to thread/process lookup for AL contexts.");
            AL.icd = AL::getCapabilities;
         }
      }

      @Nullable
      @Override
      public ALCapabilities get() {
         return AL.b.a.bvJ;
      }

      private static final class a {
         @Nullable
         static final ALCapabilities bvJ = AL.b.bvI;

         static {
            if (bvJ == null) {
               throw new IllegalStateException("No ALCapabilities instance has been set");
            }
         }
      }
   }
}
