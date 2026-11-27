import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import lombok.Generated;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.ChatAllowedCharacters;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.input.d;
import org.lwjgl.input.e;

public class AccountManagerScreen extends GuiScreen {
   private static final float outerPadding = 20.0F;
   private static final float maxPanelWidth = 440.0F;
   private static final float cornerRadius = 13.0F;
   private static final float headerHeight = 42.0F;
   private static final float searchRowHeight = 30.0F;
   private static final float controlHeight = 20.0F;
   private static final float rowHeight = 30.0F;
   private static final float buttonHeight = 20.0F;
   private static final long doubleClickDelay = 400L;
   private static final long clearConfirmDelay = 3000L;
   private static final float listGap = 6.0F;
   private final ShadowRenderer shadow = new ShadowRenderer(6.0F);
   private final TextField searchField = new TextField("Search accounts", "\ue8b6");
   private final Button addButton = new Button("Add", "\ue145", Button.Style.PRIMARY);
   private final Button directButton = new Button("Direct Login", "\uea77", Button.Style.SECONDARY);
   private final Button randomButton = new Button(null, "\ue043", Button.Style.SECONDARY);
   private final Button clearButton = new Button(null, "\ue16c", Button.Style.SECONDARY);
   private final Button rowLoginButton = new Button(null, "\uea77", Button.Style.GHOST);
   private final Button rowDeleteButton = new Button(null, "\ue872", Button.Style.GHOST);
   private final SmoothAnimation scrollAnimation = new SmoothAnimation();
   private final SmoothAnimation scrollbarAlpha = new SmoothAnimation();
   private final List<Account> visibleAccounts = new ArrayList<>();
   private float panelX;
   private float panelY;
   private float panelWidth;
   private float panelHeight;
   private float listTop;
   private float listBottom;
   private float scrollTarget;
   private Account selected;
   private Account hovered;
   private Account lastClicked;
   private long lastClickTime;
   private long clearArmedUntil;
   private int lastAccountCount = -1;
   private AccountDialog dialog;
   private Object tooltipOwner;
   private String tooltipText;
   private long tooltipSince;
   private Object pendingTooltipOwner;
   private String pendingTooltipText;

   public void drawPanelBackground() {
      if (this.mc.currentScreen == this) {
         RenderTask task = RenderTask.builder().shader(ShaderType.ROUNDED_RECTANGLE).build();
         if (this.dialog != null) {
            task.addDrawCommand(RoundedRect.of(this.dialog.x(), this.dialog.y(), 236.0F, this.dialog.height(), 10.0F, -872415232));
         } else {
            task.addDrawCommand(RoundedRect.of(this.panelX, this.panelY, this.panelWidth, this.panelHeight, 13.0F, -872415232));
         }

         task.render();
      }
   }

   public void initGui() {
      this.shadow.callback(booleanValue -> this.drawPanelBackground());
      this.searchField.clearable(true);
      this.searchField.setFocused(false);
      this.dialog = null;
      this.clearArmedUntil = 0L;
      d.er(true);
      super.initGui();
   }

   public void onGuiClosed() {
      d.er(false);
      super.onGuiClosed();
   }

   public void drawScreen(int value, int value2, float floatValue) {
      if (this.dialog != null && this.dialog.isClosed()) {
         this.dialog = null;
      }

      int value3 = getAccentColor();
      this.updateLayout();
      this.updateVisibleAccounts();
      boolean flag = this.dialog != null;
      int value4 = flag ? -1073741824 : value;
      int value5 = flag ? -1073741824 : value2;
      GlStateManager.RH();
      GlStateManager.blendFunc(770, 771);
      GlStateManager.LH();
      RenderTask task = RenderTask.builder().shader(ShaderType.GRADIENT).build();
      task.addDrawCommand(GradientRect.of(-1.0F, -1.0F, this.width + 2, this.height + 2, -15461354, -16053492, true));
      task.render();
      this.renderHeader(value4, value5, value3);
      this.updateButtons(value4, value5, value3);
      this.renderAccountList(value4, value5, value3);
      if (this.dialog != null) {
         RenderTask task2 = RenderTask.builder().shader(ShaderType.RECTANGLE).build();
         task2.addDrawCommand(Rect.create(-1.0F, -1.0F, this.width + 2, this.height + 2, -1610612736));
         task2.render();
         this.dialog.layout((float)this.width, (float)this.height);
         this.dialog.render(value, value2, value3);
      }

      super.drawScreen(value, value2, floatValue);
      GlStateManager.RH();
      GlStateManager.blendFunc(1, 0);
      GlStateManager.disableDepth();
      this.shadow.invalidate();
      this.shadow.renderLayer();
      GlStateManager.enableDepth();
      GlStateManager.blendFunc(770, 771);
      this.renderTooltip(value, value2);
   }

