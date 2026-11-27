package net.minecraft.client.renderer;

public class VertexBufferUploader extends auxx {
   private net.minecraft.client.renderer.vertex.VertexBuffer vertexBuffer = null;

   @Override
   public void b(WorldRenderer var1) {
      if (var1.TE() == 7 && cak.axS()) {
         var1.TM();
         this.vertexBuffer.dV(var1.TE());
      }

      this.vertexBuffer.bufferData(var1.getByteBuffer());
      var1.reset();
   }

   public void setVertexBuffer(net.minecraft.client.renderer.vertex.VertexBuffer var1) {
      this.vertexBuffer = var1;
   }
}
