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
   private static final int hj = -84;
   private static final int hk = 0;
   private static final int hl = 1;
   private static final int hm = 2;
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
   private final ReentrantLock hv = new ReentrantLock();
   private final LinkedList<Backtrack.QueuedPacket> hw = new LinkedList<>();
   private final Vector3d hx = new Vector3d();
   private long hy;
   private Vector3d hz = new Vector3d();
   private Vector3d hA = new Vector3d();
   private Entity target;
   private EntityOtherPlayerMP hB;
   private long hC;
   private boolean hD;
   private long hE;
   private final Predicate<Packet<?>> hF = packet -> packet instanceof S03PacketTimeUpdate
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
      if (mc.thePlayer == null || mc.thePlayer.worldObj == null) {
         this.hD = true;
      } else if (!mc.thePlayer.isDead && mc.thePlayer.ticksExisted > 50 && this.target != null) {
         if ((this.hB == null || this.target instanceof EntityPlayer && !this.target.getName().equals(this.hB.getName()))
            && this.target instanceof EntityPlayer player) {
            if (this.hB != null) {
               mc.theWorld.removeEntityFromWorld(this.hB.getEntityId());
               this.hB = null;
            }

            this.hB = new EntityOtherPlayerMP(mc.theWorld, player.getGameProfile());
            this.hB.setPositionAndRotation(this.hx.x, this.hx.y, this.hx.z, this.hB.rotationYaw, this.hB.rotationPitch);
            this.hB.inventory = player.inventory;
            this.hB.inventoryContainer = player.inventoryContainer;
            mc.theWorld.addEntityToWorld(-84, this.hB);
         }

         if (this.target instanceof EntityPlayer player2 && this.hB != null) {
            this.hB.inventory.setItemStack(player2.inventory.getItemStack());
            this.hB.clientUpdateEntityNBT(this.target.getNBTTagCompound());
            this.hB.getDataWatcher().updateWatchedObjectsFromList(this.target.getDataWatcher().getAllWatched());
         }

         if (updateEvent.getPhase() == UpdateEvent.Phase.PRE) {
            Vector3d vector3d = new Vector3d(mc.thePlayer.posX, mc.thePlayer.posY, mc.thePlayer.posZ);
            double doubleValue = this.a(vector3d, this.hx);
            double doubleValue2 = this.a(vector3d, this.hA);
            boolean flag = this.hx.x != this.target.posX || this.hx.y != this.target.posY || this.hx.z != this.target.posZ;
            boolean flag2 = doubleValue2 > doubleValue || !flag || doubleValue >= 6.0 || doubleValue <= 1.5;
            long longValue = flag2 ? 0L : this.lagDelay.getValue().intValue();
            if (longValue == 0L) {
               this.hC = 0L;
            } else if (this.constantSmooth.getValue()) {
               this.hC = Math.min(this.lagDelay.getValue().intValue(), this.hC + this.constantSmoothIncrease.getValue().intValue());
            } else {
               this.hC = this.lagDelay.getValue().intValue();
            }
         }
      } else {
         this.hD = true;
      }
   }

   @Subscribe(priority = Priority.LOWEST)
   public void onPacket(PacketEvent packetEvent) {
      if (mc.theWorld != null && !mc.isIntegratedServerRunning()) {
         long longValue = System.currentTimeMillis();
         if (packetEvent.getPacket() instanceof C02PacketUseEntity c02PacketUseEntity && c02PacketUseEntity.getAction() == C02PacketUseEntity.Action.ATTACK) {
            this.a(c02PacketUseEntity);
         }

         if (!packetEvent.isCancelled()) {
            if (packetEvent.getPacket() instanceof S13PacketDestroyEntities s13PacketDestroyEntities) {
               for (int value : s13PacketDestroyEntities.getEntityIDs()) {
                  if (this.target != null && this.target.getEntityId() == value) {
                     this.target = null;
                     this.hD = true;
                     break;
                  }
               }
            }

            if (!packetEvent.isOutgoing() && this.b(packetEvent.getPacket()) && this.target != null) {
               if (!this.hF.test(packetEvent.getPacket())) {
                  if (packetEvent.getPacket() instanceof S0BPacketAnimation s0BPacketAnimation
                     && this.target != null
                     && this.hB != null
                     && s0BPacketAnimation.getEntityID() == this.target.getEntityId()) {
                     this.hB.swingItem();
                     packetEvent.setCancelled(true);
                  } else {
                     int value2 = this.c(packetEvent.getPacket());
                     packetEvent.setCancelled(true);
                     Backtrack.QueuedPacket queuedPacket = new Backtrack.QueuedPacket(packetEvent.getPacket(), longValue, value2, this.hx);
                     this.hv.lock();

                     try {
                        this.hw.add(queuedPacket);
                     } catch (Exception exception) {
                        exception.printStackTrace();
                     } finally {
                        this.hv.unlock();
                     }
                  }
               }
            }
         }
      }
   }

   @Subscribe
   public void a(RenderTickEvent renderTickEvent) {
      if (renderTickEvent.getPhase() == RenderTickEvent.Phase.POST) {
         if (!this.hw.isEmpty()) {
            if (!this.hD && mc.thePlayer != null) {
               long longValue = System.currentTimeMillis();
               this.e(longValue);
            } else {
               this.flush();
               this.hD = false;
            }
         }
      }
   }

   private void e(long longValue) {
      Vector3d vector3d = new Vector3d(mc.thePlayer.posX, mc.thePlayer.posY, mc.thePlayer.posZ);
      double doubleValue = this.a(vector3d, this.hx);
      double doubleValue2 = this.a(vector3d, this.hA);
      boolean flag = doubleValue2 >= doubleValue || doubleValue >= 6.0 || doubleValue <= 2.75;
      boolean flag2 = longValue - this.hy > this.lagDelay.getValue() - 5;
      switch ((Backtrack.Mode)this.mode.getValue()) {
         case PULSE:
            if (flag || flag2) {
               this.flush();
            }
            break;
         case CONSTANT:
            this.f(this.hC);
      }
   }

   private void flush() {
      this.hy = System.currentTimeMillis();
      this.f(0L);
   }

   private void f(long longValue) {
      this.hv.lock();

      try {
         long longValue2 = System.currentTimeMillis();

         Backtrack.QueuedPacket queuedPacket;
         while ((queuedPacket = this.hw.peek()) != null) {
            Packet packet = queuedPacket.hI;
            long longValue3 = queuedPacket.hG;
            if (longValue2 - longValue3 < longValue) {
               break;
            }

            if (mc.getNetHandler() != null) {
               mc.k(packet);
            }

            this.hA = queuedPacket.hJ;
            this.hw.poll();
         }
      } catch (Exception exception) {
         exception.printStackTrace();
      } finally {
         this.hv.unlock();
      }
   }

   @Subscribe
   public void a(EntityLayerRenderEvent entityLayerRenderEvent) {
      if (this.e(entityLayerRenderEvent.getEntity())) {
         entityLayerRenderEvent.setCancelled(true);
      }
   }

   @Subscribe
   public void a(ModelRenderEvent modelRenderEvent) {
      if (this.e(modelRenderEvent.getEntity())) {
         modelRenderEvent.setCancelled(true);
      }
   }

   @Subscribe
   public void a(EntityRenderEvent entityRenderEvent) {
      if (this.e(entityRenderEvent.getEntity())) {
         entityRenderEvent.setCancelled(true);
      }
   }

   @Subscribe
   public void a(NameTagRenderEvent nameTagRenderEvent) {
      if (this.e(nameTagRenderEvent.getEntity())) {
         nameTagRenderEvent.setCancelled(true);
      }
   }

   private void gs() {
      this.hA.x = this.hx.x;
      this.hA.y = this.hx.y;
      this.hA.z = this.hx.z;
   }

   private double a(Vector3d vector3d, Vector3d vector3d2) {
      double doubleValue = vector3d.x - vector3d2.x;
      double doubleValue2 = vector3d.z - vector3d2.z;
      return Math.sqrt(doubleValue * doubleValue + doubleValue2 * doubleValue2);
   }

   private void a(C02PacketUseEntity c02PacketUseEntity) {
      Entity entity = mc.theWorld.getEntityByID(c02PacketUseEntity.fx());
      if (entity instanceof EntityPlayer) {
         if (this.target != null && this.target.getEntityId() == c02PacketUseEntity.fx() && this.showOnAttack.getValue()) {
            this.hz = new Vector3d(this.hx.x, this.hx.y, this.hx.z);
            this.hE = System.currentTimeMillis();
         }

         if (this.target == null || this.target.getEntityId() != c02PacketUseEntity.fx()) {
            this.target = c02PacketUseEntity.getEntityFromWorld(mc.theWorld);
            if (this.target != null) {
               this.hA.x = this.target.posX;
               this.hA.y = this.target.posY;
               this.hA.z = this.target.posZ;
               this.hx.x = this.target.posX;
               this.hx.y = this.target.posY;
               this.hx.z = this.target.posZ;
            }

            if (this.target instanceof EntityPlayer player) {
               if (this.hB != null) {
                  mc.theWorld.removeEntityFromWorld(this.hB.getEntityId());
                  this.hB = null;
               }

               this.hB = new EntityOtherPlayerMP(mc.theWorld, player.getGameProfile());
               mc.theWorld.addEntityToWorld(-84, this.hB);
               this.hB.setPositionAndRotation(this.hx.x, this.hx.y, this.hx.z, this.hB.rotationYaw, this.hB.rotationPitch);
               this.hB.serverPosX = this.target.serverPosX;
               this.hB.serverPosY = this.target.serverPosY;
               this.hB.serverPosZ = this.target.serverPosZ;
               this.hB.inventory = player.inventory;
               this.hB.inventoryContainer = player.inventoryContainer;
            }

            this.hD = true;
         }
      }
   }

   @Override
   public void onEnable() {
      this.target = null;
   }

   @Override
   public void onDisable() {
      if (mc.thePlayer != null && !mc.thePlayer.isDead && mc.theWorld != null) {
         if (this.hB != null) {
            mc.theWorld.removeEntityFromWorld(this.hB.getEntityId());
            this.hB = null;
         }

         this.flush();
      }
   }

   private boolean b(Packet<?> packet) {
      boolean flag = packet instanceof S00PacketDisconnect
         || packet instanceof S01PacketEncryptionRequest
         || packet instanceof S02PacketLoginSuccess
         || packet instanceof S03PacketEnableCompression;
      boolean flag2 = packet instanceof S00PacketServerInfo || packet instanceof S01PacketPong;
      return !flag && !flag2;
   }

   private boolean e(Entity entity) {
      return !(entity instanceof EntityLivingBase) ? false : entity.getEntityId() == -84;
   }

   private int c(Packet<?> packet) {
      if (packet instanceof S14PacketEntity s14PacketEntity) {
         Entity entity = s14PacketEntity.getEntity(mc.theWorld);
         if (entity != null && entity.equals(this.target)) {
            this.hx.x = this.hx.x + s14PacketEntity.apD() / 32.0;
            this.hx.y = this.hx.y + s14PacketEntity.apE() / 32.0;
            this.hx.z = this.hx.z + s14PacketEntity.apF() / 32.0;
            if (this.hB != null) {
               this.hB.serverPosX = this.hB.serverPosX + s14PacketEntity.apD();
               this.hB.serverPosY = this.hB.serverPosY + s14PacketEntity.apE();
               this.hB.serverPosZ = this.hB.serverPosZ + s14PacketEntity.apF();
               double doubleValue = this.hB.serverPosX / 32.0;
               double doubleValue2 = this.hB.serverPosY / 32.0;
               double doubleValue3 = this.hB.serverPosZ / 32.0;
               float floatValue = s14PacketEntity.func_149060_h() ? s14PacketEntity.apG() * 360 / 256.0F : entity.rotationYaw;
               float floatValue2 = s14PacketEntity.func_149060_h() ? s14PacketEntity.apH() * 360 / 256.0F : entity.rotationPitch;
               this.hB.setPositionAndRotation2(doubleValue, doubleValue2, doubleValue3, floatValue, floatValue2, 3, true);
            }
         }

         return 1;
      } else if (packet instanceof S18PacketEntityTeleport s18PacketEntityTeleport) {
         if (s18PacketEntityTeleport.getEntityId() == this.target.getEntityId()) {
            this.hx.x = s18PacketEntityTeleport.getX() / 32.0;
            this.hx.y = s18PacketEntityTeleport.getY() / 32.0;
            this.hx.z = s18PacketEntityTeleport.getZ() / 32.0;
            if (this.hB != null) {
               this.hB.serverPosX = s18PacketEntityTeleport.getX();
               this.hB.serverPosY = s18PacketEntityTeleport.getY();
               this.hB.serverPosZ = s18PacketEntityTeleport.getZ();
               double doubleValue4 = this.hB.serverPosX / 32.0;
               double doubleValue5 = this.hB.serverPosY / 32.0;
               double doubleValue6 = this.hB.serverPosZ / 32.0;
               float floatValue3 = s18PacketEntityTeleport.getYaw() * 360 / 256.0F;
               float floatValue4 = s18PacketEntityTeleport.getPitch() * 360 / 256.0F;
               this.hB.setPositionAndRotation2(doubleValue4, doubleValue5, doubleValue6, floatValue3, floatValue4, 3, true);
               this.hB.onGround = s18PacketEntityTeleport.getOnGround();
            }
         }

         return 2;
      } else {
         if (packet instanceof S1CPacketEntityMetadata s1CPacketEntityMetadata) {
            List list = s1CPacketEntityMetadata.func_149376_c();
            int value = s1CPacketEntityMetadata.getEntityId();
            if (value == this.target.getEntityId() && this.hB != null) {
               this.hB.getDataWatcher().updateWatchedObjectsFromList(list);
               this.hB.setFlag(0, false);
               this.hB.bP(true);
               this.hB.setSprinting(false);
            }
         }

         return 0;
      }
   }

   @Subscribe
   public void onOverlayRender(OverlayRenderEvent overlayRenderEvent) {
      if (this.hB != null && this.target != null && !this.target.isDead && overlayRenderEvent.dE() == OverlayRenderEvent.Phase.PRE && this.renderRealPosition.getValue()) {
         boolean flag = System.currentTimeMillis() - this.hE <= 500L || !this.showOnAttack.getValue();
         if (flag) {
            GlStateManager.enableCull();
            GlStateManager.disableDepth();
            RenderTask task = RenderTask.tf().b(ShaderType.WORLD).J(this.outline.getValue() ? 1 : 7).tk().tm();
            EntityOtherPlayerMP entityOtherPlayerMP = this.hB;
            float floatValue = mc.timer.renderPartialTicks;
            double doubleValue = Render2DUtils.lerp(entityOtherPlayerMP.posX, entityOtherPlayerMP.lastTickPosX, floatValue);
            double doubleValue2 = Render2DUtils.lerp(entityOtherPlayerMP.posY, entityOtherPlayerMP.lastTickPosY, floatValue);
            double doubleValue3 = Render2DUtils.lerp(entityOtherPlayerMP.posZ, entityOtherPlayerMP.lastTickPosZ, floatValue);
            if (this.showOnAttack.getValue()) {
               doubleValue = this.hz.x;
               doubleValue2 = this.hz.y;
               doubleValue3 = this.hz.z;
            }

            float floatValue2 = entityOtherPlayerMP.width;
            float floatValue3 = entityOtherPlayerMP.height + 0.1F;
            double doubleValue4 = mc.getRenderManager().Vu();
            double doubleValue5 = mc.getRenderManager().Vv();
            double doubleValue6 = mc.getRenderManager().Vw();
            AxisAlignedBB box = new AxisAlignedBB(
               doubleValue - doubleValue4 - floatValue2 + 0.25,
               doubleValue2 - doubleValue5,
               doubleValue3 - doubleValue6 - floatValue2 + 0.25,
               doubleValue - doubleValue4 + floatValue2 - 0.25,
               doubleValue2 - doubleValue5 + floatValue3,
               doubleValue3 - doubleValue6 + floatValue2 - 0.25
            );
            task.a(BoxOutline.create(box, this.outline.getValue() ? this.color.getValue() : new Color(this.color.getValue()).cs(0.5F).getRGB()));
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
      private final long hG;
      private final int hH;
      private final Packet<?> hI;
      private Vector3d hJ;

      public QueuedPacket(Packet<?> packet, long longValue, int value, Vector3d vector3d) {
         this.hI = packet;
         this.hG = longValue;
         this.hH = value;
         if (vector3d != null) {
            this.hJ = new Vector3d(vector3d.x, vector3d.y, vector3d.z);
         }
      }
   }
}
