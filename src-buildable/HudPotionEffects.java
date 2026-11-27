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
   private final ResourceLocation zL = new ResourceLocation("textures/gui/container/inventory.png");
   private static final float zM = 0.00390625F;
   private static final int zN = 9;
   private final Map<Potion, PotionEffect> zO = new HashMap<>();
   private final List<Potion> zP = new ArrayList<>();
   private HUD pr;
   private RenderTask tv;

   @Override
   public void e(RenderTask task) {
   }

   @Override
   public void f(RenderTask task) {
   }

   @Override
   public void g(RenderTask task) {
   }

   @Override
   public void h(RenderTask task) {
      this.eo();
      if (this.pr.oc().getValue() && this.pr.oa().getValue()) {
         Font font = this.pr.nb().getValue().supplier().get();
         ScaledResolution scaledResolution = ScaledResolutionManager.getScaledResolution();
         scaledResolution.dd(1.0F / this.pr.kg().getValue());
         if (this.tv != null) {
            this.tv.tg().rV();
         }

         this.tv = RenderTask.tf().b(ShaderType.TEXTURE_COL).tj().tl().tm();
         float floatValue = yM.currentScreen instanceof GuiChat ? 12.0F / this.pr.kg().getValue() : 0.0F;
         if (this.pr.nU().getValue() && !(yM.currentScreen instanceof GuiChat)) {
            floatValue += this.E(9);
         }

         for (Potion potion : this.zP) {
            PotionEffect potionEffect = this.zO.get(potion);
            String text = this.a(potion, potionEffect);
            float floatValue2 = scaledResolution.getScaledWidth() - font.a(text, 9.0F) - 2.0F;
            float floatValue3 = font.M(9.0F);
            float floatValue4 = scaledResolution.getScaledHeight() - floatValue3 - 2.0F - floatValue;
            int value = potion.getStatusIconIndex();
            font.b(this.pr.on(), text, 9.0F, floatValue2, floatValue4, potion.getLiquidColor() | 0xFF000000);
            float floatValue5 = value % 8 * 18;
            float floatValue6 = 198 + value / 8 * 18;
            float floatValue7 = 11.0F;
            if (this.pr.ob().getValue()) {
               this.tv
                  .a(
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
   public void qJ() {
      this.eo();
      if (!this.pr.oc().getValue() && this.pr.oa().getValue()) {
         ScaledResolution scaledResolution = ScaledResolutionManager.getScaledResolution();
         scaledResolution.dd(1.0F / this.pr.kg().getValue());
         if (this.tv != null) {
            this.tv.tg().rV();
         }

         this.tv = RenderTask.tf().b(ShaderType.TEXTURE_COL).tj().tl().tm();
         float floatValue = yM.currentScreen instanceof GuiChat ? 13.0F / this.pr.kg().getValue() : 0.0F;
         if (this.pr.nU().getValue() && !(yM.currentScreen instanceof GuiChat)) {
            floatValue += this.E(9) + 2.0F;
         }

         for (Potion potion : this.zP) {
            PotionEffect potionEffect = this.zO.get(potion);
            String text = this.a(potion, potionEffect);
            float floatValue2 = scaledResolution.getScaledWidth() - this.b(text, 9) - 2.0F;
            float floatValue3 = this.E(9);
            float floatValue4 = scaledResolution.getScaledHeight() - floatValue3 - 2.0F - floatValue;
            int value = potion.getStatusIconIndex();
            yM.fontRendererObj.drawStringWithShadow(text, floatValue2, floatValue4, potion.getLiquidColor() | 0xFF000000);
            float floatValue5 = value % 8 * 18;
            float floatValue6 = 198 + value / 8 * 18;
            float floatValue7 = 11.0F;
            if (this.pr.ob().getValue()) {
               this.tv
                  .a(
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

      if (this.pr.oa().getValue() && this.pr.ob().getValue()) {
         yM.getTextureManager().f(this.zL);
         RenderTransform.e(this.pr.kg().getValue(), this.pr.kg().getValue(), 1.0F);
         this.tv.render();
         RenderTransform.sI();
         GlStateManager.bindTexture(0);
      }
   }

   @Subscribe
   public void b(TickEvent tickEvent) {
      if (yM.thePlayer != null) {
         if (tickEvent.getPhase() == TickEvent.a.POST && this.pr != null) {
            Font font = this.pr.nb().getValue().supplier().get();
            this.zO.clear();
            this.zP.clear();

            for (Potion potion : Potion.potionTypes) {
               if (potion != null && yM.thePlayer.isPotionActive(potion)) {
                  this.zO.put(potion, yM.thePlayer.getActivePotionEffect(potion));
               }
            }

            this.zP.addAll(this.zO.keySet());
            this.zP.sort(Comparator.comparingDouble(potion2 -> {
               PotionEffect potionEffect = this.zO.get(potion2);
               String text = this.a(potion2, potionEffect);
               return -font.a(text, 9.0F);
            }));
         }
      }
   }

   private String a(Potion potion, PotionEffect potionEffect) {
      return StatCollector.translateToLocal(potion.getName()) + " §7" + (potionEffect.getAmplifier() + 1) + " (" + Potion.getDurationString(potionEffect) + ")";
   }

   private float b(String text, int value) {
      if (this.pr.oc().getValue()) {
         Font font = this.pr.nb().getValue().supplier().get();
         return font.a(text, value);
      } else {
         return yM.fontRendererObj.getStringWidth(text);
      }
   }

   private float E(int value) {
      if (this.pr.oc().getValue()) {
         Font font = this.pr.nb().getValue().supplier().get();
         return font.M(value);
      } else {
         return yM.fontRendererObj.FONT_HEIGHT;
      }
   }

   private void eo() {
      if (this.pr == null) {
         this.pr = MoonClient.getInstance().getModuleManager().getByClass(HUD.class);
      }
   }
}
