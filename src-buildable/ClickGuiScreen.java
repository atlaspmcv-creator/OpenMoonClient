import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import lombok.Generated;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.shader.Framebuffer;
import net.minecraft.util.ChatAllowedCharacters;
import org.lwjgl.input.d;
import org.lwjgl.input.e;

public class ClickGuiScreen extends GuiScreen {
   private static final ProfilerSection profilerSection = Profiler.gpuSection("ClickGUI");
   private static final float shadowRadius = 4.0F;
   private final ShadowRenderer shadowRenderer = new ShadowRenderer(4.0F);
   private final ShadowRenderer effectShadowRenderer = new ShadowRenderer(4.0F);
   private static final long shortAnimationDuration = 150L;
   private static final long longAnimationDuration = 320L;
   private Animation openAnimation = new Animation(320L, Easing.LINEAR);
   private boolean blurAnimation = true;
   private final ClickGuiBlur clickGuiBlur = new ClickGuiBlur();
   private final GameGrayscale gameGrayscale = new GameGrayscale();
   private final GameBlur QA = new GameBlur();
   private static final float QB = 0.15F;
   private static final float QC = 5.0F;
   private static final float QD = 6.0F;
   private static final float QE = 20.0F;
   private static final float QF = 200.0F;
   private static final float QG = 6.0F;
   private static final float QH = 5.0F;
   private static final long QI = 450L;
   private static final float QJ = 33.0F;
   private static final float QK = 140.0F;
   private static final int QL = -1073741824;
   private static final String QM = "   |   ";
   private final List<GuiComponent> QN = new ArrayList<>();
   private final List<GuiComponent> QO = new ArrayList<>();
   private final SmoothAnimation QP = new SmoothAnimation();
   private final SmoothAnimation QQ = new SmoothAnimation();
   private final SmoothAnimation QR = new SmoothAnimation();
   private final SmoothAnimation QS = new SmoothAnimation();
   private final SmoothAnimation QT = new SmoothAnimation();
   private long QU = System.currentTimeMillis();
   private CategoryPanel QV;
   private int QW;
   private int QX;
   private ClickGUI QY;
   private EffectsManager effectsManager;
   private final ClickGuiLayer QZ = new ClickGuiLayer();
   private boolean closing;
   private boolean renderingEffects;
   private boolean initialized;
   private TooltipRequest tooltipRequest;
   private Overlay overlay;
   private boolean typing;
   private String searchInput = "";
   private String moduleSearchText = "";
   private String pageSearchText = "";
   private float lastSearchBarX;
   private float lastSearchBarY;
   private PageManager pageManager;
   private SearchResult searchResult;
   private long settingsButtonHoverStart;
   private boolean middleMouseDown;
   private long lastEffectsUpdate = -1L;

   public void initGui() {
      if (this.QY == null) {
         this.QY = MoonClient.getInstance().getModuleManager().getByClass(ClickGUI.class);
      }

      if (this.initialized) {
         super.initGui();
      } else {
         this.initialized = true;
         this.lastEffectsUpdate = -1L;
         ClickGuiState.RF = this.QY.getScale().getValue();
         this.QZ.invalidate();
         this.closing = false;
         this.blurAnimation = this.QY.getModernAnimation().getValue() == ClickGUI.ModernAnimation.BLUR;
         this.openAnimation = new Animation(this.blurAnimation ? 320L : 150L, Easing.LINEAR);
         this.openAnimation.setValue(0.0F);

         for (GuiComponent guiComponent : this.QN) {
            guiComponent.setInitialized(true);
         }

         this.typing = false;
         if (this.pageManager != null) {
            this.pageManager.reset();
         }

         this.pageSearchText = "";
         this.setSearchText("");
         super.initGui();
      }
   }

   public void init() {
      this.shadowRenderer.callback(booleanValue -> this.renderShadows());
      this.effectShadowRenderer.callback(booleanValue2 -> this.onEffectRender(new EffectRenderEvent(true)));
      float floatValue = 5.0F;
      float floatValue2 = 33.0F;

      for (ModuleCategory moduleCategory : ModuleCategory.values()) {
         CategoryPanel categoryPanel = new CategoryPanel(moduleCategory, floatValue, floatValue2, 140.0F, ClickGuiState.AA() - 100.0F);
         categoryPanel.init();
         this.QN.add(categoryPanel);
         this.QO.add(categoryPanel);
         floatValue += 145.0F;
         if (moduleCategory == ModuleCategory.SCRIPTS) {
            this.QV = categoryPanel;
         }
      }

      this.pageManager = new PageManager(this.QN);
   }

   private void renderShadows() {
      if (this.QY == null) {
         this.QY = MoonClient.getInstance().getModuleManager().getByClass(ClickGUI.class);
      }

      this.applyTransform();

      for (GuiComponent guiComponent : this.getVisibleComponents()) {
         this.runWithExpansion(guiComponent, () -> guiComponent.render(this.QW, this.QX));
      }

      this.resetTransform();
   }

   public void resetLayout() {
      this.QO.clear();
      this.QO.addAll(this.QN);

      for (GuiComponent guiComponent : this.QN) {
         guiComponent.setMoved(false);
      }

      if (this.pageManager != null) {
         this.pageManager.refreshPageOrder();
      }
   }

