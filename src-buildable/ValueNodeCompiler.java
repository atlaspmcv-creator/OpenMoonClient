import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Map;

public class ValueNodeCompiler extends NodeCompiler {
   @Override
   public <T> void compile(T object, AttributeNode attributeNode, Field field, Class<?> clazz, Class<?> clazz2, Map<Class<? extends AttributeNode>, NodeCompiler> map, Map<Class<?>, Class<? extends TypeAdapter<?>>> map2) throws Exception {
      ValueNode valueNode = (ValueNode)attributeNode;
      TypeAdapter typeAdapter = this.createTypeAdapter(clazz, map2);
      if (typeAdapter != null) {
         field.set(object, typeAdapter.parse(valueNode.value()));
      }
   }

   @Override
   public <T> void compile(
      T object, AttributeNode attributeNode, Field field, Class<?> clazz, Class<?> clazz2, Map<Class<? extends AttributeNode>, NodeCompiler> map, Map<Class<?>, Class<? extends TypeAdapter<?>>> map2, ArrayList list
   ) throws Exception {
      ValueNode valueNode = (ValueNode)attributeNode;
      TypeAdapter typeAdapter = this.createTypeAdapter(clazz2, map2);
      if (typeAdapter != null) {
         list.add(typeAdapter.parse(valueNode.value()));
      }
   }

   private TypeAdapter<?> createTypeAdapter(Class<?> clazz, Map<Class<?>, Class<? extends TypeAdapter<?>>> map) throws Exception {
      Class clazz2 = (Class)map.get(clazz);
      return clazz2 == null ? null : (TypeAdapter)clazz2.getDeclaredConstructor().newInstance();
   }
}
