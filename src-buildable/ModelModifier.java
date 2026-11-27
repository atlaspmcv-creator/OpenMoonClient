import com.moon.events.priority.Priority;
import com.moon.events.subscription.Subscribe;
import lombok.Generated;
import net.minecraft.entity.player.EntityPlayer;

public class ModelModifier extends Module {
   public final MultiSelectSetting<ModelModifier.Modifier> selfModifiers = MultiSelectSetting.builder("self-modifiers", ModelModifier.Modifier.class)
      .defaults("Self modifiers", ModelModifier.Modifier.BABY)
      .build();
   public final MultiSelectSetting<ModelModifier.Modifier> otherModifiers = MultiSelectSetting.builder("other-modifiers", ModelModifier.Modifier.class)
      .defaults("Other modifiers", ModelModifier.Modifier.BABY)
      .build();

   public ModelModifier(String text, String text2, String text3, ModuleCategory moduleCategory) {
      super(text, text2, text3, moduleCategory);
   }

   @Override
   public void onDisable() {
   }

   @Subscribe
   public void onUpdate(UpdateEvent updateEvent) {
   }

   @Subscribe
   public void onArmorRender(ArmorRenderEvent armorRenderEvent) {
      if (armorRenderEvent.getEntity() instanceof EntityPlayer) {
         if (armorRenderEvent.getEntity().getEntityId() == minecraft.thePlayer.getEntityId()) {
            armorRenderEvent.setCancelled(this.selfModifiers.isSelected(ModelModifier.Modifier.HIDE_ARMOR));
         } else {
            armorRenderEvent.setCancelled(this.otherModifiers.isSelected(ModelModifier.Modifier.HIDE_ARMOR));
         }
      }
   }

   @Subscribe(priority = Priority.HIGH)
   public void onLivingEntityRender(LivingEntityRenderEvent livingEntityRenderEvent) {
      if (livingEntityRenderEvent.getEntity() instanceof EntityPlayer) {
         if (livingEntityRenderEvent.getEntity().getEntityId() == minecraft.thePlayer.getEntityId()) {
            livingEntityRenderEvent.setBaby(this.selfModifiers.isSelected(ModelModifier.Modifier.BABY));
            livingEntityRenderEvent.setRiding(this.selfModifiers.isSelected(ModelModifier.Modifier.RIDING));
         } else {
            livingEntityRenderEvent.setBaby(this.otherModifiers.isSelected(ModelModifier.Modifier.BABY));
            livingEntityRenderEvent.setRiding(this.otherModifiers.isSelected(ModelModifier.Modifier.RIDING));
         }
      }
   }

   public enum Modifier implements DisplayNameProvider {
      BABY("Baby"),
      RIDING("Riding"),
      HIDE_ARMOR("Hide armor");

      private final String name;

      @Override
      public String displayName() {
         return this.name;
      }

      @Generated
      Modifier(String text) {
         this.name = text;
      }
   }
}
