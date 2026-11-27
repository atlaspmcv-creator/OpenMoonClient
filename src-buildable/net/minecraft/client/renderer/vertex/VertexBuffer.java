package net.minecraft.client.renderer.vertex;

import java.nio.ByteBuffer;
import net.minecraft.client.renderer.OpenGlHelper;
import org.lwjgl.opengl.GL11;

public class VertexBuffer {
   private int glBufferId;
   private final VertexFormat vertexFormat;
   private int count;
   private cve vboRegion;
   private cvd vboRange;
   private int drawMode;

   public VertexBuffer(VertexFormat var1) {
      this.vertexFormat = var1;
      this.glBufferId = OpenGlHelper.glGenBuffers();
   }

   public void bindBuffer() {
      OpenGlHelper.glBindBuffer(OpenGlHelper.amc, this.glBufferId);
   }

   public void bufferData(ByteBuffer var1) {
      if (this.vboRegion != null) {
         this.vboRegion.a(var1, this.vboRange);
      } else {
         this.bindBuffer();
         OpenGlHelper.glBufferData(OpenGlHelper.amc, var1, 35044);
         this.unbindBuffer();
         this.count = var1.limit() / this.vertexFormat.getNextOffset();
      }
   }

   public void drawArrays(int var1) {
      if (this.drawMode > 0) {
         var1 = this.drawMode;
      }

      if (this.vboRegion != null) {
         this.vboRegion.a(var1, this.vboRange);
      } else {
         GL11.glDrawArrays(var1, 0, this.count);
      }
   }

   public void unbindBuffer() {
      OpenGlHelper.glBindBuffer(OpenGlHelper.amc, 0);
   }

   public void deleteGlBuffers() {
      if (this.glBufferId >= 0) {
         OpenGlHelper.glDeleteBuffers(this.glBufferId);
         this.glBufferId = -1;
      }
   }

   public void a(cve var1) {
      if (var1 != null) {
         this.deleteGlBuffers();
         this.vboRegion = var1;
         this.vboRange = new cvd();
      }
   }

   public cve WO() {
      return this.vboRegion;
   }

   public cvd WP() {
      return this.vboRange;
   }

   public int TE() {
      return this.drawMode;
   }

   public void dV(int var1) {
      this.drawMode = var1;
   }
}
