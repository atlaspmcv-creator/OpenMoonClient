import com.moon.events.subscription.Subscribe;
import java.util.ArrayList;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBow;
import net.minecraft.item.ItemEgg;
import net.minecraft.item.ItemEnderPearl;
import net.minecraft.item.ItemExpBottle;
import net.minecraft.item.ItemPotion;
import net.minecraft.item.ItemSnowball;
import net.minecraft.item.ItemStack;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;
import net.minecraft.util.Vector3d;
import org.lwjgl.opengl.GL11;

public class Trajectories extends Module {
   private ColorSetting color = ColorSetting.builder("color").defaultValue("Color", -1).build();

   public Trajectories(String text, String text2, String text3, ModuleCategory moduleCategory) {
      super(text, text2, text3, moduleCategory);
   }

   @Subscribe
   public void onPostBlurRender(PostBlurRenderEvent postBlurRenderEvent) {
      EntityPlayerSP entityPlayerSP = minecraft.thePlayer;
      if (minecraft.thePlayer.getCurrentEquippedItem() != null && this.isProjectile(minecraft.thePlayer.getCurrentEquippedItem().getItem())) {
         double doubleValue = minecraft.getRenderManager().Vu();
         double doubleValue2 = minecraft.getRenderManager().Vv();
         double doubleValue3 = minecraft.getRenderManager().Vw();
         GL11.glEnable(2848);
         RenderTask task = RenderTask.builder().shader(ShaderType.WORLD).matrices().J(3).build();
         RenderTask task2 = RenderTask.builder().shader(ShaderType.WORLD).matrices().J(3).build();
         ItemStack stack = minecraft.thePlayer.getCurrentEquippedItem();
         float floatValue = minecraft.thePlayer.rotationYaw;
         float floatValue2 = minecraft.thePlayer.rotationPitch;
         double doubleValue4 = entityPlayerSP.lastTickPosX
            + (entityPlayerSP.posX - entityPlayerSP.lastTickPosX) * minecraft.timer.renderPartialTicks
            - MathHelper.cos((float)Math.toRadians(floatValue)) * 0.16F;
         double doubleValue5 = entityPlayerSP.lastTickPosY + (entityPlayerSP.posY - entityPlayerSP.lastTickPosY) * minecraft.timer.renderPartialTicks + entityPlayerSP.getEyeHeight() - 0.100149011612;
         double doubleValue6 = entityPlayerSP.lastTickPosZ + (entityPlayerSP.posZ - entityPlayerSP.lastTickPosZ) * minecraft.timer.renderPartialTicks - MathHelper.eS((float)Math.toRadians(floatValue)) * 0.16F;
         float floatValue3 = 1.0F;
         if (!(entityPlayerSP.inventory.getCurrentItem().getItem() instanceof ItemBow)) {
            floatValue3 = 0.4F;
         }

         double doubleValue7 = -MathHelper.eS((float)Math.toRadians(floatValue)) * MathHelper.cos((float)Math.toRadians(floatValue2)) * floatValue3;
         double doubleValue8 = MathHelper.cos((float)Math.toRadians(floatValue)) * MathHelper.cos((float)Math.toRadians(floatValue2)) * floatValue3;
         double doubleValue9 = -MathHelper.eS((float)Math.toRadians(floatValue2)) * floatValue3;
         double doubleValue10 = Math.sqrt(doubleValue7 * doubleValue7 + doubleValue9 * doubleValue9 + doubleValue8 * doubleValue8);
         doubleValue7 /= doubleValue10;
         doubleValue9 /= doubleValue10;
         doubleValue8 /= doubleValue10;
         float floatValue4 = this.getProjectileVelocity(stack, minecraft.thePlayer);
         doubleValue7 *= floatValue4;
         doubleValue9 *= floatValue4;
         doubleValue8 *= floatValue4;
         double doubleValue11 = this.getGravity(entityPlayerSP.inventory.getCurrentItem().getItem());
         Vec3 vec = new Vec3(entityPlayerSP.posX, entityPlayerSP.posY + entityPlayerSP.getEyeHeight(), entityPlayerSP.posZ);
         float floatValue5 = 0.3F;
         Vector3d vector3d = null;
         MovingObjectPosition movingObjectPosition = null;
         boolean flag = false;
         boolean flag2 = false;
         VertexWriter vertexWriter = task.getState().getVertexWriter();
         int value = this.color.getValue();

         for (int value2 = 0; value2 < 1000; value2++) {
            vertexWriter.position3d(doubleValue4 - doubleValue, doubleValue5 - doubleValue2, doubleValue6 - doubleValue3).pushColor(value);
            task.getState().L(task.getState().getVertexCount() + 1);
            Vec3 vec2 = new Vec3(doubleValue4, doubleValue5, doubleValue6);
            movingObjectPosition = Minecraft.getMinecraft().theWorld.rayTraceBlocks(vec, vec2);
            if (movingObjectPosition != null) {
               vector3d = new Vector3d(doubleValue4, doubleValue5, doubleValue6);
               flag2 = true;
            }

            AxisAlignedBB box = new AxisAlignedBB(doubleValue4 - floatValue5, doubleValue5 - floatValue5, doubleValue6 - floatValue5, doubleValue4 + floatValue5, doubleValue5 + floatValue5, doubleValue6 + floatValue5)
               .addCoord(doubleValue7, doubleValue9, doubleValue8)
               .expand(1.0, 1.0, 1.0);
            int value3 = (int)Math.floor((box.minX - 2.0) / 16.0);
            int value4 = (int)Math.floor((box.maxX + 2.0) / 16.0);
            int value5 = (int)Math.floor((box.minZ - 2.0) / 16.0);
            int value6 = (int)Math.floor((box.maxZ + 2.0) / 16.0);
            ArrayList list = new ArrayList();

            for (int value7 = value3; value7 <= value4; value7++) {
               for (int value8 = value5; value8 <= value6; value8++) {
                  minecraft.theWorld.getChunkFromChunkCoords(value7, value8).getEntitiesWithinAABBForEntity(minecraft.thePlayer, box, list, null);
               }
            }

            for (Entity entity : (Iterable<Entity>)list) {
               if (entity.canBeCollidedWith() && entity != minecraft.thePlayer) {
                  AxisAlignedBB box2 = entity.getEntityBoundingBox().expand(floatValue5, floatValue5, floatValue5);
                  MovingObjectPosition movingObjectPosition2 = box2.calculateIntercept(new Vec3(doubleValue4, doubleValue5, doubleValue6), new Vec3(doubleValue4 + doubleValue7, doubleValue5 + doubleValue9, doubleValue6 + doubleValue8));
                  if (movingObjectPosition2 != null && !(minecraft.thePlayer.getDistance(doubleValue4, doubleValue5, doubleValue6) < 3.0)) {
                     movingObjectPosition = movingObjectPosition2;
                     flag = true;
                     flag2 = true;
                     vector3d = new Vector3d(doubleValue4, doubleValue5, doubleValue6);
                     break;
                  }
               }
            }

            doubleValue4 += doubleValue7;
            doubleValue5 += doubleValue9;
            doubleValue6 += doubleValue8;
            doubleValue7 *= 0.99;
            doubleValue9 *= 0.99;
            doubleValue8 *= 0.99;
            doubleValue9 -= doubleValue11;
            if (flag || flag2) {
               break;
            }
         }

         if (vector3d != null) {
            vertexWriter = task2.getState().getVertexWriter();
            float floatValue6 = (float)(vector3d.x - doubleValue);
            float floatValue7 = (float)(vector3d.y - doubleValue2);
            float floatValue8 = (float)(vector3d.z - doubleValue3);
            float floatValue9 = 0.4F;
            Vector3d vector3d2 = new Vector3d(floatValue6 - floatValue9, floatValue7, floatValue8 - floatValue9);
            Vector3d vector3d3 = new Vector3d(floatValue6 - floatValue9, floatValue7, floatValue8 + floatValue9);
            Vector3d vector3d4 = new Vector3d(floatValue6 + floatValue9, floatValue7, floatValue8 + floatValue9);
            Vector3d vector3d5 = new Vector3d(floatValue6 + floatValue9, floatValue7, floatValue8 - floatValue9);
            float floatValue10 = 0.2F;
            Vector3d vector3d6 = new Vector3d(floatValue6 - floatValue10, floatValue7, floatValue8 - floatValue10);
            Vector3d vector3d7 = new Vector3d(floatValue6 - floatValue10, floatValue7, floatValue8 + floatValue10);
            Vector3d vector3d8 = new Vector3d(floatValue6 + floatValue10, floatValue7, floatValue8 + floatValue10);
            Vector3d vector3d9 = new Vector3d(floatValue6 + floatValue10, floatValue7, floatValue8 - floatValue10);
            if (movingObjectPosition != null) {
               Vector3d vector3d10 = new Vector3d(floatValue6, floatValue7, floatValue8);
               switch (movingObjectPosition.sideHit.getAxis()) {
                  case X:
                     vector3d2 = this.rotateAroundAxis(vector3d2, vector3d10, 90.0F, new Vector3d(0.0, 0.0, 1.0));
                     vector3d3 = this.rotateAroundAxis(vector3d3, vector3d10, 90.0F, new Vector3d(0.0, 0.0, 1.0));
                     vector3d4 = this.rotateAroundAxis(vector3d4, vector3d10, 90.0F, new Vector3d(0.0, 0.0, 1.0));
                     vector3d5 = this.rotateAroundAxis(vector3d5, vector3d10, 90.0F, new Vector3d(0.0, 0.0, 1.0));
                     vector3d6 = this.rotateAroundAxis(vector3d6, vector3d10, 90.0F, new Vector3d(0.0, 0.0, 1.0));
                     vector3d7 = this.rotateAroundAxis(vector3d7, vector3d10, 90.0F, new Vector3d(0.0, 0.0, 1.0));
                     vector3d8 = this.rotateAroundAxis(vector3d8, vector3d10, 90.0F, new Vector3d(0.0, 0.0, 1.0));
                     vector3d9 = this.rotateAroundAxis(vector3d9, vector3d10, 90.0F, new Vector3d(0.0, 0.0, 1.0));
                     break;
                  case Z:
                     vector3d2 = this.rotateAroundAxis(vector3d2, vector3d10, 90.0F, new Vector3d(1.0, 0.0, 0.0));
                     vector3d3 = this.rotateAroundAxis(vector3d3, vector3d10, 90.0F, new Vector3d(1.0, 0.0, 0.0));
                     vector3d4 = this.rotateAroundAxis(vector3d4, vector3d10, 90.0F, new Vector3d(1.0, 0.0, 0.0));
                     vector3d5 = this.rotateAroundAxis(vector3d5, vector3d10, 90.0F, new Vector3d(1.0, 0.0, 0.0));
                     vector3d6 = this.rotateAroundAxis(vector3d6, vector3d10, 90.0F, new Vector3d(1.0, 0.0, 0.0));
                     vector3d7 = this.rotateAroundAxis(vector3d7, vector3d10, 90.0F, new Vector3d(1.0, 0.0, 0.0));
                     vector3d8 = this.rotateAroundAxis(vector3d8, vector3d10, 90.0F, new Vector3d(1.0, 0.0, 0.0));
                     vector3d9 = this.rotateAroundAxis(vector3d9, vector3d10, 90.0F, new Vector3d(1.0, 0.0, 0.0));
               }
            }

            vertexWriter.position3d(vector3d2.x, vector3d2.y, vector3d2.z).pushColor(value);
            vertexWriter.position3d(vector3d3.x, vector3d3.y, vector3d3.z).pushColor(value);
            vertexWriter.position3d(vector3d4.x, vector3d4.y, vector3d4.z).pushColor(value);
            vertexWriter.position3d(vector3d5.x, vector3d5.y, vector3d5.z).pushColor(value);
            vertexWriter.position3d(vector3d2.x, vector3d2.y, vector3d2.z).pushColor(value);
            vertexWriter.position3d(vector3d6.x, vector3d6.y, vector3d6.z).pushColor(value);
            vertexWriter.position3d(vector3d7.x, vector3d7.y, vector3d7.z).pushColor(value);
            vertexWriter.position3d(vector3d8.x, vector3d8.y, vector3d8.z).pushColor(value);
            vertexWriter.position3d(vector3d9.x, vector3d9.y, vector3d9.z).pushColor(value);
            vertexWriter.position3d(vector3d6.x, vector3d6.y, vector3d6.z).pushColor(value);
            vertexWriter.position3d(vector3d2.x, vector3d2.y, vector3d2.z).pushColor(value);
            vertexWriter.position3d(vector3d3.x, vector3d3.y, vector3d3.z).pushColor(value);
            vertexWriter.position3d(vector3d7.x, vector3d7.y, vector3d7.z).pushColor(value);
            vertexWriter.position3d(vector3d8.x, vector3d8.y, vector3d8.z).pushColor(value);
            vertexWriter.position3d(vector3d4.x, vector3d4.y, vector3d4.z).pushColor(value);
            vertexWriter.position3d(vector3d5.x, vector3d5.y, vector3d5.z).pushColor(value);
            vertexWriter.position3d(vector3d9.x, vector3d9.y, vector3d9.z).pushColor(value);
            task2.getState().L(task2.getState().getVertexCount() + 17);
         }

         task.render();
         task2.render();
         GL11.glDisable(2848);
      }
   }

