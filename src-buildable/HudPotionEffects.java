import com.moon.events.subscription.Subscribe;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.gui.GuiChat;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.StatCollector;

public class HudPotionEffects implements HudComponent {
   private final ResourceLocation iconTexture = new ResourceLocation("textures/gui/container/inventory.png");
   private static final float textureScale = 0.00390625F;
   private static final int iconSize = 9;
   private final Map<Potion, PotionEffect> activeEffects = new HashMap<>();
   private final List<Potion> sortedPotions = new ArrayList<>();
   private HUD hud;
   private RenderTask textureTask;

   @Override
   public void renderRect(RenderTask task) {
   }

   @Override
   public void renderRoundedRect(RenderTask task) {
   }

   @Override
   public void renderOverlay(RenderTask task) {
   }

   @Override
   public void renderContent(RenderTask task) {
      this.ensureHud();
      if (this.hud.getPotCustomFont().getValue() && this.hud.getPotEnabled().getValue()) {
         Font font = this.hud.getCustomFontType().getValue().supplier().get();
         ScaledResolution scaledResolution = ScaledResolutionManager.getScaledResolution();
         scaledResolution.dd(1.0F / this.hud.getScale().getValue());
         if (this.textureTask != null) {
            this.textureTask.getState().release();
         }

         this.textureTask = RenderTask.builder().shader(ShaderType.TEXTURE_COL).vertexBuffer().pipelineOption().build();
         float floatValue = minecraft.currentScreen instanceof GuiChat ? 12.0F / this.hud.getScale().getValue() : 0.0F;
         if (this.hud.getInfoBuildEnabled().getValue() && !(minecraft.currentScreen instanceof GuiChat)) {
            floatValue += this.E(9);
         }

         for (Potion potion : this.sortedPotions) {
            PotionEffect potionEffect = this.activeEffects.get(potion);
            String text = this.getEffectText(potion, potionEffect);
            float floatValue2 = scaledResolution.getScaledWidth() - font.getStringWidth(text, 9.0F) - 2.0F;
            float floatValue3 = font.M(9.0F);
            float floatValue4 = scaledResolution.getScaledHeight() - floatValue3 - 2.0F - floatValue;
            int value = potion.getStatusIconIndex();
            font.drawTextShadowed(this.hud.on(), text, 9.0F, floatValue2, floatValue4, potion.getLiquidColor() | 0xFF000000);
            float floatValue5 = value % 8 * 18;
            float floatValue6 = 198 + value / 8 * 18;
            float floatValue7 = 11.0F;
            if (this.hud.getPotShowIcons().getValue()) {
               this.textureTask
                  .addDrawCommand(
                     TintedTextureRect.create(
                        floatValue2 - floatValue7 - 2.0F,
                        floatValue4,
                        floatValue2 - 2.0F,
                        floatValue4 + floatValue7,
                        floatValue5 * 0.00390625F,
                        floatValue6 * 0.00390625F,
                        (floatValue5 + 18.0F) * 0.00390625F,
                        (floatValue6 + 18.0F) * 0.00390625F,
                        -1
                     )
                  );
            }

            floatValue += floatValue3;
         }

         scaledResolution.si();
      }
   }

