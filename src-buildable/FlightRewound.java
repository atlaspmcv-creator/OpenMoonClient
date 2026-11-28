import com.moon.events.subscription.Subscribe;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.network.play.server.S08PacketPlayerPosLook;
import net.minecraft.network.play.server.S19PacketEntityStatus;
import net.minecraft.item.ItemEnderPearl;
import net.minecraft.item.ItemFireball;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.Potion;

/**
 * Rewound flight ported from Adjust's RewoundFlightMode.
 *
 * <p>States: DAMAGE (self-damage into the glide), XPROSS (drop), DISABLER
 * (the timed fly window). The Rewound-specific server trackers are replaced by
 * the local fly-time window; every motion, packet and message matches the v99
 * source.</p>
 */
public class FlightRewound extends ModuleReference<Flight> {
   private State state;
   private int stage;
   private int groundTicks;
   private double moveSpeed;
   private boolean waitingForDamage;
   private long flyStart;
   private long timerStart;
   private boolean timerActive;
   private ProjectileStage projectileStage;
   private int projectileSlot = -1;
   private long hoverStart;
   private int sentPackets;

   public FlightRewound() {
      super(Flight.class);
   }

   @Override
   public void onEnable() {
      this.state = null;
      this.stage = 0;
      this.groundTicks = 0;
      this.moveSpeed = 0.0;
      this.waitingForDamage = false;
      this.flyStart = 0L;
      this.timerStart = 0L;
      this.timerActive = false;
      this.projectileStage = null;
      this.projectileSlot = -1;
      this.sentPackets = 0;
      if (minecraft.thePlayer == null) {
         return;
      }

      if (this.module().rewoundDisabler.getValue() && this.tryStartDisabler()) {
         return;
      }

      if (minecraft.thePlayer.onGround) {
         this.state = State.DAMAGE;
      } else if (this.module().rewoundDrop.getValue() && minecraft.thePlayer.fallDistance > 4.0F) {
         this.state = State.XPROSS;
         this.flyStart = System.currentTimeMillis();
      } else {
         this.state = State.DISABLER;
         this.flyStart = System.currentTimeMillis();
      }
   }

   @Override
   public void onDisable() {
      minecraft.timer.timerSpeed = 1.0F;
      this.timerActive = false;
      this.waitingForDamage = false;
   }

   @Subscribe
   public void onUpdate(UpdateEvent updateEvent) {
      if (updateEvent.getPhase() != UpdateEvent.Phase.PRE || minecraft.thePlayer == null) {
         return;
      }
      if (this.state == null) {
         this.module().setEnabled(false);
         return;
      }

      if (this.state == State.DISABLER && System.currentTimeMillis() - this.flyStart >= this.module().rewoundFlyTime.getValue()) {
         this.module().setEnabled(false);
         return;
      }

      if (this.state == State.DISABLER_HOVER) {
         if (System.currentTimeMillis() - this.hoverStart > 5000L) {
            this.module().setEnabled(false);
            this.notify("Failed to disable movement checks.");
         }
         return;
      }

      if (this.state == State.DISABLER_PEARL || this.state == State.DISABLER_FIREBALL) {
         this.updateProjectile();
         return;
      }

      if (this.state == State.DAMAGE) {
         if (this.stage == 0) {
            if (minecraft.thePlayer.onGround) {
               if (this.module().rewoundDamage.getValue() != DamageMode.NONE && this.sendSelfDamagePackets()) {
                  if (this.module().rewoundDamage.getValue() == DamageMode.WAIT) {
                     this.waitingForDamage = true;
                  } else {
                     this.stage = 1;
                  }
                  if (this.module().rewoundTimer.getValue()) {
                     this.timerStart = System.currentTimeMillis();
                     this.timerActive = true;
                  }
               } else {
                  this.stage = 4;
               }
            }
         } else {
            if ((this.groundTicks & 1) == 0) {
               double offset = 1.0E-9 - Math.random() * 9.9999E-10;
               minecraft.thePlayer.setPosition(minecraft.thePlayer.posX, minecraft.thePlayer.posY + offset, minecraft.thePlayer.posZ);
            }
            this.groundTicks++;
         }
      }

      if (this.module().rewoundBobbing.getValue() == BobbingMode.ALWAYS
         || this.module().rewoundBobbing.getValue() == BobbingMode.NORMAL_ONLY && this.state == State.DAMAGE) {
         minecraft.thePlayer.cameraYaw = 0.1F;
      }
   }

