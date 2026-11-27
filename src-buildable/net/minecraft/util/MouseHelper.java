package net.minecraft.util;

import org.lwjgl.input.e;
import org.lwjgl.opengl.g;

public class MouseHelper {
   public int deltaX;
   public int deltaY;
   public boolean ignoreMouseInput;

   public void aBp() {
      e.et(true);
      this.deltaX = 0;
      this.deltaY = 0;
   }

   public void ungrabMouseCursor() {
      e.et(false);
      e.cz(g.Ef() / 2, g.Ee() / 2);
   }

   public void aBr() {
      int var1 = e.aRC();
      int var2 = e.aRD();
      if (!e.aRK()) {
         this.deltaX = var1;
         this.deltaY = var2;
      }

      if (var1 != 0 || var2 != 0) {
         e.ev(false);
      }
   }
}
