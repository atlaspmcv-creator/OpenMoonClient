import com.google.gson.JsonObject;
import java.util.Locale;

public class InventoryLayoutOverlay implements Overlay {
   private static final int gridColumns = 9;
   private static final int gridRows = 3;
   private static final float panelPadding = 14.0F;
   private static final float WA = 22.0F;
   private static final float WB = 2.0F;
   private static final float WC = 6.0F;
   private static final float WD = 30.0F;
   private static final float WE = 14.0F;
   private static final float WF = 9.0F;
   private static final float WG = 8.0F;
   private static final float WH = 16.0F;
   private static final float WI = 20.0F;
   private static final float WJ = 10.0F;
   private static final float WK = 4.0F;
   private static final float WL = 3.0F;
   private static final float WM = 242.0F;
   private static final long WN = 3000L;
   private static final int WO = -1;
   private static final InventoryItemType[] WP = InventoryItemType.VALUES;
   private final Animation WQ = new Animation(160L, Easing.EASE_IN_OUT_CUBIC);
   private final SmoothAnimation[] WR = new SmoothAnimation[36];
   private final SmoothAnimation[] WS = new SmoothAnimation[WP.length];
   private final Button WT = new Button("Reset", null, Button.Style.SECONDARY);
   private final Button WU = new Button("Done", null, Button.Style.PRIMARY);
   private final InventoryLayoutSetting WV;
   private InventoryItemType WW;
   private int WX = -1;
   private boolean WY;
   private float WZ;
   private float dragStartY;
   private int QW;
   private int lastMouseY;
   private boolean closing;
   private long resetConfirmUntil;
   private float x;
   private float y;

   public InventoryLayoutOverlay() {
      this.WV = Settings.getInventory().getLayout();

      for (int value = 0; value < this.WR.length; value++) {
         this.WR[value] = new SmoothAnimation();
      }

      for (int value2 = 0; value2 < this.WS.length; value2++) {
         this.WS[value2] = new SmoothAnimation();
      }
   }

   @Override
   public void init() {
      this.WQ.setValue(0.0F);
      this.closing = false;
   }

   @Override
   public void C(int value, int value2) {
      this.QW = value;
      this.lastMouseY = value2;
      this.WQ.animateTo(0.0F, 1.0F, !this.closing);
      float floatValue = this.WQ.EE();
      if (!this.closing || !(floatValue <= 0.01F) && !this.WQ.EB()) {
         float floatValue2 = ClickGuiState.RF <= 0.0F ? 1.0F : ClickGuiState.RF;
         float floatValue3 = ClickGuiState.getGuiWidth();
         float floatValue4 = ClickGuiState.AA();
         this.x = floatValue3 / 2.0F - 121.0F;
         this.y = floatValue4 / 2.0F - height() / 2.0F;
         RenderTransform.setScale(floatValue2, floatValue2, 1.0F);
         RenderTransform.X(floatValue);
         RenderTask task = RenderTask.builder().shader(ShaderType.RECTANGLE).build();
         task.addDrawCommand(Rect.create(-1.0F, -1.0F, floatValue3 + 2.0F, floatValue4 + 2.0F, -1610612736));
         task.render();
         float floatValue5 = 0.94F + 0.06F * floatValue;
         float floatValue6 = (1.0F - floatValue5) / (2.0F * floatValue5 * floatValue2);
         RenderTransform.setScale(floatValue5 * floatValue2, floatValue5 * floatValue2, 1.0F);
         RenderTransform.setTranslate(floatValue6, floatValue6, 0.0F);

         try {
            this.D(value, value2);
         } finally {
            RenderTransform.resetAlpha();
            RenderTransform.resetScale();
            RenderTransform.resetTranslate();
         }
      } else {
         ClickGUI clickGUI = MoonClient.getInstance().getModuleManager().getByClass(ClickGUI.class);
         clickGUI.getClickGuiScreen().setOverlay((Overlay)null);
      }
   }

