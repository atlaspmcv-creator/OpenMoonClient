import net.minecraft.util.EnumFacing;
import org.lwjgl.util.vector.d;

public interface ITransformation {
   d getMatrix();

   EnumFacing rotate(EnumFacing facing);

   int rotate(EnumFacing facing, int value);
}
