import com.moon.events.subscription.Subscribe;
import java.util.HashSet;
import java.util.Locale;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import lombok.Generated;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.inventory.Slot;
import net.minecraft.item.EnumAction;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.S02PacketChat;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.StringUtils;
import org.lwjgl.input.d;
import org.lwjgl.input.e;

public class ThePit extends Module {
   private final BooleanSetting automath = BooleanSetting.builder("automath")
      .defaultValue("Auto Math", true)
      .tooltip("Automatically solves \"QUICK MATHS\" prompts")
      .build();
   private final MultiSelectSetting<ThePitItemType> autoUseFeatures = MultiSelectSetting.builder("auto-use-features", ThePitItemType.class)
      .defaults("Auto-use features", ThePitItemType.GOLDEN_HEAD, ThePitItemType.AAA_RATED_STEAK, ThePitItemType.FRACTURED_SOUL, ThePitItemType.RAGE_POTATO)
      .build();
   private final BooleanSetting hideRewoundBots = BooleanSetting.builder("hide-rewound-bots").defaultValue("Hide rewound bots", true).build();
   private static final int of = 36;
   private static final int og = -1;
   private static final String oh = "Solve: ";
   private static final String oi = "QUICK MATHS";
   private static final String oj = "[0-9+\\-*/^().\\s]+";
   private final Queue<String> ok = new ConcurrentLinkedQueue<>();
   private final Stopwatch ol = new Stopwatch();
   private int om = -1;
   private PitItemContext on;
   private boolean oo;

   public ThePit(String text, String text2, String text3, ModuleCategory moduleCategory) {
      super(text, text2, text3, moduleCategory);
   }

   @Subscribe
   public void onPacket(PacketEvent packetEvent) {
      if (!this.ok.isEmpty() && this.automath.getValue()) {
         String text = this.ok.poll();
         NetworkUtils.sendChatMessage(text);
      }

      Packet packet = packetEvent.getPacket();
      if (!packetEvent.isOutgoing() && packet instanceof S02PacketChat) {
         IChatComponent iChatComponent = ((S02PacketChat)packet).getChatComponent();
         if (iChatComponent != null) {
            String text2 = iChatComponent.azW();
            String text3 = StringUtils.stripControlCodes(text2);
            if (text3.contains("QUICK MATHS") && text3.contains("Solve: ")) {
               String text4 = StringUtils.gn(text3);
               int value = text4.indexOf("Solve: ");
               if (value >= 0) {
                  String text5 = text4.substring(value + "Solve: ".length())
                     .replace("ClientboundLocationPacket", "*")
                     .replace("X", "*")
                     .replace("×", "*")
                     .replace("÷", "/")
                     .trim();
                  if (!text5.isEmpty() && text5.matches("[0-9+\\-*/^().\\s]+")) {
                     try {
                        double doubleValue = new ThePit.ExpressionParser(text5).ja();
                        if (Double.isNaN(doubleValue) || Double.isInfinite(doubleValue)) {
                           throw new ArithmeticException("result was not finite");
                        }

                        String text6 = q(doubleValue);
                        this.ok.clear();
                        if (this.automath.getValue()) {
                           this.ok.add("/achat " + text6);
                        }
                     } catch (Exception exception) {
                        String text7 = exception.getMessage() != null ? exception.getMessage() : exception.getClass().getSimpleName();
                        MoonClient.getInstance()
                           .getNotifications()
                           .a(Notification.rK().ar("The Pit - Auto Math").as("Failed to solve expression. " + text7).a(NotificationType.ERROR).j(3000L).rT());
                     }
                  } else {
                     MoonClient.getInstance()
                        .getNotifications()
                        .a(
                           Notification.rK()
                              .ar("The Pit - Auto Math")
                              .as("Could not calculate expression. Possibly unsafe.")
                              .a(NotificationType.ERROR)
                              .j(3000L)
                              .rT()
                        );
                  }
               }
            }
         }
      }
   }

   @Override
   public void onDisable() {
      if (mc.thePlayer != null && this.om != -1) {
         mc.thePlayer.inventory.currentItem = this.om;
      }

      this.iV();
      super.onDisable();
   }

   private void iV() {
      if (this.oo) {
         this.w(this.iW());
      }

      this.om = -1;
      this.on = null;
      this.oo = false;
   }

   @Subscribe
   public void a(CurrentItemEvent currentItemEvent) {
      if (this.om != -1) {
         currentItemEvent.setCurrentItem(this.om);
      }
   }

   @Subscribe
   public void onTick(TickEvent tickEvent) {
      if (tickEvent.getPhase() == TickEvent.a.PRE) {
         if (mc.thePlayer == null || mc.theWorld == null) {
            this.iV();
         } else if (this.on != null) {
            this.b(this.on);
         } else {
            if (this.oo) {
               if (mc.thePlayer.isUsingItem()) {
                  this.w(true);
                  return;
               }

               this.oo = false;
               this.w(this.iW());
            }

            if (this.om != -1) {
               mc.thePlayer.inventory.currentItem = this.om;
               this.om = -1;
               this.ol.reset();
            } else if (mc.currentScreen == null) {
               if (this.ol.checkAndReset(300L)) {
                  for (PitItemContext pitItemContext : this.iX()) {
                     ThePitItemType thePitItemType = pitItemContext.pitItemType();
                     if (this.autoUseFeatures.isSelected(thePitItemType)) {
                        this.a(pitItemContext);
                        break;
                     }
                  }
               }
            }
         }
      }
   }

