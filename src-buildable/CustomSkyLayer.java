import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Properties;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.Entity;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.biome.BiomeGenBase;

public class CustomSkyLayer {
   public String source = null;
   private int startFadeIn = -1;
   private int endFadeIn = -1;
   private int startFadeOut = -1;
   private int endFadeOut = -1;
   private int blend = 1;
   private boolean rotate = false;
   private float speed = 1.0F;
   private float[] axis;
   private RangeListInt days;
   private int daysLoop;
   private boolean weatherClear;
   private boolean weatherRain;
   private boolean weatherThunder;
   public BiomeGenBase[] biomes;
   public RangeListInt heights;
   private float transition;
   private SmoothFloat smoothPositionBrightness;
   public int textureId;
   private World lastWorld;
   public static final float[] DEFAULT_AXIS = new float[]{1.0F, 0.0F, 0.0F};
   private static final String WEATHER_CLEAR = "clear";
   private static final String WEATHER_RAIN = "rain";
   private static final String WEATHER_THUNDER = "thunder";

   public CustomSkyLayer(Properties properties, String text) {
      this.axis = DEFAULT_AXIS;
      this.days = null;
      this.daysLoop = 8;
      this.weatherClear = true;
      this.weatherRain = false;
      this.weatherThunder = false;
      this.biomes = null;
      this.heights = null;
      this.transition = 1.0F;
      this.smoothPositionBrightness = null;
      this.textureId = -1;
      this.lastWorld = null;
      ConnectedParser connectedParser = new ConnectedParser("CustomSky");
      this.source = properties.getProperty("source", text);
      this.startFadeIn = this.parseTime(properties.getProperty("startFadeIn"));
      this.endFadeIn = this.parseTime(properties.getProperty("endFadeIn"));
      this.startFadeOut = this.parseTime(properties.getProperty("startFadeOut"));
      this.endFadeOut = this.parseTime(properties.getProperty("endFadeOut"));
      this.blend = Blender.parseBlend(properties.getProperty("blend"));
      this.rotate = this.parseBoolean(properties.getProperty("rotate"), true);
      this.speed = this.parseFloat(properties.getProperty("speed"), 1.0F);
      this.axis = this.parseAxis(properties.getProperty("axis"), DEFAULT_AXIS);
      this.days = connectedParser.parseRangeListInt(properties.getProperty("days"));
      this.daysLoop = connectedParser.parseInt(properties.getProperty("daysLoop"), 8);
      List list = this.parseWeatherList(properties.getProperty("weather", "clear"));
      this.weatherClear = list.contains("clear");
      this.weatherRain = list.contains("rain");
      this.weatherThunder = list.contains("thunder");
      this.biomes = connectedParser.parseBiomes(properties.getProperty("biomes"));
      this.heights = connectedParser.parseRangeListInt(properties.getProperty("heights"));
      this.transition = this.parseFloat(properties.getProperty("transition"), 1.0F);
   }

   private List<String> parseWeatherList(String text) {
      List list = Arrays.asList("clear", "rain", "thunder");
      ArrayList list2 = new ArrayList();
      String[] textArray = OptiFineConfig.z(text, " ");

      for (String text2 : textArray) {
         if (!list.contains(text2)) {
            OptiFineConfig.warn("Unknown weather: " + text2);
         } else {
            list2.add(text2);
         }
      }

      return list2;
   }

   private int parseTime(String text) {
      if (text == null) {
         return -1;
      }

      String[] textArray = OptiFineConfig.z(text, ":");
      if (textArray.length != 2) {
         OptiFineConfig.warn("Invalid time: " + text);
         return -1;
      }

      String text2 = textArray[0];
      String text3 = textArray[1];
      int value = OptiFineConfig.parseInt(text2, -1);
      int value2 = OptiFineConfig.parseInt(text3, -1);
      if (value >= 0 && value <= 23 && value2 >= 0 && value2 <= 59) {
         value -= 6;
         if (value < 0) {
            value += 24;
         }

         return value * 1000 + (int)(value2 / 60.0 * 1000.0);
      } else {
         OptiFineConfig.warn("Invalid time: " + text);
         return -1;
      }
   }

   private boolean parseBoolean(String text, boolean flag) {
      if (text == null) {
         return flag;
      }

      if (text.equalsIgnoreCase("true")) {
         return true;
      }

      if (text.equalsIgnoreCase("false")) {
         return false;
      }

      OptiFineConfig.warn("Unknown boolean: " + text);
      return flag;
   }

   private float parseFloat(String text, float floatValue) {
      if (text == null) {
         return floatValue;
      } else {
         float floatValue2 = OptiFineConfig.parseFloat(text, Float.MIN_VALUE);
         if (floatValue2 == Float.MIN_VALUE) {
            OptiFineConfig.warn("Invalid value: " + text);
            return floatValue;
         } else {
            return floatValue2;
         }
      }
   }

