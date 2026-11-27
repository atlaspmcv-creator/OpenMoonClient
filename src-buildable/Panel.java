import lombok.Generated;
import org.lwjgl.input.e;

public abstract class Panel extends GuiComponent {
   public static final float XF = 28.0F;
   public static final float XG = 4.0F;
   public static final float XH = 32.0F;
   protected static final float XI = 13.0F;
   private static final float XJ = 8.0F;
   protected static final int XK = -1073741824;
   private static final float XL = 550.0F;
   private static final float XM = 8.0F;
   private static final float XN = 23.0F;
   private static final long XO = 700L;
   private static final long XP = 450L;
   private static final long XQ = 600L;
   private final SmoothAnimation XR = new SmoothAnimation();
   private final SmoothAnimation XS = new SmoothAnimation();
   private final SmoothAnimation XT = new SmoothAnimation();
   private final SmoothAnimation XU = new SmoothAnimation();
   private final Animation XV = new Animation(200L, Easing.EASE_IN_OUT_CUBIC);
   private final ExpandAnimation XW = new ExpandAnimation();
   private int XX;
   private boolean XY;
   private boolean dragging;
   private float dragOffsetX;
   private float dragOffsetY;
   private float lastDragX;
   private float lastDragY;
   private long hoverStartTime;
   private long badgeHoverStartTime;
   private boolean tooltipVisible;
   private boolean badgeHovered;
   private float badgeX;
   private float badgeY;
   private float badgeWidth;
   private float badgeHeight;
   private int hoveredX = -1073741824;
   private int hoveredY = -1073741824;
   private long scrollTime;
   private float customHeight = -1.0F;
   private boolean selected;
   private boolean hovered;
   private final Tooltip tooltip = new Tooltip(null) {
      @Override
      protected String getDescription() {
         return Panel.this.CV();
      }

      @Override
      public boolean shouldShow() {
         return Panel.this.tooltipVisible;
      }
   };

   protected Panel(float floatValue, float floatValue2, float floatValue3, float floatValue4) {
      super(floatValue, floatValue2, floatValue3, floatValue4);
      this.XV.EH();
   }

   protected abstract String icon();

   protected abstract String title();

   protected abstract float BX();

   protected abstract void layoutChildren(float floatValue);

   protected abstract void y(int value, int value2);

   protected Panel.HeaderBadge BH() {
      return null;
   }

   protected boolean isHeaderBadgeClickable() {
      return false;
   }

   protected String getBadgeTooltipTitle() {
      return null;
   }

   protected String getBadgeTooltipText() {
      return null;
   }

   protected String BC() {
      return null;
   }

   protected int CL() {
      return -870704614;
   }

   protected int CM() {
      return -12763843;
   }

   protected float CN() {
      return 0.25F;
   }

   protected int headerIconColor(int value) {
      return value;
   }

   protected int separatorColor(float floatValue) {
      return GuiColors.withAlpha(419430399, 0.09411765F * floatValue);
   }

   protected void z(int value, int value2) {
   }

   protected void B(int value, int value2) {
   }

   protected void onContentClicked(int value, int value2, int value3) {
   }

   protected void onContentReleased(int value, int value2, int value3) {
   }

   protected void onContentKeyTyped(char character, int value) {
   }

   protected boolean BY() {
      return false;
   }

   @Override
   public void renderBackground(boolean flag) {
      RenderTask task = RenderTask.builder().shader(ShaderType.ROUNDED_RECTANGLE).build();
      task.addDrawCommand(RoundedRect.of(this.x(), this.y(), this.width(), this.height(), 13.0F, flag ? -872415232 : -1));
      task.render();
   }

   @Override
   public void AC() {
      if (this.DA() != this.x() || this.DB() != this.y() || this.DC() != this.width() || this.DD() != this.height()) {
         this.getEffectsManager().getBlurRenderer().y(true);
         this.getEffectsManager().getShadowRenderer().invalidate();
         this.setCachedX(this.x());
         this.setCachedY(this.y());
         this.setCachedWidth(this.width());
         this.setCachedHeight(this.height());
      }

      super.AC();
   }

   @Override
   public void render(int value, int value2) {
      if (this.CR() >= 1.0F) {
         this.CX();
         this.layoutChildren(this.CU());
         this.z(this.hoveredX, this.hoveredY);
         StencilUtil.clear();
      }

      super.render(value, value2);
   }

   @Override
   public void renderHighlight(int value, int value2) {
      if (this.CR() >= 1.0F) {
         this.CX();
         this.layoutChildren(this.CU());
         this.B(this.hoveredX, this.hoveredY);
         StencilUtil.clear();
      }

      this.CT();
      super.renderHighlight(value, value2);
   }

