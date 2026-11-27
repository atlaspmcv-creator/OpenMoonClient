import java.util.ArrayList;
import java.util.List;
import lombok.Generated;

public class Script {
   private final List<Module> KL = new ArrayList<>();
   private final String KM;
   private String KN;
   private boolean enabled;
   private String error;

   @Generated
   public List<Module> getModules() {
      return this.KL;
   }

   @Generated
   public String name() {
      return this.KM;
   }

   @Generated
   public String getSource() {
      return this.KN;
   }

   @Generated
   public boolean isEnabled() {
      return this.enabled;
   }

   @Generated
   public String getError() {
      return this.error;
   }

   @Generated
   public Script setSource(String text) {
      this.KN = text;
      return this;
   }

   @Generated
   public Script setEnabled(boolean flag) {
      this.enabled = flag;
      return this;
   }

   @Generated
   public Script setError(String text) {
      this.error = text;
      return this;
   }

   @Generated
   public Script(String text) {
      this.KM = text;
   }
}
