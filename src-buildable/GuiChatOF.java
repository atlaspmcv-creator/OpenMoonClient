import net.minecraft.client.gui.GuiChat;
import net.minecraft.client.gui.GuiVideoSettings;

public class GuiChatOF extends GuiChat {
   private static final String CMD_RELOAD_SHADERS = "/reloadShaders";
   private static final String CMD_RELOAD_CHUNKS = "/reloadChunks";

   public GuiChatOF(GuiChat guiChat) {
      super(GuiVideoSettings.a(guiChat));
   }

   public void sendChatMessage(String text) {
      if (this.checkCustomCommand(text)) {
         this.mc.ingameGUI.getChatGUI().addToSentMessages(text);
      } else {
         super.sendChatMessage(text);
      }
   }

   private boolean checkCustomCommand(String text) {
      if (text == null) {
         return false;
      }

      text = text.trim();
      if (text.equals("/reloadShaders")) {
         if (OptiFineConfig.axp()) {
            Shaders.uninit();
            Shaders.loadShaderPack();
         }

         return true;
      } else if (text.equals("/reloadChunks")) {
         this.mc.renderGlobal.loadRenderers();
         return true;
      } else {
         return false;
      }
   }
}
