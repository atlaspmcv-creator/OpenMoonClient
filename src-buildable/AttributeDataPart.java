import lombok.Generated;

public class AttributeDataPart {
   private String _name;
   private int size;
   private AttributeType dataType;

   public String name() {
      return this._name;
   }

   @Generated
   public String getName() {
      return this._name;
   }

   @Generated
   public int size() {
      return this.size;
   }

   @Generated
   public AttributeType getDataType() {
      return this.dataType;
   }

   @Generated
   public AttributeDataPart setName(String text) {
      this._name = text;
      return this;
   }

   @Generated
   public AttributeDataPart W(int value) {
      this.size = value;
      return this;
   }

   @Generated
   public AttributeDataPart setDataType(AttributeType attributeType) {
      this.dataType = attributeType;
      return this;
   }

   @Generated
   @Override
   public boolean equals(Object object) {
      if (object == this) {
         return true;
      } else if (!(object instanceof AttributeDataPart attributeDataPart)) {
         return false;
      } else if (!attributeDataPart.canEqual(this)) {
         return false;
      } else if (this.size() != attributeDataPart.size()) {
         return false;
      } else {
         String text = this.getName();
         String text2 = attributeDataPart.getName();
         if (text == null ? text2 == null : text.equals(text2)) {
            AttributeType attributeType = this.getDataType();
            AttributeType attributeType2 = attributeDataPart.getDataType();
            return attributeType == null ? attributeType2 == null : attributeType.equals(attributeType2);
         } else {
            return false;
         }
      }
   }

   @Generated
   protected boolean canEqual(Object object) {
      return object instanceof AttributeDataPart;
   }

   @Generated
   @Override
   public int hashCode() {
      byte byteValue = 59;
      int value = 1;
      value = value * 59 + this.size();
      String text = this.getName();
      value = value * 59 + (text == null ? 43 : text.hashCode());
      AttributeType attributeType = this.getDataType();
      return value * 59 + (attributeType == null ? 43 : attributeType.hashCode());
   }

   @Generated
   @Override
   public String toString() {
      return "AttributeDataPart(_name=" + this.getName() + ", size=" + this.size() + ", dataType=" + this.getDataType() + ")";
   }
}
