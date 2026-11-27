import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import org.lwjgl.input.d;
import org.lwjgl.opengl.GL11;

public abstract class ListPage<T> extends Page {
   protected static final float Vx = 23.0F;
   protected static final float Vy = 30.0F;
   protected static final float Vz = 46.0F;
   protected static final float VA = 20.0F;
   protected static final float VB = 8.0F;
   protected static final float VC = 124.0F;
   protected static final long VD = 3000L;
   private static final float VE = 8.25F;
   private static final long VF = 450L;
   private final Map<String, ListPage.Row> VG = new HashMap<>();
   private final List<T> VH = new ArrayList<>();
   private final Button VI = new Button(null, "\ue2c8", Button.Style.GHOST);
   private final Button VJ = new Button(null, "\ue5d5", Button.Style.GHOST);
   private float VK;
   private float VL;
   private float listTop;
   private float VM;
   protected String VN;
   private String VO;
   private String VP;
   private long VQ;
   private Object tooltipOwner;
   private long tooltipSince;
   private Object pendingTooltipOwner;
   private String pendingTooltipText;
   private String VR;

   protected ListPage(PageManager pageManager, String text, String text2, String text3) {
      super(pageManager, text, text2, text3);
   }

   protected abstract List<T> BI();

   protected abstract String m(T object);

   protected abstract ListPage.RowState l(T object);

   protected abstract ListPage.Badge k(T object);

   protected abstract float j(T object);

   protected abstract void a(T object, float floatValue, float floatValue2, float floatValue3, int value, int value2, int value3, StencilUniforms stencilUniforms);

   protected abstract void a(T object, int value, int value2, int value3);

   protected abstract void i(T object);

   protected abstract void h(T object);

   protected abstract String BJ();

   protected abstract String BK();

   protected abstract void BL();

   protected abstract void BM();

   protected void g(T object) {
   }

   protected void a(T object, float floatValue, float floatValue2) {
   }

   protected float BO() {
      return 0.0F;
   }

   protected void a(float floatValue, int value, int value2, int value3) {
   }

   protected boolean m(int value, int value2, int value3) {
      return false;
   }

   protected boolean c(char character, int value) {
      return false;
   }

   protected boolean BP() {
      return false;
   }

   protected void BQ() {
   }

   protected String BN() {
      return null;
   }

   protected Button BT() {
      return null;
   }

   protected void BU() {
   }

   protected String BV() {
      return null;
   }

   protected String f(T object) {
      return null;
   }

   protected String e(T object) {
      return null;
   }

   protected List<T> BW() {
      return this.VH;
   }

   @Override
   public boolean BA() {
      return !this.VH.isEmpty() || this.Va.isEmpty();
   }

   @Override
   public void Bn() {
      super.Bn();
      this.BQ();
      this.BZ();
   }

   @Override
   public boolean aG(int value) {
      this.Cc();
      switch (value) {
         case 28:
         case 156:
            if (d.aRp()) {
               return true;
            }

            Object object = this.Cb();
            if (object == null) {
               return false;
            }

            this.h((T)object);
            break;
         case 200:
            this.g(-1);
            break;
         case 208:
            this.g(1);
            break;
         case 211:
            if (d.aRp()) {
               return true;
            }

            Object object2 = this.Cb();
            if (object2 == null) {
               return false;
            }

            this.g((T)object2);
            break;
         default:
            return false;
      }

      return true;
   }

   @Override
   protected float BX() {
      this.Cc();
      float floatValue = this.BO();
      if (this.VH.isEmpty()) {
         floatValue += this.Va.isEmpty() ? 46.0F : 20.0F;
      }

      for (Object object : this.VH) {
         ListPage.Row row = this.o((T)object);
         floatValue += 23.0F + this.j((T)object) * row.VU.Ey();
      }

      this.VM = floatValue + 30.0F + 4.0F;
      return this.VM;
   }

   @Override
   protected void bL(float floatValue) {
      float floatValue2 = floatValue;
      this.listTop = floatValue2;
      if (this.VH.isEmpty()) {
         floatValue2 += this.Va.isEmpty() ? 46.0F : 20.0F;
      }

      for (Object object : this.VH) {
         ListPage.Row row = this.o((T)object);
         row.y = floatValue2;
         row.VV = this.j((T)object) * row.VU.Ey();
         floatValue2 += 23.0F + row.VV;
      }

      this.VK = floatValue2 + 4.0F;
      this.VL = floatValue2 + this.BO() + 4.0F;
   }

