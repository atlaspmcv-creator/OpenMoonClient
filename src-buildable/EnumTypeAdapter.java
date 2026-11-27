import lombok.Generated;

public class EnumTypeAdapter implements TypeAdapter<Enum<?>> {
   private final Class<? extends Enum<?>> clazz;

   public Enum<?> parse(String text) {
      String text2 = text.trim().replace(" ", "");

      for (Enum enumValue : this.clazz.getEnumConstants()) {
         if (enumValue.name().equals(text2)) {
            return enumValue;
         }
      }

      return null;
   }

   @Generated
   public EnumTypeAdapter(Class<? extends Enum<?>> clazz2) {
      this.clazz = clazz2;
   }
}
