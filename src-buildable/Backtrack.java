import com.moon.events.priority.Priority;
import com.moon.events.subscription.Subscribe;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;
import java.util.function.Predicate;
import lombok.Generated;
import net.minecraft.client.entity.EntityOtherPlayerMP;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.network.Packet;
import net.minecraft.network.login.server.S00PacketDisconnect;
import net.minecraft.network.login.server.S01PacketEncryptionRequest;
import net.minecraft.network.login.server.S02PacketLoginSuccess;
import net.minecraft.network.login.server.S03PacketEnableCompression;
import net.minecraft.network.play.client.C02PacketUseEntity;
import net.minecraft.network.play.server.S03PacketTimeUpdate;
import net.minecraft.network.play.server.S06PacketUpdateHealth;
import net.minecraft.network.play.server.S0BPacketAnimation;
import net.minecraft.network.play.server.S13PacketDestroyEntities;
import net.minecraft.network.play.server.S14PacketEntity;
import net.minecraft.network.play.server.S18PacketEntityTeleport;
import net.minecraft.network.play.server.S19PacketEntityStatus;
import net.minecraft.network.play.server.S1CPacketEntityMetadata;
import net.minecraft.network.play.server.S1DPacketEntityEffect;
import net.minecraft.network.play.server.S1EPacketRemoveEntityEffect;
import net.minecraft.network.play.server.S1FPacketSetExperience;
import net.minecraft.network.play.server.S28PacketEffect;
import net.minecraft.network.play.server.S29PacketSoundEffect;
import net.minecraft.network.play.server.S3APacketTabComplete;
import net.minecraft.network.play.server.S3EPacketTeams;
import net.minecraft.network.play.server.S45PacketTitle;
import net.minecraft.network.status.server.S00PacketServerInfo;
import net.minecraft.network.status.server.S01PacketPong;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.Vector3d;

public class Backtrack extends Module {
   private static final int fakeEntityId = -84;
   private static final int packetTypeOther = 0;
   private static final int packetTypeRelativeMove = 1;
   private static final int packetTypeTeleport = 2;
   private final EnumSetting<Backtrack.Mode> mode = EnumSetting.builder("mode", Backtrack.Mode.class).defaultValue("Mode", Backtrack.Mode.PULSE).build();
   private final IntegerSetting lagDelay = IntegerSetting.builder("lag-delay").range("Lag delay", 250, 10, 2500, 5).build();
   public final BooleanSetting constantSmooth = BooleanSetting.builder("constant-smooth")
      .defaultValue("Smooth increase", true)
      .visibility(() -> this.mode.getValue() == Backtrack.Mode.CONSTANT)
      .build();
   private final IntegerSetting constantSmoothIncrease = IntegerSetting.builder("constant-smooth-increase")
      .range("Max increase", 10, 5, 200, 5)
      .visibility(() -> this.mode.getValue() == Backtrack.Mode.CONSTANT && this.constantSmooth.getValue())
      .build();
   private final BooleanSetting renderRealPosition = BooleanSetting.builder("render-real-position").defaultValue("Render real position", true).build();
   private final BooleanSetting outline = BooleanSetting.builder("outline").defaultValue("Outline", true).visibility(this.renderRealPosition::getValue).build();
   private final BooleanSetting showOnAttack = BooleanSetting.builder("show-on-attack")
      .defaultValue("Show on attack", true)
      .visibility(this.renderRealPosition::getValue)
      .build();
   private final ColorSetting color = ColorSetting.builder("color").defaultValue("Color", -1).visibility(this.renderRealPosition::getValue).build();
   private final ReentrantLock lock = new ReentrantLock();
   private final LinkedList<Backtrack.QueuedPacket> queue = new LinkedList<>();
   private final Vector3d serverPosition = new Vector3d();
   private long lastFlush;
   private Vector3d attackPosition = new Vector3d();
   private Vector3d lastQueuePosition = new Vector3d();
   private Entity target;
   private EntityOtherPlayerMP fakePlayer;
   private long currentDelay;
   private boolean pendingFlush;
   private long lastAttackTime;
   private final Predicate<Packet<?>> ignoredPackets = packet -> packet instanceof S03PacketTimeUpdate
      || packet instanceof S06PacketUpdateHealth
      || packet instanceof S19PacketEntityStatus
      || packet instanceof S0BPacketAnimation
      || packet instanceof S1DPacketEntityEffect
      || packet instanceof S1EPacketRemoveEntityEffect
      || packet instanceof S1FPacketSetExperience
      || packet instanceof S3APacketTabComplete
      || packet instanceof S3EPacketTeams
      || packet instanceof S28PacketEffect
      || packet instanceof S29PacketSoundEffect
      || packet instanceof S45PacketTitle;

