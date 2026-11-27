import lombok.Generated;
import net.minecraft.client.gui.ScaledResolution;

public class Notification {
   private static final float titleFontSize = 8.5F;
   private static final float messageFontSize = 7.25F;
   private static final float iconFontSize = 11.0F;
   private static final float padding = 7.0F;
   private static final float iconBoxSize = 22.0F;
   private static final float contentGap = 7.0F;
   private static final float lineGap = 2.0F;
   private static final float minWidth = 90.0F;
   private static final float cornerRadius = 8.0F;
   private static final float verticalMargin = 6.0F;
   private static final float AA = 6.0F;
   private final String AB;
   private final String AC;
   private final NotificationType AD;
   private final long AE;
   private float x;
   private float y;
   private float width;
   private float height;
   private float AF;
   private long AG;
   private boolean AH;
   private boolean finished;
   private final Animation AI = new Animation(300L, Easing.EASE_IN_OUT_CUBIC);
   private final BlurState AJ = new BlurState();

   public void show() {
      this.updateHeight();
      this.updateWidth();
      this.AF = this.width + 6.0F;
      this.AG = System.currentTimeMillis() + this.AE;
   }

   public void render(RenderTask task, RenderTask task2, RenderTask task3, RenderTask task4, RenderTask task5, RenderTask task6, float floatValue, boolean flag) {
      ScaledResolution scaledResolution = ScaledResolutionManager.getScaledResolution();
      float floatValue2 = this.AI.EE();
      float floatValue3 = flag ? 1.0F : floatValue2;
      this.y = scaledResolution.getScaledHeight() - this.height - 6.0F + floatValue;
      this.x = scaledResolution.getScaledWidth() - this.AF * floatValue3;
      int value = this.getAccentColor();
      int value2 = this.AD == NotificationType.ERROR ? -27246 : GuiColors.lighten(value);
      task.addDrawCommand(RoundedRect.of(this.x, this.y, this.width, this.height, 8.0F, GuiColors.withAlpha(-870704614, 0.8F * floatValue3)));
      task2.addDrawCommand(RoundedOutline.create(this.x - 0.5F, this.y - 0.5F, this.width + 1.0F, this.height + 1.0F, 8.0F, 0.25F, GuiColors.withAlpha(-12763843, floatValue3)));
      float floatValue4 = this.x + 7.0F;
      float floatValue5 = this.y + this.height / 2.0F - 11.0F;
      task.addDrawCommand(RoundedRect.of(floatValue4, floatValue5, 22.0F, 22.0F, 6.0F, GuiColors.withAlpha(value, 0.2F * floatValue3)));
      String text = this.AD.icon();
      NotificationRenderer.AO
         .drawText(
            task3,
            text,
            11.0F,
            floatValue4 + 11.0F - NotificationRenderer.AO.getStringWidth(text, 11.0F) / 2.0F,
            TextUtil.centerYForText(NotificationRenderer.AO, text, 11.0F, floatValue5 + 11.0F),
            GuiColors.withAlpha(value2, floatValue3)
         );
      float floatValue6 = floatValue4 + 22.0F + 7.0F;
      float floatValue7 = this.y + this.height / 2.0F - this.getContentHeight() / 2.0F;
      NotificationRenderer.AN.drawText(task4, this.AB, 8.5F, floatValue6, floatValue7, GuiColors.withAlpha(-1, floatValue3));
      floatValue7 += NotificationRenderer.AN.M(8.5F) + 2.0F;
      NotificationRenderer.AM.drawText(task5, this.AC, 7.25F, floatValue6, floatValue7, GuiColors.withAlpha(-6052957, floatValue3));
      task6.addDrawCommand(RoundedRect.of(this.x, this.y, this.width, this.height, 8.0F, GuiColors.withAlpha(-16777216, floatValue3)));
      this.AI.animateTo(0.0F, 1.0F, !this.AH);
      if (this.AH && floatValue2 == 0.0F) {
         this.finished = true;
      }
   }

   private int getAccentColor() {
      return this.AD == NotificationType.ERROR ? -1750963 : Settings.getTheme().getAccentColor();
   }

   private float getContentHeight() {
      return NotificationRenderer.AN.M(8.5F) + 2.0F + NotificationRenderer.AM.M(7.25F);
   }

