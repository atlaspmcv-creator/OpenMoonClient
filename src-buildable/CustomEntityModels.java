import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.tileentity.TileEntityRendererDispatcher;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.util.ResourceLocation;

public class CustomEntityModels {
   private static boolean active = false;
   private static Map<Class, Render> originalEntityRenderMap = null;
   private static Map<Class, TileEntitySpecialRenderer> originalTileEntityRenderMap = null;

   public static void update() {
      Map map = getEntityRenderMap();
      Map map2 = getTileEntityRenderMap();
      if (map == null) {
         OptiFineConfig.warn("Entity render map not found, custom entity models are DISABLED.");
      } else if (map2 == null) {
         OptiFineConfig.warn("Tile entity render map not found, custom entity models are DISABLED.");
      } else {
         active = false;
         map.clear();
         map2.clear();
         map.putAll(originalEntityRenderMap);
         map2.putAll(originalTileEntityRenderMap);
         if (OptiFineConfig.isCustomEntityModels()) {
            ResourceLocation[] locationArray = getModelLocations();

            for (ResourceLocation location : locationArray) {
               OptiFineConfig.dbg("CustomEntityModel: " + location.getResourcePath());
               IEntityRenderer iEntityRenderer = parseEntityRender(location);
               if (iEntityRenderer != null) {
                  Class clazz = iEntityRenderer.getEntityClass();
                  if (clazz != null) {
                     if (iEntityRenderer instanceof Render) {
                        map.put(clazz, (Render)iEntityRenderer);
                     } else if (iEntityRenderer instanceof TileEntitySpecialRenderer) {
                        map2.put(clazz, (TileEntitySpecialRenderer)iEntityRenderer);
                     } else {
                        OptiFineConfig.warn("Unknown renderer type: " + iEntityRenderer.getClass().getName());
                     }

                     active = true;
                  }
               }
            }
         }
      }
   }

   private static Map<Class, Render> getEntityRenderMap() {
      RenderManager renderManager = Minecraft.getMinecraft().getRenderManager();
      Map map = renderManager.getSkinMap();
      if (map == null) {
         return null;
      }

      if (originalEntityRenderMap == null) {
         originalEntityRenderMap = new HashMap<>(map);
      }

      return map;
   }

   private static Map<Class, TileEntitySpecialRenderer> getTileEntityRenderMap() {
      Map map = TileEntityRendererDispatcher.instance.mapSpecialRenderers;
      if (originalTileEntityRenderMap == null) {
         originalTileEntityRenderMap = new HashMap<>(map);
      }

      return map;
   }

   private static ResourceLocation[] getModelLocations() {
      String text = "optifine/cem/";
      String text2 = ".jem";
      ArrayList list = new ArrayList();
      String[] textArray = CustomModelRegistry.getModelNames();

      for (String text3 : textArray) {
         String text4 = text + text3 + text2;
         ResourceLocation location = new ResourceLocation(text4);
         if (OptiFineConfig.hasResource(location)) {
            list.add(location);
         }
      }

      return (ResourceLocation[])list.toArray(new ResourceLocation[0]);
   }

   private static IEntityRenderer parseEntityRender(ResourceLocation location) {
      try {
         JsonObject jsonObject = CustomEntityModelParser.loadJson(location);
         return parseEntityRender(jsonObject, location.getResourcePath());
      } catch (IOException | JsonParseException exception) {
         OptiFineConfig.error(exception.getClass().getName() + ": " + exception.getMessage());
         return null;
      } catch (Exception exception2) {
         exception2.printStackTrace();
         return null;
      }
   }

   private static IEntityRenderer parseEntityRender(JsonObject jsonObject, String text) {
      CustomEntityRenderer customEntityRenderer = CustomEntityModelParser.parseEntityRender(jsonObject, text);
      String text2 = customEntityRenderer.getName();
      ModelAdapter modelAdapter = CustomModelRegistry.getModelAdapter(text2);
      checkNull(modelAdapter, "Entity not found: " + text2);
      Class clazz = modelAdapter.getEntityClass();
      checkNull(clazz, "Entity class not found: " + text2);
      IEntityRenderer iEntityRenderer = makeEntityRender(modelAdapter, customEntityRenderer);
      if (iEntityRenderer == null) {
         return null;
      }

      iEntityRenderer.setEntityClass(clazz);
      return iEntityRenderer;
   }

