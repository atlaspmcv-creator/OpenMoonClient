package net.minecraft.network.play.client;

import java.io.IOException;
import lombok.Generated;
import net.minecraft.entity.Entity;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayServer;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;

public class C02PacketUseEntity implements Packet<INetHandlerPlayServer> {
   private int entityId;
   private C02PacketUseEntity.Action action;
   private Vec3 hitVec;

   public C02PacketUseEntity() {
   }

   public C02PacketUseEntity(Entity var1, C02PacketUseEntity.Action var2) {
      this.entityId = var1.getEntityId();
      this.action = var2;
      this.hitVec = new Vec3(0.0, 0.0, 0.0);
   }

   public C02PacketUseEntity(int var1, C02PacketUseEntity.Action var2) {
      this.entityId = var1;
      this.action = var2;
      this.hitVec = new Vec3(0.0, 0.0, 0.0);
   }

   public C02PacketUseEntity(int var1, Vec3 var2) {
      this(var1, C02PacketUseEntity.Action.INTERACT_AT);
      this.hitVec = var2;
   }

   public C02PacketUseEntity(Entity var1, Vec3 var2) {
      this(var1, C02PacketUseEntity.Action.INTERACT_AT);
      this.hitVec = var2;
   }

   @Override
   public void readPacketData(PacketBuffer var1) throws IOException {
      this.entityId = var1.readVarIntFromBuffer();
      this.action = var1.readEnumValue(C02PacketUseEntity.Action.class);
      if (this.action == C02PacketUseEntity.Action.INTERACT_AT) {
         this.hitVec = new Vec3(var1.readFloat(), var1.readFloat(), var1.readFloat());
      }
   }

   @Override
   public void writePacketData(PacketBuffer var1) throws IOException {
      var1.writeVarIntToBuffer(this.entityId);
      var1.writeEnumValue(this.action);
      if (this.action == C02PacketUseEntity.Action.INTERACT_AT) {
         var1.writeFloat((float)this.hitVec.xCoord);
         var1.writeFloat((float)this.hitVec.yCoord);
         var1.writeFloat((float)this.hitVec.zCoord);
      }
   }

   public void processPacket(INetHandlerPlayServer var1) {
      var1.processUseEntity(this);
   }

   public Entity getEntityFromWorld(World var1) {
      return var1.getEntityByID(this.entityId);
   }

   public C02PacketUseEntity.Action getAction() {
      return this.action;
   }

   public Vec3 getHitVec() {
      return this.hitVec;
   }

   @Generated
   public C02PacketUseEntity gx(int var1) {
      this.entityId = var1;
      return this;
   }

   @Generated
   public C02PacketUseEntity a(C02PacketUseEntity.Action var1) {
      this.action = var1;
      return this;
   }

   @Generated
   public C02PacketUseEntity h(Vec3 var1) {
      this.hitVec = var1;
      return this;
   }

   @Generated
   public Vec3 anj() {
      return this.hitVec;
   }

   @Generated
   public int fx() {
      return this.entityId;
   }

   @Generated
   public C02PacketUseEntity.Action ank() {
      return this.action;
   }

   public enum Action {
      INTERACT,
      ATTACK,
      INTERACT_AT;
   }
}
