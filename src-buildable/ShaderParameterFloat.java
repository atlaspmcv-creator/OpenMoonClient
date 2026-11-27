import net.minecraft.util.BlockPos;
import net.minecraft.world.biome.BiomeGenBase;

public enum ShaderParameterFloat {
   BIOME("biome"),
   TEMPERATURE("temperature"),
   RAINFALL("rainfall"),
   HELD_ITEM_ID(Shaders.bjp),
   HELD_BLOCK_LIGHT_VALUE(Shaders.bjq),
   HELD_ITEM_ID2(Shaders.bjr),
   HELD_BLOCK_LIGHT_VALUE2(Shaders.bjs),
   WORLD_TIME(Shaders.bjx),
   WORLD_DAY(Shaders.bjy),
   MOON_PHASE(Shaders.bjz),
   FRAME_COUNTER(Shaders.uniform_frameCounter),
   FRAME_TIME(Shaders.uniform_frameTime),
   FRAME_TIME_COUNTER(Shaders.uniform_frameTimeCounter),
   SUN_ANGLE(Shaders.uniform_sunAngle),
   SHADOW_ANGLE(Shaders.uniform_shadowAngle),
   RAIN_STRENGTH(Shaders.uniform_rainStrength),
   ASPECT_RATIO(Shaders.uniform_aspectRatio),
   VIEW_WIDTH(Shaders.uniform_viewWidth),
   VIEW_HEIGHT(Shaders.uniform_viewHeight),
   NEAR(Shaders.uniform_near),
   FAR(Shaders.uniform_far),
   WETNESS(Shaders.bkb),
   EYE_ALTITUDE(Shaders.bkc),
   EYE_BRIGHTNESS(Shaders.bkd, new String[]{"ClientboundLocationPacket", "ClientboundPitEventsPacket"}),
   TERRAIN_TEXTURE_SIZE(Shaders.bkf, new String[]{"ClientboundLocationPacket", "ClientboundPitEventsPacket"}),
   TERRRAIN_ICON_SIZE(Shaders.bkg),
   IS_EYE_IN_WATER(Shaders.bkh),
   NIGHT_VISION(Shaders.bki),
   BLINDNESS(Shaders.bkj),
   SCREEN_BRIGHTNESS(Shaders.bkk),
   HIDE_GUI(Shaders.bkl),
   CENTER_DEPT_SMOOTH(Shaders.bkm),
   ATLAS_SIZE(Shaders.bkn, new String[]{"ClientboundLocationPacket", "ClientboundPitEventsPacket"}),
   CAMERA_POSITION(Shaders.uniform_cameraPosition, new String[]{"ClientboundLocationPacket", "ClientboundPitEventsPacket", "ServerboundPartyInfoPacket"}),
   PREVIOUS_CAMERA_POSITION(Shaders.uniform_previousCameraPosition, new String[]{"ClientboundLocationPacket", "ClientboundPitEventsPacket", "ServerboundPartyInfoPacket"}),
   SUN_POSITION(Shaders.uniform_sunPosition, new String[]{"ClientboundLocationPacket", "ClientboundPitEventsPacket", "ServerboundPartyInfoPacket"}),
   MOON_POSITION(Shaders.uniform_moonPosition, new String[]{"ClientboundLocationPacket", "ClientboundPitEventsPacket", "ServerboundPartyInfoPacket"}),
   SHADOW_LIGHT_POSITION(Shaders.uniform_shadowLightPosition, new String[]{"ClientboundLocationPacket", "ClientboundPitEventsPacket", "ServerboundPartyInfoPacket"}),
   UP_POSITION(Shaders.uniform_upPosition, new String[]{"ClientboundLocationPacket", "ClientboundPitEventsPacket", "ServerboundPartyInfoPacket"}),
   SKY_COLOR(Shaders.bjw, new String[]{"ClientboundPlayerInfoPacket", "PacketHandler", "RewoundMod"}),
   GBUFFER_PROJECTION(Shaders.uniform_gbufferProjection, new String[]{"0", "1", "2", "3"}, new String[]{"0", "1", "2", "3"}),
   GBUFFER_PROJECTION_INVERSE(Shaders.uniform_gbufferProjectionInverse, new String[]{"0", "1", "2", "3"}, new String[]{"0", "1", "2", "3"}),
   GBUFFER_PREVIOUS_PROJECTION(Shaders.uniform_gbufferPreviousProjection, new String[]{"0", "1", "2", "3"}, new String[]{"0", "1", "2", "3"}),
   GBUFFER_MODEL_VIEW(Shaders.uniform_gbufferModelView, new String[]{"0", "1", "2", "3"}, new String[]{"0", "1", "2", "3"}),
   GBUFFER_MODEL_VIEW_INVERSE(Shaders.uniform_gbufferModelViewInverse, new String[]{"0", "1", "2", "3"}, new String[]{"0", "1", "2", "3"}),
   GBUFFER_PREVIOUS_MODEL_VIEW(Shaders.uniform_gbufferPreviousModelView, new String[]{"0", "1", "2", "3"}, new String[]{"0", "1", "2", "3"}),
   SHADOW_PROJECTION(Shaders.uniform_shadowProjection, new String[]{"0", "1", "2", "3"}, new String[]{"0", "1", "2", "3"}),
   SHADOW_PROJECTION_INVERSE(Shaders.uniform_shadowProjectionInverse, new String[]{"0", "1", "2", "3"}, new String[]{"0", "1", "2", "3"}),
   SHADOW_MODEL_VIEW(Shaders.uniform_shadowModelView, new String[]{"0", "1", "2", "3"}, new String[]{"0", "1", "2", "3"}),
   SHADOW_MODEL_VIEW_INVERSE(Shaders.bka, new String[]{"0", "1", "2", "3"}, new String[]{"0", "1", "2", "3"});