   private void a(PitItemContext pitItemContext) {
      int value = pitItemContext.slot().slotNumber - 36;
      this.om = mc.thePlayer.inventory.currentItem;
      mc.thePlayer.inventory.currentItem = value;
      if (mc.thePlayer.isUsingItem()) {
         this.on = pitItemContext;
      } else {
         this.b(pitItemContext);
      }
   }

   private void b(PitItemContext pitItemContext) {
      this.on = null;
      ItemStack stack = mc.thePlayer.inventory.getCurrentItem();
      ThePitItemType thePitItemType = pitItemContext.pitItemType();
      if (stack != null && Item.getIdFromItem(stack.getItem()) == thePitItemType.itemId()) {
         mc.playerController.sendUseItem(mc.thePlayer, mc.theWorld, stack);
         mc.rightClickDelayTimer = 4;
         EnumAction enumAction = stack.getItemUseAction();
         if (mc.thePlayer.isUsingItem() && (enumAction == EnumAction.EAT || enumAction == EnumAction.DRINK)) {
            this.oo = true;
            this.w(true);
         }

         ChatUtils.sendMessage("<red>" + thePitItemType.displayName() + " <gray>was successfully used!");
      }
   }

   private void w(boolean flag) {
      KeyBinding.setKeyBindState(mc.gameSettings.keyBindUseItem.getKeyCode(), flag);
   }

   private boolean iW() {
      int value = mc.gameSettings.keyBindUseItem.getKeyCode();
      return value < 0 ? e.kU(value + 100) : d.kR(value);
   }

   private Set<PitItemContext> iX() {
      HashSet set = new HashSet();
      if (mc.thePlayer != null && mc.thePlayer.inventoryContainer != null) {
         ThePitItemType[] thePitItemTypeArray = ThePitItemType.values();

         for (Slot slot : mc.thePlayer.inventoryContainer.inventorySlots) {
            if (slot.slotNumber >= 36) {
               ItemStack stack = slot.getStack();
               if (stack != null) {
                  for (ThePitItemType thePitItemType : thePitItemTypeArray) {
                     boolean flag = thePitItemType.predicate().test(mc, stack);
                     boolean flag2 = thePitItemType.itemId() == Item.getIdFromItem(stack.getItem());
                     if (flag && flag2) {
                        set.add(new PitItemContext(thePitItemType, slot, stack));
                     }
                  }
               }
            }
         }

         return set;
      } else {
         return set;
      }
   }

   private static String q(double doubleValue) {
      if (doubleValue == Math.rint(doubleValue) && Math.abs(doubleValue) < 1.0E15) {
         return String.valueOf((long)doubleValue);
      }

      String text = String.format(Locale.ROOT, "%.2f", doubleValue);
      return text.replaceAll("0+$", "").replaceAll("\\.$", "");
   }

   @Generated
   public BooleanSetting iY() {
      return this.hideRewoundBots;
   }

   private static final class ExpressionParser {
      private final String op;
      private int oq = -1;
      private int or;

      ExpressionParser(String text) {
         this.op = text;
         this.iZ();
      }

      private void iZ() {
         this.or = ++this.oq < this.op.length() ? this.op.charAt(this.oq) : -1;
      }

      private boolean u(int value) {
         while (this.or == 32 || this.or == 9) {
            this.iZ();
         }

         if (this.or == value) {
            this.iZ();
            return true;
         } else {
            return false;
         }
      }

      double ja() {
         double doubleValue = this.jb();

         while (this.or == 32 || this.or == 9) {
            this.iZ();
         }

         if (this.oq < this.op.length()) {
            throw new IllegalArgumentException("Unexpected '" + (char)this.or + "'");
         } else {
            return doubleValue;
         }
      }

      private double jb() {
         double doubleValue = this.jc();

         while (true) {
            while (!this.u(43)) {
               if (!this.u(45)) {
                  return doubleValue;
               }

               doubleValue -= this.jc();
            }

            doubleValue += this.jc();
         }
      }

      private double jc() {
         double doubleValue = this.jd();

         while (true) {
            while (!this.u(42)) {
               if (!this.u(47)) {
                  return doubleValue;
               }

               double doubleValue2 = this.jd();
               if (doubleValue2 == 0.0) {
                  throw new ArithmeticException("Division by zero");
               }

               doubleValue /= doubleValue2;
            }

            doubleValue *= this.jd();
         }
      }

      private double jd() {
         double doubleValue = this.je();
         return this.u(94) ? Math.pow(doubleValue, this.jd()) : doubleValue;
      }

      private double je() {
         if (this.u(43)) {
            return this.je();
         } else {
            return this.u(45) ? -this.je() : this.jf();
         }
      }

      private double jf() {
         if (this.u(40)) {
            double doubleValue = this.jb();
            if (!this.u(41)) {
               throw new IllegalArgumentException("Missing ')'");
            } else {
               return doubleValue;
            }
         } else {
            while (this.or == 32 || this.or == 9) {
               this.iZ();
            }

            int value = this.oq;

            while (this.or >= 48 && this.or <= 57 || this.or == 46) {
               this.iZ();
            }

            if (value == this.oq) {
               throw new IllegalArgumentException(this.or == -1 ? "Unexpected end" : "Unexpected '" + (char)this.or + "'");
            } else {
               return Double.parseDouble(this.op.substring(value, this.oq));
            }
         }
      }
   }
}
