import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

public class HudWatermark implements HudComponent {
   private static final float shadowOffsetX = 7.25F;
   private static final float shadowOffsetY = 8.25F;
   private static final float smallTextSize = 5.5F;
   private static final float textSize = 5.85F;
   private final ResourceLocation logoTexture = new ResourceLocation("logo.png");
   private HUD hud = null;
   private EffectsManager effectsManager;
   private boolean textureInitialized = false;

   @Override
   public void renderRect(RenderTask task) {
   }

   @Override
   public void renderRoundedRect(RenderTask task) {
      if (this.effectsManager == null) {
         this.effectsManager = MoonClient.getInstance().getEffectsManager();
      }

      this.ensureHud();
      Font font = this.hud.getCustomFontType().getValue().supplier().get();
      Font font2 = MoonClient.getInstance().getMsdfFonts().getFont(FontType.MATERIAL_ICONS);
      if (this.hud.getWmEnabled().getValue() && this.hud.getWmMode().getValue() == HUD.WatermarkMode.INFORMATIVE) {
         String[] textArray = this.buildInfoLines();
         String[] textArray2 = this.buildIconLines();
         String text = String.join("    §7·  §r", textArray);
         String text2 = String.join("", textArray2);
         float floatValue = font.getStringWidth(text, 5.85F) + font2.getStringWidth(text2, 5.85F) + 11.0F;
         float floatValue2 = font.M(5.85F) + 11.0F;
         int value = this.getColor(0.0F, this.hud, this.hud.getWmColor().getValue(), this.hud.getWmColorOne().getValue(), this.hud.getWmColorTwo().getValue());
         task.addDrawCommand(RoundedRect.of(7.25F, 8.25F, floatValue, floatValue2, 6.5F, new Color(java.awt.Color.BLACK.getRGB()).withAlphaFloat(this.effectsManager.isBlurEnabled() ? 0.275F : 0.4F).getRGB()));
      }
   }

   @Override
   public void renderOverlay(RenderTask task) {
      this.ensureHud();
      Font font = this.hud.getCustomFontType().getValue().supplier().get();
      Font font2 = MoonClient.getInstance().getMsdfFonts().getFont(FontType.MATERIAL_ICONS);
      if (this.hud.getWmEnabled().getValue() && this.hud.getWmMode().getValue() == HUD.WatermarkMode.INFORMATIVE) {
         String[] textArray = this.buildInfoLines();
         String[] textArray2 = this.buildIconLines();
         String text = String.join("    §7·  §r", textArray);
         String text2 = String.join("", textArray2);
         float floatValue = font.getStringWidth(text, 5.85F) + font2.getStringWidth(text2, 5.85F) + 11.0F;
         float floatValue2 = font.M(5.85F) + 11.0F;
         int value = this.getColor(0.0F, this.hud, this.hud.getWmColor().getValue(), this.hud.getWmColorOne().getValue(), this.hud.getWmColorTwo().getValue());
         task.addDrawCommand(RoundedRect.of(7.0F, 8.0F, floatValue + 0.5F, floatValue2 + 0.5F, 6.5F, java.awt.Color.BLACK.getRGB()));
      }
   }

   @Override
   public void renderContent(RenderTask task) {
      this.ensureHud();
      MsdfFont msdfFont = (MsdfFont)this.hud.getCustomFontType().getValue().supplier().get();
      MsdfFont msdfFont2 = (MsdfFont)MoonClient.getInstance().getMsdfFonts().getFont(FontType.MATERIAL_ICONS);
      if (this.hud.on() != null && this.hud.getWmEnabled().getValue()) {
         switch ((HUD.WatermarkMode)this.hud.getWmMode().getValue()) {
            case TEXT:
               if (this.hud.getWmCustomFont().getValue()) {
                  msdfFont.drawTextShadowed(
                     this.hud.on(),
                     this.hud.getWmClientname().getValue().replace("&", "§"),
                     9.0F,
                     2.0F,
                     2.0F,
                     this.getColor(0.0F, this.hud, this.hud.getWmColor().getValue(), this.hud.getWmColorOne().getValue(), this.hud.getWmColorTwo().getValue())
                  );
               }
               break;
            case INFORMATIVE:
               String[] textArray = this.buildInfoLines();
               String[] textArray2 = this.buildIconLines();
               float floatValue = 0.0F;
               float floatValue2 = msdfFont.M(5.85F) + 11.0F;

               for (int value = 0; value < textArray.length; value++) {
                  String text = textArray[value];
                  boolean flag = value > 0;
                  boolean flag2 = value < textArray.length - 1;
                  int value2 = value - 1;
                  float floatValue3 = flag ? msdfFont2.getStringWidth(textArray2[value2], 5.85F) : 0.0F;
                  float floatValue4 = flag2 ? msdfFont.getStringWidth("  §7§l·§r  ", 5.85F) : 0.0F;
                  String text2 = flag2 ? "  §7§l·§r  " : "";
                  String text3 = flag ? "  " + text : text;
                  msdfFont.renderText(
                     this.hud.on(),
                     text3 + text2,
                     5.85F,
                     12.75F + floatValue + floatValue3,
                     8.25F + floatValue2 / 2.0F - msdfFont.M(5.85F) / 2.0F + 0.5F,
                     flag ? -1 : this.getColor(0.0F, this.hud, this.hud.getWmColor().getValue(), this.hud.getWmColorOne().getValue(), this.hud.getWmColorTwo().getValue()),
                     true,
                     false,
                     0.0F,
                     -0.02F
                  );
                  if (flag) {
                     msdfFont2.renderText(
                        this.hud.getIconTask(), textArray2[value2], 5.85F, 12.75F + floatValue, 8.25F + floatValue2 / 2.0F - msdfFont2.getStringHeight(textArray2[value2], 5.85F) / 4.0F, -3355444, true, false, 0.0F
                     );
                  }

                  floatValue += msdfFont.getStringWidth(text3, 5.85F) + floatValue4 + floatValue3;
               }
         }
      }
   }

