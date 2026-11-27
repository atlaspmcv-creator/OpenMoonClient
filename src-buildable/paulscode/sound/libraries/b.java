package paulscode.sound.libraries;

import java.net.URL;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import javax.sound.sampled.AudioFormat;
import org.lwjgl.BufferUtils;
import org.lwjgl.openal.AL;
import org.lwjgl.openal.AL10;
import paulscode.sound.Channel;
import paulscode.sound.FilenameURL;
import paulscode.sound.ICodec;
import paulscode.sound.Library;
import paulscode.sound.ListenerData;
import paulscode.sound.SoundBuffer;
import paulscode.sound.SoundSystemConfig;
import paulscode.sound.SoundSystemException;
import paulscode.sound.Source;

public class b extends Library {
   private static final boolean bGy = false;
   private static final boolean bGz = true;
   private static final boolean bGA = false;
   private FloatBuffer bGB = null;
   private FloatBuffer bGC = null;
   private FloatBuffer bGD = null;
   private HashMap<String, IntBuffer> bGE = null;
   private static boolean bGF = true;

   public b() throws SoundSystemException {
      this.bGE = new HashMap<>();
      this.reverseByteOrder = true;
   }

   public void init() throws SoundSystemException {
      boolean var1 = false;

      try {
         AL.create();
         var1 = this.aUq();
      } catch (org.lwjgl.b var5) {
         this.errorMessage("Unable to initialize OpenAL.  Probable cause: OpenAL not supported.");
         this.printStackTrace(var5);
         throw new b.a(var5.getMessage(), 101);
      }

      if (var1) {
         this.importantMessage("OpenAL did not initialize properly!");
      } else {
         this.message("OpenAL initialized.");
      }

      this.bGB = BufferUtils.createFloatBuffer(3).put(new float[]{this.listener.position.x, this.listener.position.y, this.listener.position.z});
      this.bGC = BufferUtils.createFloatBuffer(6)
         .put(new float[]{this.listener.lookAt.x, this.listener.lookAt.y, this.listener.lookAt.z, this.listener.up.x, this.listener.up.y, this.listener.up.z});
      this.bGD = BufferUtils.createFloatBuffer(3).put(new float[]{0.0F, 0.0F, 0.0F});
      this.bGB.flip();
      this.bGC.flip();
      this.bGD.flip();
      AL10.alListener(4100, this.bGB);
      var1 = this.aUq() || var1;
      AL10.alListener(4111, this.bGC);
      var1 = this.aUq() || var1;
      AL10.alListener(4102, this.bGD);
      var1 = this.aUq() || var1;
      AL10.alDopplerFactor(SoundSystemConfig.getDopplerFactor());
      var1 = this.aUq() || var1;
      AL10.alDopplerVelocity(SoundSystemConfig.getDopplerVelocity());
      var1 = this.aUq() || var1;
      if (var1) {
         this.importantMessage("OpenAL did not initialize properly!");
         throw new b.a("Problem encountered while loading OpenAL or creating the listener.  Probable cause:  OpenAL not supported", 101);
      }

      super.init();
      paulscode.sound.libraries.a var2 = (paulscode.sound.libraries.a)this.normalChannels.get(1);

      try {
         AL10.alSourcef(var2.bGu.get(0), 4099, 1.0F);
         if (this.aUq()) {
            i(true, false);
            throw new b.a("OpenAL: AL_PITCH not supported.", 108);
         }

         i(true, true);
      } catch (Exception var4) {
         i(true, false);
         throw new b.a("OpenAL: AL_PITCH not supported.", 108);
      }
   }

   public static boolean aUr() {
      if (AL.isCreated()) {
         return true;
      }

      try {
         AL.create();
      } catch (Exception var2) {
         return false;
      }

      try {
         AL.destroy();
      } catch (Exception var1) {
      }

      return true;
   }

   protected Channel createChannel(int var1) {
      IntBuffer var3 = BufferUtils.createIntBuffer(1);

      try {
         AL10.alGenSources(var3);
      } catch (Exception var5) {
         AL10.alGetError();
         return null;
      }

      return AL10.alGetError() != 0 ? null : new paulscode.sound.libraries.a(var1, var3);
   }

   public void cleanup() {
      super.cleanup();

      for (String var3 : this.bufferMap.keySet()) {
         IntBuffer var4 = this.bGE.get(var3);
         if (var4 != null) {
            AL10.alDeleteBuffers(var4);
            this.aUq();
            var4.clear();
         }
      }

      this.bufferMap.clear();
      AL.destroy();
      this.bufferMap = null;
      this.bGB = null;
      this.bGC = null;
      this.bGD = null;
   }

