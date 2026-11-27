import com.moon.events.priority.Priority;
import com.moon.events.subscription.Subscribe;
import net.minecraft.entity.DataWatcher;
import net.minecraft.entity.Entity;
import net.minecraft.network.play.client.C07PacketPlayerDigging;
import net.minecraft.network.play.client.C0BPacketEntityAction;
import net.minecraft.network.play.server.S19PacketEntityStatus;
import net.minecraft.network.play.server.S1CPacketEntityMetadata;
import net.minecraft.network.play.server.S32PacketConfirmTransaction;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;

public class DisablerVulcan extends ModuleReference<Disabler> {
   private Velocity velocity;
   private boolean hurtReceived;

   public DisablerVulcan() {
      super(Disabler.class);
   }

   @Subscribe
   public void onUpdate(UpdateEvent updateEvent) {
      if (updateEvent.getPhase() == UpdateEvent.Phase.PRE) {
         if (this.module().getVulcanStrafeJump().getValue()) {
            minecraft.thePlayer.sendQueue.m(new C07PacketPlayerDigging(C07PacketPlayerDigging.Action.STOP_DESTROY_BLOCK, new BlockPos(0, 0, 0), EnumFacing.DOWN));
         }

         if (this.module().getVulcanScaffold().getValue()) {
            if (minecraft.thePlayer.ticksExisted % 10 == 0) {
               minecraft.thePlayer.sendQueue.m(new C0BPacketEntityAction(minecraft.thePlayer, C0BPacketEntityAction.Action.STOP_SPRINTING));
            }

            if (minecraft.thePlayer.ticksExisted % 20 == 0) {
               minecraft.thePlayer.sendQueue.m(new C0BPacketEntityAction(minecraft.thePlayer, C0BPacketEntityAction.Action.STOP_SNEAKING));
            }
         }
      }
   }

   @Subscribe(priority = Priority.HIGHEST)
   public void onPacket(PacketEvent packetEvent) {
      this.resolveVelocity();
      if (minecraft.thePlayer != null) {
         if (packetEvent.getPacket() instanceof S19PacketEntityStatus s19PacketEntityStatus) {
            Entity entity = s19PacketEntityStatus.getEntity(minecraft.theWorld);
            if (entity == minecraft.thePlayer && s19PacketEntityStatus.getOpCode() == 2) {
               this.hurtReceived = true;
            }
         }

         if (packetEvent.getPacket() instanceof S1CPacketEntityMetadata s1CPacketEntityMetadata && this.module().getVulcanScaffold().getValue() && s1CPacketEntityMetadata.getEntityId() == minecraft.thePlayer.getEntityId()) {
            for (DataWatcher.WatchableObject watchableObject : s1CPacketEntityMetadata.func_149376_c()) {
               if (watchableObject.getDataValueId() == 0 && watchableObject.getObject() instanceof Byte byteValue && (byteValue & 8) == 0 && minecraft.thePlayer.isSprinting()) {
                  watchableObject.setObject((byte)(byteValue | 8));
                  minecraft.thePlayer.setSprinting(true);
                  packetEvent.setCancelled(true);
               }
            }
         }

         if (packetEvent.getPacket() instanceof S32PacketConfirmTransaction
            && this.module().getVulcanVelocity().getValue()
            && (minecraft.thePlayer.hurtTime > 0 || this.hurtReceived)
            && this.velocity.isEnabled()) {
            packetEvent.setCancelled(true);
         }

         if (minecraft.thePlayer.hurtTime > 0) {
            this.hurtReceived = false;
         }
      }
   }

   @Subscribe
   public void onAttributeUpdate(AttributeUpdateEvent attributeUpdateEvent) {
      if (minecraft.thePlayer.isSprinting() && this.module().getVulcanScaffold().getValue() && minecraft.thePlayer.Lx()) {
         attributeUpdateEvent.setCancelled(true);
      }
   }

   private void resolveVelocity() {
      if (this.velocity == null) {
         this.velocity = MoonClient.getInstance().getModuleManager().getByClass(Velocity.class);
      }
   }
}
