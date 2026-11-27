package net.minecraft.client.renderer;

public class Tessellator {
   private final WorldRenderer worldRenderer;
   private final auxx vboUploader = new auxx();
   private static final Tessellator instance = new Tessellator(2097152);

   public static Tessellator getInstance() {
      return instance;
   }

   public Tessellator(int var1) {
      this.worldRenderer = new WorldRenderer(var1);
   }

   public void draw() {
      if (this.worldRenderer.animatedSprites != null) {
         cop.a(this.worldRenderer.animatedSprites);
      }

      this.worldRenderer.finishDrawing();
      this.vboUploader.b(this.worldRenderer);
   }

   public WorldRenderer getWorldRenderer() {
      return this.worldRenderer;
   }
}
