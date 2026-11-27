package org.lwjgl.openal;

import java.nio.ByteBuffer;
import java.nio.DoubleBuffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.nio.ShortBuffer;
import javax.annotation.Nullable;
import org.lwjgl.system.Checks;
import org.lwjgl.system.JNI;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.system.MemoryUtil;
import org.lwjgl.system.NativeType;

public class AL10 {
   public static final int AL_INVALID = -1;
   public static final int AL_NONE = 0;
   public static final int AL_FALSE = 0;
   public static final int AL_TRUE = 1;
   public static final int AL_NO_ERROR = 0;
   public static final int AL_INVALID_NAME = 40961;
   public static final int AL_INVALID_ENUM = 40962;
   public static final int AL_INVALID_VALUE = 40963;
   public static final int AL_INVALID_OPERATION = 40964;
   public static final int AL_OUT_OF_MEMORY = 40965;
   public static final int AL_DOPPLER_FACTOR = 49152;
   public static final int AL_DISTANCE_MODEL = 53248;
   public static final int AL_VENDOR = 45057;
   public static final int AL_VERSION = 45058;
   public static final int AL_RENDERER = 45059;
   public static final int AL_EXTENSIONS = 45060;
   public static final int AL_INVERSE_DISTANCE = 53249;
   public static final int AL_INVERSE_DISTANCE_CLAMPED = 53250;
   public static final int AL_SOURCE_ABSOLUTE = 513;
   public static final int AL_SOURCE_RELATIVE = 514;
   public static final int AL_POSITION = 4100;
   public static final int AL_VELOCITY = 4102;
   public static final int AL_GAIN = 4106;
   public static final int AL_CONE_INNER_ANGLE = 4097;
   public static final int AL_CONE_OUTER_ANGLE = 4098;
   public static final int AL_PITCH = 4099;
   public static final int AL_DIRECTION = 4101;
   public static final int AL_LOOPING = 4103;
   public static final int AL_BUFFER = 4105;
   public static final int AL_SOURCE_STATE = 4112;
   public static final int AL_CONE_OUTER_GAIN = 4130;
   public static final int AL_SOURCE_TYPE = 4135;
   public static final int AL_INITIAL = 4113;
   public static final int AL_PLAYING = 4114;
   public static final int AL_PAUSED = 4115;
   public static final int AL_STOPPED = 4116;
   public static final int AL_ORIENTATION = 4111;
   public static final int AL_BUFFERS_QUEUED = 4117;
   public static final int AL_BUFFERS_PROCESSED = 4118;
   public static final int AL_MIN_GAIN = 4109;
   public static final int AL_MAX_GAIN = 4110;
   public static final int AL_REFERENCE_DISTANCE = 4128;
   public static final int AL_ROLLOFF_FACTOR = 4129;
   public static final int AL_MAX_DISTANCE = 4131;
   public static final int AL_FREQUENCY = 8193;
   public static final int AL_BITS = 8194;
   public static final int AL_CHANNELS = 8195;
   public static final int AL_SIZE = 8196;
   public static final int AL_FORMAT_MONO8 = 4352;
   public static final int AL_FORMAT_MONO16 = 4353;
   public static final int AL_FORMAT_STEREO8 = 4354;
   public static final int AL_FORMAT_STEREO16 = 4355;
   public static final int AL_UNUSED = 8208;
   public static final int AL_PENDING = 8209;
   public static final int AL_PROCESSED = 8210;

   public static void alGetDouble(int var0, DoubleBuffer var1) {
      alGetDoublev(var0, var1);
   }

   public static void alGetFloat(int var0, FloatBuffer var1) {
      alGetFloatv(var0, var1);
   }

   public static void alGetInteger(int var0, IntBuffer var1) {
      alGetIntegerv(var0, var1);
   }

   public static void alGetListener(int var0, FloatBuffer var1) {
      alGetListenerfv(var0, var1);
   }

   public static void alGetSource(int var0, int var1, FloatBuffer var2) {
      alGetSourcefv(var0, var1, var2);
   }

   public static void alListener(int var0, FloatBuffer var1) {
      alListenerfv(var0, var1);
   }

   public static void alSource(int var0, int var1, FloatBuffer var2) {
      alSourcefv(var0, var1, var2);
   }

   public static void alSourcePause(IntBuffer var0) {
      alSourcePausev(var0);
   }

   public static void alSourcePlay(IntBuffer var0) {
      alSourcePlayv(var0);
   }

   public static void alSourceRewind(IntBuffer var0) {
      alSourceRewindv(var0);
   }

   public static void alSourceStop(IntBuffer var0) {
      alSourceStopv(var0);
   }

   protected AL10() {
      throw new UnsupportedOperationException();
   }

   static boolean isAvailable(ALCapabilities var0) {
      return Checks.checkFunctions(
         new long[]{
            var0.alGetError,
            var0.alEnable,
            var0.alDisable,
            var0.alIsEnabled,
            var0.alGetBoolean,
            var0.alGetInteger,
            var0.alGetFloat,
            var0.alGetDouble,
            var0.alGetBooleanv,
            var0.alGetIntegerv,
            var0.alGetFloatv,
            var0.alGetDoublev,
            var0.alGetString,
            var0.alDistanceModel,
            var0.alDopplerFactor,
            var0.alDopplerVelocity,
            var0.alListenerf,
            var0.alListeneri,
            var0.alListener3f,
            var0.alListenerfv,
            var0.alGetListenerf,
            var0.alGetListeneri,
            var0.alGetListener3f,
            var0.alGetListenerfv,
            var0.alGenSources,
            var0.alDeleteSources,
            var0.alIsSource,
            var0.alSourcef,
            var0.alSource3f,
            var0.alSourcefv,
            var0.alSourcei,
            var0.alGetSourcef,
            var0.alGetSource3f,
            var0.alGetSourcefv,
            var0.alGetSourcei,
            var0.alGetSourceiv,
            var0.alSourceQueueBuffers,
            var0.alSourceUnqueueBuffers,
            var0.alSourcePlay,
            var0.alSourcePause,
            var0.alSourceStop,
            var0.alSourceRewind,
            var0.alSourcePlayv,
            var0.alSourcePausev,
            var0.alSourceStopv,
            var0.alSourceRewindv,
            var0.alGenBuffers,
            var0.alDeleteBuffers,
            var0.alIsBuffer,
            var0.alGetBufferf,
            var0.alGetBufferi,
            var0.alBufferData,
            var0.alGetEnumValue,
            var0.alGetProcAddress,
            var0.alIsExtensionPresent
         }
      );
   }

