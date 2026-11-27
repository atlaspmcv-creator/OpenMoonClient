import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Map;

public abstract class NodeCompiler {
   public abstract <T> void compile(
      T object, AttributeNode attributeNode, Field field, Class<?> clazz, Class<?> clazz2, Map<Class<? extends AttributeNode>, NodeCompiler> map, Map<Class<?>, Class<? extends TypeAdapter<?>>> map2
   ) throws Exception;

   public abstract <T> void compile(
      T object, AttributeNode attributeNode, Field field, Class<?> clazz, Class<?> clazz2, Map<Class<? extends AttributeNode>, NodeCompiler> map, Map<Class<?>, Class<? extends TypeAdapter<?>>> map2, ArrayList list
   ) throws Exception;
}
