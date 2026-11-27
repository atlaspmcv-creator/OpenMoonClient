import java.util.List;
import java.util.function.Predicate;
import lombok.Generated;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemAppleGold;
import net.minecraft.item.ItemAxe;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemBow;
import net.minecraft.item.ItemEnderPearl;
import net.minecraft.item.ItemFishingRod;
import net.minecraft.item.ItemFood;
import net.minecraft.item.ItemPickaxe;
import net.minecraft.item.ItemPotion;
import net.minecraft.item.ItemSoup;
import net.minecraft.item.ItemSpade;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemSword;

public enum InventoryItemType implements DisplayNameProvider {
   SWORD("Sword", true, List.of(InventoryItemType.IconLayer.withSprite("items/diamond_sword")), stack -> stack.getItem() instanceof ItemSword),
   BOW("Bow", true, List.of(InventoryItemType.IconLayer.withSprite("items/bow_standby")), stack -> stack.getItem() instanceof ItemBow),
   PICKAXE("Pickaxe", true, List.of(InventoryItemType.IconLayer.withSprite("items/diamond_pickaxe")), stack -> stack.getItem() instanceof ItemPickaxe),
   AXE("Axe", true, List.of(InventoryItemType.IconLayer.withSprite("items/diamond_axe")), stack -> stack.getItem() instanceof ItemAxe),
   SHOVEL("Shovel", true, List.of(InventoryItemType.IconLayer.withSprite("items/diamond_shovel")), stack -> stack.getItem() instanceof ItemSpade),
   FISHING_ROD("Fishing Rod", true, List.of(InventoryItemType.IconLayer.withSprite("items/fishing_rod_uncast")), stack -> stack.getItem() instanceof ItemFishingRod),
   BLOCKS(
      "Blocks",
      false,
      List.of(InventoryItemType.IconLayer.cube("blocks/planks_oak")),
      stack -> stack.getItem() instanceof ItemBlock itemBlock && MoonScaffoldBlockUtil.isValidBlock(itemBlock.getBlock())
   ),
   GOLDEN_APPLE("Golden Apple", true, List.of(InventoryItemType.IconLayer.withSprite("items/apple_golden")), stack -> stack.getItem() instanceof ItemAppleGold),
   ENDER_PEARL("Ender Pearl", true, List.of(InventoryItemType.IconLayer.withSprite("items/ender_pearl")), stack -> stack.getItem() instanceof ItemEnderPearl),
   WATER_BUCKET("Water Bucket", false, List.of(InventoryItemType.IconLayer.withSprite("items/bucket_water")), stack -> stack.getItem() == Items.water_bucket),
   LAVA_BUCKET("Lava Bucket", false, List.of(InventoryItemType.IconLayer.withSprite("items/bucket_lava")), stack -> stack.getItem() == Items.lava_bucket),
   POTION(
      "Potion",
      false,
      List.of(InventoryItemType.IconLayer.builder().sprite("items/potion_overlay").tint(-515037).build(), InventoryItemType.IconLayer.withSprite("items/potion_bottle_splash")),
      stack -> stack.getItem() instanceof ItemPotion && ItemPotion.isSplash(stack.getMetadata())
   ),
   SOUP("Soup", false, List.of(InventoryItemType.IconLayer.withSprite("items/mushroom_stew")), stack -> stack.getItem() instanceof ItemSoup),
   FOOD("Food", false, List.of(InventoryItemType.IconLayer.withSprite("items/beef_cooked")), stack -> {
      Item item = stack.getItem();
      return item instanceof ItemFood && !(item instanceof ItemAppleGold) && !(item instanceof ItemSoup);
   });

   public static final InventoryItemType[] VALUES = values();
   private final String displayName;
   private final boolean unique;
   private final List<InventoryItemType.IconLayer> icon;
   private final Predicate<ItemStack> matcher;

   InventoryItemType(String text, boolean flag, List<InventoryItemType.IconLayer> list, Predicate<ItemStack> predicate) {
      this.displayName = text;
      this.unique = flag;
      this.icon = list;
      this.matcher = predicate;
   }

   public boolean matches(ItemStack stack) {
      return stack != null && stack.getItem() != null && this.matcher.test(stack);
   }

   public static InventoryItemType fromItemStack(ItemStack stack) {
      for (InventoryItemType inventoryItemType : VALUES) {
         if (inventoryItemType.matches(stack)) {
            return inventoryItemType;
         }
      }

      return null;
   }

   @Override
   public String displayName() {
      return this.displayName;
   }

   @Generated
   public boolean unique() {
      return this.unique;
   }

   @Generated
   public List<InventoryItemType.IconLayer> icon() {
      return this.icon;
   }

   @Generated
   public Predicate<ItemStack> matcher() {
      return this.matcher;
   }

   public record IconLayer(String sprite, int tint, boolean cube) {
      public IconLayer(String sprite, int tint, boolean cube) {
         if (!sprite.startsWith("minecraft:")) {
            sprite = "minecraft:" + sprite;
         }

         this.sprite = sprite;
         this.tint = tint;
         this.cube = cube;
      }

      public static InventoryItemType.IconLayer withSprite(String text) {
         return builder().sprite(text).build();
      }

      public static InventoryItemType.IconLayer cube(String text) {
         return builder().sprite(text).cube(true).build();
      }

      @Generated
      public static InventoryItemType.IconLayer.IconLayerBuilder builder() {
         return new InventoryItemType.IconLayer.IconLayerBuilder();
      }

      public static class IconLayerBuilder {
         @Generated
         private String sprite;
         @Generated
         private boolean cube;
         private int tint = -1;

         @Generated
         IconLayerBuilder() {
         }

         @Generated
         public InventoryItemType.IconLayer.IconLayerBuilder sprite(String text) {
            this.sprite = text;
            return this;
         }

         @Generated
         public InventoryItemType.IconLayer.IconLayerBuilder tint(int value) {
            this.tint = value;
            return this;
         }

         @Generated
         public InventoryItemType.IconLayer.IconLayerBuilder cube(boolean flag) {
            this.cube = flag;
            return this;
         }

         @Generated
         public InventoryItemType.IconLayer build() {
            return new InventoryItemType.IconLayer(this.sprite, this.tint, this.cube);
         }

         @Generated
         @Override
         public String toString() {
            return "InventoryItemType.IconLayer.IconLayerBuilder(sprite=" + this.sprite + ", tint=" + this.tint + ", cube=" + this.cube + ")";
         }
      }
   }
}