   @NativeType("ALenum")
   public static int alGetError() {
      long var0 = AL.getICD().alGetError;
      return JNI.invokeI(var0);
   }

   @NativeType("ALvoid")
   public static void alEnable(@NativeType("ALenum") int var0) {
      long var1 = AL.getICD().alEnable;
      JNI.invokeV(var0, var1);
   }

   @NativeType("ALvoid")
   public static void alDisable(@NativeType("ALenum") int var0) {
      long var1 = AL.getICD().alDisable;
      JNI.invokeV(var0, var1);
   }

   @NativeType("ALboolean")
   public static boolean alIsEnabled(@NativeType("ALenum") int var0) {
      long var1 = AL.getICD().alIsEnabled;
      return JNI.invokeZ(var0, var1);
   }

   @NativeType("ALboolean")
   public static boolean alGetBoolean(@NativeType("ALenum") int var0) {
      long var1 = AL.getICD().alGetBoolean;
      return JNI.invokeZ(var0, var1);
   }

   @NativeType("ALint")
   public static int alGetInteger(@NativeType("ALenum") int var0) {
      long var1 = AL.getICD().alGetInteger;
      return JNI.invokeI(var0, var1);
   }

   @NativeType("ALfloat")
   public static float alGetFloat(@NativeType("ALenum") int var0) {
      long var1 = AL.getICD().alGetFloat;
      return JNI.invokeF(var0, var1);
   }

   @NativeType("ALdouble")
   public static double alGetDouble(@NativeType("ALenum") int var0) {
      long var1 = AL.getICD().alGetDouble;
      return JNI.invokeD(var0, var1);
   }

   public static void nalGetBooleanv(int var0, long var1) {
      long var3 = AL.getICD().alGetBooleanv;
      JNI.invokePV(var0, var1, var3);
   }

   @NativeType("ALvoid")
   public static void alGetBooleanv(@NativeType("ALenum") int var0, @NativeType("ALboolean *") ByteBuffer var1) {
      if (Checks.CHECKS) {
         Checks.check(var1, 1);
      }

      nalGetBooleanv(var0, MemoryUtil.memAddress(var1));
   }

   public static void nalGetIntegerv(int var0, long var1) {
      long var3 = AL.getICD().alGetIntegerv;
      JNI.invokePV(var0, var1, var3);
   }

   @NativeType("ALvoid")
   public static void alGetIntegerv(@NativeType("ALenum") int var0, @NativeType("ALint *") IntBuffer var1) {
      if (Checks.CHECKS) {
         Checks.check(var1, 1);
      }

      nalGetIntegerv(var0, MemoryUtil.memAddress(var1));
   }

   public static void nalGetFloatv(int var0, long var1) {
      long var3 = AL.getICD().alGetFloatv;
      JNI.invokePV(var0, var1, var3);
   }

   @NativeType("ALvoid")
   public static void alGetFloatv(@NativeType("ALenum") int var0, @NativeType("ALfloat *") FloatBuffer var1) {
      if (Checks.CHECKS) {
         Checks.check(var1, 1);
      }

      nalGetFloatv(var0, MemoryUtil.memAddress(var1));
   }

   public static void nalGetDoublev(int var0, long var1) {
      long var3 = AL.getICD().alGetDoublev;
      JNI.invokePV(var0, var1, var3);
   }

   @NativeType("ALvoid")
   public static void alGetDoublev(@NativeType("ALenum") int var0, @NativeType("ALdouble *") DoubleBuffer var1) {
      if (Checks.CHECKS) {
         Checks.check(var1, 1);
      }

      nalGetDoublev(var0, MemoryUtil.memAddress(var1));
   }

   public static long nalGetString(int var0) {
      long var1 = AL.getICD().alGetString;
      return JNI.invokeP(var0, var1);
   }

   @Nullable
   @NativeType("ALchar const *")
   public static String alGetString(@NativeType("ALenum") int var0) {
      long var1 = nalGetString(var0);
      return MemoryUtil.memUTF8Safe(var1);
   }

   @NativeType("ALvoid")
   public static void alDistanceModel(@NativeType("ALenum") int var0) {
      long var1 = AL.getICD().alDistanceModel;
      JNI.invokeV(var0, var1);
   }

   @NativeType("ALvoid")
   public static void alDopplerFactor(@NativeType("ALfloat") float var0) {
      long var1 = AL.getICD().alDopplerFactor;
      JNI.invokeV(var0, var1);
   }

   @NativeType("ALvoid")
   public static void alDopplerVelocity(@NativeType("ALfloat") float var0) {
      long var1 = AL.getICD().alDopplerVelocity;
      JNI.invokeV(var0, var1);
   }

   @NativeType("ALvoid")
   public static void alListenerf(@NativeType("ALenum") int var0, @NativeType("ALfloat") float var1) {
      long var2 = AL.getICD().alListenerf;
      JNI.invokeV(var0, var1, var2);
   }

