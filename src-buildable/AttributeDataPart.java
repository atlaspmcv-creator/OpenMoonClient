import lombok.Generated;

public class AttributeDataPart {
   private String _name;
   private int size;
   private AttributeType dataType;

   public String name() {
      return this._name;
   }

   @Generated
   public String uf() {
      return this._name;
   }

   @Generated
   public int size() {
      return this.size;
   }

   @Generated
   public AttributeType ug() {
      return this.dataType;
   }

   @Generated
   public AttributeDataPart aB(String text) {
      this._name = text;
      return this;
   }

   @Generated
   public AttributeDataPart W(int value) {
      this.size = value;
      return this;
   }

   @Generated
   public AttributeDataPart b(AttributeType attributeType) {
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
      } else if (!attributeDataPart.b(this)) {
         return false;
      } else if (this.size() != attributeDataPart.size()) {
         return false;
      } else {
         String text = this.uf();
         String text2 = attributeDataPart.uf();
         if (text == null ? text2 == null : text.equals(text2)) {
            AttributeType attributeType = this.ug();
            AttributeType attributeType2 = attributeDataPart.ug();
            return attributeType == null ? attributeType2 == null : attributeType.equals(attributeType2);
         } else {
            return false;
         }
      }
   }

   @Generated
   protected boolean b(Object object) {
      return object instanceof AttributeDataPart;
   }

   @Generated
   @Override
   public int hashCode() {
      byte byteValue = 59;
      int value = 1;
      value = value * 59 + this.size();
      String text = this.uf();
      value = value * 59 + (text == null ? 43 : text.hashCode());
      AttributeType attributeType = this.ug();
      return value * 59 + (attributeType == null ? 43 : attributeType.hashCode());
   }

   @Generated
   @Override
   public String toString() {
      return "AttributeDataPart(_name=" + this.uf() + ", size=" + this.size() + ", dataType=" + this.ug() + ")";
   }
}