   public void onRender2D(Render2DEvent render2DEvent) {
      if (this.QY == null) {
         this.QY = MoonClient.getInstance().getModuleManager().getByClass(ClickGUI.class);
      }

      if (this.QY.getBlurGame().getValue() || this.QY.getGrayscale().getValue()) {
         this.resetTransform();
         float floatValue = this.getEffectStrength();
         if (this.QY.getBlurGame().getValue()) {
            this.QA.render(floatValue, this.QY.getBlurGameStrength().getValue());
         }

         if (this.QY.getGrayscale().getValue()) {
            this.gameGrayscale.render(floatValue);
         }
      }

      if (!this.openAnimation.EB() || System.currentTimeMillis() - this.QU < 500L) {
         this.invalidateEffects();
      }

      if (this.pageManager != null && this.pageManager.isAnimating()) {
         this.invalidateEffects();
      }

      if (this.getSearchBarX() != this.lastSearchBarX || this.getTopY() != this.lastSearchBarY) {
         this.lastSearchBarX = this.getSearchBarX();
         this.lastSearchBarY = this.getTopY();
         this.invalidateEffects();
      }

      this.applyTransform();

      for (GuiComponent guiComponent : this.getVisibleComponents()) {
         this.runWithExpansion(guiComponent, guiComponent::AC);
      }

      this.resetTransform();
   }

   public void onEffectRender(EffectRenderEvent effectRenderEvent) {
      if (this.renderingEffects) {
         this.applyTransform();

         for (GuiComponent guiComponent : this.getVisibleComponents()) {
            this.runWithExpansion(guiComponent, () -> guiComponent.renderBackground(effectRenderEvent.isDarkBackground()));
         }

         RenderTask task = RenderTask.builder().shader(ShaderType.ROUNDED_RECTANGLE).build();
         task.addDrawCommand(RoundedRect.of(this.getSearchBarX(), this.getTopY(), 200.0F, 20.0F, 6.0F, effectRenderEvent.isDarkBackground() ? -872415232 : -1));
         task.addDrawCommand(RoundedRect.of(this.getSettingsButtonX(), this.getTopY(), 20.0F, 20.0F, 6.0F, effectRenderEvent.isDarkBackground() ? -872415232 : -1));
         task.render();
         this.resetTransform();
      }
   }

   public void drawScreen(int value, int value2, float floatValue) {
      try (RenderProfiler$Scope renderProfiler$Scope = profilerSection.scope()) {
         this.QZ.render(() -> this.renderScreen(value, value2, floatValue));
      }
   }

   private void renderScreen(int value, int value2, float floatValue) {
      if (this.QY == null) {
         this.QY = MoonClient.getInstance().getModuleManager().getByClass(ClickGUI.class);
      }

      float floatValue2 = ClickGuiState.RF;
      value = (int)(value / floatValue2);
      value2 = (int)(value2 / floatValue2);
      int value3 = e.aRE();
      ClickGuiState.RE = !this.openAnimation.EB() || this.pageManager.isAnimating();
      this.QW = value;
      this.QX = value2;
      GlStateManager.RH();
      boolean flag = this.blurAnimation && (this.closing || !this.openAnimation.EB()) && this.clickGuiBlur.captureScene();

      try {
         this.renderPanels(value, value2, value3);
      } finally {
         if (flag) {
            this.clickGuiBlur.applyBlur(8.0F * (float)Math.sqrt(1.0F - this.getEasedProgress()));
         }
      }

      ClickGuiState.RH = !this.closing && (this.typing || this.isTyping());
      boolean flag2 = this.blurAnimation ? this.openAnimation.EB() || this.openAnimation.EE() <= 0.02F : this.openAnimation.EE() < 0.5;
      if (this.closing && flag2) {
         this.mc.displayGuiScreen(null);
         if (this.mc.currentScreen == null) {
            this.mc.setIngameFocus();
         }
      }

      if (!this.openAnimation.EB()) {
         this.QU = System.currentTimeMillis();
      }

      this.openAnimation.animateTo(0.0F, 1.0F, !this.closing);
      if (this.overlay != null) {
         this.overlay.C(value, value2);
      }

      super.drawScreen(value, value2, floatValue);
   }