   @Override
   public void mouseDragged(int value, int value2) {
      if (this.dragging) {
         float floatValue = value - this.dragOffsetX;
         float floatValue2 = value2 - this.dragOffsetY;
         if (!this.DE() && (Math.abs(floatValue - this.lastDragX) > 2.0F || Math.abs(floatValue2 - this.lastDragY) > 2.0F)) {
            this.setMoved(true);
         }

         if (this.DE()) {
            this.setX(floatValue);
            this.setY(floatValue2);
         }
      }

      this.CW();
      float floatValue3 = this.BX();
      float floatValue4 = this.CR();
      boolean flag = !this.XY && floatValue3 > floatValue4 + 0.5F;
      float floatValue5 = Math.max(0.0F, floatValue3 - floatValue4);
      this.XX = flag ? (int)Math.max(0.0F, Math.min(this.XX, floatValue5)) : 0;
      this.XR.update(this.XX, 0.4F);
      if (this.XR.getValue() > this.XX) {
         this.XR.setValue(Math.max(0.0F, Math.min(this.XR.getValue(), floatValue5)));
      }

      boolean flag2 = this.J(value, value2);
      boolean flag3 = this.selected && this.hovered;
      boolean flag4 = flag2 ? !e.kU(0) || flag3 : flag3;
      this.hoveredX = flag4 ? value : -1073741824;
      this.hoveredY = flag4 ? value2 : -1073741824;
      this.K(value, value2);
      if (this.CR() >= 1.0F) {
         this.CX();
         this.layoutChildren(this.CU());
         this.y(this.hoveredX, this.hoveredY);
         StencilUtil.clear();
      }

      long longValue = System.currentTimeMillis() - this.scrollTime;
      float floatValue6 = longValue < 600L ? 1.0F - (float)longValue / 600.0F * ((float)longValue / 600.0F) : 0.0F;
      int value3 = this.dragging ? GuiColors.withAlpha(-1, 0.35F) : this.CM();
      if (floatValue6 > 0.0F) {
         value3 = GuiColors.lerpColor(value3, this.getAccentColor() | 0xFF000000, floatValue6);
      }

      RenderTask task = RenderTask.builder().shader(ShaderType.OUTLINE_ROUNDED_RECTANGLE).build();
      task.addDrawCommand(RoundedOutline.create(this.x() - 0.5F, this.y() - 0.5F, this.width() + 1.0F, this.height() + 1.0F, 13.0F, this.CN() + 0.5F * floatValue6, value3));
      task.render();
      this.XS.update(flag ? (flag2 ? 1.0F : 0.45F) : 0.0F, 0.3F);
      if (this.XS.getValue() > 0.01F && floatValue5 > 0.0F) {
         float floatValue7 = this.y() + 32.0F + 1.0F;
         float floatValue8 = floatValue4 - 1.0F - 8.0F;
         if (floatValue8 > 10.0F) {
            float floatValue9 = Math.min(floatValue8, Math.max(14.0F, floatValue8 * (floatValue4 / floatValue3)));
            float floatValue10 = Math.max(0.0F, Math.min(1.0F, this.XR.getValue() / floatValue5));
            float floatValue11 = floatValue7 + (floatValue8 - floatValue9) * floatValue10;
            RenderTask task2 = RenderTask.builder().shader(ShaderType.ROUNDED_RECTANGLE).build();
            task2.addDrawCommand(RoundedRect.of(this.x() + this.width() - 4.0F, floatValue11, 2.0F, floatValue9, 1.0F, GuiColors.withAlpha(-1, 0.35F * this.XS.getValue())));
            this.CX();
            task2.render();
            StencilUtil.clear();
         }
      }

      this.XV.animateTo(0.0F, 1.0F, this.XY);
      super.mouseDragged(value, value2);
   }

   @Override
   public void mouseClicked(int value, int value2, int value3) {
      boolean flag = this.isInside(value, value2, this.x(), this.y(), this.width(), 28.0F);
      if (flag) {
         Panel.HeaderBadge headerBadge = this.BH();
         boolean flag2 = headerBadge != null && headerBadge.interactive() && this.isInside(value, value2, this.badgeX, this.badgeY, this.badgeWidth, this.badgeHeight);
         if (value3 == 0 && flag2 && this.isHeaderBadgeClickable()) {
            this.badgeHoverStartTime = 0L;
         } else if (value3 == 0) {
            this.dragging = true;
            this.dragOffsetX = value - this.x();
            this.dragOffsetY = value2 - this.y();
            this.lastDragX = this.x();
            this.lastDragY = this.y();
         } else if (value3 == 1) {
            this.setExpanded(!this.XY);
         }
      }

      boolean flag3 = !this.XY && this.isInside(value, value2, this.x(), this.y() + 32.0F, this.width(), this.CR());
      if (value3 == 0) {
         this.hovered = flag3;
      }

      this.onContentClicked(flag3 ? value : -1073741824, flag3 ? value2 : -1073741824, value3);
      super.mouseClicked(value, value2, value3);
   }