   @Override
   protected void y(int value, int value2) {
      int value3 = this.bk();
      Font font = MoonClient.getInstance().getMsdfFonts().a(FontType.INTER_MEDIUM);
      RenderTask task = RenderTask.tf().b(ShaderType.RECTANGLE).tm();
      RenderTask task2 = RenderTask.tf().b(ShaderType.GRADIENT).tm();
      RenderTask task3 = RenderTask.tf().b(ShaderType.ROUNDED_RECTANGLE).tm();
      RenderTask task4 = RenderTask.tf().b(ShaderType.MSDF).b(font).tm();
      RenderTask task5 = RenderTask.tf().b(ShaderType.TRIANGLE).tm();
      if (this.VH.isEmpty()) {
         if (this.Va.isEmpty()) {
            GuiUtil.c(font, task4, this.BJ(), 7.5F, this.x() + 70.0F - font.a(this.BJ(), 7.5F) / 2.0F, this.listTop + 17.0F, -1644826);
            GuiUtil.c(font, task4, this.BK(), 6.5F, this.x() + 70.0F - font.a(this.BK(), 6.5F) / 2.0F, this.listTop + 31.0F, -7566190);
         } else {
            GuiUtil.c(font, task4, "No matches", 7.0F, this.x() + 70.0F - font.a("No matches", 7.0F) / 2.0F, this.listTop + 10.0F, -7566190);
         }
      }

      Object object = null;

      for (Object object2 : this.VH) {
         ListPage.Row row = this.o((T)object2);
         boolean flag = this.a(value, value2, this.x(), row.y, 140.0F, 23.0F);
         if (flag) {
            object = object2;
         }

         ListPage.RowState rowState = this.l((T)object2);
         row.VS.d(flag ? 1.0F : 0.0F, 0.35F);
         row.VT.d(rowState != ListPage.RowState.NONE ? 1.0F : 0.0F, 0.3F);
         float floatValue = row.VS.Ey();
         float floatValue2 = row.VT.Ey();
         if (row.VV > 0.5F) {
            task.a(Rect.b(this.x(), row.y + 23.0F, 140.0F, row.VV, 704643072));
         }

         if (floatValue2 > 0.01F) {
            int value4 = rowState == ListPage.RowState.DANGER ? -1750963 : value3;
            float floatValue3 = rowState == ListPage.RowState.DANGER ? 0.3F : 0.42F;
            float floatValue4 = rowState == ListPage.RowState.DANGER ? 0.06F : 0.08F;
            task2.a(GradientRect.a(this.x(), row.y, 140.0F, 23.0F, GuiColors.a(value4, floatValue3 * floatValue2), GuiColors.a(value4, floatValue4 * floatValue2), false));
         }

         task.a(Rect.b(this.x(), row.y, 140.0F, 23.0F, GuiColors.a(-1, 0.06F * floatValue)));
         ListPage.Badge badge = this.a((T)object2, value3);
         if (badge != null) {
            float floatValue5 = font.a(badge.text(), 6.5F) + 8.0F;
            float floatValue6 = this.x() + 140.0F - 19.0F - floatValue5;
            float floatValue7 = row.y + 11.5F - 5.5F;
            task3.a(RoundedRect.a(floatValue6, floatValue7, floatValue5, 11.0F, 3.0F, badge.background()));
            GuiUtil.c(font, task4, badge.text(), 6.5F, floatValue6 + 4.0F, floatValue7 + 5.5F, badge.foreground());
         }

         int value5 = rowState == ListPage.RowState.DANGER ? -27246 : GuiColors.d(GuiColors.d(-4934472, -1, floatValue * 0.6F), -1, floatValue2);
         GuiUtil.c(font, task4, this.a((T)object2, badge, font), 8.25F, this.x() + 8.0F, row.y + 11.5F, value5);
         row.VU.d(row.St ? 1.0F : 0.0F, 0.35F);
         a(task5, this.x() + 140.0F - 10.5F, row.y + 11.5F, row.VU.Ey(), 0.35F + 0.65F * Math.max(Math.max(floatValue, row.VU.Ey()), floatValue2));
      }

      task.render();
      task2.render();
      task3.render();
      task4.render();
      GL11.glEnable(2881);
      task5.render();
      GL11.glDisable(2881);

      for (Object object3 : this.VH) {
         ListPage.Row row2 = this.o((T)object3);
         if (row2.VV > 0.5F) {
            StencilUniforms stencilUniforms = StencilUniforms.d(this.x(), row2.y + 23.0F, 140.0F, row2.VV);
            this.a((T)object3, this.x() + 8.0F, row2.y + 23.0F, row2.VV, value, value2, value3, stencilUniforms);
         }
      }

      this.a(this.VK, value, value2, value3);
      this.a(value, value2, value3, font);
      if (object != null) {
         String text = this.f((T)object);
         if (text != null) {
            this.a(object, text, this.e((T)object));
         }
      }

      this.A(value, value2);
   }