   private float getProjectileVelocity(ItemStack stack, EntityPlayer player) {
      if (stack.getItem() instanceof ItemBow) {
         int value = player.getItemInUseCount();
         int value2 = Items.bow.getMaxItemUseDuration(stack) - value;
         float floatValue = ItemBow.gc(value2);
         return 3.0F * floatValue;
      } else if (stack.getItem() instanceof ItemSnowball || stack.getItem() instanceof ItemEnderPearl || stack.getItem() instanceof ItemEgg) {
         return 1.5F;
      } else if (stack.getItem() instanceof ItemExpBottle) {
         return 0.7F;
      } else {
         return stack.getItem() instanceof ItemPotion ? 0.5F : 0.0F;
      }
   }

   private double getGravity(Item item) {
      return item instanceof ItemBow ? 0.05F : 0.03;
   }

   private boolean isProjectile(Item item) {
      if (item instanceof ItemBow && minecraft.thePlayer.getItemInUseCount() == 0) {
         return false;
      } else if (item instanceof ItemPotion && !ItemPotion.isSplash(minecraft.thePlayer.getCurrentEquippedItem().alz())) {
         return false;
      } else {
         return item instanceof ItemBow && !minecraft.thePlayer.inventory.hasItem(Items.arrow)
            ? false
            : item instanceof ItemBow
               || item instanceof ItemSnowball
               || item instanceof ItemEgg
               || item instanceof ItemEnderPearl
               || item instanceof ItemPotion
               || item instanceof ItemExpBottle;
      }
   }

