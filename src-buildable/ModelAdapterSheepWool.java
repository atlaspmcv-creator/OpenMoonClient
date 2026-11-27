import java.util.Iterator;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelSheep1;
import net.minecraft.client.model.ModelSheep2;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.RenderSheep;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import net.minecraft.client.renderer.entity.layers.LayerSheepWool;
import net.minecraft.entity.passive.EntitySheep;

public class ModelAdapterSheepWool extends ModelAdapterQuadruped {
   public ModelAdapterSheepWool() {
      super(EntitySheep.class, "sheep_wool", 0.7F);
   }

   @Override
   public ModelBase makeModel() {
      return new ModelSheep1();
   }

   @Override
   public IEntityRenderer makeEntityRender(ModelBase modelBase, float floatValue) {
      RenderManager renderManager = Minecraft.getMinecraft().getRenderManager();
      Render render = renderManager.getSkinMap().get(EntitySheep.class);
      if (render instanceof RenderSheep renderSheep) {
         if (render.Vk() == null) {
            new RenderSheep(renderManager, new ModelSheep2(), 0.7F);
         }

         List list = renderSheep.VH();
         Iterator iterator = list.iterator();

         while (iterator.hasNext()) {
            LayerRenderer layerRenderer = (LayerRenderer)iterator.next();
            if (layerRenderer instanceof LayerSheepWool) {
               iterator.remove();
            }
         }

         LayerSheepWool layerSheepWool = new LayerSheepWool(renderSheep);
         layerSheepWool.sheepModel = (ModelSheep1)modelBase;
         renderSheep.addLayer(layerSheepWool);
         return renderSheep;
      } else {
         OptiFineConfig.warn("Not a RenderSheep: " + render);
         return null;
      }
   }
}
