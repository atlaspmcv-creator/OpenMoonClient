import java.util.Comparator;
import org.lwjgl.opengl.i;

public class DisplayModeComparator implements Comparator {
   @Override
   public int compare(Object object, Object object2) {
      i i = (i)object;
      i i2 = (i)object2;
      return i.Ef() != i2.Ef()
         ? i.Ef() - i2.Ef()
         : (
            i.Ee() != i2.Ee()
               ? i.Ee() - i2.Ee()
               : (i.aSZ() != i2.aSZ() ? i.aSZ() - i2.aSZ() : (i.aTa() != i2.aTa() ? i.aTa() - i2.aTa() : 0))
         );
   }
}
