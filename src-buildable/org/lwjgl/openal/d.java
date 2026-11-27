package org.lwjgl.openal;

public final class d {
   private static final int bwP = 1111;
   private static final int bwQ = 2222;

   private d() {
   }

   public static boolean aRP() {
      return ALC.createCapabilities(AL.alcDevice.bvL).ALC_EXT_EFX;
   }

   public static boolean kY(int var0) {
      switch (var0) {
         case 0:
         case 1:
         case 2:
         case 3:
         case 4:
         case 5:
         case 6:
         case 7:
         case 8:
         case 9:
         case 10:
         case 11:
         case 12:
         case 32768:
            return cE(1111, var0);
         default:
            throw new IllegalArgumentException("Unknown or invalid effect type: " + var0);
      }
   }

   public static boolean kZ(int var0) {
      switch (var0) {
         case 0:
         case 1:
         case 2:
         case 3:
            return cE(2222, var0);
         default:
            throw new IllegalArgumentException("Unknown or invalid filter type: " + var0);
      }
   }

   private static boolean cE(int var0, int var1) {
      switch (var0) {
         case 1111:
         case 2222:
            boolean var2 = false;
            if (aRP()) {
               AL10.alGetError();
               int var4 = 0;

               int var3;
               try {
                  var4 = switch (var0) {
                     case 1111 -> EXTEfx.alGenEffects();
                     case 2222 -> EXTEfx.alGenFilters();
                     default -> throw new IllegalArgumentException("Invalid objectType: " + var0);
                  };
                  var3 = AL10.alGetError();
               } catch (e var9) {
                  if (var9.getMessage().contains("AL_OUT_OF_MEMORY")) {
                     var3 = 40965;
                  } else {
                     var3 = 40964;
                  }
               }

               if (var3 == 0) {
                  AL10.alGetError();

                  int var5;
                  try {
                     switch (var0) {
                        case 1111:
                           EXTEfx.alEffecti(var4, 32769, var1);
                           break;
                        case 2222:
                           EXTEfx.alFilteri(var4, 32769, var1);
                           break;
                        default:
                           throw new IllegalArgumentException("Invalid objectType: " + var0);
                     }

                     var5 = AL10.alGetError();
                  } catch (e var8) {
                     var5 = 40963;
                  }

                  if (var5 == 0) {
                     var2 = true;
                  }

                  try {
                     switch (var0) {
                        case 1111:
                           EXTEfx.alDeleteEffects(var4);
                           break;
                        case 2222:
                           EXTEfx.alDeleteFilters(var4);
                           break;
                        default:
                           throw new IllegalArgumentException("Invalid objectType: " + var0);
                     }
                  } catch (e var7) {
                  }
               } else if (var3 == 40965) {
                  throw new e(AL10.alGetString(var3));
               }
            }

            return var2;
         default:
            throw new IllegalArgumentException("Invalid objectType: " + var0);
      }
   }
}
