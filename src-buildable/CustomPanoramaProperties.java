import java.util.Properties;
import net.minecraft.util.ResourceLocation;

public class CustomPanoramaProperties {
   private final String path;
   private final ResourceLocation[] panoramaLocations;
   private int weight = 1;
   private int blur1 = 64;
   private int blur2 = 3;
   private int blur3 = 3;
   private int overlay1Top = -2130706433;
   private int overlay1Bottom = 16777215;
   private int overlay2Top = 0;
   private int overlay2Bottom = Integer.MIN_VALUE;

   public CustomPanoramaProperties(String text, Properties properties) {
      ConnectedParser connectedParser = new ConnectedParser("CustomPanorama");
      this.path = text;
      this.panoramaLocations = new ResourceLocation[6];

      for (int value = 0; value < this.panoramaLocations.length; value++) {
         this.panoramaLocations[value] = new ResourceLocation(text + "/panorama_" + value + ".png");
      }

      this.weight = connectedParser.parseInt(properties.getProperty("weight"), 1);
      this.blur1 = connectedParser.parseInt(properties.getProperty("blur1"), 64);
      this.blur2 = connectedParser.parseInt(properties.getProperty("blur2"), 3);
      this.blur3 = connectedParser.parseInt(properties.getProperty("blur3"), 3);
      this.overlay1Top = ConnectedParser.z(properties.getProperty("overlay1.top"), -2130706433);
      this.overlay1Bottom = ConnectedParser.z(properties.getProperty("overlay1.bottom"), 16777215);
      this.overlay2Top = ConnectedParser.z(properties.getProperty("overlay2.top"), 0);
      this.overlay2Bottom = ConnectedParser.z(properties.getProperty("overlay2.bottom"), Integer.MIN_VALUE);
   }

   public ResourceLocation[] getPanoramaLocations() {
      return this.panoramaLocations;
   }

   public int getWeight() {
      return this.weight;
   }

   public int getBlur1() {
      return this.blur1;
   }

   public int getBlur2() {
      return this.blur2;
   }

   public int getBlur3() {
      return this.blur3;
   }

   public int getOverlay1Top() {
      return this.overlay1Top;
   }

   public int getOverlay1Bottom() {
      return this.overlay1Bottom;
   }

   public int getOverlay2Top() {
      return this.overlay2Top;
   }

   public int getOverlay2Bottom() {
      return this.overlay2Bottom;
   }

   @Override
   public String toString() {
      return this.path
         + ", weight: "
         + this.weight
         + ", blur: "
         + this.blur1
         + " "
         + this.blur2
         + " "
         + this.blur3
         + ", overlay: "
         + this.overlay1Top
         + " "
         + this.overlay1Bottom
         + " "
         + this.overlay2Top
         + " "
         + this.overlay2Bottom;
   }
}
