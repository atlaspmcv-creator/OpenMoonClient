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
   private static final int hotbarSlotStart = 36;
   private static final int noSlot = -1;
   private static final String solvePrefix = "Solve: ";
   private static final String quickMathsText = "QUICK MATHS";
   private static final String expressionPattern = "[0-9+\\-*/^().\\s]+";
   private final Queue<String> pendingMessages = new ConcurrentLinkedQueue<>();
   private final Stopwatch cooldownTimer = new Stopwatch();
   private int previousSlot = -1;
   private PitItemContext on;
   private boolean usingItem;

   public ThePit(String text, String text2, String text3, ModuleCategory moduleCategory) {
      super(text, text2, text3, moduleCategory);
   }

   @Subscribe
   public void onPacket(PacketEvent packetEvent) {
      if (!this.pendingMessages.isEmpty() && this.automath.getValue()) {
         String text = this.pendingMessages.poll();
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
                        double doubleValue = new ThePit.ExpressionParser(text5).parse();
                        if (Double.isNaN(doubleValue) || Double.isInfinite(doubleValue)) {
                           throw new ArithmeticException("result was not finite");
                        }

                        String text6 = formatNumber(doubleValue);
                        this.pendingMessages.clear();
                        if (this.automath.getValue()) {
                           this.pendingMessages.add("/achat " + text6);
                        }
                     } catch (Exception exception) {
                        String text7 = exception.getMessage() != null ? exception.getMessage() : exception.getClass().getSimpleName();
                        MoonClient.getInstance()
                           .getNotifications()
                           .add(Notification.builder().title("The Pit - Auto Math").message("Failed to solve expression. " + text7).type(NotificationType.ERROR).duration(3000L).build());
                     }
                  } else {
                     MoonClient.getInstance()
                        .getNotifications()
                        .add(
                           Notification.builder()
                              .title("The Pit - Auto Math")
                              .message("Could not calculate expression. Possibly unsafe.")
                              .type(NotificationType.ERROR)
                              .duration(3000L)
                              .build()
                        );
                  }
               }
            }
         }
      }
   }

   @Override
   public void onDisable() {
      if (minecraft.thePlayer != null && this.previousSlot != -1) {
         minecraft.thePlayer.inventory.currentItem = this.previousSlot;
      }

      this.resetState();
      super.onDisable();
   }

   private void resetState() {
      if (this.usingItem) {
         this.setUseKeyPressed(this.isUseKeyDown());
      }

      this.previousSlot = -1;
      this.on = null;
      this.usingItem = false;
   }

   @Subscribe
   public void onCurrentItem(CurrentItemEvent currentItemEvent) {
      if (this.previousSlot != -1) {
         currentItemEvent.setCurrentItem(this.previousSlot);
      }
   }

   @Subscribe
   public void onTick(TickEvent tickEvent) {
      if (tickEvent.getPhase() == TickEvent.a.PRE) {
         if (minecraft.thePlayer == null || minecraft.theWorld == null) {
            this.resetState();
         } else if (this.on != null) {
            this.useItem(this.on);
         } else {
            if (this.usingItem) {
               if (minecraft.thePlayer.isUsingItem()) {
                  this.setUseKeyPressed(true);
                  return;
               }

               this.usingItem = false;
               this.setUseKeyPressed(this.isUseKeyDown());
            }

            if (this.previousSlot != -1) {
               minecraft.thePlayer.inventory.currentItem = this.previousSlot;
               this.previousSlot = -1;
               this.cooldownTimer.reset();
            } else if (minecraft.currentScreen == null) {
               if (this.cooldownTimer.checkAndReset(300L)) {
                  for (PitItemContext pitItemContext : this.findUsableItems()) {
                     ThePitItemType thePitItemType = pitItemContext.pitItemType();
                     if (this.autoUseFeatures.isSelected(thePitItemType)) {
                        this.selectItem(pitItemContext);
                        break;
                     }
                  }
               }
            }
         }
      }
   }

   private void selectItem(PitItemContext pitItemContext) {
      int value = pitItemContext.slot().slotNumber - 36;
      this.previousSlot = minecraft.thePlayer.inventory.currentItem;
      minecraft.thePlayer.inventory.currentItem = value;
      if (minecraft.thePlayer.isUsingItem()) {
         this.on = pitItemContext;
      } else {
         this.useItem(pitItemContext);
      }
   }

   private void useItem(PitItemContext pitItemContext) {
      this.on = null;
      ItemStack stack = minecraft.thePlayer.inventory.getCurrentItem();
      ThePitItemType thePitItemType = pitItemContext.pitItemType();
      if (stack != null && Item.getIdFromItem(stack.getItem()) == thePitItemType.itemId()) {
         minecraft.playerController.sendUseItem(minecraft.thePlayer, minecraft.theWorld, stack);
         minecraft.rightClickDelayTimer = 4;
         EnumAction enumAction = stack.getItemUseAction();
         if (minecraft.thePlayer.isUsingItem() && (enumAction == EnumAction.EAT || enumAction == EnumAction.DRINK)) {
            this.usingItem = true;
            this.setUseKeyPressed(true);
         }

         ChatUtils.sendMessage("<red>" + thePitItemType.displayName() + " <gray>was successfully used!");
      }
   }

   private void setUseKeyPressed(boolean flag) {
      KeyBinding.setKeyBindState(minecraft.gameSettings.keyBindUseItem.getKeyCode(), flag);
   }

   private boolean isUseKeyDown() {
      int value = minecraft.gameSettings.keyBindUseItem.getKeyCode();
      return value < 0 ? e.kU(value + 100) : d.kR(value);
   }

   private Set<PitItemContext> findUsableItems() {
      HashSet set = new HashSet();
      if (minecraft.thePlayer != null && minecraft.thePlayer.inventoryContainer != null) {
         ThePitItemType[] thePitItemTypeArray = ThePitItemType.values();

         for (Slot slot : minecraft.thePlayer.inventoryContainer.inventorySlots) {
            if (slot.slotNumber >= 36) {
               ItemStack stack = slot.getStack();
               if (stack != null) {
                  for (ThePitItemType thePitItemType : thePitItemTypeArray) {
                     boolean flag = thePitItemType.predicate().test(minecraft, stack);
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

   private static String formatNumber(double doubleValue) {
      if (doubleValue == Math.rint(doubleValue) && Math.abs(doubleValue) < 1.0E15) {
         return String.valueOf((long)doubleValue);
      }

      String text = String.format(Locale.ROOT, "%.2f", doubleValue);
      return text.replaceAll("0+$", "").replaceAll("\\.$", "");
   }

   @Generated
   public BooleanSetting getHideRewoundBots() {
      return this.hideRewoundBots;
   }

   private static final class ExpressionParser {
      private final String expression;
      private int position = -1;
      private int currentChar;

      ExpressionParser(String text) {
         this.expression = text;
         this.advance();
      }

      private void advance() {
         this.currentChar = ++this.position < this.expression.length() ? this.expression.charAt(this.position) : -1;
      }

      private boolean match(int value) {
         while (this.currentChar == 32 || this.currentChar == 9) {
            this.advance();
         }

         if (this.currentChar == value) {
            this.advance();
            return true;
         } else {
            return false;
         }
      }

      double parse() {
         double doubleValue = this.parseAdditive();

         while (this.currentChar == 32 || this.currentChar == 9) {
            this.advance();
         }

         if (this.position < this.expression.length()) {
            throw new IllegalArgumentException("Unexpected '" + (char)this.currentChar + "'");
         } else {
            return doubleValue;
         }
      }

      private double parseAdditive() {
         double doubleValue = this.parseMultiplicative();

         while (true) {
            while (!this.match(43)) {
               if (!this.match(45)) {
                  return doubleValue;
               }

               doubleValue -= this.parseMultiplicative();
            }

            doubleValue += this.parseMultiplicative();
         }
      }

      private double parseMultiplicative() {
         double doubleValue = this.parsePower();

         while (true) {
            while (!this.match(42)) {
               if (!this.match(47)) {
                  return doubleValue;
               }

               double doubleValue2 = this.parsePower();
               if (doubleValue2 == 0.0) {
                  throw new ArithmeticException("Division by zero");
               }

               doubleValue /= doubleValue2;
            }

            doubleValue *= this.parsePower();
         }
      }

      private double parsePower() {
         double doubleValue = this.parseUnary();
         return this.match(94) ? Math.pow(doubleValue, this.parsePower()) : doubleValue;
      }

      private double parseUnary() {
         if (this.match(43)) {
            return this.parseUnary();
         } else {
            return this.match(45) ? -this.parseUnary() : this.parsePrimary();
         }
      }

      private double parsePrimary() {
         if (this.match(40)) {
            double doubleValue = this.parseAdditive();
            if (!this.match(41)) {
               throw new IllegalArgumentException("Missing ')'");
            } else {
               return doubleValue;
            }
         } else {
            while (this.currentChar == 32 || this.currentChar == 9) {
               this.advance();
            }

            int value = this.position;

            while (this.currentChar >= 48 && this.currentChar <= 57 || this.currentChar == 46) {
               this.advance();
            }

            if (value == this.position) {
               throw new IllegalArgumentException(this.currentChar == -1 ? "Unexpected end" : "Unexpected '" + (char)this.currentChar + "'");
            } else {
               return Double.parseDouble(this.expression.substring(value, this.position));
            }
         }
      }
   }
}
