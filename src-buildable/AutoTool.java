import com.moon.events.subscription.Subscribe;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import net.minecraft.network.play.client.C07PacketPlayerDigging;
import net.minecraft.util.BlockPos;
import net.minecraft.world.WorldSettings;

public class AutoTool extends Module {
   public static final int la = 36;
   public static final int lb = 45;
   private final BooleanSetting silent = BooleanSetting.builder("silent").defaultValue("Silent", false).build();
   private BlockPos ld;
   private boolean le = false;
   private static int lf = -1;
   private int lg = lf;

   public AutoTool(String text, String text2, String text3, ModuleCategory moduleCategory) {
      super(text, text2, text3, moduleCategory);
   }

   @Override
   public void onDisable() {
      this.lg = lf;
   }

   @Override
   public void onEnable() {
      this.ld = null;
      this.lg = lf;
   }

   @Subscribe
   public void onTick(TickEvent tickEvent) {
      if (tickEvent.getPhase() == TickEvent.a.PRE && mc.thePlayer != null && mc.thePlayer.ticksExisted <= 2) {
         this.lg = lf;
      }
   }

   @Subscribe
   public void a(CurrentItemEvent currentItemEvent) {
      if (this.silent.getValue() && this.lg != lf && mc.playerController.getCurrentGameType() != WorldSettings.GameType.CREATIVE) {
         currentItemEvent.setCurrentItem(this.lg);
      }
   }

   @Subscribe
   public void a(CurrentSlotEvent currentSlotEvent) {
      if (this.silent.getValue() && this.lg != lf && mc.playerController.getCurrentGameType() != WorldSettings.GameType.CREATIVE) {
         currentSlotEvent.setSlot(this.lg);
      }
   }

   @Subscribe
   public void a(SlotChangeEvent slotChangeEvent) {
      if (this.silent.getValue() && mc.playerController.getCurrentGameType() != WorldSettings.GameType.CREATIVE && this.lg != lf) {
         slotChangeEvent.setCancelled(true);
      }
   }

   @Subscribe
   public void onPacket(PacketEvent packetEvent) {
      if (packetEvent.isOutgoing()) {
         if (packetEvent.getPacket() instanceof C07PacketPlayerDigging c07PacketPlayerDigging && mc.playerController.getCurrentGameType() != WorldSettings.GameType.CREATIVE) {
            if (c07PacketPlayerDigging.getStatus() == C07PacketPlayerDigging.Action.START_DESTROY_BLOCK) {
               this.a(packetEvent, c07PacketPlayerDigging);
            } else {
               this.b(packetEvent, c07PacketPlayerDigging);
            }
         }
      }
   }

   private void a(PacketEvent packetEvent, C07PacketPlayerDigging c07PacketPlayerDigging) {
      this.ld = c07PacketPlayerDigging.getPosition();
      this.lg = mc.thePlayer.inventory.currentItem;
      if (!mc.thePlayer.capabilities.isCreativeMode) {
         BlockPos pos = c07PacketPlayerDigging.getPosition();
         if (pos != null) {
            int value = this.a(pos);
            mc.thePlayer.itemSearch.selectSlot(value);
            mc.playerController.syncCurrentPlayItem();
         }
      }
   }

   private void b(PacketEvent packetEvent, C07PacketPlayerDigging c07PacketPlayerDigging) {
      this.ld = null;
      packetEvent.setCancelled(true);
      mc.thePlayer.sendQueue.m(c07PacketPlayerDigging);
      mc.thePlayer.itemSearch.selectSlot(this.lg);
      this.lg = lf;
   }

   public void hE() {
      this.ld = null;
      mc.thePlayer.itemSearch.selectSlot(this.lg);
      this.lg = lf;
   }

   private int a(BlockPos pos) {
      int value = mc.thePlayer.inventory.currentItem;
      Block block = mc.theWorld.getBlockState(pos).getBlock();
      if (block == null) {
         return value;
      }

      float floatValue = 1.0F;

      for (int value2 = 36; value2 < 45; value2++) {
         ItemStack stack = mc.thePlayer.inventoryContainer.getSlot(value2).getStack();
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
