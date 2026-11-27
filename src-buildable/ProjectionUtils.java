import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.ActiveRenderInfo;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.Vec3;
import org.lwjgl.util.glu.c;
import org.lwjgl.util.vector.m;

public class ProjectionUtils {
   public static m getScreenBounds(Vec3 vec) {
      RenderManager renderManager = Minecraft.getMinecraft().getRenderManager();
      m m = null;
      vec = projectToScreen((float)(vec.xCoord - renderManager.Vu()), (float)(vec.yCoord - renderManager.Vv()), (float)(vec.zCoord - renderManager.Vw()));
      if (vec != null && vec.zCoord >= 0.0 && vec.zCoord <= 1.0) {
         m = new m((float)vec.xCoord, (float)vec.yCoord, (float)vec.zCoord, (float)vec.yCoord);
         m.x = (float)Math.min(vec.xCoord, m.x);
         m.y = (float)Math.min(vec.yCoord, m.y);
         m.z = (float)Math.max(vec.xCoord, m.z);
         m.yG = (float)Math.max(vec.yCoord, m.yG);
      }

      return m;
   }

   public static boolean project(float floatValue, float floatValue2, float floatValue3, double[] doubleValueArray) {
      if (!c.a(floatValue, floatValue2, floatValue3, ActiveRenderInfo.ajY, ActiveRenderInfo.ajZ, ActiveRenderInfo.VIEWPORT, ActiveRenderInfo.aka)) {
         return false;
      }

      ScaledResolution scaledResolution = ScaledResolutionManager.getScaledResolution();
      float floatValue4 = OptiFineConfig.axp() ? (float)Shaders.bhg / Minecraft.getMinecraft().displayWidth : 1.0F;
      doubleValueArray[0] = ActiveRenderInfo.aka.get(0) / scaledResolution.getScaleFactor() / floatValue4;
      doubleValueArray[1] = scaledResolution.getScaledHeight() - ActiveRenderInfo.aka.get(1) / scaledResolution.getScaleFactor() / floatValue4;
      doubleValueArray[2] = ActiveRenderInfo.aka.get(2);
      return true;
   }

   public static Vec3 projectToScreen(float floatValue, float floatValue2, float floatValue3) {
      ScaledResolution scaledResolution = ScaledResolutionManager.getScaledResolution();
      float floatValue4 = OptiFineConfig.axp() ? (float)Shaders.bhg / Minecraft.getMinecraft().displayWidth : 1.0F;
      return c.a(floatValue, floatValue2, floatValue3, ActiveRenderInfo.ajY, ActiveRenderInfo.ajZ, ActiveRenderInfo.VIEWPORT, ActiveRenderInfo.aka)
         ? new Vec3(
            ActiveRenderInfo.aka.get(0) / scaledResolution.getScaleFactor() / floatValue4,
            scaledResolution.getScaledHeight() - ActiveRenderInfo.aka.get(1) / scaledResolution.getScaleFactor() / floatValue4,
            ActiveRenderInfo.aka.get(2)
         )
         : null;
   }
}
