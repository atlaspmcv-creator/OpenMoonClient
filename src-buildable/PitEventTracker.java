import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import lombok.Generated;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.renderer.GlStateManager;

public class PitEventTracker extends DraggableComponent {
   private static final String titleText = "Pit Events";
   private static final String iconGlyph = "\ue878";
   private static final String majorLabel = "Major";
   private static final String liveLabel = "LIVE";
   private static final int[] colorPalette = new int[]{
      0, 170, 43520, 43690, 11141120, 11141290, 16755200, 11184810, 5592405, 5592575, 5635925, 5636095, 16733525, 16733695, 16777045, 16777215
   };
   private static final Map<String, Character> eventIcons = Map.ofEntries(
      Map.entry("quickmaths", '5'),
      Map.entry("2xrewards", '2'),
      Map.entry("doublerewards", '2'),
      Map.entry("ragepit", 'c'),
      Map.entry("giantcake", 'd'),
      Map.entry("cake", 'd'),
      Map.entry("kotl", 'e'),
      Map.entry("kingoftheladder", 'e'),
      Map.entry("koth", '3'),
      Map.entry("kingofthehill", '3'),
      Map.entry("dragonegg", '5'),
      Map.entry("allbounty", '6'),
      Map.entry("blockhead", '9'),
      Map.entry("raffle", 'e'),
      Map.entry("carepackage", '6'),
      Map.entry("teamdeathmatch", 'd'),
      Map.entry("tdm", 'd'),
      Map.entry("robbery", 'e'),
      Map.entry("squads", 'b'),
      Map.entry("spire", 'd'),
      Map.entry("auction", '7'),
      Map.entry("beast", 'a'),
      Map.entry("pizza", 'c')
   );
   private static final Set<String> lowercaseWords = Set.of(
      "of",
      "the",
      "RewoundAPI",
      "Authenticator",
      "net/minecraft/client/gui/GuiOptionButton",
      "in",
      "DraggableComponentProperties",
      "MicrosoftAccountData",
      "to"
   );
   private static final Set<String> uppercaseWords = Set.of("kotl", "koth", "tdm", "xp");
   private static final float paddingX = 8.0F;
   private static final float paddingY = 8.0F;
   private static final float headerHeight = 22.0F;
   private static final float titleFontSize = 9.0F;
   private static final float iconFontSize = 10.0F;
   private static final float iconGap = 5.0F;
   private static final float badgePadding = 4.0F;
   private static final float rowHeight = 20.0F;
   private static final float nameFontSize = 7.75F;
   private static final float labelFontSize = 5.75F;
   private static final float badgeHeight = 11.0F;
   private static final float badgeTextOffset = 4.0F;
   private static final float badgeRadius = 3.0F;
   private static final float nameExtraWidth = 14.0F;
   private static final float compactHeight = 22.0F;
   private static final float smallFontSize = 7.0F;
   private static final float minWidth = 130.0F;
   private static final int labelColor = -639573792;
   private static final int maxRows = 3;
   private static final int legacyHeaderHeight = 12;
   private static final int legacyRowHeight = 10;
   private static final int rightColumnOffset = 12;
   private static final int legacyMinWidth = 110;
   private static final int headerBackground = 1711276032;
   private static final int bodyBackground = 1342177280;
   private final DraggableComponentProperties properties = DraggableComponentProperties.builder().setTitle("Pit Events").C(true).D(true).build();
   private final List<PitEventTracker.a> rows = new ArrayList<>();
   private final List<RenderTask> renderTasks = new ArrayList<>();
   private RenderTask gradientTask;
   private RenderTask outlineTask;
   private String statusText;
   private boolean showHeader;
   private float contentTop;

   public PitEventTracker(String text, HUD hUD) {
      super(text, hUD);
   }

   @Override
   public void prepare(RenderTask task) {
      if (this.isModernStyle()) {
         this.updateSize();
      }
   }

   @Override
   public void renderShadow(RenderTask task) {
      if (this.isModernStyle()) {
         task.addDrawCommand(RoundedRect.of(this.x(), this.y(), this.getWidth(), this.getHeight(), 8.0F, -16777216));
      }
   }

