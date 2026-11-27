import javax.annotation.Nullable;
import lombok.Generated;
import net.minecraft.entity.Entity;

public class ReachEvent extends Event {
   private double reach;
   @Nullable
   private Entity pointedEntity;

   @Generated
   public double getReach() {
      return this.reach;
   }

   @Nullable
   @Generated
   public Entity getPointedEntity() {
      return this.pointedEntity;
   }

   @Generated
   public ReachEvent setReach(double doubleValue) {
      this.reach = doubleValue;
      return this;
   }

   @Generated
   public ReachEvent setPointedEntity(@Nullable Entity entity) {
      this.pointedEntity = entity;
      return this;
   }

   @Generated
   public ReachEvent(double doubleValue, @Nullable Entity entity) {
      this.reach = doubleValue;
      this.pointedEntity = entity;
   }
}
