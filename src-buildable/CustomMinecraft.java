import com.google.common.collect.Iterables;
import com.google.common.collect.Lists;
import com.moon.events.priority.Priority;
import com.moon.events.subscription.Subscribe;
import java.util.ArrayList;
import java.util.Collection;
import java.util.stream.Collectors;
import lombok.Generated;
import net.minecraft.client.gui.ChatLine;
import net.minecraft.client.gui.GuiNewChat;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.scoreboard.Score;
import net.minecraft.scoreboard.ScoreObjective;
import net.minecraft.scoreboard.ScorePlayerTeam;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.MathHelper;

public class CustomMinecraft extends Module {
   private final BooleanSetting replaceIps = BooleanSetting.builder("replace-ips")
      .defaultValue("Replace ips", false)
      .tooltip("Replaces ips in scoreboards with defined texts.")
      .build();
   private final ModularListSetting detectionStrings = ModularListSetting.builder("detection-strings")
      .defaultValue("Detection strings", "hypixel.net")
      .tooltip("What string to replace in the scoreboard")
      .visibility(this.replaceIps::getValue)
      .build();
   private final BooleanSetting scoreboard = BooleanSetting.builder("scoreboard").defaultValue("Scoreboard", true).build();
   public final BooleanSetting chat = BooleanSetting.builder("chat").defaultValue("Chat", true).onChange((booleanValue, booleanValue2) -> {
      if (minecraft.ingameGUI != null) {
         minecraft.ingameGUI.getChatGUI().refreshChat();
      }
   }).build();
   private Camera camera;
   private EffectsManager effectsManager;
   private boolean needsUpdate;
   private RenderTask chatRenderTask;
   private RenderTask chatBackgroundTask;
   private RenderTask chatOverlayTask;
   private ScoreObjective scoreObjective;
   private int lastVisibleChatLines;
   private int visibleChatLines;
   private float lastScoreboardX;
   private float lastScoreboardY;
   private float scoreboardX;
   private float scoreboardY;

   public CustomMinecraft(String text, String text2, String text3, ModuleCategory moduleCategory) {
      super(text, text2, text3, moduleCategory);
      FrameLimiter frameLimiter = new FrameLimiter();
      new Thread(() -> {
         while (true) {
            frameLimiter.C(20);
            this.needsUpdate = true;
         }
      }).start();
   }

   @Override
   public void onDisable() {
      this.refreshChat();
   }

   @Override
   public void onEnable() {
      this.refreshChat();
   }

   @Subscribe(priority = Priority.LOWEST)
   public void onOverlayRender(OverlayRenderEvent overlayRenderEvent) {
      if (this.camera == null) {
         this.camera = MoonClient.getInstance().getModuleManager().getByClass(Camera.class);
      }

      if (overlayRenderEvent.getPhase() == OverlayRenderEvent.Phase.PRE) {
         if (this.needsUpdate) {
            Font font = MoonClient.getInstance().getMsdfFonts().getFont(FontType.INTER_MEDIUM);
            if (this.chatRenderTask != null) {
               this.chatRenderTask.getState().release();
            }

            if (this.chatBackgroundTask != null) {
               this.chatBackgroundTask.getState().release();
            }

            if (this.chatOverlayTask != null) {
               this.chatOverlayTask.getState().release();
            }

            this.chatRenderTask = RenderTask.builder().shader(ShaderType.MSDF).font(font).pipelineOption().vertexBuffer().build();
            this.chatBackgroundTask = RenderTask.builder().shader(ShaderType.ROUNDED_RECTANGLE).pipelineOption().vertexBuffer().build();
            this.chatOverlayTask = RenderTask.builder().shader(ShaderType.ROUNDED_RECTANGLE).pipelineOption().vertexBuffer().build();
            if (this.chat.getValue()) {
               this.z(minecraft.ingameGUI.getUpdateCounter());
            }

            if (this.scoreboard.getValue() && this.scoreObjective != null) {
               this.renderScoreboard(this.scoreObjective);
            }

            this.needsUpdate = false;
         }
      } else if (overlayRenderEvent.getPhase() == OverlayRenderEvent.Phase.POST && this.isChatReady()) {
         this.renderChat();
      }
   }

