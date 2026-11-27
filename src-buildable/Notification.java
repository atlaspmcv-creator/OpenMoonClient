import lombok.Generated;
import net.minecraft.client.gui.ScaledResolution;

public class Notification {
   private static final float Aq = 8.5F;
   private static final float Ar = 7.25F;
   private static final float As = 11.0F;
   private static final float At = 7.0F;
   private static final float Au = 22.0F;
   private static final float Av = 7.0F;
   private static final float Aw = 2.0F;
   private static final float Ax = 90.0F;
   private static final float Ay = 8.0F;
   private static final float Az = 6.0F;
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

   public void rF() {
      this.rJ();
      this.rI();
      this.AF = this.width + 6.0F;
      this.AG = System.currentTimeMillis() + this.AE;
   }

   public void a(RenderTask task, RenderTask task2, RenderTask task3, RenderTask task4, RenderTask task5, RenderTask task6, float floatValue, boolean flag) {
      ScaledResolution scaledResolution = ScaledResolutionManager.getScaledResolution();
      float floatValue2 = this.AI.EE();
      float floatValue3 = flag ? 1.0F : floatValue2;
      this.y = scaledResolution.getScaledHeight() - this.height - 6.0F + floatValue;
      this.x = scaledResolution.getScaledWidth() - this.AF * floatValue3;
      int value = this.rG();
      int value2 = this.AD == NotificationType.ERROR ? -27246 : GuiColors.aE(value);
      task.a(RoundedRect.a(this.x, this.y, this.width, this.height, 8.0F, GuiColors.a(-870704614, 0.8F * floatValue3)));
      task2.a(RoundedOutline.a(this.x - 0.5F, this.y - 0.5F, this.width + 1.0F, this.height + 1.0F, 8.0F, 0.25F, GuiColors.a(-12763843, floatValue3)));
      float floatValue4 = this.x + 7.0F;
      float floatValue5 = this.y + this.height / 2.0F - 11.0F;
      task.a(RoundedRect.a(floatValue4, floatValue5, 22.0F, 22.0F, 6.0F, GuiColors.a(value, 0.2F * floatValue3)));
      String text = this.AD.icon();
      NotificationRenderer.AO
         .c(
            task3,
            text,
            11.0F,
            floatValue4 + 11.0F - NotificationRenderer.AO.a(text, 11.0F) / 2.0F,
            TextUtil.a(NotificationRenderer.AO, text, 11.0F, floatValue5 + 11.0F),
            GuiColors.a(value2, floatValue3)
         );
      float floatValue6 = floatValue4 + 22.0F + 7.0F;
      float floatValue7 = this.y + this.height / 2.0F - this.rH() / 2.0F;
      NotificationRenderer.AN.c(task4, this.AB, 8.5F, floatValue6, floatValue7, GuiColors.a(-1, floatValue3));
      floatValue7 += NotificationRenderer.AN.M(8.5F) + 2.0F;
      NotificationRenderer.AM.c(task5, this.AC, 7.25F, floatValue6, floatValue7, GuiColors.a(-6052957, floatValue3));
      task6.a(RoundedRect.a(this.x, this.y, this.width, this.height, 8.0F, GuiColors.a(-16777216, floatValue3)));
      this.AI.a(0.0F, 1.0F, !this.AH);
      if (this.AH && floatValue2 == 0.0F) {
         this.finished = true;
      }
   }

   private int rG() {
      return this.AD == NotificationType.ERROR ? -1750963 : Settings.zm().zK();
   }

   private float rH() {
      return NotificationRenderer.AN.M(8.5F) + 2.0F + NotificationRenderer.AM.M(7.25F);
   }

   private void rI() {
      float floatValue = NotificationRenderer.AN.a(this.AB, 8.5F);
      float floatValue2 = NotificationRenderer.AM.a(this.AC, 7.25F);
      float floatValue3 = Math.max(90.0F, Math.max(floatValue, floatValue2));
      this.width = Math.round(36.0F + floatValue3 + 7.0F);
   }

   private void rJ() {
      this.height = Math.round(Math.max(22.0F, this.rH()) + 14.0F);
   }

   public float jX() {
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
   public static Notification.a rK() {
      return new Notification.a();
   }

   @Generated
   public String title() {
      return this.AB;
   }

   @Generated
   public String cH() {
      return this.AC;
   }

   @Generated
   public NotificationType rL() {
      return this.AD;
   }

   @Generated
   public long rM() {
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
   public float rN() {
      return this.AF;
   }

   @Generated
   public long rO() {
      return this.AG;
   }

   @Generated
   public boolean rP() {
      return this.AH;
   }

   @Generated
   public boolean rQ() {
      return this.finished;
   }

   @Generated
   public Animation rR() {
      return this.AI;
   }

   @Generated
   public BlurState rS() {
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
      public Notification.a ar(String text) {
         this.title = text;
         return this;
      }

      @Generated
      public Notification.a as(String text) {
         this.message = text;
         return this;
      }

      @Generated
      public Notification.a a(NotificationType notificationType) {
         this.AD = notificationType;
         return this;
      }

      @Generated
      public Notification.a j(long longValue) {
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
      public Notification.a k(long longValue) {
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
      public Notification rT() {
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
