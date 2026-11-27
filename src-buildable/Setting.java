import com.google.gson.JsonObject;
import java.util.function.Supplier;
import lombok.Generated;
import org.jetbrains.annotations.Nullable;

public abstract class Setting<T> {
   private final String id;
   private T value;
   private String displayName;
   private final SettingType type;
   private SettingChangeListener<T> onChange;
   private Supplier<Boolean> visibility;
   @Nullable
   private String tooltip;
   private boolean grouped;
   private SettingGroup group;

   protected Setting(String text, SettingType settingType) {
      this.id = text;
      this.type = settingType;
      this.visibility = () -> true;
   }

   public void setValue(T object) {
      Object object2 = this.value;
      this.value = (T)object;
      if (this.onChange != null) {
         this.onChange.accept((T)object2, (T)object);
      }
   }

   public boolean isVisible() {
      return this.grouped && !this.group.isVisible() ? false : this.visibility.get();
   }

   public abstract JsonObject toJson();

   public abstract void fromJson(JsonObject jsonObject);

   @Generated
   public String getId() {
      return this.id;
   }

   @Generated
   public T getValue() {
      return this.value;
   }

   @Generated
   public String displayName() {
      return this.displayName;
   }

   @Generated
   public SettingType getType() {
      return this.type;
   }

   @Generated
   public SettingChangeListener<T> getChangeListener() {
      return this.onChange;
   }

   @Generated
   public Supplier<Boolean> getVisibility() {
      return this.visibility;
   }

   @Nullable
   @Generated
   public String getTooltip() {
      return this.tooltip;
   }

   @Generated
   public boolean isGrouped() {
      return this.grouped;
   }

   @Generated
   public SettingGroup getGroup() {
      return this.group;
   }

   @Generated
   public Setting<T> displayName(String text) {
      this.displayName = text;
      return this;
   }

   @Generated
   public Setting<T> onChange(SettingChangeListener<T> settingChangeListener) {
      this.onChange = settingChangeListener;
      return this;
   }

   @Generated
   public Setting<T> visibility(Supplier<Boolean> supplier) {
      this.visibility = supplier;
      return this;
   }

   @Generated
   public Setting<T> tooltip(@Nullable String text) {
      this.tooltip = text;
      return this;
   }

   @Generated
   public Setting<T> grouped(boolean flag) {
      this.grouped = flag;
      return this;
   }

   @Generated
   public Setting<T> group(SettingGroup settingGroup) {
      this.group = settingGroup;
      return this;
   }
}
