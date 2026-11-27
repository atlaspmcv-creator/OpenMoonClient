public class PropertyDefaultTrueFalse extends Property {
   public static final String[] bpf = new String[]{"default", "true", "false"};
   public static final String[] bpg = new String[]{"Default", "ON", "OFF"};

   public PropertyDefaultTrueFalse(String text, String text2, int value) {
      super(text, bpf, text2, bpg, value);
   }

   @Override
   public String getUserValue() {
      return this.isDefault() ? Lang.getDefault() : (this.isTrue() ? Lang.getOn() : (this.isFalse() ? Lang.getOff() : super.getUserValue()));
   }

   public boolean isDefault() {
      return this.getValue() == 0;
   }

   public boolean isTrue() {
      return this.getValue() == 1;
   }

   public boolean isFalse() {
      return this.getValue() == 2;
   }
}
