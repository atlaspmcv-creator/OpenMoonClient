import java.io.File;
import java.io.IOException;
import java.net.URI;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.settings.GameSettings;
import org.lwjgl.f;

public class GuiShaders extends GuiScreenOF {
   protected GuiScreen parentGui;
   protected String screenTitle = "Shaders";
   private final TooltipManager tooltipManager = new TooltipManager(this, new TooltipProviderEnumShaderOptions());
   private int updateTimer = -1;
   private GuiSlotShaders shaderList;
   private boolean saved = false;
   private static final float[] bra = new float[]{0.5F, 0.6F, 0.6666667F, 0.75F, 0.8333333F, 0.9F, 1.0F, 1.1666666F, 1.3333334F, 1.5F, 1.6666666F, 1.8F, 2.0F};
   private static final String[] brb = new String[]{"0.5x", "0.6x", "0.66x", "0.75x", "0.83x", "0.9x", "1x", "1.16x", "1.33x", "1.5x", "1.66x", "1.8x", "2x"};
   private static final float brc = 1.0F;
   private static final float[] brd = new float[]{0.0625F, 0.125F, 0.25F};
   private static final String[] bre = new String[]{"0.5x", "1x", "2x"};
   private static final float brf = 0.125F;
   public static final int brg = 0;
   public static final int brh = 1;
   public static final int bri = 2;
   public static final int brj = 3;
   public static final int brk = 4;

   public GuiShaders(GuiScreen guiScreen, GameSettings gameSettings) {
      this.parentGui = guiScreen;
   }

   public void initGui() {
      this.screenTitle = I18n.format("of.options.shadersTitle");
      if (Shaders.shadersConfig == null) {
         Shaders.loadConfig();
      }

      byte byteValue = 120;
      byte byteValue2 = 20;
      int value = this.width - byteValue - 10;
      byte byteValue3 = 30;
      byte byteValue4 = 20;
      int value2 = this.width - byteValue - 20;
      this.shaderList = new GuiSlotShaders(this, value2, this.height, byteValue3, this.height - 50, 16);
      this.shaderList.registerScrollButtons(7, 8);
      this.buttonList.add(new GuiButtonEnumShaderOption(EnumShaderOption.ANTIALIASING, value, byteValue3, byteValue, byteValue2));
      this.buttonList.add(new GuiButtonEnumShaderOption(EnumShaderOption.NORMAL_MAP, value, byteValue4 + byteValue3, byteValue, byteValue2));
      this.buttonList.add(new GuiButtonEnumShaderOption(EnumShaderOption.SPECULAR_MAP, value, 2 * byteValue4 + byteValue3, byteValue, byteValue2));
      this.buttonList.add(new GuiButtonEnumShaderOption(EnumShaderOption.RENDER_RES_MUL, value, 3 * byteValue4 + byteValue3, byteValue, byteValue2));
      this.buttonList.add(new GuiButtonEnumShaderOption(EnumShaderOption.SHADOW_RES_MUL, value, 4 * byteValue4 + byteValue3, byteValue, byteValue2));
      this.buttonList.add(new GuiButtonEnumShaderOption(EnumShaderOption.HAND_DEPTH_MUL, value, 5 * byteValue4 + byteValue3, byteValue, byteValue2));
      this.buttonList.add(new GuiButtonEnumShaderOption(EnumShaderOption.OLD_HAND_LIGHT, value, 6 * byteValue4 + byteValue3, byteValue, byteValue2));
      this.buttonList.add(new GuiButtonEnumShaderOption(EnumShaderOption.OLD_LIGHTING, value, 7 * byteValue4 + byteValue3, byteValue, byteValue2));
      int value3 = Math.min(150, value2 / 2 - 10);
      int value4 = value2 / 4 - value3 / 2;
      int value5 = this.height - 25;
      this.buttonList.add(new GuiButton(201, value4, value5, value3 - 22 + 1, byteValue2, Lang.get("of.options.shaders.shadersFolder")));
      this.buttonList.add(new GuiButtonDownloadShaders(210, value4 + value3 - 22 - 1, value5));
      this.buttonList.add(new GuiButton(202, value2 / 4 * 3 - value3 / 2, this.height - 25, value3, byteValue2, I18n.format("gui.done")));
      this.buttonList.add(new GuiButton(203, value, this.height - 25, byteValue, byteValue2, Lang.get("of.options.shaders.shaderOptions")));
      this.updateButtons();
   }

   public void updateButtons() {
      boolean flag = OptiFineConfig.axp();

      for (GuiButton guiButton : this.buttonList) {
         if (guiButton.id != 201 && guiButton.id != 202 && guiButton.id != 210 && guiButton.id != EnumShaderOption.ANTIALIASING.ordinal()) {
            guiButton.enabled = flag;
         }
      }
   }

   public void handleMouseInput() throws IOException {
      super.handleMouseInput();
      this.shaderList.handleMouseInput();
   }

