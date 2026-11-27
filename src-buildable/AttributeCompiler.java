import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import lombok.Generated;
import org.tinylog.Logger;
import org.tinylog.TaggedLogger;

public class AttributeCompiler<T> {
   private static final TaggedLogger ATTRIBUTE_LOGGER = Logger.tag("attributes/compiler");
   private static final Map<Class<? extends AttributeNode>, NodeCompiler> COMPILER_MAP = new HashMap<Class<? extends AttributeNode>, NodeCompiler>() {
      {
         this.put(ValueNode.class, new ValueNodeCompiler());
         this.put(ArrayNode.class, new ArrayNodeCompiler());
         this.put(StructNode.class, new StructNodeCompiler());
      }
   };
   private final Map<Class<?>, Class<? extends TypeAdapter<?>>> TRANSFORMER_MAP = new HashMap<Class<?>, Class<? extends TypeAdapter<?>>>() {
      {
         this.put(String.class, StringTypeAdapter.class);
         this.put(Integer.class, IntegerTypeAdapter.class);
         this.put(int.class, IntegerTypeAdapter.class);
      }
   };
   private final List<AttributeDefinition> controlFlow;
   private final Class<T> clazz;

   public T compile() throws Exception {
      try {
         Object object = this.clazz.getDeclaredConstructor().newInstance();

         for (AttributeDefinition attributeDefinition : this.controlFlow) {
            Field field = this.clazz.getDeclaredField(attributeDefinition.name());
            Class clazz2 = field.getType();
            Class clazz3 = clazz2.isArray() ? clazz2.getComponentType() : clazz2;
            if (!field.canAccess(object)) {
               field.setAccessible(true);
            }

            for (AttributeNode attributeNode : attributeDefinition.flow()) {
               Class clazz4 = attributeNode.getClass();
               NodeCompiler nodeCompiler = COMPILER_MAP.get(clazz4);
               if (nodeCompiler != null) {
                  nodeCompiler.compile(object, attributeNode, field, clazz2, clazz3, COMPILER_MAP, this.TRANSFORMER_MAP);
               }
            }
         }

         return (T)object;
      } catch (InstantiationException | IllegalAccessException | InvocationTargetException | NoSuchMethodException | NoSuchFieldException reflectiveOperationException) {
         ATTRIBUTE_LOGGER.error("Failed to compile attributes file {}", new Object[]{reflectiveOperationException});
         return null;
      }
   }

   @Generated
   public AttributeCompiler(List<AttributeDefinition> list, Class<T> clazz2) {
      this.controlFlow = list;
      this.clazz = clazz2;
   }
}
