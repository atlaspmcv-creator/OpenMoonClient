package org.lwjgl.openal;

import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import javax.annotation.Nullable;
import org.lwjgl.system.Checks;
import org.lwjgl.system.JNI;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.system.MemoryUtil;
import org.lwjgl.system.NativeType;

public class ALC10 {
   public static final int ALC_INVALID = -1;
   public static final int ALC_FALSE = 0;
   public static final int ALC_TRUE = 1;
   public static final int ALC_FREQUENCY = 4103;
   public static final int ALC_REFRESH = 4104;
   public static final int ALC_SYNC = 4105;
   public static final int ALC_NO_ERROR = 0;
   public static final int ALC_INVALID_DEVICE = 40961;
   public static final int ALC_INVALID_CONTEXT = 40962;
   public static final int ALC_INVALID_ENUM = 40963;
   public static final int ALC_INVALID_VALUE = 40964;
   public static final int ALC_OUT_OF_MEMORY = 40965;
   public static final int ALC_DEFAULT_DEVICE_SPECIFIER = 4100;
   public static final int ALC_DEVICE_SPECIFIER = 4101;
   public static final int ALC_EXTENSIONS = 4102;
   public static final int ALC_MAJOR_VERSION = 4096;
   public static final int ALC_MINOR_VERSION = 4097;
   public static final int ALC_ATTRIBUTES_SIZE = 4098;
   public static final int ALC_ALL_ATTRIBUTES = 4099;
   static a alcContext;

   protected ALC10() {
      throw new UnsupportedOperationException();
   }

   static boolean isAvailable(ALCCapabilities var0) {
      return Checks.checkFunctions(
         new long[]{
            var0.alcOpenDevice,
            var0.alcCloseDevice,
            var0.alcCreateContext,
            var0.alcMakeContextCurrent,
            var0.alcProcessContext,
            var0.alcSuspendContext,
            var0.alcDestroyContext,
            var0.alcGetCurrentContext,
            var0.alcGetContextsDevice,
            var0.alcIsExtensionPresent,
            var0.alcGetProcAddress,
            var0.alcGetEnumValue,
            var0.alcGetError,
            var0.alcGetString,
            var0.alcGetIntegerv
         }
      );
   }

   public static a alcCreateContext(b var0, IntBuffer var1) {
      long var2 = alcCreateContext(var0.bvL, var1);
      alcContext = new a(var2);
      return alcContext;
   }

   public static b alcGetContextsDevice(a var0) {
      return AL.alcDevice;
   }

   public static void alcGetInteger(b var0, int var1, IntBuffer var2) {
      int var3 = alcGetInteger(var0.bvL, var1);
      var2.put(0, var3);
   }

   public static long nalcOpenDevice(long var0) {
      long var2 = ALC.getICD().alcOpenDevice;
      return JNI.invokePP(var0, var2);
   }

   @NativeType("ALCdevice *")
   public static long alcOpenDevice(@Nullable @NativeType("ALCchar const *") ByteBuffer var0) {
      if (Checks.CHECKS) {
         Checks.checkNT1Safe(var0);
      }

      return nalcOpenDevice(MemoryUtil.memAddressSafe(var0));
   }

   @NativeType("ALCdevice *")
   public static long alcOpenDevice(@Nullable @NativeType("ALCchar const *") CharSequence var0) {
      MemoryStack var1 = MemoryStack.stackGet();
      int var2 = var1.getPointer();

      try {
         var1.nUTF8Safe(var0, true);
         long var3 = var0 == null ? 0L : var1.getPointerAddress();
         return nalcOpenDevice(var3);
      } finally {
         var1.setPointer(var2);
      }
   }

   @NativeType("ALCboolean")
   public static boolean alcCloseDevice(@NativeType("ALCdevice const *") long var0) {
      long var2 = ALC.getICD().alcCloseDevice;
      if (Checks.CHECKS) {
         Checks.check(var0);
      }

      return JNI.invokePZ(var0, var2);
   }

