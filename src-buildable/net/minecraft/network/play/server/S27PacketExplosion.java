package net.minecraft.network.play.server;

import com.google.common.collect.Lists;
import java.io.IOException;
import java.util.List;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;
import net.minecraft.util.BlockPos;
import net.minecraft.util.Vec3;

public class S27PacketExplosion implements Packet<INetHandlerPlayClient> {
   private double posX;
   private double posY;
   private double posZ;
   private float strength;
   private List<BlockPos> affectedBlockPositions;
   private float relativeX;
   private float relativeY;
   private float relativeZ;

   public S27PacketExplosion() {
   }

   public S27PacketExplosion(double var1, double var3, double var5, float var7, List<BlockPos> var8, Vec3 var9) {
      this.posX = var1;
      this.posY = var3;
      this.posZ = var5;
      this.strength = var7;
      this.affectedBlockPositions = Lists.newArrayList(var8);
      if (var9 != null) {
         this.relativeX = (float)var9.xCoord;
         this.relativeY = (float)var9.yCoord;
         this.relativeZ = (float)var9.zCoord;
      }
   }

   @Override
   public void readPacketData(PacketBuffer var1) throws IOException {
      this.posX = var1.readFloat();
      this.posY = var1.readFloat();
      this.posZ = var1.readFloat();
      this.strength = var1.readFloat();
      int var2 = var1.readInt();
      this.affectedBlockPositions = Lists.newArrayListWithCapacity(var2);
      int var3 = (int)this.posX;
      int var4 = (int)this.posY;
      int var5 = (int)this.posZ;

      for (int var6 = 0; var6 < var2; var6++) {
         int var7 = var1.readByte() + var3;
         int var8 = var1.readByte() + var4;
         int var9 = var1.readByte() + var5;
         this.affectedBlockPositions.add(new BlockPos(var7, var8, var9));
      }

      this.relativeX = var1.readFloat();
      this.relativeY = var1.readFloat();
      this.relativeZ = var1.readFloat();
   }

   @Override
   public void writePacketData(PacketBuffer var1) throws IOException {
      var1.writeFloat((float)this.posX);
      var1.writeFloat((float)this.posY);
      var1.writeFloat((float)this.posZ);
      var1.writeFloat(this.strength);
      var1.writeInt(this.affectedBlockPositions.size());
      int var2 = (int)this.posX;
      int var3 = (int)this.posY;
      int var4 = (int)this.posZ;

      for (BlockPos var6 : this.affectedBlockPositions) {
         int var7 = var6.getX() - var2;
         int var8 = var6.getY() - var3;
         int var9 = var6.getZ() - var4;
         var1.writeByte(var7);
         var1.writeByte(var8);
         var1.writeByte(var9);
      }

      var1.writeFloat(this.relativeX);
      var1.writeFloat(this.relativeY);
      var1.writeFloat(this.relativeZ);
   }

   public void processPacket(INetHandlerPlayClient var1) {
      var1.handleExplosion(this);
   }

   public float func_149149_c() {
      return this.relativeX;
   }

   public float func_149144_d() {
      return this.relativeY;
   }

   public float func_149147_e() {
      return this.relativeZ;
   }

   public void ad(double var1) {
      this.posX = var1;
   }

   public void ae(double var1) {
      this.posY = var1;
   }

   public void af(double var1) {
      this.posZ = var1;
   }

   public void eH(float var1) {
      this.strength = var1;
   }

   public void B(List<BlockPos> var1) {
      this.affectedBlockPositions = var1;
   }

   public void eI(float var1) {
      this.relativeX = var1;
   }

   public void eJ(float var1) {
      this.relativeY = var1;
   }

   public void eK(float var1) {
      this.relativeZ = var1;
   }

   public double getX() {
      return this.posX;
   }

   public double getY() {
      return this.posY;
   }

   public double getZ() {
      return this.posZ;
   }

   public float getStrength() {
      return this.strength;
   }

   public List<BlockPos> getAffectedBlockPositions() {
      return this.affectedBlockPositions;
   }
}
