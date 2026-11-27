import com.moon.events.subscription.Subscribe;
import lombok.Generated;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBow;
import net.minecraft.item.ItemSword;

public class NoSlowDown extends Module {
   public final MultiSelectSetting<NoSlowDown.Feature> features = MultiSelectSetting.builder("features", NoSlowDown.Feature.class)
      .defaults(
         "Features",
         NoSlowDown.Feature.SNEAKING,
         NoSlowDown.Feature.SWORDS,
         NoSlowDown.Feature.CONSUMABLE,
         NoSlowDown.Feature.SPRINTING,
         NoSlowDown.Feature.BLOCKS
      )
      .build();
   public final ModeSetting<NoSlowDown.Mode> bypassMode = ModeSetting.builder("bypass-mode", NoSlowDown.Mode.class, this)
      .defaultValue("Bypass Mode", NoSlowDown.Mode.VANILLA)
      .build();
   public final BooleanSetting reBlock = BooleanSetting.builder("re-block")
      .defaultValue("Re-block", false)
      .visibility(() -> this.bypassMode.getValue() == NoSlowDown.Mode.SPOOF)
      .build();

   public NoSlowDown(String text, String text2, String text3, ModuleCategory moduleCategory) {
      super(text, text2, text3, moduleCategory);
   }

   @Subscribe
   public void onTick(TickEvent tickEvent) {
      if (tickEvent.getPhase() == TickEvent.a.POST) {
         this.setSuffix(this.bypassMode.getValue().displayName());
      }
   }

   @Subscribe
   public void onNoSlowDown(NoSlowDownEvent noSlowDownEvent) {
      switch (noSlowDownEvent.getCause()) {
         case ITEM:
            if (minecraft.thePlayer.getHeldItem() == null) {
               return;
            }

            Item item = minecraft.thePlayer.getHeldItem().getItem();
            if (item instanceof ItemSword) {
               noSlowDownEvent.setCancelled(this.features.isSelected(NoSlowDown.Feature.SWORDS));
            } else if (item instanceof ItemBow) {
               noSlowDownEvent.setCancelled(this.features.isSelected(NoSlowDown.Feature.BOW));
            } else {
               noSlowDownEvent.setCancelled(this.features.isSelected(NoSlowDown.Feature.CONSUMABLE));
            }

            if (minecraft.gameSettings.keyBindSprint.isKeyDown() && minecraft.thePlayer.movementInput.moveForward > 0.0F) {
               minecraft.thePlayer.setSprinting(true);
            }
            break;
         case SNEAKING:
            if (this.features.isSelected(NoSlowDown.Feature.SNEAKING)) {
               noSlowDownEvent.setCancelled(true);
            }
            break;
         case SPRINTING:
            if (this.features.isSelected(NoSlowDown.Feature.SPRINTING)) {
               noSlowDownEvent.setCancelled(true);
            }
            break;
         case BLOCKS:
            if (this.features.isSelected(NoSlowDown.Feature.BLOCKS)) {
               noSlowDownEvent.setCancelled(true);
            }
      }
   }

   public enum Feature implements DisplayNameProvider {
      SWORDS("Swords"),
      CONSUMABLE("Consumable"),
      BOW("Bow"),
      SNEAKING("Sneaking"),
      SPRINTING("Sprinting"),
      BLOCKS("Blocks");

      private final String name;

      @Override
      public String displayName() {
         return this.name;
      }

      @Generated
      Feature(String text) {
         this.name = text;
      }
   }

   private enum Mode implements ModuleMode<NoSlowDown>, DisplayNameProvider {
      VANILLA("Vanilla", new NoSlowDownVanilla()),
      NCP("NCP", new NoSlowDownNCP()),
      UPDATED_NCP("Updated NCP", new NoSlowDownUpdatedNCP()),
      WATCHDOG("Watchdog", new NoSlowDownWatchdog()),
      SPOOF("Spoof", new NoSlowDownSpoof()),
      INVALID("Invalid", new NoSlowDownInvalid());

      private final String name;
      private final ModuleReference<NoSlowDown> mode;

      @Override
      public String displayName() {
         return this.name;
      }

      @Override
      public ModuleReference<NoSlowDown> mode() {
         return this.mode;
      }

      @Generated
      Mode(String text, ModuleReference<NoSlowDown> moduleReference) {
         this.name = text;
         this.mode = moduleReference;
      }
   }
}
