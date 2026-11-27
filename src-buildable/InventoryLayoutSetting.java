import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.function.Supplier;
import lombok.Generated;

public class InventoryLayoutSetting extends Setting<InventoryItemType[]> {
   public static final int SLOT_COUNT = 36;
   public static final int COLUMN_COUNT = 9;

   private InventoryLayoutSetting(
      String text, String text2, Map<Integer, InventoryItemType> map, SettingChangeListener<InventoryItemType[]> settingChangeListener, Supplier<Boolean> supplier, String text3
   ) {
      super(text, SettingType.INVENTORY_LAYOUT);
      this.displayName(text2);
      InventoryItemType[] inventoryItemTypeArray = new InventoryItemType[36];
      map.forEach((integerValue, inventoryItemType) -> inventoryItemTypeArray[integerValue] = inventoryItemType);
      this.setValue(inventoryItemTypeArray);
      this.onChange(settingChangeListener);
      if (supplier != null) {
         this.visibility(supplier);
      }

      this.tooltip(text3);
   }

   public InventoryItemType getSlot(int value) {
      return value >= 0 && value < 36 ? this.getValue()[value] : null;
   }

   public void setSlot(int value, InventoryItemType inventoryItemType) {
      if (value >= 0 && value < 36) {
         InventoryItemType[] inventoryItemTypeArray = (InventoryItemType[])this.getValue().clone();
         if (inventoryItemType != null && inventoryItemType.unique()) {
            for (int value2 = 0; value2 < 36; value2++) {
               if (inventoryItemTypeArray[value2] == inventoryItemType) {
                  inventoryItemTypeArray[value2] = null;
               }
            }
         }

         inventoryItemTypeArray[value] = inventoryItemType;
         this.setValue(inventoryItemTypeArray);
      }
   }

   public void clearSlot(int value) {
      this.setSlot(value, null);
   }

   public void swap(int value, int value2) {
      if (value >= 0 && value < 36 && value2 >= 0 && value2 < 36 && value != value2) {
         InventoryItemType[] inventoryItemTypeArray = (InventoryItemType[])this.getValue().clone();
         InventoryItemType inventoryItemType = inventoryItemTypeArray[value];
         inventoryItemTypeArray[value] = inventoryItemTypeArray[value2];
         inventoryItemTypeArray[value2] = inventoryItemType;
         this.setValue(inventoryItemTypeArray);
      }
   }

   public boolean contains(InventoryItemType inventoryItemType) {
      return this.indexOf(inventoryItemType) != -1;
   }

   public int indexOf(InventoryItemType inventoryItemType) {
      InventoryItemType[] inventoryItemTypeArray = this.getValue();

      for (int value = 0; value < 36; value++) {
         if (inventoryItemTypeArray[value] == inventoryItemType) {
            return value;
         }
      }

      return -1;
   }

   public int hotbarIndex(InventoryItemType inventoryItemType) {
      InventoryItemType[] inventoryItemTypeArray = this.getValue();

      for (int value = 0; value < 9; value++) {
         if (inventoryItemTypeArray[value] == inventoryItemType) {
            return value;
         }
      }

      return -1;
   }

   public int firstEmptyHotbarSlot() {
      InventoryItemType[] inventoryItemTypeArray = this.getValue();

      for (int value = 0; value < 9; value++) {
         if (inventoryItemTypeArray[value] == null) {
            return value;
         }
      }

      return -1;
   }

   public List<Integer> indexesOf(InventoryItemType inventoryItemType) {
      ArrayList list = new ArrayList();
      InventoryItemType[] inventoryItemTypeArray = this.getValue();

      for (int value = 0; value < 36; value++) {
         if (inventoryItemTypeArray[value] == inventoryItemType) {
            list.add(value);
         }
      }

      return list;
   }

   @Override
   public JsonObject toJson() {
      JsonObject jsonObject = new JsonObject();
      jsonObject.addProperty("name", this.getId());
      JsonArray jsonArray = new JsonArray();

      for (InventoryItemType inventoryItemType : this.getValue()) {
         jsonArray.add(inventoryItemType == null ? "" : inventoryItemType.name());
      }

      jsonObject.add("value", jsonArray);
      return jsonObject;
   }

