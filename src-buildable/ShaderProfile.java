import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

public class ShaderProfile {
   private String name = null;
   private final Map<String, String> mapOptionValues = new LinkedHashMap<>();
   private final Set<String> disabledPrograms = new LinkedHashSet<>();

   public ShaderProfile(String text) {
      this.name = text;
   }

   public String getName() {
      return this.name;
   }

   public void addOptionValue(String text, String text2) {
      this.mapOptionValues.put(text, text2);
   }

   public void addOptionValues(ShaderProfile shaderProfile) {
      if (shaderProfile != null) {
         this.mapOptionValues.putAll(shaderProfile.mapOptionValues);
      }
   }

   public void applyOptionValues(ShaderOption[] shaderOptionArray) {
      for (ShaderOption shaderOption : shaderOptionArray) {
         String text = shaderOption.getName();
         String text2 = this.mapOptionValues.get(text);
         if (text2 != null) {
            shaderOption.setValue(text2);
         }
      }
   }

   public String[] getOptions() {
      Set set = this.mapOptionValues.keySet();
      return (String[])set.toArray(new String[0]);
   }

   public String getValue(String text) {
      return this.mapOptionValues.get(text);
   }

   public void addDisabledProgram(String text) {
      this.disabledPrograms.add(text);
   }

   public void removeDisabledProgram(String text) {
      this.disabledPrograms.remove(text);
   }

   public Collection<String> getDisabledPrograms() {
      return new LinkedHashSet<>(this.disabledPrograms);
   }

   public void addDisabledPrograms(Collection<String> collection) {
      this.disabledPrograms.addAll(collection);
   }

   public boolean isProgramDisabled(String text) {
      return this.disabledPrograms.contains(text);
   }
}
