import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;

public final class CustomItemsCache {
   public static final int cacheSize = 4;
   private static final long cacheTtl = 500000000L;
   private final CustomItemProperties[] properties = new CustomItemProperties[4];
   private int computedMask;
   private Object lastSource;
   private Item item;
   private int itemDamage;
   private int stackSize;
   private NBTTagCompound tag;
   private long expiryTime;

   public boolean matches(Object object, ItemStack stack, long longValue) {
      return this.lastSource == object
         && this.item == stack.getItem()
         && this.itemDamage == stack.alz()
         && this.stackSize == stack.stackSize
         && this.tag == stack.getTagCompound()
         && longValue - this.expiryTime < 0L;
   }

   public void update(Object object, ItemStack stack, long longValue) {
      this.lastSource = object;
      this.item = stack.getItem();
      this.itemDamage = stack.alz();
      this.stackSize = stack.stackSize;
      this.tag = stack.getTagCompound();
      this.expiryTime = longValue + 500000000L;
      this.computedMask = 0;

      for (int value = 0; value < 4; value++) {
         this.properties[value] = null;
      }
   }

   public boolean hasProperties(int value) {
      return (this.computedMask & 1 << value) != 0;
   }

   public CustomItemProperties getProperties(int value) {
      return this.properties[value];
   }

   public void setProperties(int value, CustomItemProperties customItemProperties) {
      this.properties[value] = customItemProperties;
      this.computedMask |= 1 << value;
   }
}