   private float[] parseAxis(String text, float[] floatValueArray) {
      if (text == null) {
         return floatValueArray;
      }

      String[] textArray = OptiFineConfig.z(text, " ");
      if (textArray.length != 3) {
         OptiFineConfig.warn("Invalid axis: " + text);
         return floatValueArray;
      }

      float[] floatValueArray2 = new float[3];

      for (int value = 0; value < textArray.length; value++) {
         floatValueArray2[value] = OptiFineConfig.parseFloat(textArray[value], Float.MIN_VALUE);
         if (floatValueArray2[value] == Float.MIN_VALUE) {
            OptiFineConfig.warn("Invalid axis: " + text);
            return floatValueArray;
         }

         if (floatValueArray2[value] < -1.0F || floatValueArray2[value] > 1.0F) {
            OptiFineConfig.warn("Invalid axis values: " + text);
            return floatValueArray;
         }
      }

      float floatValue = floatValueArray2[0];
      float floatValue2 = floatValueArray2[1];
      float floatValue3 = floatValueArray2[2];
      if (floatValue * floatValue + floatValue2 * floatValue2 + floatValue3 * floatValue3 < 1.0E-5F) {
         OptiFineConfig.warn("Invalid axis values: " + text);
         return floatValueArray;
      } else {
         return new float[]{floatValue3, floatValue2, -floatValue};
      }
   }

   public boolean isValid(String text) {
      if (this.source == null) {
         OptiFineConfig.warn("No source texture: " + text);
         return false;
      }

      this.source = TextureUtils.fixResourcePath(this.source, TextureUtils.getBasePath(text));
      if (this.startFadeIn >= 0 && this.endFadeIn >= 0 && this.endFadeOut >= 0) {
         int value = this.normalizeTime(this.endFadeIn - this.startFadeIn);
         if (this.startFadeOut < 0) {
            this.startFadeOut = this.normalizeTime(this.endFadeOut - value);
            if (this.timeBetween(this.startFadeOut, this.startFadeIn, this.endFadeIn)) {
               this.startFadeOut = this.endFadeIn;
            }
         }

         int value2 = this.normalizeTime(this.startFadeOut - this.endFadeIn);
         int value3 = this.normalizeTime(this.endFadeOut - this.startFadeOut);
         int value4 = this.normalizeTime(this.startFadeIn - this.endFadeOut);
         int value5 = value + value2 + value3 + value4;
         if (value5 != 24000) {
            OptiFineConfig.warn("Invalid fadeIn/fadeOut times, sum is not 24h: " + value5);
            return false;
         } else if (this.speed < 0.0F) {
            OptiFineConfig.warn("Invalid speed: " + this.speed);
            return false;
         } else if (this.daysLoop <= 0) {
            OptiFineConfig.warn("Invalid daysLoop: " + this.daysLoop);
            return false;
         } else {
            return true;
         }
      } else {
         OptiFineConfig.warn("Invalid times, required are: startFadeIn, endFadeIn and endFadeOut.");
         return false;
      }
   }

   private int normalizeTime(int value) {
      while (value >= 24000) {
         value -= 24000;
      }

      while (value < 0) {
         value += 24000;
      }

      return value;
   }

   public void render(World world, int value, float floatValue, float floatValue2, float floatValue3) {
      float floatValue4 = this.getPositionBrightness(world);
      float floatValue5 = this.getWeatherBrightness(floatValue2, floatValue3);
      float floatValue6 = this.getFadeBrightness(value);
      float floatValue7 = floatValue4 * floatValue5 * floatValue6;
      floatValue7 = OptiFineConfig.limit(floatValue7, 0.0F, 1.0F);
      if (floatValue7 >= 1.0E-4F) {
         GlStateManager.bindTexture(this.textureId);
         Blender.setupBlend(this.blend, floatValue7);
         GlStateManager.pushMatrix();
         if (this.rotate) {
            float floatValue8 = 0.0F;
            if (this.speed != Math.round(this.speed)) {
               long longValue = (world.getWorldTime() + 18000L) / 24000L;
               double doubleValue = this.speed % 1.0F;
               double doubleValue2 = longValue * doubleValue;
               floatValue8 = (float)(doubleValue2 % 1.0);
            }

            GlStateManager.rotate(360.0F * (floatValue8 + floatValue * this.speed), this.axis[0], this.axis[1], this.axis[2]);
         }

         Tessellator tessellator = Tessellator.getInstance();
         GlStateManager.rotate(90.0F, 1.0F, 0.0F, 0.0F);
         GlStateManager.rotate(-90.0F, 0.0F, 0.0F, 1.0F);
         this.renderSide(tessellator, 4);
         GlStateManager.pushMatrix();
         GlStateManager.rotate(90.0F, 1.0F, 0.0F, 0.0F);
         this.renderSide(tessellator, 1);
         GlStateManager.popMatrix();
         GlStateManager.pushMatrix();
         GlStateManager.rotate(-90.0F, 1.0F, 0.0F, 0.0F);
         this.renderSide(tessellator, 0);
         GlStateManager.popMatrix();
         GlStateManager.rotate(90.0F, 0.0F, 0.0F, 1.0F);
         this.renderSide(tessellator, 5);
         GlStateManager.rotate(90.0F, 0.0F, 0.0F, 1.0F);
         this.renderSide(tessellator, 2);
         GlStateManager.rotate(90.0F, 0.0F, 0.0F, 1.0F);
         this.renderSide(tessellator, 3);
         GlStateManager.popMatrix();
      }
   }