   public boolean loadSound(FilenameURL var1) {
      if (this.bufferMap == null) {
         this.bufferMap = new HashMap();
         this.importantMessage("Buffer Map was null in method 'loadSound'");
      }

      if (this.bGE == null) {
         this.bGE = new HashMap<>();
         this.importantMessage("Open AL Buffer Map was null in method'loadSound'");
      }

      if (this.errorCheck(var1 == null, "Filename/URL not specified in method 'loadSound'")) {
         return false;
      }

      if (this.bufferMap.get(var1.getFilename()) != null) {
         return true;
      }

      ICodec var2 = SoundSystemConfig.getCodec(var1.getFilename());
      if (this.errorCheck(var2 == null, "No codec found for file '" + var1.getFilename() + "' in method 'loadSound'")) {
         return false;
      }

      var2.reverseByteOrder(true);
      URL var3 = var1.getURL();
      if (this.errorCheck(var3 == null, "Unable to open file '" + var1.getFilename() + "' in method 'loadSound'")) {
         return false;
      }

      var2.initialize(var3);
      SoundBuffer var4 = var2.readAll();
      var2.cleanup();
      Object var8 = null;
      if (this.errorCheck(var4 == null, "Sound buffer null in method 'loadSound'")) {
         return false;
      }

      this.bufferMap.put(var1.getFilename(), var4);
      AudioFormat var5 = var4.audioFormat;
      short var6 = 0;
      if (var5.getChannels() == 1) {
         if (var5.getSampleSizeInBits() == 8) {
            var6 = 4352;
         } else {
            if (var5.getSampleSizeInBits() != 16) {
               this.errorMessage("Illegal sample size in method 'loadSound'");
               return false;
            }

            var6 = 4353;
         }
      } else {
         if (var5.getChannels() != 2) {
            this.errorMessage("File neither mono nor stereo in method 'loadSound'");
            return false;
         }

         if (var5.getSampleSizeInBits() == 8) {
            var6 = 4354;
         } else {
            if (var5.getSampleSizeInBits() != 16) {
               this.errorMessage("Illegal sample size in method 'loadSound'");
               return false;
            }

            var6 = 4355;
         }
      }

      IntBuffer var7 = BufferUtils.createIntBuffer(1);
      AL10.alGenBuffers(var7);
      if (this.errorCheck(AL10.alGetError() != 0, "alGenBuffers error when loading " + var1.getFilename())) {
         return false;
      }

      AL10.alBufferData(var7.get(0), var6, BufferUtils.createByteBuffer(var4.audioData.length).put(var4.audioData).flip(), (int)var5.getSampleRate());
      if (this.errorCheck(AL10.alGetError() != 0, "alBufferData error when loading " + var1.getFilename())
         && this.errorCheck(var7 == null, "Sound buffer was not created for " + var1.getFilename())) {
         return false;
      }

      this.bGE.put(var1.getFilename(), var7);
      return true;
   }

   public boolean loadSound(SoundBuffer var1, String var2) {
      if (this.bufferMap == null) {
         this.bufferMap = new HashMap();
         this.importantMessage("Buffer Map was null in method 'loadSound'");
      }

      if (this.bGE == null) {
         this.bGE = new HashMap<>();
         this.importantMessage("Open AL Buffer Map was null in method'loadSound'");
      }

      if (this.errorCheck(var2 == null, "Identifier not specified in method 'loadSound'")) {
         return false;
      }

      if (this.bufferMap.get(var2) != null) {
         return true;
      }

      if (this.errorCheck(var1 == null, "Sound buffer null in method 'loadSound'")) {
         return false;
      }

      this.bufferMap.put(var2, var1);
      AudioFormat var3 = var1.audioFormat;
      short var4 = 0;
      if (var3.getChannels() == 1) {
         if (var3.getSampleSizeInBits() == 8) {
            var4 = 4352;
         } else {
            if (var3.getSampleSizeInBits() != 16) {
               this.errorMessage("Illegal sample size in method 'loadSound'");
               return false;
            }

            var4 = 4353;
         }
      } else {
         if (var3.getChannels() != 2) {
            this.errorMessage("File neither mono nor stereo in method 'loadSound'");
            return false;
         }

         if (var3.getSampleSizeInBits() == 8) {
            var4 = 4354;
         } else {
            if (var3.getSampleSizeInBits() != 16) {
               this.errorMessage("Illegal sample size in method 'loadSound'");
               return false;
            }

            var4 = 4355;
         }
      }

      IntBuffer var5 = BufferUtils.createIntBuffer(1);
      AL10.alGenBuffers(var5);
      if (this.errorCheck(AL10.alGetError() != 0, "alGenBuffers error when saving " + var2)) {
         return false;
      }

      AL10.alBufferData(var5.get(0), var4, BufferUtils.createByteBuffer(var1.audioData.length).put(var1.audioData).flip(), (int)var3.getSampleRate());
      if (this.errorCheck(AL10.alGetError() != 0, "alBufferData error when saving " + var2)
         && this.errorCheck(var5 == null, "Sound buffer was not created for " + var2)) {
         return false;
      }

      this.bGE.put(var2, var5);
      return true;
   }

