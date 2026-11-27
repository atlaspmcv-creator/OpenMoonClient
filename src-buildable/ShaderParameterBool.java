import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.EntityLivingBase;

public enum ShaderParameterBool implements IExpressionBool {
   IS_ALIVE("is_alive"),
   IS_BURNING("is_burning"),
   IS_CHILD("is_child"),
   IS_HURT("is_hurt"),
   IS_IN_LAVA("is_in_lava"),
   IS_IN_WATER("is_in_water"),
   IS_INVISIBLE("is_invisible"),
   IS_ON_GROUND("is_on_ground"),
   IS_RIDDEN("is_ridden"),
   IS_RIDING("is_riding"),
   IS_SNEAKING("is_sneaking"),
   IS_SPRINTING("is_sprinting"),
   IS_WET("is_wet");

   private final String name;
   private final RenderManager renderManager;
   private static final ShaderParameterBool[] VALUES = values();

   ShaderParameterBool(String text) {
      this.name = text;
      this.renderManager = Minecraft.getMinecraft().getRenderManager();
   }

   public String getName() {
      return this.name;
   }

   @Override
   public boolean eval() {
      if (Minecraft.getMinecraft().getRenderViewEntity() instanceof EntityLivingBase entity) {
         switch (this) {
            case IS_ALIVE:
               return entity.isEntityAlive();
            case IS_BURNING:
               return entity.isBurning();
            case IS_CHILD:
               return entity.isChild();
            case IS_HURT:
               return entity.hurtTime > 0;
            case IS_IN_LAVA:
               return entity.isInLava();
            case IS_IN_WATER:
               return entity.isInWater();
            case IS_INVISIBLE:
               return entity.isInvisible();
            case IS_ON_GROUND:
               return entity.onGround;
            case IS_RIDDEN:
               return entity.riddenByEntity != null;
            case IS_RIDING:
               return entity.isRiding();
            case IS_SNEAKING:
               return entity.isSneaking();
            case IS_SPRINTING:
               return entity.isSprinting();
            case IS_WET:
               return entity.isWet();
         }
      }

      return false;
   }

   public static ShaderParameterBool parse(String text) {
      if (text != null) {
         for (ShaderParameterBool shaderParameterBool : VALUES) {
            if (shaderParameterBool.getName().equals(text)) {
               return shaderParameterBool;
            }
         }
      }

      return null;
   }
}