   public Backtrack(String text, String text2, String text3, ModuleCategory moduleCategory) {
      super(text, text2, text3, moduleCategory);
   }

   @Subscribe
   public void onUpdate(UpdateEvent updateEvent) {
      this.setSuffix(this.mode.getValue().displayName());
      if (minecraft.thePlayer == null || minecraft.thePlayer.worldObj == null) {
         this.pendingFlush = true;
      } else if (!minecraft.thePlayer.isDead && minecraft.thePlayer.ticksExisted > 50 && this.target != null) {
         if ((this.fakePlayer == null || this.target instanceof EntityPlayer && !this.target.getName().equals(this.fakePlayer.getName()))
            && this.target instanceof EntityPlayer player) {
            if (this.fakePlayer != null) {
               minecraft.theWorld.removeEntityFromWorld(this.fakePlayer.getEntityId());
               this.fakePlayer = null;
            }

            this.fakePlayer = new EntityOtherPlayerMP(minecraft.theWorld, player.getGameProfile());
            this.fakePlayer.setPositionAndRotation(this.serverPosition.x, this.serverPosition.y, this.serverPosition.z, this.fakePlayer.rotationYaw, this.fakePlayer.rotationPitch);
            this.fakePlayer.inventory = player.inventory;
            this.fakePlayer.inventoryContainer = player.inventoryContainer;
            minecraft.theWorld.addEntityToWorld(-84, this.fakePlayer);
         }

         if (this.target instanceof EntityPlayer player2 && this.fakePlayer != null) {
            this.fakePlayer.inventory.setItemStack(player2.inventory.getItemStack());
            this.fakePlayer.clientUpdateEntityNBT(this.target.getNBTTagCompound());
            this.fakePlayer.getDataWatcher().updateWatchedObjectsFromList(this.target.getDataWatcher().getAllWatched());
         }

         if (updateEvent.getPhase() == UpdateEvent.Phase.PRE) {
            Vector3d vector3d = new Vector3d(minecraft.thePlayer.posX, minecraft.thePlayer.posY, minecraft.thePlayer.posZ);
            double doubleValue = this.horizontalDistance(vector3d, this.serverPosition);
            double doubleValue2 = this.horizontalDistance(vector3d, this.lastQueuePosition);
            boolean flag = this.serverPosition.x != this.target.posX || this.serverPosition.y != this.target.posY || this.serverPosition.z != this.target.posZ;
            boolean flag2 = doubleValue2 > doubleValue || !flag || doubleValue >= 6.0 || doubleValue <= 1.5;
            long longValue = flag2 ? 0L : this.lagDelay.getValue().intValue();
            if (longValue == 0L) {
               this.currentDelay = 0L;
            } else if (this.constantSmooth.getValue()) {
               this.currentDelay = Math.min(this.lagDelay.getValue().intValue(), this.currentDelay + this.constantSmoothIncrease.getValue().intValue());
            } else {
               this.currentDelay = this.lagDelay.getValue().intValue();
            }
         }
      } else {
         this.pendingFlush = true;
      }
   }

