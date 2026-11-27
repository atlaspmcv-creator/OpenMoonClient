public class PropertyDefaultFastFancyOff extends Property {
   public static final String[] bpd = new String[]{"default", "fast", "fancy", "off"};
   public static final String[] bpe = new String[]{"Default", "Fast", "Fancy", "OFF"};

   public PropertyDefaultFastFancyOff(String text, String text2, int value) {
      super(text, bpd, text2, bpe, value);
   }

   public boolean isDefault() {
      return this.getValue() == 0;
   }

   public boolean isFast() {
      return this.getValue() == 1;
   }

   public boolean isFancy() {
      return this.getValue() == 2;
   }

   public boolean isOff() {
      return this.getValue() == 3;
   }

   @Override
   public boolean setPropertyValue(String text) {
      if (OptiFineConfig.equals(text, "none")) {
         text = "off";
      }

      return super.setPropertyValue(text);
   }
}