   private void updateLayout() {
      this.panelWidth = Math.min(this.width - 40.0F, 440.0F);
      this.panelHeight = this.height - 40.0F;
      this.panelX = this.width / 2.0F - this.panelWidth / 2.0F;
      this.panelY = 20.0F;
      this.listTop = this.panelY + 42.0F + 30.0F + 6.0F;
      this.listBottom = this.panelY + this.panelHeight - 8.0F;
      float floatValue = this.panelY + 42.0F + 5.0F - 2.0F;
      float floatValue2 = this.panelX + this.panelWidth - 10.0F;
      boolean flag = System.currentTimeMillis() < this.clearArmedUntil;
      this.clearButton.setStyle(flag ? Button.Style.DANGER : Button.Style.SECONDARY);
      this.clearButton.setText(flag ? "Clear all?" : null);
      this.clearButton.setEnabled(!getAccountList().getAccounts().isEmpty());
      this.randomButton.setEnabled(!getAccountList().getAccounts().isEmpty());

      for (Button button : new Button[]{this.clearButton, this.randomButton, this.directButton, this.addButton}) {
         button.setBounds(0.0F, floatValue, 0.0F, 20.0F);
         float floatValue3 = button.DG();
         button.setBounds(floatValue2 - floatValue3, floatValue, floatValue3, 20.0F);
         floatValue2 -= floatValue3 + 5.0F;
      }

      this.searchField.setBounds(this.panelX + 10.0F, floatValue, floatValue2 - (this.panelX + 10.0F), 20.0F);
   }

   private void renderHeader(int value, int value2, int value3) {
      Font font = MoonClient.getInstance().getMsdfFonts().getFont(FontType.INTER_SEMI_BOLD);
      Font font2 = MoonClient.getInstance().getMsdfFonts().getFont(FontType.INTER_MEDIUM);
      RenderTask task = RenderTask.builder().shader(ShaderType.ROUNDED_RECTANGLE).build();
      RenderTask task2 = RenderTask.builder().shader(ShaderType.RECTANGLE).build();
      RenderTask task3 = RenderTask.builder().shader(ShaderType.OUTLINE_ROUNDED_RECTANGLE).build();
      RenderTask task4 = RenderTask.builder().shader(ShaderType.MSDF).font(font).build();
      RenderTask task5 = RenderTask.builder().shader(ShaderType.MSDF).font(font2).build();
      task.addDrawCommand(RoundedRect.of(this.panelX, this.panelY, this.panelWidth, this.panelHeight, 13.0F, -15066598));
      task3.addDrawCommand(RoundedOutline.create(this.panelX - 0.5F, this.panelY - 0.5F, this.panelWidth + 1.0F, this.panelHeight + 1.0F, 13.0F, 0.25F, -12763843));
      task2.addDrawCommand(Rect.create(this.panelX + 8.0F, this.panelY + 42.0F + 30.0F, this.panelWidth - 16.0F, 0.5F, 419430399));
      String text = this.mc.getSession().getUsername();
      float floatValue = this.panelY + 21.0F + 2.0F;
      float floatValue2 = this.panelX + 12.0F + 26.0F + 8.0F;
      font.drawText(task4, "Account Manager", 11.0F, floatValue2, TextUtil.centerY(font, 11.0F, floatValue - 5.0F), -1);
      String text2 = "Logged in as ";
      font2.drawText(task5, text2, 6.75F, floatValue2, TextUtil.centerY(font2, 6.75F, floatValue + 7.0F), -9539986);
      font2.drawText(task5, text, 6.75F, floatValue2 + font2.getStringWidth(text2, 6.75F), TextUtil.centerY(font2, 6.75F, floatValue + 7.0F), -6052957);
      int value4 = getAccountList().getAccounts().size();
      String text3 = value4 + (value4 == 1 ? " account" : " accounts");
      float floatValue3 = font2.getStringWidth(text3, 6.5F);
      float floatValue4 = floatValue3 + 10.0F;
      float floatValue5 = this.panelX + this.panelWidth - 10.0F - floatValue4;
      task.addDrawCommand(RoundedRect.of(floatValue5, floatValue - 6.0F, floatValue4, 12.0F, 4.0F, 486539263));
      font2.drawText(task5, text3, 6.5F, floatValue5 + 5.0F, TextUtil.centerY(font2, 6.5F, floatValue), -6052957);
      task.render();
      task2.render();
      task3.render();
      task4.render();
      task5.render();
      this.drawPlayerHead(text, this.panelX + 12.0F, floatValue - 13.0F, 26.0F, null);
   }

