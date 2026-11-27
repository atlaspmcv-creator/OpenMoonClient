package org.lwjgl.util;

import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;
import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import org.lwjgl.system.APIUtil;

public class j {
   public final ByteBuffer bBj;
   public final int bBk;
   public final int bBl;

   private j(ByteBuffer var1, int var2, int var3) {
      this.bBj = var1;
      this.bBk = var2;
      this.bBl = var3;
   }

   public void Ev() {
      this.bBj.clear();
   }

   public static j b(URL var0) {
      try {
         return a(AudioSystem.getAudioInputStream(var0));
      } catch (Exception var2) {
         APIUtil.apiLog("Unable to create from: " + var0 + ", " + var2.getMessage());
         return null;
      }
   }

   public static j jV(String var0) {
      return b(Thread.currentThread().getContextClassLoader().getResource(var0));
   }

   public static j n(InputStream var0) {
      try {
         return a(AudioSystem.getAudioInputStream(var0));
      } catch (Exception var2) {
         APIUtil.apiLog("Unable to create from inputstream, " + var2.getMessage());
         return null;
      }
   }

   public static j f(byte[] var0) {
      try {
         return a(AudioSystem.getAudioInputStream(new BufferedInputStream(new ByteArrayInputStream(var0))));
      } catch (Exception var2) {
         APIUtil.apiLog("Unable to create from byte array, " + var2.getMessage());
         return null;
      }
   }

   public static j g(ByteBuffer var0) {
      try {
         byte[] var1 = null;
         if (var0.hasArray()) {
            var1 = var0.array();
         } else {
            var1 = new byte[var0.capacity()];
            var0.get(var1);
         }

         return f(var1);
      } catch (Exception var2) {
         APIUtil.apiLog("Unable to create from ByteBuffer, " + var2.getMessage());
         return null;
      }
   }

   public static j a(AudioInputStream var0) {
      AudioFormat var1 = var0.getFormat();
      short var2 = 0;
      if (var1.getChannels() == 1) {
         if (var1.getSampleSizeInBits() == 8) {
            var2 = 4352;
         } else if (var1.getSampleSizeInBits() == 16) {
            var2 = 4353;
         } else {
            assert false : "Illegal sample size";
         }
      } else if (var1.getChannels() == 2) {
         if (var1.getSampleSizeInBits() == 8) {
            var2 = 4354;
         } else if (var1.getSampleSizeInBits() == 16) {
            var2 = 4355;
         } else {
            assert false : "Illegal sample size";
         }
      } else {
         assert false : "Only mono or stereo is supported";
      }

      ByteBuffer var3 = null;

      try {
         int var4 = var0.available();
         if (var4 <= 0) {
            var4 = var0.getFormat().getChannels() * (int)var0.getFrameLength() * var0.getFormat().getSampleSizeInBits() / 8;
         }

         byte[] var5 = new byte[var0.available()];
         int var6 = 0;
         int var7 = 0;

         while ((var6 = var0.read(var5, var7, var5.length - var7)) != -1 && var7 < var5.length) {
            var7 += var6;
         }

         var3 = a(var5, var1.getSampleSizeInBits() == 16, var1.isBigEndian() ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
      } catch (IOException var9) {
         return null;
      }

      j var12 = new j(var3, var2, (int)var1.getSampleRate());

      try {
         var0.close();
      } catch (IOException var8) {
      }

      return var12;
   }

   private static ByteBuffer a(byte[] var0, boolean var1, ByteOrder var2) {
      ByteBuffer var3 = ByteBuffer.allocateDirect(var0.length);
      var3.order(ByteOrder.nativeOrder());
      ByteBuffer var4 = ByteBuffer.wrap(var0);
      var4.order(var2);
      if (var1) {
         ShortBuffer var5 = var3.asShortBuffer();
         ShortBuffer var6 = var4.asShortBuffer();

         while (var6.hasRemaining()) {
            var5.put(var6.get());
         }
      } else {
         while (var4.hasRemaining()) {
            var3.put(var4.get());
         }
      }

      var3.rewind();
      return var3;
   }
}