   private void D(int value, int value2) {
      int value3 = Settings.getTheme().getAccent().getValue() | 0xFF000000;
      Font font = MoonClient.getInstance().getMsdfFonts().getFont(FontType.INTER_SEMI_BOLD);
      Font font2 = MoonClient.getInstance().getMsdfFonts().getFont(FontType.INTER_MEDIUM);
      RenderTask task = RenderTask.builder().shader(ShaderType.ROUNDED_RECTANGLE).build();
      RenderTask task2 = RenderTask.builder().shader(ShaderType.OUTLINE_ROUNDED_RECTANGLE).build();
      RenderTask task3 = RenderTask.builder().shader(ShaderType.RECTANGLE).build();
      RenderTask task4 = ItemIconRenderer.createTask();
      RenderTask task5 = RenderTask.builder().shader(ShaderType.MSDF).font(font).build();
      RenderTask task6 = RenderTask.builder().shader(ShaderType.MSDF).font(font2).build();
      float floatValue = height();
      float floatValue2 = this.x + 14.0F;
      float floatValue3 = 214.0F;
      task.addDrawCommand(RoundedRect.of(this.x, this.y, 242.0F, floatValue, 10.0F, -15066598));
      task2.addDrawCommand(RoundedOutline.create(this.x - 0.5F, this.y - 0.5F, 243.0F, floatValue + 1.0F, 10.0F, 0.25F, -12763843));
      GuiUtil.drawText(font, task5, "Inventory layout", 11.0F, floatValue2, this.y + 14.0F + 6.0F, -1);
      GuiUtil.drawText(font2, task6, "Where items get sorted to and picked from", 6.75F, floatValue2, this.y + 14.0F + 20.0F, -6052957);
      this.renderSectionLabel(font, task5, "Inventory", this.getInventoryLabelY() - 14.0F);
      this.renderSectionLabel(font, task5, "Items", this.getItemsSectionY() - 14.0F);
      task3.addDrawCommand(Rect.create(floatValue2, this.getItemsSectionY() - 14.0F - 4.0F, floatValue3, 0.5F, 419430399));
      int value4 = this.G(value, value2);
      int value5 = this.H(value, value2);

      for (int value6 = 0; value6 < 36; value6++) {
         float floatValue4 = this.getSlotX(value6);
         float floatValue5 = this.getSlotY(value6);
         InventoryItemType inventoryItemType = this.WV.getSlot(value6);
         boolean flag = value6 == this.WX;
         SmoothAnimation smoothAnimation = this.WR[value6];
         smoothAnimation.update(value6 == value4 ? 1.0F : 0.0F, 0.4F);
         task.addDrawCommand(RoundedRect.of(floatValue4, floatValue5, 22.0F, 22.0F, 4.0F, 1342177280));
         if (inventoryItemType != null && !flag) {
            task.addDrawCommand(RoundedRect.of(floatValue4, floatValue5, 22.0F, 22.0F, 4.0F, GuiColors.withAlpha(value3, 0.16F)));
         }

         this.renderSlotGlow(task, floatValue4, floatValue5, smoothAnimation.getValue());
         if (this.WW != null && smoothAnimation.getValue() > 0.01F) {
            task2.addDrawCommand(RoundedOutline.create(floatValue4 - 0.5F, floatValue5 - 0.5F, 23.0F, 23.0F, 4.5F, 0.5F, GuiColors.withAlpha(value3, smoothAnimation.getValue())));
         }

         if (inventoryItemType != null) {
            ItemIconRenderer.renderIcon(task4, inventoryItemType, floatValue4, floatValue5, 22.0F, flag ? 0.3F : 1.0F);
         }

         if (value6 < 9) {
            String text = String.valueOf(value6 + 1);
            GuiUtil.drawText(font2, task6, text, 6.0F, floatValue4 + 11.0F - font2.getStringWidth(text, 6.0F) / 2.0F, floatValue5 + 22.0F + 4.5F + 1.0F, -9539986);
         }
      }

      for (int value7 = 0; value7 < WP.length; value7++) {
         InventoryItemType inventoryItemType2 = WP[value7];
         float floatValue6 = this.getItemTypeX(value7);
         float floatValue7 = this.getItemTypeY(value7);
         boolean flag2 = this.WW == inventoryItemType2 && this.WX == -1;
         SmoothAnimation smoothAnimation2 = this.WS[value7];
         smoothAnimation2.update(value7 == value5 ? 1.0F : 0.0F, 0.4F);
         task.addDrawCommand(RoundedRect.of(floatValue6, floatValue7, 22.0F, 22.0F, 4.0F, flag2 ? GuiColors.withAlpha(value3, 0.3F) : 1342177280));
         this.renderSlotGlow(task, floatValue6, floatValue7, smoothAnimation2.getValue());
         if (flag2) {
            task2.addDrawCommand(RoundedOutline.create(floatValue6 - 0.5F, floatValue7 - 0.5F, 23.0F, 23.0F, 4.5F, 0.5F, value3));
         }

         boolean flag3 = inventoryItemType2.unique() && this.WV.contains(inventoryItemType2);
         ItemIconRenderer.renderIcon(task4, inventoryItemType2, floatValue6, floatValue7, 22.0F, flag3 && !flag2 ? 0.4F : 1.0F);
      }

      if (this.WW != null) {
         float floatValue8 = 24.0F;
         ItemIconRenderer.renderIcon(task4, this.WW, value - floatValue8 / 2.0F, value2 - floatValue8 / 2.0F, floatValue8, 0.9F);
      }

      String text2 = this.F(value4, value5);
      if (font2.getStringWidth(text2, 6.75F) > floatValue3) {
         text2 = font2.trimToWidth(text2, (int)(floatValue3 - font2.getStringWidth("...", 6.75F)), 6.75F, false) + "...";
      }

      GuiUtil.drawText(font2, task6, text2, 6.75F, floatValue2, this.getFooterY() + 8.0F, -7566190);
      boolean flag4 = System.currentTimeMillis() < this.resetConfirmUntil;
      this.WT.setText(flag4 ? "Click again to reset" : "Reset");
      float floatValue9 = this.y + floatValue - 14.0F - 20.0F;
      float floatValue10 = Math.max(56.0F, this.WU.DG());
      this.WU.setBounds(this.x + 242.0F - 14.0F - floatValue10, floatValue9, floatValue10, 20.0F);
      this.WT.setBounds(floatValue2, floatValue9, this.WT.DG(), 20.0F);
      task.render();
      task2.render();
      task3.render();
      task5.render();
      task6.render();
      this.WT.render(value, value2, value3);
      this.WU.render(value, value2, value3);
      ItemIconRenderer.render(task4);
   }

