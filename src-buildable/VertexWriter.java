import lombok.Generated;
import org.lwjgl.system.MemoryUtil;

public class VertexWriter {
   public long pointer;
   public int offset;
   public int capacity;

   public VertexWriter(int value) {
      this.pointer = MemoryUtil.nmemAlloc(value);
      this.capacity = value;
   }

   private void grow() {
      int value = (int)(this.capacity * 1.5F);
      long longValue = MemoryUtil.nmemRealloc(this.pointer, value);
      this.capacity = value;
      this.pointer = longValue;
   }

   public void Z(int value) {
      if (this.capacity - this.offset < value) {
         int value2 = this.offset + value;
         long longValue = MemoryUtil.nmemRealloc(this.pointer, value2);
         this.capacity = value2;
         this.pointer = longValue;
      }
   }

   public void free() {
      MemoryUtil.nmemFree(this.pointer);
   }

   public VertexWriter pushFloat(float floatValue) {
      while (this.capacity - this.offset < 4) {
         this.grow();
      }

      return this.writeFloat(floatValue);
   }

   public VertexWriter position2(float floatValue, float floatValue2) {
      this.pushFloat(floatValue).pushFloat(floatValue2);
      return this;
   }

   public VertexWriter position3(float floatValue, float floatValue2, float floatValue3) {
      this.pushFloat(floatValue).pushFloat(floatValue2).pushFloat(floatValue3);
      return this;
   }

   public VertexWriter position3d(double doubleValue, double doubleValue2, double doubleValue3) {
      this.pushFloat((float)doubleValue).pushFloat((float)doubleValue2).pushFloat((float)doubleValue3);
      return this;
   }

   @Deprecated(forRemoval = true)
   public VertexWriter position2Scaled(float floatValue, float floatValue2, float floatValue3, float floatValue4) {
      this.pushFloat(floatValue / floatValue3).pushFloat(floatValue2 / floatValue4);
      return this;
   }

   public VertexWriter vec2(float floatValue, float floatValue2) {
      this.pushFloat(floatValue).pushFloat(floatValue2);
      return this;
   }

   public VertexWriter pushColor(int value) {
      float floatValue = RenderTransform.getAlpha();
      float floatValue2 = (value >> 16 & 0xFF) / 255.0F;
      float floatValue3 = (value >> 8 & 0xFF) / 255.0F;
      float floatValue4 = (value & 0xFF) / 255.0F;
      float floatValue5 = (value >> 24 & 0xFF) / 255.0F * floatValue;
      this.pushFloat(floatValue2).pushFloat(floatValue3).pushFloat(floatValue4).pushFloat(floatValue5);
      return this;
   }

   public VertexWriter vec4(float floatValue, float floatValue2, float floatValue3, float floatValue4) {
      this.pushFloat(floatValue).pushFloat(floatValue2).pushFloat(floatValue3).pushFloat(floatValue4);
      return this;
   }

   private VertexWriter writeFloat(float floatValue) {
      MemoryUtil.memPutFloat(this.pointer + this.offset, floatValue);
      this.offset += 4;
      return this;
   }

   @Generated
   public long getPointer() {
      return this.pointer;
   }

   @Generated
   public int getOffset() {
      return this.offset;
   }

   @Generated
   public int capacity() {
      return this.capacity;
   }

   @Generated
   public VertexWriter setPointer(long longValue) {
      this.pointer = longValue;
      return this;
   }

   @Generated
   public VertexWriter setOffset(int value) {
      this.offset = value;
      return this;
   }

   @Generated
   public VertexWriter setCapacity(int value) {
      this.capacity = value;
      return this;
   }
}
