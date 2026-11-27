public class InventoryLayoutSettingWidget extends SettingComponent {
   private static final int slotCount = 9;
   private static final float slotGap = 1.5F;
   private static final float cornerRadius = 2.5F;
   private static final float textOffset = 13.0F;
   private static final float buttonHeight = 18.0F;
   private final SmoothAnimation hoverAnimation = new SmoothAnimation();
   private final Button editButton = new Button("Edit layout", null, Button.Style.SECONDARY);
   private final InventoryLayoutSetting setting;

   public InventoryLayoutSettingWidget(Expandable expandable, InventoryLayoutSetting inventoryLayoutSetting, float floatValue, float floatValue2, float floatValue3) {
      super(expandable, floatValue, floatValue2, floatValue3, 0.0F);
      this.setting = inventoryLayoutSetting;
      this.TW = widgetHeight(floatValue3);
   }

   @Override
   public void render(int value, int value2) {
      float floatValue = slotSize(this.width());
      float floatValue2 = this.x() + 8.0F;
      float floatValue3 = this.width() - 16.0F;
      float floatValue4 = this.y() + 4.5F;
      int value3 = this.getAccentColor() | 0xFF000000;
      Font font = MoonClient.getInstance().getMsdfFonts().getFont(FontType.INTER_MEDIUM);
      RenderTask task = RenderTask.builder().shader(ShaderType.ROUNDED_RECTANGLE).build();
      RenderTask task2 = RenderTask.builder().shader(ShaderType.MSDF).font(font).build();
      RenderTask task3 = ItemIconRenderer.createTask();
      this.hoverAnimation.update(this.isInside(value, value2, floatValue2, floatValue4, floatValue3, floatValue) ? 1.0F : 0.0F, 0.4F);

      for (int value4 = 0; value4 < 9; value4++) {
         float floatValue5 = floatValue2 + value4 * (floatValue + 1.5F);
         InventoryItemType inventoryItemType = this.setting.getSlot(value4);
         task.addDrawCommand(RoundedRect.of(floatValue5, floatValue4, floatValue, floatValue, 2.5F, 1342177280));
         if (inventoryItemType != null) {
            task.addDrawCommand(RoundedRect.of(floatValue5, floatValue4, floatValue, floatValue, 2.5F, GuiColors.withAlpha(value3, 0.16F)));
         }

         task.addDrawCommand(RoundedRect.of(floatValue5, floatValue4, floatValue, floatValue, 2.5F, GuiColors.withAlpha(318767103, 0.07058824F * this.hoverAnimation.getValue())));
         if (inventoryItemType != null) {
            ItemIconRenderer.renderIcon(task3, inventoryItemType, floatValue5, floatValue4, floatValue, 1.0F);
         }
      }

      int value5 = 0;

      for (int value6 = 9; value6 < 36; value6++) {
         if (this.setting.getSlot(value6) != null) {
            value5++;
         }
      }

      String text = value5 == 0 ? "Hotbar" : "Hotbar · " + value5 + " more in the inventory";
      float floatValue6 = floatValue4 + floatValue;
      GuiUtil.drawText(font, task2, text, 6.25F, floatValue2, floatValue6 + 6.5F, -7566190);
      this.editButton.setBounds(floatValue2, floatValue6 + 13.0F, floatValue3, 18.0F);
      task.render();
      task2.render();
      ItemIconRenderer.render(task3);
      this.editButton.render(value, value2, value3);
      this.TW = widgetHeight(this.width());
      super.render(value, value2);
   }

   @Override
   public void mouseClicked(int value, int value2, int value3) {
      float floatValue = slotSize(this.width());
      boolean flag = this.isInside(value, value2, this.x() + 8.0F, this.y() + 4.5F, this.width() - 16.0F, floatValue);
      if (value3 == 0 && (flag || this.editButton.isClicked(value, value2, value3))) {
         this.getClickGui().getClickGuiScreen().setOverlay(new InventoryLayoutOverlay());
      }

      super.mouseClicked(value, value2, value3);
   }

   private static float slotSize(float floatValue) {
      return (floatValue - 16.0F - 12.0F) / 9.0F;
   }

   private static float widgetHeight(float floatValue) {
      return 4.5F + slotSize(floatValue) + 13.0F + 18.0F;
   }

   @Override
   public boolean isVisible() {
      return this.setting.isVisible();
   }

   @Override
   public Setting AU() {
      return this.setting;
   }
}
