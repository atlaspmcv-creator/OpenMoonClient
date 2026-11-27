import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumChatFormatting;

public class Teams extends Module {
   private final BooleanSetting name = BooleanSetting.builder("name").defaultValue("Name", true).build();
   private final BooleanSetting team = BooleanSetting.builder("team").defaultValue("Scoreboard team", true).build();
   private final BooleanSetting wool = BooleanSetting.builder("wool").defaultValue("Check for wool", true).build();

   public Teams(String text, String text2, String text3, ModuleCategory moduleCategory) {
      super(text, text2, text3, moduleCategory);
   }

   public boolean d(EntityPlayer player) {
      EnumChatFormatting enumChatFormatting = this.e(mc.thePlayer);
      EnumChatFormatting enumChatFormatting2 = this.e(player);
      if (enumChatFormatting != null && enumChatFormatting == enumChatFormatting2 && this.name.getValue()) {
         return true;
      } else if (mc.thePlayer.getTeam() != null && this.team.getValue() && player.isOnSameTeam(mc.thePlayer)) {
         return true;
      } else {
         ItemStack stack = mc.thePlayer.inventory.armorInventory[3];
         if (stack != null && this.wool.getValue()) {
            Item item = stack.getItem();
            return item instanceof ItemBlock && ItemStack.areItemStacksEqual(stack, player.inventory.armorInventory[3]);
         } else {
            return false;
         }
      }
   }

   private EnumChatFormatting e(EntityPlayer player) {
      if (player.getDisplayName() == null) {
         return null;
      }

      for (EnumChatFormatting enumChatFormatting : EnumChatFormatting.values()) {
         if (enumChatFormatting != EnumChatFormatting.RESET && player.getDisplayName().azW().substring(0, 2).contains(enumChatFormatting.toString())) {
            return enumChatFormatting;
         }
      }

      return null;
   }
}
