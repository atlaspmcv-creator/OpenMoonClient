import java.util.Arrays;
import lombok.Generated;

public class AttributeData {
   private String path;
   private AttributeDataPart[] data;

   @Generated
   public String path() {
      return this.path;
   }

   @Generated
   public AttributeDataPart[] ue() {
      return this.data;
   }

   @Generated
   public AttributeData aA(String text) {
      this.path = text;
      return this;
   }

   @Generated
   public AttributeData a(AttributeDataPart[] attributeDataPartArray) {
      this.data = attributeDataPartArray;
      return this;
   }

   @Generated
   @Override
   public boolean equals(Object object) {
      if (object == this) {
         return true;
      } else if (!(object instanceof AttributeData attributeData)) {
         return false;
      } else {
         if (!attributeData.b(this)) {
            return false;
         }

         String text = this.path();
         String text2 = attributeData.path();
         return (text == null ? text2 == null : text.equals(text2)) ? Arrays.deepEquals(this.ue(), attributeData.ue()) : false;
      }
   }

   @Generated
   protected boolean b(Object object) {
      return object instanceof AttributeData;
   }

   @Generated
   @Override
   public int hashCode() {
      byte byteValue = 59;
      int value = 1;
      String text = this.path();
      value = value * 59 + (text == null ? 43 : text.hashCode());
      return value * 59 + Arrays.deepHashCode(this.ue());
   }

   @Generated
   @Override
   public String toString() {
      return "AttributeData(path=" + this.path() + ", data=" + Arrays.deepToString(this.ue()) + ")";
   }
}
