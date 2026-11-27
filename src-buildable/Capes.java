import net.minecraft.entity.player.EntityPlayer;

public class Capes extends Module {
   public Capes(String text, String text2, String text3, ModuleCategory moduleCategory) {
      super(text, text2, text3, moduleCategory);
   }

   public boolean isLocalPlayer(EntityPlayer player) {
      return player == minecraft.thePlayer;
   }
}
