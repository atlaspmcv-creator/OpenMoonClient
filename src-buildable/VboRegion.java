import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.VboRenderList;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.util.EnumWorldBlockLayer;

public class VboRegion {
   private EnumWorldBlockLayer layer = null;
   private int glBufferId = OpenGlHelper.glGenBuffers();
   private int capacity = 4096;
   private int positionTop = 0;
   private int sizeUsed;
   private final LinkedElementList<VboRange> rangeList = new LinkedElementList<>();
   private VboRange compactRangeLast = null;
   private IntBuffer bufferIndexVertex = OptiFineConfig.createDirectIntBuffer(this.capacity);
   private IntBuffer bufferCountVertex = OptiFineConfig.createDirectIntBuffer(this.capacity);
   private int drawMode = 7;
   private final int vertexBytes = DefaultVertexFormats.aqx.getNextOffset();

   public VboRegion(EnumWorldBlockLayer enumWorldBlockLayer) {
      this.layer = enumWorldBlockLayer;
      this.bindBuffer();
      long longValue = this.toBytes(this.capacity);
      OpenGlHelper.glBufferData(OpenGlHelper.amc, longValue, OpenGlHelper.amd);
      this.unbindBuffer();
   }

   public void bufferData(ByteBuffer byteBuffer, VboRange vboRange) {
      int value = vboRange.getPosition();
      int value2 = vboRange.getSize();
      int value3 = this.toVertex(byteBuffer.limit());
      if (value3 <= 0) {
         if (value >= 0) {
            vboRange.y(-1);
            vboRange.setSize(0);
            this.rangeList.remove(vboRange.getNode());
            this.sizeUsed -= value2;
         }
      } else {
         if (value3 > value2) {
            vboRange.y(this.positionTop);
            vboRange.setSize(value3);
            this.positionTop += value3;
            if (value >= 0) {
               this.rangeList.remove(vboRange.getNode());
            }

            this.rangeList.addLast(vboRange.getNode());
         }

         vboRange.setSize(value3);
         this.sizeUsed += value3 - value2;
         this.checkVboSize(vboRange.getPositionNext());
         long longValue = this.toBytes(vboRange.getPosition());
         this.bindBuffer();
         OpenGlHelper.glBufferSubData(OpenGlHelper.amc, longValue, byteBuffer);
         this.unbindBuffer();
         if (this.positionTop > this.sizeUsed * 11 / 10) {
            this.compactRanges(1);
         }
      }
   }

   private void compactRanges(int value) {
      if (!this.rangeList.isEmpty()) {
         VboRange vboRange = this.compactRangeLast;
         if (vboRange == null || !this.rangeList.contains(vboRange.getNode())) {
            vboRange = this.rangeList.getFirst().getValue();
         }

         int value2 = vboRange.getPosition();
         VboRange vboRange2 = vboRange.getPrev();
         if (vboRange2 == null) {
            value2 = 0;
         } else {
            value2 = vboRange2.getPositionNext();
         }

         int value3 = 0;

         while (vboRange != null && value3 < value) {
            value3++;
            if (vboRange.getPosition() == value2) {
               value2 += vboRange.getSize();
               vboRange = vboRange.getNext();
            } else {
               int value4 = vboRange.getPosition() - value2;
               if (vboRange.getSize() <= value4) {
                  this.copyVboData(vboRange.getPosition(), value2, vboRange.getSize());
                  vboRange.y(value2);
                  value2 += vboRange.getSize();
                  vboRange = vboRange.getNext();
               } else {
                  this.checkVboSize(this.positionTop + vboRange.getSize());
                  this.copyVboData(vboRange.getPosition(), this.positionTop, vboRange.getSize());
                  vboRange.y(this.positionTop);
                  this.positionTop = this.positionTop + vboRange.getSize();
                  VboRange vboRange3 = vboRange.getNext();
                  this.rangeList.remove(vboRange.getNode());
                  this.rangeList.addLast(vboRange.getNode());
                  vboRange = vboRange3;
               }
            }
         }

         if (vboRange == null) {
            this.positionTop = this.rangeList.getLast().getValue().getPositionNext();
         }

         this.compactRangeLast = vboRange;
      }
   }