   private void renderPanels(int value, int value2, int value3) {
      this.applyTransform();
      float floatValue = this.getStartX();

      for (GuiComponent guiComponent : this.QN) {
         if (!guiComponent.DE()) {
            guiComponent.setX(floatValue);
            guiComponent.setY(33.0F);
         }

         floatValue += 145.0F;
      }

      this.pageManager.layoutColumns(ClickGuiState.getGuiWidth(), ClickGuiState.AA(), 33.0F);
      GuiComponent guiComponent2 = this.getComponentAt(value, value2);
      boolean flag = e.kU(0);
      if (flag && !this.middleMouseDown && this.overlay == null) {
         boolean flag2 = isInsideRect(value, value2, this.getSearchBarX(), this.getTopY(), 225.0F, 20.0F);
         GuiComponent guiComponent3 = flag2 ? null : guiComponent2;

         for (GuiComponent guiComponent4 : this.getAllPanels()) {
            if (guiComponent4 instanceof Panel panel) {
               panel.setSelected(guiComponent4 == guiComponent3);
               panel.setHovered(guiComponent4 == guiComponent3 && panel.J(value, value2));
            }
         }
      }

      this.middleMouseDown = flag;

      for (GuiComponent guiComponent5 : this.getAllPanels()) {
         guiComponent5.setHovered(guiComponent5 == guiComponent2 && this.overlay == null);
      }

      if (value3 != 0 && this.overlay == null && guiComponent2 instanceof Panel panel2 && panel2.J(value, value2)) {
         panel2.scroll(value3);
      }

      if (this.effectsManager == null) {
         this.effectsManager = MoonClient.getInstance().getEffectsManager();
      }

      long longValue = this.effectsManager.getShadowRenderer().getRenderCount();
      if (longValue != this.lastEffectsUpdate) {
         this.lastEffectsUpdate = longValue;
         this.shadowRenderer.invalidate();
         this.effectShadowRenderer.invalidate();
      }

      this.renderBackground();
      int value4 = value;
      int value5 = value2;

      for (GuiComponent guiComponent6 : this.getVisibleComponents()) {
         boolean flag3 = this.isComponentVisible(guiComponent6);
         this.runWithExpansion(guiComponent6, () -> guiComponent6.mouseDragged(flag3 ? value4 : -1073741824, flag3 ? value5 : -1073741824));
      }

      if (this.QY.getPostProcessing().getValue()) {
         GlStateManager.disableDepth();
         this.shadowRenderer.renderLayer();
         GlStateManager.enableDepth();
      }

      this.applyTransform();

      for (GuiComponent guiComponent7 : this.getVisibleComponents()) {
         boolean flag4 = this.isComponentVisible(guiComponent7);
         this.runWithExpansion(guiComponent7, () -> guiComponent7.renderHighlight(flag4 ? value4 : -1073741824, flag4 ? value5 : -1073741824));
      }

      this.pageManager.updatePages();
      this.renderSearchBar(value, value2);
      this.renderSettingsButton(value, value2);
      if (this.tooltipRequest != null) {
         if (!this.closing && this.openAnimation.EB()) {
            this.tooltipRequest.show();
         }

         this.tooltipRequest = null;
      }

      this.resetTransform();
   }

   private void renderBackground() {
      this.resetTransform();
      this.renderingEffects = true;

      try {
         Framebuffer framebuffer = this.effectsManager.getBlurRenderer().getOutputFramebuffer();
         if (this.effectsManager.isBlurEnabled() && framebuffer.framebufferWidth == this.mc.displayWidth && framebuffer.framebufferHeight == this.mc.displayHeight) {
            this.clickGuiBlur.blurContent(framebuffer.framebufferTexture, () -> this.onEffectRender(new EffectRenderEvent(false)));
         }

         if (this.effectsManager.isShadowEnabled()) {
            ShadowRenderer shadowRenderer = this.effectsManager.getShadowRenderer();
            this.effectShadowRenderer.y(shadowRenderer.radius());
            this.effectShadowRenderer.z(shadowRenderer.strength());
            GlStateManager.disableDepth();

            try {
               this.effectShadowRenderer.renderLayer();
            } finally {
               GlStateManager.enableDepth();
            }
         }
      } finally {
         this.renderingEffects = false;
      }

      GlStateManager.RH();
      GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
      this.applyTransform();
   }

   public void onGuiClosed() {
      ClickGuiState.RH = false;
      this.typing = false;
      this.initialized = false;
      d.er(false);
      Settings.getGlobalSettings().save();
   }

   public void setOverlay(Overlay overlay) {
      this.overlay = overlay;
      if (overlay != null) {
         for (GuiComponent guiComponent : this.getAllPanels()) {
            if (guiComponent instanceof Panel panel) {
               panel.setSelected(false);
               panel.setHovered(false);
            }
         }

         overlay.init();
      }
   }

   public void closeSearch() {
      this.setTyping(false);
      this.clearFocus();
      if (this.pageManager.isSearchOpen()) {
         this.pageManager.closeSearch();
         this.setSearchText(this.moduleSearchText);
      } else {
         this.pageManager.openSearchResult(null);
         this.searchInput = this.pageSearchText;
         this.searchResult = null;
      }
   }

   private void openSearchResult(SearchResult searchResult) {
      String text = searchResult.carryQuery() ? this.searchInput.trim() : "";
      this.setTyping(false);
      this.moduleSearchText = "";
      ClickGuiState.RI = "";
      this.clearFocus();
      this.pageManager.openSearchResult(searchResult);
      this.searchResult = null;
      this.setSearchText(text);
   }

