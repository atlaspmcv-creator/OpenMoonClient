public class RichPresence extends Module {
   public RichPresence(String text, String text2, String text3, ModuleCategory moduleCategory) {
      super(text, text2, text3, moduleCategory);
   }

   @Override
   public void onEnable() {
      MoonClient.getInstance().getDiscordRpc().connect();
   }

   @Override
   public void onDisable() {
      MoonClient.getInstance().getDiscordRpc().disconnect();
   }
}
