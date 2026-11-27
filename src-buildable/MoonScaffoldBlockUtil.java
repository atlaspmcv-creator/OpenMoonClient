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

   public static boolean isInteractableBlock(Block block) {
      return block instanceof BlockContainer
         || block instanceof BlockWorkbench
         || block instanceof BlockTrapDoor
         || block instanceof BlockFenceGate
         || block instanceof BlockDoor
         || block instanceof BlockBed
         || block instanceof BlockCake;
   }
}
