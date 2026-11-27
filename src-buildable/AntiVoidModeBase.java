import net.minecraft.util.AxisAlignedBB;

public class AntiVoidModeBase extends ModuleReference<AntiVoid> {
   public AntiVoidModeBase() {
      super(AntiVoid.class);
   }

   public boolean hasGroundBelow() {
      if (minecraft.thePlayer == null) {
         return true;
      }

      for (int value = 0; value < minecraft.thePlayer.posY + minecraft.thePlayer.getEyeHeight(); value++) {
         AxisAlignedBB box = minecraft.thePlayer.getEntityBoundingBox().offset(0.0, -value, 0.0);
         if (!minecraft.theWorld.getCollidingBoundingBoxes(minecraft.thePlayer, box).isEmpty()) {
            return true;
         }
      }

      return false;
   }
}
