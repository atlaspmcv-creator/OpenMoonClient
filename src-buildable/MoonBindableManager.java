import com.moon.events.subscription.Subscribe;
import java.util.List;
import lombok.Generated;

public class MoonBindableManager {
   private final List<Bindable> bindables;

   @Subscribe
   public void onKey(KeyEvent keyEvent) {
      for (Bindable bindable : this.bindables) {
         boolean flag = bindable.getInputSource() == InputSource.KEYBOARD
            && bindable.getKey() == keyEvent.getKey()
            && (keyEvent.isPressed() || bindable.getPressType() == PressType.HOLD);
         if (flag) {
            bindable.onTrigger();
         }
      }
   }

   @Subscribe
   public void onMouse(MouseEvent mouseEvent) {
      for (Bindable bindable : this.bindables) {
         boolean flag = bindable.getInputSource() == InputSource.MOUSE
            && bindable.getKey() == mouseEvent.getButton()
            && (mouseEvent.isPressed() || bindable.getPressType() == PressType.HOLD);
         if (flag) {
            bindable.onTrigger();
         }
      }
   }

   @Generated
   public MoonBindableManager(List<Bindable> list) {
      this.bindables = list;
   }
}
