import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.multiplayer.PlayerControllerMP;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;

public class PlayerControllerOF extends PlayerControllerMP {
   private boolean bbq = false;
   private BlockPos bbr = null;
   private Entity bbs = null;

   public PlayerControllerOF(Minecraft mc, NetHandlerPlayClient netHandlerPlayClient) {
      super(mc, netHandlerPlayClient);
   }

   public boolean clickBlock(BlockPos pos, EnumFacing facing) {
      this.bbq = true;
      this.bbr = pos;
      boolean flag = super.clickBlock(pos, facing);
      this.bbq = false;
      return flag;
   }

   public boolean onPlayerDamageBlock(BlockPos pos, EnumFacing facing) {
      this.bbq = true;
      this.bbr = pos;
      boolean flag = super.onPlayerDamageBlock(pos, facing);
      this.bbq = false;
      return flag;
   }

   public boolean sendUseItem(EntityPlayer player, World world, ItemStack stack) {
      this.bbq = true;
      boolean flag = super.sendUseItem(player, world, stack);
      this.bbq = false;
      return flag;
   }

   public boolean onPlayerRightClick(EntityPlayerSP entityPlayerSP, WorldClient worldClient, ItemStack stack, BlockPos pos, EnumFacing facing, Vec3 vec) {
      this.bbq = true;
      this.bbr = pos;
      boolean flag = super.onPlayerRightClick(entityPlayerSP, worldClient, stack, pos, facing, vec);
      this.bbq = false;
      return flag;
   }

   public boolean interactWithEntitySendPacket(EntityPlayer player, Entity entity) {
      this.bbs = entity;
      return super.interactWithEntitySendPacket(player, entity);
   }

   public boolean isPlayerRightClickingOnEntity(EntityPlayer player, Entity entity, MovingObjectPosition movingObjectPosition) {
      this.bbs = entity;
      return super.isPlayerRightClickingOnEntity(player, entity, movingObjectPosition);
   }

   public boolean isActing() {
      return this.bbq;
   }

   public BlockPos getLastClickBlockPos() {
      return this.bbr;
   }

   public Entity getLastClickEntity() {
      return this.bbs;
   }
}