   protected void mouseClicked(int value, int value2, int value3) throws IOException {
      if (this.overlay != null) {
         this.overlay.mouseClicked(value, value2, value3);
      } else {
         if (this.QY == null) {
            this.QY = MoonClient.getInstance().getModuleManager().getByClass(ClickGUI.class);
         }

         float floatValue = ClickGuiState.RF;
         value = (int)(value / floatValue);
         value2 = (int)(value2 / floatValue);
         boolean flag = isInsideRect(value, value2, this.getSearchBarX(), this.getTopY(), 200.0F, 20.0F);
         if (value3 == 0 && isInsideRect(value, value2, this.getSettingsButtonX(), this.getTopY(), 20.0F, 20.0F)) {
            this.closeSearch();
         } else if (flag && value3 == 0 && this.searchResult != null && this.isSearchResultHovered(value, value2)) {
            this.openSearchResult(this.searchResult);
         } else {
            if (flag && value3 == 0) {
               if (!this.searchInput.isEmpty() && isInsideRect(value, value2, this.getSearchBarX() + 200.0F - 20.0F, this.getTopY(), 20.0F, 20.0F)) {
                  this.setSearchText("");
               }

               this.setTyping(true);
            } else if (this.typing) {
               this.setTyping(false);
            }

            List list = this.getActiveComponents();
            GuiComponent guiComponent = flag ? null : this.getComponentAt(value, value2);
            if (guiComponent != null) {
               list.remove(guiComponent);
               list.add(guiComponent);
            }

            if (value3 == 0) {
               for (GuiComponent guiComponent2 : this.getAllPanels()) {
                  if (guiComponent2 instanceof Panel panel) {
                     panel.setSelected(guiComponent2 == guiComponent);
                  }
               }
            }

            if (guiComponent instanceof Page page) {
               this.pageManager.setSelectedPage(page);
            }

            for (GuiComponent guiComponent3 : new ArrayList<GuiComponent>(list)) {
               if (guiComponent3 == guiComponent) {
                  guiComponent3.mouseClicked(value, value2, value3);
               } else {
                  guiComponent3.mouseClicked(-1073741824, -1073741824, value3);
               }
            }

            super.mouseClicked(value, value2, value3);
         }
      }
   }

   protected void mouseReleased(int value, int value2, int value3) {
      if (this.overlay != null) {
         this.overlay.mouseReleased(value, value2, value3);
      } else {
         if (this.QY == null) {
            this.QY = MoonClient.getInstance().getModuleManager().getByClass(ClickGUI.class);
         }

         float floatValue = ClickGuiState.RF;
         value = (int)(value / floatValue);
         value2 = (int)(value2 / floatValue);

         for (GuiComponent guiComponent : this.getActiveComponents()) {
            guiComponent.mouseReleased(value, value2, value3);
         }

         if (value3 == 0) {
            for (GuiComponent guiComponent2 : this.getAllPanels()) {
               if (guiComponent2 instanceof Panel panel) {
                  panel.setSelected(false);
               }
            }
         }

         super.mouseReleased(value, value2, value3);
      }
   }

   protected void keyTyped(char character, int value) throws IOException {
      if (this.overlay != null) {
         if (value == 1) {
            this.setOverlay((Overlay)null);
         } else {
            this.overlay.keyTyped(character, value);
         }
      } else {
         boolean flag = this.isTyping();
         if (value == 51 && GuiScreen.isCtrlKeyDown() && !flag) {
            this.closeSearch();
         } else if (this.typing) {
            this.handleSearchKey(character, value);
         } else if (this.pageManager.isSearchOpen()) {
            this.handlePageKey(character, value, flag);
         } else if (value == 1) {
            if (flag) {
               this.clearFocus();
            } else if (!this.searchInput.isEmpty()) {
               this.setSearchText("");
            } else {
               if (!this.closing) {
                  this.openAnimation.setValue(1.0F);
                  this.closing = true;
               }
            }
         } else if (!flag && value == 33 && GuiScreen.isCtrlKeyDown()) {
            this.setTyping(true);
         } else {
            for (GuiComponent guiComponent : this.QO) {
               guiComponent.keyTyped(character, value);
            }

            if (!flag) {
               super.keyTyped(character, value);
            }
         }
      }
   }

   public boolean doesGuiPauseGame() {
      return false;
   }

   private void handlePageKey(char character, int value, boolean flag) {
      if (value == 1) {
         if (flag && this.pageManager.getConfigsPage().BG()) {
            this.pageManager.getConfigsPage().keyTyped(character, value);
         } else if (flag) {
            this.clearFocus();
         } else if (!this.searchInput.isEmpty()) {
            this.setSearchText("");
         } else {
            this.closeSearch();
         }
      } else if (!flag && GuiScreen.isCtrlKeyDown() && value == 33) {
         this.setTyping(true);
      } else if (!flag && GuiScreen.isCtrlKeyDown() && value == 49) {
         this.pageManager.setSelectedPage(this.pageManager.getConfigsPage());
         this.pageManager.getConfigsPage().setExpanded(false);
         this.pageManager.getConfigsPage().BF();
      } else {
         Page page = this.pageManager.getSelectedPage();
         if (flag || page == null || !page.handleKey(value)) {
            for (Page page2 : this.pageManager.getSortedPages()) {
               page2.keyTyped(character, value);
            }
         }
      }
   }

