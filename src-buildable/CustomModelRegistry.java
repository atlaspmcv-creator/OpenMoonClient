import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;

public class CustomModelRegistry {
   private static final Map<String, ModelAdapter> mapModelAdapters = makeMapModelAdapters();

   private static Map<String, ModelAdapter> makeMapModelAdapters() {
      LinkedHashMap linkedHashMap = new LinkedHashMap();
      addModelAdapter(linkedHashMap, new ModelAdapterArmorStand());
      addModelAdapter(linkedHashMap, new ModelAdapterBat());
      addModelAdapter(linkedHashMap, new ModelAdapterBlaze());
      addModelAdapter(linkedHashMap, new ModelAdapterBoat());
      addModelAdapter(linkedHashMap, new ModelAdapterCaveSpider());
      addModelAdapter(linkedHashMap, new ModelAdapterChicken());
      addModelAdapter(linkedHashMap, new ModelAdapterCow());
      addModelAdapter(linkedHashMap, new ModelAdapterCreeper());
      addModelAdapter(linkedHashMap, new ModelAdapterDragon());
      addModelAdapter(linkedHashMap, new ModelAdapterEnderCrystal());
      addModelAdapter(linkedHashMap, new ModelAdapterEnderman());
      addModelAdapter(linkedHashMap, new ModelAdapterEndermite());
      addModelAdapter(linkedHashMap, new ModelAdapterGhast());
      addModelAdapter(linkedHashMap, new ModelAdapterGuardian());
      addModelAdapter(linkedHashMap, new ModelAdapterHorse());
      addModelAdapter(linkedHashMap, new ModelAdapterIronGolem());
      addModelAdapter(linkedHashMap, new ModelAdapterLeadKnot());
      addModelAdapter(linkedHashMap, new ModelAdapterMagmaCube());
      addModelAdapter(linkedHashMap, new ModelAdapterMinecart());
      addModelAdapter(linkedHashMap, new ModelAdapterMinecartTnt());
      addModelAdapter(linkedHashMap, new ModelAdapterMinecartMobSpawner());
      addModelAdapter(linkedHashMap, new ModelAdapterMooshroom());
      addModelAdapter(linkedHashMap, new ModelAdapterOcelot());
      addModelAdapter(linkedHashMap, new ModelAdapterPig());
      addModelAdapter(linkedHashMap, new ModelAdapterPigZombie());
      addModelAdapter(linkedHashMap, new ModelAdapterRabbit());
      addModelAdapter(linkedHashMap, new ModelAdapterSheep());
      addModelAdapter(linkedHashMap, new ModelAdapterSilverfish());
      addModelAdapter(linkedHashMap, new ModelAdapterSkeleton());
      addModelAdapter(linkedHashMap, new ModelAdapterSlime());
      addModelAdapter(linkedHashMap, new ModelAdapterSnowman());
      addModelAdapter(linkedHashMap, new ModelAdapterSpider());
      addModelAdapter(linkedHashMap, new ModelAdapterSquid());
      addModelAdapter(linkedHashMap, new ModelAdapterVillager());
      addModelAdapter(linkedHashMap, new ModelAdapterWitch());
      addModelAdapter(linkedHashMap, new ModelAdapterWither());
      addModelAdapter(linkedHashMap, new ModelAdapterWitherSkull());
      addModelAdapter(linkedHashMap, new ModelAdapterWolf());
      addModelAdapter(linkedHashMap, new ModelAdapterZombie());
      addModelAdapter(linkedHashMap, new ModelAdapterSheepWool());
      addModelAdapter(linkedHashMap, new ModelAdapterBanner());
      addModelAdapter(linkedHashMap, new ModelAdapterBook());
      addModelAdapter(linkedHashMap, new ModelAdapterChest());
      addModelAdapter(linkedHashMap, new ModelAdapterChestLarge());
      addModelAdapter(linkedHashMap, new ModelAdapterEnderChest());
      addModelAdapter(linkedHashMap, new ModelAdapterHeadHumanoid());
      addModelAdapter(linkedHashMap, new ModelAdapterHeadSkeleton());
      addModelAdapter(linkedHashMap, new ModelAdapterSign());
      return linkedHashMap;
   }

   private static void addModelAdapter(Map<String, ModelAdapter> map, ModelAdapter modelAdapter) {
      addModelAdapter(map, modelAdapter, modelAdapter.getName());
      String[] textArray = modelAdapter.getAliases();
      if (textArray != null) {
         for (String text : textArray) {
            addModelAdapter(map, modelAdapter, text);
         }
      }

      ModelBase modelBase = modelAdapter.makeModel();
      String[] textArray2 = modelAdapter.getModelRendererNames();

      for (String text2 : textArray2) {
         ModelRenderer modelRenderer = modelAdapter.getModelRenderer(modelBase, text2);
         if (modelRenderer == null) {
            OptiFineConfig.warn("Model renderer not found, model: " + modelAdapter.getName() + ", name: " + text2);
         }
      }
   }

   private static void addModelAdapter(Map<String, ModelAdapter> map, ModelAdapter modelAdapter, String text) {
      if (map.containsKey(text)) {
         OptiFineConfig.warn("Model adapter already registered for id: " + text + ", class: " + modelAdapter.getEntityClass().getName());
      }

      map.put(text, modelAdapter);
   }

   public static ModelAdapter getModelAdapter(String text) {
      return mapModelAdapters.get(text);
   }

   public static String[] getModelNames() {
      Set set = mapModelAdapters.keySet();
      return (String[])set.toArray(new String[0]);
   }
}