   @Subscribe(priority = Priority.LOWEST)
   public void onPacket(PacketEvent packetEvent) {
      if (minecraft.theWorld != null && !minecraft.isIntegratedServerRunning()) {
         long longValue = System.currentTimeMillis();
         if (packetEvent.getPacket() instanceof C02PacketUseEntity c02PacketUseEntity && c02PacketUseEntity.getAction() == C02PacketUseEntity.Action.ATTACK) {
            this.onAttack(c02PacketUseEntity);
         }

         if (!packetEvent.isCancelled()) {
            if (packetEvent.getPacket() instanceof S13PacketDestroyEntities s13PacketDestroyEntities) {
               for (int value : s13PacketDestroyEntities.getEntityIDs()) {
                  if (this.target != null && this.target.getEntityId() == value) {
                     this.target = null;
                     this.pendingFlush = true;
                     break;
                  }
               }
            }

            if (!packetEvent.isOutgoing() && this.shouldDelay(packetEvent.getPacket()) && this.target != null) {
               if (!this.ignoredPackets.test(packetEvent.getPacket())) {
                  if (packetEvent.getPacket() instanceof S0BPacketAnimation s0BPacketAnimation
                     && this.target != null
                     && this.fakePlayer != null
                     && s0BPacketAnimation.getEntityID() == this.target.getEntityId()) {
                     this.fakePlayer.swingItem();
                     packetEvent.setCancelled(true);
                  } else {
                     int value2 = this.applyPacket(packetEvent.getPacket());
                     packetEvent.setCancelled(true);
                     Backtrack.QueuedPacket queuedPacket = new Backtrack.QueuedPacket(packetEvent.getPacket(), longValue, value2, this.serverPosition);
                     this.lock.lock();

                     try {
                        this.queue.add(queuedPacket);
                     } catch (Exception exception) {
                        exception.printStackTrace();
                     } finally {
                        this.lock.unlock();
                     }
                  }
               }
            }
         }
      }
   }

   @Subscribe
   public void onRenderTick(RenderTickEvent renderTickEvent) {
      if (renderTickEvent.getPhase() == RenderTickEvent.Phase.POST) {
         if (!this.queue.isEmpty()) {
            if (!this.pendingFlush && minecraft.thePlayer != null) {
               long longValue = System.currentTimeMillis();
               this.processQueue(longValue);
            } else {
               this.flush();
               this.pendingFlush = false;
            }
         }
      }
   }

   private void processQueue(long longValue) {
      Vector3d vector3d = new Vector3d(minecraft.thePlayer.posX, minecraft.thePlayer.posY, minecraft.thePlayer.posZ);
      double doubleValue = this.horizontalDistance(vector3d, this.serverPosition);
      double doubleValue2 = this.horizontalDistance(vector3d, this.lastQueuePosition);
      boolean flag = doubleValue2 >= doubleValue || doubleValue >= 6.0 || doubleValue <= 2.75;
      boolean flag2 = longValue - this.lastFlush > this.lagDelay.getValue() - 5;
      switch ((Backtrack.Mode)this.mode.getValue()) {
         case PULSE:
            if (flag || flag2) {
               this.flush();
            }
            break;
         case CONSTANT:
            this.releasePackets(this.currentDelay);
      }
   }

   private void flush() {
      this.lastFlush = System.currentTimeMillis();
      this.releasePackets(0L);
   }

   private void releasePackets(long longValue) {
      this.lock.lock();

      try {
         long longValue2 = System.currentTimeMillis();

         Backtrack.QueuedPacket queuedPacket;
         while ((queuedPacket = this.queue.peek()) != null) {
            Packet packet = queuedPacket.packet;
            long longValue3 = queuedPacket.timestamp;
            if (longValue2 - longValue3 < longValue) {
               break;
            }

            if (minecraft.getNetHandler() != null) {
               minecraft.k(packet);
            }

            this.lastQueuePosition = queuedPacket.position;
            this.queue.poll();
         }
      } catch (Exception exception) {
         exception.printStackTrace();
      } finally {
         this.lock.unlock();
      }
   }

