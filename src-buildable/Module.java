import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.moon.events.EventBus;
import java.util.Objects;
import lombok.Generated;
import net.minecraft.client.Minecraft;

public class Module extends SettingContainer implements Bindable {
   protected static final Minecraft minecraft = Minecraft.getMinecraft();
   private final String name;
   private final String fancyName;
   private final String description;
   private String suffix = "";
   private final ModuleCategory category;
   private final Animation animation = new Animation(300L, Easing.LINEAR);
   private boolean enabled;
   private boolean hidden;
   private int key = Integer.MIN_VALUE;
   private InputSource inputSource = InputSource.KEYBOARD;
   private PressType pressType = PressType.PRESS;
   private float x;
   private float y;

   public Module(String text, String text2, String text3, ModuleCategory moduleCategory) {
      this.name = text;
      this.fancyName = text2;
      this.description = text3;
      this.category = moduleCategory;
   }

   public void onEnable() {
   }

   public void onDisable() {
   }

   public void setEnabled(boolean flag) {
      if (this.enabled != flag) {
         EventBus eventBus = MoonClient.getInstance().getEventBus();
         if (eventBus != null) {
            eventBus.publish(new ModuleToggleEvent(flag, this));
            this.enabled = flag;
            if (flag) {
               this.onEnable();
               eventBus.subscribe(this);
            } else {
               this.onDisable();
               eventBus.unsubscribe(this);
            }
         }

         for (Setting setting : this.getSettings()) {
            if (setting instanceof ModeSetting) {
               ModuleMode moduleMode = (ModuleMode)setting.getValue();
               if (moduleMode.mode() != null) {
                  if (flag) {
                     moduleMode.mode().onEnable();
                     eventBus.subscribe(moduleMode.mode());
                  } else {
                     moduleMode.mode().onDisable();
                     eventBus.unsubscribe(moduleMode.mode());
                  }
               }
            }
         }
      }
   }

   public void setHidden(boolean flag) {
      EventBus eventBus = MoonClient.getInstance().getEventBus();
      eventBus.publish(new ModuleHiddenEvent(flag, this.enabled, this));
      this.hidden = flag;
   }

   public void setSuffix(String text) {
      if (!Objects.equals(this.suffix, text)) {
         this.suffix = text;
         MoonClient.getInstance().getEventBus().publish(new ModuleSuffixEvent(text, this));
      }
   }

   public void toggle() {
      this.setEnabled(!this.enabled);
   }

   @Override
   public int getKey() {
      return this.key;
   }

   @Override
   public InputSource getInputSource() {
      return this.inputSource;
   }

   @Override
   public PressType getPressType() {
      return this.pressType;
   }

   @Override
   public void onTrigger() {
      this.toggle();
   }

   public JsonObject toJson() {
      JsonObject jsonObject = new JsonObject();
      jsonObject.addProperty("name", this.name);
      jsonObject.addProperty("state", this.enabled);
      jsonObject.addProperty("hidden", this.hidden);
      jsonObject.addProperty("key", this.key);
      jsonObject.addProperty("inputSource", this.inputSource.ordinal());
      jsonObject.addProperty("pressType", this.pressType.ordinal());
      JsonArray jsonArray = new JsonArray();

      for (Setting setting : this.getSettings()) {
         jsonArray.add(setting.toJson());
      }

      jsonObject.add("settings", jsonArray);
      return jsonObject;
   }

   public void fromJson(JsonObject jsonObject, boolean flag) {
      this.setEnabled(jsonObject.get("state").getAsBoolean());
      int value = jsonObject.get("key").getAsInt();
      InputSource inputSource2 = InputSource.values()[jsonObject.get("inputSource").getAsInt()];
      PressType pressType2 = PressType.values()[jsonObject.get("pressType").getAsInt()];
      if (flag && jsonObject.has("inputSource") && jsonObject.has("pressType") && jsonObject.has("key")) {
         this.key = value;
         this.inputSource = inputSource2;
         this.pressType = pressType2;
      }

      if (jsonObject.has("hidden")) {
         this.setHidden(jsonObject.get("hidden").getAsBoolean());
      }

      JsonElement jsonElement = jsonObject.get("settings");
      if (jsonElement.isJsonArray()) {
         for (JsonElement jsonElement2 : jsonElement.getAsJsonArray()) {
            if (jsonElement2.isJsonObject()) {
               JsonObject jsonObject2 = jsonElement2.getAsJsonObject();
               if (jsonObject2.has("name")) {
                  Setting setting = this.getSetting(jsonObject2.get("name").getAsString());
                  if (setting != null) {
                     try {
                        setting.fromJson(jsonObject2);
                     } catch (Exception exception) {
                        MoonClient.getInstance().getLogger().error("Unable to load " + setting.displayName() + " setting of module " + this.fancyName);
                     }
                  }
               }
            }
         }
      }
   }

   @Generated
   public String name() {
      return this.name;
   }

   @Generated
   public String fancyName() {
      return this.fancyName;
   }

   @Generated
   public String getDescription() {
      return this.description;
   }

   @Generated
   public String getSuffix() {
      return this.suffix;
   }

   @Generated
   public ModuleCategory getCategory() {
      return this.category;
   }

   @Generated
   public Animation getAnimation() {
      return this.animation;
   }

   @Generated
   public boolean isEnabled() {
      return this.enabled;
   }

   @Generated
   public boolean isHidden() {
      return this.hidden;
   }

   @Generated
   public float getX() {
      return this.x;
   }

   @Generated
   public float getY() {
      return this.y;
   }

   @Generated
   public Module setKey(int value) {
      this.key = value;
      return this;
   }

   @Generated
   public Module setInputSource(InputSource inputSource2) {
      this.inputSource = inputSource2;
      return this;
   }

   @Generated
   public Module setPressType(PressType pressType2) {
      this.pressType = pressType2;
      return this;
   }

   @Generated
   public Module setX(float floatValue) {
      this.x = floatValue;
      return this;
   }

   @Generated
   public Module setY(float floatValue) {
      this.y = floatValue;
      return this;
   }
}
