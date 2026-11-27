package net.minecraft.client.renderer;

import net.minecraft.client.renderer.chunk.RenderChunk;
import net.minecraft.util.EnumWorldBlockLayer;
import org.lwjgl.opengl.GL11;

public class VboRenderList extends ChunkRenderContainer {
   private double viewEntityX;
   private double viewEntityY;
   private double viewEntityZ;

   @Override
   public void renderChunkLayer(EnumWorldBlockLayer var1) {
      if (this.initialized) {
         if (!cak.axO()) {
            for (RenderChunk var10 : this.renderChunks) {
               net.minecraft.client.renderer.vertex.VertexBuffer var11 = var10.getVertexBufferByLayer(var1.ordinal());
               GlStateManager.pushMatrix();
               this.preRenderChunk(var10);
               var10.multModelviewMatrix();
               var11.bindBuffer();
               this.setupArrayPointers();
               var11.drawArrays(7);
               GlStateManager.popMatrix();
            }
         } else {
            int var2 = Integer.MIN_VALUE;
            int var3 = Integer.MIN_VALUE;
            cve var4 = null;

            for (RenderChunk var6 : this.renderChunks) {
               net.minecraft.client.renderer.vertex.VertexBuffer var7 = var6.getVertexBufferByLayer(var1.ordinal());
               cve var8 = var7.WO();
               if (var8 != var4 || var2 != var6.regionX || var3 != var6.regionZ) {
                  if (var4 != null) {
                     this.a(var2, var3, var4);
                  }

                  var2 = var6.regionX;
                  var3 = var6.regionZ;
                  var4 = var8;
               }

               var7.drawArrays(7);
            }

            if (var4 != null) {
               this.a(var2, var3, var4);
            }
         }

         OpenGlHelper.glBindBuffer(OpenGlHelper.amc, 0);
         GlStateManager.resetColor();
         this.renderChunks.clear();
      }
   }

   public void setupArrayPointers() {
      if (cak.axp()) {
         cwm.aOI();
      } else {
         GL11.glVertexPointer(3, 5126, 28, 0L);
         GL11.glColorPointer(4, 5121, 28, 12L);
         GL11.glTexCoordPointer(2, 5126, 28, 16L);
         OpenGlHelper.setClientActiveTexture(OpenGlHelper.alC);
         GL11.glTexCoordPointer(2, 5122, 28, 24L);
         OpenGlHelper.setClientActiveTexture(OpenGlHelper.alB);
      }
   }

   public void k(double var1, double var3, double var5) {
      this.viewEntityX = var1;
      this.viewEntityY = var3;
      this.viewEntityZ = var5;
      super.initialize(var1, var3, var5);
   }

   private void a(int var1, int var2, cve var3) {
      GlStateManager.pushMatrix();
      this.x(var1, 0, var2);
      var3.a(this);
      GlStateManager.popMatrix();
   }

   public void x(int var1, int var2, int var3) {
      GlStateManager.translate((float)(var1 - this.viewEntityX), (float)(var2 - this.viewEntityY), (float)(var3 - this.viewEntityZ));
   }
}
