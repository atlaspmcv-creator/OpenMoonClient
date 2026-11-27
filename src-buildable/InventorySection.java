import lombok.Generated;

public class InventorySection extends SettingsSection {
   private final InventoryLayoutSetting layout = InventoryLayoutSetting.builder()
      .id("layout")
      .displayName("Layout")
      .slot(0, InventoryItemType.SWORD)
      .slot(1, InventoryItemType.PICKAXE)
      .slot(2, InventoryItemType.AXE)
      .slot(3, InventoryItemType.SHOVEL)
      .slot(7, InventoryItemType.BOW)
      .slot(8, InventoryItemType.BLOCKS)
      .build();

   public InventorySection() {
      super("inventory", "Inventory", "Where items get sorted to and picked from", "\ue1a1");
   }

   @Generated
   public InventoryLayoutSetting getLayout() {
      return this.layout;
   }
}