   @Override
   public void renderBackground(RenderTask task) {
      if (this.isModernStyle()) {
         task.addDrawCommand(RoundedRect.of(this.x(), this.y(), this.getWidth(), this.getHeight(), 8.0F, -870704614));
      }
   }

   @Override
   public void renderContent(RenderTask task) {
      this.clearRenderTasks();
      if (this.isModernStyle()) {
         Font font = getBoldFont();
         Font font2 = getMediumFont();
         RenderTask task2 = this.createRenderTask(ShaderType.RECTANGLE, null);
         this.gradientTask = this.createRenderTask(ShaderType.GRADIENT, null);
         RenderTask task3 = this.createRenderTask(ShaderType.ROUNDED_RECTANGLE, null);
         RenderTask task4 = this.createRenderTask(ShaderType.MSDF, getIconFont());
         RenderTask task5 = this.createRenderTask(ShaderType.MSDF, font);
         RenderTask task6 = this.createRenderTask(ShaderType.MSDF, font2);
         this.outlineTask = this.createRenderTask(ShaderType.OUTLINE_ROUNDED_RECTANGLE, null);
         this.outlineTask.addDrawCommand(RoundedOutline.create(this.x() - 0.5F, this.y() - 0.5F, this.getWidth() + 1.0F, this.getHeight() + 1.0F, 8.0F, 0.25F, -12763843));
         float floatValue = this.x() + 8.0F;
         float floatValue2 = this.x() + this.getWidth() - 8.0F;
         if (this.showHeader) {
            Font font3 = getIconFont();
            float floatValue3 = this.y() + 11.0F;
            font3.drawTextWithFormatting(task4, "\ue878", 10.0F, floatValue, TextUtil.centerYForText(font3, "\ue878", 10.0F, floatValue3), -1, false);
            font.drawTextWithFormatting(task5, "Pit Events", 9.0F, floatValue + font3.getStringWidth("\ue878", 10.0F) + 5.0F, TextUtil.centerY(font, 9.0F, floatValue3), -1, false);
            task2.addDrawCommand(Rect.create(floatValue, this.y() + 22.0F - 0.5F, this.getWidth() - 16.0F, 0.5F, 419430399));
         }

         if (this.statusText != null) {
            font2.drawTextWithFormatting(task6, this.statusText, 7.0F, this.x() + this.getWidth() / 2.0F - font2.getStringWidth(this.statusText, 7.0F) / 2.0F, TextUtil.centerY(font2, 7.0F, this.contentTop + 11.0F), -9539986, false);
         } else {
            long longValue = System.currentTimeMillis();

            for (PitEventTracker.a a2 : this.rows) {
               float floatValue4 = a2.y() + 10.0F;
               this.gradientTask.addDrawCommand(GradientRect.of(this.x(), a2.y(), this.getWidth(), 20.0F, GuiColors.withAlpha(a2.color(), 0.42F), GuiColors.withAlpha(a2.color(), 0.08F), false));
               font2.drawTextWithFormatting(task6, a2.name(), 7.75F, floatValue, TextUtil.centerY(font2, 7.75F, floatValue4), -1, false);
               String text = a2.label(longValue);
               float floatValue5 = font.getStringWidth(text, 5.75F) + 8.0F;
               float floatValue6 = floatValue2 - floatValue5;
               task3.addDrawCommand(RoundedRect.of(floatValue6, floatValue4 - 5.5F, floatValue5, 11.0F, 3.0F, 1073741824));
               font.drawTextWithFormatting(task5, text, 5.75F, floatValue6 + 4.0F, TextUtil.centerY(font, 5.75F, floatValue4), -639573792, false);
            }
         }
      }
   }