   public static long nalcCreateContext(long var0, long var2) {
      long var4 = ALC.getICD().alcCreateContext;
      if (Checks.CHECKS) {
         Checks.check(var0);
      }

      return JNI.invokePPP(var0, var2, var4);
   }

   @NativeType("ALCcontext *")
   public static long alcCreateContext(@NativeType("ALCdevice const *") long var0, @Nullable @NativeType("ALCint const *") IntBuffer var2) {
      if (Checks.CHECKS) {
         Checks.checkNTSafe(var2);
      }

      return nalcCreateContext(var0, MemoryUtil.memAddressSafe(var2));
   }

   @NativeType("ALCboolean")
   public static boolean alcMakeContextCurrent(@NativeType("ALCcontext *") long var0) {
      long var2 = ALC.getICD().alcMakeContextCurrent;
      return JNI.invokePZ(var0, var2);
   }

   @NativeType("ALCvoid")
   public static void alcProcessContext(@NativeType("ALCcontext *") long var0) {
      long var2 = ALC.getICD().alcProcessContext;
      if (Checks.CHECKS) {
         Checks.check(var0);
      }

      JNI.invokePV(var0, var2);
   }

   @NativeType("ALCvoid")
   public static void alcSuspendContext(@NativeType("ALCcontext *") long var0) {
      long var2 = ALC.getICD().alcSuspendContext;
      if (Checks.CHECKS) {
         Checks.check(var0);
      }

      JNI.invokePV(var0, var2);
   }

   @NativeType("ALCvoid")
   public static void alcDestroyContext(@NativeType("ALCcontext *") long var0) {
      long var2 = ALC.getICD().alcDestroyContext;
      if (Checks.CHECKS) {
         Checks.check(var0);
      }

      JNI.invokePV(var0, var2);
   }

   @NativeType("ALCcontext *")
   public static long alcGetCurrentContext() {
      long var0 = ALC.getICD().alcGetCurrentContext;
      return JNI.invokeP(var0);
   }

   @NativeType("ALCdevice *")
   public static long alcGetContextsDevice(@NativeType("ALCcontext *") long var0) {
      long var2 = ALC.getICD().alcGetContextsDevice;
      if (Checks.CHECKS) {
         Checks.check(var0);
      }

      return JNI.invokePP(var0, var2);
   }

   public static boolean nalcIsExtensionPresent(long var0, long var2) {
      long var4 = ALC.getICD().alcIsExtensionPresent;
      return JNI.invokePPZ(var0, var2, var4);
   }

   @NativeType("ALCboolean")
   public static boolean alcIsExtensionPresent(@NativeType("ALCdevice const *") long var0, @NativeType("ALCchar const *") ByteBuffer var2) {
      if (Checks.CHECKS) {
         Checks.checkNT1(var2);
      }

      return nalcIsExtensionPresent(var0, MemoryUtil.memAddress(var2));
   }

   @NativeType("ALCboolean")
   public static boolean alcIsExtensionPresent(@NativeType("ALCdevice const *") long var0, @NativeType("ALCchar const *") CharSequence var2) {
      MemoryStack var3 = MemoryStack.stackGet();
      int var4 = var3.getPointer();

      try {
         var3.nASCII(var2, true);
         long var5 = var3.getPointerAddress();
         return nalcIsExtensionPresent(var0, var5);
      } finally {
         var3.setPointer(var4);
      }
   }

   public static long nalcGetProcAddress(long var0, long var2) {
      long var4 = ALC.getICD().alcGetProcAddress;
      return JNI.invokePPP(var0, var2, var4);
   }

   @NativeType("void *")
   public static long alcGetProcAddress(@NativeType("ALCdevice const *") long var0, @NativeType("ALchar const *") ByteBuffer var2) {
      if (Checks.CHECKS) {
         Checks.checkNT1(var2);
      }

      return nalcGetProcAddress(var0, MemoryUtil.memAddress(var2));
   }

