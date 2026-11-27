package org.lwjgl.util;

import java.io.BufferedOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.LineNumberReader;
import java.util.HashMap;
import java.util.StringTokenizer;

public class k {
   private byte[] bBn;
   private static final int bBo = 0;
   private static final int bBp = 1;
   private static final int bBq = 2;
   private static final int bBr = 3;
   private static int[] bBs = new int[4];

   private k() {
   }

   public static org.lwjgl.util.k jW(String var0) throws IOException {
      return o(new FileInputStream(var0));
   }

   public static org.lwjgl.util.k o(InputStream var0) {
      org.lwjgl.util.k var1 = new org.lwjgl.util.k();
      var1.p(var0);
      return var1;
   }

   public int Ee() {
      return bBs[1];
   }

   public int Ef() {
      return bBs[0];
   }

   public byte[] aTJ() {
      return this.bBn;
   }

   private void p(InputStream var1) {
      try {
         LineNumberReader var2 = new LineNumberReader(new InputStreamReader(var1));
         HashMap var3 = new HashMap();
         bBs = jX(a(var2));

         for (int var4 = 0; var4 < bBs[2]; var4++) {
            Object[] var5 = jY(a(var2));
            var3.put((String)var5[0], (Integer)var5[1]);
         }

         this.bBn = new byte[bBs[0] * bBs[1] * 4];

         for (int var7 = 0; var7 < bBs[1]; var7++) {
            this.a(a(var2), bBs, var3, var7);
         }
      } catch (Exception var6) {
         var6.printStackTrace();
         throw new IllegalArgumentException("Unable to parse XPM File");
      }
   }

   private static String a(LineNumberReader var0) throws IOException {
      String var1;
      do {
         var1 = var0.readLine();
      } while (!var1.startsWith("\""));

      return var1.substring(1, var1.lastIndexOf(34));
   }

   private static int[] jX(String var0) {
      StringTokenizer var1 = new StringTokenizer(var0);
      return new int[]{
         Integer.parseInt(var1.nextToken()), Integer.parseInt(var1.nextToken()), Integer.parseInt(var1.nextToken()), Integer.parseInt(var1.nextToken())
      };
   }

   private static Object[] jY(String var0) {
      String var1 = var0.substring(0, bBs[3]);
      String var2 = var0.substring(bBs[3] + 4);
      return new Object[]{var1, Integer.parseInt(var2, 16)};
   }

   private void a(String var1, int[] var2, HashMap<String, Integer> var3, int var4) {
      int var5 = var4 * 4 * var2[0];

      for (int var6 = 0; var6 < var2[0]; var6++) {
         String var7 = var1.substring(var6 * var2[3], var6 * var2[3] + var2[3]);
         int var8 = (Integer)var3.get(var7);
         this.bBn[var5 + var6 * 4] = (byte)((var8 & 0xFF0000) >> 16);
         this.bBn[var5 + var6 * 4 + 1] = (byte)((var8 & 0xFF00) >> 8);
         this.bBn[var5 + var6 * 4 + 2] = (byte)(var8 & 0xFF);
         this.bBn[var5 + var6 * 4 + 3] = -1;
      }
   }

   public static void main(String[] var0) {
      if (var0.length != 1) {
         System.out.println("usage:\nXPMFile <file>");
      }

      try {
         String var1 = var0[0].substring(0, var0[0].indexOf(".")) + ".raw";
         org.lwjgl.util.k var2 = jW(var0[0]);
         BufferedOutputStream var3 = new BufferedOutputStream(new FileOutputStream(var1));
         var3.write(var2.aTJ());
         var3.close();
      } catch (Exception var4) {
         var4.printStackTrace();
      }
   }
}