   @NativeType("ALvoid")
   public static void alListeneri(@NativeType("ALenum") int var0, @NativeType("ALint") int var1) {
      long var2 = AL.getICD().alListeneri;
      JNI.invokeV(var0, var1, var2);
   }

   @NativeType("ALvoid")
   public static void alListener3f(
      @NativeType("ALenum") int var0, @NativeType("ALfloat") float var1, @NativeType("ALfloat") float var2, @NativeType("ALfloat") float var3
   ) {
      long var4 = AL.getICD().alListener3f;
      JNI.invokeV(var0, var1, var2, var3, var4);
   }

   public static void nalListenerfv(int var0, long var1) {
      long var3 = AL.getICD().alListenerfv;
      JNI.invokePV(var0, var1, var3);
   }

   @NativeType("ALvoid")
   public static void alListenerfv(@NativeType("ALenum") int var0, @NativeType("ALfloat const *") FloatBuffer var1) {
      if (Checks.CHECKS) {
         Checks.check(var1, 1);
      }

      nalListenerfv(var0, MemoryUtil.memAddress(var1));
   }

   public static void nalGetListenerf(int var0, long var1) {
      long var3 = AL.getICD().alGetListenerf;
      JNI.invokePV(var0, var1, var3);
   }

   @NativeType("ALvoid")
   public static void alGetListenerf(@NativeType("ALenum") int var0, @NativeType("ALfloat *") FloatBuffer var1) {
      if (Checks.CHECKS) {
         Checks.check(var1, 1);
      }

      nalGetListenerf(var0, MemoryUtil.memAddress(var1));
   }

   @NativeType("ALvoid")
   public static float alGetListenerf(@NativeType("ALenum") int var0) {
      MemoryStack var1 = MemoryStack.stackGet();
      int var2 = var1.getPointer();

      try {
         FloatBuffer var3 = var1.callocFloat(1);
         nalGetListenerf(var0, MemoryUtil.memAddress(var3));
         return var3.get(0);
      } finally {
         var1.setPointer(var2);
      }
   }

   public static void nalGetListeneri(int var0, long var1) {
      long var3 = AL.getICD().alGetListeneri;
      JNI.invokePV(var0, var1, var3);
   }

   @NativeType("ALvoid")
   public static void alGetListeneri(@NativeType("ALenum") int var0, @NativeType("ALint *") IntBuffer var1) {
      if (Checks.CHECKS) {
         Checks.check(var1, 1);
      }

      nalGetListeneri(var0, MemoryUtil.memAddress(var1));
   }

   @NativeType("ALvoid")
   public static int alGetListeneri(@NativeType("ALenum") int var0) {
      MemoryStack var1 = MemoryStack.stackGet();
      int var2 = var1.getPointer();

      try {
         IntBuffer var3 = var1.callocInt(1);
         nalGetListeneri(var0, MemoryUtil.memAddress(var3));
         return var3.get(0);
      } finally {
         var1.setPointer(var2);
      }
   }

   public static void nalGetListener3f(int var0, long var1, long var3, long var5) {
      long var7 = AL.getICD().alGetListener3f;
      JNI.invokePPPV(var0, var1, var3, var5, var7);
   }

   @NativeType("ALvoid")
   public static void alGetListener3f(
      @NativeType("ALenum") int var0,
      @NativeType("ALfloat *") FloatBuffer var1,
      @NativeType("ALfloat *") FloatBuffer var2,
      @NativeType("ALfloat *") FloatBuffer var3
   ) {
      if (Checks.CHECKS) {
         Checks.check(var1, 1);
         Checks.check(var2, 1);
         Checks.check(var3, 1);
      }

      nalGetListener3f(var0, MemoryUtil.memAddress(var1), MemoryUtil.memAddress(var2), MemoryUtil.memAddress(var3));
   }

   public static void nalGetListenerfv(int var0, long var1) {
      long var3 = AL.getICD().alGetListenerfv;
      JNI.invokePV(var0, var1, var3);
   }

   @NativeType("ALvoid")
   public static void alGetListenerfv(@NativeType("ALenum") int var0, @NativeType("ALfloat *") FloatBuffer var1) {
      if (Checks.CHECKS) {
         Checks.check(var1, 1);
      }

      nalGetListenerfv(var0, MemoryUtil.memAddress(var1));
   }

   public static void nalGenSources(int var0, long var1) {
      long var3 = AL.getICD().alGenSources;
      JNI.invokePV(var0, var1, var3);
   }

   @NativeType("ALvoid")
   public static void alGenSources(@NativeType("ALuint *") IntBuffer var0) {
      nalGenSources(var0.remaining(), MemoryUtil.memAddress(var0));
   }

   @NativeType("ALvoid")
   public static int alGenSources() {
      MemoryStack var0 = MemoryStack.stackGet();
      int var1 = var0.getPointer();

      try {
         IntBuffer var2 = var0.callocInt(1);
         nalGenSources(1, MemoryUtil.memAddress(var2));
         return var2.get(0);
      } finally {
         var0.setPointer(var1);
      }
   }

   public static void nalDeleteSources(int var0, long var1) {
      long var3 = AL.getICD().alDeleteSources;
      JNI.invokePV(var0, var1, var3);
   }

   @NativeType("ALvoid")
   public static void alDeleteSources(@NativeType("ALuint *") IntBuffer var0) {
      nalDeleteSources(var0.remaining(), MemoryUtil.memAddress(var0));
   }

   @NativeType("ALvoid")
   public static void alDeleteSources(@NativeType("ALuint *") int var0) {
      MemoryStack var1 = MemoryStack.stackGet();
      int var2 = var1.getPointer();

      try {
         IntBuffer var3 = var1.ints(var0);
         nalDeleteSources(1, MemoryUtil.memAddress(var3));
      } finally {
         var1.setPointer(var2);
      }
   }