   @NativeType("void *")
   public static long alcGetProcAddress(@NativeType("ALCdevice const *") long var0, @NativeType("ALchar const *") CharSequence var2) {
      MemoryStack var3 = MemoryStack.stackGet();
      int var4 = var3.getPointer();

      try {
         var3.nASCII(var2, true);
         long var5 = var3.getPointerAddress();
         return nalcGetProcAddress(var0, var5);
      } finally {
         var3.setPointer(var4);
      }
   }

   public static int nalcGetEnumValue(long var0, long var2) {
      long var4 = ALC.getICD().alcGetEnumValue;
      return JNI.invokePPI(var0, var2, var4);
   }

   @NativeType("ALCenum")
   public static int alcGetEnumValue(@NativeType("ALCdevice const *") long var0, @NativeType("ALCchar const *") ByteBuffer var2) {
      if (Checks.CHECKS) {
         Checks.checkNT1(var2);
      }

      return nalcGetEnumValue(var0, MemoryUtil.memAddress(var2));
   }

   @NativeType("ALCenum")
   public static int alcGetEnumValue(@NativeType("ALCdevice const *") long var0, @NativeType("ALCchar const *") CharSequence var2) {
      MemoryStack var3 = MemoryStack.stackGet();
      int var4 = var3.getPointer();

      try {
         var3.nASCII(var2, true);
         long var5 = var3.getPointerAddress();
         return nalcGetEnumValue(var0, var5);
      } finally {
         var3.setPointer(var4);
      }
   }

   @NativeType("ALCenum")
   public static int alcGetError(@NativeType("ALCdevice *") long var0) {
      long var2 = ALC.getICD().alcGetError;
      return JNI.invokePI(var0, var2);
   }

   public static long nalcGetString(long var0, int var2) {
      long var3 = ALC.getICD().alcGetString;
      return JNI.invokePP(var0, var2, var3);
   }

   @Nullable
   @NativeType("ALCchar const *")
   public static String alcGetString(@NativeType("ALCdevice *") long var0, @NativeType("ALCenum") int var2) {
      long var3 = nalcGetString(var0, var2);
      return MemoryUtil.memUTF8Safe(var3);
   }

   public static void nalcGetIntegerv(long var0, int var2, int var3, long var4) {
      long var6 = ALC.getICD().alcGetIntegerv;
      JNI.invokePPV(var0, var2, var3, var4, var6);
   }

   @NativeType("ALCvoid")
   public static void alcGetIntegerv(@NativeType("ALCdevice *") long var0, @NativeType("ALCenum") int var2, @NativeType("ALCint *") IntBuffer var3) {
      nalcGetIntegerv(var0, var2, var3.remaining(), MemoryUtil.memAddress(var3));
   }

   @NativeType("ALCvoid")
   public static int alcGetInteger(@NativeType("ALCdevice *") long var0, @NativeType("ALCenum") int var2) {
      MemoryStack var3 = MemoryStack.stackGet();
      int var4 = var3.getPointer();

      try {
         IntBuffer var5 = var3.callocInt(1);
         nalcGetIntegerv(var0, var2, 1, MemoryUtil.memAddress(var5));
         return var5.get(0);
      } finally {
         var3.setPointer(var4);
      }
   }

   @NativeType("ALCcontext *")
   public static long alcCreateContext(@NativeType("ALCdevice const *") long var0, @Nullable @NativeType("ALCint const *") int[] var2) {
      long var3 = ALC.getICD().alcCreateContext;
      if (Checks.CHECKS) {
         Checks.check(var0);
         Checks.checkNTSafe(var2);
      }

      return JNI.invokePPP(var0, var2, var3);
   }

   @NativeType("ALCvoid")
   public static void alcGetIntegerv(@NativeType("ALCdevice *") long var0, @NativeType("ALCenum") int var2, @NativeType("ALCint *") int[] var3) {
      long var4 = ALC.getICD().alcGetIntegerv;
      JNI.invokePPV(var0, var2, var3.length, var3, var4);
   }
}
