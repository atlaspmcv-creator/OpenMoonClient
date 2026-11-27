import lombok.Generated;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.network.play.client.C0BPacketEntityAction;

public class ServerPlayerState {
   private final MutableVector3d is = new MutableVector3d(0.0, 0.0, 0.0);
   private final Vector2f rotation = new Vector2f(0.0F, 0.0F);
   private boolean sneaking;

   public void updateFromPlayer(EntityPlayerSP entityPlayerSP) {
      if (entityPlayerSP != null) {
         this.is.set(entityPlayerSP.posX, entityPlayerSP.posY, entityPlayerSP.posZ);
         this.rotation.set(entityPlayerSP.rotationYaw, entityPlayerSP.rotationPitch);
         this.sneaking = entityPlayerSP.isSneaking();
      }
   }

   public void handlePacket(Packet<?> packet) {
      if (packet instanceof C03PacketPlayer c03PacketPlayer) {
         if (c03PacketPlayer.isMoving()) {
            this.is.set(c03PacketPlayer.cX(), c03PacketPlayer.cY(), c03PacketPlayer.cZ());
         }

         if (c03PacketPlayer.ans()) {
            this.rotation.set(c03PacketPlayer.cO(), c03PacketPlayer.df());
         }
      } else if (packet instanceof C0BPacketEntityAction c0BPacketEntityAction) {
         if (c0BPacketEntityAction.getAction() == C0BPacketEntityAction.Action.START_SNEAKING) {
            this.sneaking = true;
         } else if (c0BPacketEntityAction.getAction() == C0BPacketEntityAction.Action.STOP_SNEAKING) {
            this.sneaking = false;
         }
      }
   }

   @Generated
   public MutableVector3d getPosition() {
      return this.is;
   }

   @Generated
   public Vector2f getRotation() {
      return this.rotation;
   }

   @Generated
   public boolean isSneaking() {
      return this.sneaking;
   }
}