   @NativeType("ALboolean")
   public static boolean alIsSource(@NativeType("ALuint") int var0) {
      long var1 = AL.getICD().alIsSource;
      return JNI.invokeZ(var0, var1);
   }

   @NativeType("ALvoid")
   public static void alSourcef(@NativeType("ALuint") int var0, @NativeType("ALenum") int var1, @NativeType("ALfloat") float var2) {
      long var3 = AL.getICD().alSourcef;
      JNI.invokeV(var0, var1, var2, var3);
   }

   @NativeType("ALvoid")
   public static void alSource3f(
      @NativeType("ALuint") int var0,
      @NativeType("ALenum") int var1,
      @NativeType("ALfloat") float var2,
      @NativeType("ALfloat") float var3,
      @NativeType("ALfloat") float var4
   ) {
      long var5 = AL.getICD().alSource3f;
      JNI.invokeV(var0, var1, var2, var3, var4, var5);
   }

   public static void nalSourcefv(int var0, int var1, long var2) {
      long var4 = AL.getICD().alSourcefv;
      JNI.invokePV(var0, var1, var2, var4);
   }

   @NativeType("ALvoid")
   public static void alSourcefv(@NativeType("ALuint") int var0, @NativeType("ALenum") int var1, @NativeType("ALfloat const *") FloatBuffer var2) {
      if (Checks.CHECKS) {
         Checks.check(var2, 1);
      }

      nalSourcefv(var0, var1, MemoryUtil.memAddress(var2));
   }

   @NativeType("ALvoid")
   public static void alSourcei(@NativeType("ALuint") int var0, @NativeType("ALenum") int var1, @NativeType("ALint") int var2) {
      long var3 = AL.getICD().alSourcei;
      JNI.invokeV(var0, var1, var2, var3);
   }

   public static void nalGetSourcef(int var0, int var1, long var2) {
      long var4 = AL.getICD().alGetSourcef;
      JNI.invokePV(var0, var1, var2, var4);
   }

   @NativeType("ALvoid")
   public static void alGetSourcef(@NativeType("ALuint") int var0, @NativeType("ALenum") int var1, @NativeType("ALfloat *") FloatBuffer var2) {
      if (Checks.CHECKS) {
         Checks.check(var2, 1);
      }

      nalGetSourcef(var0, var1, MemoryUtil.memAddress(var2));
   }

   @NativeType("ALvoid")
   public static float alGetSourcef(@NativeType("ALuint") int var0, @NativeType("ALenum") int var1) {
      MemoryStack var2 = MemoryStack.stackGet();
      int var3 = var2.getPointer();

      try {
         FloatBuffer var4 = var2.callocFloat(1);
         nalGetSourcef(var0, var1, MemoryUtil.memAddress(var4));
         return var4.get(0);
      } finally {
         var2.setPointer(var3);
      }
   }

   public static void nalGetSource3f(int var0, int var1, long var2, long var4, long var6) {
      long var8 = AL.getICD().alGetSource3f;
      JNI.invokePPPV(var0, var1, var2, var4, var6, var8);
   }

   @NativeType("ALvoid")
   public static void alGetSource3f(
      @NativeType("ALuint") int var0,
      @NativeType("ALenum") int var1,
      @NativeType("ALfloat *") FloatBuffer var2,
      @NativeType("ALfloat *") FloatBuffer var3,
      @NativeType("ALfloat *") FloatBuffer var4
   ) {
      if (Checks.CHECKS) {
         Checks.check(var2, 1);
         Checks.check(var3, 1);
         Checks.check(var4, 1);
      }

      nalGetSource3f(var0, var1, MemoryUtil.memAddress(var2), MemoryUtil.memAddress(var3), MemoryUtil.memAddress(var4));
   }

   public static void nalGetSourcefv(int var0, int var1, long var2) {
      long var4 = AL.getICD().alGetSourcefv;
      JNI.invokePV(var0, var1, var2, var4);
   }

   @NativeType("ALvoid")
   public static void alGetSourcefv(@NativeType("ALuint") int var0, @NativeType("ALenum") int var1, @NativeType("ALfloat *") FloatBuffer var2) {
      if (Checks.CHECKS) {
         Checks.check(var2, 1);
      }

      nalGetSourcefv(var0, var1, MemoryUtil.memAddress(var2));
   }

   public static void nalGetSourcei(int var0, int var1, long var2) {
      long var4 = AL.getICD().alGetSourcei;
      JNI.invokePV(var0, var1, var2, var4);
   }

   @NativeType("ALvoid")
   public static void alGetSourcei(@NativeType("ALuint") int var0, @NativeType("ALenum") int var1, @NativeType("ALint *") IntBuffer var2) {
      if (Checks.CHECKS) {
         Checks.check(var2, 1);
      }

      nalGetSourcei(var0, var1, MemoryUtil.memAddress(var2));
   }

   @NativeType("ALvoid")
   public static int alGetSourcei(@NativeType("ALuint") int var0, @NativeType("ALenum") int var1) {
      MemoryStack var2 = MemoryStack.stackGet();
      int var3 = var2.getPointer();

      try {
         IntBuffer var4 = var2.callocInt(1);
         nalGetSourcei(var0, var1, MemoryUtil.memAddress(var4));
         return var4.get(0);
      } finally {
         var2.setPointer(var3);
      }
   }

   public static void nalGetSourceiv(int var0, int var1, long var2) {
      long var4 = AL.getICD().alGetSourceiv;
      JNI.invokePV(var0, var1, var2, var4);
   }

