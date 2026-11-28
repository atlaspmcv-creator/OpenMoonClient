import net.minecraft.block.Block;
import net.minecraft.client.Minecraft;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.Vec3;

/** Small block/item helpers used by the ported Scaffold. Kept free of Adapt-only types. */
public final class ScaffoldBlockUtil {
   private static final Minecraft mc = Minecraft.getMinecraft();

   private ScaffoldBlockUtil() {
   }

   public static boolean isReplaceableAt(BlockPos pos) {
      return pos != null && mc.theWorld != null && mc.theWorld.getBlockState(pos).getBlock().isReplaceable(mc.theWorld, pos);
   }

   public static boolean isInteractableAt(BlockPos pos) {
      return pos != null && mc.theWorld != null && isInteractable(mc.theWorld.getBlockState(pos).getBlock());
   }

   public static boolean isInteractable(Block block) {
      return block != null && (MoonScaffoldBlockUtil.isInteractableBlock(block) || block.Gm());
   }

   public static boolean isSuitableFullBlock(Block block) {
      return block != null && MoonScaffoldBlockUtil.isValidBlock(block);
   }

   public static boolean isPlaceableBlockStack(ItemStack stack) {
      if (stack == null || !(stack.getItem() instanceof ItemBlock)) {
         return false;
      }
      Block block = ((ItemBlock)stack.getItem()).getBlock();
      return MoonScaffoldBlockUtil.isPlaceableBlock(block);
   }

   public static boolean isHoldingPlaceableBlock() {
      return mc.thePlayer != null && isPlaceableBlockStack(mc.thePlayer.inventory.getCurrentItem());
   }

   /** A random point on the clicked face, used by the extra-place fallback trace. */
   public static Vec3 randomFacePoint(BlockPos pos, EnumFacing face) {
      double x = 0.5;
      double y = 0.5;
      double z = 0.5;
      double a = 0.1 + Math.random() * 0.8;
      double b = 0.1 + Math.random() * 0.8;
      switch (face) {
         case NORTH:
            x = a;
            y = b;
            z = 0.0;
            break;
         case SOUTH:
            x = a;
            y = b;
            z = 1.0;
            break;
         case WEST:
            x = 0.0;
            y = a;
            z = b;
            break;
         case EAST:
            x = 1.0;
            y = a;
            z = b;
            break;
         case DOWN:
            x = a;
            y = 0.0;
            z = b;
            break;
         case UP:
            x = a;
            y = 1.0;
            z = b;
            break;
         default:
            break;
      }
      return new Vec3(pos.getX() + x, pos.getY() + y, pos.getZ() + z);
   }
}
