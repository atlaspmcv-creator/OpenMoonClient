import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import org.lwjgl.opengl.GL11C;
import org.lwjgl.opengl.g;
import org.lwjgl.util.vector.m;

public class Esp2DRenderer extends EspElementRenderer {
   private final List<Esp2DElement> elements = new ArrayList<>();
   private RenderTask rectangleTask;
   private RenderTask msdfTask;
   private RenderTask gradientTask;
   private RenderTask textureTask;
   private StorageEsp storageEsp;

   public Esp2DRenderer(ESP eSP, StorageEsp storageEsp2) {
      super(eSP);
      this.storageEsp = storageEsp2;
      this.createElements();
   }

   @Override
   public void render() {
      if (this.getEsp().isEnabled() && this.getEsp().lI().getValue() && this.getEsp().lK().getValue()) {
         BitmapFont bitmapFont = MoonClient.getInstance().getBitmapFonts().getDefaultFont();
         Gui.drawRect(0, 0, 0, 0, 0);
         minecraft.getTextureManager().f(TextureMap.locationBlocksTexture);
         minecraft.getTextureManager().getTexture(TextureMap.locationBlocksTexture).setBlurMipmap(false, false);
         minecraft.entityRenderer.setupOverlayRendering();
         RenderHelper.enableGUIStandardItemLighting();
         GlStateManager.enableDepth();
         GlStateManager.enableRescaleNormal();
         GlStateManager.LH();
         GlStateManager.alphaFunc(516, 0.1F);
         GlStateManager.RH();
         GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
         GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
         GlStateManager.scale(0.5F, 0.5F, 1.0F);

         for (Entity entity : minecraft.theWorld.loadedEntityList) {
            m m = entity.acw();
            if (m != null && this.isTarget(entity) && FrustumUtils.isEntityVisible(entity)) {
               float floatValue = m.x;
               float floatValue2 = m.y;
               float floatValue3 = m.z;
               float floatValue4 = m.yG;
               float floatValue5 = floatValue3 - floatValue;
               float floatValue6 = floatValue4 - floatValue2;
               if (entity instanceof EntityPlayer player && player.getHeldItem() != null) {
                  ItemStack stack = player.getHeldItem();
                  float floatValue7 = (floatValue + floatValue5 / 2.0F - 4.0F) * 2.0F;
                  float floatValue8 = (floatValue2 + floatValue6 + 2.0F + (this.getEsp().lJ().getValue() ? bitmapFont.height() + 2.0F : 0.0F)) * 2.0F
                     + (this.getEsp().lD().getValue() ? 2.5F : 0.0F);
                  this.renderItem(stack, floatValue7 + 1.0F, floatValue8 + 1.0F, Integer.MIN_VALUE);
                  this.renderItem(stack, floatValue7, floatValue8, this.getEsp().lL().getValue());
               }
            }
         }

         GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
         GlStateManager.scale(2.0F, 2.0F, 1.0F);
         GlStateManager.Rz();
         GlStateManager.disableRescaleNormal();
         GlStateManager.disableLighting();
         RenderHelper.disableStandardItemLighting();
         minecraft.getTextureManager().getTexture(TextureMap.locationBlocksTexture).restoreLastBlurMipmap();
         GlStateManager.bindTexture(0);
      }

      GlStateManager.RH();
      if (this.rectangleTask != null) {
         this.rectangleTask.render();
      }

      if (this.msdfTask != null) {
         this.msdfTask.render();
      }

      if (this.gradientTask != null) {
         this.gradientTask.render();
      }

      if (this.textureTask != null) {
         this.textureTask.render();
      }
   }

   @Override
   public void buildRenderTasks() {
      Font font = MoonClient.getInstance().getMsdfFonts().a(FontType.VERDANA);
      BitmapFont bitmapFont = MoonClient.getInstance().getBitmapFonts().getDefaultFont();
      if (this.rectangleTask != null) {
         this.rectangleTask.tg().rV();
      }

      if (this.msdfTask != null) {
         this.msdfTask.tg().rV();
      }

      if (this.gradientTask != null) {
         this.gradientTask.tg().rV();
      }

      if (this.textureTask != null) {
         this.textureTask.tg().rV();
      }

      this.rectangleTask = RenderTask.tf().b(ShaderType.RECTANGLE).tj().tl().tm();
      this.gradientTask = RenderTask.tf().b(ShaderType.GRADIENT).tj().tl().tm();
      this.msdfTask = RenderTask.tf().b(ShaderType.MSDF).b(font).tj().tl().tm();
      this.textureTask = RenderTask.tf().b(ShaderType.TEXTURE).a(bitmapFont).tj().tl().tm();
      if (this.getEsp().isEnabled() && this.getEsp().ll().getValue()) {
         for (Entity entity : minecraft.theWorld.loadedEntityList) {
            if (this.isTarget(entity) && FrustumUtils.isEntityVisible(entity) && entity.acw() != null) {
               for (Esp2DElement esp2DElement : this.elements) {
                  if (esp2DElement.shouldRender(entity)) {
                     esp2DElement.setRectTask(this.rectangleTask);
                     esp2DElement.setBoldTextTask(this.msdfTask);
                     esp2DElement.setRoundedRectTask(this.gradientTask);
                     esp2DElement.setTextTask(this.textureTask);
                     esp2DElement.render(entity);
                  }
               }
            }
         }
      }

      if (this.storageEsp.isEnabled() && this.storageEsp.ll().getValue()) {
         for (TileEntity tileEntity : minecraft.theWorld.loadedTileEntityList) {
            if (tileEntity.acw() != null && FrustumUtils.isBoundingBoxVisible(tileEntity.getRenderBoundingBox())) {
               for (Esp2DElement esp2DElement2 : this.elements) {
                  if (esp2DElement2 instanceof Esp2DBox esp2DBox) {
                     esp2DElement2.setRectTask(this.rectangleTask);
                     esp2DElement2.setBoldTextTask(this.msdfTask);
                     esp2DElement2.setRoundedRectTask(this.gradientTask);
                     esp2DElement2.setTextTask(this.textureTask);
                     esp2DBox.renderTileEntity(tileEntity);
                  }
               }
            }
         }
      }
   }

   @Override
   public void clearRenderTasks() {
   }

   @Override
   public boolean isVisible() {
      return true;
   }

   private int getRefreshRate() {
      return g.awX().aTa();
   }

   private void renderItem(ItemStack stack, float floatValue, float floatValue2, int value) {
      GlStateManager.colorMask(false, false, false, true);
      minecraft.getRenderItem().b(stack, floatValue, floatValue2);
      GlStateManager.colorMask(true, true, true, true);
      GL11C.glDepthFunc(516);
      Render2DUtils.drawRect(floatValue - 25.0F, floatValue2 - 25.0F, 50.0F, 50.0F, value);
      GL11C.glDepthFunc(515);
   }

   private void createElements() {
      this.elements.add(new Esp2DBox(this.getEsp(), this.storageEsp));
      this.elements.add(new Esp2DHealthBar(this.getEsp()));
      this.elements.add(new Esp2DArmorBar(this.getEsp()));
      this.elements.add(new Esp2DIndicators(this.getEsp()));
      this.elements.add(new EspNametagRenderer(this.getEsp()));
      this.elements.add(new Esp2DItemName(this.getEsp()));
   }
}
