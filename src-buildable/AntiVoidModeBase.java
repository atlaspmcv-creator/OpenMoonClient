import net.minecraft.util.AxisAlignedBB;

public class AntiVoidModeBase extends ModuleReference<AntiVoid> {
   public AntiVoidModeBase() {
      super(AntiVoid.class);
   }

   public boolean hasGroundBelow() {
      if (ek.thePlayer == null) {
         return true;
      }

      for (int value = 0; value < ek.thePlayer.posY + ek.thePlayer.getEyeHeight(); value++) {
         AxisAlignedBB box = ek.thePlayer.getEntityBoundingBox().offset(0.0, -value, 0.0);
         if (!ek.theWorld.getCollidingBoundingBoxes(ek.thePlayer, box).isEmpty()) {
            return true;
         }
      }

      return false;
   }
}
