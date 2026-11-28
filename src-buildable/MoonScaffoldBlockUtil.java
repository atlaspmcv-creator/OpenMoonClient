import net.minecraft.block.Block;
import net.minecraft.block.BlockBed;
import net.minecraft.block.BlockCake;
import net.minecraft.block.BlockContainer;
import net.minecraft.block.BlockDoor;
import net.minecraft.block.BlockFalling;
import net.minecraft.block.BlockFenceGate;
import net.minecraft.block.BlockSoulSand;
import net.minecraft.block.BlockTNT;
import net.minecraft.block.BlockTrapDoor;
import net.minecraft.block.BlockWorkbench;
import net.minecraft.block.BlockGlass;
import net.minecraft.block.BlockPistonBase;
import net.minecraft.init.Blocks;

public class MoonScaffoldBlockUtil {
   public static boolean isValidBlock(Block block) {
      if (block == null || isInteractableBlock(block)) {
         return false;
      } else {
         return block.getMaterial().blocksMovement() && block.isFullCube()
            ? !(block instanceof BlockFalling) && !(block instanceof BlockTNT) && !(block instanceof BlockSoulSand)
            : false;
      }
   }

   /** Held-block check: glass and pistons are valid scaffold blocks even though glass is not a full cube. */
   public static boolean isPlaceableBlock(Block block) {
      if (block == null) {
         return false;
      }
      if (block instanceof BlockGlass) {
         return true;
      }
      if (block == Blocks.piston || block == Blocks.sticky_piston) {
         return true;
      }
      return isValidBlock(block);
   }

   public static boolean isInteractableBlock(Block block) {
      return block instanceof BlockContainer
         || block instanceof BlockWorkbench
         || block instanceof BlockTrapDoor
         || block instanceof BlockFenceGate
         || block instanceof BlockDoor
         || block instanceof BlockBed
         || block instanceof BlockCake
         || block instanceof BlockPistonBase;
   }
}
