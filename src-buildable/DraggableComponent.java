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
   protected static final Minecraft yC = Minecraft.getMinecraft();
   private static final Gson yD = new GsonBuilder().setPrettyPrinting().create();
   private final String yE;
   protected final HUD yF;
   private float x;
   private float y;
   private float yG;
   private float yH;
   private float yI;
   private float yJ;

   public void g(File file) {
      File file2 = new File(file, this.yE + ".json");
      String text = yD.toJson(new DraggableComponentData(this.x, this.y));

      try {
         Files.writeString(file2.toPath(), text, StandardOpenOption.CREATE, StandardOpenOption.WRITE, StandardOpenOption.TRUNCATE_EXISTING);
      } catch (IOException iOException) {
         MoonClient.getInstance().getLogger().error("Failed to save component data of " + this.yE, new Object[]{iOException});
      }
   }

   public void f(File file) {
      File file2 = new File(file, this.yE + ".json");
      if (!file2.exists()) {
         MoonClient.getInstance().getLogger().info("Failed to load component data of " + this.yE + " as the component does not exist!");
      } else {
         try {
            DraggableComponentData draggableComponentData = (DraggableComponentData)yD.fromJson(new FileReader(file2), DraggableComponentData.class);
            this.x = draggableComponentData.x();
            this.y = draggableComponentData.y();
         } catch (FileNotFoundException fileNotFoundException) {
            MoonClient.getInstance().getLogger().error("Failed to load component data of " + this.yE, new Object[]{fileNotFoundException});
         }
      }
   }

   public abstract void e(RenderTask task);

   public abstract void f(RenderTask task);

   public abstract void g(RenderTask task);

   public abstract void h(RenderTask task);

   public abstract void qJ();

   public abstract DraggableComponentProperties qK();

   public abstract boolean qL();

   @Generated
   public String bG() {
      return this.yE;
   }

   @Generated
   public HUD qM() {
      return this.yF;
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
   public float qN() {
      return this.yG;
   }

   @Generated
   public float qO() {
      return this.yH;
   }

   @Generated
   public float qP() {
      return this.yI;
   }

   @Generated
   public float qQ() {
      return this.yJ;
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
      this.yG = floatValue;
      return this;
   }

   @Generated
   public DraggableComponent G(float floatValue) {
      this.yH = floatValue;
      return this;
   }

   @Generated
   public DraggableComponent H(float floatValue) {
      this.yI = floatValue;
      return this;
   }

   @Generated
   public DraggableComponent I(float floatValue) {
      this.yJ = floatValue;
      return this;
   }

   @Generated
   public DraggableComponent(String text, HUD hUD) {
      this.yE = text;
      this.yF = hUD;
   }
}