   @Override
   public void renderFallbackText() {
      this.ensureHud();
      if (this.hud.getWmEnabled().getValue()) {
         switch ((HUD.WatermarkMode)this.hud.getWmMode().getValue()) {
            case TEXT:
               if (!this.hud.getWmCustomFont().getValue()) {
                  minecraft.fontRendererObj
                     .drawStringWithShadow(
                        this.hud.getWmClientname().getValue().replace("&", "§"),
                        2.0F,
                        2.0F,
                        this.getColor(0.0F, this.hud, this.hud.getWmColor().getValue(), this.hud.getWmColorOne().getValue(), this.hud.getWmColorTwo().getValue())
                     );
               }
               break;
            case LOGO:
               GlStateManager.enableTexture2D();
               Minecraft.getMinecraft().getTextureManager().f(this.logoTexture);
               if (!this.textureInitialized) {
                  GL11.glTexParameteri(3553, 10241, 9729);
                  GL11.glTexParameteri(3553, 10240, 9729);
                  this.textureInitialized = true;
               }

               RenderTask task = RenderTask.builder().shader(ShaderType.TEXTURE).build();
               task.addDrawCommand(TintedTextureRect.create(4.0F, 4.0F, 68.0F, 68.0F, 0.0F, 0.0F, 1.0F, 1.0F, this.hud.getWmColorOne().getValue()));
               int value = -1;
               int value2 = -1;
               if (this.hud.getWmColor().getValue() != HUD.ColorMode.STATIC) {
                  switch ((HUD.ColorMode)this.hud.getWmColor().getValue()) {
                     case GRADIENT:
                        value = this.hud.getWmColorOne().getValue();
                        value2 = this.hud.getWmColorTwo().getValue();
                        break;
                     case PULSING:
                        value = this.hud.getWmColorOne().getValue();
                        value2 = new java.awt.Color(this.hud.getWmColorOne().getValue()).darker().darker().getRGB();
                  }

                  task.addUniformBinder(GradientUniforms.create(value, value2, 1.0F, 0.0F, false));
               }

               if (this.hud.getWmColor().getValue() == HUD.ColorMode.SYNC) {
                  switch (HudColors.getTextColorMode()) {
                     case GRADIENT:
                        value = HudColors.getPrimaryColor();
                        value2 = HudColors.getSecondaryColor();
                        break;
                     case PULSING:
                        value = HudColors.getPrimaryColor();
                        value2 = new java.awt.Color(HudColors.getPrimaryColor()).darker().darker().getRGB();
                        break;
                     case MOON:
                     case ASTOLFO:
                        value = this.P(0.0F);
                        value2 = this.P(10.0F);
                  }

                  task.addUniformBinder(GradientUniforms.create(value, value2, 1.0F, 0.0F, false));
               }

               RenderTransform.setScale(this.hud.getScale().getValue(), this.hud.getScale().getValue(), 1.0F);
               task.render();
               RenderTransform.resetScale();
               GlStateManager.bindTexture(0);
         }
      }
   }

   public int P(float floatValue) {
      return this.getAnimatedColor(floatValue, 4500.0);
   }

   public int getAnimatedColor(float floatValue, double doubleValue) {
      int value = -1;
      long longValue = System.currentTimeMillis();
      switch (HudColors.getTextColorMode()) {
         case MOON:
            long longValue2 = (long)(1.5 * doubleValue);
            int[] valueArray = new int[]{-7196417, -50248, -14423809, -7196417, -50248, -14423809};
            value = ColorUtils.getGradientColor(valueArray, (float)((longValue + (int)floatValue * -100L) % longValue2) / ((float)longValue2 / 2.0F));
            break;
         case ASTOLFO:
            long longValue3 = (long)(1.5 * doubleValue);
            int[] valueArray2 = new int[]{-295297, -8093701, -8523526, -8523526, -8093701, -295297};
            value = ColorUtils.getGradientColor(valueArray2, (float)((longValue + (int)floatValue * -100L) % longValue3) / ((float)longValue3 / 2.0F));
            break;
         default:
            return HudColors.getPrimaryColor();
      }

      return value;
   }

   private String[] buildInfoLines() {
      String text = "Singleplayer";
      if (minecraft.getCurrentServerData() != null) {
         text = minecraft.getCurrentServerData().serverIP;
      }

      return new String[]{
         "moon", "9e5f43429c1b7b5f6d732c36ec31bf5c24b940f2".substring(0, 7), MoonClient.getInstance().getUsername(), text, Minecraft.IC() + " fps"
      };
   }

   private String[] buildIconLines() {
      return new String[]{"\ue86f", "\ue7fd", "\ue157", "\ue8e5"};
   }

   private void ensureHud() {
      if (this.hud == null) {
         this.hud = MoonClient.getInstance().getModuleManager().getByClass(HUD.class);
      }
   }
}
