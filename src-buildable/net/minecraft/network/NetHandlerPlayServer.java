package net.minecraft.network;

import com.google.common.collect.Lists;
import com.google.common.primitives.Doubles;
import com.google.common.primitives.Floats;
import com.google.common.util.concurrent.Futures;
import io.netty.buffer.Unpooled;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import net.minecraft.block.material.Material;
import net.minecraft.command.server.CommandBlockLogic;
import net.minecraft.crash.CrashReport;
import net.minecraft.crash.CrashReportCategory;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityMinecartCommandBlock;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.item.EntityXPOrb;
import net.minecraft.entity.passive.EntityHorse;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.init.Items;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.ContainerBeacon;
import net.minecraft.inventory.ContainerMerchant;
import net.minecraft.inventory.ContainerRepair;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemEditableBook;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemWritableBook;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagString;
import net.minecraft.network.play.INetHandlerPlayServer;
import net.minecraft.network.play.client.C00PacketKeepAlive;
import net.minecraft.network.play.client.C01PacketChatMessage;
import net.minecraft.network.play.client.C02PacketUseEntity;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.network.play.client.C07PacketPlayerDigging;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;
import net.minecraft.network.play.client.C09PacketHeldItemChange;
import net.minecraft.network.play.client.C0APacketAnimation;
import net.minecraft.network.play.client.C0BPacketEntityAction;
import net.minecraft.network.play.client.C0CPacketInput;
import net.minecraft.network.play.client.C0DPacketCloseWindow;
import net.minecraft.network.play.client.C0EPacketClickWindow;
import net.minecraft.network.play.client.C0FPacketConfirmTransaction;
import net.minecraft.network.play.client.C10PacketCreativeInventoryAction;
import net.minecraft.network.play.client.C11PacketEnchantItem;
import net.minecraft.network.play.client.C12PacketUpdateSign;
import net.minecraft.network.play.client.C13PacketPlayerAbilities;
import net.minecraft.network.play.client.C14PacketTabComplete;
import net.minecraft.network.play.client.C15PacketClientSettings;
import net.minecraft.network.play.client.C16PacketClientStatus;
import net.minecraft.network.play.client.C17PacketCustomPayload;
import net.minecraft.network.play.client.C18PacketSpectate;
import net.minecraft.network.play.client.C19PacketResourcePackStatus;
import net.minecraft.network.play.server.S00PacketKeepAlive;
import net.minecraft.network.play.server.S02PacketChat;
import net.minecraft.network.play.server.S07PacketRespawn;
import net.minecraft.network.play.server.S08PacketPlayerPosLook;
import net.minecraft.network.play.server.S18PacketEntityTeleport;
import net.minecraft.network.play.server.S23PacketBlockChange;
import net.minecraft.network.play.server.S2FPacketSetSlot;
import net.minecraft.network.play.server.S32PacketConfirmTransaction;
import net.minecraft.network.play.server.S3APacketTabComplete;
import net.minecraft.network.play.server.S40PacketDisconnect;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.management.UserListBansEntry;
import net.minecraft.stats.AchievementList;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityCommandBlock;
import net.minecraft.tileentity.TileEntitySign;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ChatAllowedCharacters;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.ITickable;
import net.minecraft.util.IntHashMap;
import net.minecraft.util.ReportedException;
import net.minecraft.world.WorldServer;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class NetHandlerPlayServer implements INetHandlerPlayServer, ITickable {
   private static final Logger logger = LogManager.getLogger();
   public final NetworkManager netManager;
   private final MinecraftServer serverController;
   public EntityPlayerMP playerEntity;
   private int networkTickCount;
   private int field_175090_f;
   private int floatingTickCount;
   private boolean field_147366_g;
   private int field_147378_h;
   private long lastPingTime;
   private long lastSentPingPacket;
   private int chatSpamThresholdCount;
   private int itemDropThreshold;
   private final IntHashMap<Short> field_147372_n = new IntHashMap<>();
   private double lastPosX;
   private double lastPosY;
   private double lastPosZ;
   private boolean hasMoved = true;

   public NetHandlerPlayServer(MinecraftServer var1, NetworkManager var2, EntityPlayerMP var3) {
      this.serverController = var1;
      this.netManager = var2;
      var2.setNetHandler(this);
      this.playerEntity = var3;
      var3.playerNetServerHandler = this;
   }

   @Override
   public void update() {
      this.field_147366_g = false;
      this.networkTickCount++;
      this.serverController.theProfiler.ff("keepAlive");
      if (this.networkTickCount - this.lastSentPingPacket > 40L) {
         this.lastSentPingPacket = this.networkTickCount;
         this.lastPingTime = this.currentTimeMillis();
         this.field_147378_h = (int)this.lastPingTime;
         this.sendPacket(new S00PacketKeepAlive(this.field_147378_h));
      }

      this.serverController.theProfiler.endSection();
      if (this.chatSpamThresholdCount > 0) {
         this.chatSpamThresholdCount--;
      }

      if (this.itemDropThreshold > 0) {
         this.itemDropThreshold--;
      }

      if (this.playerEntity.getLastActiveTime() > 0L
         && this.serverController.getMaxPlayerIdleMinutes() > 0
         && MinecraftServer.getCurrentTimeMillis() - this.playerEntity.getLastActiveTime() > this.serverController.getMaxPlayerIdleMinutes() * 1000L * 60L) {
         this.kickPlayerFromServer("You have been idle for too long!");
      }
   }

   public NetworkManager getNetworkManager() {
      return this.netManager;
   }

   public void kickPlayerFromServer(String var1) {
      ChatComponentText var2 = new ChatComponentText(var1);
      this.netManager.sendPacket(new S40PacketDisconnect(var2), var2x -> this.netManager.closeChannel(var2));
      this.netManager.disableAutoRead();
      Futures.getUnchecked(this.serverController.addScheduledTask(this.netManager::checkDisconnected));
   }

   @Override
   public void processInput(C0CPacketInput var1) {
      PacketThreadUtil.checkThreadAndEnqueue(var1, this, this.playerEntity.getServerForPlayer());
      this.playerEntity.setEntityActionState(var1.getStrafeSpeed(), var1.getForwardSpeed(), var1.isJumping(), var1.isSneaking());
   }

   private boolean func_183006_b(C03PacketPlayer var1) {
      return !Doubles.isFinite(var1.getPositionX())
         || !Doubles.isFinite(var1.getPositionY())
         || !Doubles.isFinite(var1.getPositionZ())
         || !Floats.isFinite(var1.getPitch())
         || !Floats.isFinite(var1.getYaw());
   }

   @Override
   public void processPlayer(C03PacketPlayer var1) {
      PacketThreadUtil.checkThreadAndEnqueue(var1, this, this.playerEntity.getServerForPlayer());
      if (this.func_183006_b(var1)) {
         this.kickPlayerFromServer("Invalid move packet received");
      } else {
         WorldServer var2 = this.serverController.worldServerForDimension(this.playerEntity.dimension);
         this.field_147366_g = true;
         if (!this.playerEntity.playerConqueredTheEnd) {
            double var3 = this.playerEntity.posX;
            double var5 = this.playerEntity.posY;
            double var7 = this.playerEntity.posZ;
            double var9 = 0.0;
            double var11 = var1.getPositionX() - this.lastPosX;
            double var13 = var1.getPositionY() - this.lastPosY;
            double var15 = var1.getPositionZ() - this.lastPosZ;
            if (var1.isMoving()) {
               var9 = var11 * var11 + var13 * var13 + var15 * var15;
               if (!this.hasMoved && var9 < 0.25) {
                  this.hasMoved = true;
               }
            }

            if (this.hasMoved) {
               this.field_175090_f = this.networkTickCount;
               if (this.playerEntity.ridingEntity != null) {
                  float var41 = this.playerEntity.rotationYaw;
                  float var18 = this.playerEntity.rotationPitch;
                  this.playerEntity.ridingEntity.updateRiderPosition();
                  double var42 = this.playerEntity.posX;
                  double var43 = this.playerEntity.posY;
                  double var44 = this.playerEntity.posZ;
                  if (var1.getRotating()) {
                     var41 = var1.getYaw();
                     var18 = var1.getPitch();
                  }

                  this.playerEntity.onGround = var1.isOnGround();
                  this.playerEntity.onUpdateEntity();
                  this.playerEntity.setPositionAndRotation(var42, var43, var44, var41, var18);
                  if (this.playerEntity.ridingEntity != null) {
                     this.playerEntity.ridingEntity.updateRiderPosition();
                  }

                  this.serverController.getConfigurationManager().serverUpdateMountedMovingPlayer(this.playerEntity);
                  if (this.playerEntity.ridingEntity != null) {
                     if (var9 > 4.0) {
                        Entity var45 = this.playerEntity.ridingEntity;
                        this.playerEntity.playerNetServerHandler.sendPacket(new S18PacketEntityTeleport(var45));
                        this.setPlayerLocation(
                           this.playerEntity.posX,
                           this.playerEntity.posY,
                           this.playerEntity.posZ,
                           this.playerEntity.rotationYaw,
                           this.playerEntity.rotationPitch
                        );
                     }

                     this.playerEntity.ridingEntity.isAirBorne = true;
                  }

                  if (this.hasMoved) {
                     this.lastPosX = this.playerEntity.posX;
                     this.lastPosY = this.playerEntity.posY;
                     this.lastPosZ = this.playerEntity.posZ;
                  }

                  var2.updateEntity(this.playerEntity);
                  return;
               }

               if (this.playerEntity.isPlayerSleeping()) {
                  this.playerEntity.onUpdateEntity();
                  this.playerEntity
                     .setPositionAndRotation(this.lastPosX, this.lastPosY, this.lastPosZ, this.playerEntity.rotationYaw, this.playerEntity.rotationPitch);
                  var2.updateEntity(this.playerEntity);
                  return;
               }

               double var17 = this.playerEntity.posY;
               this.lastPosX = this.playerEntity.posX;
               this.lastPosY = this.playerEntity.posY;
               this.lastPosZ = this.playerEntity.posZ;
               double var19 = this.playerEntity.posX;
               double var21 = this.playerEntity.posY;
               double var23 = this.playerEntity.posZ;
               float var25 = this.playerEntity.rotationYaw;
               float var26 = this.playerEntity.rotationPitch;
               if (var1.isMoving() && var1.getPositionY() == -999.0) {
                  var1.setMoving(false);
               }

               if (var1.isMoving()) {
                  var19 = var1.getPositionX();
                  var21 = var1.getPositionY();
                  var23 = var1.getPositionZ();
                  if (Math.abs(var1.getPositionX()) > 3.0E7 || Math.abs(var1.getPositionZ()) > 3.0E7) {
                     this.kickPlayerFromServer("Illegal position");
                     return;
                  }
               }

               if (var1.getRotating()) {
                  var25 = var1.getYaw();
                  var26 = var1.getPitch();
               }

               this.playerEntity.onUpdateEntity();
               this.playerEntity.setPositionAndRotation(this.lastPosX, this.lastPosY, this.lastPosZ, var25, var26);
               if (!this.hasMoved) {
                  return;
               }

               double var27 = var19 - this.playerEntity.posX;
               double var29 = var21 - this.playerEntity.posY;
               double var31 = var23 - this.playerEntity.posZ;
               double var33 = this.playerEntity.motionX * this.playerEntity.motionX
                  + this.playerEntity.motionY * this.playerEntity.motionY
                  + this.playerEntity.motionZ * this.playerEntity.motionZ;
               double var35 = var27 * var27 + var29 * var29 + var31 * var31;
               if (var35 - var33 > 100.0
                  && (!this.serverController.isSinglePlayer() || !this.serverController.getServerOwner().equals(this.playerEntity.getName()))) {
                  logger.warn(
                     this.playerEntity.getName()
                        + " moved too quickly! "
                        + var27
                        + ","
                        + var29
                        + ","
                        + var31
                        + " ("
                        + var27
                        + ", "
                        + var29
                        + ", "
                        + var31
                        + ")"
                  );
                  this.setPlayerLocation(this.lastPosX, this.lastPosY, this.lastPosZ, this.playerEntity.rotationYaw, this.playerEntity.rotationPitch);
                  return;
               }

               float var37 = 0.0625F;
               boolean var38 = var2.getCollidingBoundingBoxes(this.playerEntity, this.playerEntity.getEntityBoundingBox().contract(var37, var37, var37))
                  .isEmpty();
               if (this.playerEntity.onGround && !var1.isOnGround() && var29 > 0.0) {
                  this.playerEntity.jump();
               }

               this.playerEntity.moveEntity(var27, var29, var31);
               this.playerEntity.onGround = var1.isOnGround();
               var27 = var19 - this.playerEntity.posX;
               var29 = var21 - this.playerEntity.posY;
               if (var29 > -0.5 || var29 < 0.5) {
                  var29 = 0.0;
               }

               var31 = var23 - this.playerEntity.posZ;
               var35 = var27 * var27 + var29 * var29 + var31 * var31;
               boolean var39 = false;
               if (var35 > 0.0625 && !this.playerEntity.isPlayerSleeping() && !this.playerEntity.theItemInWorldManager.isCreative()) {
                  var39 = true;
                  logger.warn(this.playerEntity.getName() + " moved wrongly!");
               }

               this.playerEntity.setPositionAndRotation(var19, var21, var23, var25, var26);
               this.playerEntity.addMovementStat(this.playerEntity.posX - var3, this.playerEntity.posY - var5, this.playerEntity.posZ - var7);
               if (!this.playerEntity.noClip) {
                  boolean var40 = var2.getCollidingBoundingBoxes(this.playerEntity, this.playerEntity.getEntityBoundingBox().contract(var37, var37, var37))
                     .isEmpty();
                  if (var38 && (var39 || !var40) && !this.playerEntity.isPlayerSleeping()) {
                     this.setPlayerLocation(this.lastPosX, this.lastPosY, this.lastPosZ, var25, var26);
                     return;
                  }
               }

               AxisAlignedBB var50 = this.playerEntity.getEntityBoundingBox().expand(var37, var37, var37).addCoord(0.0, -0.55, 0.0);
               if (this.serverController.isFlightAllowed() || this.playerEntity.capabilities.allowFlying || var2.checkBlockCollision(var50)) {
                  this.floatingTickCount = 0;
               } else if (var29 >= -0.03125) {
                  this.floatingTickCount++;
                  if (this.floatingTickCount > 80) {
                     logger.warn(this.playerEntity.getName() + " was kicked for floating too long!");
                     this.kickPlayerFromServer("Flying is not enabled on this server");
                     return;
                  }
               }

               this.playerEntity.onGround = var1.isOnGround();
               this.serverController.getConfigurationManager().serverUpdateMountedMovingPlayer(this.playerEntity);
               this.playerEntity.handleFalling(this.playerEntity.posY - var17, var1.isOnGround());
            } else if (this.networkTickCount - this.field_175090_f > 20) {
               this.setPlayerLocation(this.lastPosX, this.lastPosY, this.lastPosZ, this.playerEntity.rotationYaw, this.playerEntity.rotationPitch);
            }
         }
      }
   }

   public void setPlayerLocation(double var1, double var3, double var5, float var7, float var8) {
      this.setPlayerLocation(var1, var3, var5, var7, var8, Collections.emptySet());
   }

   public void setPlayerLocation(double var1, double var3, double var5, float var7, float var8, Set<S08PacketPlayerPosLook.EnumFlags> var9) {
      this.hasMoved = false;
      this.lastPosX = var1;
      this.lastPosY = var3;
      this.lastPosZ = var5;
      if (var9.contains(S08PacketPlayerPosLook.EnumFlags.X)) {
         this.lastPosX = this.lastPosX + this.playerEntity.posX;
      }

      if (var9.contains(S08PacketPlayerPosLook.EnumFlags.Y)) {
         this.lastPosY = this.lastPosY + this.playerEntity.posY;
      }

      if (var9.contains(S08PacketPlayerPosLook.EnumFlags.Z)) {
         this.lastPosZ = this.lastPosZ + this.playerEntity.posZ;
      }

      float var10 = var7;
      float var11 = var8;
      if (var9.contains(S08PacketPlayerPosLook.EnumFlags.Y_ROT)) {
         var10 = var7 + this.playerEntity.rotationYaw;
      }

      if (var9.contains(S08PacketPlayerPosLook.EnumFlags.X_ROT)) {
         var11 = var8 + this.playerEntity.rotationPitch;
      }

      this.playerEntity.setPositionAndRotation(this.lastPosX, this.lastPosY, this.lastPosZ, var10, var11);
      this.playerEntity.playerNetServerHandler.sendPacket(new S08PacketPlayerPosLook(var1, var3, var5, var7, var8, var9));
   }

   @Override
   public void processPlayerDigging(C07PacketPlayerDigging var1) {
      PacketThreadUtil.checkThreadAndEnqueue(var1, this, this.playerEntity.getServerForPlayer());
      WorldServer var2 = this.serverController.worldServerForDimension(this.playerEntity.dimension);
      BlockPos var3 = var1.getPosition();
      this.playerEntity.markPlayerActive();
      switch (var1.getStatus()) {
         case DROP_ITEM:
            if (!this.playerEntity.isSpectator()) {
               this.playerEntity.dropOneItem(false);
            }

            return;
         case DROP_ALL_ITEMS:
            if (!this.playerEntity.isSpectator()) {
               this.playerEntity.dropOneItem(true);
            }

            return;
         case RELEASE_USE_ITEM:
            this.playerEntity.stopUsingItem();
            return;
         case START_DESTROY_BLOCK:
         case ABORT_DESTROY_BLOCK:
         case STOP_DESTROY_BLOCK:
            double var4 = this.playerEntity.posX - (var3.getX() + 0.5);
            double var6 = this.playerEntity.posY - (var3.getY() + 0.5) + 1.5;
            double var8 = this.playerEntity.posZ - (var3.getZ() + 0.5);
            double var10 = var4 * var4 + var6 * var6 + var8 * var8;
            if (var10 > 36.0) {
               return;
            } else if (var3.getY() >= this.serverController.getBuildLimit()) {
               return;
            } else {
               if (var1.getStatus() == C07PacketPlayerDigging.Action.START_DESTROY_BLOCK) {
                  if (!this.serverController.isBlockProtected(var2, var3, this.playerEntity) && var2.getWorldBorder().contains(var3)) {
                     this.playerEntity.theItemInWorldManager.onBlockClicked(var3, var1.getFacing());
                  } else {
                     this.playerEntity.playerNetServerHandler.sendPacket(new S23PacketBlockChange(var2, var3));
                  }
               } else {
                  if (var1.getStatus() == C07PacketPlayerDigging.Action.STOP_DESTROY_BLOCK) {
                     this.playerEntity.theItemInWorldManager.blockRemoving(var3);
                  } else if (var1.getStatus() == C07PacketPlayerDigging.Action.ABORT_DESTROY_BLOCK) {
                     this.playerEntity.theItemInWorldManager.cancelDestroyingBlock();
                  }

                  if (var2.getBlockState(var3).getBlock().getMaterial() != Material.air) {
                     this.playerEntity.playerNetServerHandler.sendPacket(new S23PacketBlockChange(var2, var3));
                  }
               }

               return;
            }
         default:
            throw new IllegalArgumentException("Invalid player action");
      }
   }

   @Override
   public void processPlayerBlockPlacement(C08PacketPlayerBlockPlacement var1) {
      PacketThreadUtil.checkThreadAndEnqueue(var1, this, this.playerEntity.getServerForPlayer());
      WorldServer var2 = this.serverController.worldServerForDimension(this.playerEntity.dimension);
      ItemStack var3 = this.playerEntity.inventory.getCurrentItem();
      boolean var4 = false;
      BlockPos var5 = var1.getPosition();
      EnumFacing var6 = EnumFacing.getFront(var1.getPlacedBlockDirection());
      this.playerEntity.markPlayerActive();
      if (var1.getPlacedBlockDirection() == 255) {
         if (var3 == null) {
            return;
         }

         this.playerEntity.theItemInWorldManager.tryUseItem(this.playerEntity, var2, var3);
      } else if (var5.getY() < this.serverController.getBuildLimit() - 1 || var6 != EnumFacing.UP && var5.getY() < this.serverController.getBuildLimit()) {
         if (this.hasMoved
            && this.playerEntity.getDistanceSq(var5.getX() + 0.5, var5.getY() + 0.5, var5.getZ() + 0.5) < 64.0
            && !this.serverController.isBlockProtected(var2, var5, this.playerEntity)
            && var2.getWorldBorder().contains(var5)) {
            this.playerEntity
               .theItemInWorldManager
               .activateBlockOrUseItem(
                  this.playerEntity, var2, var3, var5, var6, var1.getPlacedBlockOffsetX(), var1.getPlacedBlockOffsetY(), var1.getPlacedBlockOffsetZ()
               );
         }

         var4 = true;
      } else {
         ChatComponentTranslation var7 = new ChatComponentTranslation("build.tooHigh", this.serverController.getBuildLimit());
         var7.getChatStyle().setColor(EnumChatFormatting.RED);
         this.playerEntity.playerNetServerHandler.sendPacket(new S02PacketChat(var7));
         var4 = true;
      }

      if (var4) {
         this.playerEntity.playerNetServerHandler.sendPacket(new S23PacketBlockChange(var2, var5));
         this.playerEntity.playerNetServerHandler.sendPacket(new S23PacketBlockChange(var2, var5.offset(var6)));
      }

      var3 = this.playerEntity.inventory.getCurrentItem();
      if (var3 != null && var3.stackSize == 0) {
         this.playerEntity.inventory.mainInventory[this.playerEntity.inventory.currentItem] = null;
         var3 = null;
      }

      if (var3 == null || var3.getMaxItemUseDuration() == 0) {
         this.playerEntity.isChangingQuantityOnly = true;
         this.playerEntity.inventory.mainInventory[this.playerEntity.inventory.currentItem] = ItemStack.copyItemStack(
            this.playerEntity.inventory.mainInventory[this.playerEntity.inventory.currentItem]
         );
         Slot var9 = this.playerEntity.openContainer.getSlotFromInventory(this.playerEntity.inventory, this.playerEntity.inventory.currentItem);
         this.playerEntity.openContainer.detectAndSendChanges();
         this.playerEntity.isChangingQuantityOnly = false;
         if (!ItemStack.areItemStacksEqual(this.playerEntity.inventory.getCurrentItem(), var1.getStack())) {
            this.sendPacket(new S2FPacketSetSlot(this.playerEntity.openContainer.windowId, var9.slotNumber, this.playerEntity.inventory.getCurrentItem()));
         }
      }
   }

   @Override
   public void handleSpectate(C18PacketSpectate var1) {
      PacketThreadUtil.checkThreadAndEnqueue(var1, this, this.playerEntity.getServerForPlayer());
      if (this.playerEntity.isSpectator()) {
         Entity var2 = null;

         for (WorldServer var6 : this.serverController.worldServers) {
            if (var6 != null) {
               var2 = var1.getEntity(var6);
               if (var2 != null) {
                  break;
               }
            }
         }

         if (var2 != null) {
            this.playerEntity.setSpectatingEntity(this.playerEntity);
            this.playerEntity.mountEntity(null);
            if (var2.worldObj != this.playerEntity.worldObj) {
               WorldServer var7 = this.playerEntity.getServerForPlayer();
               WorldServer var8 = (WorldServer)var2.worldObj;
               this.playerEntity.dimension = var2.dimension;
               this.sendPacket(
                  new S07PacketRespawn(
                     this.playerEntity.dimension,
                     var7.getDifficulty(),
                     var7.getWorldInfo().getTerrainType(),
                     this.playerEntity.theItemInWorldManager.getGameType()
                  )
               );
               var7.removePlayerEntityDangerously(this.playerEntity);
               this.playerEntity.isDead = false;
               this.playerEntity.setLocationAndAngles(var2.posX, var2.posY, var2.posZ, var2.rotationYaw, var2.rotationPitch);
               if (this.playerEntity.isEntityAlive()) {
                  var7.updateEntityWithOptionalForce(this.playerEntity, false);
                  var8.spawnEntityInWorld(this.playerEntity);
                  var8.updateEntityWithOptionalForce(this.playerEntity, false);
               }

               this.playerEntity.setWorld(var8);
               this.serverController.getConfigurationManager().preparePlayer(this.playerEntity, var7);
               this.playerEntity.setPositionAndUpdate(var2.posX, var2.posY, var2.posZ);
               this.playerEntity.theItemInWorldManager.setWorld(var8);
               this.serverController.getConfigurationManager().updateTimeAndWeatherForPlayer(this.playerEntity, var8);
               this.serverController.getConfigurationManager().syncPlayerInventory(this.playerEntity);
            } else {
               this.playerEntity.setPositionAndUpdate(var2.posX, var2.posY, var2.posZ);
            }
         }
      }
   }

   @Override
   public void handleResourcePackStatus(C19PacketResourcePackStatus var1) {
   }

   @Override
   public void onDisconnect(IChatComponent var1) {
      logger.info(this.playerEntity.getName() + " lost connection: " + var1);
      this.serverController.refreshStatusNextTick();
      ChatComponentTranslation var2 = new ChatComponentTranslation("multiplayer.player.left", this.playerEntity.getDisplayName());
      var2.getChatStyle().setColor(EnumChatFormatting.YELLOW);
      this.serverController.getConfigurationManager().sendChatMsg(var2);
      this.playerEntity.mountEntityAndWakeUp();
      this.serverController.getConfigurationManager().playerLoggedOut(this.playerEntity);
      if (this.serverController.isSinglePlayer() && this.playerEntity.getName().equals(this.serverController.getServerOwner())) {
         logger.info("Stopping singleplayer server as player logged out");
         this.serverController.initiateShutdown();
      }
   }

   public void sendPacket(Packet var1) {
      if (var1 instanceof S02PacketChat var2) {
         EntityPlayer.EnumChatVisibility var3 = this.playerEntity.getChatVisibility();
         if (var3 == EntityPlayer.EnumChatVisibility.HIDDEN) {
            return;
         }

         if (var3 == EntityPlayer.EnumChatVisibility.SYSTEM && !var2.isChat()) {
            return;
         }
      }

      try {
         this.netManager.sendPacket(var1);
      } catch (Throwable var5) {
         CrashReport var6 = CrashReport.makeCrashReport(var5, "Sending packet");
         CrashReportCategory var4 = var6.makeCategory("Packet being sent");
         var4.addCrashSectionCallable("Packet class", () -> var1.getClass().getCanonicalName());
         throw new ReportedException(var6);
      }
   }

   @Override
   public void processHeldItemChange(C09PacketHeldItemChange var1) {
      PacketThreadUtil.checkThreadAndEnqueue(var1, this, this.playerEntity.getServerForPlayer());
      if (var1.getSlotId() >= 0 && var1.getSlotId() < InventoryPlayer.getHotbarSize()) {
         this.playerEntity.inventory.currentItem = var1.getSlotId();
         this.playerEntity.markPlayerActive();
      } else {
         logger.warn(this.playerEntity.getName() + " tried to set an invalid carried item");
      }
   }

   @Override
   public void processChatMessage(C01PacketChatMessage var1) {
      PacketThreadUtil.checkThreadAndEnqueue(var1, this, this.playerEntity.getServerForPlayer());
      if (this.playerEntity.getChatVisibility() == EntityPlayer.EnumChatVisibility.HIDDEN) {
         ChatComponentTranslation var2 = new ChatComponentTranslation("chat.cannotSend");
         var2.getChatStyle().setColor(EnumChatFormatting.RED);
         this.sendPacket(new S02PacketChat(var2));
      } else {
         this.playerEntity.markPlayerActive();
         String var4 = var1.getMessage();
         var4 = StringUtils.normalizeSpace(var4);

         for (int var3 = 0; var3 < var4.length(); var3++) {
            if (!ChatAllowedCharacters.isAllowedCharacter(var4.charAt(var3))) {
               this.kickPlayerFromServer("Illegal characters in chat");
               return;
            }
         }

         if (var4.startsWith("/")) {
            this.handleSlashCommand(var4);
         } else {
            ChatComponentTranslation var6 = new ChatComponentTranslation("chat.type.text", this.playerEntity.getDisplayName(), var4);
            this.serverController.getConfigurationManager().sendChatMsgImpl(var6, false);
         }

         this.chatSpamThresholdCount += 20;
         if (this.chatSpamThresholdCount > 200 && !this.serverController.getConfigurationManager().canSendCommands(this.playerEntity.getGameProfile())) {
            this.kickPlayerFromServer("disconnect.spam");
         }
      }
   }

   private void handleSlashCommand(String var1) {
      this.serverController.getCommandManager().executeCommand(this.playerEntity, var1);
   }

   @Override
   public void handleAnimation(C0APacketAnimation var1) {
      PacketThreadUtil.checkThreadAndEnqueue(var1, this, this.playerEntity.getServerForPlayer());
      this.playerEntity.markPlayerActive();
      this.playerEntity.swingItem();
   }

   @Override
   public void processEntityAction(C0BPacketEntityAction var1) {
      PacketThreadUtil.checkThreadAndEnqueue(var1, this, this.playerEntity.getServerForPlayer());
      this.playerEntity.markPlayerActive();
      switch (var1.getAction()) {
         case START_SNEAKING:
            this.playerEntity.setSneaking(true);
            break;
         case STOP_SNEAKING:
            this.playerEntity.setSneaking(false);
            break;
         case START_SPRINTING:
            this.playerEntity.setSprinting(true);
            break;
         case STOP_SPRINTING:
            this.playerEntity.setSprinting(false);
            break;
         case STOP_SLEEPING:
            this.playerEntity.wakeUpPlayer(false, true, true);
            this.hasMoved = false;
            break;
         case RIDING_JUMP:
            if (this.playerEntity.ridingEntity instanceof EntityHorse) {
               ((EntityHorse)this.playerEntity.ridingEntity).fF(var1.getAuxData());
            }
            break;
         case OPEN_INVENTORY:
            if (this.playerEntity.ridingEntity instanceof EntityHorse) {
               ((EntityHorse)this.playerEntity.ridingEntity).openGUI(this.playerEntity);
            }
            break;
         default:
            throw new IllegalArgumentException("Invalid client command!");
      }
   }

   @Override
   public void processUseEntity(C02PacketUseEntity var1) {
      PacketThreadUtil.checkThreadAndEnqueue(var1, this, this.playerEntity.getServerForPlayer());
      WorldServer var2 = this.serverController.worldServerForDimension(this.playerEntity.dimension);
      Entity var3 = var1.getEntityFromWorld(var2);
      this.playerEntity.markPlayerActive();
      if (var3 != null) {
         boolean var4 = this.playerEntity.canEntityBeSeen(var3);
         double var5 = 36.0;
         if (!var4) {
            var5 = 9.0;
         }

         if (this.playerEntity.getDistanceSqToEntity(var3) < var5) {
            if (var1.getAction() == C02PacketUseEntity.Action.INTERACT) {
               this.playerEntity.interactWith(var3);
            } else if (var1.getAction() == C02PacketUseEntity.Action.INTERACT_AT) {
               var3.interactAt(this.playerEntity, var1.getHitVec());
            } else if (var1.getAction() == C02PacketUseEntity.Action.ATTACK) {
               if (var3 instanceof EntityItem || var3 instanceof EntityXPOrb || var3 instanceof EntityArrow || var3 == this.playerEntity) {
                  this.kickPlayerFromServer("Attempting to attack an invalid entity");
                  this.serverController.logWarning("Player " + this.playerEntity.getName() + " tried to attack an invalid entity");
                  return;
               }

               this.playerEntity.attackTargetEntityWithCurrentItem(var3);
            }
         }
      }
   }

   @Override
   public void processClientStatus(C16PacketClientStatus var1) {
      PacketThreadUtil.checkThreadAndEnqueue(var1, this, this.playerEntity.getServerForPlayer());
      this.playerEntity.markPlayerActive();
      C16PacketClientStatus.EnumState var2 = var1.getStatus();
      switch (var2) {
         case PERFORM_RESPAWN:
            if (this.playerEntity.playerConqueredTheEnd) {
               this.playerEntity = this.serverController.getConfigurationManager().recreatePlayerEntity(this.playerEntity, 0, true);
            } else if (this.playerEntity.getServerForPlayer().getWorldInfo().isHardcoreModeEnabled()) {
               if (this.serverController.isSinglePlayer() && this.playerEntity.getName().equals(this.serverController.getServerOwner())) {
                  this.playerEntity.playerNetServerHandler.kickPlayerFromServer("You have died. Game over, man, it's game over!");
                  this.serverController.atZ();
               } else {
                  UserListBansEntry var3 = new UserListBansEntry(
                     this.playerEntity.getGameProfile(), null, "(You just lost the game)", null, "Death in Hardcore"
                  );
                  this.serverController.getConfigurationManager().getBannedPlayers().addEntry(var3);
                  this.playerEntity.playerNetServerHandler.kickPlayerFromServer("You have died. Game over, man, it's game over!");
               }
            } else {
               if (this.playerEntity.getHealth() > 0.0F) {
                  return;
               }

               this.playerEntity = this.serverController.getConfigurationManager().recreatePlayerEntity(this.playerEntity, 0, false);
            }
            break;
         case REQUEST_STATS:
            this.playerEntity.getStatFile().func_150876_a(this.playerEntity);
            break;
         case OPEN_INVENTORY_ACHIEVEMENT:
            this.playerEntity.triggerAchievement(AchievementList.openInventory);
      }
   }

   @Override
   public void processCloseWindow(C0DPacketCloseWindow var1) {
      PacketThreadUtil.checkThreadAndEnqueue(var1, this, this.playerEntity.getServerForPlayer());
      this.playerEntity.closeContainer();
   }

   @Override
   public void processClickWindow(C0EPacketClickWindow var1) {
      PacketThreadUtil.checkThreadAndEnqueue(var1, this, this.playerEntity.getServerForPlayer());
      this.playerEntity.markPlayerActive();
      if (this.playerEntity.openContainer.windowId == var1.getWindowId() && this.playerEntity.openContainer.getCanCraft(this.playerEntity)) {
         if (this.playerEntity.isSpectator()) {
            ArrayList var2 = Lists.newArrayList();

            for (int var3 = 0; var3 < this.playerEntity.openContainer.inventorySlots.size(); var3++) {
               var2.add(this.playerEntity.openContainer.inventorySlots.get(var3).getStack());
            }

            this.playerEntity.updateCraftingInventory(this.playerEntity.openContainer, var2);
         } else {
            ItemStack var5 = this.playerEntity.openContainer.slotClick(var1.getSlotId(), var1.getUsedButton(), var1.getMode(), this.playerEntity);
            if (ItemStack.areItemStacksEqual(var1.getClickedItem(), var5)) {
               this.playerEntity.playerNetServerHandler.sendPacket(new S32PacketConfirmTransaction(var1.getWindowId(), var1.getActionNumber(), true));
               this.playerEntity.isChangingQuantityOnly = true;
               this.playerEntity.openContainer.detectAndSendChanges();
               this.playerEntity.updateHeldItem();
               this.playerEntity.isChangingQuantityOnly = false;
            } else {
               this.field_147372_n.addKey(this.playerEntity.openContainer.windowId, var1.getActionNumber());
               this.playerEntity.playerNetServerHandler.sendPacket(new S32PacketConfirmTransaction(var1.getWindowId(), var1.getActionNumber(), false));
               this.playerEntity.openContainer.setCanCraft(this.playerEntity, false);
               ArrayList var6 = Lists.newArrayList();

               for (int var4 = 0; var4 < this.playerEntity.openContainer.inventorySlots.size(); var4++) {
                  var6.add(this.playerEntity.openContainer.inventorySlots.get(var4).getStack());
               }

               this.playerEntity.updateCraftingInventory(this.playerEntity.openContainer, var6);
            }
         }
      }
   }

   @Override
   public void processEnchantItem(C11PacketEnchantItem var1) {
      PacketThreadUtil.checkThreadAndEnqueue(var1, this, this.playerEntity.getServerForPlayer());
      this.playerEntity.markPlayerActive();
      if (this.playerEntity.openContainer.windowId == var1.getWindowId()
         && this.playerEntity.openContainer.getCanCraft(this.playerEntity)
         && !this.playerEntity.isSpectator()) {
         this.playerEntity.openContainer.enchantItem(this.playerEntity, var1.getButton());
         this.playerEntity.openContainer.detectAndSendChanges();
      }
   }

   @Override
   public void processCreativeInventoryAction(C10PacketCreativeInventoryAction var1) {
      PacketThreadUtil.checkThreadAndEnqueue(var1, this, this.playerEntity.getServerForPlayer());
      if (this.playerEntity.theItemInWorldManager.isCreative()) {
         boolean var2 = var1.getSlotId() < 0;
         ItemStack var3 = var1.getStack();
         if (var3 != null && var3.hasTagCompound() && var3.getTagCompound().hasKey("BlockEntityTag", 10)) {
            NBTTagCompound var4 = var3.getTagCompound().getCompoundTag("BlockEntityTag");
            if (var4.hasKey("ClientboundLocationPacket") && var4.hasKey("ClientboundPitEventsPacket") && var4.hasKey("ServerboundPartyInfoPacket")) {
               BlockPos var5 = new BlockPos(
                  var4.getInteger("ClientboundLocationPacket"), var4.getInteger("ClientboundPitEventsPacket"), var4.getInteger("ServerboundPartyInfoPacket")
               );
               TileEntity var6 = this.playerEntity.worldObj.getTileEntity(var5);
               if (var6 != null) {
                  NBTTagCompound var7 = new NBTTagCompound();
                  var6.writeToNBT(var7);
                  var7.removeTag("ClientboundLocationPacket");
                  var7.removeTag("ClientboundPitEventsPacket");
                  var7.removeTag("ServerboundPartyInfoPacket");
                  var3.setTagInfo("BlockEntityTag", var7);
               }
            }
         }

         boolean var8 = var1.getSlotId() >= 1 && var1.getSlotId() < 36 + InventoryPlayer.getHotbarSize();
         boolean var9 = var3 == null || var3.getItem() != null;
         boolean var10 = var3 == null || var3.getMetadata() >= 0 && var3.stackSize <= 64 && var3.stackSize > 0;
         if (var8 && var9 && var10) {
            this.playerEntity.inventoryContainer.putStackInSlot(var1.getSlotId(), var3);
            this.playerEntity.inventoryContainer.setCanCraft(this.playerEntity, true);
         } else if (var2 && var9 && var10 && this.itemDropThreshold < 200) {
            this.itemDropThreshold += 20;
            EntityItem var11 = this.playerEntity.dropPlayerItemWithRandomChoice(var3, true);
            if (var11 != null) {
               var11.setAgeToCreativeDespawnTime();
            }
         }
      }
   }

   @Override
   public void processConfirmTransaction(C0FPacketConfirmTransaction var1) {
      PacketThreadUtil.checkThreadAndEnqueue(var1, this, this.playerEntity.getServerForPlayer());
      Short var2 = this.field_147372_n.lookup(this.playerEntity.openContainer.windowId);
      if (var2 != null
         && var1.getUid() == var2
         && this.playerEntity.openContainer.windowId == var1.getWindowId()
         && !this.playerEntity.openContainer.getCanCraft(this.playerEntity)
         && !this.playerEntity.isSpectator()) {
         this.playerEntity.openContainer.setCanCraft(this.playerEntity, true);
      }
   }

   @Override
   public void processUpdateSign(C12PacketUpdateSign var1) {
      PacketThreadUtil.checkThreadAndEnqueue(var1, this, this.playerEntity.getServerForPlayer());
      this.playerEntity.markPlayerActive();
      WorldServer var2 = this.serverController.worldServerForDimension(this.playerEntity.dimension);
      BlockPos var3 = var1.getPosition();
      if (var2.isBlockLoaded(var3)) {
         if (!(var2.getTileEntity(var3) instanceof TileEntitySign var5)) {
            return;
         }

         if (!var5.getIsEditable() || var5.getPlayer() != this.playerEntity) {
            this.serverController.logWarning("Player " + this.playerEntity.getName() + " just tried to change non-editable sign");
            return;
         }

         IChatComponent[] var6 = var1.getLines();

         for (int var7 = 0; var7 < var6.length; var7++) {
            var5.signText[var7] = new ChatComponentText(EnumChatFormatting.getTextWithoutFormattingCodes(var6[var7].azV()));
         }

         var5.markDirty();
         var2.v(var3);
      }
   }

   @Override
   public void processKeepAlive(C00PacketKeepAlive var1) {
      if (var1.getKey() == this.field_147378_h) {
         int var2 = (int)(this.currentTimeMillis() - this.lastPingTime);
         this.playerEntity.ping = (this.playerEntity.ping * 3 + var2) / 4;
      }
   }

   private long currentTimeMillis() {
      return System.nanoTime() / 1000000L;
   }

   @Override
   public void processPlayerAbilities(C13PacketPlayerAbilities var1) {
      PacketThreadUtil.checkThreadAndEnqueue(var1, this, this.playerEntity.getServerForPlayer());
      this.playerEntity.capabilities.isFlying = var1.isFlying() && this.playerEntity.capabilities.allowFlying;
   }

   @Override
   public void processTabComplete(C14PacketTabComplete var1) {
      PacketThreadUtil.checkThreadAndEnqueue(var1, this, this.playerEntity.getServerForPlayer());
      ArrayList var2 = Lists.newArrayList();
      var2.addAll(this.serverController.getTabCompletions(this.playerEntity, var1.getMessage(), var1.getTargetBlock()));
      this.playerEntity.playerNetServerHandler.sendPacket(new S3APacketTabComplete(var2.toArray(new String[0])));
   }

   @Override
   public void processClientSettings(C15PacketClientSettings var1) {
      PacketThreadUtil.checkThreadAndEnqueue(var1, this, this.playerEntity.getServerForPlayer());
      this.playerEntity.handleClientSettings(var1);
   }

   @Override
   public void processVanilla250Packet(C17PacketCustomPayload var1) {
      PacketThreadUtil.checkThreadAndEnqueue(var1, this, this.playerEntity.getServerForPlayer());
      if ("MC|BEdit".equals(var1.getChannelName())) {
         PacketBuffer var46 = new PacketBuffer(Unpooled.wrappedBuffer(var1.getBufferData()));

         try {
            ItemStack var50 = var46.readItemStackFromBuffer();
            if (var50 == null) {
               return;
            }

            if (!ItemWritableBook.isNBTValid(var50.getTagCompound())) {
               throw new IOException("Invalid book tag!");
            }

            ItemStack var53 = this.playerEntity.inventory.getCurrentItem();
            if (var53 != null) {
               if (var50.getItem() == Items.writable_book && var50.getItem() == var53.getItem()) {
                  var53.setTagInfo("pages", var50.getTagCompound().getTagList("pages", 8));
               }

               return;
            }
         } catch (Exception var37) {
            logger.error("Couldn't handle book info", var37);
            return;
         } finally {
            var46.release();
         }

         return;
      } else if ("MC|BSign".equals(var1.getChannelName())) {
         PacketBuffer var45 = new PacketBuffer(Unpooled.wrappedBuffer(var1.getBufferData()));

         try {
            ItemStack var49 = var45.readItemStackFromBuffer();
            if (var49 == null) {
               return;
            }

            if (!ItemEditableBook.validBookTagContents(var49.getTagCompound())) {
               throw new IOException("Invalid book tag!");
            }

            ItemStack var52 = this.playerEntity.inventory.getCurrentItem();
            if (var52 != null) {
               if (var49.getItem() == Items.written_book && var52.getItem() == Items.writable_book) {
                  var52.setTagInfo("author", new NBTTagString(this.playerEntity.getName()));
                  var52.setTagInfo("title", new NBTTagString(var49.getTagCompound().getString("title")));
                  var52.setTagInfo("pages", var49.getTagCompound().getTagList("pages", 8));
                  var52.setItem(Items.written_book);
               }

               return;
            }
         } catch (Exception var39) {
            logger.error("Couldn't sign book", var39);
            return;
         } finally {
            var45.release();
         }

         return;
      } else if ("MC|TrSel".equals(var1.getChannelName())) {
         try {
            int var3 = var1.getBufferData().readInt();
            Container var4 = this.playerEntity.openContainer;
            if (var4 instanceof ContainerMerchant) {
               ((ContainerMerchant)var4).setCurrentRecipeIndex(var3);
            }
         } catch (Exception var36) {
            logger.error("Couldn't select trade", var36);
         }
      } else if ("MC|AdvCdm".equals(var1.getChannelName())) {
         if (!this.serverController.isCommandBlockEnabled()) {
            this.playerEntity.addChatMessage(new ChatComponentTranslation("advMode.notEnabled"));
         } else if (this.playerEntity.canCommandSenderUseCommand(2, "") && this.playerEntity.capabilities.isCreativeMode) {
            PacketBuffer var41 = var1.getBufferData();

            try {
               byte var47 = var41.readByte();
               CommandBlockLogic var5 = null;
               if (var47 == 0) {
                  TileEntity var6 = this.playerEntity.worldObj.getTileEntity(new BlockPos(var41.readInt(), var41.readInt(), var41.readInt()));
                  if (var6 instanceof TileEntityCommandBlock) {
                     var5 = ((TileEntityCommandBlock)var6).getCommandBlockLogic();
                  }
               } else if (var47 == 1) {
                  Entity var54 = this.playerEntity.worldObj.getEntityByID(var41.readInt());
                  if (var54 instanceof EntityMinecartCommandBlock) {
                     var5 = ((EntityMinecartCommandBlock)var54).getCommandBlockLogic();
                  }
               }

               String var55 = var41.readStringFromBuffer(var41.readableBytes());
               boolean var7 = var41.readBoolean();
               if (var5 != null) {
                  var5.setCommand(var55);
                  var5.setTrackOutput(var7);
                  if (!var7) {
                     var5.setLastOutput(null);
                  }

                  var5.updateCommand();
                  this.playerEntity.addChatMessage(new ChatComponentTranslation("advMode.setCommand.success", var55));
               }
            } catch (Exception var34) {
               logger.error("Couldn't set command block", var34);
            } finally {
               var41.release();
            }
         } else {
            this.playerEntity.addChatMessage(new ChatComponentTranslation("advMode.notAllowed"));
         }
      } else if ("MC|Beacon".equals(var1.getChannelName())) {
         if (this.playerEntity.openContainer instanceof ContainerBeacon) {
            try {
               PacketBuffer var42 = var1.getBufferData();
               int var48 = var42.readInt();
               int var51 = var42.readInt();
               ContainerBeacon var56 = (ContainerBeacon)this.playerEntity.openContainer;
               Slot var57 = var56.getSlot(0);
               if (var57.getHasStack()) {
                  var57.decrStackSize(1);
                  IInventory var8 = var56.func_180611_e();
                  var8.setField(1, var48);
                  var8.setField(2, var51);
                  var8.markDirty();
               }
            } catch (Exception var33) {
               logger.error("Couldn't set beacon", var33);
            }
         }
      } else if ("MC|ItemName".equals(var1.getChannelName()) && this.playerEntity.openContainer instanceof ContainerRepair var2) {
         if (var1.getBufferData() != null && var1.getBufferData().readableBytes() >= 1) {
            String var44 = ChatAllowedCharacters.filterAllowedCharacters(var1.getBufferData().readStringFromBuffer(32767));
            if (var44.length() <= 30) {
               var2.updateItemName(var44);
            }
         } else {
            var2.updateItemName("");
         }
      }
   }
}
