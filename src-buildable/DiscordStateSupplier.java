import java.util.Collection;

public class DiscordStateSupplier implements DiscordRpcText {
   @Override
   public String content() {
      ModuleManager moduleManager = MoonClient.getInstance().getModuleManager();
      Collection<Module> collection = moduleManager.getRegistry().values();
      int value = (int)collection.stream().filter(Module::isEnabled).count();
      return value + "/" + collection.size() + " modules enabled";
   }
}
