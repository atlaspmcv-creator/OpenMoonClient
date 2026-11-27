import java.util.ArrayList;
import java.util.List;
import lombok.Generated;
import net.minecraft.block.Block;
import net.minecraft.block.BlockFalling;
import net.minecraft.block.BlockSand;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.Vec3;
import net.minecraft.util.Vector3d;

public class ScaffoldBlockSearch {
   private final Minecraft minecraft = Minecraft.getMinecraft();
   private final List<Vector3d> offsets = new ArrayList<>();
   private BlockPos blockPos;
   private EnumFacing facing;

   public ScaffoldBlockSearch() {
      for (int value = -5; value <= 5; value++) {
         for (int value2 = 0; value2 > -3; value2--) {
            for (int value3 = -5; value3 <= 5; value3++) {
               this.offsets.add(new Vector3d(value, value2, value3));
            }
         }
      }
   }

   public void search(BlockPos pos, double doubleValue) {
      BlockPos pos2 = null;
      double doubleValue2 = 2.147483647E9;

      for (Vector3d vector3d : this.offsets) {
         BlockPos pos3 = pos.add(vector3d.x, vector3d.y, vector3d.z);
         Vec3 vec = new Vec3(pos3.getX() + 0.5F, pos3.getY() + 0.5F, pos3.getZ() + 0.5F);
         double doubleValue3 = this.minecraft.thePlayer.getPositionVector().distanceTo(vec);
         Block block = this.minecraft.theWorld.getBlockState(pos3).getBlock();
         if (this.isValidBlock(block, pos3) && doubleValue3 <= doubleValue && doubleValue3 < doubleValue2) {
            pos2 = pos3;
            doubleValue2 = doubleValue3;
         }
      }

      if (pos2 != null) {
         EnumFacing facing2 = EnumFacing.getFacingFromVector(pos.getX() - pos2.getX(), pos.getY() - pos2.getY(), pos.getZ() - pos2.getZ());
         if (facing2 != null) {
            this.blockPos = pos2;
            this.facing = facing2;
            return;
         }
      }

      this.blockPos = null;
      this.facing = null;
   }

   private boolean isValidBlock(Block block, BlockPos pos) {
      if (MoonScaffoldBlockUtil.isInteractableBlock(block)) {
         return false;
      }

      if (block instanceof BlockFalling) {
         if (!(block instanceof BlockSand)) {
            return false;
         }

         IBlockState state = this.minecraft.theWorld.getBlockState(pos.down(1));
         Block block2 = state.getBlock();
         return block2.getMaterial() != Material.air && !(block2 instanceof BlockFalling);
      } else {
         return block.getMaterial().blocksMovement();
      }
   }

   @Generated
   public Minecraft getMc() {
      return this.minecraft;
   }

   @Generated
   public List<Vector3d> getOffsets() {
      return this.offsets;
   }

   @Generated
   public BlockPos getBlockPos() {
      return this.blockPos;
   }

   @Generated
   public EnumFacing getFacing() {
      return this.facing;
   }
}
