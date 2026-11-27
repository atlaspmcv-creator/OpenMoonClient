import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardOpenOption;
import lombok.Generated;
import net.minecraft.client.Minecraft;

public abstract class DraggableComponent {
   protected static final Minecraft mc = Minecraft.getMinecraft();
   private static final Gson gson = new GsonBuilder().setPrettyPrinting().create();
   private final String name;
   protected final HUD hud;
   private float x;
   private float y;
   private float width;
   private float height;
   private float contentX;
   private float contentY;

   public void save(File file) {
      File file2 = new File(file, this.name + ".json");
      String text = gson.toJson(new DraggableComponentData(this.x, this.y));

      try {
         Files.writeString(file2.toPath(), text, StandardOpenOption.CREATE, StandardOpenOption.WRITE, StandardOpenOption.TRUNCATE_EXISTING);
      } catch (IOException iOException) {
         MoonClient.getInstance().getLogger().error("Failed to save component data of " + this.name, new Object[]{iOException});
      }
   }

   public void load(File file) {
      File file2 = new File(file, this.name + ".json");
      if (!file2.exists()) {
         MoonClient.getInstance().getLogger().info("Failed to load component data of " + this.name + " as the component does not exist!");
      } else {
         try {
            DraggableComponentData draggableComponentData = (DraggableComponentData)gson.fromJson(new FileReader(file2), DraggableComponentData.class);
            this.x = draggableComponentData.x();
            this.y = draggableComponentData.y();
         } catch (FileNotFoundException fileNotFoundException) {
            MoonClient.getInstance().getLogger().error("Failed to load component data of " + this.name, new Object[]{fileNotFoundException});
         }
      }
   }

   public abstract void prepare(RenderTask task);

   public abstract void renderBackground(RenderTask task);

   public abstract void renderShadow(RenderTask task);

   public abstract void renderContent(RenderTask task);

   public abstract void render();

   public abstract DraggableComponentProperties getProperties();

   public abstract boolean isEnabled();

   @Generated
   public String getName() {
      return this.name;
   }

   @Generated
   public HUD getHud() {
      return this.hud;
   }

   @Generated
   public float x() {
      return this.x;
   }

   @Generated
   public float y() {
      return this.y;
   }

   @Generated
   public float getWidth() {
      return this.width;
   }

   @Generated
   public float getHeight() {
      return this.height;
   }

   @Generated
   public float getContentX() {
      return this.contentX;
   }

   @Generated
   public float getContentY() {
      return this.contentY;
   }

   @Generated
   public DraggableComponent D(float floatValue) {
      this.x = floatValue;
      return this;
   }

   @Generated
   public DraggableComponent E(float floatValue) {
      this.y = floatValue;
      return this;
   }

   @Generated
   public DraggableComponent F(float floatValue) {
      this.width = floatValue;
      return this;
   }

   @Generated
   public DraggableComponent G(float floatValue) {
      this.height = floatValue;
      return this;
   }

   @Generated
   public DraggableComponent H(float floatValue) {
      this.contentX = floatValue;
      return this;
   }

   @Generated
   public DraggableComponent I(float floatValue) {
      this.contentY = floatValue;
      return this;
   }

   @Generated
   public DraggableComponent(String text, HUD hUD) {
      this.name = text;
      this.hud = hUD;
   }
}
