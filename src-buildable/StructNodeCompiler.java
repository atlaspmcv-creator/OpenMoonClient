import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Map;

public class StructNodeCompiler extends NodeCompiler {
   @Override
   public <T> void compile(T object, AttributeNode attributeNode, Field field, Class<?> clazz, Class<?> clazz2, Map<Class<? extends AttributeNode>, NodeCompiler> map, Map<Class<?>, Class<? extends TypeAdapter<?>>> map2) throws Exception {
      StructNode structNode = (StructNode)attributeNode;
      Object object2 = clazz2.getDeclaredConstructor().newInstance();

      try {
         Field field2 = clazz2.getDeclaredField("_name");
         field2.set(object2, structNode.name());
      } catch (Exception exception) {
         exception.printStackTrace();
      }

      for (AttributeNode attributeNode2 : structNode.flow()) {
         AssignmentNode assignmentNode = (AssignmentNode)attributeNode2;
         String text = assignmentNode.name();
         Field field3 = clazz2.getDeclaredField(text);
         Class clazz3 = field3.getType();
         if (!field3.canAccess(object2)) {
            field3.setAccessible(true);
         }

         Class<EnumTypeAdapter> clazz4 = clazz3.isEnum() ? EnumTypeAdapter.class : (Class)map2.get(clazz3);
         if (clazz4 != null) {
            if (clazz4 == EnumTypeAdapter.class) {
               field3.set(object2, ((EnumTypeAdapter)clazz4.getDeclaredConstructors()[0].newInstance(clazz3)).parse(assignmentNode.value()));
            } else {
               field3.set(object2, clazz4.getDeclaredConstructor().newInstance().parse(assignmentNode.value()));
            }
         }
      }
   }

   @Override
   public <T> void compile(
      T object, AttributeNode attributeNode, Field field, Class<?> clazz, Class<?> clazz2, Map<Class<? extends AttributeNode>, NodeCompiler> map, Map<Class<?>, Class<? extends TypeAdapter<?>>> map2, ArrayList list
   ) throws Exception {
      StructNode structNode = (StructNode)attributeNode;
      Object object2 = clazz2.getDeclaredConstructor().newInstance();

      try {
         Field field2 = clazz2.getDeclaredField("_name");
         if (!field2.canAccess(object2)) {
            field2.setAccessible(true);
         }

         field2.set(object2, structNode.name());
      } catch (Exception exception) {
         exception.printStackTrace();
      }

      for (AttributeNode attributeNode2 : structNode.flow()) {
         AssignmentNode assignmentNode = (AssignmentNode)attributeNode2;
         String text = assignmentNode.name();
         Field field3 = clazz2.getDeclaredField(text);
         Class clazz3 = field3.getType();
         if (!field3.canAccess(object2)) {
            field3.setAccessible(true);
         }

         Class<EnumTypeAdapter> clazz4 = clazz3.isEnum() ? EnumTypeAdapter.class : (Class)map2.get(clazz3);
         if (clazz4 != null) {
            if (clazz4 == EnumTypeAdapter.class) {
               field3.set(object2, ((EnumTypeAdapter)clazz4.getDeclaredConstructors()[0].newInstance(clazz3)).parse(assignmentNode.value()));
            } else {
               field3.set(object2, clazz4.getDeclaredConstructor().newInstance().parse(assignmentNode.value()));
            }
         }
      }

      list.add(object2);
   }
}