   @NativeType("ALvoid")
   public static void alGetSourceiv(@NativeType("ALuint") int var0, @NativeType("ALenum") int var1, @NativeType("ALint *") IntBuffer var2) {
      if (Checks.CHECKS) {
         Checks.check(var2, 1);
      }

      nalGetSourceiv(var0, var1, MemoryUtil.memAddress(var2));
   }

   public static void nalSourceQueueBuffers(int var0, int var1, long var2) {
      long var4 = AL.getICD().alSourceQueueBuffers;
      JNI.invokePV(var0, var1, var2, var4);
   }

   @NativeType("ALvoid")
   public static void alSourceQueueBuffers(@NativeType("ALuint") int var0, @NativeType("ALuint *") IntBuffer var1) {
      nalSourceQueueBuffers(var0, var1.remaining(), MemoryUtil.memAddress(var1));
   }

   @NativeType("ALvoid")
   public static void alSourceQueueBuffers(@NativeType("ALuint") int var0, @NativeType("ALuint *") int var1) {
      MemoryStack var2 = MemoryStack.stackGet();
      int var3 = var2.getPointer();

      try {
         IntBuffer var4 = var2.ints(var1);
         nalSourceQueueBuffers(var0, 1, MemoryUtil.memAddress(var4));
      } finally {
         var2.setPointer(var3);
      }
   }

   public static void nalSourceUnqueueBuffers(int var0, int var1, long var2) {
      long var4 = AL.getICD().alSourceUnqueueBuffers;
      JNI.invokePV(var0, var1, var2, var4);
   }

   @NativeType("ALvoid")
   public static void alSourceUnqueueBuffers(@NativeType("ALuint") int var0, @NativeType("ALuint *") IntBuffer var1) {
      nalSourceUnqueueBuffers(var0, var1.remaining(), MemoryUtil.memAddress(var1));
   }

   @NativeType("ALvoid")
   public static int alSourceUnqueueBuffers(@NativeType("ALuint") int var0) {
      MemoryStack var1 = MemoryStack.stackGet();
      int var2 = var1.getPointer();

      try {
         IntBuffer var3 = var1.callocInt(1);
         nalSourceUnqueueBuffers(var0, 1, MemoryUtil.memAddress(var3));
         return var3.get(0);
      } finally {
         var1.setPointer(var2);
      }
   }

   @NativeType("ALvoid")
   public static void alSourcePlay(@NativeType("ALuint") int var0) {
      long var1 = AL.getICD().alSourcePlay;
      JNI.invokeV(var0, var1);
   }

   @NativeType("ALvoid")
   public static void alSourcePause(@NativeType("ALuint") int var0) {
      long var1 = AL.getICD().alSourcePause;
      JNI.invokeV(var0, var1);
   }

   @NativeType("ALvoid")
   public static void alSourceStop(@NativeType("ALuint") int var0) {
      long var1 = AL.getICD().alSourceStop;
      JNI.invokeV(var0, var1);
   }

   @NativeType("ALvoid")
   public static void alSourceRewind(@NativeType("ALuint") int var0) {
      long var1 = AL.getICD().alSourceRewind;
      JNI.invokeV(var0, var1);
   }

   public static void nalSourcePlayv(int var0, long var1) {
      long var3 = AL.getICD().alSourcePlayv;
      JNI.invokePV(var0, var1, var3);
   }

   @NativeType("ALvoid")
   public static void alSourcePlayv(@NativeType("ALuint const *") IntBuffer var0) {
      nalSourcePlayv(var0.remaining(), MemoryUtil.memAddress(var0));
   }

   public static void nalSourcePausev(int var0, long var1) {
      long var3 = AL.getICD().alSourcePausev;
      JNI.invokePV(var0, var1, var3);
   }

   @NativeType("ALvoid")
   public static void alSourcePausev(@NativeType("ALuint const *") IntBuffer var0) {
      nalSourcePausev(var0.remaining(), MemoryUtil.memAddress(var0));
   }

   public static void nalSourceStopv(int var0, long var1) {
      long var3 = AL.getICD().alSourceStopv;
      JNI.invokePV(var0, var1, var3);
   }

   @NativeType("ALvoid")
   public static void alSourceStopv(@NativeType("ALuint const *") IntBuffer var0) {
      nalSourceStopv(var0.remaining(), MemoryUtil.memAddress(var0));
   }

   public static void nalSourceRewindv(int var0, long var1) {
      long var3 = AL.getICD().alSourceRewindv;
      JNI.invokePV(var0, var1, var3);
   }

   @NativeType("ALvoid")
   public static void alSourceRewindv(@NativeType("ALuint const *") IntBuffer var0) {
      nalSourceRewindv(var0.remaining(), MemoryUtil.memAddress(var0));
   }

   public static void nalGenBuffers(int var0, long var1) {
      long var3 = AL.getICD().alGenBuffers;
      JNI.invokePV(var0, var1, var3);
   }

   @NativeType("ALvoid")
   public static void alGenBuffers(@NativeType("ALuint *") IntBuffer var0) {
      nalGenBuffers(var0.remaining(), MemoryUtil.memAddress(var0));
   }

   @NativeType("ALvoid")
   public static int alGenBuffers() {
      MemoryStack var0 = MemoryStack.stackGet();
      int var1 = var0.getPointer();

      try {
         IntBuffer var2 = var0.callocInt(1);
         nalGenBuffers(1, MemoryUtil.memAddress(var2));
         return var2.get(0);
      } finally {
         var0.setPointer(var1);
      }
   }

   public static void nalDeleteBuffers(int var0, long var1) {
      long var3 = AL.getICD().alDeleteBuffers;
      JNI.invokePV(var0, var1, var3);
   }