   @Subscribe
   public void onMove(MoveEvent moveEvent) {
      if (this.state == null || minecraft.thePlayer == null) {
         return;
      }

      switch (this.state) {
         case DAMAGE: {
            double baseSpeed = MoveUtils.getBaseSpeed();
            if (this.stage == 0) {
               this.moveSpeed = this.waitingForDamage ? 0.0 : baseSpeed;
            } else if (this.stage == 1) {
               minecraft.thePlayer.motionY = 0.0;
               this.moveSpeed = this.module().rewoundSpeed.getValue();
            } else if (this.stage == 2) {
               minecraft.thePlayer.motionY = 0.42;
               this.moveSpeed *= 2.145;
            } else if (this.stage == 3) {
               minecraft.thePlayer.motionY = 0.0;
               this.moveSpeed = this.friction(MoveUtils.getHorizontalSpeed(), baseSpeed);
            } else {
               this.moveSpeed = this.friction(MoveUtils.getHorizontalSpeed(), baseSpeed) - 1.0E-5;
               minecraft.thePlayer.motionY = 0.0;
               if (minecraft.thePlayer.onGround && this.moveSpeed > baseSpeed) {
                  this.module().setEnabled(false);
                  return;
               }
            }

            this.moveSpeed = Math.max(this.moveSpeed, baseSpeed);
            this.applySpeed(moveEvent, this.moveSpeed);

            if (this.stage >= 1) {
               if (this.timerActive) {
                  if (System.currentTimeMillis() - this.timerStart >= this.module().rewoundTimerTime.getValue()) {
                     this.timerActive = false;
                     minecraft.timer.timerSpeed = 1.0F;
                  } else {
                     minecraft.timer.timerSpeed = this.module().rewoundTimerSpeed.getValue();
                  }
               }
               this.stage++;
               if (this.stage >= 8) {
                  this.state = State.DISABLER;
                  this.flyStart = System.currentTimeMillis();
                  this.notify("You can fly for 3 seconds.");
               }
            }
            break;
         }
         case XPROSS: {
            if (minecraft.thePlayer.onGround || System.currentTimeMillis() - this.flyStart >= 3000L) {
               this.module().setEnabled(false);
               return;
            }
            if (minecraft.thePlayer.getHealth() < 6.0F) {
               this.module().setEnabled(false);
               this.notify("Automatically disabled due to being on low health.");
               return;
            }
            this.applySpeed(moveEvent, this.module().rewoundDropSpeed.getValue());
            minecraft.thePlayer.motionY = 0.0;
            break;
         }
         case DISABLER_HOVER: {
            this.applySpeed(moveEvent, 0.0);
            minecraft.thePlayer.motionY = 0.0;
            break;
         }
         case DISABLER_PEARL:
         case DISABLER_FIREBALL: {
            this.applySpeed(moveEvent, 0.0);
            break;
         }
         case DISABLER: {
            double motionY = 0.0;
            if (minecraft.gameSettings.keyBindJump.isKeyDown()) {
               motionY += this.module().rewoundVerticalSpeed.getValue();
            }
            if (minecraft.gameSettings.keyBindSneak.isKeyDown()) {
               motionY -= this.module().rewoundVerticalSpeed.getValue();
            }
            minecraft.thePlayer.motionY = motionY;
            this.applySpeed(moveEvent, this.module().rewoundHorizontalSpeed.getValue());
            break;
         }
      }

      moveEvent.setY(minecraft.thePlayer.motionY);
   }

   @Subscribe
   public void onPacket(PacketEvent packetEvent) {
      if (packetEvent.isOutgoing() || minecraft.thePlayer == null) {
         return;
      }
      if (this.state == State.DISABLER_HOVER && packetEvent.getPacket() instanceof S08PacketPlayerPosLook) {
         if (System.currentTimeMillis() - this.hoverStart < 3920L) {
            this.module().setEnabled(false);
            this.notify("Failed to disable movement checks.");
         } else {
            this.startDisabler();
            this.notify("You can fly for 3 seconds.");
         }
      } else if (this.state == State.DAMAGE && packetEvent.getPacket() instanceof S08PacketPlayerPosLook) {
         this.module().setEnabled(false);
         this.notify("Automatically disabled due to lag back.");
      } else if (this.state == State.DAMAGE
         && this.stage == 0
         && this.waitingForDamage
         && packetEvent.getPacket() instanceof S19PacketEntityStatus status) {
         if (status.getOpCode() == 2 && status.getEntity(minecraft.theWorld) == minecraft.thePlayer) {
            this.waitingForDamage = false;
            this.stage = 1;
         }
      }
   }

   /** Rewound disabler startup: packet hover, ender pearl or fireball. */
   private boolean tryStartDisabler() {
      if (!minecraft.thePlayer.onGround
         && this.module().rewoundPacket.getValue()
         && !minecraft.thePlayer.Lx()
         && (minecraft.thePlayer.fallDistance < 4.0F || !this.module().rewoundDrop.getValue())) {
         this.state = State.DISABLER_HOVER;
         this.hoverStart = System.currentTimeMillis();
         double x = minecraft.thePlayer.posX;
         double y = minecraft.thePlayer.posY;
         double z = minecraft.thePlayer.posZ;
         minecraft.thePlayer.sendQueue.addToSendQueue(new C03PacketPlayer.C04PacketPlayerPosition(x, y + 0.2, z, false));
         minecraft.thePlayer.sendQueue.addToSendQueue(new C03PacketPlayer.C04PacketPlayerPosition(x, y + 0.1, z, false));
         minecraft.thePlayer.setPosition(x, y + 0.1, z);
         return true;
      }

      if (this.module().rewoundEnderPearl.getValue()) {
         int slot = this.findHotbarSlot(ItemEnderPearl.class);
         if (slot != -1) {
            this.projectileSlot = slot;
            this.projectileStage = ProjectileStage.ROTATE;
            this.state = State.DISABLER_PEARL;
            return true;
         }
      }

      if (this.module().rewoundFireball.getValue()) {
         int slot = this.findHotbarSlot(ItemFireball.class);
         if (slot != -1) {
            this.projectileSlot = slot;
            this.projectileStage = ProjectileStage.ROTATE;
            this.state = State.DISABLER_FIREBALL;
            return true;
         }
      }
      return false;
   }

