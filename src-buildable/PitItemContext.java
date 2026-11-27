import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;

public record PitItemContext(ThePitItemType pitItemType, Slot slot, ItemStack itemStack) {
}
