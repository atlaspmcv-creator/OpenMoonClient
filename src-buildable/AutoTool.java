import com.moon.events.subscription.Subscribe;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import net.minecraft.network.play.client.C07PacketPlayerDigging;
import net.minecraft.util.BlockPos;
import net.minecraft.world.WorldSettings;

public class AutoTool extends Module {
   public static final int hotbarStartSlot = 36;
   public static final int hotbarEndSlot = 45;
   private final BooleanSetting silent = BooleanSetting.builder("silent").defaultValue("Silent", false).build();
   private BlockPos minedBlockPos;
   private boolean restorePending = false;
   private static int noSlot = -1;
   private int previousSlot = noSlot;

   public AutoTool(String text, String text2, String text3, ModuleCategory moduleCategory) {
      super(text, text2, text3, moduleCategory);
   }

   @Override
   public void onDisable() {
      this.previousSlot = noSlot;
   }

   @Override
   public void onEnable() {
      this.minedBlockPos = null;
      this.previousSlot = noSlot;
   }

   @Subscribe
   public void onTick(TickEvent tickEvent) {
      if (tickEvent.getPhase() == TickEvent.a.PRE && minecraft.thePlayer != null && minecraft.thePlayer.ticksExisted <= 2) {
         this.previousSlot = noSlot;
      }
   }

   @Subscribe
   public void onCurrentItem(CurrentItemEvent currentItemEvent) {
      if (this.silent.getValue() && this.previousSlot != noSlot && minecraft.playerController.getCurrentGameType() != WorldSettings.GameType.CREATIVE) {
         currentItemEvent.setCurrentItem(this.previousSlot);
      }
   }

   @Subscribe
   public void onCurrentSlot(CurrentSlotEvent currentSlotEvent) {
      if (this.silent.getValue() && this.previousSlot != noSlot && minecraft.playerController.getCurrentGameType() != WorldSettings.GameType.CREATIVE) {
         currentSlotEvent.setSlot(this.previousSlot);
      }
   }

   @Subscribe
   public void onSlotChange(SlotChangeEvent slotChangeEvent) {
      if (this.silent.getValue() && minecraft.playerController.getCurrentGameType() != WorldSettings.GameType.CREATIVE && this.previousSlot != noSlot) {
         slotChangeEvent.setCancelled(true);
      }
   }

   @Subscribe
   public void onPacket(PacketEvent packetEvent) {
      if (packetEvent.isOutgoing()) {
         if (packetEvent.getPacket() instanceof C07PacketPlayerDigging c07PacketPlayerDigging && minecraft.playerController.getCurrentGameType() != WorldSettings.GameType.CREATIVE) {
            if (c07PacketPlayerDigging.getStatus() == C07PacketPlayerDigging.Action.START_DESTROY_BLOCK) {
               this.onStartDigging(packetEvent, c07PacketPlayerDigging);
            } else {
               this.onStopDigging(packetEvent, c07PacketPlayerDigging);
            }
         }
      }
   }

   private void onStartDigging(PacketEvent packetEvent, C07PacketPlayerDigging c07PacketPlayerDigging) {
      this.minedBlockPos = c07PacketPlayerDigging.getPosition();
      this.previousSlot = minecraft.thePlayer.inventory.currentItem;
      if (!minecraft.thePlayer.capabilities.isCreativeMode) {
         BlockPos pos = c07PacketPlayerDigging.getPosition();
         if (pos != null) {
            int value = this.findBestToolSlot(pos);
            minecraft.thePlayer.itemSearch.selectSlot(value);
            minecraft.playerController.syncCurrentPlayItem();
         }
      }
   }

   private void onStopDigging(PacketEvent packetEvent, C07PacketPlayerDigging c07PacketPlayerDigging) {
      this.minedBlockPos = null;
      packetEvent.setCancelled(true);
      minecraft.thePlayer.sendQueue.m(c07PacketPlayerDigging);
      minecraft.thePlayer.itemSearch.selectSlot(this.previousSlot);
      this.previousSlot = noSlot;
   }

   public void restoreSlot() {
      this.minedBlockPos = null;
      minecraft.thePlayer.itemSearch.selectSlot(this.previousSlot);
      this.previousSlot = noSlot;
   }

   private int findBestToolSlot(BlockPos pos) {
      int value = minecraft.thePlayer.inventory.currentItem;
      Block block = minecraft.theWorld.getBlockState(pos).getBlock();
      if (block == null) {
         return value;
      }

      float floatValue = 1.0F;

      for (int value2 = 36; value2 < 45; value2++) {
         ItemStack stack = minecraft.thePlayer.inventoryContainer.getSlot(value2).getStack();
         if (stack != null) {
            float floatValue2 = stack.getItem().getStrVsBlock(stack, block);
            if (floatValue2 > floatValue) {
               value = value2 - 36;
               floatValue = floatValue2;
            }
         }
      }

      return value;
   }
}
