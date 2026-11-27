import lombok.Generated;

public class AccountDialog {
   public static final float dialogWidth = 236.0F;
   private static final float padding = 12.0F;
   private static final float fieldHeight = 22.0F;
   private static final float buttonHeight = 22.0F;
   private static final float buttonGap = 5.0F;
   private static final float sectionGap = 10.0F;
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
      this.username.maxLength(16);
      this.username.setFocused(true);
   }

   public void layout(float floatValue, float floatValue2) {
      this.height = 213.0F;
      this.x = floatValue / 2.0F - 118.0F;
      this.y = floatValue2 / 2.0F - this.height / 2.0F;
      float floatValue3 = this.x + 12.0F;
      float floatValue4 = 212.0F;
      float floatValue5 = this.y + 12.0F + 14.0F + 11.0F + 12.0F;
      this.username.setBounds(floatValue3, floatValue5, floatValue4, 22.0F);
      float floatValue6 = floatValue5 + 22.0F + 4.0F + 10.0F + 8.0F;
      this.microsoftButton.setBounds(floatValue3, floatValue6, floatValue4, 22.0F);
      this.crackedButton.setBounds(floatValue3, floatValue6 + 22.0F + 5.0F, floatValue4, 22.0F);
      this.cookieButton.setBounds(floatValue3, floatValue6 + 54.0F, floatValue4, 22.0F);
      this.cancelButton.setBounds(floatValue3, this.y + this.height - 12.0F - 22.0F, floatValue4, 22.0F);
      this.cancelButton.setText(this.waiting ? "Close" : "Cancel");
      this.microsoftButton.setEnabled(!this.waiting);
      this.crackedButton.setEnabled(!this.waiting);
      this.cookieButton.setEnabled(!this.waiting);
   }

   public void render(int value, int value2, int value3) {
      Font font = MoonClient.getInstance().getMsdfFonts().getFont(FontType.INTER_SEMI_BOLD);
      Font font2 = MoonClient.getInstance().getMsdfFonts().getFont(FontType.INTER_MEDIUM);
      RenderTask task = RenderTask.builder().shader(ShaderType.ROUNDED_RECTANGLE).build();
      RenderTask task2 = RenderTask.builder().shader(ShaderType.OUTLINE_ROUNDED_RECTANGLE).build();
      RenderTask task3 = RenderTask.builder().shader(ShaderType.MSDF).font(font).build();
      RenderTask task4 = RenderTask.builder().shader(ShaderType.MSDF).font(font2).build();
      task.addDrawCommand(RoundedRect.of(this.x, this.y, 236.0F, this.height, 10.0F, -15066598));
      task2.addDrawCommand(RoundedOutline.create(this.x - 0.5F, this.y - 0.5F, 237.0F, this.height + 1.0F, 10.0F, 0.25F, -12763843));
      float floatValue = this.x + 12.0F;
      String text = this.mode == AccountDialog.Mode.ADD ? "Add account" : "Direct login";
      String text2 = this.mode == AccountDialog.Mode.ADD ? "The account is saved to your list" : "Log in without saving the account";
      font.drawText(task3, text, 11.0F, floatValue, TextUtil.centerY(font, 11.0F, this.y + 12.0F + 6.0F), -1);
      font2.drawText(task4, text2, 6.75F, floatValue, TextUtil.centerY(font2, 6.75F, this.y + 12.0F + 20.0F), -6052957);
      String text3 = this.error != null ? this.error : "Required for cracked, optional for Microsoft";
      font2.drawText(task4, text3, 6.25F, floatValue, TextUtil.centerY(font2, 6.25F, this.username.y() + 22.0F + 4.0F + 5.0F), this.error != null ? -27246 : -9539986);
      task.render();
      task2.render();
      task3.render();
      task4.render();
      this.username.invalid(this.error != null && !this.waiting);
      this.username.render(value, value2, value3);
      if (this.waiting) {
         float floatValue2 = this.microsoftButton.y();
         float floatValue3 = 76.0F;
         RenderTask task5 = RenderTask.builder().shader(ShaderType.ROUNDED_RECTANGLE).build();
         task5.addDrawCommand(RoundedRect.of(floatValue, floatValue2, 212.0F, floatValue3, 6.0F, 1073741824));
         task5.render();
         RenderTask task6 = RenderTask.builder().shader(ShaderType.MSDF).font(font2).build();
         int value4 = (int)(System.currentTimeMillis() / 400L % 4L);
         String text4 = this.waitingText + ".".repeat(value4);
         font2.drawText(task6, text4, 7.0F, this.x + 118.0F - font2.getStringWidth(this.waitingText + "...", 7.0F) / 2.0F, TextUtil.centerY(font2, 7.0F, floatValue2 + floatValue3 / 2.0F), -6052957);
         task6.render();
      } else {
         this.microsoftButton.render(value, value2, value3);
         this.crackedButton.render(value, value2, value3);
         this.cookieButton.render(value, value2, value3);
      }

      this.cancelButton.render(value, value2, value3);
   }

   public void mouseClicked(int value, int value2, int value3) {
      if (!this.isInside(value, value2)) {
         if (!this.waiting) {
            this.closed = true;
         }
      } else {
         this.username.mouseClicked(value, value2, value3);
         if (this.cancelButton.isClicked(value, value2, value3)) {
            this.closed = true;
         } else if (!this.waiting) {
            boolean flag = this.mode == AccountDialog.Mode.ADD;
            String text = this.username.text().trim();
            if (this.microsoftButton.isClicked(value, value2, value3)) {
               this.error = null;
               this.setWaiting("Finish signing in in your browser");
               AccountLoginManager.loginAccount(text, flag, () -> {
                  this.waiting = false;
                  this.error = "This name is taken or invalid";
               }, () -> this.closed = true);
            } else if (this.crackedButton.isClicked(value, value2, value3)) {
               this.submit();
            } else if (this.cookieButton.isClicked(value, value2, value3)) {
               this.error = null;
               this.setWaiting("Waiting for a cookie file");
               AccountLoginManager.loginWithCookies(flag, () -> this.closed = true);
            }
         }
      }
   }

   public void keyTyped(char character, int value) {
      if (value == 1) {
         this.closed = true;
      } else if (!this.waiting) {
         if (value != 28 && value != 156) {
            if (this.username.keyTyped(character, value)) {
               this.error = null;
            }
         } else {
            this.submit();
         }
      }
   }

   public boolean isInside(int value, int value2) {
      return value >= this.x && value <= this.x + 236.0F && value2 >= this.y && value2 <= this.y + this.height;
   }

   private void submit() {
      String text = this.username.text().trim();
      if (text.isEmpty()) {
         this.error = "Enter a username first";
         this.username.setFocused(true);
      } else {
         AccountLoginManager.setAccount(text, this.mode == AccountDialog.Mode.ADD);
         this.closed = true;
      }
   }

   private void setWaiting(String text) {
      this.waitingText = text;
      this.waiting = true;
      this.username.setFocused(false);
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
   public boolean isClosed() {
      return this.closed;
   }

   public enum Mode {
      ADD,
      DIRECT;
   }
}
