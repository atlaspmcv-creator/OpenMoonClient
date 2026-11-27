import java.util.ArrayList;
import java.util.List;

public class BindableManager {
   private final List<Bindable> bindables = new ArrayList<>();

   public BindableManager() {
      MoonClient.getInstance().getEventBus().subscribe(new MoonBindableManager(this.bindables));
   }

   public void add(Bindable bindable) {
      this.bindables.add(bindable);
   }

   public void remove(Bindable bindable) {
      this.bindables.remove(bindable);
   }
}