   @Override
   public void render() {
      if (!this.isModernStyle()) {
         this.renderLegacy();
      } else if (!this.renderTasks.isEmpty()) {
         RenderTransform.setScale(this.hud.getScale().getValue(), this.hud.getScale().getValue(), 1.0F);
         if (this.gradientTask != null && !this.rows.isEmpty()) {
            this.renderBackdrop();
            this.gradientTask.render();
            StencilUtil.clear();
         }

         for (RenderTask task : this.renderTasks) {
            if (task != this.gradientTask && task != this.outlineTask) {
               task.render();
            }
         }

         if (this.outlineTask != null) {
            this.outlineTask.render();
         }

         RenderTransform.resetScale();
      }
   }

   @Override
   public boolean isEnabled() {
      return this.hud.getPitEventTracker().getValue();
   }

   private void updateSize() {
      Font font = getBoldFont();
      Font font2 = getMediumFont();
      long longValue = System.currentTimeMillis();
      ArrayList list = new ArrayList();
      ArrayList list2 = new ArrayList();
      this.collectEvents(list, list2);
      this.showHeader = !this.hud.getPitEventTrackerHideTitle().getValue();
      this.statusText = list.isEmpty() ? this.getStatusText() : null;
      this.contentTop = this.showHeader ? this.y() + 22.0F : this.y();
      this.rows.clear();
      float floatValue = this.showHeader ? getIconFont().getStringWidth("\ue878", 10.0F) + 5.0F + font.getStringWidth("Pit Events", 9.0F) : 0.0F;
      float floatValue2;
      if (this.statusText != null) {
         floatValue = Math.max(floatValue, font2.getStringWidth(this.statusText, 7.0F));
         floatValue2 = 22.0F;
      } else {
         float floatValue3 = this.showHeader ? this.contentTop + 4.0F : this.contentTop;

         for (int value = 0; value < list.size(); value++) {
            ClientboundPitEventsPacket.PitEvent pitEvent = (ClientboundPitEventsPacket.PitEvent)list.get(value);
            PitEventTracker.a a2 = new PitEventTracker.a(formatEventName(pitEvent), getEventColor(pitEvent), pitEvent.W(), pitEvent.X(), pitEvent.Y(), (Boolean)list2.get(value), floatValue3);
            this.rows.add(a2);
            floatValue = Math.max(floatValue, font2.getStringWidth(a2.name(), 7.75F) + 14.0F + font.getStringWidth(a2.label(longValue), 5.75F) + 8.0F);
            floatValue3 += 20.0F;
         }

         floatValue2 = floatValue3 - this.contentTop;
      }

      this.F(Math.max(130.0F, floatValue + 16.0F));
      this.G(this.contentTop - this.y() + floatValue2 + 1.0F);
   }

   private void renderBackdrop() {
      float floatValue = RenderTransform.getAlpha();
      RenderTransform.X(1.0F);
      StencilUtil.beginMask(false);
      RenderTask task = RenderTask.builder().shader(ShaderType.ROUNDED_RECTANGLE).build();
      RoundedRect roundedRect = RoundedRect.of(this.x() + 0.5F, this.y() + 0.5F, this.getWidth() - 1.0F, this.getHeight() - 1.0F, 8.0F, -1);
      roundedRect.Y(false);
      task.addDrawCommand(roundedRect);
      SdfShadow.runGuarded(task::render);
      StencilUtil.endMask(true);
      RenderTransform.X(floatValue);
   }