   private void handleSearchKey(char character, int value) {
      switch (value) {
         case 1:
            if (this.searchInput.isEmpty()) {
               this.setTyping(false);
            } else {
               this.setSearchText("");
            }
            break;
         case 14:
            if (GuiScreen.isCtrlKeyDown()) {
               this.setSearchText("");
            } else if (!this.searchInput.isEmpty()) {
               this.setSearchText(this.searchInput.substring(0, this.searchInput.length() - 1));
            }
            break;
         case 28:
         case 156:
            if (this.searchResult != null && !this.isAnyCategoryEmpty()) {
               this.openSearchResult(this.searchResult);
            } else {
               this.setTyping(false);
            }
            break;
         default:
            if (GuiScreen.isCtrlKeyDown() && value == 30) {
               this.setSearchText("");
            } else if (ChatAllowedCharacters.isAllowedCharacter(character) && this.searchInput.length() < 32) {
               this.setSearchText(this.searchInput + character);
            }
      }
   }

   private void setTyping(boolean flag) {
      this.typing = flag;
      d.er(flag);
   }

   private void setSearchText(String text) {
      this.searchInput = text;
      String text2 = text.trim().toLowerCase(Locale.ROOT);
      if (this.pageManager != null && this.pageManager.isSearchOpen()) {
         this.pageSearchText = text;
         this.pageManager.setSearchQuery(text2);
         this.searchResult = null;
      } else {
         this.moduleSearchText = text;
         ClickGuiState.RI = text2;
         this.searchResult = this.pageManager != null && text2.length() >= 3 ? this.pageManager.search(text2) : null;

         for (GuiComponent guiComponent : this.QN) {
            if (guiComponent instanceof CategoryPanel categoryPanel) {
               categoryPanel.setSearchQuery(text2);
            }
         }
      }
   }

   private void renderSearchBar(int value, int value2) {
      Font font = MoonClient.getInstance().getMsdfFonts().getFont(FontType.INTER_MEDIUM);
      Font font2 = MoonClient.getInstance().getMsdfFonts().getFont(FontType.MATERIAL_ICONS);
      int value3 = Settings.getTheme().getAccent().getValue();
      float floatValue = this.getSearchBarX();
      float floatValue2 = this.getTopY();
      boolean flag = this.isBinding();
      boolean flag2 = this.pageManager.isSearchOpen();
      boolean flag3 = this.overlay == null && isInsideRect(value, value2, floatValue, floatValue2, 200.0F, 20.0F);
      this.QQ.update(flag3 ? 1.0F : 0.0F, 0.35F);
      this.QP.update(!this.typing && !flag ? 0.0F : 1.0F, 0.35F);
      float floatValue3 = this.QP.getValue();
      float floatValue4 = floatValue2 + 10.0F;
      RenderTask task = RenderTask.builder().shader(ShaderType.ROUNDED_RECTANGLE).build();
      RenderTask task2 = RenderTask.builder().shader(ShaderType.OUTLINE_ROUNDED_RECTANGLE).build();
      RenderTask task3 = RenderTask.builder().shader(ShaderType.MSDF).font(font).build();
      RenderTask task4 = RenderTask.builder().shader(ShaderType.MSDF).font(font2).build();
      task.addDrawCommand(RoundedRect.of(floatValue, floatValue2, 200.0F, 20.0F, 6.0F, -182707172));
      task.addDrawCommand(RoundedRect.of(floatValue, floatValue2, 200.0F, 20.0F, 6.0F, GuiColors.withAlpha(-1, 0.05F * Math.max(this.QQ.getValue(), floatValue3))));
      task2.addDrawCommand(RoundedOutline.create(floatValue - 0.5F, floatValue2 - 0.5F, 201.0F, 21.0F, 6.0F, 0.25F + 0.25F * floatValue3, GuiColors.lerpColor(-12763843, value3, floatValue3)));
      float floatValue5 = 9.5F;
      float floatValue6 = 7.5F;
      float floatValue7 = 7.0F;
      String text = flag ? "\ue312" : "\ue8b6";
      drawText(font2, task4, text, floatValue5, floatValue + floatValue7, floatValue4, GuiColors.lerpColor(-7566190, -1, floatValue3));
      float floatValue8 = floatValue + floatValue7 + font2.getStringWidth(text, floatValue5) + 4.0F;
      float floatValue9 = 200.0F - (floatValue8 - floatValue) - 20.0F - 2.0F;
      if (this.searchResult != null && !flag && !this.searchInput.isEmpty()) {
         floatValue9 -= this.getSearchResultWidth() + 4.0F;
      }

      boolean flag4 = this.typing && System.currentTimeMillis() / 500L % 2L == 0L;
      if (flag) {
         String text2 = "Press a key   |   Del: unbind   |   Esc: cancel";
         drawCenteredText(font, task3, text2, floatValue6, floatValue8, floatValue4, -1);
      } else if (this.searchInput.isEmpty()) {
         String text3 = this.typing ? "Type to search..." : (flag2 ? "Search client settings" : "Search modules");
         drawCenteredText(font, task3, text3, floatValue6, floatValue8, floatValue4, -7566190);
         if (flag4) {
            drawCenteredText(font, task3, "|", floatValue6, floatValue8 - 1.5F, floatValue4, -1);
         }

         if (!this.typing) {
            String text4 = "Ctrl+F";
            float floatValue10 = 6.0F;
            float floatValue11 = font.getStringWidth(text4, floatValue10);
            float floatValue12 = 12.0F;
            float floatValue13 = floatValue11 + 7.0F;
            float floatValue14 = floatValue + 200.0F - (20.0F - floatValue12) / 2.0F - floatValue13;
            task.addDrawCommand(RoundedRect.of(floatValue14, floatValue4 - floatValue12 / 2.0F, floatValue13, floatValue12, 3.0F, 486539263));
            drawCenteredText(font, task3, text4, floatValue10, floatValue14 + 3.5F, floatValue4, -6052957);
         }
      } else {
         String text5 = font.trimToWidth(this.searchInput, (int)floatValue9, floatValue6, true);
         drawCenteredText(font, task3, text5, floatValue6, floatValue8, floatValue4, -1);
         if (flag4) {
            drawCenteredText(font, task3, "|", floatValue6, floatValue8 + font.getStringWidth(text5, floatValue6) + 0.5F, floatValue4, -1);
         }

         String text6 = "\ue5cd";
         boolean flag5 = flag3 && isInsideRect(value, value2, floatValue + 200.0F - 20.0F, floatValue2, 20.0F, 20.0F);
         drawText(font2, task4, text6, floatValue5, floatValue + 200.0F - floatValue7 - font2.getStringWidth(text6, floatValue5), floatValue4, flag5 ? -1 : -7566190);
         if (this.searchResult != null) {
            this.renderSearchResult(task, task3, task4, value, value2, value3, flag3);
         }
      }

      task.render();
      task2.render();
      task4.render();
      task3.render();
   }