   @Subscribe(priority = Priority.LOW)
   public void onEffectRender(EffectRenderEvent effectRenderEvent) {
      if (this.chatOverlayTask != null && (this.chat.getValue() || this.scoreboard.getValue())) {
         this.chatOverlayTask.render();
      }
   }

   @Subscribe
   public void onRender2D(Render2DEvent render2DEvent) {
      if (this.lastVisibleChatLines != this.visibleChatLines) {
         if (this.effectsManager == null) {
            this.effectsManager = MoonClient.getInstance().getEffectsManager();
         }

         this.effectsManager.getShadowRenderer().invalidate();
         this.effectsManager.getBlurRenderer().y(true);
         this.lastVisibleChatLines = this.visibleChatLines;
      }

      if (this.lastScoreboardX != this.scoreboardX || this.lastScoreboardY != this.scoreboardY) {
         if (this.effectsManager == null) {
            this.effectsManager = MoonClient.getInstance().getEffectsManager();
         }

         this.effectsManager.getShadowRenderer().invalidate();
         this.effectsManager.getBlurRenderer().y(true);
         this.lastScoreboardX = this.scoreboardX;
         this.lastScoreboardY = this.scoreboardY;
      }
   }

   @Subscribe
   public void onScoreboardRender(ScoreboardRenderEvent scoreboardRenderEvent) {
      if (this.scoreboard.getValue()) {
         if (this.camera == null) {
            this.camera = MoonClient.getInstance().getModuleManager().getByClass(Camera.class);
         }

         this.scoreObjective = scoreboardRenderEvent.getObjective();
         scoreboardRenderEvent.setCancelled(true);
      }
   }

   @Subscribe
   public void onChatRender(ChatRenderEvent chatRenderEvent) {
      if (this.chat.getValue()) {
         chatRenderEvent.setCancelled(true);
      }
   }

   private void z(int value) {
      GuiNewChat guiNewChat = minecraft.ingameGUI.getChatGUI();
      float floatValue = 9.0F;
      Font font = MoonClient.getInstance().getMsdfFonts().getFont(FontType.INTER_MEDIUM);
      ScaledResolution scaledResolution = ScaledResolutionManager.getScaledResolution();
      if (minecraft.gameSettings.chatVisibility != EntityPlayer.EnumChatVisibility.HIDDEN) {
         int value2 = guiNewChat.getLineCount();
         boolean flag = false;
         int value3 = 0;
         int value4 = guiNewChat.MN().size();
         float floatValue2 = minecraft.gameSettings.chatOpacity * 0.9F + 0.1F;
         int value5 = MathHelper.ceiling_float_int(guiNewChat.getChatWidth());
         if (value4 > 0) {
            if (guiNewChat.getChatOpen()) {
               flag = true;
            }

            for (int value6 = 0; value6 + guiNewChat.MO() < guiNewChat.MN().size() && value6 < value2; value6++) {
               ChatLine chatLine = guiNewChat.MN().get(value6 + guiNewChat.MO());
               if (chatLine != null) {
                  int value7 = value - chatLine.getUpdatedCounter();
                  if (value7 < 200 || flag) {
                     double doubleValue = value7 / 200.0;
                     doubleValue = 1.0 - doubleValue;
                     doubleValue *= 10.0;
                     doubleValue = MathHelper.P(doubleValue, 0.0, 1.0);
                     doubleValue *= doubleValue;
                     int value8 = (int)(255.0 * doubleValue);
                     if (flag) {
                        value8 = 255;
                     }

                     value8 = (int)(value8 * floatValue2);
                     value3++;
                     if (value8 > 3) {
                        byte byteValue = 0;
                        float floatValue3 = -value6 * font.M(floatValue);
                        String text = chatLine.getChatComponent().azW();
                        float floatValue4 = scaledResolution.getScaledHeight() + (floatValue3 - 8.0F - 27.0F);
                        font.drawTextShadowed(this.chatRenderTask, text, floatValue, byteValue + 5, floatValue4, -1);
                     }
                  }
               }
            }

            if (value3 > 0) {
               float floatValue5 = value3 * font.M(floatValue) + 5.0F;
               float floatValue6 = scaledResolution.getScaledHeight() - 27 - floatValue5 + 4.5F;
               float floatValue7 = 2.0F;
               this.chatBackgroundTask.addDrawCommand(RoundedRect.of(floatValue7, floatValue6, value5 + 3, floatValue5, 4.0F, Integer.MIN_VALUE));
               this.chatOverlayTask.addDrawCommand(RoundedRect.of(floatValue7, floatValue6, value5 + 3, floatValue5, 4.0F, java.awt.Color.BLACK.getRGB()));
            }
         }

         this.visibleChatLines = value3;
      }
   }

