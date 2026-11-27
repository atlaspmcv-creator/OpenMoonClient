package org.lwjgl.util.glu;

import org.lwjgl.opengl.GL11;

class i extends n {
   public int bDG;
   public int bDH;
   public int bDI;
   public int bDJ;
   public int bDK;
   public int bDL;
   public int bDM;
   public int bDN;

   i() {
      this.load();
   }

   public void load() {
      this.bDG = GL11.glGetInteger(3314);
      this.bDH = GL11.glGetInteger(3317);
      this.bDI = GL11.glGetInteger(3315);
      this.bDJ = GL11.glGetInteger(3316);
      this.bDK = GL11.glGetInteger(3330);
      this.bDL = GL11.glGetInteger(3333);
      this.bDM = GL11.glGetInteger(3331);
      this.bDN = GL11.glGetInteger(3332);
   }

   public void zk() {
      GL11.glPixelStorei(3314, this.bDG);
      GL11.glPixelStorei(3317, this.bDH);
      GL11.glPixelStorei(3315, this.bDI);
      GL11.glPixelStorei(3316, this.bDJ);
      GL11.glPixelStorei(3330, this.bDK);
      GL11.glPixelStorei(3333, this.bDL);
      GL11.glPixelStorei(3331, this.bDM);
      GL11.glPixelStorei(3332, this.bDN);
   }
}
