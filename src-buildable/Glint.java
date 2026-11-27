public class Glint extends Module {
   public final ColorSetting color = ColorSetting.builder("color").defaultValue("Color", -1).build();

   public Glint(String text, String text2, String text3, ModuleCategory moduleCategory) {
      super(text, text2, text3, moduleCategory);
   }
}