   private void updateButtons(int value, int value2, int value3) {
      this.searchField.render(value, value2, value3);
      this.addButton.render(value, value2, value3);
      this.directButton.render(value, value2, value3);
      this.randomButton.render(value, value2, value3);
      this.clearButton.render(value, value2, value3);
      if (this.randomButton.L(value, value2)) {
         this.setTooltip(this.randomButton, "Log in to a random account");
      } else if (this.clearButton.L(value, value2) && this.clearButton.isEnabled()) {
         this.setTooltip(this.clearButton, this.clearButton.DH() == null ? "Remove all accounts" : "Click again to remove every account");
      }
   }

   private void renderAccountList(int value, int value2, int value3) {
      Font font = MoonClient.getInstance().getMsdfFonts().getFont(FontType.INTER_MEDIUM);
      float floatValue = this.listBottom - this.listTop;
      float floatValue2 = this.visibleAccounts.size() * 30.0F;
      float floatValue3 = Math.max(0.0F, floatValue2 - floatValue);
      this.scrollTarget = Math.max(0.0F, Math.min(this.scrollTarget, floatValue3));
      this.scrollAnimation.update(this.scrollTarget, 0.4F);
      float floatValue4 = Math.max(0.0F, Math.min(this.scrollAnimation.getValue(), floatValue3));
      boolean flag = value >= this.panelX && value <= this.panelX + this.panelWidth && value2 >= this.listTop && value2 <= this.listBottom;
      StencilUniforms stencilUniforms = StencilUniforms.of(this.panelX, this.listTop, this.panelWidth, floatValue);
      this.hovered = null;
      if (this.visibleAccounts.isEmpty()) {
         this.renderEmptyState(font);
      }

      RenderTask task = RenderTask.builder().shader(ShaderType.RECTANGLE).build();
      RenderTask task2 = RenderTask.builder().shader(ShaderType.GRADIENT).build();
      RenderTask task3 = RenderTask.builder().shader(ShaderType.ROUNDED_RECTANGLE).build();
      RenderTask task4 = RenderTask.builder().shader(ShaderType.MSDF).font(font).build();
      task.addUniformBinder(stencilUniforms);
      task2.addUniformBinder(stencilUniforms);
      task3.addUniformBinder(stencilUniforms);
      task4.addUniformBinder(stencilUniforms);
      Account account = MoonClient.getInstance().getAccount();
      float floatValue5 = this.panelX;
      float floatValue6 = this.panelWidth;
      ArrayList list = new ArrayList();
      ArrayList list2 = new ArrayList();

      for (int value4 = 0; value4 < this.visibleAccounts.size(); value4++) {
         Account account2 = this.visibleAccounts.get(value4);
         float floatValue7 = this.listTop + value4 * 30.0F - floatValue4;
         if (!(floatValue7 + 30.0F < this.listTop) && !(floatValue7 > this.listBottom)) {
            boolean flag2 = flag && value2 >= floatValue7 && value2 < floatValue7 + 30.0F;
            if (flag2) {
               this.hovered = account2;
               task.addDrawCommand(Rect.create(floatValue5, floatValue7, floatValue6, 30.0F, GuiColors.withAlpha(-1, 0.05F)));
            }

            if (account2 == this.selected) {
               task2.addDrawCommand(GradientRect.of(floatValue5, floatValue7, floatValue6, 30.0F, GuiColors.withAlpha(value3, 0.42F), GuiColors.withAlpha(value3, 0.08F), false));
            }

            float floatValue8 = floatValue7 + 15.0F;
            float floatValue9 = floatValue5 + 12.0F;
            list.add(new float[]{floatValue9, floatValue8 - 10.0F});
            list2.add(account2);
            float floatValue10 = floatValue9 + 20.0F + 8.0F;
            String text = account2.getData().name();
            font.drawText(task4, text, 8.0F, floatValue10, TextUtil.centerY(font, 8.0F, floatValue8 - 4.5F), -1);
            font.drawText(task4, getAccountTypeName(account2.getType()), 6.25F, floatValue10, TextUtil.centerY(font, 6.25F, floatValue8 + 6.0F), -9539986);
            float floatValue11 = floatValue5 + floatValue6 - 12.0F;
            if (flag2) {
               this.rowDeleteButton.setBounds(floatValue11 - 18.0F, floatValue8 - 9.0F, 18.0F, 18.0F);
               this.rowLoginButton.setBounds(floatValue11 - 18.0F - 22.0F, floatValue8 - 9.0F, 18.0F, 18.0F);
               floatValue11 -= 46.0F;
            }

            if (account2 == account) {
               String text2 = "Active";
               float floatValue12 = font.getStringWidth(text2, 6.25F) + 10.0F;
               task3.addDrawCommand(RoundedRect.of(floatValue11 - floatValue12, floatValue8 - 6.0F, floatValue12, 12.0F, 4.0F, GuiColors.withAlpha(value3, 0.3F)));
               font.drawText(task4, text2, 6.25F, floatValue11 - floatValue12 + 5.0F, TextUtil.centerY(font, 6.25F, floatValue8), -1);
            }
         }
      }

      task.render();
      task2.render();
      task3.render();
      task4.render();

      for (int value5 = 0; value5 < list.size(); value5++) {
         float[] floatValueArray = (float[])list.get(value5);
         this.drawPlayerHead(((Account)list2.get(value5)).getData().name(), floatValueArray[0], floatValueArray[1], 20.0F, stencilUniforms);
      }

      if (this.hovered != null) {
         this.rowLoginButton.setStyle(Button.Style.GHOST);
         this.rowLoginButton.render(value, value2, value3);
         this.rowDeleteButton.setStyle(this.rowDeleteButton.L(value, value2) ? Button.Style.DANGER : Button.Style.GHOST);
         this.rowDeleteButton.render(value, value2, value3);
         if (this.rowLoginButton.L(value, value2)) {
            this.setTooltip(this.rowLoginButton, "Log in");
         } else if (this.rowDeleteButton.L(value, value2)) {
            this.setTooltip(this.rowDeleteButton, "Remove account");
         }
      }

      this.scrollbarAlpha.update(floatValue3 > 0.0F ? (flag ? 1.0F : 0.45F) : 0.0F, 0.3F);
      if (this.scrollbarAlpha.getValue() > 0.01F && floatValue3 > 0.0F) {
         float floatValue13 = this.listTop + 2.0F;
         float floatValue14 = floatValue - 4.0F;
         float floatValue15 = Math.max(16.0F, floatValue14 * (floatValue / floatValue2));
         float floatValue16 = floatValue13 + (floatValue14 - floatValue15) * (floatValue4 / floatValue3);
         RenderTask task5 = RenderTask.builder().shader(ShaderType.ROUNDED_RECTANGLE).build();
         task5.addDrawCommand(RoundedRect.of(this.panelX + this.panelWidth - 5.0F, floatValue16, 2.0F, floatValue15, 1.0F, GuiColors.withAlpha(-1, 0.35F * this.scrollbarAlpha.getValue())));
         task5.render();
      }
   }

