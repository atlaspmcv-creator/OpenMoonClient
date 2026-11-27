import com.moon.events.subscription.Subscribe;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.Entity;
import net.minecraft.entity.projectile.EntityFireball;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.MathHelper;
import net.minecraft.util.Vec3;

public class AntiFireball extends Module {
   public static float PI = (float) Math.PI;
   public static float degreesPerRadian = 180.0F / PI;
   private final FloatSetting range = FloatSetting.builder("range").range("Range", 5.0F, 3.0F, 7.0F, 0.1F).build();
   private final BooleanSetting rotate = BooleanSetting.builder("rotate").defaultValue("Rotate", true).build();
   private final List<Entity> hitEntities = new ArrayList<>();

   public AntiFireball(String text, String text2, String text3, ModuleCategory moduleCategory) {
      super(text, text2, text3, moduleCategory);
   }

   @Subscribe
   public void onUpdate(UpdateEvent updateEvent) {
      if (updateEvent.getPhase() == UpdateEvent.Phase.PRE) {
         if (minecraft.thePlayer == null || minecraft.theWorld == null) {
            return;
         }

         if (minecraft.thePlayer.ticksExisted <= 1) {
            this.hitEntities.clear();
         }

         Entity entity = minecraft.theWorld
            .loadedEntityList
            .stream()
            .filter(entity2 -> entity2 instanceof EntityFireball)
            .filter(entity3 -> !this.hitEntities.contains(entity3))
            .filter(entity4 -> entity4.getDistanceToEntity(minecraft.thePlayer) < this.range.getValue())
            .min(Comparator.comparingDouble(entity5 -> entity5.getDistanceToEntity(minecraft.thePlayer)))
            .orElse(null);
         if (entity == null) {
            return;
         }

         if (this.rotate.getValue()) {
            EntityPlayerSP entityPlayerSP = minecraft.thePlayer;
            Vector3f vector3f = new Vector3f((float)entityPlayerSP.posX, (float)entityPlayerSP.posY + entityPlayerSP.getEyeHeight(), (float)entityPlayerSP.posZ);
            Vec3 vec = minecraft.thePlayer.getPositionEyes(1.0F);
            AxisAlignedBB box = new AxisAlignedBB(entity.posX - 0.4F, entity.posY, entity.posZ - 0.4F, entity.posX + 0.4F, entity.posY + entity.height, entity.posZ + 0.4F);
            if (vec.xCoord > box.maxX) {
               vec.xCoord = box.maxX;
            } else {
               vec.xCoord = Math.max(vec.xCoord, box.minX);
            }

            if (vec.yCoord > box.maxY) {
               vec.yCoord = box.maxY;
            } else {
               vec.yCoord = Math.max(vec.yCoord, box.minY);
            }

            if (vec.zCoord > box.maxZ) {
               vec.zCoord = box.maxZ;
            } else {
               vec.zCoord = Math.max(vec.zCoord, box.minZ);
            }

            Vector3f vector3f2 = new Vector3f((float)vec.xCoord, (float)vec.yCoord, (float)vec.zCoord).sub(vector3f);
            float floatValue = MathHelper.sqrt_float(vector3f2.x() * vector3f2.x() + vector3f2.z() * vector3f2.z());
            float floatValue2 = MathHelper.O(vector3f2.z(), vector3f2.x()) * degreesPerRadian - 90.0F;
            float floatValue3 = -MathHelper.O(vector3f2.y(), floatValue) * degreesPerRadian;
            updateEvent.setYaw(floatValue2);
            updateEvent.setPitch(floatValue3);
         }

         if (MoonProtocolManager.getInstance().getProtocolVersion() <= 47) {
            minecraft.thePlayer.swingItem();
         }

         minecraft.playerController.attackEntity(minecraft.thePlayer, entity);
         if (MoonProtocolManager.getInstance().getProtocolVersion() > 47) {
            minecraft.thePlayer.swingItem();
         }
      }
   }
}
