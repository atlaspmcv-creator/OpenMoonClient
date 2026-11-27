import com.moon.events.priority.Priority;
import com.moon.events.subscription.Subscribe;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;
import org.jetbrains.annotations.NotNull;

public class TargetStrafe extends Module {
   private static final double radiansToDegrees = 180.0 / Math.PI;
   private static final double fullCircle = Math.PI * 2;
   private final FloatSetting radius = FloatSetting.builder("radius").range("Radius", 1.5F, 0.5F, 4.0F, 0.1F).build();
   private final IntegerSetting points = IntegerSetting.builder("points").range("Points", 15, 5, 45, 1).build();
   private final BooleanSetting onlySpace = BooleanSetting.builder("only-space").defaultValue("Space required", true).build();
   private final BooleanSetting drawPoints = BooleanSetting.builder("draw-points").defaultValue("Draw points", true).build();
   private final List<TargetStrafePoint> strafePoints = new ArrayList<>();
   private TargetStrafePoint currentPoint;
   private EntityLivingBase target;
   private int direction = 1;
   private KillAura killAura;

   public TargetStrafe(String text, String text2, String text3, ModuleCategory moduleCategory) {
      super(text, text2, text3, moduleCategory);
   }

   @Subscribe
   public void onUpdate(UpdateEvent updateEvent) {
      if (updateEvent.getPhase() == UpdateEvent.Phase.PRE) {
         this.ensureKillAura();
         this.target = this.killAura.getTargetSelector().getTarget();
         if (this.target != null) {
            if (minecraft.gameSettings.keyBindLeft.isPressed()) {
               this.direction = 1;
            }

            if (minecraft.gameSettings.keyBindRight.isPressed()) {
               this.direction = -1;
            }

            this.generatePoints(this.radius.getValue(), this.points.getValue(), this.target);
            this.currentPoint = this.findNextPoint(this.strafePoints);
         }
      }
   }

   @Subscribe(priority = Priority.HIGHEST)
   public void onMove(MoveEvent moveEvent) {
      boolean flag = !this.onlySpace.getValue() || minecraft.gameSettings.keyBindJump.isKeyDown();
      if (this.target != null && this.currentPoint != null && flag) {
         float floatValue = this.getYawTo(this.target.getPositionVector()) + 135 * -this.direction;
         double doubleValue = -MathHelper.eS((float)Math.toRadians(floatValue)) * this.radius.getValue() + this.target.posX;
         double doubleValue2 = MathHelper.cos((float)Math.toRadians(floatValue)) * this.radius.getValue() + this.target.posZ;
         moveEvent.setForward(1.0F);
         moveEvent.setStrafe(0.0F);
         moveEvent.setYaw(this.getYawTo(new Vec3(doubleValue, this.target.posY, doubleValue2)));
      }
   }

   @Subscribe(priority = Priority.HIGHEST)
   public void onMovementInput(MovementInputEvent movementInputEvent) {
      boolean flag = !this.onlySpace.getValue() || minecraft.gameSettings.keyBindJump.isKeyDown();
      if (this.target != null && this.currentPoint != null && flag) {
         float floatValue = this.getYawTo(this.target.getPositionVector()) + 135 * -this.direction;
         double doubleValue = -MathHelper.eS((float)Math.toRadians(floatValue)) * this.radius.getValue() + this.target.posX;
         double doubleValue2 = MathHelper.cos((float)Math.toRadians(floatValue)) * this.radius.getValue() + this.target.posZ;
         movementInputEvent.setForward(1.0F);
         movementInputEvent.setStrafe(0.0F);
         movementInputEvent.setYaw(this.getYawTo(new Vec3(doubleValue, this.target.posY, doubleValue2)));
      }
   }

   @Subscribe
   public void onOverlayRender(OverlayRenderEvent overlayRenderEvent) {
      if (overlayRenderEvent.getPhase() == OverlayRenderEvent.Phase.POST && this.drawPoints.getValue() && this.target != null && this.currentPoint != null) {
         GlStateManager.enableCull();
         GlStateManager.disableDepth();
         RenderTask task = RenderTask.builder().shader(ShaderType.WORLD).matrices().build();
         float floatValue = 0.02F;
         float floatValue2 = 0.04F;
         double doubleValue = minecraft.getRenderManager().Vu();
         double doubleValue2 = minecraft.getRenderManager().Vv();
         double doubleValue3 = minecraft.getRenderManager().Vw();

         for (TargetStrafePoint targetStrafePoint : this.strafePoints) {
            Vec3 vec = targetStrafePoint.getInterpolatedPos();
            double doubleValue4 = vec.xCoord;
            double doubleValue5 = vec.yCoord;
            double doubleValue6 = vec.zCoord;
            AxisAlignedBB box = new AxisAlignedBB(
               doubleValue4 - doubleValue - floatValue, doubleValue5 - doubleValue2, doubleValue6 - doubleValue3 - floatValue, doubleValue4 - doubleValue + floatValue, doubleValue5 - doubleValue2 + floatValue2, doubleValue6 - doubleValue3 + floatValue
            );
            int value = !targetStrafePoint.isValid() ? java.awt.Color.RED.getRGB() : (targetStrafePoint == this.currentPoint ? java.awt.Color.GREEN.getRGB() : java.awt.Color.WHITE.getRGB());
            Color color = new Color(value);
            task.addDrawCommand(BoxOutline.create(box, color.withAlphaFloat(0.5F).getRGB()));
         }

         task.render();
         GlStateManager.enableDepth();
      }
   }

