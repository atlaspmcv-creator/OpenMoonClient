import com.google.gson.annotations.SerializedName;
import java.util.List;
import lombok.Generated;

public class ScriptStore {
   @SerializedName("scripts")
   private List<ScriptEntry> scripts;

   @Generated
   public List<ScriptEntry> yj() {
      return this.scripts;
   }

   @Generated
   public ScriptStore g(List<ScriptEntry> list) {
      this.scripts = list;
      return this;
   }

   @Generated
   public ScriptStore() {
   }

   @Generated
   public ScriptStore(List<ScriptEntry> list) {
      this.scripts = list;
   }
}
