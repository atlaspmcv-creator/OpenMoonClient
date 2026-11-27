package net.minecraft.network.play.client;

import java.io.IOException;
import lombok.Generated;
import net.minecraft.item.ItemStack;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayServer;

public class C0EPacketClickWindow implements Packet<INetHandlerPlayServer> {
   private int windowId;
   private int slotId;
   private int usedButton;
   private short actionNumber;
   private ItemStack clickedItem;
   private int mode;

   public C0EPacketClickWindow() {
   }

   public C0EPacketClickWindow(int var1, int var2, int var3, int var4, ItemStack var5, short var6) {
      this.windowId = var1;
      this.slotId = var2;
      this.usedButton = var3;
      this.clickedItem = var5 != null ? var5.copy() : null;
      this.actionNumber = var6;
      this.mode = var4;
   }

   public void processPacket(INetHandlerPlayServer var1) {
      var1.processClickWindow(this);
   }

   @Override
   public void readPacketData(PacketBuffer var1) throws IOException {
      this.windowId = var1.readByte();
      this.slotId = var1.readShort();
      this.usedButton = var1.readByte();
      this.actionNumber = var1.readShort();
      this.mode = var1.readByte();
      this.clickedItem = var1.readItemStackFromBuffer();
   }

   @Override
   public void writePacketData(PacketBuffer var1) throws IOException {
      var1.writeByte(this.windowId);
      var1.writeShort(this.slotId);
      var1.writeByte(this.usedButton);
      var1.writeShort(this.actionNumber);
      var1.writeByte(this.mode);
      var1.writeItemStackToBuffer(this.clickedItem);
   }

   public int getWindowId() {
      return this.windowId;
   }

   public int getSlotId() {
      return this.slotId;
   }

   public int getUsedButton() {
      return this.usedButton;
   }

   public short getActionNumber() {
      return this.actionNumber;
   }

   public ItemStack getClickedItem() {
      return this.clickedItem;
   }

   public int getMode() {
      return this.mode;
   }

   @Generated
   public int anU() {
      return this.windowId;
   }

   @Generated
   public int anI() {
      return this.slotId;
   }

   @Generated
   public int aoa() {
      return this.usedButton;
   }

   @Generated
   public short aob() {
      return this.actionNumber;
   }

   @Generated
   public ItemStack aoc() {
      return this.clickedItem;
   }

   @Generated
   public int ve() {
      return this.mode;
   }

   @Generated
   public C0EPacketClickWindow gD(int var1) {
      this.windowId = var1;
      return this;
   }

   @Generated
   public C0EPacketClickWindow gE(int var1) {
      this.slotId = var1;
      return this;
   }

   @Generated
   public C0EPacketClickWindow gF(int var1) {
      this.usedButton = var1;
      return this;
   }

   @Generated
   public C0EPacketClickWindow a(short var1) {
      this.actionNumber = var1;
      return this;
   }

   @Generated
   public C0EPacketClickWindow aP(ItemStack var1) {
      this.clickedItem = var1;
      return this;
   }

   @Generated
   public C0EPacketClickWindow gG(int var1) {
      this.mode = var1;
      return this;
   }
}