   private void renderSearchResult(RenderTask task, RenderTask task2, RenderTask task3, int value, int value2, int value3, boolean flag) {
      Font font = MoonClient.getInstance().getMsdfFonts().getFont(FontType.INTER_MEDIUM);
      Font font2 = MoonClient.getInstance().getMsdfFonts().getFont(FontType.MATERIAL_ICONS);
      boolean flag2 = flag && this.isSearchResultHovered(value, value2);
      this.QT.update(flag2 ? 1.0F : 0.0F, 0.35F);
      float floatValue = this.getSearchResultX();
      float floatValue2 = this.getSearchResultWidth();
      float floatValue3 = 13.0F;
      float floatValue4 = this.getTopY() + 10.0F;
      task.addDrawCommand(RoundedRect.of(floatValue, floatValue4 - floatValue3 / 2.0F, floatValue2, floatValue3, 4.0F, GuiColors.withAlpha(value3, 0.25F + 0.2F * this.QT.getValue())));
      String text = this.searchResult.icon();
      drawText(font2, task3, text, 7.5F, floatValue + 4.0F, floatValue4, -1);
      float floatValue5 = floatValue + 4.0F + font2.getStringWidth(text, 7.5F) + 3.0F;
      drawCenteredText(font, task2, this.searchResult.title(), 6.5F, floatValue5, floatValue4, -1);
      String text2 = "\ue5cc";
      drawText(font2, task3, text2, 7.5F, floatValue5 + font.getStringWidth(this.searchResult.title(), 6.5F) + 1.0F, floatValue4, -4934472);
      if (flag2) {
         this.setTooltipRequest(new TooltipRequest(new Tooltip("Open " + this.searchResult.title() + " in client settings") {
            @Override
            protected String getDescription() {
               return ClickGuiScreen.this.isAnyCategoryEmpty() ? null : "Enter";
            }

            @Override
            public boolean shouldShow() {
               return true;
            }
         }, value, value2));
      }
   }

   private float getSearchResultWidth() {
      Font font = MoonClient.getInstance().getMsdfFonts().getFont(FontType.INTER_MEDIUM);
      Font font2 = MoonClient.getInstance().getMsdfFonts().getFont(FontType.MATERIAL_ICONS);
      return 4.0F + font2.getStringWidth(this.searchResult.icon(), 7.5F) + 3.0F + font.getStringWidth(this.searchResult.title(), 6.5F) + 1.0F + font2.getStringWidth("\ue5cc", 7.5F) + 3.0F;
   }

   private float getSearchResultX() {
      return this.getSearchBarX() + 200.0F - 20.0F - this.getSearchResultWidth();
   }

   private boolean isSearchResultHovered(int value, int value2) {
      return this.searchResult != null && !this.searchInput.isEmpty() && !this.isBinding() && isInsideRect(value, value2, this.getSearchResultX(), this.getTopY() + 2.0F, this.getSearchResultWidth(), 16.0F);
   }

