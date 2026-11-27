import java.nio.ByteBuffer;
import java.util.List;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraft.client.renderer.vertex.VertexFormatElement;
import org.lwjgl.opengl.GL11;

public class WorldVertexBufferUploader {
   public void drawWorldRenderer(WorldRenderer worldRenderer) {
      if (worldRenderer.TD() > 0) {
         if (worldRenderer.TE() == 7 && OptiFineConfig.isQuadsToTriangles()) {
            worldRenderer.TM();
         }

         VertexFormat vertexFormat = worldRenderer.getVertexFormat();
         int value = vertexFormat.getNextOffset();
         ByteBuffer byteBuffer = worldRenderer.getByteBuffer();
         List list = vertexFormat.getElements();

         for (int value2 = 0; value2 < list.size(); value2++) {
            VertexFormatElement vertexFormatElement = (VertexFormatElement)list.get(value2);
            VertexFormatElement.EnumUsage enumUsage = vertexFormatElement.getUsage();
            int value3 = vertexFormatElement.getType().getGlConstant();
            int value4 = vertexFormatElement.getIndex();
            byteBuffer.position(vertexFormat.getOffset(value2));
            switch (enumUsage) {
               case POSITION:
                  GL11.glVertexPointer(vertexFormatElement.getElementCount(), value3, value, byteBuffer);
                  GL11.glEnableClientState(32884);
                  break;
               case UV:
                  OpenGlHelper.setClientActiveTexture(OpenGlHelper.alB + value4);
                  GL11.glTexCoordPointer(vertexFormatElement.getElementCount(), value3, value, byteBuffer);
                  GL11.glEnableClientState(32888);
                  OpenGlHelper.setClientActiveTexture(OpenGlHelper.alB);
                  break;
               case COLOR:
                  GL11.glColorPointer(vertexFormatElement.getElementCount(), value3, value, byteBuffer);
                  GL11.glEnableClientState(32886);
                  break;
               case NORMAL:
                  GL11.glNormalPointer(value3, value, byteBuffer);
                  GL11.glEnableClientState(32885);
            }
         }

         if (worldRenderer.isColorDisabled()) {
            worldRenderer.TG();
         } else if (OptiFineConfig.axp()) {
            SVertexBuilder.drawArrays(worldRenderer.TE(), 0, worldRenderer.TD(), worldRenderer);
         } else {
            GL11.glDrawArrays(worldRenderer.TE(), 0, worldRenderer.TD());
         }

         int value5 = 0;

         for (int value6 = list.size(); value5 < value6; value5++) {
            VertexFormatElement vertexFormatElement2 = (VertexFormatElement)list.get(value5);
            VertexFormatElement.EnumUsage enumUsage2 = vertexFormatElement2.getUsage();
            int value7 = vertexFormatElement2.getIndex();
            switch (enumUsage2) {
               case POSITION:
                  GL11.glDisableClientState(32884);
                  break;
               case UV:
                  OpenGlHelper.setClientActiveTexture(OpenGlHelper.alB + value7);
                  GL11.glDisableClientState(32888);
                  OpenGlHelper.setClientActiveTexture(OpenGlHelper.alB);
                  break;
               case COLOR:
                  GL11.glDisableClientState(32886);
                  GlStateManager.resetColor();
                  break;
               case NORMAL:
                  GL11.glDisableClientState(32885);
            }
         }
      }

      worldRenderer.reset();
   }
}
