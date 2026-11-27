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
   public List<Module> xS() {
      return this.KL;
   }

   @Generated
   public String name() {
      return this.KM;
   }

   @Generated
   public String xT() {
      return this.KN;
   }

   @Generated
   public boolean pG() {
      return this.enabled;
   }

   @Generated
   public String xU() {
      return this.error;
   }

   @Generated
   public Script aW(String text) {
      this.KN = text;
      return this;
   }

   @Generated
   public Script aj(boolean flag) {
      this.enabled = flag;
      return this;
   }

   @Generated
   public Script aX(String text) {
      this.error = text;
      return this;
   }

   @Generated
   public Script(String text) {
      this.KM = text;
   }
}
