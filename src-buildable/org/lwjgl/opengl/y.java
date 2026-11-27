package org.lwjgl.opengl;

import java.nio.IntBuffer;
import org.lwjgl.BufferUtils;

public final class y {
   private static final int bzt = 8304;
   private static final int bzu = 8305;
   private static final int bzv = 8306;
   private static final int bzw = 8307;
   private static final int bzx = 8308;
   private static final int bzy = 8309;
   private static final int bzz = 8310;
   private static final int bzA = 8312;
   private static final int bzB = 8313;
   private static final int bzC = 8314;
   private static final int bzD = 8311;
   static final int bzE = 8315;
   static final int bzF = 8316;
   static final int bzG = 8317;
   static final int bzH = 8318;
   static final int bzI = 8319;
   static final int bzJ = 8320;
   static final int bzK = 8321;
   static final int bzL = 8322;
   static final int bzM = 8323;
   static final int bzN = 8324;
   static final int bzO = 8325;
   static final int bzP = 8326;
   private static final int bzQ = 8352;
   private static final int bzR = 8353;
   private static final int bzS = 8354;
   private static final int bzT = 8355;
   private static final int bzU = 8356;
   private static final int bzV = 8357;
   private static final int bzW = 8358;
   static final int bzX = 8359;
   public static final int bzY = 8313;
   public static final int bzZ = 8314;
   public static final int bAa = 8354;
   public static final int bAb = 8312;
   IntBuffer bAc;
   IntBuffer bAd;

   public y(boolean var1, boolean var2, boolean var3, boolean var4, int var5, int var6) {
      if (var1 && var2) {
         throw new IllegalArgumentException("A RenderTexture can't be both RGB and RGBA.");
      }

      if (var6 < 0) {
         throw new IllegalArgumentException("The mipmap levels can't be negative.");
      }

      if (var4 && var5 != 8354) {
         throw new IllegalArgumentException("When the RenderTexture is rectangle the target must be RENDER_TEXTURE_RECTANGLE.");
      }

      this.bAc = BufferUtils.createIntBuffer(4);
      this.bAd = BufferUtils.createIntBuffer(8);
      if (var1) {
         this.bAc.put(var4 ? 8352 : 8304);
         this.bAc.put(1);
         this.bAd.put(8306);
         this.bAd.put(8309);
      } else if (var2) {
         this.bAc.put(var4 ? 8353 : 8305);
         this.bAc.put(1);
         this.bAd.put(8306);
         this.bAd.put(8310);
      }

      if (var3) {
         this.bAc.put(var4 ? 8356 : 8355);
         this.bAc.put(1);
         this.bAd.put(8357);
         this.bAd.put(8358);
      }

      this.bAd.put(8307);
      this.bAd.put(var5);
      if (var6 != 0) {
         this.bAd.put(8308);
         this.bAd.put(var6);
      }

      this.bAc.flip();
      this.bAd.flip();
   }
}
