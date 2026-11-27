import lombok.Generated;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.util.ChatAllowedCharacters;
import org.lwjgl.input.d;

public class TextField {
   private static final float YR = 7.5F;
   private static final float YS = 9.5F;
   private static final float YT = 7.0F;
   private final SmoothAnimation YU = new SmoothAnimation();
   private final SmoothAnimation YV = new SmoothAnimation();
   private float x;
   private float y;
   private float width;
   private float height;
   private String text = "";
   private String YW;
   private String pp;
   private int YX = 32;
   private boolean YY;
   private boolean YZ;
   private boolean Za;

   public TextField(String text2, String text3) {
      this.YW = text2;
      this.pp = text3;
   }

   public TextField g(float floatValue, float floatValue2, float floatValue3, float floatValue4) {
      this.x = floatValue;
      this.y = floatValue2;
      this.width = floatValue3;
      this.height = floatValue4;
      return this;
   }

   public void a(int value, int value2, int value3) {
      Font font = MoonClient.getInstance().getMsdfFonts().a(FontType.INTER_MEDIUM);
      Font font2 = MoonClient.getInstance().getMsdfFonts().a(FontType.MATERIAL_ICONS);
      this.YU.d(this.L(value, value2) ? 1.0F : 0.0F, 0.35F);
      this.YV.d(this.YY ? 1.0F : 0.0F, 0.35F);
      float floatValue = this.YV.Ey();
      float floatValue2 = this.y + this.height / 2.0F;
      RenderTask task = RenderTask.tf().b(ShaderType.ROUNDED_RECTANGLE).tm();
      RenderTask task2 = RenderTask.tf().b(ShaderType.OUTLINE_ROUNDED_RECTANGLE).tm();
      RenderTask task3 = RenderTask.tf().b(ShaderType.MSDF).b(font).tm();
      RenderTask task4 = RenderTask.tf().b(ShaderType.MSDF).b(font2).tm();
      int value4 = this.YZ ? -1750963 : GuiColors.d(-12763843, value3 | 0xFF000000, floatValue);
      task.a(RoundedRect.a(this.x, this.y, this.width, this.height, 5.0F, 1073741824));
      task.a(RoundedRect.a(this.x, this.y, this.width, this.height, 5.0F, GuiColors.a(-1, 0.04F * Math.max(this.YU.Ey(), floatValue))));
      task2.a(
         RoundedOutline.a(
            this.x - 0.5F, this.y - 0.5F, this.width + 1.0F, this.height + 1.0F, 5.0F, 0.25F + 0.25F * Math.max(floatValue, this.YZ ? 1.0F : 0.0F), value4
         )
      );
      float floatValue3 = this.x + 7.0F;
      if (this.pp != null && !this.pp.isEmpty()) {
         font2.c(task4, this.pp, 9.5F, floatValue3, TextUtil.a(font2, this.pp, 9.5F, floatValue2), GuiColors.d(-9539986, -1, floatValue));
         floatValue3 += font2.a(this.pp, 9.5F) + 4.0F;
      }

      boolean flag = this.Za && !this.text.isEmpty();
      float floatValue4 = flag ? this.height : 0.0F;
      float floatValue5 = this.x + this.width - floatValue3 - 7.0F - floatValue4;
      float floatValue6 = TextUtil.a(font, 7.5F, floatValue2);
      boolean flag2 = this.YY && System.currentTimeMillis() / 500L % 2L == 0L;
      if (this.text.isEmpty()) {
         if (this.YW != null) {
            font.c(task3, this.YW, 7.5F, floatValue3, floatValue6, -9539986);
         }

         if (flag2) {
            font.c(task3, "|", 7.5F, floatValue3 - 1.5F, floatValue6, -1);
         }
      } else {
         String text2 = font.a(this.text, (int)floatValue5, 7.5F, true);
         font.c(task3, text2, 7.5F, floatValue3, floatValue6, -1);
         if (flag2) {
            font.c(task3, "|", 7.5F, floatValue3 + font.a(text2, 7.5F) + 0.5F, floatValue6, -1);
         }
      }

      if (flag) {
         String text3 = "\ue5cd";
         boolean flag3 = this.M(value, value2);
         font2.c(task4, text3, 9.5F, this.x + this.width - 7.0F - font2.a(text3, 9.5F) + 1.0F, TextUtil.a(font2, text3, 9.5F, floatValue2), flag3 ? -1 : -9539986);
      }

      task.render();
      task2.render();
      task4.render();
      task3.render();
   }

