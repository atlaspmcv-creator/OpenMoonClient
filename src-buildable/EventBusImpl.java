import com.moon.events.EventBus;
import com.moon.events.priority.PrioritySet;
import com.moon.events.subscription.Subscription;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;

public class EventBusImpl<T> extends EventBus<T> {
   private static final Subscription<?>[] EMPTY_SUBSCRIPTIONS = new Subscription[0];
   private final ConcurrentHashMap<Class<?>, Subscription<T>[]> subscriptionCache = new ConcurrentHashMap<>();

   public synchronized void subscribe(Object object) {
      super.subscribe(object);
      this.subscriptionCache.clear();
   }

   public synchronized void unsubscribe(Object object) {
      super.unsubscribe(object);
      this.subscriptionCache.clear();
   }

   public void publish(T object) {
      Class clazz = object.getClass();
      Subscription[] subscriptionArray = this.subscriptionCache.get(clazz);
      if (subscriptionArray == null) {
         subscriptionArray = this.getSubscriptions(clazz);
      }

      for (Subscription subscription : subscriptionArray) {
         subscription.receive(object);
      }
   }

   private synchronized Subscription<T>[] getSubscriptions(Class<?> clazz) {
      Subscription[] subscriptionArray = this.subscriptionCache.get(clazz);
      if (subscriptionArray != null) {
         return subscriptionArray;
      }

      PrioritySet prioritySet = (PrioritySet)this.subscriptions.get(clazz);
      Subscription[] subscriptionArray2;
      if (prioritySet != null && !prioritySet.isEmpty()) {
         ArrayList list = new ArrayList(prioritySet.size());

         for (Subscription subscription : (Iterable<Subscription>)prioritySet) {
            list.add(subscription);
         }

         subscriptionArray2 = (Subscription[])list.toArray(EMPTY_SUBSCRIPTIONS);
      } else {
         subscriptionArray2 = EMPTY_SUBSCRIPTIONS;
      }

      this.subscriptionCache.put(clazz, subscriptionArray2);
      return subscriptionArray2;
   }
}
