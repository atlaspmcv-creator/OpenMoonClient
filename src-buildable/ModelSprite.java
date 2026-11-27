import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.util.MathHelper;
import org.lwjgl.opengl.GL11;

public class ModelSprite {
   private ModelRenderer modelRenderer = null;
   private int textureOffsetX = 0;
   private int textureOffsetY = 0;
   private float posX = 0.0F;
   private float posY = 0.0F;
   private float posZ = 0.0F;
   private int sizeX = 0;
   private int sizeY = 0;
   private int sizeZ = 0;
   private float sizeAdd = 0.0F;
   private float minU = 0.0F;
   private float minV = 0.0F;
   private float maxU = 0.0F;
   private float maxV = 0.0F;

   public ModelSprite(ModelRenderer modelRenderer2, int value, int value2, float floatValue, float floatValue2, float floatValue3, int value3, int value4, int value5, float floatValue4) {
      this.modelRenderer = modelRenderer2;
      this.textureOffsetX = value;
      this.textureOffsetY = value2;
      this.posX = floatValue;
      this.posY = floatValue2;
      this.posZ = floatValue3;
      this.sizeX = value3;
      this.sizeY = value4;
      this.sizeZ = value5;
      this.sizeAdd = floatValue4;
      this.minU = value / modelRenderer2.textureWidth;
      this.minV = value2 / modelRenderer2.textureHeight;
      this.maxU = (value + value3) / modelRenderer2.textureWidth;
      this.maxV = (value2 + value4) / modelRenderer2.textureHeight;
   }

   public void render(Tessellator tessellator, float floatValue) {
      GlStateManager.translate(this.posX * floatValue, this.posY * floatValue, this.posZ * floatValue);
      float floatValue2 = this.minU;
      float floatValue3 = this.maxU;
      float floatValue4 = this.minV;
      float floatValue5 = this.maxV;
      if (this.modelRenderer.mirror) {
         floatValue2 = this.maxU;
         floatValue3 = this.minU;
      }

      if (this.modelRenderer.mirrorV) {
         floatValue4 = this.maxV;
         floatValue5 = this.minV;
      }

      renderItemIn2D(tessellator, floatValue2, floatValue4, floatValue3, floatValue5, this.sizeX, this.sizeY, floatValue * this.sizeZ, this.modelRenderer.textureWidth, this.modelRenderer.textureHeight);
      GlStateManager.translate(-this.posX * floatValue, -this.posY * floatValue, -this.posZ * floatValue);
   }

