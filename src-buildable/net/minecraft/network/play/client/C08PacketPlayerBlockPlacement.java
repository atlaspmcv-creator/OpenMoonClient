package net.minecraft.network.play.client;

import java.io.IOException;
import lombok.Generated;
import net.minecraft.item.ItemStack;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayServer;
import net.minecraft.util.BlockPos;

public class C08PacketPlayerBlockPlacement implements Packet<INetHandlerPlayServer> {
   public static BlockPos field_179726_a = new BlockPos(1, 1, 1);
   private BlockPos position;
   private int placedBlockDirection;
   private ItemStack stack;
   private ItemStack originalStack;
   private float facingX;
   private float facingY;
   private float facingZ;

   public C08PacketPlayerBlockPlacement() {
   }

   public C08PacketPlayerBlockPlacement(ItemStack var1) {
      this(field_179726_a, 255, var1, 0.0F, 0.0F, 0.0F);
   }

   public C08PacketPlayerBlockPlacement(BlockPos var1, int var2, ItemStack var3, float var4, float var5, float var6) {
      this.position = var1;
      this.placedBlockDirection = var2;
      this.stack = var3 != null ? var3.copy() : null;
      this.originalStack = var3;
      this.facingX = var4;
      this.facingY = var5;
      this.facingZ = var6;
   }

   @Override
   public void readPacketData(PacketBuffer var1) throws IOException {
      this.position = var1.readBlockPos();
      this.placedBlockDirection = var1.readUnsignedByte();
      this.stack = var1.readItemStackFromBuffer();
      this.facingX = var1.readUnsignedByte() / 16.0F;
      this.facingY = var1.readUnsignedByte() / 16.0F;
      this.facingZ = var1.readUnsignedByte() / 16.0F;
   }

   @Override
   public void writePacketData(PacketBuffer var1) throws IOException {
      var1.writeBlockPos(this.position);
      var1.writeByte(this.placedBlockDirection);
      var1.writeItemStackToBuffer(this.stack);
      var1.writeByte((int)(this.facingX * 16.0F));
      var1.writeByte((int)(this.facingY * 16.0F));
      var1.writeByte((int)(this.facingZ * 16.0F));
   }

   public void processPacket(INetHandlerPlayServer var1) {
      var1.processPlayerBlockPlacement(this);
   }

   public BlockPos getPosition() {
      return this.position;
   }

   public int getPlacedBlockDirection() {
      return this.placedBlockDirection;
   }

   public ItemStack getStack() {
      return this.stack;
   }

   public float getPlacedBlockOffsetX() {
      return this.facingX;
   }

   public float getPlacedBlockOffsetY() {
      return this.facingY;
   }

   public float getPlacedBlockOffsetZ() {
      return this.facingZ;
   }

   @Generated
   public BlockPos anv() {
      return this.position;
   }

   @Generated
   public int anB() {
      return this.placedBlockDirection;
   }

   @Generated
   public ItemStack anC() {
      return this.stack;
   }

   @Generated
   public ItemStack anD() {
      return this.originalStack;
   }

   @Generated
   public float anE() {
      return this.facingX;
   }

   @Generated
   public float anF() {
      return this.facingY;
   }

   @Generated
   public float anG() {
      return this.facingZ;
   }

   @Generated
   public C08PacketPlayerBlockPlacement U(BlockPos var1) {
      this.position = var1;
      return this;
   }

   @Generated
   public C08PacketPlayerBlockPlacement gy(int var1) {
      this.placedBlockDirection = var1;
      return this;
   }

   @Generated
   public C08PacketPlayerBlockPlacement aN(ItemStack var1) {
      this.stack = var1;
      return this;
   }

   @Generated
   public C08PacketPlayerBlockPlacement aO(ItemStack var1) {
      this.originalStack = var1;
      return this;
   }

   @Generated
   public C08PacketPlayerBlockPlacement ex(float var1) {
      this.facingX = var1;
      return this;
   }

   @Generated
   public C08PacketPlayerBlockPlacement ey(float var1) {
      this.facingY = var1;
      return this;
   }

   @Generated
   public C08PacketPlayerBlockPlacement ez(float var1) {
      this.facingZ = var1;
      return this;
   }
}