   private void renderLegacy() {
      FontRenderer fontRenderer = mc.fontRendererObj;
      long longValue = System.currentTimeMillis();
      ArrayList list = new ArrayList();
      ArrayList list2 = new ArrayList();
      this.collectEvents(list, list2);
      boolean flag = !this.hud.getPitEventTrackerHideTitle().getValue();
      String text = "§e§lPit Events";
      ArrayList list3 = new ArrayList();
      ArrayList list4 = new ArrayList();
      if (list.isEmpty()) {
         list3.add("§7" + this.getStatusText());
         list4.add("");
      }

      for (int value = 0; value < list.size(); value++) {
         ClientboundPitEventsPacket.PitEvent pitEvent = (ClientboundPitEventsPacket.PitEvent)list.get(value);
         boolean flag2 = (Boolean)list2.get(value);
         String text2 = "§" + getColorCode(pitEvent) + (pitEvent.W() ? "§l" : "") + formatEventName(pitEvent);
         if (flag2) {
            list3.add("§a§lLIVE §r" + text2);
            list4.add("§7" + (pitEvent.Y() > longValue ? formatDuration(pitEvent.Y() - longValue) + " left" : "Ending"));
         } else {
            list3.add(text2);
            list4.add(pitEvent.X() > longValue ? "§7in §f" + formatDuration(pitEvent.X() - longValue) : "§aStarting");
         }
      }

      int value2 = flag ? fontRenderer.getStringWidth(text) + 6 : 0;

      for (int value3 = 0; value3 < list3.size(); value3++) {
         int value4 = ((String)list4.get(value3)).isEmpty() ? 0 : 12 + fontRenderer.getStringWidth((String)list4.get(value3));
         value2 = Math.max(value2, fontRenderer.getStringWidth((String)list3.get(value3)) + value4 + 6);
      }

      value2 = Math.max(110, value2);
      int value5 = flag ? 12 : 0;
      int value6 = value5 + 6 + list3.size() * 10 - 1;
      this.F(value2);
      this.G(value6);
      int value7 = Math.round(this.x());
      int value8 = Math.round(this.y());
      if (flag) {
         Gui.drawRect(value7, value8, value7 + value2, value8 + value5, 1711276032);
         fontRenderer.drawStringWithShadow(text, value7 + value2 / 2.0F - fontRenderer.getStringWidth(text) / 2.0F, value8 + 2, -1);
      }

      Gui.drawRect(value7, value8 + value5, value7 + value2, value8 + value6, 1342177280);
      float floatValue = value8 + value5 + 3 + 0.5F;

      for (int value9 = 0; value9 < list3.size(); value9++) {
         fontRenderer.drawStringWithShadow((String)list3.get(value9), value7 + 3, floatValue, -1);
         String text3 = (String)list4.get(value9);
         if (!text3.isEmpty()) {
            fontRenderer.drawStringWithShadow(text3, value7 + value2 - 3 - fontRenderer.getStringWidth(text3), floatValue, -1);
         }

         floatValue += 10.0F;
      }

      GlStateManager.RH();
      GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
   }

   private void collectEvents(List<ClientboundPitEventsPacket.PitEvent> list, List<Boolean> list2) {
      ClientboundPitEventsPacket clientboundPitEventsPacket = this.getPitEventsPacket();
      if (clientboundPitEventsPacket != null) {
         boolean flag = this.hud.getPitEventTrackerMajor().getValue();
         if (this.hud.getPitEventTrackerRunning().getValue()) {
            clientboundPitEventsPacket.T().filter(pitEvent -> !flag || pitEvent.W()).ifPresent(pitEvent2 -> {
               list.add(pitEvent2);
               list2.add(true);
            });
         }

         for (ClientboundPitEventsPacket.PitEvent pitEvent3 : clientboundPitEventsPacket.U()) {
            if (!flag || pitEvent3.W()) {
               list.add(pitEvent3);
               list2.add(false);
            }
         }
      }
   }

   private String getStatusText() {
      RewoundChannel rewoundChannel = MoonClient.getInstance().getRewoundChannel();
      if (rewoundChannel == null || !rewoundChannel.isAvailable()) {
         return "Join The Pit on Rewound";
      } else if (rewoundChannel.getPitEvents() == null) {
         return "Waiting for The Pit";
      } else {
         return this.hud.getPitEventTrackerMajor().getValue() ? "No major events scheduled" : "No events scheduled";
      }
   }

   private ClientboundPitEventsPacket getPitEventsPacket() {
      RewoundChannel rewoundChannel = MoonClient.getInstance().getRewoundChannel();
      return rewoundChannel == null ? null : rewoundChannel.getPitEvents();
   }

   private boolean isModernStyle() {
      return this.hud.getPitEventTrackerStyle().getValue() == HUD.PitEventTrackerStyle.MODERN;
   }

