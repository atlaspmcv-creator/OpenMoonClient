package net.minecraft.network.play.client;

import java.io.IOException;
import lombok.Generated;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayServer;

public class C03PacketPlayer implements Packet<INetHandlerPlayServer> {
   protected double x;
   protected double y;
   protected double z;
   protected float yaw;
   protected float pitch;
   protected boolean onGround;
   protected boolean moving;
   protected boolean rotating;
   protected boolean teleport;

   public C03PacketPlayer() {
   }

   public C03PacketPlayer(boolean var1) {
      this.onGround = var1;
   }

   public void processPacket(INetHandlerPlayServer var1) {
      var1.processPlayer(this);
   }

   @Override
   public void readPacketData(PacketBuffer var1) throws IOException {
      this.onGround = var1.readUnsignedByte() != 0;
   }

   @Override
   public void writePacketData(PacketBuffer var1) throws IOException {
      var1.writeByte(this.onGround ? 1 : 0);
   }

   public double getPositionX() {
      return this.x;
   }

   public double getPositionY() {
      return this.y;
   }

   public double getPositionZ() {
      return this.z;
   }

   public float getYaw() {
      return this.yaw;
   }

   public float getPitch() {
      return this.pitch;
   }

   public boolean isOnGround() {
      return this.onGround;
   }

   public boolean isMoving() {
      return this.moving;
   }

   public boolean getRotating() {
      return this.rotating;
   }

   public void setMoving(boolean var1) {
      this.moving = var1;
   }

   public boolean anq() {
      return this.teleport;
   }

   public void cZ(boolean var1) {
      this.teleport = var1;
   }

   @Generated
   public double cX() {
      return this.x;
   }

   @Generated
   public double cY() {
      return this.y;
   }

   @Generated
   public double cZ() {
      return this.z;
   }

   @Generated
   public float cO() {
      return this.yaw;
   }

   @Generated
   public float df() {
      return this.pitch;
   }

   @Generated
   public boolean Fv() {
      return this.onGround;
   }

   @Generated
   public boolean anr() {
      return this.moving;
   }

   @Generated
   public boolean ans() {
      return this.rotating;
   }

   @Generated
   public boolean ant() {
      return this.teleport;
   }

   @Generated
   public C03PacketPlayer X(double var1) {
      this.x = var1;
      return this;
   }

   @Generated
   public C03PacketPlayer Y(double var1) {
      this.y = var1;
      return this;
   }

   @Generated
   public C03PacketPlayer Z(double var1) {
      this.z = var1;
      return this;
   }

   @Generated
   public C03PacketPlayer ev(float var1) {
      this.yaw = var1;
      return this;
   }

   @Generated
   public C03PacketPlayer ew(float var1) {
      this.pitch = var1;
      return this;
   }

   @Generated
   public C03PacketPlayer da(boolean var1) {
      this.onGround = var1;
      return this;
   }

   @Generated
   public C03PacketPlayer db(boolean var1) {
      this.moving = var1;
      return this;
   }

   @Generated
   public C03PacketPlayer dc(boolean var1) {
      this.rotating = var1;
      return this;
   }

   @Generated
   public C03PacketPlayer dd(boolean var1) {
      this.teleport = var1;
      return this;
   }

   public static class C04PacketPlayerPosition extends C03PacketPlayer {
      public C04PacketPlayerPosition() {
         this.moving = true;
      }

      public C04PacketPlayerPosition(double var1, double var3, double var5, boolean var7) {
         this.x = var1;
         this.y = var3;
         this.z = var5;
         this.onGround = var7;
         this.moving = true;
      }

      @Override
      public void readPacketData(PacketBuffer var1) throws IOException {
         this.x = var1.readDouble();
         this.y = var1.readDouble();
         this.z = var1.readDouble();
         super.readPacketData(var1);
      }

      @Override
      public void writePacketData(PacketBuffer var1) throws IOException {
         var1.writeDouble(this.x);
         var1.writeDouble(this.y);
         var1.writeDouble(this.z);
         super.writePacketData(var1);
      }
   }

   public static class C05PacketPlayerLook extends C03PacketPlayer {
      public C05PacketPlayerLook() {
         this.rotating = true;
      }

      public C05PacketPlayerLook(float var1, float var2, boolean var3) {
         this.yaw = var1;
         this.pitch = var2;
         this.onGround = var3;
         this.rotating = true;
      }

      @Override
      public void readPacketData(PacketBuffer var1) throws IOException {
         this.yaw = var1.readFloat();
         this.pitch = var1.readFloat();
         super.readPacketData(var1);
      }

      @Override
      public void writePacketData(PacketBuffer var1) throws IOException {
         var1.writeFloat(this.yaw);
         var1.writeFloat(this.pitch);
         super.writePacketData(var1);
      }
   }

   public static class C06PacketPlayerPosLook extends C03PacketPlayer {
      public C06PacketPlayerPosLook() {
         this.moving = true;
         this.rotating = true;
      }

      public C06PacketPlayerPosLook(double var1, double var3, double var5, float var7, float var8, boolean var9) {
         this.x = var1;
         this.y = var3;
         this.z = var5;
         this.yaw = var7;
         this.pitch = var8;
         this.onGround = var9;
         this.rotating = true;
         this.moving = true;
      }

      @Override
      public void readPacketData(PacketBuffer var1) throws IOException {
         this.x = var1.readDouble();
         this.y = var1.readDouble();
         this.z = var1.readDouble();
         this.yaw = var1.readFloat();
         this.pitch = var1.readFloat();
         super.readPacketData(var1);
      }

      @Override
      public void writePacketData(PacketBuffer var1) throws IOException {
         var1.writeDouble(this.x);
         var1.writeDouble(this.y);
         var1.writeDouble(this.z);
         var1.writeFloat(this.yaw);
         var1.writeFloat(this.pitch);
         super.writePacketData(var1);
      }
   }
}
