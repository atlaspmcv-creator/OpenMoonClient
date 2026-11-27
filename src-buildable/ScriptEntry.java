import com.google.gson.annotations.SerializedName;
import lombok.Generated;

public class ScriptEntry {
   @SerializedName("name")
   private String name;
   @SerializedName("scriptPath")
   private String scriptPath;

   @Generated
   public String name() {
      return this.name;
   }

   @Generated
   public String getScriptPath() {
      return this.scriptPath;
   }

   @Generated
   public ScriptEntry setName(String text) {
      this.name = text;
      return this;
   }

   @Generated
   public ScriptEntry setScriptPath(String text) {
      this.scriptPath = text;
      return this;
   }

   @Generated
   public ScriptEntry() {
   }

   @Generated
   public ScriptEntry(String text, String text2) {
      this.name = text;
      this.scriptPath = text2;
   }
}
