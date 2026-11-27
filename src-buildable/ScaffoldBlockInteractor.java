import lombok.Generated;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.item.ItemStack;
import net.minecraft.network.play.client.C0APacketAnimation;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;

public class ScaffoldBlockInteractor {
   private static final Minecraft minecraft = Minecraft.getMinecraft();
   private final ScaffoldWalk scaffold;

   public void placeBlock(BlockPos pos, EnumFacing facing) {
      ItemStack stack = minecraft.thePlayer.inventory.getCurrentItem();
      if (minecraft.thePlayer.itemSearch.isBlockStack(stack)) {
         Vec3 vec = this.findHitVec(pos, this.scaffold.getRotationController().getRotationState().getRotation());
         if (this.rightClickBlock(stack, pos, facing, vec)) {
            this.swing();
         }
      }
   }

   public void processRightClick() {
      if (!minecraft.playerController.getIsHittingBlock()) {
         minecraft.rightClickDelayTimer = 4;
         boolean flag = true;
         if (minecraft.objectMouseOver != null) {
            switch (minecraft.objectMouseOver.typeOfHit) {
               case ENTITY:
                  if (minecraft.playerController.isPlayerRightClickingOnEntity(minecraft.thePlayer, minecraft.objectMouseOver.entityHit, minecraft.objectMouseOver)) {
                     flag = false;
                  } else if (minecraft.playerController.interactWithEntitySendPacket(minecraft.thePlayer, minecraft.objectMouseOver.entityHit)) {
                     flag = false;
                  }
                  break;
               case BLOCK:
                  ItemStack stack = minecraft.thePlayer.inventory.getCurrentItem();
                  int value = minecraft.thePlayer.inventory.currentItem;
                  BlockPos pos = minecraft.objectMouseOver.getBlockPos();
                  IBlockState state = minecraft.theWorld.getBlockState(pos);
                  if (state.getBlock().getMaterial() != Material.air && pos.equals(this.scaffold.getBlockSearch().getBlockPos())) {
                     int value2 = stack != null ? stack.stackSize : 0;
                     if (minecraft.playerController.onPlayerRightClick(minecraft.thePlayer, minecraft.theWorld, stack, pos, minecraft.objectMouseOver.sideHit, minecraft.objectMouseOver.hitVec)) {
                        flag = false;
                        this.swing();
                     }

                     if (stack == null) {
                        return;
                     }

                     if (stack.stackSize == 0) {
                        minecraft.thePlayer.inventory.mainInventory[value] = null;
                     } else if ((stack.stackSize != value2 || minecraft.playerController.isInCreativeMode()) && this.scaffold.getSwingAfterPlace().getValue()) {
                        minecraft.entityRenderer.itemRenderer.resetEquippedProgress();
                     }
                  }
            }
         }

         if (minecraft.objectMouseOver != null && minecraft.objectMouseOver.typeOfHit == MovingObjectPosition.MovingObjectType.MISS) {
            boolean flag2 = true;
         } else {
            boolean flag3 = false;
         }
      }
   }

   private Vec3 findHitVec(BlockPos pos, Vector2f vector2f) {
      MovingObjectPosition movingObjectPosition = this.rayTrace(vector2f);
      Vec3 vec;
      if (movingObjectPosition == null) {
         vec = new Vec3(pos.getX(), pos.getY(), pos.getZ());
      } else {
         vec = movingObjectPosition.hitVec;
      }

      return vec;
   }

   private MovingObjectPosition rayTrace(Vector2f vector2f) {
      Vec3 vec = minecraft.thePlayer.getPositionEyes(1.0F);
      Vec3 vec2 = MathUtil.vectorFromAngles(vector2f.x(), vector2f.y());
      Vec3 vec3 = vec.add(vec2.fb(minecraft.playerController.getBlockReachDistance()));
      return minecraft.theWorld.rayTraceBlocks(vec, vec3, false);
   }

   private boolean rightClickBlock(ItemStack stack, BlockPos pos, EnumFacing facing, Vec3 vec) {
      return minecraft.playerController.onPlayerRightClick(minecraft.thePlayer, minecraft.theWorld, stack, pos, facing, vec);
   }

   private void swing() {
      this.scaffold.setRotationPending(true);
      if (this.scaffold.getSwingAfterPlace().getValue()) {
         minecraft.thePlayer.swingItem();
      } else {
         minecraft.thePlayer.sendQueue.m(new C0APacketAnimation());
      }
   }

   @Generated
   public ScaffoldBlockInteractor(ScaffoldWalk scaffoldWalk) {
      this.scaffold = scaffoldWalk;
   }
}
