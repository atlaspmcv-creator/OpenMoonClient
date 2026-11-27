import lombok.Generated;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.player.EntityPlayer;

public class BlinkRangeTracker {
   private final ServerPlayerState serverPlayerState;
   private final BlinkTargetPlayer in;
   private boolean flushPending;
   private boolean attackPending;
   private boolean knockbackPending;

   public boolean consumeFlush() {
      boolean flag = this.flushPending;
      this.flushPending = false;
      if (flag) {
         this.knockbackPending = false;
         this.attackPending = false;
      }

      return flag;
   }

   public void markFlush() {
      this.flushPending = true;
   }

   public void markKnockback() {
      this.knockbackPending = true;
   }

   public void markAttack() {
      this.attackPending = true;
   }

   public void checkAttackDamage() {
      EntityPlayer player = this.in.getTarget();
      if (player != null && this.attackPending) {
         if (player.hurtResistantTime <= 11) {
            this.markFlush();
         }
      }
   }

   public void checkRange(EntityPlayerSP entityPlayerSP, boolean flag) {
      EntityPlayer player = this.in.getTarget();
      if (entityPlayerSP != null && player != null) {
         MutableVector3d mutableVector3d = this.serverPlayerState.getPosition();
         double doubleValue = player.getDistanceToEntity(entityPlayerSP);
         double doubleValue2 = player.getDistance(mutableVector3d.getX(), mutableVector3d.getY(), mutableVector3d.getZ());
         boolean flag2 = flag && entityPlayerSP.onGround && entityPlayerSP.posY == entityPlayerSP.lastTickPosY && Math.abs(doubleValue - doubleValue2) <= 1.0 && !this.knockbackPending && doubleValue <= 6.5;
         if (doubleValue > doubleValue2 && !flag2) {
            this.markFlush();
         }
      }
   }

   @Generated
   public BlinkRangeTracker(ServerPlayerState serverPlayerState2, BlinkTargetPlayer blinkTargetPlayer) {
      this.serverPlayerState = serverPlayerState2;
      this.in = blinkTargetPlayer;
   }

   @Generated
   public boolean isFlushPending() {
      return this.flushPending;
   }
}