   @Override
   public void mouseReleased(int value, int value2, int value3) {
      this.dragging = false;
      this.onContentReleased(value, value2, value3);
      super.mouseReleased(value, value2, value3);
   }

   @Override
   public void keyTyped(char character, int value) {
      this.onContentKeyTyped(character, value);
      super.keyTyped(character, value);
   }

   @Override
   public boolean AD() {
      return this.BY();
   }

   public void setExpanded(boolean flag) {
      if (this.XY != flag) {
         this.XY = flag;
         this.XV.setValue(flag ? 0.0F : 1.0F);
         if (this.XW.getValue() <= 0.01F) {
            this.XV.setCurrentValue(flag ? 1.0F : 0.0F);
            this.XV.EH();
         }
      }
   }

   public void scroll(int value) {
      if (value != 0 && !this.XY && !(this.BX() <= this.CR() + 0.5F)) {
         this.XX += value > 0 ? -23 : 23;
      }
   }

   public void CO() {
      this.XX = 0;
      this.XR.setValue(0.0F);
   }

   protected void ensureVisible(float floatValue, float floatValue2) {
      float floatValue3 = this.CR();
      if (floatValue < this.XX) {
         this.XX = (int)Math.max(0.0F, floatValue);
      } else if (floatValue2 > this.XX + floatValue3) {
         this.XX = (int)Math.ceil(floatValue2 - floatValue3);
      }
   }

   protected void scrollBy(float floatValue) {
      this.XX = (int)Math.max(0.0F, this.XX + floatValue);
      this.XR.setValue(Math.max(0.0F, this.XR.getValue() + floatValue));
   }

   public void CP() {
      this.scrollTime = System.currentTimeMillis();
   }

   public void CQ() {
      this.dragging = false;
   }

   public boolean J(int value, int value2) {
      return this.DF() && !this.XY && this.isInside(value, value2, this.x(), this.y() + 32.0F, this.width(), this.CR());
   }

   public float CR() {
      return Math.max(0.0F, this.height() - 32.0F);
   }

   public float CS() {
      return 28.0F + Math.min(522.0F, this.BX() + 4.0F) * (1.0F - this.XV.EE());
   }

   public void CT() {
      if (this.customHeight > 0.0F) {
         this.setHeight(Math.max(28.0F, Math.min(this.customHeight, this.CS())));
      } else {
         float floatValue = Math.max(ClickGuiState.AA() - this.y() - 8.0F, 150.0F);
         float floatValue2 = Math.min(floatValue, Math.min(550.0F, this.BX() + 28.0F + 4.0F));
         float floatValue3 = Math.max(0.0F, floatValue2 - 28.0F);
         this.setHeight(28.0F + floatValue3 * (1.0F - this.XV.EE()));
      }
   }

   protected float CU() {
      return this.y() + 32.0F - this.XR.getValue();
   }

   protected int getAccentColor() {
      return Settings.getTheme().getAccent().getValue();
   }

   protected void showTooltip(Tooltip tooltip, int value, int value2) {
      ClickGUI clickGUI = MoonClient.getInstance().getModuleManager().getByClass(ClickGUI.class);
      if (clickGUI.getClickGuiScreen() != null) {
         clickGUI.getClickGuiScreen().setTooltipRequest(new TooltipRequest(tooltip, value, value2));
      }
   }

   protected void showTooltipText(String text, final String text2, int value, int value2) {
      this.showTooltip(new Tooltip(text) {
         @Override
         protected String getDescription() {
            return text2;
         }

         @Override
         public boolean shouldShow() {
            return true;
         }
      }, value, value2);
   }