   protected void handleButtonAction(GuiButton guiButton) {
      this.actionPerformed(guiButton, false);
   }

   @Override
   protected void actionPerformedRightClick(GuiButton guiButton) {
      this.actionPerformed(guiButton, true);
   }

   private void actionPerformed(GuiButton guiButton, boolean flag) {
      if (guiButton.enabled) {
         if (guiButton instanceof GuiButtonEnumShaderOption guiButtonEnumShaderOption) {
            switch (guiButtonEnumShaderOption.getEnumShaderOption()) {
               case ANTIALIASING:
                  Shaders.nextAntialiasingLevel(!flag);
                  if (this.hasShiftDown()) {
                     Shaders.bmq = 0;
                  }

                  Shaders.uninit();
                  break;
               case NORMAL_MAP:
                  Shaders.bmm = !Shaders.bmm;
                  if (this.hasShiftDown()) {
                     Shaders.bmm = true;
                  }

                  Shaders.uninit();
                  this.mc.scheduleResourcesRefresh();
                  break;
               case SPECULAR_MAP:
                  Shaders.bmn = !Shaders.bmn;
                  if (this.hasShiftDown()) {
                     Shaders.bmn = true;
                  }

                  Shaders.uninit();
                  this.mc.scheduleResourcesRefresh();
                  break;
               case RENDER_RES_MUL:
                  Shaders.bmd = this.getNextValue(Shaders.bmd, bra, 1.0F, !flag, this.hasShiftDown());
                  Shaders.uninit();
                  Shaders.scheduleResize();
                  break;
               case SHADOW_RES_MUL:
                  Shaders.bme = this.getNextValue(Shaders.bme, bra, 1.0F, !flag, this.hasShiftDown());
                  Shaders.uninit();
                  Shaders.scheduleResizeShadow();
                  break;
               case HAND_DEPTH_MUL:
                  Shaders.bmc = this.getNextValue(Shaders.bmc, brd, 0.125F, !flag, this.hasShiftDown());
                  Shaders.uninit();
                  break;
               case OLD_HAND_LIGHT:
                  Shaders.bmp.nextValue(!flag);
                  if (this.hasShiftDown()) {
                     Shaders.bmp.resetValue();
                  }

                  Shaders.uninit();
                  break;
               case OLD_LIGHTING:
                  Shaders.bmo.nextValue(!flag);
                  if (this.hasShiftDown()) {
                     Shaders.bmo.resetValue();
                  }

                  Shaders.updateBlockLightLevel();
                  Shaders.uninit();
                  this.mc.scheduleResourcesRefresh();
                  break;
               case TWEAK_BLOCK_DAMAGE:
                  Shaders.bma = !Shaders.bma;
                  break;
               case CLOUD_SHADOW:
                  Shaders.bmb = !Shaders.bmb;
                  break;
               case TEX_MIN_FIL_B:
                  Shaders.bmf = (Shaders.bmf + 1) % 3;
                  Shaders.bmg = Shaders.bmh = Shaders.bmf;
                  guiButton.displayString = "Tex Min: " + Shaders.bmt[Shaders.bmf];
                  ShadersTex.updateTextureMinMagFilter();
                  break;
               case TEX_MAG_FIL_N:
                  Shaders.bmj = (Shaders.bmj + 1) % 2;
                  guiButton.displayString = "Tex_n Mag: " + Shaders.bmu[Shaders.bmj];
                  ShadersTex.updateTextureMinMagFilter();
                  break;
               case TEX_MAG_FIL_S:
                  Shaders.bmk = (Shaders.bmk + 1) % 2;
                  guiButton.displayString = "Tex_s Mag: " + Shaders.bmu[Shaders.bmk];
                  ShadersTex.updateTextureMinMagFilter();
                  break;
               case SHADOW_CLIP_FRUSTRUM:
                  Shaders.bml = !Shaders.bml;
                  guiButton.displayString = "ShadowClipFrustrum: " + toStringOnOff(Shaders.bml);
                  ShadersTex.updateTextureMinMagFilter();
            }

            guiButtonEnumShaderOption.updateButtonText();
         } else if (!flag) {
            switch (guiButton.id) {
               case 201:
                  switch (getOSType()) {
                     case 1:
                        String text = String.format("cmd.exe /C start \"Open file\" \"%s\"", Shaders.shaderPacksDir.getAbsolutePath());

                        try {
                           Runtime.getRuntime().exec(text);
                           return;
                        } catch (IOException iOException) {
                           iOException.printStackTrace();
                           break;
                        }
                     case 2:
                        try {
                           Runtime.getRuntime().exec(new String[]{"/usr/bin/open", Shaders.shaderPacksDir.getAbsolutePath()});
                           return;
                        } catch (IOException iOException2) {
                           iOException2.printStackTrace();
                        }
                  }

                  boolean flag2 = false;

                  try {
                     Class clazz = Class.forName("java.awt.Desktop");
                     Object object = clazz.getMethod("getDesktop").invoke(null);
                     clazz.getMethod("browse", URI.class).invoke(object, new File(this.mc.mcDataDir, "shaderpacks").toURI());
                  } catch (Throwable throwable) {
                     throwable.printStackTrace();
                     flag2 = true;
                  }

                  if (flag2) {
                     OptiFineConfig.dbg("Opening via system class!");
                     f.jS("file://" + Shaders.shaderPacksDir.getAbsolutePath());
                  }
                  break;
               case 202:
                  Shaders.storeConfig();
                  this.saved = true;
                  this.mc.displayGuiScreen(this.parentGui);
                  break;
               case 203:
                  GuiShaderOptions guiShaderOptions = new GuiShaderOptions(this, OptiFineConfig.axq());
                  OptiFineConfig.getMinecraft().displayGuiScreen(guiShaderOptions);
                  break;
               case 210:
                  try {
                     Class clazz2 = Class.forName("java.awt.Desktop");
                     Object object2 = clazz2.getMethod("getDesktop").invoke(null);
                     clazz2.getMethod("browse", URI.class).invoke(object2, new URI("http://optifine.net/shaderPacks"));
                  } catch (Throwable throwable2) {
                     throwable2.printStackTrace();
                  }
               case 204:
               case 205:
               case 206:
               case 207:
               case 208:
               case 209:
               default:
                  this.shaderList.actionPerformed(guiButton);
            }
         }
      }
   }