   @NativeType("ALvoid")
   public static void alDeleteBuffers(@NativeType("ALuint const *") IntBuffer var0) {
      nalDeleteBuffers(var0.remaining(), MemoryUtil.memAddress(var0));
   }

   @NativeType("ALvoid")
   public static void alDeleteBuffers(@NativeType("ALuint const *") int var0) {
      MemoryStack var1 = MemoryStack.stackGet();
      int var2 = var1.getPointer();

      try {
         IntBuffer var3 = var1.ints(var0);
         nalDeleteBuffers(1, MemoryUtil.memAddress(var3));
      } finally {
         var1.setPointer(var2);
      }
   }

   @NativeType("ALboolean")
   public static boolean alIsBuffer(@NativeType("ALuint") int var0) {
      long var1 = AL.getICD().alIsBuffer;
      return JNI.invokeZ(var0, var1);
   }

   public static void nalGetBufferf(int var0, int var1, long var2) {
      long var4 = AL.getICD().alGetBufferf;
      JNI.invokePV(var0, var1, var2, var4);
   }

   @NativeType("ALvoid")
   public static void alGetBufferf(@NativeType("ALuint") int var0, @NativeType("ALenum") int var1, @NativeType("ALfloat *") FloatBuffer var2) {
      if (Checks.CHECKS) {
         Checks.check(var2, 1);
      }

      nalGetBufferf(var0, var1, MemoryUtil.memAddress(var2));
   }

   @NativeType("ALvoid")
   public static float alGetBufferf(@NativeType("ALuint") int var0, @NativeType("ALenum") int var1) {
      MemoryStack var2 = MemoryStack.stackGet();
      int var3 = var2.getPointer();

      try {
         FloatBuffer var4 = var2.callocFloat(1);
         nalGetBufferf(var0, var1, MemoryUtil.memAddress(var4));
         return var4.get(0);
      } finally {
         var2.setPointer(var3);
      }
   }

   public static void nalGetBufferi(int var0, int var1, long var2) {
      long var4 = AL.getICD().alGetBufferi;
      JNI.invokePV(var0, var1, var2, var4);
   }

   @NativeType("ALvoid")
   public static void alGetBufferi(@NativeType("ALuint") int var0, @NativeType("ALenum") int var1, @NativeType("ALint *") IntBuffer var2) {
      if (Checks.CHECKS) {
         Checks.check(var2, 1);
      }

      nalGetBufferi(var0, var1, MemoryUtil.memAddress(var2));
   }

   @NativeType("ALvoid")
   public static int alGetBufferi(@NativeType("ALuint") int var0, @NativeType("ALenum") int var1) {
      MemoryStack var2 = MemoryStack.stackGet();
      int var3 = var2.getPointer();

      try {
         IntBuffer var4 = var2.callocInt(1);
         nalGetBufferi(var0, var1, MemoryUtil.memAddress(var4));
         return var4.get(0);
      } finally {
         var2.setPointer(var3);
      }
   }

   public static void nalBufferData(int var0, int var1, long var2, int var4, int var5) {
      long var6 = AL.getICD().alBufferData;
      JNI.invokePV(var0, var1, var2, var4, var5, var6);
   }

   @NativeType("ALvoid")
   public static void alBufferData(
      @NativeType("ALuint") int var0, @NativeType("ALenum") int var1, @NativeType("ALvoid const *") ByteBuffer var2, @NativeType("ALsizei") int var3
   ) {
      nalBufferData(var0, var1, MemoryUtil.memAddress(var2), var2.remaining(), var3);
   }

   @NativeType("ALvoid")
   public static void alBufferData(
      @NativeType("ALuint") int var0, @NativeType("ALenum") int var1, @NativeType("ALvoid const *") ShortBuffer var2, @NativeType("ALsizei") int var3
   ) {
      nalBufferData(var0, var1, MemoryUtil.memAddress(var2), var2.remaining() << 1, var3);
   }

   @NativeType("ALvoid")
   public static void alBufferData(
      @NativeType("ALuint") int var0, @NativeType("ALenum") int var1, @NativeType("ALvoid const *") IntBuffer var2, @NativeType("ALsizei") int var3
   ) {
      nalBufferData(var0, var1, MemoryUtil.memAddress(var2), var2.remaining() << 2, var3);
   }

   @NativeType("ALvoid")
   public static void alBufferData(
      @NativeType("ALuint") int var0, @NativeType("ALenum") int var1, @NativeType("ALvoid const *") FloatBuffer var2, @NativeType("ALsizei") int var3
   ) {
      nalBufferData(var0, var1, MemoryUtil.memAddress(var2), var2.remaining() << 2, var3);
   }

   public static int nalGetEnumValue(long var0) {
      long var2 = AL.getICD().alGetEnumValue;
      return JNI.invokePI(var0, var2);
   }

   @NativeType("ALuint")
   public static int alGetEnumValue(@NativeType("ALchar const *") ByteBuffer var0) {
      if (Checks.CHECKS) {
         Checks.checkNT1(var0);
      }

      return nalGetEnumValue(MemoryUtil.memAddress(var0));
   }

   @NativeType("ALuint")
   public static int alGetEnumValue(@NativeType("ALchar const *") CharSequence var0) {
      MemoryStack var1 = MemoryStack.stackGet();
      int var2 = var1.getPointer();

      try {
         var1.nASCII(var0, true);
         long var3 = var1.getPointerAddress();
         return nalGetEnumValue(var3);
      } finally {
         var1.setPointer(var2);
      }
   }

   public static long nalGetProcAddress(long var0) {
      long var2 = AL.getICD().alGetProcAddress;
      return JNI.invokePP(var0, var2);
   }

   @NativeType("void *")
   public static long alGetProcAddress(@NativeType("ALchar const *") ByteBuffer var0) {
      if (Checks.CHECKS) {
         Checks.checkNT1(var0);
      }

      return nalGetProcAddress(MemoryUtil.memAddress(var0));
   }

