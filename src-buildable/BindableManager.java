import java.util.ArrayList;
import java.util.List;

public class BindableManager {
   private final List<Bindable> bT = new ArrayList<>();

   public BindableManager() {
      MoonClient.getInstance().getEventBus().subscribe(new MoonBindableManager(this.bT));
   }

   public void a(Bindable bindable) {
      this.bT.add(bindable);
   }

   public void b(Bindable bindable) {
      this.bT.remove(bindable);
   }
}
