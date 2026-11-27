import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import lombok.Generated;

public class NotificationManager {
   private final List<Notification> notifications = new CopyOnWriteArrayList<>();

   public void add(Notification notification) {
      notification.show();
      this.notifications.add(notification);
   }

   public void remove(Notification notification) {
      this.notifications.remove(notification);
   }

   @Generated
   public List<Notification> getNotifications() {
      return this.notifications;
   }
}