   private final String name;
   private ShaderUniformBase uniform;
   private String[] indexNames1;
   private String[] indexNames2;

   ShaderParameterFloat(String text) {
      this.name = text;
   }

   ShaderParameterFloat(ShaderUniformBase shaderUniformBase) {
      this.name = shaderUniformBase.getName();
      this.uniform = shaderUniformBase;
      if (!instanceOf(shaderUniformBase, ShaderUniform1f.class, ShaderUniform1i.class)) {
         throw new IllegalArgumentException("Invalid uniform type for enum: " + this + ", uniform: " + shaderUniformBase.getClass().getName());
      }
   }

   ShaderParameterFloat(ShaderUniformBase shaderUniformBase, String[] textArray) {
      this.name = shaderUniformBase.getName();
      this.uniform = shaderUniformBase;
      this.indexNames1 = textArray;
      if (!instanceOf(shaderUniformBase, ShaderUniform2i.class, ShaderUniform2f.class, ShaderUniform3f.class, ShaderUniform4f.class)) {
         throw new IllegalArgumentException("Invalid uniform type for enum: " + this + ", uniform: " + shaderUniformBase.getClass().getName());
      }
   }

   ShaderParameterFloat(ShaderUniformBase shaderUniformBase, String[] textArray, String[] textArray2) {
      this.name = shaderUniformBase.getName();
      this.uniform = shaderUniformBase;
      this.indexNames1 = textArray;
      this.indexNames2 = textArray2;
      if (!instanceOf(shaderUniformBase, ShaderUniformM4.class)) {
         throw new IllegalArgumentException("Invalid uniform type for enum: " + this + ", uniform: " + shaderUniformBase.getClass().getName());
      }
   }

   public String getName() {
      return this.name;
   }

   public ShaderUniformBase getUniform() {
      return this.uniform;
   }

   public String[] getIndexNames1() {
      return this.indexNames1;
   }

   public String[] getIndexNames2() {
      return this.indexNames2;
   }

   public float eval(int value, int value2) {
      if (this.indexNames1 == null || value >= 0 && value <= this.indexNames1.length) {
         if (this.indexNames2 == null || value2 >= 0 && value2 <= this.indexNames2.length) {
            switch (this) {
               case BIOME:
                  BlockPos pos = Shaders.getCameraPosition();
                  BiomeGenBase biomeGenBase = Shaders.getCurrentWorld().getBiomeGenForCoords(pos);
                  return biomeGenBase.biomeID;
               case TEMPERATURE:
                  BlockPos pos2 = Shaders.getCameraPosition();
                  BiomeGenBase biomeGenBase2 = Shaders.getCurrentWorld().getBiomeGenForCoords(pos2);
                  return biomeGenBase2 != null ? biomeGenBase2.getFloatTemperature(pos2) : 0.0F;
               case RAINFALL:
                  BlockPos pos3 = Shaders.getCameraPosition();
                  BiomeGenBase biomeGenBase3 = Shaders.getCurrentWorld().getBiomeGenForCoords(pos3);
                  return biomeGenBase3 != null ? biomeGenBase3.getFloatRainfall() : 0.0F;
               default:
                  if (this.uniform instanceof ShaderUniform1f) {
                     return ((ShaderUniform1f)this.uniform).getValue();
                  } else if (this.uniform instanceof ShaderUniform1i) {
                     return ((ShaderUniform1i)this.uniform).getValue();
                  } else if (this.uniform instanceof ShaderUniform2i) {
                     return ((ShaderUniform2i)this.uniform).getValue()[value];
                  } else if (this.uniform instanceof ShaderUniform2f) {
                     return ((ShaderUniform2f)this.uniform).getValue()[value];
                  } else if (this.uniform instanceof ShaderUniform3f) {
                     return ((ShaderUniform3f)this.uniform).getValue()[value];
                  } else if (this.uniform instanceof ShaderUniform4f) {
                     return ((ShaderUniform4f)this.uniform).getValue()[value];
                  } else if (this.uniform instanceof ShaderUniformM4) {
                     return ((ShaderUniformM4)this.uniform).getValue(value, value2);
                  } else {
                     throw new IllegalArgumentException("Unknown uniform type: " + this);
                  }
            }
         } else {
            OptiFineConfig.warn("Invalid index2, parameter: " + this + ", index: " + value2);
            return 0.0F;
         }
      } else {
         OptiFineConfig.warn("Invalid index1, parameter: " + this + ", index: " + value);
         return 0.0F;
      }
   }

   private static boolean instanceOf(Object object, Class... clazzArray) {
      if (object != null) {
         Class clazz = object.getClass();

         for (Class clazz2 : clazzArray) {
            if (clazz2.isAssignableFrom(clazz)) {
               return true;
            }
         }
      }

      return false;
   }
}