   @Override
   public void renderFallbackText() {
      this.ensureHud();
      if (!this.hud.getPotCustomFont().getValue() && this.hud.getPotEnabled().getValue()) {
         ScaledResolution scaledResolution = ScaledResolutionManager.getScaledResolution();
         scaledResolution.dd(1.0F / this.hud.getScale().getValue());
         if (this.textureTask != null) {
            this.textureTask.getState().release();
         }

         this.textureTask = RenderTask.builder().shader(ShaderType.TEXTURE_COL).vertexBuffer().pipelineOption().build();
         float floatValue = minecraft.currentScreen instanceof GuiChat ? 13.0F / this.hud.getScale().getValue() : 0.0F;
         if (this.hud.getInfoBuildEnabled().getValue() && !(minecraft.currentScreen instanceof GuiChat)) {
            floatValue += this.E(9) + 2.0F;
         }

         for (Potion potion : this.sortedPotions) {
            PotionEffect potionEffect = this.activeEffects.get(potion);
            String text = this.getEffectText(potion, potionEffect);
            float floatValue2 = scaledResolution.getScaledWidth() - this.getTextWidth(text, 9) - 2.0F;
            float floatValue3 = this.E(9);
            float floatValue4 = scaledResolution.getScaledHeight() - floatValue3 - 2.0F - floatValue;
            int value = potion.getStatusIconIndex();
            minecraft.fontRendererObj.drawStringWithShadow(text, floatValue2, floatValue4, potion.getLiquidColor() | 0xFF000000);
            float floatValue5 = value % 8 * 18;
            float floatValue6 = 198 + value / 8 * 18;
            float floatValue7 = 11.0F;
            if (this.hud.getPotShowIcons().getValue()) {
               this.textureTask
                  .addDrawCommand(
                     TintedTextureRect.create(
                        floatValue2 - floatValue7 - 2.0F,
                        floatValue4 - 1.0F,
                        floatValue2 - 2.0F,
                        floatValue4 - 1.0F + floatValue7,
                        floatValue5 * 0.00390625F,
                        floatValue6 * 0.00390625F,
                        (floatValue5 + 18.0F) * 0.00390625F,
                        (floatValue6 + 18.0F) * 0.00390625F,
                        -1
                     )
                  );
            }

            floatValue += floatValue3 + 2.0F;
         }

         scaledResolution.si();
      }

      if (this.hud.getPotEnabled().getValue() && this.hud.getPotShowIcons().getValue()) {
         minecraft.getTextureManager().f(this.iconTexture);
         RenderTransform.setScale(this.hud.getScale().getValue(), this.hud.getScale().getValue(), 1.0F);
         this.textureTask.render();
         RenderTransform.resetScale();
         GlStateManager.bindTexture(0);
      }
   }

   @Subscribe
   public void onTick(TickEvent tickEvent) {
      if (minecraft.thePlayer != null) {
         if (tickEvent.getPhase() == TickEvent.a.POST && this.hud != null) {
            Font font = this.hud.getCustomFontType().getValue().supplier().get();
            this.activeEffects.clear();
            this.sortedPotions.clear();

            for (Potion potion : Potion.potionTypes) {
               if (potion != null && minecraft.thePlayer.isPotionActive(potion)) {
                  this.activeEffects.put(potion, minecraft.thePlayer.getActivePotionEffect(potion));
               }
            }

            this.sortedPotions.addAll(this.activeEffects.keySet());
            this.sortedPotions.sort(Comparator.comparingDouble(potion2 -> {
               PotionEffect potionEffect = this.activeEffects.get(potion2);
               String text = this.getEffectText(potion2, potionEffect);
               return -font.getStringWidth(text, 9.0F);
            }));
         }
      }
   }

   private String getEffectText(Potion potion, PotionEffect potionEffect) {
      return StatCollector.translateToLocal(potion.getName()) + " §7" + (potionEffect.getAmplifier() + 1) + " (" + Potion.getDurationString(potionEffect) + ")";
   }

   private float getTextWidth(String text, int value) {
      if (this.hud.getPotCustomFont().getValue()) {
         Font font = this.hud.getCustomFontType().getValue().supplier().get();
         return font.getStringWidth(text, value);
      } else {
         return minecraft.fontRendererObj.getStringWidth(text);
      }
   }

   private float E(int value) {
      if (this.hud.getPotCustomFont().getValue()) {
         Font font = this.hud.getCustomFontType().getValue().supplier().get();
         return font.M(value);
      } else {
         return minecraft.fontRendererObj.FONT_HEIGHT;
      }
   }

   private void ensureHud() {
      if (this.hud == null) {
         this.hud = MoonClient.getInstance().getModuleManager().getByClass(HUD.class);
      }
   }
}