   private void renderEmptyState(Font font) {
      Font font2 = MoonClient.getInstance().getMsdfFonts().getFont(FontType.MATERIAL_ICONS);
      boolean flag = !this.searchField.text().isEmpty();
      float floatValue = this.panelX + this.panelWidth / 2.0F;
      float floatValue2 = this.listTop + (this.listBottom - this.listTop) / 2.0F - 10.0F;
      String text = flag ? "\ue8b6" : "\ue7fe";
      String text2 = flag ? "No matching accounts" : "No accounts yet";
      String text3 = flag ? "Try a different name" : "Click Add to save your first account";
      RenderTask task = RenderTask.builder().shader(ShaderType.MSDF).font(font2).build();
      RenderTask task2 = RenderTask.builder().shader(ShaderType.MSDF).font(font).build();
      font2.drawText(task, text, 22.0F, floatValue - font2.getStringWidth(text, 22.0F) / 2.0F, TextUtil.centerYForText(font2, text, 22.0F, floatValue2 - 14.0F), -9539986);
      font.drawText(task2, text2, 8.0F, floatValue - font.getStringWidth(text2, 8.0F) / 2.0F, TextUtil.centerY(font, 8.0F, floatValue2 + 6.0F), -6052957);
      font.drawText(task2, text3, 6.5F, floatValue - font.getStringWidth(text3, 6.5F) / 2.0F, TextUtil.centerY(font, 6.5F, floatValue2 + 17.0F), -9539986);
      task.render();
      task2.render();
   }

