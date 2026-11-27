import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import lombok.Generated;

public class NotificationManager {
   private final List<Notification> Be = new CopyOnWriteArrayList<>();

   public void a(Notification notification) {
      notification.rF();
      this.Be.add(notification);
   }

   public void b(Notification notification) {
      this.Be.remove(notification);
   }

   @Generated
   public List<Notification> rW() {
      return this.Be;
   }
}
