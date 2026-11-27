import net.minecraft.client.Minecraft;

public class ModuleReference<T extends Module> {
   protected static final Minecraft ek = Minecraft.getMinecraft();
   private T cV;
   private final Class<? extends Module> el;

   public ModuleReference(Class<? extends Module> clazz) {
      this.el = clazz;
   }

   public T module() {
      this.eb();
      return this.cV;
   }

   private void eb() {
      if (this.cV == null) {
         this.cV = MoonClient.getInstance().getModuleManager().getByClass(this.el);
      }
   }

   public void onEnable() {
   }

   public void onDisable() {
   }
}