   private void generatePoints(float floatValue, int value, @NotNull EntityLivingBase entity) {
      this.strafePoints.clear();

      for (int value2 = 0; value2 < value; value2++) {
         double doubleValue = floatValue * Math.cos(value2 * (Math.PI * 2) / value);
         double doubleValue2 = floatValue * Math.sin(value2 * (Math.PI * 2) / value);
         Vec3 vec = new Vec3(doubleValue, 0.0, doubleValue2);
         Vec3 vec2 = entity.getPositionVector().add(vec);
         TargetStrafePoint targetStrafePoint = new TargetStrafePoint(entity, vec, vec2, this.isPointValid(vec2));
         this.strafePoints.add(targetStrafePoint);
      }
   }

   private boolean isPointValid(Vec3 vec) {
      MovingObjectPosition movingObjectPosition = minecraft.theWorld.rayTraceBlocks(minecraft.thePlayer.getPositionVector(), vec, false, true, false);
      if (movingObjectPosition != null && movingObjectPosition.typeOfHit == MovingObjectPosition.MovingObjectType.BLOCK) {
         return false;
      }

      BlockPos pos = new BlockPos(vec);
      IBlockState state = minecraft.theWorld.getBlockState(pos);
      if (state.getBlock().canCollideCheck(state, false) && !state.getBlock().isPassable(minecraft.theWorld, pos)) {
         return false;
      }

      BlockPos pos2 = pos.add(0, 1, 0);
      IBlockState state2 = minecraft.theWorld.getBlockState(pos2);
      return state2.getBlock().canCollideCheck(state, false) && !state2.getBlock().isPassable(minecraft.theWorld, pos2) ? false : !this.isObstructed(vec);
   }

   private boolean isObstructed(Vec3 vec) {
      double doubleValue = vec.yCoord;

      for (double doubleValue2 = doubleValue - 0.1; doubleValue2 > 0.0; doubleValue2--) {
         IBlockState state = minecraft.theWorld.getBlockState(new BlockPos(vec.xCoord, Math.floor(doubleValue2), vec.zCoord));
         if (state.getBlock().canCollideCheck(state, false)) {
            return doubleValue - doubleValue2 > 3.0;
         }
      }

      return true;
   }

   private TargetStrafePoint findNextPoint(List<TargetStrafePoint> list) {
      TargetStrafePoint targetStrafePoint = this.findClosestPoint(list);
      if (targetStrafePoint == null) {
         return null;
      }

      int value = list.size();
      if (value == 1) {
         return targetStrafePoint;
      }

      int value2 = list.indexOf(targetStrafePoint);
      int value3 = list.size();
      int value4 = 0;

      while (value4 <= value3) {
         int value5 = value2 + this.direction;
         if (value5 < 0) {
            value5 = value3 - 1;
         } else if (value5 >= value3) {
            value5 = 0;
         }

         TargetStrafePoint targetStrafePoint2 = (TargetStrafePoint)list.get(value5);
         if (!targetStrafePoint2.isValid()) {
            this.direction = -this.direction;
         }

         value4++;
         if (targetStrafePoint2.isValid()) {
            return targetStrafePoint2;
         }
      }

      return null;
   }

   private TargetStrafePoint findClosestPoint(List<TargetStrafePoint> list) {
      double doubleValue = 2.147483647E9;
      TargetStrafePoint targetStrafePoint = null;

      for (TargetStrafePoint targetStrafePoint2 : list) {
         if (targetStrafePoint2.isValid()) {
            double doubleValue2 = targetStrafePoint2.getPosition().distanceTo(minecraft.thePlayer.getPositionVector());
            if (doubleValue2 < doubleValue) {
               targetStrafePoint = targetStrafePoint2;
               doubleValue = doubleValue2;
            }
         }
      }

      return targetStrafePoint;
   }

   public float getYawTo(Vec3 vec) {
      Vec3 vec2 = vec.subtract(minecraft.thePlayer.getPositionVector().addVector(0.0, minecraft.thePlayer.getEyeHeight(), 0.0));
      return (float)(MathHelper.atan2(vec2.zCoord, vec2.xCoord) * (180.0 / Math.PI)) - 90.0F;
   }

   private void ensureKillAura() {
      if (this.killAura == null) {
         this.killAura = MoonClient.getInstance().getModuleManager().getByClass(KillAura.class);
      }
   }
}