   private Vector3d rotateAroundAxis(Vector3d vector3d, Vector3d vector3d2, float floatValue, Vector3d vector3d3) {
      double doubleValue = Math.toRadians(floatValue);
      double doubleValue2 = vector3d.x - vector3d2.x;
      double doubleValue3 = vector3d.y - vector3d2.y;
      double doubleValue4 = vector3d.z - vector3d2.z;
      double doubleValue5 = vector3d3.y * doubleValue4 - vector3d3.z * doubleValue3;
      double doubleValue6 = vector3d3.z * doubleValue2 - vector3d3.x * doubleValue4;
      double doubleValue7 = vector3d3.x * doubleValue3 - vector3d3.y * doubleValue2;
      double doubleValue8 = vector3d3.x * doubleValue2 + vector3d3.y * doubleValue3 + vector3d3.z * doubleValue4;
      double doubleValue9 = doubleValue2 * Math.cos(doubleValue) + doubleValue5 * Math.sin(doubleValue) + doubleValue8 * (1.0 - Math.cos(doubleValue)) * vector3d3.x;
      double doubleValue10 = doubleValue3 * Math.cos(doubleValue) + doubleValue6 * Math.sin(doubleValue) + doubleValue8 * (1.0 - Math.cos(doubleValue)) * vector3d3.y;
      double doubleValue11 = doubleValue4 * Math.cos(doubleValue) + doubleValue7 * Math.sin(doubleValue) + doubleValue8 * (1.0 - Math.cos(doubleValue)) * vector3d3.z;
      doubleValue9 += vector3d2.x;
      doubleValue10 += vector3d2.y;
      doubleValue11 += vector3d2.z;
      return new Vector3d(doubleValue9, doubleValue10, doubleValue11);
   }
}
