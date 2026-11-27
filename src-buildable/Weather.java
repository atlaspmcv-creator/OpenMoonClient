import net.minecraft.world.World;

public enum Weather {
   CLEAR,
   RAIN,
   THUNDER;

   public static Weather getWeather(World world, float floatValue) {
      float floatValue2 = world.getThunderStrength(floatValue);
      if (floatValue2 > 0.5F) {
         return THUNDER;
      }

      float floatValue3 = world.getRainStrength(floatValue);
      return floatValue3 > 0.5F ? RAIN : CLEAR;
   }
}
