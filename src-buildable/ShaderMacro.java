public class ShaderMacro {
   private final String bpw;
   private final String bpx;

   public ShaderMacro(String text, String text2) {
      this.bpw = text;
      this.bpx = text2;
   }

   public String getName() {
      return this.bpw;
   }

   public String getValue() {
      return this.bpx;
   }

   public String getSourceLine() {
      return "#define " + this.bpw + " " + this.bpx;
   }

   @Override
   public String toString() {
      return this.getSourceLine();
   }
}
