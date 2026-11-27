package net.minecraft.tileentity;

import io.netty.buffer.ByteBuf;
import net.minecraft.command.CommandResultStats;
import net.minecraft.command.server.CommandBlockLogic;
import net.minecraft.entity.Entity;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.S35PacketUpdateTileEntity;
import net.minecraft.util.BlockPos;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;

public class TileEntityCommandBlock extends TileEntity {
   private final CommandBlockLogic commandBlockLogic = new CommandBlockLogic() {
      public BlockPos Hb() {
         return TileEntityCommandBlock.this.pos;
      }

      public Vec3 ZR() {
         return new Vec3(
            TileEntityCommandBlock.this.pos.getX() + 0.5, TileEntityCommandBlock.this.pos.getY() + 0.5, TileEntityCommandBlock.this.pos.getZ() + 0.5
         );
      }

      public World ZS() {
         return TileEntityCommandBlock.this.getWorld();
      }

      public void dY(String var1) {
         super.setCommand(var1);
         TileEntityCommandBlock.this.markDirty();
      }

      public void aaj() {
         TileEntityCommandBlock.this.getWorld().v(TileEntityCommandBlock.this.pos);
      }

      @Override
      public int aak() {
         return 0;
      }

      public void a(ByteBuf var1) {
         var1.writeInt(TileEntityCommandBlock.this.pos.getX());
         var1.writeInt(TileEntityCommandBlock.this.pos.getY());
         var1.writeInt(TileEntityCommandBlock.this.pos.getZ());
      }

      public Entity ZT() {
         return null;
      }
   };

   @Override
   public void writeToNBT(NBTTagCompound var1) {
      super.writeToNBT(var1);
      this.commandBlockLogic.writeDataToNBT(var1);
   }

   @Override
   public void readFromNBT(NBTTagCompound var1) {
      super.readFromNBT(var1);
      this.commandBlockLogic.readDataFromNBT(var1);
   }

   @Override
   public Packet getDescriptionPacket() {
      NBTTagCompound var1 = new NBTTagCompound();
      this.writeToNBT(var1);
      return new S35PacketUpdateTileEntity(this.pos, 2, var1);
   }

   @Override
   public boolean func_183000_F() {
      return true;
   }

   public CommandBlockLogic getCommandBlockLogic() {
      return this.commandBlockLogic;
   }

   public CommandResultStats getCommandResultStats() {
      return this.commandBlockLogic.getCommandResultStats();
   }
}