   @NativeType("void *")
   public static long alGetProcAddress(@NativeType("ALchar const *") CharSequence var0) {
      MemoryStack var1 = MemoryStack.stackGet();
      int var2 = var1.getPointer();

      try {
         var1.nASCII(var0, true);
         long var3 = var1.getPointerAddress();
         return nalGetProcAddress(var3);
      } finally {
         var1.setPointer(var2);
      }
   }

   public static boolean nalIsExtensionPresent(long var0) {
      long var2 = AL.getICD().alIsExtensionPresent;
      return JNI.invokePZ(var0, var2);
   }

   @NativeType("ALCboolean")
   public static boolean alIsExtensionPresent(@NativeType("ALchar const *") ByteBuffer var0) {
      if (Checks.CHECKS) {
         Checks.checkNT1(var0);
      }

      return nalIsExtensionPresent(MemoryUtil.memAddress(var0));
   }

   @NativeType("ALCboolean")
   public static boolean alIsExtensionPresent(@NativeType("ALchar const *") CharSequence var0) {
      MemoryStack var1 = MemoryStack.stackGet();
      int var2 = var1.getPointer();

      try {
         var1.nASCII(var0, true);
         long var3 = var1.getPointerAddress();
         return nalIsExtensionPresent(var3);
      } finally {
         var1.setPointer(var2);
      }
   }

   @NativeType("ALvoid")
   public static void alGetIntegerv(@NativeType("ALenum") int var0, @NativeType("ALint *") int[] var1) {
      long var2 = AL.getICD().alGetIntegerv;
      if (Checks.CHECKS) {
         Checks.check(var1, 1);
      }

      JNI.invokePV(var0, var1, var2);
   }

   @NativeType("ALvoid")
   public static void alGetFloatv(@NativeType("ALenum") int var0, @NativeType("ALfloat *") float[] var1) {
      long var2 = AL.getICD().alGetFloatv;
      if (Checks.CHECKS) {
         Checks.check(var1, 1);
      }

      JNI.invokePV(var0, var1, var2);
   }

   @NativeType("ALvoid")
   public static void alGetDoublev(@NativeType("ALenum") int var0, @NativeType("ALdouble *") double[] var1) {
      long var2 = AL.getICD().alGetDoublev;
      if (Checks.CHECKS) {
         Checks.check(var1, 1);
      }

      JNI.invokePV(var0, var1, var2);
   }

   @NativeType("ALvoid")
   public static void alListenerfv(@NativeType("ALenum") int var0, @NativeType("ALfloat const *") float[] var1) {
      long var2 = AL.getICD().alListenerfv;
      if (Checks.CHECKS) {
         Checks.check(var1, 1);
      }

      JNI.invokePV(var0, var1, var2);
   }

   @NativeType("ALvoid")
   public static void alGetListenerf(@NativeType("ALenum") int var0, @NativeType("ALfloat *") float[] var1) {
      long var2 = AL.getICD().alGetListenerf;
      if (Checks.CHECKS) {
         Checks.check(var1, 1);
      }

      JNI.invokePV(var0, var1, var2);
   }

   @NativeType("ALvoid")
   public static void alGetListeneri(@NativeType("ALenum") int var0, @NativeType("ALint *") int[] var1) {
      long var2 = AL.getICD().alGetListeneri;
      if (Checks.CHECKS) {
         Checks.check(var1, 1);
      }

      JNI.invokePV(var0, var1, var2);
   }

   @NativeType("ALvoid")
   public static void alGetListener3f(
      @NativeType("ALenum") int var0, @NativeType("ALfloat *") float[] var1, @NativeType("ALfloat *") float[] var2, @NativeType("ALfloat *") float[] var3
   ) {
      long var4 = AL.getICD().alGetListener3f;
      if (Checks.CHECKS) {
         Checks.check(var1, 1);
         Checks.check(var2, 1);
         Checks.check(var3, 1);
      }

      JNI.invokePPPV(var0, var1, var2, var3, var4);
   }

   @NativeType("ALvoid")
   public static void alGetListenerfv(@NativeType("ALenum") int var0, @NativeType("ALfloat *") float[] var1) {
      long var2 = AL.getICD().alGetListenerfv;
      if (Checks.CHECKS) {
         Checks.check(var1, 1);
      }

      JNI.invokePV(var0, var1, var2);
   }

   @NativeType("ALvoid")
   public static void alGenSources(@NativeType("ALuint *") int[] var0) {
      long var1 = AL.getICD().alGenSources;
      JNI.invokePV(var0.length, var0, var1);
   }

   @NativeType("ALvoid")
   public static void alDeleteSources(@NativeType("ALuint *") int[] var0) {
      long var1 = AL.getICD().alDeleteSources;
      JNI.invokePV(var0.length, var0, var1);
   }

   @NativeType("ALvoid")
   public static void alSourcefv(@NativeType("ALuint") int var0, @NativeType("ALenum") int var1, @NativeType("ALfloat const *") float[] var2) {
      long var3 = AL.getICD().alSourcefv;
      if (Checks.CHECKS) {
         Checks.check(var2, 1);
      }

      JNI.invokePV(var0, var1, var2, var3);
   }

   @NativeType("ALvoid")
   public static void alGetSourcef(@NativeType("ALuint") int var0, @NativeType("ALenum") int var1, @NativeType("ALfloat *") float[] var2) {
      long var3 = AL.getICD().alGetSourcef;
      if (Checks.CHECKS) {
         Checks.check(var2, 1);
      }

      JNI.invokePV(var0, var1, var2, var3);
   }