   private int findHotbarSlot(Class<?> itemType) {
      for (int slot = 0; slot < 9; slot++) {
         ItemStack stack = minecraft.thePlayer.inventory.getStackInSlot(slot);
         if (stack != null && itemType.isInstance(stack.getItem())) {
            return slot;
         }
      }
      return -1;
   }

   private void updateProjectile() {
      if (this.projectileStage == ProjectileStage.ROTATE) {
         minecraft.thePlayer.rotationPitch = 90.0F;
         this.projectileStage = ProjectileStage.THROW;
      } else if (this.projectileStage == ProjectileStage.THROW) {
         if (this.projectileSlot >= 0) {
            minecraft.thePlayer.inventory.currentItem = this.projectileSlot;
            ItemStack stack = minecraft.thePlayer.inventory.getCurrentItem();
            if (stack != null && minecraft.playerController != null) {
               minecraft.playerController.sendUseItem(minecraft.thePlayer, minecraft.theWorld, stack);
            }
         }
         this.projectileStage = ProjectileStage.WAITING;
         this.flyStart = System.currentTimeMillis();
      } else if (this.projectileStage == ProjectileStage.WAITING
         && System.currentTimeMillis() - this.flyStart > 500L) {
         this.startDisabler();
         this.notify("You can fly for 3 seconds.");
      }
   }

   private void startDisabler() {
      this.state = State.DISABLER;
      this.flyStart = System.currentTimeMillis();
   }

   private void applySpeed(MoveEvent moveEvent, double speed) {
      if (minecraft.thePlayer.Lx()) {
         moveEvent.setDirection(speed);
      } else {
         moveEvent.setDirection(0.0);
      }
   }

   private double friction(double lastDistance, double baseSpeed) {
      return Math.max(
         Math.max(lastDistance - lastDistance / 160.0, lastDistance - (lastDistance - baseSpeed) / 33.3),
         lastDistance - (lastDistance - baseSpeed) * 0.02
      );
   }

   private boolean sendSelfDamagePackets() {
      double x = minecraft.thePlayer.posX;
      double y = minecraft.thePlayer.posY;
      double z = minecraft.thePlayer.posZ;
      double fallDistance = 3.1;
      if (minecraft.thePlayer.isPotionActive(Potion.jump)) {
         fallDistance += minecraft.thePlayer.getActivePotionEffect(Potion.jump).getAmplifier() + 1;
      }
      double step = 0.06249;
      int count = (int)(fallDistance / step) * 2 + 1;
      if (this.sentPackets + count >= 795) {
         return false;
      }
      for (double distance = 0.0; distance < fallDistance; distance += step) {
         minecraft.thePlayer.sendQueue.addToSendQueue(new C03PacketPlayer.C04PacketPlayerPosition(x, y + step, z, false));
         minecraft.thePlayer.sendQueue.addToSendQueue(new C03PacketPlayer.C04PacketPlayerPosition(x, y, z, false));
      }
      minecraft.thePlayer.sendQueue.addToSendQueue(new C03PacketPlayer.C04PacketPlayerPosition(x, y, z, true));
      this.sentPackets += count;
      return true;
   }

   private void notify(String text) {
      MoonClient.getInstance().getNotifications().add(
         Notification.builder().title("Flight").message(text).type(NotificationType.INFO).duration(3000L).build()
      );
   }

   public enum DamageMode implements DisplayNameProvider {
      NORMAL("Normal"),
      WAIT("Wait"),
      NONE("None");

      private final String displayName;

      DamageMode(String text) {
         this.displayName = text;
      }

      @Override
      public String displayName() {
         return this.displayName;
      }
   }

   public enum BobbingMode implements DisplayNameProvider {
      NONE("None"),
      NORMAL_ONLY("Normal only"),
      ALWAYS("Always");

      private final String displayName;

      BobbingMode(String text) {
         this.displayName = text;
      }

      @Override
      public String displayName() {
         return this.displayName;
      }
   }

   public enum State {
      DAMAGE,
      XPROSS,
      DISABLER,
      DISABLER_PEARL,
      DISABLER_FIREBALL,
      DISABLER_HOVER
   }

   public enum ProjectileStage {
      ROTATE,
      THROW,
      WAITING
   }
}