   private void renderSettingsButton(int value, int value2) {
      Font font = MoonClient.getInstance().getMsdfFonts().getFont(FontType.MATERIAL_ICONS);
      int value3 = Settings.getTheme().getAccent().getValue();
      float floatValue = this.getSettingsButtonX();
      float floatValue2 = this.getTopY();
      boolean flag = this.overlay == null && isInsideRect(value, value2, floatValue, floatValue2, 20.0F, 20.0F);
      this.QR.update(flag ? 1.0F : 0.0F, 0.35F);
      this.QS.update(this.pageManager.isSearchOpen() ? 1.0F : 0.0F, 0.3F);
      float floatValue3 = this.QS.getValue();
      float floatValue4 = Math.max(this.QR.getValue(), floatValue3);
      RenderTask task = RenderTask.builder().shader(ShaderType.ROUNDED_RECTANGLE).build();
      RenderTask task2 = RenderTask.builder().shader(ShaderType.OUTLINE_ROUNDED_RECTANGLE).build();
      RenderTask task3 = RenderTask.builder().shader(ShaderType.MSDF).font(font).build();
      task.addDrawCommand(RoundedRect.of(floatValue, floatValue2, 20.0F, 20.0F, 6.0F, -182707172));
      task.addDrawCommand(RoundedRect.of(floatValue, floatValue2, 20.0F, 20.0F, 6.0F, GuiColors.lerpColor(GuiColors.withAlpha(-1, 0.05F * this.QR.getValue()), GuiColors.withAlpha(value3, 0.25F), floatValue3)));
      task2.addDrawCommand(RoundedOutline.create(floatValue - 0.5F, floatValue2 - 0.5F, 21.0F, 21.0F, 6.0F, 0.25F + 0.25F * floatValue3, GuiColors.lerpColor(-12763843, value3, floatValue3)));
      float floatValue5 = 10.5F;
      int value4 = GuiColors.lerpColor(-4934472, -1, floatValue4);
      String text = "\ue8b8";
      String text2 = "\ue5c3";
      if (floatValue3 < 0.99F) {
         drawText(font, task3, text, floatValue5, floatValue + 10.0F - font.getStringWidth(text, floatValue5) / 2.0F, floatValue2 + 10.0F, GuiColors.withAlpha(value4, 1.0F - floatValue3));
      }

      if (floatValue3 > 0.01F) {
         drawText(font, task3, text2, floatValue5, floatValue + 10.0F - font.getStringWidth(text2, floatValue5) / 2.0F, floatValue2 + 10.0F, GuiColors.withAlpha(value4, floatValue3));
      }

      task.render();
      task2.render();
      task3.render();
      long longValue = System.currentTimeMillis();
      if (flag) {
         if (this.settingsButtonHoverStart == 0L) {
            this.settingsButtonHoverStart = longValue;
         }
      } else {
         this.settingsButtonHoverStart = 0L;
      }

      if (flag && longValue - this.settingsButtonHoverStart >= 450L) {
         final boolean flag2 = this.pageManager.isSearchOpen();
         this.setTooltipRequest(new TooltipRequest(new Tooltip(flag2 ? "Back to modules" : "Client settings") {
            @Override
            protected String getDescription() {
               return flag2 ? "Esc   |   Ctrl+," : "Theme, effects, configs and scripts   |   Ctrl+,";
            }

            @Override
            public boolean shouldShow() {
               return true;
            }
         }, value, value2));
      }
   }

   private static void drawCenteredText(Font font, RenderTask task, String text, float floatValue, float floatValue2, float floatValue3, int value) {
      font.drawText(task, text, floatValue, floatValue2, TextUtil.centerY(font, floatValue, floatValue3), value);
   }

   private static void drawText(Font font, RenderTask task, String text, float floatValue, float floatValue2, float floatValue3, int value) {
      font.drawText(task, text, floatValue, floatValue2, TextUtil.centerYForText(font, text, floatValue, floatValue3), value);
   }

   private void runWithExpansion(GuiComponent guiComponent, Runnable runnable) {
      if (guiComponent instanceof Panel panel) {
         float floatValue = RenderTransform.getAlpha();
         float floatValue2 = panel.getExpandAnimation().getVelocity();
         float floatValue3 = guiComponent.y();
         RenderTransform.X(floatValue * panel.getExpandAnimation().getValue());
         if (floatValue2 != 0.0F) {
            guiComponent.setY(floatValue3 + floatValue2);
         }

         runnable.run();
         if (floatValue2 != 0.0F) {
            guiComponent.setY(floatValue3);
         }

         RenderTransform.X(floatValue);
      } else {
         runnable.run();
      }
   }

   private List<? extends GuiComponent> getActiveComponents() {
      return this.pageManager.isSearchOpen() ? this.pageManager.getSortedPages() : this.QO;
   }

   private List<GuiComponent> getVisibleComponents() {
      ArrayList list = new ArrayList();

      for (GuiComponent guiComponent : this.QO) {
         if (getExpandScale(guiComponent) > 0.01F) {
            list.add(guiComponent);
         }
      }

      if (this.pageManager != null) {
         for (GuiComponent guiComponent2 : this.pageManager.getSortedPages()) {
            if (getExpandScale(guiComponent2) > 0.01F) {
               list.add(guiComponent2);
            }
         }
      }

      return list;
   }

   private List<GuiComponent> getAllPanels() {
      ArrayList list = new ArrayList<>(this.QN);
      list.addAll(this.pageManager.getPages());
      return list;
   }

   private boolean isComponentVisible(GuiComponent guiComponent) {
      return !this.getActiveComponents().contains(guiComponent) ? false : !(guiComponent instanceof Panel panel && (!panel.getExpandAnimation().isFinished() || !(panel.getExpandAnimation().getTarget() > 0.5F)));
   }

