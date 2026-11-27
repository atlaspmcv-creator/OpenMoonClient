import java.util.BitSet;

public class SmartAnimations {
   private static boolean active;
   private static final BitSet spritesRendered = new BitSet();
   private static final BitSet texturesRendered = new BitSet();

   public static boolean isActive() {
      return active && !Shaders.bhm;
   }

   public static void update() {
      active = OptiFineConfig.axq().ofSmartAnimations;
   }

   public static void spriteRendered(int value) {
      if (value >= 0) {
         spritesRendered.set(value);
      }
   }

   public static void spritesRendered(BitSet bitSet) {
      if (bitSet != null) {
         spritesRendered.or(bitSet);
      }
   }

   public static boolean isSpriteRendered(int value) {
      return value >= 0 && spritesRendered.get(value);
   }

   public static void resetSpritesRendered() {
      spritesRendered.clear();
   }

   public static void textureRendered(int value) {
      if (value >= 0) {
         texturesRendered.set(value);
      }
   }

   public static boolean isTextureRendered(int value) {
      return value >= 0 && texturesRendered.get(value);
   }

   public static void resetTexturesRendered() {
      texturesRendered.clear();
   }
}
