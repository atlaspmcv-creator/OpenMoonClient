package net.minecraft.client.gui;

import java.io.IOException;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.settings.GameSettings;

public class GuiVideoSettings extends ctj {
   private final GuiScreen parentGuiScreen;
   protected String screenTitle = "Video Settings";
   private final GameSettings guiGameSettings;
   private static final GameSettings.Options[] videoOptions = new GameSettings.Options[]{
      GameSettings.Options.GRAPHICS,
      GameSettings.Options.RENDER_DISTANCE,
      GameSettings.Options.AMBIENT_OCCLUSION,
      GameSettings.Options.FRAMERATE_LIMIT,
      GameSettings.Options.AO_LEVEL,
      GameSettings.Options.VIEW_BOBBING,
      GameSettings.Options.GUI_SCALE,
      GameSettings.Options.USE_VBO,
      GameSettings.Options.GAMMA,
      GameSettings.Options.BLOCK_ALTERNATIVES,
      GameSettings.Options.DYNAMIC_LIGHTS,
      GameSettings.Options.DYNAMIC_FOV
   };
   private final ctl tooltipManager = new ctl(this, new cto());

   public GuiVideoSettings(GuiScreen var1, GameSettings var2) {
      this.parentGuiScreen = var1;
      this.guiGameSettings = var2;
   }

   public void be() {
      this.screenTitle = I18n.format("options.videoTitle");
      this.buttonList.clear();

      for (int var1 = 0; var1 < videoOptions.length; var1++) {
         GameSettings.Options var2 = videoOptions[var1];
         if (var2 != null) {
            int var3 = this.width / 2 - 155 + var1 % 2 * 160;
            int var4 = this.height / 6 + 21 * (var1 / 2) - 12;
            if (var2.getEnumFloat()) {
               this.buttonList.add(new cte(var2.returnEnumOrdinal(), var3, var4, var2));
            } else {
               this.buttonList.add(new ctd(var2.returnEnumOrdinal(), var3, var4, var2, this.guiGameSettings.getKeyBinding(var2)));
            }
         }
      }

      int var5 = this.height / 6 + 21 * (videoOptions.length / 2) - 12;
      int var9 = 0;
      var9 = this.width / 2 - 155;
      this.buttonList.add(new GuiOptionButton(231, var9, var5, cod.get("of.options.shaders")));
      var9 = this.width / 2 - 155 + 160;
      this.buttonList.add(new GuiOptionButton(202, var9, var5, cod.get("of.options.quality")));
      var5 += 21;
      var9 = this.width / 2 - 155;
      this.buttonList.add(new GuiOptionButton(201, var9, var5, cod.get("of.options.details")));
      var9 = this.width / 2 - 155 + 160;
      this.buttonList.add(new GuiOptionButton(212, var9, var5, cod.get("of.options.performance")));
      var5 += 21;
      var9 = this.width / 2 - 155;
      this.buttonList.add(new GuiOptionButton(211, var9, var5, cod.get("of.options.animations")));
      var9 = this.width / 2 - 155 + 160;
      this.buttonList.add(new GuiOptionButton(222, var9, var5, cod.get("of.options.other")));
      var5 += 21;
      this.buttonList.add(new GuiButton(200, this.width / 2 - 100, this.height / 6 + 168 + 11, I18n.format("gui.done")));
   }

   @Override
   protected void actionPerformed(GuiButton var1) throws IOException {
      this.a(var1, 1);
   }

   @Override
   protected void b(GuiButton var1) {
      if (var1.id == GameSettings.Options.GUI_SCALE.ordinal()) {
         this.a(var1, -1);
      }
   }

   private void a(GuiButton var1, int var2) {
      if (var1.enabled) {
         int var3 = this.guiGameSettings.guiScale;
         if (var1.id < 200 && var1 instanceof GuiOptionButton) {
            this.guiGameSettings.setOptionValue(((GuiOptionButton)var1).returnEnumOptions(), var2);
            var1.displayString = this.guiGameSettings.getKeyBinding(GameSettings.Options.getEnumOptions(var1.id));
         }

         if (var1.id == 200) {
            this.mc.gameSettings.YH();
            this.mc.displayGuiScreen(this.parentGuiScreen);
         }

         if (this.guiGameSettings.guiScale != var3) {
            ScaledResolution var4 = new ScaledResolution(this.mc);
            int var5 = var4.getScaledWidth();
            int var6 = var4.getScaledHeight();
            MoonClient.getInstance().getEventBus().publish(new fh());
            this.setWorldAndResolution(this.mc, var5, var6);
         }

         if (var1.id == 201) {
            this.mc.gameSettings.YH();
            ctb var7 = new ctb(this, this.guiGameSettings);
            this.mc.displayGuiScreen(var7);
         }

         if (var1.id == 202) {
            this.mc.gameSettings.YH();
            cth var8 = new cth(this, this.guiGameSettings);
            this.mc.displayGuiScreen(var8);
         }

         if (var1.id == 211) {
            this.mc.gameSettings.YH();
            csy var9 = new csy(this, this.guiGameSettings);
            this.mc.displayGuiScreen(var9);
         }

         if (var1.id == 212) {
            this.mc.gameSettings.YH();
            ctg var10 = new ctg(this, this.guiGameSettings);
            this.mc.displayGuiScreen(var10);
         }

         if (var1.id == 222) {
            this.mc.gameSettings.YH();
            ctf var11 = new ctf(this, this.guiGameSettings);
            this.mc.displayGuiScreen(var11);
         }

         if (var1.id == 231) {
            if (cak.awS() || cak.awT()) {
               cak.B(cod.get("of.message.shaders.aa1"), cod.get("of.message.shaders.aa2"));
               return;
            }

            if (cak.awQ()) {
               cak.B(cod.get("of.message.shaders.af1"), cod.get("of.message.shaders.af2"));
               return;
            }

            if (cak.axq().anaglyph) {
               cak.B(cod.get("of.message.shaders.an1"), cod.get("of.message.shaders.an2"));
               return;
            }

            this.mc.gameSettings.YH();
            cxt var12 = new cxt(this, this.guiGameSettings);
            this.mc.displayGuiScreen(var12);
         }
      }
   }

   @Override
   public void drawScreen(int var1, int var2, float var3) {
      this.drawDefaultBackground();
      this.drawCenteredString(this.fontRendererObj, this.screenTitle, this.width / 2, 15, 16777215);
      String var4 = cak.IK();
      String var5 = "HD_U";
      if (var5.equals("HD")) {
         var4 = "OptiFine HD M5";
      }

      if (var5.equals("HD_U")) {
         var4 = "OptiFine HD M5 Ultra";
      }

      if (var5.equals("L")) {
         var4 = "OptiFine M5 Light";
      }

      this.drawString(this.fontRendererObj, var4, 2, this.height - 10, 8421504);
      String var6 = "Moon Client";
      int var7 = this.fontRendererObj.getStringWidth(var6);
      this.drawString(this.fontRendererObj, var6, this.width - var7 - 2, this.height - 10, 8421504);
      super.a(var1, var2, var3);
      this.tooltipManager.b(var1, var2, this.buttonList);
   }

   public static int c(GuiButton var0) {
      return var0.width;
   }

   public static int d(GuiButton var0) {
      return var0.height;
   }

   public static void a(GuiScreen var0, int var1, int var2, int var3, int var4, int var5, int var6) {
      var0.drawGradientRect(var1, var2, var3, var4, var5, var6);
   }

   public static String a(GuiChat var0) {
      return var0.inputField.getText();
   }
}
