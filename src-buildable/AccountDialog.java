import lombok.Generated;

public class AccountDialog {
   public static final float bo = 236.0F;
   private static final float bp = 12.0F;
   private static final float bq = 22.0F;
   private static final float br = 22.0F;
   private static final float bs = 5.0F;
   private static final float bt = 10.0F;
   private final AccountDialog.Mode mode;
   private final TextField username = new TextField("Username", "\ue7fd");
   private final Button microsoftButton;
   private final Button crackedButton;
   private final Button cookieButton;
   private final Button cancelButton = new Button("Cancel", null, Button.Style.GHOST);
   private float x;
   private float y;
   private float height;
   private volatile boolean waiting;
   private volatile String waitingText = "";
   private volatile String error;
   private volatile boolean closed;

   public AccountDialog(AccountDialog.Mode mode2) {
      this.mode = mode2;
      boolean flag = mode2 == AccountDialog.Mode.ADD;
      this.microsoftButton = new Button(flag ? "Add Microsoft account" : "Login with Microsoft", "\uf088", Button.Style.PRIMARY);
      this.crackedButton = new Button(flag ? "Add cracked account" : "Login cracked", "\ue7fd", Button.Style.SECONDARY);
      this.cookieButton = new Button(flag ? "Add from cookie file" : "Login with cookie file", "\ueaac", Button.Style.SECONDARY);
      this.username.aO(16);
      this.username.aw(true);
   }

   public void a(float floatValue, float floatValue2) {
      this.height = 213.0F;
      this.x = floatValue / 2.0F - 118.0F;
      this.y = floatValue2 / 2.0F - this.height / 2.0F;
      float floatValue3 = this.x + 12.0F;
      float floatValue4 = 212.0F;
      float floatValue5 = this.y + 12.0F + 14.0F + 11.0F + 12.0F;
      this.username.g(floatValue3, floatValue5, floatValue4, 22.0F);
      float floatValue6 = floatValue5 + 22.0F + 4.0F + 10.0F + 8.0F;
      this.microsoftButton.f(floatValue3, floatValue6, floatValue4, 22.0F);
      this.crackedButton.f(floatValue3, floatValue6 + 22.0F + 5.0F, floatValue4, 22.0F);
      this.cookieButton.f(floatValue3, floatValue6 + 54.0F, floatValue4, 22.0F);
      this.cancelButton.f(floatValue3, this.y + this.height - 12.0F - 22.0F, floatValue4, 22.0F);
      this.cancelButton.bX(this.waiting ? "Close" : "Cancel");
      this.microsoftButton.av(!this.waiting);
      this.crackedButton.av(!this.waiting);
      this.cookieButton.av(!this.waiting);
   }