   @Override
   protected void z(int value, int value2) {
      Font font = MoonClient.getInstance().getMsdfFonts().a(FontType.INTER_MEDIUM);
      RenderTask task = RenderTask.tf().b(ShaderType.MSDF).b(font).tm();

      for (Object object : this.VH) {
         ListPage.Row row = this.o((T)object);
         float floatValue = row.VT.Ey();
         if (floatValue > 0.01F) {
            String text = this.a((T)object, this.a((T)object, this.bk()), font);
            GuiUtil.c(font, task, text, 8.25F, this.x() + 8.0F, row.y + 11.5F, GuiColors.a(-16777216, floatValue * 0.5F));
         }
      }

      task.render();
   }

   @Override
   protected void n(int value, int value2, int value3) {
      if (!this.m(value, value2, value3)) {
         if (value != -1073741824) {
            this.Vl.a(this);
            if (this.VI.p(value, value2, value3)) {
               this.BL();
            } else if (this.VJ.p(value, value2, value3)) {
               this.BM();
            } else {
               Button button = this.BT();
               if (button != null && button.p(value, value2, value3)) {
                  this.BU();
               } else {
                  for (Object object : new ArrayList<>(this.VH)) {
                     ListPage.Row row = this.o((T)object);
                     if (this.a(value, value2, this.x(), row.y, 140.0F, 23.0F)) {
                        this.VN = this.m((T)object);
                        if (value3 == 1) {
                           row.St = !row.St;
                        } else if (value3 == 0) {
                           this.i((T)object);
                        }

                        return;
                     }

                     if (row.VV > 0.5F && this.a(value, value2, this.x(), row.y + 23.0F, 140.0F, row.VV)) {
                        this.a((T)object, this.x() + 8.0F, row.y + 23.0F);
                        this.a((T)object, value, value2, value3);
                        return;
                     }
                  }
               }
            }
         }
      }
   }

   @Override
   protected void d(char character, int value) {
      this.c(character, value);
   }

   @Override
   protected boolean BY() {
      return this.BP();
   }

   protected boolean m(String text, String text2) {
      return text2.equals(this.VP) && text.equals(this.VO) && System.currentTimeMillis() < this.VQ;
   }

   protected void n(String text, String text2) {
      this.VO = text;
      this.VP = text2;
      this.VQ = System.currentTimeMillis() + 3000L;
   }

   protected void BZ() {
      this.VO = null;
      this.VP = null;
      this.VQ = 0L;
   }

   protected boolean Ca() {
      return this.VP != null && System.currentTimeMillis() < this.VQ;
   }

   protected void n(T object) {
      this.VN = this.m((T)object);
      float floatValue = this.BO();

      for (Object object2 : this.VH) {
         ListPage.Row row = this.o((T)object2);
         if (object2 == object) {
            this.r(floatValue, floatValue + 23.0F);
            return;
         }

         floatValue += 23.0F + row.VV;
      }
   }

   protected void a(Object object, String text, String text2) {
      this.pendingTooltipOwner = object;
      this.pendingTooltipText = text;
      this.VR = text2;
   }

   protected boolean a(Button button, float floatValue, float floatValue2) {
      return button.y() + button.height() <= floatValue + floatValue2 + 0.5F;
   }

   protected T Cb() {
      for (Object object : this.VH) {
         if (this.m((T)object).equals(this.VN)) {
            return (T)object;
         }
      }

      return null;
   }

   protected void Cc() {
      this.VH.clear();

      for (Object object : this.BI()) {
         if (this.bL(this.m((T)object))) {
            this.VH.add((T)object);
         }
      }

      HashSet set = new HashSet();

      for (Object object2 : this.BI()) {
         set.add(this.m((T)object2));
      }

      this.VG.keySet().retainAll(set);
      if (this.VN != null && !set.contains(this.VN)) {
         this.VN = null;
      }
   }

   private ListPage.Badge a(T object, int value) {
      if (this.m(this.m((T)object), "load")) {
         return new ListPage.Badge("Load?", GuiColors.a(value, 0.35F), -1);
      } else {
         return this.m(this.m((T)object), "delete") ? new ListPage.Badge("Delete?", GuiColors.a(-1750963, 0.3F), -27246) : this.k((T)object);
      }
   }

   private String a(T object, ListPage.Badge badge, Font font) {
      float floatValue = this.x() + 140.0F - 19.0F;
      if (badge != null) {
         floatValue -= font.a(badge.text(), 6.5F) + 8.0F + 4.0F;
      }

      return font.a(this.m((T)object), (int)(floatValue - this.x() - 8.0F - 2.0F), 8.25F, false);
   }

   private ListPage.Row o(T object) {
      return this.VG.computeIfAbsent(this.m((T)object), text -> new ListPage.Row());
   }