   @Subscribe
   public void onEntityLayerRender(EntityLayerRenderEvent entityLayerRenderEvent) {
      if (this.isFakePlayer(entityLayerRenderEvent.getEntity())) {
         entityLayerRenderEvent.setCancelled(true);
      }
   }

   @Subscribe
   public void onModelRender(ModelRenderEvent modelRenderEvent) {
      if (this.isFakePlayer(modelRenderEvent.getEntity())) {
         modelRenderEvent.setCancelled(true);
      }
   }

   @Subscribe
   public void onEntityRender(EntityRenderEvent entityRenderEvent) {
      if (this.isFakePlayer(entityRenderEvent.getEntity())) {
         entityRenderEvent.setCancelled(true);
      }
   }

   @Subscribe
   public void onNameTagRender(NameTagRenderEvent nameTagRenderEvent) {
      if (this.isFakePlayer(nameTagRenderEvent.getEntity())) {
         nameTagRenderEvent.setCancelled(true);
      }
   }

   private void syncLastPosition() {
      this.lastQueuePosition.x = this.serverPosition.x;
      this.lastQueuePosition.y = this.serverPosition.y;
      this.lastQueuePosition.z = this.serverPosition.z;
   }

   private double horizontalDistance(Vector3d vector3d, Vector3d vector3d2) {
      double doubleValue = vector3d.x - vector3d2.x;
      double doubleValue2 = vector3d.z - vector3d2.z;
      return Math.sqrt(doubleValue * doubleValue + doubleValue2 * doubleValue2);
   }

   private void onAttack(C02PacketUseEntity c02PacketUseEntity) {
      Entity entity = minecraft.theWorld.getEntityByID(c02PacketUseEntity.fx());
      if (entity instanceof EntityPlayer) {
         if (this.target != null && this.target.getEntityId() == c02PacketUseEntity.fx() && this.showOnAttack.getValue()) {
            this.attackPosition = new Vector3d(this.serverPosition.x, this.serverPosition.y, this.serverPosition.z);
            this.lastAttackTime = System.currentTimeMillis();
         }

         if (this.target == null || this.target.getEntityId() != c02PacketUseEntity.fx()) {
            this.target = c02PacketUseEntity.getEntityFromWorld(minecraft.theWorld);
            if (this.target != null) {
               this.lastQueuePosition.x = this.target.posX;
               this.lastQueuePosition.y = this.target.posY;
               this.lastQueuePosition.z = this.target.posZ;
               this.serverPosition.x = this.target.posX;
               this.serverPosition.y = this.target.posY;
               this.serverPosition.z = this.target.posZ;
            }

            if (this.target instanceof EntityPlayer player) {
               if (this.fakePlayer != null) {
                  minecraft.theWorld.removeEntityFromWorld(this.fakePlayer.getEntityId());
                  this.fakePlayer = null;
               }

               this.fakePlayer = new EntityOtherPlayerMP(minecraft.theWorld, player.getGameProfile());
               minecraft.theWorld.addEntityToWorld(-84, this.fakePlayer);
               this.fakePlayer.setPositionAndRotation(this.serverPosition.x, this.serverPosition.y, this.serverPosition.z, this.fakePlayer.rotationYaw, this.fakePlayer.rotationPitch);
               this.fakePlayer.serverPosX = this.target.serverPosX;
               this.fakePlayer.serverPosY = this.target.serverPosY;
               this.fakePlayer.serverPosZ = this.target.serverPosZ;
               this.fakePlayer.inventory = player.inventory;
               this.fakePlayer.inventoryContainer = player.inventoryContainer;
            }

            this.pendingFlush = true;
         }
      }
   }

   @Override
   public void onEnable() {
      this.target = null;
   }

