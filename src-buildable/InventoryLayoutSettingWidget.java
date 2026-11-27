public class InventoryLayoutSettingWidget extends SettingComponent {
   private static final int Tm = 9;
   private static final float Tn = 1.5F;
   private static final float To = 2.5F;
   private static final float Tp = 13.0F;
   private static final float Tq = 18.0F;
   private final SmoothAnimation Tr = new SmoothAnimation();
   private final Button Ts = new Button("Edit layout", null, Button.Style.SECONDARY);
   private final InventoryLayoutSetting Tt;

   public InventoryLayoutSettingWidget(Expandable expandable, InventoryLayoutSetting inventoryLayoutSetting, float floatValue, float floatValue2, float floatValue3) {
      super(expandable, floatValue, floatValue2, floatValue3, 0.0F);
      this.Tt = inventoryLayoutSetting;
      this.TW = bJ(floatValue3);
   }

   @Override
   public void render(int value, int value2) {
      float floatValue = bI(this.width());
      float floatValue2 = this.x() + 8.0F;
      float floatValue3 = this.width() - 16.0F;
      float floatValue4 = this.y() + 4.5F;
      int value3 = this.getAccentColor() | 0xFF000000;
      Font font = MoonClient.getInstance().getMsdfFonts().a(FontType.INTER_MEDIUM);
      RenderTask task = RenderTask.tf().b(ShaderType.ROUNDED_RECTANGLE).tm();
      RenderTask task2 = RenderTask.tf().b(ShaderType.MSDF).b(font).tm();
      RenderTask task3 = ItemIconRenderer.kH();
      this.Tr.d(this.isInside(value, value2, floatValue2, floatValue4, floatValue3, floatValue) ? 1.0F : 0.0F, 0.4F);

      for (int value4 = 0; value4 < 9; value4++) {
         float floatValue5 = floatValue2 + value4 * (floatValue + 1.5F);
         InventoryItemType inventoryItemType = this.Tt.getSlot(value4);
         task.a(RoundedRect.a(floatValue5, floatValue4, floatValue, floatValue, 2.5F, 1342177280));
         if (inventoryItemType != null) {
            task.a(RoundedRect.a(floatValue5, floatValue4, floatValue, floatValue, 2.5F, GuiColors.a(value3, 0.16F)));
         }

         task.a(RoundedRect.a(floatValue5, floatValue4, floatValue, floatValue, 2.5F, GuiColors.a(318767103, 0.07058824F * this.Tr.Ey())));
         if (inventoryItemType != null) {
            ItemIconRenderer.a(task3, inventoryItemType, floatValue5, floatValue4, floatValue, 1.0F);
         }
      }

      int value5 = 0;

      for (int value6 = 9; value6 < 36; value6++) {
         if (this.Tt.getSlot(value6) != null) {
            value5++;
         }
      }

      String text = value5 == 0 ? "Hotbar" : "Hotbar · " + value5 + " more in the inventory";
      float floatValue6 = floatValue4 + floatValue;
      GuiUtil.c(font, task2, text, 6.25F, floatValue2, floatValue6 + 6.5F, -7566190);
      this.Ts.f(floatValue2, floatValue6 + 13.0F, floatValue3, 18.0F);
      task.render();
      task2.render();
      ItemIconRenderer.j(task3);
      this.Ts.a(value, value2, value3);
      this.TW = bJ(this.width());
      super.render(value, value2);
   }

   @Override
   public void mouseClicked(int value, int value2, int value3) {
      float floatValue = bI(this.width());
      boolean flag = this.isInside(value, value2, this.x() + 8.0F, this.y() + 4.5F, this.width() - 16.0F, floatValue);
      if (value3 == 0 && (flag || this.Ts.p(value, value2, value3))) {
         this.getClickGui().kL().a(new InventoryLayoutOverlay());
      }

      super.mouseClicked(value, value2, value3);
   }

   private static float bI(float floatValue) {
      return (floatValue - 16.0F - 12.0F) / 9.0F;
   }

   private static float bJ(float floatValue) {
      return 4.5F + bI(floatValue) + 13.0F + 18.0F;
   }

   @Override
   public boolean qL() {
      return this.Tt.isVisible();
   }

   @Override
   public Setting AU() {
      return this.Tt;
   }
}