   public void unloadSound(String var1) {
      this.bGE.remove(var1);
      super.unloadSound(var1);
   }

   public void setMasterVolume(float var1) {
      super.setMasterVolume(var1);
      AL10.alListenerf(4106, var1);
      this.aUq();
   }

   public void newSource(boolean var1, boolean var2, boolean var3, String var4, FilenameURL var5, float var6, float var7, float var8, int var9, float var10) {
      IntBuffer var11 = null;
      if (!var2) {
         var11 = this.bGE.get(var5.getFilename());
         if (var11 == null && !this.loadSound(var5)) {
            this.errorMessage("Source '" + var4 + "' was not created because an error occurred while loading " + var5.getFilename());
            return;
         }

         var11 = this.bGE.get(var5.getFilename());
         if (var11 == null) {
            this.errorMessage("Source '" + var4 + "' was not created because a sound buffer was not found for " + var5.getFilename());
            return;
         }
      }

      SoundBuffer var12 = null;
      if (!var2) {
         var12 = (SoundBuffer)this.bufferMap.get(var5.getFilename());
         if (var12 == null && !this.loadSound(var5)) {
            this.errorMessage("Source '" + var4 + "' was not created because an error occurred while loading " + var5.getFilename());
            return;
         }

         var12 = (SoundBuffer)this.bufferMap.get(var5.getFilename());
         if (var12 == null) {
            this.errorMessage("Source '" + var4 + "' was not created because audio data was not found for " + var5.getFilename());
            return;
         }
      }

      this.sourceMap.put(var4, new c(this.bGB, var11, var1, var2, var3, var4, var5, var12, var6, var7, var8, var9, var10, false));
   }

   public void rawDataStream(AudioFormat var1, boolean var2, String var3, float var4, float var5, float var6, int var7, float var8) {
      this.sourceMap.put(var3, new c(this.bGB, var1, var2, var3, var4, var5, var6, var7, var8));
   }

   public void quickPlay(
      boolean var1, boolean var2, boolean var3, String var4, FilenameURL var5, float var6, float var7, float var8, int var9, float var10, boolean var11
   ) {
      IntBuffer var12 = null;
      if (!var2) {
         var12 = this.bGE.get(var5.getFilename());
         if (var12 == null) {
            this.loadSound(var5);
         }

         var12 = this.bGE.get(var5.getFilename());
         if (var12 == null) {
            this.errorMessage("Sound buffer was not created for " + var5.getFilename());
            return;
         }
      }

      SoundBuffer var13 = null;
      if (!var2) {
         var13 = (SoundBuffer)this.bufferMap.get(var5.getFilename());
         if (var13 == null && !this.loadSound(var5)) {
            this.errorMessage("Source '" + var4 + "' was not created because an error occurred while loading " + var5.getFilename());
            return;
         }

         var13 = (SoundBuffer)this.bufferMap.get(var5.getFilename());
         if (var13 == null) {
            this.errorMessage("Source '" + var4 + "' was not created because audio data was not found for " + var5.getFilename());
            return;
         }
      }

      c var14 = new c(this.bGB, var12, var1, var2, var3, var4, var5, var13, var6, var7, var8, var9, var10, false);
      this.sourceMap.put(var4, var14);
      this.play(var14);
      if (var11) {
         var14.setTemporary(true);
      }
   }

   public void copySources(HashMap<String, Source> var1) {
      if (var1 != null) {
         Set var2 = var1.keySet();
         Iterator var3 = var2.iterator();
         if (this.bufferMap == null) {
            this.bufferMap = new HashMap();
            this.importantMessage("Buffer Map was null in method 'copySources'");
         }

         if (this.bGE == null) {
            this.bGE = new HashMap<>();
            this.importantMessage("Open AL Buffer Map was null in method'copySources'");
         }

         this.sourceMap.clear();

         while (var3.hasNext()) {
            String var4 = (String)var3.next();
            Source var5 = (Source)var1.get(var4);
            if (var5 != null) {
               SoundBuffer var6 = null;
               if (!var5.toStream) {
                  this.loadSound(var5.filenameURL);
                  var6 = (SoundBuffer)this.bufferMap.get(var5.filenameURL.getFilename());
               }

               if (var5.toStream || var6 != null) {
                  this.sourceMap.put(var4, new c(this.bGB, this.bGE.get(var5.filenameURL.getFilename()), var5, var6));
               }
            }
         }
      }
   }