   private void updateWidth() {
      float floatValue = NotificationRenderer.AN.getStringWidth(this.AB, 8.5F);
      float floatValue2 = NotificationRenderer.AM.getStringWidth(this.AC, 7.25F);
      float floatValue3 = Math.max(90.0F, Math.max(floatValue, floatValue2));
      this.width = Math.round(36.0F + floatValue3 + 7.0F);
   }

   private void updateHeight() {
      this.height = Math.round(Math.max(22.0F, this.getContentHeight()) + 14.0F);
   }

   public float getVisibleHeight() {
      return this.height * this.AI.EE();
   }

   @Generated
   Notification(
      String text,
      String text2,
      NotificationType notificationType,
      long longValue,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      long longValue2,
      boolean flag,
      boolean flag2
   ) {
      this.AB = text;
      this.AC = text2;
      this.AD = notificationType;
      this.AE = longValue;
      this.x = floatValue;
      this.y = floatValue2;
      this.width = floatValue3;
      this.height = floatValue4;
      this.AF = floatValue5;
      this.AG = longValue2;
      this.AH = flag;
      this.finished = flag2;
   }

   @Generated
   public static Notification.a builder() {
      return new Notification.a();
   }

   @Generated
   public String title() {
      return this.AB;
   }

   @Generated
   public String getMessage() {
      return this.AC;
   }

   @Generated
   public NotificationType getType() {
      return this.AD;
   }

   @Generated
   public long getDuration() {
      return this.AE;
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
   public float getScreenOffset() {
      return this.AF;
   }

   @Generated
   public long getExpirationTime() {
      return this.AG;
   }

   @Generated
   public boolean isExpired() {
      return this.AH;
   }

   @Generated
   public boolean isFinished() {
      return this.finished;
   }

   @Generated
   public Animation getAnimation() {
      return this.AI;
   }

   @Generated
   public BlurState getBlurState() {
      return this.AJ;
   }

   @Generated
   public Notification G(boolean flag) {
      this.AH = flag;
      return this;
   }

   @Generated
   public Notification H(boolean flag) {
      this.finished = flag;
      return this;
   }

   @Generated
   public static class a {
      @Generated
      private String title;
      @Generated
      private String message;
      @Generated
      private NotificationType AD;
      @Generated
      private long AE;
      @Generated
      private float x;
      @Generated
      private float y;
      @Generated
      private float width;
      @Generated
      private float height;
      @Generated
      private float AF;
      @Generated
      private long AG;
      @Generated
      private boolean AH;
      @Generated
      private boolean finished;

      @Generated
      a() {
      }

      @Generated
      public Notification.a title(String text) {
         this.title = text;
         return this;
      }

      @Generated
      public Notification.a message(String text) {
         this.message = text;
         return this;
      }

      @Generated
      public Notification.a type(NotificationType notificationType) {
         this.AD = notificationType;
         return this;
      }

      @Generated
      public Notification.a duration(long longValue) {
         this.AE = longValue;
         return this;
      }

      @Generated
      public Notification.a S(float floatValue) {
         this.x = floatValue;
         return this;
      }

      @Generated
      public Notification.a T(float floatValue) {
         this.y = floatValue;
         return this;
      }

      @Generated
      public Notification.a U(float floatValue) {
         this.width = floatValue;
         return this;
      }

      @Generated
      public Notification.a V(float floatValue) {
         this.height = floatValue;
         return this;
      }

      @Generated
      public Notification.a W(float floatValue) {
         this.AF = floatValue;
         return this;
      }

      @Generated
      public Notification.a expirationTime(long longValue) {
         this.AG = longValue;
         return this;
      }

      @Generated
      public Notification.a I(boolean flag) {
         this.AH = flag;
         return this;
      }

      @Generated
      public Notification.a J(boolean flag) {
         this.finished = flag;
         return this;
      }

      @Generated
      public Notification build() {
         return new Notification(this.title, this.message, this.AD, this.AE, this.x, this.y, this.width, this.height, this.AF, this.AG, this.AH, this.finished);
      }

      @Generated
      @Override
      public String toString() {
         return "Notification.NotificationBuilder(title="
            + this.title
            + ", message="
            + this.message
            + ", type="
            + this.AD
            + ", duration="
            + this.AE
            + ", x="
            + this.x
            + ", y="
            + this.y
            + ", width="
            + this.width
            + ", height="
            + this.height
            + ", screenOffset="
            + this.AF
            + ", expirationTime="
            + this.AG
            + ", expired="
            + this.AH
            + ", finished="
            + this.finished
            + ")";
      }
   }
}
