import net.minecraft.client.Minecraft;

public abstract class ScaffoldTowerHandler {
   protected static final Minecraft minecraft = Minecraft.getMinecraft();

   public abstract void onUpdate(UpdateEvent updateEvent);

   public abstract void onMove(MoveEvent moveEvent);

   public abstract void tower();

   protected boolean canTower() {
      return minecraft.gameSettings.keyBindJump.isKeyDown() && minecraft.thePlayer.itemSearch.isBlockStack(minecraft.thePlayer.inventory.getCurrentItem());
   }
}