   private void checkRanges() {
      int value = 0;
      int value2 = 0;

      for (VboRange vboRange = this.rangeList.getFirst().getValue(); vboRange != null; vboRange = vboRange.getNext()) {
         value++;
         value2 += vboRange.getSize();
         if (vboRange.getPosition() < 0 || vboRange.getSize() <= 0 || vboRange.getPositionNext() > this.positionTop) {
            throw new RuntimeException("Invalid range: " + vboRange);
         }

         VboRange vboRange2 = vboRange.getPrev();
         if (vboRange2 != null && vboRange.getPosition() < vboRange2.getPositionNext()) {
            throw new RuntimeException("Invalid range: " + vboRange);
         }

         VboRange vboRange3 = vboRange.getNext();
         if (vboRange3 != null && vboRange.getPositionNext() > vboRange3.getPosition()) {
            throw new RuntimeException("Invalid range: " + vboRange);
         }
      }

      if (value != this.rangeList.getSize()) {
         throw new RuntimeException("Invalid count: " + value + " <> " + this.rangeList.getSize());
      }

      if (value2 != this.sizeUsed) {
         throw new RuntimeException("Invalid size: " + value2 + " <> " + this.sizeUsed);
      }
   }

   private void checkVboSize(int value) {
      if (this.capacity < value) {
         this.expandVbo(value);
      }
   }

   private void copyVboData(int value, int value2, int value3) {
      long longValue = this.toBytes(value);
      long longValue2 = this.toBytes(value2);
      long longValue3 = this.toBytes(value3);
      OpenGlHelper.glBindBuffer(OpenGlHelper.ami, this.glBufferId);
      OpenGlHelper.glBindBuffer(OpenGlHelper.amj, this.glBufferId);
      OpenGlHelper.a(OpenGlHelper.ami, OpenGlHelper.amj, longValue, longValue2, longValue3);
      OptiFineConfig.checkGlError("Copy VBO range");
      OpenGlHelper.glBindBuffer(OpenGlHelper.ami, 0);
      OpenGlHelper.glBindBuffer(OpenGlHelper.amj, 0);
   }

   private void expandVbo(int value) {
      int value2 = this.capacity * 6 / 4;

      while (value2 < value) {
         value2 = value2 * 6 / 4;
      }

      long longValue = this.toBytes(this.capacity);
      long longValue2 = this.toBytes(value2);
      int value3 = OpenGlHelper.glGenBuffers();
      OpenGlHelper.glBindBuffer(OpenGlHelper.amc, value3);
      OpenGlHelper.glBufferData(OpenGlHelper.amc, longValue2, OpenGlHelper.amd);
      OptiFineConfig.checkGlError("Expand VBO");
      OpenGlHelper.glBindBuffer(OpenGlHelper.amc, 0);
      OpenGlHelper.glBindBuffer(OpenGlHelper.ami, this.glBufferId);
      OpenGlHelper.glBindBuffer(OpenGlHelper.amj, value3);
      OpenGlHelper.a(OpenGlHelper.ami, OpenGlHelper.amj, 0L, 0L, longValue);
      OptiFineConfig.checkGlError("Copy VBO: " + longValue2);
      OpenGlHelper.glBindBuffer(OpenGlHelper.ami, 0);
      OpenGlHelper.glBindBuffer(OpenGlHelper.amj, 0);
      OpenGlHelper.glDeleteBuffers(this.glBufferId);
      this.bufferIndexVertex = OptiFineConfig.createDirectIntBuffer(value2);
      this.bufferCountVertex = OptiFineConfig.createDirectIntBuffer(value2);
      this.glBufferId = value3;
      this.capacity = value2;
   }

   public void bindBuffer() {
      OpenGlHelper.glBindBuffer(OpenGlHelper.amc, this.glBufferId);
   }

   public void drawArrays(int value, VboRange vboRange) {
      if (this.drawMode != value) {
         if (this.bufferIndexVertex.position() > 0) {
            throw new IllegalArgumentException("Mixed region draw modes: " + this.drawMode + " != " + value);
         }

         this.drawMode = value;
      }

      this.bufferIndexVertex.put(vboRange.getPosition());
      this.bufferCountVertex.put(vboRange.getSize());
   }

   public void finishDraw(VboRenderList vboRenderList) {
      this.bindBuffer();
      vboRenderList.setupArrayPointers();
      this.bufferIndexVertex.flip();
      this.bufferCountVertex.flip();
      GlStateManager.a(this.drawMode, this.bufferIndexVertex, this.bufferCountVertex);
      this.bufferIndexVertex.limit(this.bufferIndexVertex.capacity());
      this.bufferCountVertex.limit(this.bufferCountVertex.capacity());
      if (this.positionTop > this.sizeUsed * 11 / 10) {
         this.compactRanges(1);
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

   private long toBytes(int value) {
      return (long)value * this.vertexBytes;
   }

   private int toVertex(long longValue) {
      return (int)(longValue / this.vertexBytes);
   }

   public int getPositionTop() {
      return this.positionTop;
   }
}