   public void a(int value, int value2, int value3) {
      Font font = MoonClient.getInstance().getMsdfFonts().a(FontType.INTER_SEMI_BOLD);
      Font font2 = MoonClient.getInstance().getMsdfFonts().a(FontType.INTER_MEDIUM);
      RenderTask task = RenderTask.tf().b(ShaderType.ROUNDED_RECTANGLE).tm();
      RenderTask task2 = RenderTask.tf().b(ShaderType.OUTLINE_ROUNDED_RECTANGLE).tm();
      RenderTask task3 = RenderTask.tf().b(ShaderType.MSDF).b(font).tm();
      RenderTask task4 = RenderTask.tf().b(ShaderType.MSDF).b(font2).tm();
      task.a(RoundedRect.a(this.x, this.y, 236.0F, this.height, 10.0F, -15066598));
      task2.a(RoundedOutline.a(this.x - 0.5F, this.y - 0.5F, 237.0F, this.height + 1.0F, 10.0F, 0.25F, -12763843));
      float floatValue = this.x + 12.0F;
      String text = this.mode == AccountDialog.Mode.ADD ? "Add account" : "Direct login";
      String text2 = this.mode == AccountDialog.Mode.ADD ? "The account is saved to your list" : "Log in without saving the account";
      font.c(task3, text, 11.0F, floatValue, TextUtil.a(font, 11.0F, this.y + 12.0F + 6.0F), -1);
      font2.c(task4, text2, 6.75F, floatValue, TextUtil.a(font2, 6.75F, this.y + 12.0F + 20.0F), -6052957);
      String text3 = this.error != null ? this.error : "Required for cracked, optional for Microsoft";
      font2.c(task4, text3, 6.25F, floatValue, TextUtil.a(font2, 6.25F, this.username.y() + 22.0F + 4.0F + 5.0F), this.error != null ? -27246 : -9539986);
      task.render();
      task2.render();
      task3.render();
      task4.render();
      this.username.ay(this.error != null && !this.waiting);
      this.username.a(value, value2, value3);
      if (this.waiting) {
         float floatValue2 = this.microsoftButton.y();
         float floatValue3 = 76.0F;
         RenderTask task5 = RenderTask.tf().b(ShaderType.ROUNDED_RECTANGLE).tm();
         task5.a(RoundedRect.a(floatValue, floatValue2, 212.0F, floatValue3, 6.0F, 1073741824));
         task5.render();
         RenderTask task6 = RenderTask.tf().b(ShaderType.MSDF).b(font2).tm();
         int value4 = (int)(System.currentTimeMillis() / 400L % 4L);
         String text4 = this.waitingText + ".".repeat(value4);
         font2.c(task6, text4, 7.0F, this.x + 118.0F - font2.a(this.waitingText + "...", 7.0F) / 2.0F, TextUtil.a(font2, 7.0F, floatValue2 + floatValue3 / 2.0F), -6052957);
         task6.render();
      } else {
         this.microsoftButton.a(value, value2, value3);
         this.crackedButton.a(value, value2, value3);
         this.cookieButton.a(value, value2, value3);
      }

      this.cancelButton.a(value, value2, value3);
   }

   public void b(int value, int value2, int value3) {
      if (!this.a(value, value2)) {
         if (!this.waiting) {
            this.closed = true;
         }
      } else {
         this.username.q(value, value2, value3);
         if (this.cancelButton.p(value, value2, value3)) {
            this.closed = true;
         } else if (!this.waiting) {
            boolean flag = this.mode == AccountDialog.Mode.ADD;
            String text = this.username.text().trim();
            if (this.microsoftButton.p(value, value2, value3)) {
               this.error = null;
               this.n("Finish signing in in your browser");
               AccountLoginManager.a(text, flag, () -> {
                  this.waiting = false;
                  this.error = "This name is taken or invalid";
               }, () -> this.closed = true);
            } else if (this.crackedButton.p(value, value2, value3)) {
               this.aY();
            } else if (this.cookieButton.p(value, value2, value3)) {
               this.error = null;
               this.n("Waiting for a cookie file");
               AccountLoginManager.a(flag, () -> this.closed = true);
            }
         }
      }
   }

   public void a(char character, int value) {
      if (value == 1) {
         this.closed = true;
      } else if (!this.waiting) {
         if (value != 28 && value != 156) {
            if (this.username.e(character, value)) {
               this.error = null;
            }
         } else {
            this.aY();
         }
      }
   }

   public boolean a(int value, int value2) {
      return value >= this.x && value <= this.x + 236.0F && value2 >= this.y && value2 <= this.y + this.height;
   }

   private void aY() {
      String text = this.username.text().trim();
      if (text.isEmpty()) {
         this.error = "Enter a username first";
         this.username.aw(true);
      } else {
         AccountLoginManager.a(text, this.mode == AccountDialog.Mode.ADD);
         this.closed = true;
      }
   }

   private void n(String text) {
      this.waitingText = text;
      this.waiting = true;
      this.username.aw(false);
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
   public float height() {
      return this.height;
   }

   @Generated
   public boolean aZ() {
      return this.closed;
   }

   public enum Mode {
      ADD,
      DIRECT;
   }
}
