import java.util.ArrayList;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;

public abstract class ModelAdapter {
   private final Class entityClass;
   private final String name;
   private final float shadowSize;
   private String[] aliases;

   public ModelAdapter(Class clazz, String text, float floatValue) {
      this.entityClass = clazz;
      this.name = text;
      this.shadowSize = floatValue;
   }

   public ModelAdapter(Class clazz, String text, float floatValue, String[] textArray) {
      this.entityClass = clazz;
      this.name = text;
      this.shadowSize = floatValue;
      this.aliases = textArray;
   }

   public Class getEntityClass() {
      return this.entityClass;
   }

   public String getName() {
      return this.name;
   }

   public String[] getAliases() {
      return this.aliases;
   }

   public float getShadowSize() {
      return this.shadowSize;
   }

   public abstract ModelBase makeModel();

   public abstract ModelRenderer getModelRenderer(ModelBase modelBase, String text);

   public abstract String[] getModelRendererNames();

   public abstract IEntityRenderer makeEntityRender(ModelBase modelBase, float floatValue);

   public ModelRenderer[] getModelRenderers(ModelBase modelBase) {
      String[] textArray = this.getModelRendererNames();
      ArrayList list = new ArrayList();

      for (String text : textArray) {
         ModelRenderer modelRenderer = this.getModelRenderer(modelBase, text);
         if (modelRenderer != null) {
            list.add(modelRenderer);
         }
      }

      return (ModelRenderer[])list.toArray(new ModelRenderer[0]);
   }
}
