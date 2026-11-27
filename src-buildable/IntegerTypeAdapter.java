public class IntegerTypeAdapter implements TypeAdapter<Integer> {
   public Integer parse(String text) {
      return Integer.parseInt(text.trim().replace(" ", ""));
   }
}
