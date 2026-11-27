import lombok.Generated;

public class HitBoxEvent extends Event {
   private float expansion;

   @Generated
   public float getExpansion() {
      return this.expansion;
   }

   @Generated
   public HitBoxEvent setExpansion(float floatValue) {
      this.expansion = floatValue;
      return this;
   }

   @Generated
   public HitBoxEvent(float floatValue) {
      this.expansion = floatValue;
   }
}