   private void renderSectionLabel(Font font, RenderTask task, String text, float floatValue) {
      GuiUtil.drawText(font, task, text.toUpperCase(Locale.ROOT), 6.5F, this.x + 14.0F, floatValue + 7.0F, -4934472);
   }

   private void renderSlotGlow(RenderTask task, float floatValue, float floatValue2, float floatValue3) {
      task.addDrawCommand(RoundedRect.of(floatValue, floatValue2, 22.0F, 22.0F, 4.0F, GuiColors.withAlpha(318767103, 0.07058824F * floatValue3)));
   }

   @Override
   public void mouseClicked(int value, int value2, int value3) {
      int value4 = this.toUnscaled(value);
      int value5 = this.toUnscaled(value2);
      if (!this.closing) {
         if (!this.isInsidePanel(value4, value5)) {
            if (this.WW != null) {
               this.clearDrag();
            } else {
               this.close();
            }
         } else {
            int value6 = this.G(value4, value5);
            int value7 = this.H(value4, value5);
            if (value3 == 1) {
               if (this.WW != null) {
                  this.clearDrag();
               } else if (value6 != -1) {
                  this.WV.clearSlot(value6);
               }
            } else if (value3 == 0) {
               if (this.WU.isClicked(value4, value5, value3)) {
                  this.close();
               } else if (this.WT.isClicked(value4, value5, value3)) {
                  this.resetLayout();
               } else if (this.WW != null) {
                  this.applyDrop(value6, value7, false);
               } else {
                  if (value6 != -1 && this.WV.getSlot(value6) != null) {
                     this.WW = this.WV.getSlot(value6);
                     this.WX = value6;
                     this.E(value4, value5);
                  } else if (value7 != -1) {
                     this.WW = WP[value7];
                     this.WX = -1;
                     this.E(value4, value5);
                  }
               }
            }
         }
      }
   }

   @Override
   public void mouseReleased(int value, int value2, int value3) {
      if (value3 == 0 && this.WY) {
         this.WY = false;
         int value4 = this.toUnscaled(value);
         int value5 = this.toUnscaled(value2);
         if (!(Math.abs(value4 - this.WZ) < 3.0F) || !(Math.abs(value5 - this.dragStartY) < 3.0F)) {
            this.applyDrop(this.G(value4, value5), this.H(value4, value5), true);
         }
      }
   }

   @Override
   public void keyTyped(char character, int value) {
   }

   private void applyDrop(int value, int value2, boolean flag) {
      if (value != -1) {
         if (this.WX != -1) {
            this.WV.swap(this.WX, value);
            this.clearDrag();
         } else {
            this.WV.setSlot(value, this.WW);
            if (this.WW.unique() || flag) {
               this.clearDrag();
            }
         }
      } else if (value2 == -1) {
         this.clearDrag();
      } else {
         if (this.WX != -1) {
            this.WV.clearSlot(this.WX);
            this.clearDrag();
         } else if (!flag && this.WW != WP[value2]) {
            this.WW = WP[value2];
         } else {
            this.clearDrag();
         }
      }
   }

