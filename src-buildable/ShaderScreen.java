public class ShaderScreen {
   private final String bph;
   private final ShaderOption[] bpi;
   private final int bpj;

   public ShaderScreen(String text, ShaderOption[] shaderOptionArray, int value) {
      this.bph = text;
      this.bpi = shaderOptionArray;
      this.bpj = value;
   }

   public String getName() {
      return this.bph;
   }

   public ShaderOption[] getOptions() {
      return this.bpi;
   }

   public int getColumns() {
      return this.bpj;
   }
}