   private void drawPlayerHead(String text, float floatValue, float floatValue2, float floatValue3, StencilUniforms stencilUniforms) {
      try {
         ResourceLocation location = AbstractClientPlayer.getLocationSkin(text);
         AbstractClientPlayer.getDownloadImageSkin(location, text);
         Minecraft.getMinecraft().getTextureManager().f(location);
         GlStateManager.RH();
         RenderTask task = RenderTask.builder().shader(ShaderType.TEXTURE_ROUND).build();
         if (stencilUniforms != null) {
            task.addUniformBinder(stencilUniforms);
         }

         float floatValue4 = 0.125F;
         float floatValue5 = 0.25F;
         float floatValue6 = 0.625F;
         float floatValue7 = 0.75F;
         float floatValue8 = floatValue3 / 5.0F;
         task.addDrawCommand(RoundedTextureRect.create(floatValue, floatValue2, floatValue + floatValue3, floatValue2 + floatValue3, floatValue4, floatValue4, floatValue5, floatValue5, floatValue8, -1));
         task.addDrawCommand(RoundedTextureRect.create(floatValue, floatValue2, floatValue + floatValue3, floatValue2 + floatValue3, floatValue6, floatValue4, floatValue7, floatValue5, floatValue8, -1));
         task.render();
      } catch (Exception exception) {
      }
   }

   private void renderTooltip(int value, int value2) {
      if (this.tooltipOwner != null && System.currentTimeMillis() - this.tooltipSince >= 400L) {
         GlStateManager.RH();
         Tooltip.drawTooltip(this.tooltipText, null, value, value2, this.width);
      }

      if (this.pendingTooltipOwner != this.tooltipOwner) {
         this.tooltipOwner = this.pendingTooltipOwner;
         this.tooltipSince = System.currentTimeMillis();
      }

      this.tooltipText = this.pendingTooltipText;
      this.pendingTooltipOwner = null;
      this.pendingTooltipText = null;
   }

   private void setTooltip(Object object, String text) {
      this.pendingTooltipOwner = object;
      this.pendingTooltipText = text;
   }

   protected void mouseClicked(int value, int value2, int value3) throws IOException {
      if (this.dialog != null) {
         this.dialog.mouseClicked(value, value2, value3);
      } else {
         this.searchField.mouseClicked(value, value2, value3);
         AccountList accountList = getAccountList();
         if (this.addButton.isClicked(value, value2, value3)) {
            this.openDialog(AccountDialog.Mode.ADD);
         } else if (this.directButton.isClicked(value, value2, value3)) {
            this.openDialog(AccountDialog.Mode.DIRECT);
         } else if (this.randomButton.isClicked(value, value2, value3)) {
            List list = accountList.getAccounts();
            Account account = (Account)list.get(MathUtil.randomInt(0, list.size() - 1));
            this.selectAccount(account);
            this.loginAccount(account);
         } else if (this.clearButton.isClicked(value, value2, value3)) {
            if (System.currentTimeMillis() < this.clearArmedUntil) {
               accountList.getAccounts().clear();
               MoonClient.getInstance().setAccount(null);
               this.selected = null;
               this.clearArmedUntil = 0L;
            } else {
               this.clearArmedUntil = System.currentTimeMillis() + 3000L;
            }
         } else {
            this.clearArmedUntil = 0L;
            if (this.hovered != null) {
               if (value3 == 0 && this.rowDeleteButton.L(value, value2)) {
                  this.deleteAccount(this.hovered);
                  return;
               }

               if (value3 == 0 && this.rowLoginButton.L(value, value2)) {
                  this.selectAccount(this.hovered);
                  this.loginAccount(this.hovered);
                  return;
               }

               if (value3 == 0) {
                  long longValue = Minecraft.getSystemTime();
                  boolean flag = this.hovered == this.lastClicked && longValue - this.lastClickTime < 250L;
                  this.selectAccount(this.hovered);
                  if (flag) {
                     this.loginAccount(this.hovered);
                  }

                  this.lastClicked = this.hovered;
                  this.lastClickTime = longValue;
               }
            }

            super.mouseClicked(value, value2, value3);
         }
      }
   }