   private void K(int value, int value2) {
      Font font = MoonClient.getInstance().getMsdfFonts().getFont(FontType.INTER_SEMI_BOLD);
      Font font2 = MoonClient.getInstance().getMsdfFonts().getFont(FontType.INTER_MEDIUM);
      Font font3 = MoonClient.getInstance().getMsdfFonts().getFont(FontType.MATERIAL_ICONS);
      RenderTask task = RenderTask.builder().shader(ShaderType.ROUNDED_RECTANGLE).build();
      RenderTask task2 = RenderTask.builder().shader(ShaderType.RECTANGLE).build();
      RenderTask task3 = RenderTask.builder().shader(ShaderType.MSDF).font(font).build();
      RenderTask task4 = RenderTask.builder().shader(ShaderType.MSDF).font(font2).build();
      RenderTask task5 = RenderTask.builder().shader(ShaderType.MSDF).font(font3).build();
      boolean flag = this.DF() && this.isInside(value, value2, this.x(), this.y(), this.width(), 28.0F);
      this.XT.update(!flag && !this.dragging ? 0.0F : 1.0F, 0.35F);
      float floatValue = 1.0F - this.XV.EE();
      task.addDrawCommand(RoundedRect.of(this.x(), this.y(), this.width(), this.height(), 13.0F, this.CL()));
      RoundedRect roundedRect = RoundedRect.of(this.x(), this.y(), this.width(), 28.0F, 13.0F, GuiColors.withAlpha(-1, 0.04F * this.XT.getValue()));
      if (floatValue > 0.05F) {
         roundedRect.W(false);
         roundedRect.X(false);
      }

      task.addDrawCommand(roundedRect);
      int value3 = GuiColors.lerpColor(-570425345, -1, this.XT.getValue());
      float floatValue2 = this.y() + 14.0F;
      String text = this.icon();
      font3.drawText(task5, text, 12.0F, this.x() + 10.0F, TextUtil.centerYForText(font3, text, 12.0F, floatValue2), this.headerIconColor(value3));
      font.drawText(task3, this.title(), 12.0F, this.x() + 10.0F + font3.getStringWidth(text, 12.0F) + 6.0F, TextUtil.centerY(font, 12.0F, floatValue2), value3);
      Panel.HeaderBadge headerBadge = this.BH();
      this.badgeHovered = false;
      if (headerBadge != null) {
         float floatValue3 = 6.5F;
         float floatValue4 = headerBadge.icon() == null ? 0.0F : font3.getStringWidth(headerBadge.icon(), 7.5F) + 2.0F;
         this.badgeHeight = 12.0F;
         this.badgeWidth = floatValue4 + font2.getStringWidth(headerBadge.text(), floatValue3) + 8.0F;
         this.badgeX = this.x() + this.width() - 9.0F - this.badgeWidth;
         this.badgeY = floatValue2 - this.badgeHeight / 2.0F;
         this.badgeHovered = headerBadge.interactive() && flag && !this.dragging && this.isInside(value, value2, this.badgeX, this.badgeY, this.badgeWidth, this.badgeHeight);
         this.XU.update(this.badgeHovered ? 1.0F : 0.0F, 0.35F);
         float floatValue5 = headerBadge.interactive() ? this.XU.getValue() : 0.0F;
         task.addDrawCommand(RoundedRect.of(this.badgeX, this.badgeY, this.badgeWidth, this.badgeHeight, 4.0F, GuiColors.lerpColor(headerBadge.background(), GuiColors.lerpColor(headerBadge.background(), -1, 0.12F), floatValue5)));
         int value4 = GuiColors.lerpColor(headerBadge.foreground(), -1, floatValue5);
         if (headerBadge.icon() != null) {
            font3.drawText(task5, headerBadge.icon(), 7.5F, this.badgeX + 4.0F, TextUtil.centerYForText(font3, headerBadge.icon(), 7.5F, floatValue2), value4);
         }

         font2.drawText(task4, headerBadge.text(), floatValue3, this.badgeX + 4.0F + floatValue4, TextUtil.centerY(font2, floatValue3, floatValue2), value4);
      }

      if (floatValue > 0.01F) {
         task2.addDrawCommand(Rect.create(this.x() + 8.0F, this.y() + 28.0F - 0.5F, this.width() - 16.0F, 0.5F, this.separatorColor(floatValue)));
      }

      task.render();
      task2.render();
      task5.render();
      task3.render();
      task4.render();
      long longValue = System.currentTimeMillis();
      if (this.badgeHovered) {
         if (this.badgeHoverStartTime == 0L) {
            this.badgeHoverStartTime = longValue;
         }
      } else {
         this.badgeHoverStartTime = 0L;
      }

      if (!flag || this.dragging || this.badgeHovered) {
         this.hoverStartTime = 0L;
      } else if (this.hoverStartTime == 0L) {
         this.hoverStartTime = longValue;
      }

      this.tooltipVisible = this.hoverStartTime != 0L && longValue - this.hoverStartTime > 700L;
      if (this.badgeHoverStartTime != 0L && longValue - this.badgeHoverStartTime > 450L && this.getBadgeTooltipTitle() != null) {
         this.showTooltipText(this.getBadgeTooltipTitle(), this.getBadgeTooltipText(), value, value2);
      } else if (this.tooltipVisible) {
         String text2 = this.BC();
         if (text2 == null) {
            this.showTooltip(this.tooltip, value, value2);
         } else {
            this.showTooltipText(text2, this.CV(), value, value2);
         }
      }
   }

