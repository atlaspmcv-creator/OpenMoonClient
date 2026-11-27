import com.mojang.authlib.exceptions.InvalidCredentialsException;
import java.math.BigInteger;
import java.net.URI;
import java.util.Random;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.resources.I18n;

public class GuiScreenCapeOF extends GuiScreenOF {
   private final GuiScreen parentScreen;
   private String title;
   private String message;
   private long messageHideTimeMs;
   private String linkUrl;
   private GuiButtonOF buttonCopyLink;
   private final FontRenderer fontRenderer = OptiFineConfig.getMinecraft().fontRendererObj;

   public GuiScreenCapeOF(GuiScreen guiScreen) {
      this.parentScreen = guiScreen;
   }

   public void initGui() {
      int value = 0;
      this.title = I18n.format("of.options.capeOF.title");
      value += 2;
      this.buttonList.add(new GuiButtonOF(210, this.width / 2 - 155, this.height / 6 + 24 * (value >> 1), 150, 20, I18n.format("of.options.capeOF.openEditor")));
      this.buttonList.add(new GuiButtonOF(220, this.width / 2 - 155 + 160, this.height / 6 + 24 * (value >> 1), 150, 20, I18n.format("of.options.capeOF.reloadCape")));
      value += 6;
      this.buttonCopyLink = new GuiButtonOF(230, this.width / 2 - 100, this.height / 6 + 24 * (value >> 1), 200, 20, I18n.format("of.options.capeOF.copyEditorLink"));
      this.buttonCopyLink.visible = this.linkUrl != null;
      this.buttonList.add(this.buttonCopyLink);
      value += 4;
      this.buttonList.add(new GuiButtonOF(200, this.width / 2 - 100, this.height / 6 + 24 * (value >> 1), I18n.format("gui.done")));
   }

   protected void actionPerformed(GuiButton guiButton) {
      if (guiButton.enabled) {
         if (guiButton.id == 200) {
            this.mc.displayGuiScreen(this.parentScreen);
         }

         if (guiButton.id == 210) {
            try {
               String text = this.mc.getSession().getProfile().getName();
               String text2 = this.mc.getSession().getProfile().getId().toString().replace("-", "");
               String text3 = this.mc.getSession().getToken();
               Random random = new Random();
               Random random2 = new Random(System.identityHashCode(new Object()));
               BigInteger bigInteger = new BigInteger(128, random);
               BigInteger bigInteger2 = new BigInteger(128, random2);
               BigInteger bigInteger3 = bigInteger.xor(bigInteger2);
               String text4 = bigInteger3.toString(16);
               this.mc.getSessionService().joinServer(this.mc.getSession().getProfile(), text3, text4);
               String text5 = "https://optifine.net/capeChange?u=" + text2 + "&n=" + text + "&s=" + text4;
               boolean flag = OptiFineConfig.openWebLink(new URI(text5));
               if (flag) {
                  this.showMessage(Lang.get("of.message.capeOF.openEditor"), 10000L);
               } else {
                  this.showMessage(Lang.get("of.message.capeOF.openEditorError"), 10000L);
                  this.setLinkUrl(text5);
               }
            } catch (InvalidCredentialsException invalidCredentialsException) {
               OptiFineConfig.showGuiMessage(I18n.format("of.message.capeOF.error1"), I18n.format("of.message.capeOF.error2", invalidCredentialsException.getMessage()));
               OptiFineConfig.warn("Mojang authentication failed");
               OptiFineConfig.warn(invalidCredentialsException.getClass().getName() + ": " + invalidCredentialsException.getMessage());
            } catch (Exception exception) {
               OptiFineConfig.warn("Error opening OptiFine cape link");
               OptiFineConfig.warn(exception.getClass().getName() + ": " + exception.getMessage());
            }
         }

         if (guiButton.id == 220) {
            this.showMessage(Lang.get("of.message.capeOF.reloadCape"), 15000L);
            if (this.mc.thePlayer != null) {
               long longValue = 15000L;
               long longValue2 = System.currentTimeMillis() + longValue;
               this.mc.thePlayer.A(longValue2);
            }
         }

         if (guiButton.id == 230 && this.linkUrl != null) {
            cR(this.linkUrl);
         }
      }
   }

   private void showMessage(String text, long longValue) {
      this.message = text;
      this.messageHideTimeMs = System.currentTimeMillis() + longValue;
      this.setLinkUrl(null);
   }

   public void drawScreen(int value, int value2, float floatValue) {
      this.drawDefaultBackground();
      this.drawCenteredString(this.fontRenderer, this.title, this.width / 2, 20, 16777215);
      if (this.message != null) {
         this.drawCenteredString(this.fontRenderer, this.message, this.width / 2, this.height / 6 + 60, 16777215);
         if (System.currentTimeMillis() > this.messageHideTimeMs) {
            this.message = null;
            this.setLinkUrl(null);
         }
      }

      super.drawScreen(value, value2, floatValue);
   }

   public void setLinkUrl(String text) {
      this.linkUrl = text;
      this.buttonCopyLink.visible = text != null;
   }
}
