import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.RendererLivingEntity;
import net.minecraft.entity.EntityLivingBase;

public enum RenderEntityParameterBool implements IExpressionBool {
   IS_ALIVE("is_alive"),
   IS_BURNING("is_burning"),
   IS_CHILD("is_child"),
   IS_GLOWING("is_glowing"),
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
   private static final RenderEntityParameterBool[] VALUES = values();

   RenderEntityParameterBool(String text) {
      this.name = text;
      this.renderManager = Minecraft.getMinecraft().getRenderManager();
   }

   public String getName() {
      return this.name;
   }

   @Override
   public ExpressionType getExpressionType() {
      return ExpressionType.BOOL;
   }

   @Override
   public boolean eval() {
      Render render = this.renderManager.renderRender;
      if (render != null && render instanceof RendererLivingEntity rendererLivingEntity) {
         EntityLivingBase entity = rendererLivingEntity.renderEntity;
         if (entity == null) {
            return false;
         }

         switch (this) {
            case IS_ALIVE:
               return entity.isEntityAlive();
            case IS_BURNING:
               return entity.isBurning();
            case IS_CHILD:
               return entity.isChild();
            case IS_GLOWING:
            default:
               break;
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

   public static RenderEntityParameterBool parse(String text) {
      if (text != null) {
         for (RenderEntityParameterBool renderEntityParameterBool : VALUES) {
            if (renderEntityParameterBool.getName().equals(text)) {
               return renderEntityParameterBool;
            }
         }
      }

      return null;
   }
}