   private static IEntityRenderer makeEntityRender(ModelAdapter modelAdapter, CustomEntityRenderer customEntityRenderer) {
      ResourceLocation location = customEntityRenderer.getTextureLocation();
      CustomModelRenderer[] customModelRendererArray = customEntityRenderer.getCustomModelRenderers();
      float floatValue = customEntityRenderer.getShadowSize();
      if (floatValue < 0.0F) {
         floatValue = modelAdapter.getShadowSize();
      }

      ModelBase modelBase = modelAdapter.makeModel();
      if (modelBase == null) {
         return null;
      }

      ModelResolver modelResolver = new ModelResolver(modelAdapter, modelBase, customModelRendererArray);
      if (!modifyModel(modelAdapter, modelBase, customModelRendererArray, modelResolver)) {
         return null;
      }

      IEntityRenderer iEntityRenderer = modelAdapter.makeEntityRender(modelBase, floatValue);
      if (iEntityRenderer == null) {
         throw new JsonParseException("Entity renderer is null, model: " + modelAdapter.getName() + ", adapter: " + modelAdapter.getClass().getName());
      }

      if (location != null) {
         iEntityRenderer.setLocationTextureCustom(location);
      }

      return iEntityRenderer;
   }

   private static boolean modifyModel(ModelAdapter modelAdapter, ModelBase modelBase, CustomModelRenderer[] customModelRendererArray, ModelResolver modelResolver) {
      for (CustomModelRenderer customModelRenderer : customModelRendererArray) {
         if (!modifyModel(modelAdapter, modelBase, customModelRenderer, modelResolver)) {
            return false;
         }
      }

      return true;
   }

   private static boolean modifyModel(ModelAdapter modelAdapter, ModelBase modelBase, CustomModelRenderer customModelRenderer, ModelResolver modelResolver) {
      String text = customModelRenderer.getModelPart();
      ModelRenderer modelRenderer = modelAdapter.getModelRenderer(modelBase, text);
      if (modelRenderer == null) {
         OptiFineConfig.warn("Model part not found: " + text + ", model: " + modelBase);
         return false;
      }

      if (!customModelRenderer.isAttach()) {
         if (modelRenderer.cubeList != null) {
            modelRenderer.cubeList.clear();
         }

         if (modelRenderer.spriteList != null) {
            modelRenderer.spriteList.clear();
         }

         if (modelRenderer.childModels != null) {
            ModelRenderer[] modelRendererArray = modelAdapter.getModelRenderers(modelBase);
            Set set = Collections.newSetFromMap(new IdentityHashMap());
            set.addAll(Arrays.asList(modelRendererArray));
            List list = modelRenderer.childModels;
            Iterator iterator = list.iterator();

            while (iterator.hasNext()) {
               ModelRenderer modelRenderer2 = (ModelRenderer)iterator.next();
               if (!set.contains(modelRenderer2)) {
                  iterator.remove();
               }
            }
         }
      }

      modelRenderer.addChild(customModelRenderer.getModelRenderer());
      ModelUpdater modelUpdater = customModelRenderer.getModelUpdater();
      if (modelUpdater != null) {
         modelResolver.setThisModelRenderer(customModelRenderer.getModelRenderer());
         modelResolver.setPartModelRenderer(modelRenderer);
         if (!modelUpdater.initialize(modelResolver)) {
            return false;
         }

         customModelRenderer.getModelRenderer().a(modelUpdater);
      }

      return true;
   }

   private static void checkNull(Object object, String text) {
      if (object == null) {
         throw new JsonParseException(text);
      }
   }

   public static boolean isActive() {
      return active;
   }
}
