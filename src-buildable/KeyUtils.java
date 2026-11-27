import java.util.Arrays;
import java.util.HashSet;
import net.minecraft.client.settings.KeyBinding;

public class KeyUtils {
   public static void fixKeyConflicts(KeyBinding[] keyBindingArray, KeyBinding[] keyBindingArray2) {
      HashSet set = new HashSet();

      for (KeyBinding keyBinding : keyBindingArray2) {
         set.add(keyBinding.getKeyCode());
      }

      HashSet set2 = new HashSet<>(Arrays.asList(keyBindingArray));
      Arrays.asList(keyBindingArray2).forEach(set2::remove);

      for (KeyBinding keyBinding2 : (Iterable<KeyBinding>)set2) {
         Integer integerValue = keyBinding2.getKeyCode();
         if (set.contains(integerValue)) {
            keyBinding2.setKeyCode(0);
         }
      }
   }
}