   private RenderTask createRenderTask(ShaderType shaderType, Font font) {
      RenderTaskBuilder renderTaskBuilder = RenderTask.builder().shader(shaderType).vertexBuffer().pipelineOption();
      if (font != null) {
         renderTaskBuilder.font(font);
      }

      RenderTask task = renderTaskBuilder.build();
      this.renderTasks.add(task);
      return task;
   }

   private void clearRenderTasks() {
      for (RenderTask task : this.renderTasks) {
         task.getState().release();
      }

      this.renderTasks.clear();
      this.gradientTask = null;
      this.outlineTask = null;
   }

   private static Font getBoldFont() {
      return MoonClient.getInstance().getMsdfFonts().getFont(FontType.INTER_SEMI_BOLD);
   }

   private static Font getIconFont() {
      return MoonClient.getInstance().getMsdfFonts().getFont(FontType.MATERIAL_ICONS);
   }

   private static Font getMediumFont() {
      return MoonClient.getInstance().getMsdfFonts().getFont(FontType.INTER_MEDIUM);
   }

   private static char getColorCode(ClientboundPitEventsPacket.PitEvent pitEvent) {
      Character character = eventIcons.get(normalizeKey(pitEvent.V()));
      if (character == null) {
         character = eventIcons.get(normalizeKey(pitEvent.getName()));
      }

      if (character == null) {
         character = Character.valueOf((char)(pitEvent.W() ? '6' : 'f'));
      }

      return character;
   }

   private static int getEventColor(ClientboundPitEventsPacket.PitEvent pitEvent) {
      int value = colorPalette[Character.digit(getColorCode(pitEvent), 16)];
      return GuiColors.lerpColor(value | 0xFF000000, -1, 0.2F);
   }

   private static String normalizeKey(String text) {
      return text == null ? "" : text.toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9]", "");
   }

   private static String formatEventName(ClientboundPitEventsPacket.PitEvent pitEvent) {
      String text = pitEvent.getName();
      if (text == null || text.isBlank()) {
         text = pitEvent.V() == null ? "Unknown" : pitEvent.V().replace('-', ' ');
      }

      String[] textArray = text.trim().toLowerCase(Locale.ROOT).split("\\s+");
      StringBuilder stringBuilder = new StringBuilder();

      for (int value = 0; value < textArray.length; value++) {
         String text2 = textArray[value];
         if (value > 0) {
            stringBuilder.append(' ');
         }

         if (uppercaseWords.contains(text2)) {
            stringBuilder.append(text2.toUpperCase(Locale.ROOT));
         } else if (value > 0 && lowercaseWords.contains(text2)) {
            stringBuilder.append(text2);
         } else {
            stringBuilder.append(Character.toUpperCase(text2.charAt(0))).append(text2.substring(1));
         }
      }

      return stringBuilder.toString();
   }

   private static String formatDuration(long longValue) {
      long longValue2 = Math.max(0L, (longValue + 999L) / 1000L);
      long longValue3 = longValue2 / 3600L;
      long longValue4 = longValue2 % 3600L / 60L;
      long longValue5 = longValue2 % 60L;
      if (longValue3 > 0L) {
         return longValue3 + "h " + longValue4 + "m";
      } else {
         return longValue4 > 0L ? longValue4 + "m " + longValue5 + "s" : longValue5 + "s";
      }
   }

   @Generated
   @Override
   public DraggableComponentProperties getProperties() {
      return this.properties;
   }

   private record a(String name, int color, boolean major, long start, long end, boolean running, float y) {
      String label(long longValue) {
         ArrayList list = new ArrayList();
         if (this.running) {
            list.add("Live");
         }

         if (this.major) {
            list.add("Major");
         }

         if (this.running) {
            list.add(this.end > longValue ? PitEventTracker.formatDuration(this.end - longValue) : "Ending");
         } else {
            list.add(this.start > longValue ? PitEventTracker.formatDuration(this.start - longValue) : "Starting");
         }

         return String.join(" · ", list);
      }
   }
}