   @Override
   public void onDisable() {
      if (minecraft.thePlayer != null && !minecraft.thePlayer.isDead && minecraft.theWorld != null) {
         if (this.fakePlayer != null) {
            minecraft.theWorld.removeEntityFromWorld(this.fakePlayer.getEntityId());
            this.fakePlayer = null;
         }

         this.flush();
      }
   }

   private boolean shouldDelay(Packet<?> packet) {
      boolean flag = packet instanceof S00PacketDisconnect
         || packet instanceof S01PacketEncryptionRequest
         || packet instanceof S02PacketLoginSuccess
         || packet instanceof S03PacketEnableCompression;
      boolean flag2 = packet instanceof S00PacketServerInfo || packet instanceof S01PacketPong;
      return !flag && !flag2;
   }

   private boolean isFakePlayer(Entity entity) {
      return !(entity instanceof EntityLivingBase) ? false : entity.getEntityId() == -84;
   }

   private int applyPacket(Packet<?> packet) {
      if (packet instanceof S14PacketEntity s14PacketEntity) {
         Entity entity = s14PacketEntity.getEntity(minecraft.theWorld);
         if (entity != null && entity.equals(this.target)) {
            this.serverPosition.x = this.serverPosition.x + s14PacketEntity.apD() / 32.0;
            this.serverPosition.y = this.serverPosition.y + s14PacketEntity.apE() / 32.0;
            this.serverPosition.z = this.serverPosition.z + s14PacketEntity.apF() / 32.0;
            if (this.fakePlayer != null) {
               this.fakePlayer.serverPosX = this.fakePlayer.serverPosX + s14PacketEntity.apD();
               this.fakePlayer.serverPosY = this.fakePlayer.serverPosY + s14PacketEntity.apE();
               this.fakePlayer.serverPosZ = this.fakePlayer.serverPosZ + s14PacketEntity.apF();
               double doubleValue = this.fakePlayer.serverPosX / 32.0;
               double doubleValue2 = this.fakePlayer.serverPosY / 32.0;
               double doubleValue3 = this.fakePlayer.serverPosZ / 32.0;
               float floatValue = s14PacketEntity.func_149060_h() ? s14PacketEntity.apG() * 360 / 256.0F : entity.rotationYaw;
               float floatValue2 = s14PacketEntity.func_149060_h() ? s14PacketEntity.apH() * 360 / 256.0F : entity.rotationPitch;
               this.fakePlayer.setPositionAndRotation2(doubleValue, doubleValue2, doubleValue3, floatValue, floatValue2, 3, true);
            }
         }

         return 1;
      } else if (packet instanceof S18PacketEntityTeleport s18PacketEntityTeleport) {
         if (s18PacketEntityTeleport.getEntityId() == this.target.getEntityId()) {
            this.serverPosition.x = s18PacketEntityTeleport.getX() / 32.0;
            this.serverPosition.y = s18PacketEntityTeleport.getY() / 32.0;
            this.serverPosition.z = s18PacketEntityTeleport.getZ() / 32.0;
            if (this.fakePlayer != null) {
               this.fakePlayer.serverPosX = s18PacketEntityTeleport.getX();
               this.fakePlayer.serverPosY = s18PacketEntityTeleport.getY();
               this.fakePlayer.serverPosZ = s18PacketEntityTeleport.getZ();
               double doubleValue4 = this.fakePlayer.serverPosX / 32.0;
               double doubleValue5 = this.fakePlayer.serverPosY / 32.0;
               double doubleValue6 = this.fakePlayer.serverPosZ / 32.0;
               float floatValue3 = s18PacketEntityTeleport.getYaw() * 360 / 256.0F;
               float floatValue4 = s18PacketEntityTeleport.getPitch() * 360 / 256.0F;
               this.fakePlayer.setPositionAndRotation2(doubleValue4, doubleValue5, doubleValue6, floatValue3, floatValue4, 3, true);
               this.fakePlayer.onGround = s18PacketEntityTeleport.getOnGround();
            }
         }

         return 2;
      } else {
         if (packet instanceof S1CPacketEntityMetadata s1CPacketEntityMetadata) {
            List list = s1CPacketEntityMetadata.func_149376_c();
            int value = s1CPacketEntityMetadata.getEntityId();
            if (value == this.target.getEntityId() && this.fakePlayer != null) {
               this.fakePlayer.getDataWatcher().updateWatchedObjectsFromList(list);
               this.fakePlayer.setFlag(0, false);
               this.fakePlayer.bP(true);
               this.fakePlayer.setSprinting(false);
            }
         }

         return 0;
      }
   }