   public static void renderItemIn2D(Tessellator tessellator, float floatValue, float floatValue2, float floatValue3, float floatValue4, int value, int value2, float floatValue5, float floatValue6, float floatValue7) {
      if (floatValue5 < 6.25E-4F) {
         floatValue5 = 6.25E-4F;
      }

      float floatValue8 = floatValue3 - floatValue;
      float floatValue9 = floatValue4 - floatValue2;
      double doubleValue = MathHelper.abs(floatValue8) * (floatValue6 / 16.0F);
      double doubleValue2 = MathHelper.abs(floatValue9) * (floatValue7 / 16.0F);
      WorldRenderer worldRenderer = tessellator.getWorldRenderer();
      GL11.glNormal3f(0.0F, 0.0F, -1.0F);
      worldRenderer.begin(7, DefaultVertexFormats.aqF);
      worldRenderer.pos(0.0, doubleValue2, 0.0).tex(floatValue, floatValue4).endVertex();
      worldRenderer.pos(doubleValue, doubleValue2, 0.0).tex(floatValue3, floatValue4).endVertex();
      worldRenderer.pos(doubleValue, 0.0, 0.0).tex(floatValue3, floatValue2).endVertex();
      worldRenderer.pos(0.0, 0.0, 0.0).tex(floatValue, floatValue2).endVertex();
      tessellator.draw();
      GL11.glNormal3f(0.0F, 0.0F, 1.0F);
      worldRenderer.begin(7, DefaultVertexFormats.aqF);
      worldRenderer.pos(0.0, 0.0, floatValue5).tex(floatValue, floatValue2).endVertex();
      worldRenderer.pos(doubleValue, 0.0, floatValue5).tex(floatValue3, floatValue2).endVertex();
      worldRenderer.pos(doubleValue, doubleValue2, floatValue5).tex(floatValue3, floatValue4).endVertex();
      worldRenderer.pos(0.0, doubleValue2, floatValue5).tex(floatValue, floatValue4).endVertex();
      tessellator.draw();
      float floatValue10 = 0.5F * floatValue8 / value;
      float floatValue11 = 0.5F * floatValue9 / value2;
      GL11.glNormal3f(-1.0F, 0.0F, 0.0F);
      worldRenderer.begin(7, DefaultVertexFormats.aqF);

      for (int value3 = 0; value3 < value; value3++) {
         float floatValue12 = (float)value3 / value;
         float floatValue13 = floatValue + floatValue8 * floatValue12 + floatValue10;
         worldRenderer.pos(floatValue12 * doubleValue, doubleValue2, floatValue5).tex(floatValue13, floatValue4).endVertex();
         worldRenderer.pos(floatValue12 * doubleValue, doubleValue2, 0.0).tex(floatValue13, floatValue4).endVertex();
         worldRenderer.pos(floatValue12 * doubleValue, 0.0, 0.0).tex(floatValue13, floatValue2).endVertex();
         worldRenderer.pos(floatValue12 * doubleValue, 0.0, floatValue5).tex(floatValue13, floatValue2).endVertex();
      }

      tessellator.draw();
      GL11.glNormal3f(1.0F, 0.0F, 0.0F);
      worldRenderer.begin(7, DefaultVertexFormats.aqF);

      for (int value4 = 0; value4 < value; value4++) {
         float floatValue14 = (float)value4 / value;
         float floatValue15 = floatValue + floatValue8 * floatValue14 + floatValue10;
         float floatValue16 = floatValue14 + 1.0F / value;
         worldRenderer.pos(floatValue16 * doubleValue, 0.0, floatValue5).tex(floatValue15, floatValue2).endVertex();
         worldRenderer.pos(floatValue16 * doubleValue, 0.0, 0.0).tex(floatValue15, floatValue2).endVertex();
         worldRenderer.pos(floatValue16 * doubleValue, doubleValue2, 0.0).tex(floatValue15, floatValue4).endVertex();
         worldRenderer.pos(floatValue16 * doubleValue, doubleValue2, floatValue5).tex(floatValue15, floatValue4).endVertex();
      }

      tessellator.draw();
      GL11.glNormal3f(0.0F, 1.0F, 0.0F);
      worldRenderer.begin(7, DefaultVertexFormats.aqF);

      for (int value5 = 0; value5 < value2; value5++) {
         float floatValue17 = (float)value5 / value2;
         float floatValue18 = floatValue2 + floatValue9 * floatValue17 + floatValue11;
         float floatValue19 = floatValue17 + 1.0F / value2;
         worldRenderer.pos(0.0, floatValue19 * doubleValue2, floatValue5).tex(floatValue, floatValue18).endVertex();
         worldRenderer.pos(doubleValue, floatValue19 * doubleValue2, floatValue5).tex(floatValue3, floatValue18).endVertex();
         worldRenderer.pos(doubleValue, floatValue19 * doubleValue2, 0.0).tex(floatValue3, floatValue18).endVertex();
         worldRenderer.pos(0.0, floatValue19 * doubleValue2, 0.0).tex(floatValue, floatValue18).endVertex();
      }

      tessellator.draw();
      GL11.glNormal3f(0.0F, -1.0F, 0.0F);
      worldRenderer.begin(7, DefaultVertexFormats.aqF);

      for (int value6 = 0; value6 < value2; value6++) {
         float floatValue20 = (float)value6 / value2;
         float floatValue21 = floatValue2 + floatValue9 * floatValue20 + floatValue11;
         worldRenderer.pos(doubleValue, floatValue20 * doubleValue2, floatValue5).tex(floatValue3, floatValue21).endVertex();
         worldRenderer.pos(0.0, floatValue20 * doubleValue2, floatValue5).tex(floatValue, floatValue21).endVertex();
         worldRenderer.pos(0.0, floatValue20 * doubleValue2, 0.0).tex(floatValue, floatValue21).endVertex();
         worldRenderer.pos(doubleValue, floatValue20 * doubleValue2, 0.0).tex(floatValue3, floatValue21).endVertex();
      }

      tessellator.draw();
   }
}