   private void E(int value, int value2) {
      this.WY = true;
      this.WZ = value;
      this.dragStartY = value2;
   }

   private void clearDrag() {
      this.WW = null;
      this.WX = -1;
      this.WY = false;
   }

   private void close() {
      this.clearDrag();
      if (!this.closing) {
         this.closing = true;
         this.WQ.setValue(this.WQ.EE());
      }
   }

   private void resetLayout() {
      long longValue = System.currentTimeMillis();
      if (longValue >= this.resetConfirmUntil) {
         this.resetConfirmUntil = longValue + 3000L;
      } else {
         this.resetConfirmUntil = 0L;
         this.clearDrag();
         JsonObject jsonObject = Settings.getInventory().getDefaults().get(this.WV.getId());
         if (jsonObject != null) {
            this.WV.fromJson(jsonObject.deepCopy());
         }
      }
   }

   private String F(int value, int value2) {
      if (this.WW != null) {
         if (this.WX != -1) {
            return "Click a slot to move it, or the items to remove it";
         } else {
            return this.WW.unique()
               ? "Click a slot to place " + this.WW.displayName()
               : "Click slots to place " + this.WW.displayName() + ", right-click to stop";
         }
      } else if (value != -1) {
         InventoryItemType inventoryItemType = this.WV.getSlot(value);
         if (inventoryItemType != null) {
            return inventoryItemType.displayName() + " · drag to move, right-click to clear";
         } else {
            return value < 9 ? "Hotbar slot " + (value + 1) + " is free" : "Inventory slot is free";
         }
      } else if (value2 != -1) {
         InventoryItemType inventoryItemType2 = WP[value2];
         if (!inventoryItemType2.unique()) {
            return inventoryItemType2.displayName() + " can fill several slots";
         } else {
            return this.WV.contains(inventoryItemType2) ? inventoryItemType2.displayName() + " is placed, placing again moves it" : inventoryItemType2.displayName();
         }
      } else {
         return "Drag an item into a slot, or click it and then a slot";
      }
   }

   private boolean isInsidePanel(int value, int value2) {
      return value >= this.x && value <= this.x + 242.0F && value2 >= this.y && value2 <= this.y + height();
   }

   private int toUnscaled(int value) {
      float floatValue = ClickGuiState.RF <= 0.0F ? 1.0F : ClickGuiState.RF;
      return (int)(value / floatValue);
   }

   private int G(int value, int value2) {
      for (int value3 = 0; value3 < 36; value3++) {
         if (isInsideRect(value, value2, this.getSlotX(value3), this.getSlotY(value3))) {
            return value3;
         }
      }

      return -1;
   }

   private int H(int value, int value2) {
      for (int value3 = 0; value3 < WP.length; value3++) {
         if (isInsideRect(value, value2, this.getItemTypeX(value3), this.getItemTypeY(value3))) {
            return value3;
         }
      }

      return -1;
   }

   private static boolean isInsideRect(int value, int value2, float floatValue, float floatValue2) {
      return value >= floatValue && value <= floatValue + 22.0F && value2 >= floatValue2 && value2 <= floatValue2 + 22.0F;
   }

   private static int getItemRowCount() {
      return (WP.length + 9 - 1) / 9;
   }

   private static float getInventoryAreaHeight() {
      return 107.0F;
   }

   private static float getItemsAreaHeight() {
      int value = getItemRowCount();
      return value * 22.0F + (value - 1) * 2.0F;
   }

   private static float height() {
      return 58.0F + getInventoryAreaHeight() + 8.0F + 14.0F + getItemsAreaHeight() + 16.0F + 20.0F + 14.0F;
   }

   private float getInventoryLabelY() {
      return this.y + 14.0F + 30.0F + 14.0F;
   }

   private float getItemsSectionY() {
      return this.getInventoryLabelY() + getInventoryAreaHeight() + 8.0F + 14.0F;
   }

   private float getFooterY() {
      return this.getItemsSectionY() + getItemsAreaHeight();
   }

   private float getSlotX(int value) {
      int value2 = value < 9 ? value : (value - 9) % 9;
      return this.x + 14.0F + value2 * 24.0F;
   }

   private float getSlotY(int value) {
      if (value < 9) {
         return this.getInventoryLabelY() + 72.0F - 2.0F + 6.0F;
      }

      int value2 = (value - 9) / 9;
      return this.getInventoryLabelY() + value2 * 24.0F;
   }

   private float getItemTypeX(int value) {
      return this.x + 14.0F + value % 9 * 24.0F;
   }

   private float getItemTypeY(int value) {
      return this.getItemsSectionY() + value / 9 * 24.0F;
   }
}