   @Subscribe
   public void onOverlayRender(OverlayRenderEvent overlayRenderEvent) {
      if (this.fakePlayer != null && this.target != null && !this.target.isDead && overlayRenderEvent.getPhase() == OverlayRenderEvent.Phase.PRE && this.renderRealPosition.getValue()) {
         boolean flag = System.currentTimeMillis() - this.lastAttackTime <= 500L || !this.showOnAttack.getValue();
         if (flag) {
            GlStateManager.enableCull();
            GlStateManager.disableDepth();
            RenderTask task = RenderTask.builder().shader(ShaderType.WORLD).J(this.outline.getValue() ? 1 : 7).matrices().build();
            EntityOtherPlayerMP entityOtherPlayerMP = this.fakePlayer;
            float floatValue = minecraft.timer.renderPartialTicks;
            double doubleValue = Render2DUtils.lerp(entityOtherPlayerMP.posX, entityOtherPlayerMP.lastTickPosX, floatValue);
            double doubleValue2 = Render2DUtils.lerp(entityOtherPlayerMP.posY, entityOtherPlayerMP.lastTickPosY, floatValue);
            double doubleValue3 = Render2DUtils.lerp(entityOtherPlayerMP.posZ, entityOtherPlayerMP.lastTickPosZ, floatValue);
            if (this.showOnAttack.getValue()) {
               doubleValue = this.attackPosition.x;
               doubleValue2 = this.attackPosition.y;
               doubleValue3 = this.attackPosition.z;
            }

            float floatValue2 = entityOtherPlayerMP.width;
            float floatValue3 = entityOtherPlayerMP.height + 0.1F;
            double doubleValue4 = minecraft.getRenderManager().Vu();
            double doubleValue5 = minecraft.getRenderManager().Vv();
            double doubleValue6 = minecraft.getRenderManager().Vw();
            AxisAlignedBB box = new AxisAlignedBB(
               doubleValue - doubleValue4 - floatValue2 + 0.25,
               doubleValue2 - doubleValue5,
               doubleValue3 - doubleValue6 - floatValue2 + 0.25,
               doubleValue - doubleValue4 + floatValue2 - 0.25,
               doubleValue2 - doubleValue5 + floatValue3,
               doubleValue3 - doubleValue6 + floatValue2 - 0.25
            );
            task.addDrawCommand(BoxOutline.create(box, this.outline.getValue() ? this.color.getValue() : new Color(this.color.getValue()).withAlphaFloat(0.5F).getRGB()));
            task.render();
            GlStateManager.enableDepth();
         }
      }
   }

   private enum Mode implements DisplayNameProvider {
      PULSE("Pulse"),
      CONSTANT("Constant"),
      DEV("Dev");

      private final String name;

      @Override
      public String displayName() {
         return this.name;
      }

      @Generated
      Mode(String text) {
         this.name = text;
      }
   }

   private static class QueuedPacket {
      private final long timestamp;
      private final int type;
      private final Packet<?> packet;
      private Vector3d position;

      public QueuedPacket(Packet<?> packet, long longValue, int value, Vector3d vector3d) {
         this.packet = packet;
         this.timestamp = longValue;
         this.type = value;
         if (vector3d != null) {
            this.position = new Vector3d(vector3d.x, vector3d.y, vector3d.z);
         }
      }
   }
}
