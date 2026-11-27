import lombok.Generated;

public class VelocityEvent extends CancellableEvent {
   private MutableVector3d motion;
   private boolean explosion;
   private boolean cancelVertical;
   private boolean cancelHorizontal;

   @Generated
   public MutableVector3d getMotion() {
      return this.motion;
   }

   @Generated
   public boolean isExplosion() {
      return this.explosion;
   }

   @Generated
   public boolean isCancelVertical() {
      return this.cancelVertical;
   }

   @Generated
   public boolean isCancelHorizontal() {
      return this.cancelHorizontal;
   }

   @Generated
   public VelocityEvent(MutableVector3d mutableVector3d, boolean flag, boolean flag2, boolean flag3) {
      this.motion = mutableVector3d;
      this.explosion = flag;
      this.cancelVertical = flag2;
      this.cancelHorizontal = flag3;
   }

   @Generated
   public VelocityEvent setCancelVertical(boolean flag) {
      this.cancelVertical = flag;
      return this;
   }

   @Generated
   public VelocityEvent setCancelHorizontal(boolean flag) {
      this.cancelHorizontal = flag;
      return this;
   }
}