   private float getPositionBrightness(World world) {
      if (this.biomes == null && this.heights == null) {
         return 1.0F;
      }

      float floatValue = this.getPositionBrightnessRaw(world);
      if (this.smoothPositionBrightness == null) {
         this.smoothPositionBrightness = new SmoothFloat(floatValue, this.transition);
      }

      return this.smoothPositionBrightness.getSmoothValue(floatValue);
   }

   private float getPositionBrightnessRaw(World world) {
      Entity entity = Minecraft.getMinecraft().getRenderViewEntity();
      if (entity == null) {
         return 0.0F;
      }

      BlockPos pos = entity.getPosition();
      if (this.biomes != null) {
         BiomeGenBase biomeGenBase = world.getBiomeGenForCoords(pos);
         if (biomeGenBase == null) {
            return 0.0F;
         }

         if (!Matches.biome(biomeGenBase, this.biomes)) {
            return 0.0F;
         }
      }

      return this.heights != null && !this.heights.isInRange(pos.getY()) ? 0.0F : 1.0F;
   }

   private float getWeatherBrightness(float floatValue, float floatValue2) {
      float floatValue3 = 1.0F - floatValue;
      float floatValue4 = floatValue - floatValue2;
      float floatValue5 = 0.0F;
      if (this.weatherClear) {
         floatValue5 += floatValue3;
      }

      if (this.weatherRain) {
         floatValue5 += floatValue4;
      }

      if (this.weatherThunder) {
         floatValue5 += floatValue2;
      }

      return NumUtils.limit(floatValue5, 0.0F, 1.0F);
   }

   private float getFadeBrightness(int value) {
      if (this.timeBetween(value, this.startFadeIn, this.endFadeIn)) {
         int value2 = this.normalizeTime(this.endFadeIn - this.startFadeIn);
         int value3 = this.normalizeTime(value - this.startFadeIn);
         return (float)value3 / value2;
      } else if (this.timeBetween(value, this.endFadeIn, this.startFadeOut)) {
         return 1.0F;
      } else if (this.timeBetween(value, this.startFadeOut, this.endFadeOut)) {
         int value4 = this.normalizeTime(this.endFadeOut - this.startFadeOut);
         int value5 = this.normalizeTime(value - this.startFadeOut);
         return 1.0F - (float)value5 / value4;
      } else {
         return 0.0F;
      }
   }

   private void renderSide(Tessellator tessellator, int value) {
      WorldRenderer worldRenderer = tessellator.getWorldRenderer();
      double doubleValue = value % 3 / 3.0;
      double doubleValue2 = value / 3 / 2.0;
      worldRenderer.begin(7, DefaultVertexFormats.aqF);
      worldRenderer.pos(-100.0, -100.0, -100.0).tex(doubleValue, doubleValue2).endVertex();
      worldRenderer.pos(-100.0, -100.0, 100.0).tex(doubleValue, doubleValue2 + 0.5).endVertex();
      worldRenderer.pos(100.0, -100.0, 100.0).tex(doubleValue + 0.3333333333333333, doubleValue2 + 0.5).endVertex();
      worldRenderer.pos(100.0, -100.0, -100.0).tex(doubleValue + 0.3333333333333333, doubleValue2).endVertex();
      tessellator.draw();
   }

   public boolean isActive(World world, int value) {
      if (world != this.lastWorld) {
         this.lastWorld = world;
         this.smoothPositionBrightness = null;
      }

      if (this.timeBetween(value, this.endFadeOut, this.startFadeIn)) {
         return false;
      }

      if (this.days == null) {
         return true;
      }

      long longValue = world.getWorldTime();
      long longValue2 = longValue - this.startFadeIn;

      while (longValue2 < 0L) {
         longValue2 += 24000L * this.daysLoop;
      }

      int value2 = (int)(longValue2 / 24000L);
      int value3 = value2 % this.daysLoop;
      return this.days.isInRange(value3);
   }

   private boolean timeBetween(int value, int value2, int value3) {
      return value2 <= value3 ? value >= value2 && value <= value3 : value >= value2 || value <= value3;
   }

   @Override
   public String toString() {
      return this.source + ", " + this.startFadeIn + "-" + this.endFadeIn + " " + this.startFadeOut + "-" + this.endFadeOut;
   }
}
