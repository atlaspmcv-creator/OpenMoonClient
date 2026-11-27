import lombok.Generated;
import org.lwjgl.system.MemoryUtil;

public class VertexWriter {
   public long Ef;
   public int oq;
   public int capacity;

   public VertexWriter(int value) {
      this.Ef = MemoryUtil.nmemAlloc(value);
      this.capacity = value;
   }

   private void uF() {
      int value = (int)(this.capacity * 1.5F);
      long longValue = MemoryUtil.nmemRealloc(this.Ef, value);
      this.capacity = value;
      this.Ef = longValue;
   }

   public void Z(int value) {
      if (this.capacity - this.oq < value) {
         int value2 = this.oq + value;
         long longValue = MemoryUtil.nmemRealloc(this.Ef, value2);
         this.capacity = value2;
         this.Ef = longValue;
      }
   }

   public void uG() {
      MemoryUtil.nmemFree(this.Ef);
   }

   public VertexWriter al(float floatValue) {
      while (this.capacity - this.oq < 4) {
         this.uF();
      }

      return this.am(floatValue);
   }

   public VertexWriter h(float floatValue, float floatValue2) {
      this.al(floatValue).al(floatValue2);
      return this;
   }

   public VertexWriter h(float floatValue, float floatValue2, float floatValue3) {
      this.al(floatValue).al(floatValue2).al(floatValue3);
      return this;
   }

   public VertexWriter a(double doubleValue, double doubleValue2, double doubleValue3) {
      this.al((float)doubleValue).al((float)doubleValue2).al((float)doubleValue3);
      return this;
   }

   @Deprecated(forRemoval = true)
   public VertexWriter b(float floatValue, float floatValue2, float floatValue3, float floatValue4) {
      this.al(floatValue / floatValue3).al(floatValue2 / floatValue4);
      return this;
   }

   public VertexWriter i(float floatValue, float floatValue2) {
      this.al(floatValue).al(floatValue2);
      return this;
   }

   public VertexWriter aa(int value) {
      float floatValue = RenderTransform.sZ();
      float floatValue2 = (value >> 16 & 0xFF) / 255.0F;
      float floatValue3 = (value >> 8 & 0xFF) / 255.0F;
      float floatValue4 = (value & 0xFF) / 255.0F;
      float floatValue5 = (value >> 24 & 0xFF) / 255.0F * floatValue;
      this.al(floatValue2).al(floatValue3).al(floatValue4).al(floatValue5);
      return this;
   }

   public VertexWriter c(float floatValue, float floatValue2, float floatValue3, float floatValue4) {
      this.al(floatValue).al(floatValue2).al(floatValue3).al(floatValue4);
      return this;
   }

   private VertexWriter am(float floatValue) {
      MemoryUtil.memPutFloat(this.Ef + this.oq, floatValue);
      this.oq += 4;
      return this;
   }

   @Generated
   public long uH() {
      return this.Ef;
   }

   @Generated
   public int uI() {
      return this.oq;
   }

   @Generated
   public int capacity() {
      return this.capacity;
   }

   @Generated
   public VertexWriter q(long longValue) {
      this.Ef = longValue;
      return this;
   }

   @Generated
   public VertexWriter ab(int value) {
      this.oq = value;
      return this;
   }

   @Generated
   public VertexWriter ac(int value) {
      this.capacity = value;
      return this;
   }
}