   @NativeType("ALvoid")
   public static void alGetSource3f(
      @NativeType("ALuint") int var0,
      @NativeType("ALenum") int var1,
      @NativeType("ALfloat *") float[] var2,
      @NativeType("ALfloat *") float[] var3,
      @NativeType("ALfloat *") float[] var4
   ) {
      long var5 = AL.getICD().alGetSource3f;
      if (Checks.CHECKS) {
         Checks.check(var2, 1);
         Checks.check(var3, 1);
         Checks.check(var4, 1);
      }

      JNI.invokePPPV(var0, var1, var2, var3, var4, var5);
   }

   @NativeType("ALvoid")
   public static void alGetSourcefv(@NativeType("ALuint") int var0, @NativeType("ALenum") int var1, @NativeType("ALfloat *") float[] var2) {
      long var3 = AL.getICD().alGetSourcefv;
      if (Checks.CHECKS) {
         Checks.check(var2, 1);
      }

      JNI.invokePV(var0, var1, var2, var3);
   }

   @NativeType("ALvoid")
   public static void alGetSourcei(@NativeType("ALuint") int var0, @NativeType("ALenum") int var1, @NativeType("ALint *") int[] var2) {
      long var3 = AL.getICD().alGetSourcei;
      if (Checks.CHECKS) {
         Checks.check(var2, 1);
      }

      JNI.invokePV(var0, var1, var2, var3);
   }

   @NativeType("ALvoid")
   public static void alGetSourceiv(@NativeType("ALuint") int var0, @NativeType("ALenum") int var1, @NativeType("ALint *") int[] var2) {
      long var3 = AL.getICD().alGetSourceiv;
      if (Checks.CHECKS) {
         Checks.check(var2, 1);
      }

      JNI.invokePV(var0, var1, var2, var3);
   }

   @NativeType("ALvoid")
   public static void alSourceQueueBuffers(@NativeType("ALuint") int var0, @NativeType("ALuint *") int[] var1) {
      long var2 = AL.getICD().alSourceQueueBuffers;
      JNI.invokePV(var0, var1.length, var1, var2);
   }

   @NativeType("ALvoid")
   public static void alSourceUnqueueBuffers(@NativeType("ALuint") int var0, @NativeType("ALuint *") int[] var1) {
      long var2 = AL.getICD().alSourceUnqueueBuffers;
      JNI.invokePV(var0, var1.length, var1, var2);
   }

   @NativeType("ALvoid")
   public static void alSourcePlayv(@NativeType("ALuint const *") int[] var0) {
      long var1 = AL.getICD().alSourcePlayv;
      JNI.invokePV(var0.length, var0, var1);
   }

   @NativeType("ALvoid")
   public static void alSourcePausev(@NativeType("ALuint const *") int[] var0) {
      long var1 = AL.getICD().alSourcePausev;
      JNI.invokePV(var0.length, var0, var1);
   }

   @NativeType("ALvoid")
   public static void alSourceStopv(@NativeType("ALuint const *") int[] var0) {
      long var1 = AL.getICD().alSourceStopv;
      JNI.invokePV(var0.length, var0, var1);
   }

   @NativeType("ALvoid")
   public static void alSourceRewindv(@NativeType("ALuint const *") int[] var0) {
      long var1 = AL.getICD().alSourceRewindv;
      JNI.invokePV(var0.length, var0, var1);
   }

   @NativeType("ALvoid")
   public static void alGenBuffers(@NativeType("ALuint *") int[] var0) {
      long var1 = AL.getICD().alGenBuffers;
      JNI.invokePV(var0.length, var0, var1);
   }

   @NativeType("ALvoid")
   public static void alDeleteBuffers(@NativeType("ALuint const *") int[] var0) {
      long var1 = AL.getICD().alDeleteBuffers;
      JNI.invokePV(var0.length, var0, var1);
   }

   @NativeType("ALvoid")
   public static void alGetBufferf(@NativeType("ALuint") int var0, @NativeType("ALenum") int var1, @NativeType("ALfloat *") float[] var2) {
      long var3 = AL.getICD().alGetBufferf;
      if (Checks.CHECKS) {
         Checks.check(var2, 1);
      }

      JNI.invokePV(var0, var1, var2, var3);
   }

   @NativeType("ALvoid")
   public static void alGetBufferi(@NativeType("ALuint") int var0, @NativeType("ALenum") int var1, @NativeType("ALint *") int[] var2) {
      long var3 = AL.getICD().alGetBufferi;
      if (Checks.CHECKS) {
         Checks.check(var2, 1);
      }

      JNI.invokePV(var0, var1, var2, var3);
   }

   @NativeType("ALvoid")
   public static void alBufferData(
      @NativeType("ALuint") int var0, @NativeType("ALenum") int var1, @NativeType("ALvoid const *") short[] var2, @NativeType("ALsizei") int var3
   ) {
      long var4 = AL.getICD().alBufferData;
      JNI.invokePV(var0, var1, var2, var2.length << 1, var3, var4);
   }

   @NativeType("ALvoid")
   public static void alBufferData(
      @NativeType("ALuint") int var0, @NativeType("ALenum") int var1, @NativeType("ALvoid const *") int[] var2, @NativeType("ALsizei") int var3
   ) {
      long var4 = AL.getICD().alBufferData;
      JNI.invokePV(var0, var1, var2, var2.length << 2, var3, var4);
   }

   @NativeType("ALvoid")
   public static void alBufferData(
      @NativeType("ALuint") int var0, @NativeType("ALenum") int var1, @NativeType("ALvoid const *") float[] var2, @NativeType("ALsizei") int var3
   ) {
      long var4 = AL.getICD().alBufferData;
      JNI.invokePV(var0, var1, var2, var2.length << 2, var3, var4);
   }
}