   public void setListenerPosition(float var1, float var2, float var3) {
      super.setListenerPosition(var1, var2, var3);
      this.bGB.put(0, var1);
      this.bGB.put(1, var2);
      this.bGB.put(2, var3);
      AL10.alListener(4100, this.bGB);
      this.aUq();
   }

   public void setListenerAngle(float var1) {
      super.setListenerAngle(var1);
      this.bGC.put(0, this.listener.lookAt.x);
      this.bGC.put(2, this.listener.lookAt.z);
      AL10.alListener(4111, this.bGC);
      this.aUq();
   }

   public void setListenerOrientation(float var1, float var2, float var3, float var4, float var5, float var6) {
      super.setListenerOrientation(var1, var2, var3, var4, var5, var6);
      this.bGC.put(0, var1);
      this.bGC.put(1, var2);
      this.bGC.put(2, var3);
      this.bGC.put(3, var4);
      this.bGC.put(4, var5);
      this.bGC.put(5, var6);
      AL10.alListener(4111, this.bGC);
      this.aUq();
   }

   public void setListenerData(ListenerData var1) {
      super.setListenerData(var1);
      this.bGB.put(0, var1.position.x);
      this.bGB.put(1, var1.position.y);
      this.bGB.put(2, var1.position.z);
      AL10.alListener(4100, this.bGB);
      this.aUq();
      this.bGC.put(0, var1.lookAt.x);
      this.bGC.put(1, var1.lookAt.y);
      this.bGC.put(2, var1.lookAt.z);
      this.bGC.put(3, var1.up.x);
      this.bGC.put(4, var1.up.y);
      this.bGC.put(5, var1.up.z);
      AL10.alListener(4111, this.bGC);
      this.aUq();
      this.bGD.put(0, var1.velocity.x);
      this.bGD.put(1, var1.velocity.y);
      this.bGD.put(2, var1.velocity.z);
      AL10.alListener(4102, this.bGD);
      this.aUq();
   }

   public void setListenerVelocity(float var1, float var2, float var3) {
      super.setListenerVelocity(var1, var2, var3);
      this.bGD.put(0, this.listener.velocity.x);
      this.bGD.put(1, this.listener.velocity.y);
      this.bGD.put(2, this.listener.velocity.z);
      AL10.alListener(4102, this.bGD);
   }

   public void dopplerChanged() {
      super.dopplerChanged();
      AL10.alDopplerFactor(SoundSystemConfig.getDopplerFactor());
      this.aUq();
      AL10.alDopplerVelocity(SoundSystemConfig.getDopplerVelocity());
      this.aUq();
   }

   private boolean aUq() {
      switch (AL10.alGetError()) {
         case 0:
            return false;
         case 40961:
            this.errorMessage("Invalid name parameter.");
            return true;
         case 40962:
            this.errorMessage("Invalid parameter.");
            return true;
         case 40963:
            this.errorMessage("Invalid enumerated parameter value.");
            return true;
         case 40964:
            this.errorMessage("Illegal call.");
            return true;
         case 40965:
            this.errorMessage("Unable to allocate memory.");
            return true;
         default:
            this.errorMessage("An unrecognized error occurred.");
            return true;
      }
   }

   public static boolean aUs() {
      return i(false, false);
   }

   private static synchronized boolean i(boolean var0, boolean var1) {
      if (var0) {
         bGF = var1;
      }

      return bGF;
   }

   public static String apq() {
      return "LWJGL OpenAL";
   }

   public static String aaq() {
      return "The LWJGL binding of OpenAL.  For more information, see http://www.lwjgl.org";
   }

   public String getClassName() {
      return "LibraryLWJGLOpenAL";
   }

   public static class a extends SoundSystemException {
      private static final long serialVersionUID = -7502452059037798035L;
      public static final int bGG = 101;
      public static final int bGH = 102;
      public static final int bGI = 103;
      public static final int bGJ = 104;
      public static final int bGK = 105;
      public static final int bGL = 106;
      public static final int bGM = 107;
      public static final int bGN = 108;

      public a(String var1) {
         super(var1);
      }

      public a(String var1, int var2) {
         super(var1, var2);
      }
   }
}
