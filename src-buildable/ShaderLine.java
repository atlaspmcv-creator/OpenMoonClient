import org.lwjgl.util.vector.m;

public class ShaderLine {
   private final int bpk;
   private final String bpl;
   private final String bpm;
   private final String bpn;
   public static final int bpo = 1;
   public static final int bpp = 2;
   public static final int bpq = 3;
   public static final int bpr = 4;
   public static final int bps = 5;
   public static final int bpt = 6;
   public static final int bpu = 7;
   public static final int bpv = 8;

   public ShaderLine(int value, String text, String text2, String text3) {
      this.bpk = value;
      this.bpl = text;
      this.bpm = text2;
      this.bpn = text3;
   }

   public int api() {
      return this.bpk;
   }

   public String getName() {
      return this.bpl;
   }

   public String getValue() {
      return this.bpm;
   }

   public boolean isUniform() {
      return this.bpk == 1;
   }

   public boolean isUniform(String text) {
      return this.isUniform() && text.equals(this.bpl);
   }

   public boolean isAttribute() {
      return this.bpk == 2;
   }

   public boolean isAttribute(String text) {
      return this.isAttribute() && text.equals(this.bpl);
   }

   public boolean isProperty() {
      return this.bpk == 6;
   }

   public boolean isConstInt() {
      return this.bpk == 3;
   }

   public boolean isConstFloat() {
      return this.bpk == 4;
   }

   public boolean isConstBool() {
      return this.bpk == 5;
   }

   public boolean isExtension() {
      return this.bpk == 7;
   }

   public boolean isConstVec4() {
      return this.bpk == 8;
   }

   public boolean isProperty(String text) {
      return this.isProperty() && text.equals(this.bpl);
   }

   public boolean isProperty(String text, String text2) {
      return this.isProperty(text) && text2.equals(this.bpm);
   }

   public boolean isConstInt(String text) {
      return this.isConstInt() && text.equals(this.bpl);
   }

   public boolean isConstIntSuffix(String text) {
      return this.isConstInt() && this.bpl.endsWith(text);
   }

   public boolean isConstFloat(String text) {
      return this.isConstFloat() && text.equals(this.bpl);
   }

   public boolean isConstBool(String text) {
      return this.isConstBool() && text.equals(this.bpl);
   }

   public boolean isExtension(String text) {
      return this.isExtension() && text.equals(this.bpl);
   }

   public boolean isConstBoolSuffix(String text) {
      return this.isConstBool() && this.bpl.endsWith(text);
   }

   public boolean isConstBoolSuffix(String text, boolean flag) {
      return this.isConstBoolSuffix(text) && this.getValueBool() == flag;
   }

   public boolean isConstBool(String text, String text2) {
      return this.isConstBool(text) || this.isConstBool(text2);
   }

   public boolean isConstBool(String text, String text2, String text3) {
      return this.isConstBool(text) || this.isConstBool(text2) || this.isConstBool(text3);
   }

   public boolean isConstBool(String text, boolean flag) {
      return this.isConstBool(text) && this.getValueBool() == flag;
   }

   public boolean isConstBool(String text, String text2, boolean flag) {
      return this.isConstBool(text, text2) && this.getValueBool() == flag;
   }

   public boolean isConstBool(String text, String text2, String text3, boolean flag) {
      return this.isConstBool(text, text2, text3) && this.getValueBool() == flag;
   }

   public boolean isConstVec4Suffix(String text) {
      return this.isConstVec4() && this.bpl.endsWith(text);
   }

   public int getValueInt() {
      try {
         return Integer.parseInt(this.bpm);
      } catch (NumberFormatException numberFormatException) {
         throw new NumberFormatException("Invalid integer: " + this.bpm + ", line: " + this.bpn);
      }
   }

   public float getValueFloat() {
      try {
         return Float.parseFloat(this.bpm);
      } catch (NumberFormatException numberFormatException) {
         throw new NumberFormatException("Invalid float: " + this.bpm + ", line: " + this.bpn);
      }
   }

   public m getValueVec4() {
      if (this.bpm == null) {
         return null;
      }

      String text = this.bpm.trim();
      text = StrUtils.removePrefix(text, "vec4");
      text = StrUtils.trim(text, " ()");
      String[] textArray = OptiFineConfig.z(text, ", ");
      if (textArray.length != 4) {
         return null;
      }

      float[] floatValueArray = new float[4];

      for (int value = 0; value < textArray.length; value++) {
         String text2 = textArray[value];
         text2 = StrUtils.removeSuffix(text2, new String[]{"F", "UnknownErrorReason"});
         float floatValue = OptiFineConfig.parseFloat(text2, Float.MAX_VALUE);
         if (floatValue == Float.MAX_VALUE) {
            return null;
         }

         floatValueArray[value] = floatValue;
      }

      return new m(floatValueArray[0], floatValueArray[1], floatValueArray[2], floatValueArray[3]);
   }

   public boolean getValueBool() {
      String text = this.bpm.toLowerCase();
      if (!text.equals("true") && !text.equals("false")) {
         throw new RuntimeException("Invalid boolean: " + this.bpm + ", line: " + this.bpn);
      } else {
         return Boolean.parseBoolean(this.bpm);
      }
   }
}