   private static float getExpandScale(GuiComponent guiComponent) {
      return guiComponent instanceof Panel panel ? panel.getExpandAnimation().getValue() : 1.0F;
   }

   private GuiComponent getComponentAt(int value, int value2) {
      List list = this.getActiveComponents();

      for (int value3 = list.size() - 1; value3 >= 0; value3--) {
         GuiComponent guiComponent = (GuiComponent)list.get(value3);
         if (this.isComponentVisible(guiComponent) && guiComponent.isMouseOver(value, value2)) {
            return guiComponent;
         }
      }

      return null;
   }

   private boolean isTyping() {
      for (GuiComponent guiComponent : this.getActiveComponents()) {
         if (guiComponent.AD()) {
            return true;
         }
      }

      return false;
   }

   private boolean isBinding() {
      for (GuiComponent guiComponent : this.QN) {
         if (guiComponent instanceof CategoryPanel categoryPanel && categoryPanel.AR()) {
            return true;
         }
      }

      return false;
   }

   private boolean isAnyCategoryEmpty() {
      for (GuiComponent guiComponent : this.QN) {
         if (guiComponent instanceof CategoryPanel categoryPanel && !categoryPanel.CJ()) {
            return true;
         }
      }

      return false;
   }

   private void clearFocus() {
      for (GuiComponent guiComponent : this.getActiveComponents()) {
         guiComponent.mouseClicked(-1073741824, -1073741824, 0);
         guiComponent.mouseReleased(-1073741824, -1073741824, 0);
      }

      for (GuiComponent guiComponent2 : this.getAllPanels()) {
         if (guiComponent2 instanceof Panel panel) {
            panel.CQ();
            panel.setSelected(false);
         }
      }

      if (this.pageManager.isSearchOpen()) {
         this.pageManager.hidePages();
      }
   }

   private float getStartX() {
      return 5.0F;
   }

   private float getSearchBarX() {
      return Math.max(5.0F, ClickGuiState.getGuiWidth() / 2.0F - 112.5F);
   }

   private float getSettingsButtonX() {
      return this.getSearchBarX() + 200.0F + 5.0F;
   }

   private float getTopY() {
      return 6.0F;
   }

   private void invalidateEffects() {
      if (this.effectsManager == null) {
         this.effectsManager = MoonClient.getInstance().getEffectsManager();
      }

      this.effectsManager.getBlurRenderer().y(true);
      this.effectsManager.getShadowRenderer().invalidate();
   }

   private void applyTransform() {
      if (!this.blurAnimation) {
         float floatValue = this.openAnimation.EE();
         float floatValue2 = 1.0F - floatValue;
         float floatValue3 = floatValue2 / 2.0F;
         float floatValue4 = floatValue2 / 2.0F;
         RenderTransform.setScale(floatValue * ClickGuiState.RF, floatValue * ClickGuiState.RF, 1.0F);
         RenderTransform.setTranslate(floatValue3, floatValue4, 0.0F);
         RenderTransform.X(floatValue);
      } else {
         float floatValue5 = this.getEasedProgress();
         float floatValue6 = 1.0F + 0.15F * (1.0F - floatValue5);
         float floatValue7 = (1.0F - floatValue6) / (2.0F * floatValue6 * ClickGuiState.RF);
         RenderTransform.setScale(floatValue6 * ClickGuiState.RF, floatValue6 * ClickGuiState.RF, 1.0F);
         RenderTransform.setTranslate(floatValue7, floatValue7, 0.0F);
         RenderTransform.X(Math.min(1.0F, floatValue5 * 1.5F));
      }
   }

   private float getEffectStrength() {
      return this.blurAnimation ? this.getEasedProgress() : Math.max(0.0F, Math.min(1.0F, this.openAnimation.EE()));
   }

   private float getEasedProgress() {
      float floatValue = Math.max(0.0F, Math.min(1.0F, this.openAnimation.EE()));
      return 1.0F - (1.0F - floatValue) * (1.0F - floatValue) * (1.0F - floatValue);
   }

   private void resetTransform() {
      RenderTransform.resetAlpha();
      RenderTransform.resetScale();
      RenderTransform.resetTranslate();
   }

   private static boolean isInsideRect(int value, int value2, float floatValue, float floatValue2, float floatValue3, float floatValue4) {
      return value >= floatValue && value <= floatValue + floatValue3 && value2 >= floatValue2 && value2 <= floatValue2 + floatValue4;
   }

   @Generated
   public ShadowRenderer getShadowRenderer() {
      return this.shadowRenderer;
   }

   @Generated
   public CategoryPanel getScriptsPanel() {
      return this.QV;
   }

   @Generated
   public ClickGUI getClickGuiModule() {
      return this.QY;
   }

   @Generated
   public ClickGuiScreen setTooltipRequest(TooltipRequest tooltipRequest) {
      this.tooltipRequest = tooltipRequest;
      return this;
   }

   @Generated
   public Overlay getOverlay() {
      return this.overlay;
   }

   @Generated
   public PageManager getPageManager() {
      return this.pageManager;
   }
}