   private String CV() {
      return "Drag to move   |   Right-click to " + (this.XY ? "expand" : "collapse");
   }

   private void CW() {
      float floatValue = ClickGuiState.getGuiWidth();
      float floatValue2 = ClickGuiState.AA();
      this.setX(Math.max(-this.width() + 40.0F, Math.min(this.x(), floatValue - 40.0F)));
      this.setY(Math.max(0.0F, Math.min(this.y(), floatValue2 - 28.0F)));
   }

   private void CX() {
      float floatValue = RenderTransform.getAlpha();
      RenderTransform.X(1.0F);
      StencilUtil.beginMask(false);
      RenderTask task = RenderTask.builder().shader(ShaderType.ROUNDED_RECTANGLE).build();
      RoundedRect roundedRect = RoundedRect.of(this.x() + 0.5F, this.y() + 32.0F, this.width() - 1.0F, this.height() - 32.0F - 0.5F, 13.0F, -1);
      roundedRect.U(false);
      roundedRect.V(false);
      roundedRect.Y(false);
      task.addDrawCommand(roundedRect);
      SdfShadow.runGuarded(task::render);
      StencilUtil.endMask(true);
      RenderTransform.X(floatValue);
   }

   @Generated
   public SmoothAnimation CY() {
      return this.XR;
   }

   @Generated
   public SmoothAnimation CZ() {
      return this.XS;
   }

   @Generated
   public SmoothAnimation getHeaderHoverAnimation() {
      return this.XT;
   }

   @Generated
   public SmoothAnimation getBadgeHoverAnimation() {
      return this.XU;
   }

   @Generated
   public Animation getCollapseAnimation() {
      return this.XV;
   }

   @Generated
   public ExpandAnimation getExpandAnimation() {
      return this.XW;
   }

   @Generated
   public int getScrollOffset() {
      return this.XX;
   }

   @Generated
   public boolean isExpanded() {
      return this.XY;
   }

   @Generated
   public boolean isDragging() {
      return this.dragging;
   }

   @Generated
   public float getDragOffsetX() {
      return this.dragOffsetX;
   }

   @Generated
   public float getDragOffsetY() {
      return this.dragOffsetY;
   }

   @Generated
   public float getLastDragX() {
      return this.lastDragX;
   }

   @Generated
   public float getLastDragY() {
      return this.lastDragY;
   }

   @Generated
   public long getHoverStartTime() {
      return this.hoverStartTime;
   }

   @Generated
   public long getBadgeHoverStartTime() {
      return this.badgeHoverStartTime;
   }

   @Generated
   public boolean isTooltipVisible() {
      return this.tooltipVisible;
   }

   @Generated
   public boolean isBadgeHovered() {
      return this.badgeHovered;
   }

   @Generated
   public float getBadgeX() {
      return this.badgeX;
   }

   @Generated
   public float getBadgeY() {
      return this.badgeY;
   }

   @Generated
   public float getBadgeWidth() {
      return this.badgeWidth;
   }

   @Generated
   public float getBadgeHeight() {
      return this.badgeHeight;
   }

   @Generated
   public int getHoveredX() {
      return this.hoveredX;
   }

   @Generated
   public int getHoveredY() {
      return this.hoveredY;
   }

   @Generated
   public long getScrollTime() {
      return this.scrollTime;
   }

   @Generated
   public float getCustomHeight() {
      return this.customHeight;
   }

   @Generated
   public boolean isSelected() {
      return this.selected;
   }

   @Generated
   public boolean isHovered() {
      return this.hovered;
   }

   @Generated
   public Tooltip getTooltip() {
      return this.tooltip;
   }

   @Generated
   public Panel setCustomHeight(float floatValue) {
      this.customHeight = floatValue;
      return this;
   }

   @Generated
   public Panel setSelected(boolean flag) {
      this.selected = flag;
      return this;
   }

   @Generated
   public Panel setHovered(boolean flag) {
      this.hovered = flag;
      return this;
   }

   public record HeaderBadge(String icon, String text, int background, int foreground, boolean interactive) {
   }
}
