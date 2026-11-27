import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GLAllocation;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.util.Vec3;
import org.lwjgl.opengl.GL11;

public class CloudRenderer {
   private final Minecraft minecraft;
   private boolean updated = false;
   private boolean renderFancy = false;
   int cloudTickCounter;
   private Vec3 cloudColor;
   float partialTicks;
   private boolean updateRenderFancy = false;
   private int updateCloudTickCounter = 0;
   private Vec3 bda = new Vec3(-1.0, -1.0, -1.0);
   private double bdb = 0.0;
   private double bdc = 0.0;
   private double bdd = 0.0;
   private int bde = -1;

   public CloudRenderer(Minecraft mc) {
      this.minecraft = mc;
      this.bde = GLAllocation.generateDisplayLists(1);
   }

   public void prepareToRender(boolean flag, int value, float floatValue, Vec3 vec) {
      this.renderFancy = flag;
      this.cloudTickCounter = value;
      this.partialTicks = floatValue;
      this.cloudColor = vec;
   }

   public boolean shouldUpdateGlList() {
      if (!this.updated) {
         return true;
      }

      if (this.renderFancy != this.updateRenderFancy) {
         return true;
      }

      if (this.cloudTickCounter >= this.updateCloudTickCounter + 20) {
         return true;
      }

      if (Math.abs(this.cloudColor.xCoord - this.bda.xCoord) > 0.003) {
         return true;
      }

      if (Math.abs(this.cloudColor.yCoord - this.bda.yCoord) > 0.003) {
         return true;
      }

      if (Math.abs(this.cloudColor.zCoord - this.bda.zCoord) > 0.003) {
         return true;
      }

      Entity entity = this.minecraft.getRenderViewEntity();
      boolean flag = this.bdc + entity.getEyeHeight() < 128.0 + this.minecraft.gameSettings.ofCloudsHeight * 128.0F;
      boolean flag2 = entity.prevPosY + entity.getEyeHeight() < 128.0 + this.minecraft.gameSettings.ofCloudsHeight * 128.0F;
      return flag2 != flag;
   }

   public void startUpdateGlList() {
      GL11.glNewList(this.bde, 4864);
   }

   public void endUpdateGlList() {
      GL11.glEndList();
      this.updateRenderFancy = this.renderFancy;
      this.updateCloudTickCounter = this.cloudTickCounter;
      this.bda = this.cloudColor;
      this.bdb = this.minecraft.getRenderViewEntity().prevPosX;
      this.bdc = this.minecraft.getRenderViewEntity().prevPosY;
      this.bdd = this.minecraft.getRenderViewEntity().prevPosZ;
      this.updated = true;
      GlStateManager.resetColor();
   }

   public void renderGlList() {
      Entity entity = this.minecraft.getRenderViewEntity();
      double doubleValue = entity.prevPosX + (entity.posX - entity.prevPosX) * this.partialTicks;
      double doubleValue2 = entity.prevPosY + (entity.posY - entity.prevPosY) * this.partialTicks;
      double doubleValue3 = entity.prevPosZ + (entity.posZ - entity.prevPosZ) * this.partialTicks;
      double doubleValue4 = this.cloudTickCounter - this.updateCloudTickCounter + this.partialTicks;
      float floatValue = (float)(doubleValue - this.bdb + doubleValue4 * 0.03);
      float floatValue2 = (float)(doubleValue2 - this.bdc);
      float floatValue3 = (float)(doubleValue3 - this.bdd);
      GlStateManager.pushMatrix();
      if (this.renderFancy) {
         GlStateManager.translate(-floatValue / 12.0F, -floatValue2, -floatValue3 / 12.0F);
      } else {
         GlStateManager.translate(-floatValue, -floatValue2, -floatValue3);
      }

      GlStateManager.di(this.bde);
      GlStateManager.popMatrix();
      GlStateManager.resetColor();
   }

   public void reset() {
      this.updated = false;
   }
}