   private void renderScoreboard(ScoreObjective scoreObjective) {
      float floatValue = 9.0F;
      float floatValue2 = 6.0F;
      Font font = MoonClient.getInstance().getMsdfFonts().getFont(FontType.INTER_MEDIUM);
      ScaledResolution scaledResolution = ScaledResolutionManager.getScaledResolution();
      Scoreboard scoreboard2 = scoreObjective.getScoreboard();
      Collection<Score> collection = scoreboard2.getSortedScores(scoreObjective);
      ArrayList<Score> list = Lists.newArrayList(
         collection.stream().filter(score -> score.getPlayerName() != null && !score.getPlayerName().startsWith("#")).collect(Collectors.toList())
      );
      if (list.size() > 15) {
         collection = Lists.newArrayList(Iterables.skip(list, collection.size() - 15));
      } else {
         collection = list;
      }

      float floatValue3 = font.getStringWidth(scoreObjective.getDisplayName(), floatValue);

      for (Score score2 : (Iterable<Score>)collection) {
         ScorePlayerTeam scorePlayerTeam = scoreboard2.getPlayersTeam(score2.getPlayerName());
         String text = ScorePlayerTeam.formatPlayerName(scorePlayerTeam, score2.getPlayerName()) + ": " + EnumChatFormatting.RED + score2.getScorePoints();
         floatValue3 = Math.max(floatValue3, font.getStringWidth(text, floatValue));
      }

      float floatValue4 = font.M(floatValue);
      int value = (int)Math.ceil(collection.size() * floatValue4);
      int value2 = (int)Math.ceil(scaledResolution.getScaledHeight() / 2.0F + value / 3.0F + 100.0F);
      byte byteValue = 3;
      int value3 = (int)Math.ceil(scaledResolution.getScaledWidth() - floatValue3 - byteValue - floatValue2);
      int value4 = 0;

      for (Score score3 : (Iterable<Score>)collection) {
         value4++;
         ScorePlayerTeam scorePlayerTeam2 = scoreboard2.getPlayersTeam(score3.getPlayerName());
         String text2 = ScorePlayerTeam.formatPlayerName(scorePlayerTeam2, score3.getPlayerName());
         String text3 = "" + EnumChatFormatting.RED + score3.getScorePoints();
         int value5 = (int)Math.ceil(value2 - value4 * floatValue4);
         int value6 = (int)Math.ceil(scaledResolution.getScaledWidth() - byteValue + 2 - floatValue2);
         if (this.replaceIps.getValue()
            && text2.replaceAll("§[0-9]", "").replaceAll("§[a-z]", "").replaceAll("[^\\x00-\\x7F]+", "").equals(this.detectionStrings.getValue())) {
            text2 = "§9§lmoonclient.xyz";
         }

         font.drawTextWithFormatting(this.chatRenderTask, text2, floatValue, value3, value5, -1, true);
         if (!this.camera.isEnabled() || !this.camera.getHideScoreIndex().getValue()) {
            font.drawTextWithFormatting(this.chatRenderTask, text3, floatValue, value6 - font.getStringWidth(text3, floatValue), value5, -1, true);
         }

         if (value4 == collection.size()) {
            String text4 = scoreObjective.getDisplayName();
            if (this.replaceIps.getValue()
               && text4.replaceAll("§[0-9]", "").replaceAll("§[a-z]", "").replaceAll("[^\\x00-\\x7F]+", "").equals(this.detectionStrings.getValue())) {
               text4 = "§9§lmoonclient.xyz";
            }

            font.drawTextWithFormatting(this.chatRenderTask, text4, floatValue, value3 + floatValue3 / 2.0F - font.getStringWidth(text4, floatValue) / 2.0F, value5 - floatValue4, -1, true);
         }
      }

      float floatValue5 = 3.0F;
      this.scoreboardX = value3 - floatValue5;
      this.scoreboardY = value2 - value4 * floatValue4 - floatValue4 - floatValue5;
      float floatValue6 = scaledResolution.getScaledWidth() - byteValue + 2 - this.scoreboardX - floatValue2 + floatValue5;
      float floatValue7 = (collection.size() + 1) * floatValue4 + floatValue5 * 2.0F;
      this.chatBackgroundTask.addDrawCommand(RoundedRect.of(this.scoreboardX, this.scoreboardY, floatValue6, floatValue7, 4.0F, Integer.MIN_VALUE));
      this.chatOverlayTask.addDrawCommand(RoundedRect.of(this.scoreboardX, this.scoreboardY, floatValue6, floatValue7, 4.0F, java.awt.Color.BLACK.getRGB()));
   }