   private void g(int value) {
      if (!this.VH.isEmpty()) {
         int value2 = -1;

         for (int value3 = 0; value3 < this.VH.size(); value3++) {
            if (this.m(this.VH.get(value3)).equals(this.VN)) {
               value2 = value3;
            }
         }

         int value4 = value2 == -1 ? (value > 0 ? 0 : this.VH.size() - 1) : Math.max(0, Math.min(this.VH.size() - 1, value2 + value));
         this.n(this.VH.get(value4));
      }
   }

   private void a(int value, int value2, int value3, Font font) {
      RenderTask task = RenderTask.tf().b(ShaderType.RECTANGLE).tm();
      task.a(Rect.b(this.x() + 8.0F, this.VL + 2.0F, 124.0F, 0.5F, 419430399));
      task.render();
      float floatValue = this.VL + 2.0F + 10.0F;
      Button button = this.BT();
      String text = this.BN();
      if (button != null) {
         button.f(this.x() + 6.0F, floatValue - 5.0F, 40.0F, 16.0F);
         button.a(value, value2, value3);
         if (button.L(value, value2) && this.BV() != null) {
            this.a(button, this.BV(), null);
         }
      } else if (text != null) {
         RenderTask task2 = RenderTask.tf().b(ShaderType.MSDF).b(font).tm();
         GuiUtil.c(font, task2, text, 6.5F, this.x() + 8.0F + 2.0F, floatValue + 3.0F, -7566190);
         task2.render();
      }

      this.VJ.f(this.x() + 116.0F, floatValue - 5.0F, 16.0F, 16.0F);
      this.VI.f(this.x() + 96.0F, floatValue - 5.0F, 16.0F, 16.0F);
      this.VJ.a(value, value2, value3);
      this.VI.a(value, value2, value3);
      if (this.VJ.L(value, value2)) {
         this.a(this.VJ, "Rescan the folder", null);
      } else if (this.VI.L(value, value2)) {
         this.a(this.VI, "Open the folder", null);
      }
   }

   private void A(int value, int value2) {
      if (this.pendingTooltipOwner != this.tooltipOwner) {
         this.tooltipOwner = this.pendingTooltipOwner;
         this.tooltipSince = System.currentTimeMillis();
      }

      if (this.tooltipOwner != null && System.currentTimeMillis() - this.tooltipSince >= 450L) {
         this.a(this.pendingTooltipText, this.VR, value, value2);
      }

      this.pendingTooltipOwner = null;
      this.pendingTooltipText = null;
      this.VR = null;
   }

   private static void a(RenderTask task, float floatValue, float floatValue2, float floatValue3, float floatValue4) {
      float floatValue5 = 5.0F;
      float floatValue6 = 180.0F - 90.0F * floatValue3;
      org.lwjgl.util.vector.k k2 = new org.lwjgl.util.vector.k(floatValue, floatValue2);
      org.lwjgl.util.vector.k k3 = b(k2, new org.lwjgl.util.vector.k(floatValue, floatValue2 - floatValue5 / 2.0F), floatValue6);
      org.lwjgl.util.vector.k k4 = b(k2, new org.lwjgl.util.vector.k(floatValue - floatValue5 / 2.0F, floatValue2 + floatValue5 / 2.0F), floatValue6);
      org.lwjgl.util.vector.k k5 = b(k2, new org.lwjgl.util.vector.k(floatValue + floatValue5 / 2.0F, floatValue2 + floatValue5 / 2.0F), floatValue6);
      task.a(Triangle.create(k3.x, k3.y, k4.x, k4.y, k5.x, k5.y, GuiColors.a(-1, floatValue4)));
   }

   private static org.lwjgl.util.vector.k b(org.lwjgl.util.vector.k k2, org.lwjgl.util.vector.k k3, float floatValue) {
      double doubleValue = Math.toRadians(floatValue);
      float floatValue2 = (float)Math.cos(doubleValue);
      float floatValue3 = (float)Math.sin(doubleValue);
      return new org.lwjgl.util.vector.k(
         k2.x + (k3.x - k2.x) * floatValue2 - (k3.y - k2.y) * floatValue3, k2.y + (k3.x - k2.x) * floatValue3 + (k3.y - k2.y) * floatValue2
      );
   }

   public record Badge(String text, int background, int foreground) {
   }

   private static final class Row {
      private final SmoothAnimation VS = new SmoothAnimation();
      private final SmoothAnimation VT = new SmoothAnimation();
      private final SmoothAnimation VU = new SmoothAnimation();
      private boolean St;
      private float y;
      private float VV;
   }

   public enum RowState {
      NONE,
      ON,
      DANGER;
   }
}
