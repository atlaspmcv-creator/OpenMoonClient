package org.lwjgl.util.vector;

import java.io.Serializable;
import java.nio.FloatBuffer;

public abstract class j implements Serializable, f {
   protected j() {
   }

   @Override
   public final float aUo() {
      return (float)Math.sqrt(this.aUl());
   }

   @Override
   public abstract float aUl();

   public abstract j k(FloatBuffer var1);

   public abstract j aUm();

   public final j aUp() {
      float var1 = this.aUo();
      if (var1 != 0.0F) {
         float var2 = 1.0F / var1;
         return this.fE(var2);
      } else {
         throw new IllegalStateException("Zero length vector");
      }
   }

   @Override
   public abstract j l(FloatBuffer var1);

   public abstract j fE(float var1);
}