   private void renderChat() {
      GlStateManager.RH();
      this.chatBackgroundTask.render();
      this.chatRenderTask.render();
      GlStateManager.RG();
   }

   private boolean isChatReady() {
      return this.chatRenderTask != null && this.chatBackgroundTask != null;
   }

   private void refreshChat() {
      if (minecraft.ingameGUI != null) {
         minecraft.ingameGUI.getChatGUI().refreshChat();
      }
   }

   @Generated
   public BooleanSetting getReplaceIps() {
      return this.replaceIps;
   }

   @Generated
   public ModularListSetting getDetectionStrings() {
      return this.detectionStrings;
   }

   @Generated
   public BooleanSetting getScoreboard() {
      return this.scoreboard;
   }

   @Generated
   public BooleanSetting getChat() {
      return this.chat;
   }

   @Generated
   public Camera getCamera() {
      return this.camera;
   }

   @Generated
   public EffectsManager getEffectsManager() {
      return this.effectsManager;
   }

   @Generated
   public boolean isChatDirty() {
      return this.needsUpdate;
   }

   @Generated
   public RenderTask getChatRenderTask() {
      return this.chatRenderTask;
   }

   @Generated
   public RenderTask getChatBackgroundTask() {
      return this.chatBackgroundTask;
   }

   @Generated
   public RenderTask getChatOverlayTask() {
      return this.chatOverlayTask;
   }

   @Generated
   public ScoreObjective getScoreObjective() {
      return this.scoreObjective;
   }

   @Generated
   public int getLastVisibleChatLines() {
      return this.lastVisibleChatLines;
   }

   @Generated
   public int getVisibleChatLines() {
      return this.visibleChatLines;
   }

   @Generated
   public float getLastScoreboardX() {
      return this.lastScoreboardX;
   }

   @Generated
   public float getLastScoreboardY() {
      return this.lastScoreboardY;
   }

   @Generated
   public float getScoreboardX() {
      return this.scoreboardX;
   }

   @Generated
   public float getScoreboardY() {
      return this.scoreboardY;
   }
}
