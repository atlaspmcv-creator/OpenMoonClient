import net.minecraft.client.Minecraft;

public class ModuleReference<T extends Module> {
   protected static final Minecraft minecraft = Minecraft.getMinecraft();
   private T instance;
   private final Class<? extends Module> moduleClass;

   public ModuleReference(Class<? extends Module> clazz) {
      this.moduleClass = clazz;
   }

   public T module() {
      this.resolve();
      return this.instance;
   }

   private void resolve() {
      if (this.instance == null) {
         this.instance = MoonClient.getInstance().getModuleManager().getByClass(this.moduleClass);
      }
   }

   public void onEnable() {
   }

   public void onDisable() {
   }
}
