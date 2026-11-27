package net.minecraft.network.play.client;

import java.io.IOException;
import lombok.Generated;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayServer;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;

public class C07PacketPlayerDigging implements Packet<INetHandlerPlayServer> {
   private BlockPos position;
   private EnumFacing facing;
   private C07PacketPlayerDigging.Action status;

   public C07PacketPlayerDigging() {
   }

   public C07PacketPlayerDigging(C07PacketPlayerDigging.Action var1, BlockPos var2, EnumFacing var3) {
      this.status = var1;
      this.position = var2;
      this.facing = var3;
   }

   @Override
   public void readPacketData(PacketBuffer var1) throws IOException {
      this.status = var1.readEnumValue(C07PacketPlayerDigging.Action.class);
      this.position = var1.readBlockPos();
      this.facing = EnumFacing.getFront(var1.readUnsignedByte());
   }

   @Override
   public void writePacketData(PacketBuffer var1) throws IOException {
      var1.writeEnumValue(this.status);
      var1.writeBlockPos(this.position);
      var1.writeByte(this.facing.getIndex());
   }

   public void processPacket(INetHandlerPlayServer var1) {
      var1.processPlayerDigging(this);
   }

   public BlockPos getPosition() {
      return this.position;
   }

   public EnumFacing getFacing() {
      return this.facing;
   }

   public C07PacketPlayerDigging.Action getStatus() {
      return this.status;
   }

   @Generated
   public BlockPos anv() {
      return this.position;
   }

   @Generated
   public EnumFacing jt() {
      return this.facing;
   }

   @Generated
   public C07PacketPlayerDigging.Action anw() {
      return this.status;
   }

   @Generated
   public C07PacketPlayerDigging T(BlockPos var1) {
      this.position = var1;
      return this;
   }

   @Generated
   public C07PacketPlayerDigging q(EnumFacing var1) {
      this.facing = var1;
      return this;
   }

   @Generated
   public C07PacketPlayerDigging a(C07PacketPlayerDigging.Action var1) {
      this.status = var1;
      return this;
   }

   public enum Action {
      START_DESTROY_BLOCK,
      ABORT_DESTROY_BLOCK,
      STOP_DESTROY_BLOCK,
      DROP_ALL_ITEMS,
      DROP_ITEM,
      RELEASE_USE_ITEM;
   }
}
