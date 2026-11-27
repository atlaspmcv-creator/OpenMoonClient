import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Map;

public class ArrayNodeCompiler extends NodeCompiler {
   @Override
   public <T> void compile(T object, AttributeNode attributeNode, Field field, Class<?> clazz, Class<?> clazz2, Map<Class<? extends AttributeNode>, NodeCompiler> map, Map<Class<?>, Class<? extends TypeAdapter<?>>> map2) throws Exception {
      ArrayNode arrayNode = (ArrayNode)attributeNode;
      ArrayList list = new ArrayList();

      for (AttributeNode attributeNode2 : arrayNode.flow()) {
         Class clazz3 = attributeNode2.getClass();
         NodeCompiler nodeCompiler = (NodeCompiler)map.get(clazz3);
         if (nodeCompiler != null) {
            nodeCompiler.compile(object, attributeNode2, field, clazz, clazz2, map, map2, list);
         }
      }

      if (clazz2.isPrimitive()) {
         String text = clazz2.getTypeName();
         switch (text) {
            case "int":
               field.set(object, PrimitiveArrayConverter.toIntArray(list));
               break;
            case "float":
               field.set(object, PrimitiveArrayConverter.toFloatArray(list));
               break;
            case "double":
               field.set(object, PrimitiveArrayConverter.toDoubleArray(list));
               break;
            case "byte":
               field.set(object, PrimitiveArrayConverter.toByteArray(list));
               break;
            case "short":
               field.set(object, PrimitiveArrayConverter.toShortArray(list));
               break;
            case "long":
               field.set(object, PrimitiveArrayConverter.toLongArray(list));
         }
      } else {
         field.set(object, clazz.isArray() ? list.toArray((T[])((Object[])Array.newInstance(clazz.getComponentType(), list.size()))) : list);
      }
   }

   @Override
   public <T> void compile(
      T object, AttributeNode attributeNode, Field field, Class<?> clazz, Class<?> clazz2, Map<Class<? extends AttributeNode>, NodeCompiler> map, Map<Class<?>, Class<? extends TypeAdapter<?>>> map2, ArrayList list
   ) {
   }
}