   protected void keyTyped(char character, int value) throws IOException {
      if (this.dialog != null) {
         this.dialog.keyTyped(character, value);
      } else {
         if (this.searchField.DM()) {
            if (value == 1) {
               if (this.searchField.text().isEmpty()) {
                  this.searchField.setFocused(false);
               } else {
                  this.searchField.text("");
               }

               return;
            }

            if (value == 28 || value == 156) {
               this.searchField.setFocused(false);
               if (this.selected == null && !this.visibleAccounts.isEmpty()) {
                  this.selectAccount(this.visibleAccounts.get(0));
               }

               return;
            }

            if (value != 200 && value != 208) {
               this.searchField.keyTyped(character, value);
               return;
            }
         }

         switch (value) {
            case 1:
               if (!this.searchField.text().isEmpty()) {
                  this.searchField.text("");
               } else {
                  super.keyTyped(character, value);
               }
               break;
            case 28:
            case 156:
               if (this.selected != null) {
                  this.loginAccount(this.selected);
               }
               break;
            case 200:
               this.moveSelection(-1);
               break;
            case 208:
               this.moveSelection(1);
               break;
            case 211:
               if (this.selected != null) {
                  this.deleteAccount(this.selected);
               }
               break;
            default:
               if (GuiScreen.isCtrlKeyDown() && value == 33) {
                  this.searchField.setFocused(true);
               } else if (!GuiScreen.isCtrlKeyDown() && ChatAllowedCharacters.isAllowedCharacter(character) && character != ' ') {
                  this.searchField.setFocused(true);
                  this.searchField.keyTyped(character, value);
               }
         }
      }
   }

   public void handleMouseInput() throws IOException {
      super.handleMouseInput();
      int value = e.aRB();
      if (value != 0 && this.dialog == null) {
         this.scrollTarget += value > 0 ? -30.0F : 30.0F;
      }
   }

   private void updateVisibleAccounts() {
      List list = getAccountList().getAccounts();
      if (this.lastAccountCount != -1 && list.size() > this.lastAccountCount) {
         this.selectAccount((Account)list.get(list.size() - 1));
      }

      this.lastAccountCount = list.size();
      if (this.selected != null && !list.contains(this.selected)) {
         this.selected = null;
      }

      String text = this.searchField.text().trim().toLowerCase();
      this.visibleAccounts.clear();

      for (Account account : (Iterable<Account>)list) {
         String text2 = account.getData().name();
         if (text.isEmpty() || text2 != null && text2.toLowerCase().contains(text)) {
            this.visibleAccounts.add(account);
         }
      }
   }

   private void moveSelection(int value) {
      if (!this.visibleAccounts.isEmpty()) {
         int value2 = this.selected == null ? -1 : this.visibleAccounts.indexOf(this.selected);
         int value3 = value2 == -1 ? (value > 0 ? 0 : this.visibleAccounts.size() - 1) : Math.max(0, Math.min(this.visibleAccounts.size() - 1, value2 + value));
         this.selectAccount(this.visibleAccounts.get(value3));
      }
   }

   private void selectAccount(Account account) {
      this.selected = account;
      int value = this.visibleAccounts.indexOf(account);
      if (value != -1) {
         float floatValue = value * 30.0F;
         float floatValue2 = this.listBottom - this.listTop;
         if (floatValue < this.scrollTarget) {
            this.scrollTarget = floatValue;
         } else if (floatValue + 30.0F > this.scrollTarget + floatValue2) {
            this.scrollTarget = floatValue + 30.0F - floatValue2;
         }
      }
   }

   private void loginAccount(Account account) {
      account.authenticate();
      MoonClient.getInstance().setAccount(account);
   }

   private void deleteAccount(Account account) {
      if (MoonClient.getInstance().getAccount() == account) {
         MoonClient.getInstance().setAccount(null);
      }

      if (this.selected == account) {
         int value = this.visibleAccounts.indexOf(account);
         this.visibleAccounts.remove(account);
         this.selected = this.visibleAccounts.isEmpty() ? null : this.visibleAccounts.get(Math.min(value, this.visibleAccounts.size() - 1));
      }

      getAccountList().getAccounts().remove(account);
      this.lastAccountCount = getAccountList().getAccounts().size();
   }

   private void openDialog(AccountDialog.Mode mode) {
      this.searchField.setFocused(false);
      this.dialog = new AccountDialog(mode);
      this.dialog.layout((float)this.width, (float)this.height);
   }

   private static String getAccountTypeName(AccountType accountType) {
      return accountType == AccountType.MICROSOFT ? "Microsoft" : "Cracked";
   }

   private static AccountList getAccountList() {
      return MoonClient.getInstance().getAccountList();
   }

   private static int getAccentColor() {
      return Settings.getTheme().getAccentColor();
   }

   @Generated
   public ShadowRenderer getShadow() {
      return this.shadow;
   }
}