   public boolean q(int value, int value2, int value3) {
      boolean flag = this.L(value, value2);
      if (flag && value3 == 0 && this.Za && !this.text.isEmpty() && this.M(value, value2)) {
         this.text = "";
      }

      this.aw(flag && value3 == 0);
      return flag;
   }

   public boolean e(char character, int value) {
      if (!this.YY) {
         return false;
      }

      this.YZ = false;
      if (value == 14) {
         if (GuiScreen.isCtrlKeyDown()) {
            this.text = "";
         } else if (!this.text.isEmpty()) {
            this.text = this.text.substring(0, this.text.length() - 1);
         }

         return true;
      } else if (GuiScreen.isKeyComboCtrlV(value)) {
         this.bZ(GuiScreen.getClipboardString());
         return true;
      } else if (ChatAllowedCharacters.isAllowedCharacter(character)) {
         this.bZ(String.valueOf(character));
         return true;
      } else {
         return false;
      }
   }

   public void bZ(String text2) {
      if (text2 != null) {
         String text3 = ChatAllowedCharacters.filterAllowedCharacters(text2.length() > 1 ? text2.trim() : text2);
         this.text = (this.text + text3).substring(0, Math.min(this.YX, (this.text + text3).length()));
      }
   }

   public void aw(boolean flag) {
      this.YY = flag;
      if (flag) {
         d.er(true);
      }
   }

   public boolean L(int value, int value2) {
      return value >= this.x && value <= this.x + this.width && value2 >= this.y && value2 <= this.y + this.height;
   }

   private boolean M(int value, int value2) {
      return value >= this.x + this.width - this.height && value <= this.x + this.width && value2 >= this.y && value2 <= this.y + this.height;
   }

   @Generated
   public SmoothAnimation AL() {
      return this.YU;
   }

   @Generated
   public SmoothAnimation DJ() {
      return this.YV;
   }

   @Generated
   public float x() {
      return this.x;
   }

   @Generated
   public float y() {
      return this.y;
   }

   @Generated
   public float width() {
      return this.width;
   }

   @Generated
   public float height() {
      return this.height;
   }

   @Generated
   public String text() {
      return this.text;
   }

   @Generated
   public String DK() {
      return this.YW;
   }

   @Generated
   public String icon() {
      return this.pp;
   }

   @Generated
   public int DL() {
      return this.YX;
   }

   @Generated
   public boolean DM() {
      return this.YY;
   }

   @Generated
   public boolean DN() {
      return this.YZ;
   }

   @Generated
   public boolean DO() {
      return this.Za;
   }

   @Generated
   public TextField cn(float floatValue) {
      this.x = floatValue;
      return this;
   }

   @Generated
   public TextField co(float floatValue) {
      this.y = floatValue;
      return this;
   }

   @Generated
   public TextField cp(float floatValue) {
      this.width = floatValue;
      return this;
   }

   @Generated
   public TextField cq(float floatValue) {
      this.height = floatValue;
      return this;
   }

   @Generated
   public TextField ca(String text2) {
      this.text = text2;
      return this;
   }

   @Generated
   public TextField cb(String text2) {
      this.YW = text2;
      return this;
   }

   @Generated
   public TextField cc(String text2) {
      this.pp = text2;
      return this;
   }

   @Generated
   public TextField aO(int value) {
      this.YX = value;
      return this;
   }

   @Generated
   public TextField ax(boolean flag) {
      this.YY = flag;
      return this;
   }

   @Generated
   public TextField ay(boolean flag) {
      this.YZ = flag;
      return this;
   }

   @Generated
   public TextField az(boolean flag) {
      this.Za = flag;
      return this;
   }
}