   @Override
   public void fromJson(JsonObject jsonObject) {
      if (jsonObject.has("value") && jsonObject.get("value").isJsonArray()) {
         JsonArray jsonArray = jsonObject.getAsJsonArray("value");
         InventoryItemType[] inventoryItemTypeArray = new InventoryItemType[36];

         for (int value = 0; value < Math.min(36, jsonArray.size()); value++) {
            JsonElement jsonElement = jsonArray.get(value);
            if (jsonElement.isJsonPrimitive()) {
               String text = jsonElement.getAsString();

               for (InventoryItemType inventoryItemType : InventoryItemType.VALUES) {
                  if (inventoryItemType.name().equals(text)) {
                     inventoryItemTypeArray[value] = inventoryItemType;
                     break;
                  }
               }
            }
         }

         this.setValue(inventoryItemTypeArray);
      }
   }

   @Generated
   public static InventoryLayoutSetting.a builder() {
      return new InventoryLayoutSetting.a();
   }

   @Generated
   public static class a {
      @Generated
      private String id;
      @Generated
      private String displayName;
      @Generated
      private ArrayList<Integer> slotKeys;
      @Generated
      private ArrayList<InventoryItemType> slotValues;
      @Generated
      private SettingChangeListener<InventoryItemType[]> changeListener;
      @Generated
      private Supplier<Boolean> OP;
      @Generated
      private String OQ;

      @Generated
      a() {
      }

      @Generated
      public InventoryLayoutSetting.a id(String text) {
         this.id = text;
         return this;
      }

      @Generated
      public InventoryLayoutSetting.a displayName(String text) {
         this.displayName = text;
         return this;
      }

      @Generated
      public InventoryLayoutSetting.a slot(Integer integerValue, InventoryItemType inventoryItemType) {
         if (this.slotKeys == null) {
            this.slotKeys = new ArrayList<>();
            this.slotValues = new ArrayList<>();
         }

         this.slotKeys.add(integerValue);
         this.slotValues.add(inventoryItemType);
         return this;
      }

      @Generated
      public InventoryLayoutSetting.a slots(Map<? extends Integer, ? extends InventoryItemType> map) {
         if (map == null) {
            throw new NullPointerException("slots cannot be null");
         }

         if (this.slotKeys == null) {
            this.slotKeys = new ArrayList<>();
            this.slotValues = new ArrayList<>();
         }

         for (Entry entry : map.entrySet()) {
            this.slotKeys.add((Integer)entry.getKey());
            this.slotValues.add((InventoryItemType)entry.getValue());
         }

         return this;
      }

      @Generated
      public InventoryLayoutSetting.a clearSlots() {
         if (this.slotKeys != null) {
            this.slotKeys.clear();
            this.slotValues.clear();
         }

         return this;
      }

      @Generated
      public InventoryLayoutSetting.a onChange(SettingChangeListener<InventoryItemType[]> settingChangeListener) {
         this.changeListener = settingChangeListener;
         return this;
      }

      @Generated
      public InventoryLayoutSetting.a visibility(Supplier<Boolean> supplier) {
         this.OP = supplier;
         return this;
      }

      @Generated
      public InventoryLayoutSetting.a tooltip(String text) {
         this.OQ = text;
         return this;
      }

      @Generated
      public InventoryLayoutSetting build() {
         return new InventoryLayoutSetting(this.id, this.displayName, switch (this.slotKeys == null ? 0 : this.slotKeys.size()) {
            case 0 -> Collections.emptyMap();
            case 1 -> Collections.singletonMap(this.slotKeys.get(0), this.slotValues.get(0));
            default -> {
               LinkedHashMap linkedHashMap = new LinkedHashMap(this.slotKeys.size() < 1073741824 ? 1 + this.slotKeys.size() + (this.slotKeys.size() - 3) / 3 : Integer.MAX_VALUE);

               for (int value = 0; value < this.slotKeys.size(); value++) {
                  linkedHashMap.put(this.slotKeys.get(value), this.slotValues.get(value));
               }

               yield Collections.unmodifiableMap(linkedHashMap);
            }
         }, this.changeListener, this.OP, this.OQ);
      }

      @Generated
      @Override
      public String toString() {
         return "InventoryLayoutSetting.InventoryLayoutSettingBuilder(id="
            + this.id
            + ", displayName="
            + this.displayName
            + ", slots$key="
            + this.slotKeys
            + ", slots$value="
            + this.slotValues
            + ", onChange="
            + this.changeListener
            + ", visibility="
            + this.OP
            + ", tooltip="
            + this.OQ
            + ")";
      }
   }
}
