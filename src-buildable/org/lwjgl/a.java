package org.lwjgl;

import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.DoubleBuffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.nio.LongBuffer;
import java.nio.ShortBuffer;

public class a {
   private a() {
   }

   public static void aj(long var0) {
      if (c.buO && var0 == 0L) {
         throw new IllegalStateException("Function is not supported");
      }
   }

   public static void b(ByteBuffer var0) {
      if (c.buO && var0.get(var0.limit() - 1) != 0) {
         throw new IllegalArgumentException("Missing null termination");
      }
   }

   public static void a(ByteBuffer var0, int var1) {
      if (c.buO) {
         int var2 = 0;

         for (int var3 = var0.position(); var3 < var0.limit(); var3++) {
            if (var0.get(var3) == 0) {
               var2++;
            }
         }

         if (var2 < var1) {
            throw new IllegalArgumentException("Missing null termination");
         }
      }
   }

   public static void e(IntBuffer var0) {
      if (c.buO && var0.get(var0.limit() - 1) != 0) {
         throw new IllegalArgumentException("Missing null termination");
      }
   }

   public static void a(LongBuffer var0) {
      if (c.buO && var0.get(var0.limit() - 1) != 0L) {
         throw new IllegalArgumentException("Missing null termination");
      }
   }

   public static void a(PointerBuffer var0) {
      if (c.buO && var0.get(var0.limit() - 1) != 0L) {
         throw new IllegalArgumentException("Missing null termination");
      }
   }

   public static void H(Object var0) {
      if (c.buO && var0 == null) {
         throw new IllegalArgumentException("Null argument");
      }
   }

   public static void c(ByteBuffer var0) {
      if (c.buO && !var0.isDirect()) {
         throw new IllegalArgumentException("ByteBuffer is not direct");
      }
   }

   public static void a(ShortBuffer var0) {
      if (c.buO && !var0.isDirect()) {
         throw new IllegalArgumentException("ShortBuffer is not direct");
      }
   }

   public static void f(IntBuffer var0) {
      if (c.buO && !var0.isDirect()) {
         throw new IllegalArgumentException("IntBuffer is not direct");
      }
   }

   public static void b(LongBuffer var0) {
      if (c.buO && !var0.isDirect()) {
         throw new IllegalArgumentException("LongBuffer is not direct");
      }
   }

   public static void c(FloatBuffer var0) {
      if (c.buO && !var0.isDirect()) {
         throw new IllegalArgumentException("FloatBuffer is not direct");
      }
   }

   public static void a(DoubleBuffer var0) {
      if (c.buO && !var0.isDirect()) {
         throw new IllegalArgumentException("DoubleBuffer is not direct");
      }
   }

   public static void b(PointerBuffer var0) {
   }

   public static void d(Object[] var0) {
      if (c.buO && (var0 == null || var0.length == 0)) {
         throw new IllegalArgumentException("Invalid array");
      }
   }

   private static void a(Buffer var0, int var1) {
      throw new IllegalArgumentException(
         "Number of remaining buffer elements is "
            + var0.remaining()
            + ", must be at least "
            + var1
            + ". Because at most "
            + var1
            + " elements can be returned, a buffer with at least "
            + var1
            + " elements is required, regardless of actual returned element count"
      );
   }

   private static void a(PointerBuffer var0, int var1) {
      throw new IllegalArgumentException("Number of remaining pointer buffer elements is " + var0.remaining() + ", must be at least " + var1);
   }

   private static void a(Object[] var0, int var1) {
      throw new IllegalArgumentException("Number of array elements is " + var0.length + ", must be at least " + var1);
   }

   private static void a(long[] var0, int var1) {
      throw new IllegalArgumentException("Number of array elements is " + var0.length + ", must be at least " + var1);
   }

   public static void b(Buffer var0, int var1) {
      if (c.buO && var0.remaining() < var1) {
         a(var0, var1);
      }
   }

   public static int c(Buffer var0, int var1) {
      byte var2;
      if (var0 instanceof ByteBuffer) {
         b((ByteBuffer)var0, var1);
         var2 = 0;
      } else if (var0 instanceof ShortBuffer) {
         a((ShortBuffer)var0, var1);
         var2 = 1;
      } else if (var0 instanceof IntBuffer) {
         a((IntBuffer)var0, var1);
         var2 = 2;
      } else if (var0 instanceof LongBuffer) {
         a((LongBuffer)var0, var1);
         var2 = 4;
      } else if (var0 instanceof FloatBuffer) {
         a((FloatBuffer)var0, var1);
         var2 = 2;
      } else {
         if (!(var0 instanceof DoubleBuffer)) {
            throw new IllegalArgumentException("Unsupported Buffer type specified: " + var0.getClass());
         }

         a((DoubleBuffer)var0, var1);
         var2 = 4;
      }

      return var0.position() << var2;
   }

   public static void b(ByteBuffer var0, int var1) {
      if (c.buO) {
         b((Buffer)var0, var1);
         c(var0);
      }
   }

   public static void a(ShortBuffer var0, int var1) {
      if (c.buO) {
         b(var0, var1);
         a(var0);
      }
   }

   public static void a(IntBuffer var0, int var1) {
      if (c.buO) {
         b(var0, var1);
         f(var0);
      }
   }

   public static void a(LongBuffer var0, int var1) {
      if (c.buO) {
         b(var0, var1);
         b(var0);
      }
   }

   public static void a(FloatBuffer var0, int var1) {
      if (c.buO) {
         b(var0, var1);
         c(var0);
      }
   }

   public static void a(DoubleBuffer var0, int var1) {
      if (c.buO) {
         b(var0, var1);
         a(var0);
      }
   }

   public static void b(PointerBuffer var0, int var1) {
      if (c.buO && var0.remaining() < var1) {
         a(var0, var1);
      }
   }

   public static void b(Object[] var0, int var1) {
      if (c.buO && var0.length < var1) {
         a(var0, var1);
      }
   }

   public static void b(long[] var0, int var1) {
      if (c.buO && var0.length < var1) {
         a(var0, var1);
      }
   }
}