   public void onGuiClosed() {
      super.onGuiClosed();
      if (!this.saved) {
         Shaders.storeConfig();
      }
   }

   public void drawScreen(int value, int value2, float floatValue) {
      this.drawDefaultBackground();
      this.shaderList.drawScreen(value, value2, floatValue);
      if (this.updateTimer <= 0) {
         this.shaderList.updateList();
         this.updateTimer += 20;
      }

      this.drawCenteredString(this.fontRendererObj, this.screenTitle + " ", this.width / 2, 15, 16777215);
      String text = "OpenGL: " + Shaders.glVersionString + ", " + Shaders.bha + ", " + Shaders.bhb;
      int value3 = this.fontRendererObj.getStringWidth(text);
      if (value3 < this.width - 5) {
         this.drawCenteredString(this.fontRendererObj, text, this.width / 2, this.height - 40, 8421504);
      } else {
         this.drawString(this.fontRendererObj, text, 5, this.height - 40, 8421504);
      }

      super.drawScreen(value, value2, floatValue);
      this.tooltipManager.drawTooltips(value, value2, this.buttonList);
   }

   public void updateScreen() {
      super.updateScreen();
      this.updateTimer--;
   }

   public Minecraft getMc() {
      return this.mc;
   }

   public void drawCenteredString(String text, int value, int value2, int value3) {
      this.drawString(this.fontRendererObj, text, value, value2, value3);
   }

   public static String toStringOnOff(boolean flag) {
      String text = Lang.getOn();
      String text2 = Lang.getOff();
      return flag ? text : text2;
   }

   public static String toStringAa(int value) {
      return value == 2 ? "FXAA 2x" : (value == 4 ? "FXAA 4x" : Lang.getOff());
   }

   public static String toStringValue(float floatValue, float[] floatValueArray, String[] textArray) {
      int value = getValueIndex(floatValue, floatValueArray);
      return textArray[value];
   }

   private float getNextValue(float floatValue, float[] floatValueArray, float floatValue2, boolean flag, boolean flag2) {
      if (flag2) {
         return floatValue2;
      }

      int value = getValueIndex(floatValue, floatValueArray);
      if (flag) {
         if (++value >= floatValueArray.length) {
            value = 0;
         }
      } else if (--value < 0) {
         value = floatValueArray.length - 1;
      }

      return floatValueArray[value];
   }

   public static int getValueIndex(float floatValue, float[] floatValueArray) {
      for (int value = 0; value < floatValueArray.length; value++) {
         float floatValue2 = floatValueArray[value];
         if (floatValue2 >= floatValue) {
            return value;
         }
      }

      return floatValueArray.length - 1;
   }

   public static String toStringQuality(float floatValue) {
      return toStringValue(floatValue, bra, brb);
   }

   public static String toStringHandDepth(float floatValue) {
      return toStringValue(floatValue, brd, bre);
   }

   public static int getOSType() {
      String text = System.getProperty("os.name").toLowerCase();
      return text.contains("win")
         ? 1
         : (
            text.contains("mac")
               ? 2
               : (text.contains("solaris") ? 3 : (text.contains("sunos") ? 3 : (text.contains("linux") ? 4 : (text.contains("unix") ? 4 : 0))))
         );
   }

   public boolean hasShiftDown() {
      return GuiScreen.isShiftKeyDown();
   }
}
