public abstract class Font {
   private static final float IT = 0.5F;

   public abstract void a(RenderTask task, String text, float floatValue, float floatValue2, float floatValue3, int value, boolean flag, boolean flag2, float floatValue4);

   public void b(RenderTask task, String text, float floatValue, float floatValue2, float floatValue3, int value) {
      this.a(task, text, floatValue, floatValue2, floatValue3, value, true, true, 0.0F);
   }

   public void a(RenderTask task, String text, float floatValue, float floatValue2, float floatValue3, int value, boolean flag) {
      this.a(task, text, floatValue, floatValue2, floatValue3, value, flag, false, 0.0F);
   }

   public void c(RenderTask task, String text, float floatValue, float floatValue2, float floatValue3, int value) {
      this.a(task, text, floatValue, floatValue2, floatValue3, value, true, false, 0.0F);
   }

   public void a(RenderTask task, String text, float floatValue, float floatValue2, float floatValue3, int value) {
      this.a(task, text, floatValue, floatValue2 - 0.5F, floatValue3 - 0.5F, java.awt.Color.BLACK.getRGB(), false);
      this.a(task, text, floatValue, floatValue2 + 0.5F, floatValue3 + 0.5F, java.awt.Color.BLACK.getRGB(), false);
      this.a(task, text, floatValue, floatValue2 + 0.5F, floatValue3 - 0.5F, java.awt.Color.BLACK.getRGB(), false);
      this.a(task, text, floatValue, floatValue2 - 0.5F, floatValue3 + 0.5F, java.awt.Color.BLACK.getRGB(), false);
      this.a(task, text, floatValue, floatValue2, floatValue3 - 0.5F, java.awt.Color.BLACK.getRGB(), false);
      this.a(task, text, floatValue, floatValue2, floatValue3 + 0.5F, java.awt.Color.BLACK.getRGB(), false);
      this.a(task, text, floatValue, floatValue2 - 0.5F, floatValue3, java.awt.Color.BLACK.getRGB(), false);
      this.a(task, text, floatValue, floatValue2 + 0.5F, floatValue3, java.awt.Color.BLACK.getRGB(), false);
      this.a(task, text, floatValue, floatValue2, floatValue3, value, true);
   }

   public abstract void wC();

   public abstract float a(String text, float floatValue);

   public abstract float b(String text, float floatValue);

   public abstract float M(float floatValue);

   public String a(String text, int value, float floatValue, boolean flag) {
      StringBuilder stringBuilder = new StringBuilder();
      float floatValue2 = 0.0F;
      int value2 = flag ? text.length() - 1 : 0;
      int value3 = flag ? -1 : 1;
      boolean flag2 = false;
      boolean flag3 = false;

      for (int value4 = value2; value4 >= 0 && value4 < text.length() && floatValue2 < value; value4 += value3) {
         char character = text.charAt(value4);
         float floatValue3 = this.a(character + "", floatValue);
         if (flag2) {
            flag2 = false;
            if (character == 'l' || character == 'L') {
               flag3 = true;
            } else if (character == 'r' || character == 'R') {
               flag3 = false;
            }
         } else if (floatValue3 < 0.0F) {
            flag2 = true;
         } else {
            floatValue2 += floatValue3;
            if (flag3) {
               floatValue2++;
            }
         }

         if (floatValue2 > value) {
            break;
         }

         if (flag) {
            stringBuilder.insert(0, character);
         } else {
            stringBuilder.append(character);
         }
      }

      return stringBuilder.toString();
   }
}
