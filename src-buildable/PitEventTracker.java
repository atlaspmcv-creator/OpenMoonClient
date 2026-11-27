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
   private static final String yO = "Pit Events";
   private static final String yP = "\ue878";
   private static final String yQ = "Major";
   private static final String yR = "LIVE";
   private static final int[] yS = new int[]{
      0, 170, 43520, 43690, 11141120, 11141290, 16755200, 11184810, 5592405, 5592575, 5635925, 5636095, 16733525, 16733695, 16777045, 16777215
   };
   private static final Map<String, Character> yT = Map.ofEntries(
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
   private static final Set<String> yU = Set.of(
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
   private static final Set<String> yV = Set.of("kotl", "koth", "tdm", "xp");
   private static final float yW = 8.0F;
   private static final float yX = 8.0F;
   private static final float yY = 22.0F;
   private static final float yZ = 9.0F;
   private static final float za = 10.0F;
   private static final float zb = 5.0F;
   private static final float zc = 4.0F;
   private static final float zd = 20.0F;
   private static final float ze = 7.75F;
   private static final float zf = 5.75F;
   private static final float zg = 11.0F;
   private static final float zh = 4.0F;
   private static final float zi = 3.0F;
   private static final float zj = 14.0F;
   private static final float zk = 22.0F;
   private static final float zl = 7.0F;
   private static final float zm = 130.0F;
   private static final int zn = -639573792;
   private static final int zo = 3;
   private static final int zp = 12;
   private static final int zq = 10;
   private static final int zr = 12;
   private static final int zs = 110;
   private static final int zt = 1711276032;
   private static final int zu = 1342177280;
   private final DraggableComponentProperties zv = DraggableComponentProperties.qR().ap("Pit Events").C(true).D(true).qU();
   private final List<PitEventTracker.a> zw = new ArrayList<>();
   private final List<RenderTask> zx = new ArrayList<>();
   private RenderTask yl;
   private RenderTask tw;
   private String zy;
   private boolean zz;
   private float zA;

   public PitEventTracker(String text, HUD hUD) {
      super(text, hUD);
   }

   @Override
   public void e(RenderTask task) {
      if (this.re()) {
         this.qZ();
      }
   }

   @Override
   public void g(RenderTask task) {
      if (this.re()) {
         task.a(RoundedRect.a(this.x(), this.y(), this.qN(), this.qO(), 8.0F, -16777216));
      }
   }

   @Override
   public void f(RenderTask task) {
      if (this.re()) {
         task.a(RoundedRect.a(this.x(), this.y(), this.qN(), this.qO(), 8.0F, -870704614));
      }
   }

   @Override
   public void h(RenderTask task) {
      this.rf();
      if (this.re()) {
         Font font = rg();
         Font font2 = ri();
         RenderTask task2 = this.a(ShaderType.RECTANGLE, null);
         this.yl = this.a(ShaderType.GRADIENT, null);
         RenderTask task3 = this.a(ShaderType.ROUNDED_RECTANGLE, null);
         RenderTask task4 = this.a(ShaderType.MSDF, rh());
         RenderTask task5 = this.a(ShaderType.MSDF, font);
         RenderTask task6 = this.a(ShaderType.MSDF, font2);
         this.tw = this.a(ShaderType.OUTLINE_ROUNDED_RECTANGLE, null);
         this.tw.a(RoundedOutline.a(this.x() - 0.5F, this.y() - 0.5F, this.qN() + 1.0F, this.qO() + 1.0F, 8.0F, 0.25F, -12763843));
         float floatValue = this.x() + 8.0F;
         float floatValue2 = this.x() + this.qN() - 8.0F;
         if (this.zz) {
            Font font3 = rh();
            float floatValue3 = this.y() + 11.0F;
            font3.a(task4, "\ue878", 10.0F, floatValue, TextUtil.a(font3, "\ue878", 10.0F, floatValue3), -1, false);
            font.a(task5, "Pit Events", 9.0F, floatValue + font3.a("\ue878", 10.0F) + 5.0F, TextUtil.a(font, 9.0F, floatValue3), -1, false);
            task2.a(Rect.b(floatValue, this.y() + 22.0F - 0.5F, this.qN() - 16.0F, 0.5F, 419430399));
         }

         if (this.zy != null) {
            font2.a(task6, this.zy, 7.0F, this.x() + this.qN() / 2.0F - font2.a(this.zy, 7.0F) / 2.0F, TextUtil.a(font2, 7.0F, this.zA + 11.0F), -9539986, false);
         } else {
            long longValue = System.currentTimeMillis();

            for (PitEventTracker.a a2 : this.zw) {
               float floatValue4 = a2.y() + 10.0F;
               this.yl.a(GradientRect.a(this.x(), a2.y(), this.qN(), 20.0F, GuiColors.a(a2.color(), 0.42F), GuiColors.a(a2.color(), 0.08F), false));
               font2.a(task6, a2.name(), 7.75F, floatValue, TextUtil.a(font2, 7.75F, floatValue4), -1, false);
               String text = a2.label(longValue);
               float floatValue5 = font.a(text, 5.75F) + 8.0F;
               float floatValue6 = floatValue2 - floatValue5;
               task3.a(RoundedRect.a(floatValue6, floatValue4 - 5.5F, floatValue5, 11.0F, 3.0F, 1073741824));
               font.a(task5, text, 5.75F, floatValue6 + 4.0F, TextUtil.a(font, 5.75F, floatValue4), -639573792, false);
            }
         }
      }
   }

   @Override
   public void qJ() {
      if (!this.re()) {
         this.rb();
      } else if (!this.zx.isEmpty()) {
         RenderTransform.e(this.yF.kg().getValue(), this.yF.kg().getValue(), 1.0F);
         if (this.yl != null && !this.zw.isEmpty()) {
            this.ra();
            this.yl.render();
            StencilUtil.Ev();
         }

         for (RenderTask task : this.zx) {
            if (task != this.yl && task != this.tw) {
               task.render();
            }
         }

         if (this.tw != null) {
            this.tw.render();
         }

         RenderTransform.sI();
      }
   }

   @Override
   public boolean qL() {
      return this.yF.oe().getValue();
   }

   private void qZ() {
      Font font = rg();
      Font font2 = ri();
      long longValue = System.currentTimeMillis();
      ArrayList list = new ArrayList();
      ArrayList list2 = new ArrayList();
      this.a(list, list2);
      this.zz = !this.yF.oi().getValue();
      this.zy = list.isEmpty() ? this.rc() : null;
      this.zA = this.zz ? this.y() + 22.0F : this.y();
      this.zw.clear();
      float floatValue = this.zz ? rh().a("\ue878", 10.0F) + 5.0F + font.a("Pit Events", 9.0F) : 0.0F;
      float floatValue2;
      if (this.zy != null) {
         floatValue = Math.max(floatValue, font2.a(this.zy, 7.0F));
         floatValue2 = 22.0F;
      } else {
         float floatValue3 = this.zz ? this.zA + 4.0F : this.zA;

         for (int value = 0; value < list.size(); value++) {
            ClientboundPitEventsPacket.PitEvent pitEvent = (ClientboundPitEventsPacket.PitEvent)list.get(value);
            PitEventTracker.a a2 = new PitEventTracker.a(c(pitEvent), b(pitEvent), pitEvent.W(), pitEvent.X(), pitEvent.Y(), (Boolean)list2.get(value), floatValue3);
            this.zw.add(a2);
            floatValue = Math.max(floatValue, font2.a(a2.name(), 7.75F) + 14.0F + font.a(a2.label(longValue), 5.75F) + 8.0F);
            floatValue3 += 20.0F;
         }

         floatValue2 = floatValue3 - this.zA;
      }

      this.F(Math.max(130.0F, floatValue + 16.0F));
      this.G(this.zA - this.y() + floatValue2 + 1.0F);
   }

   private void ra() {
      float floatValue = RenderTransform.sZ();
      RenderTransform.X(1.0F);
      StencilUtil.aB(false);
      RenderTask task = RenderTask.tf().b(ShaderType.ROUNDED_RECTANGLE).tm();
      RoundedRect roundedRect = RoundedRect.a(this.x() + 0.5F, this.y() + 0.5F, this.qN() - 1.0F, this.qO() - 1.0F, 8.0F, -1);
      roundedRect.Y(false);
      task.a(roundedRect);
      SdfShadow.a(task::render);
      StencilUtil.aC(true);
      RenderTransform.X(floatValue);
   }

   private void rb() {
      FontRenderer fontRenderer = yC.fontRendererObj;
      long longValue = System.currentTimeMillis();
      ArrayList list = new ArrayList();
      ArrayList list2 = new ArrayList();
      this.a(list, list2);
      boolean flag = !this.yF.oi().getValue();
      String text = "§e§lPit Events";
      ArrayList list3 = new ArrayList();
      ArrayList list4 = new ArrayList();
      if (list.isEmpty()) {
         list3.add("§7" + this.rc());
         list4.add("");
      }

      for (int value = 0; value < list.size(); value++) {
         ClientboundPitEventsPacket.PitEvent pitEvent = (ClientboundPitEventsPacket.PitEvent)list.get(value);
         boolean flag2 = (Boolean)list2.get(value);
         String text2 = "§" + a(pitEvent) + (pitEvent.W() ? "§l" : "") + c(pitEvent);
         if (flag2) {
            list3.add("§a§lLIVE §r" + text2);
            list4.add("§7" + (pitEvent.Y() > longValue ? i(pitEvent.Y() - longValue) + " left" : "Ending"));
         } else {
            list3.add(text2);
            list4.add(pitEvent.X() > longValue ? "§7in §f" + i(pitEvent.X() - longValue) : "§aStarting");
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

   private void a(List<ClientboundPitEventsPacket.PitEvent> list, List<Boolean> list2) {
      ClientboundPitEventsPacket clientboundPitEventsPacket = this.rd();
      if (clientboundPitEventsPacket != null) {
         boolean flag = this.yF.oh().getValue();
         if (this.yF.og().getValue()) {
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

   private String rc() {
      RewoundChannel rewoundChannel = MoonClient.getInstance().getRewoundChannel();
      if (rewoundChannel == null || !rewoundChannel.g()) {
         return "Join The Pit on Rewound";
      } else if (rewoundChannel.xR() == null) {
         return "Waiting for The Pit";
      } else {
         return this.yF.oh().getValue() ? "No major events scheduled" : "No events scheduled";
      }
   }

   private ClientboundPitEventsPacket rd() {
      RewoundChannel rewoundChannel = MoonClient.getInstance().getRewoundChannel();
      return rewoundChannel == null ? null : rewoundChannel.xR();
   }

   private boolean re() {
      return this.yF.of().getValue() == HUD.PitEventTrackerStyle.MODERN;
   }

   private RenderTask a(ShaderType shaderType, Font font) {
      RenderTaskBuilder renderTaskBuilder = RenderTask.tf().b(shaderType).tj().tl();
      if (font != null) {
         renderTaskBuilder.b(font);
      }

      RenderTask task = renderTaskBuilder.tm();
      this.zx.add(task);
      return task;
   }

   private void rf() {
      for (RenderTask task : this.zx) {
         task.tg().rV();
      }

      this.zx.clear();
      this.yl = null;
      this.tw = null;
   }

   private static Font rg() {
      return MoonClient.getInstance().getMsdfFonts().a(FontType.INTER_SEMI_BOLD);
   }

   private static Font rh() {
      return MoonClient.getInstance().getMsdfFonts().a(FontType.MATERIAL_ICONS);
   }

   private static Font ri() {
      return MoonClient.getInstance().getMsdfFonts().a(FontType.INTER_MEDIUM);
   }

   private static char a(ClientboundPitEventsPacket.PitEvent pitEvent) {
      Character character = yT.get(aq(pitEvent.V()));
      if (character == null) {
         character = yT.get(aq(pitEvent.getName()));
      }

      if (character == null) {
         character = Character.valueOf((char)(pitEvent.W() ? '6' : 'f'));
      }

      return character;
   }

   private static int b(ClientboundPitEventsPacket.PitEvent pitEvent) {
      int value = yS[Character.digit(a(pitEvent), 16)];
      return GuiColors.d(value | 0xFF000000, -1, 0.2F);
   }

   private static String aq(String text) {
      return text == null ? "" : text.toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9]", "");
   }

   private static String c(ClientboundPitEventsPacket.PitEvent pitEvent) {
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

         if (yV.contains(text2)) {
            stringBuilder.append(text2.toUpperCase(Locale.ROOT));
         } else if (value > 0 && yU.contains(text2)) {
            stringBuilder.append(text2);
         } else {
            stringBuilder.append(Character.toUpperCase(text2.charAt(0))).append(text2.substring(1));
         }
      }

      return stringBuilder.toString();
   }

   private static String i(long longValue) {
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
   public DraggableComponentProperties qK() {
      return this.zv;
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
            list.add(this.end > longValue ? PitEventTracker.i(this.end - longValue) : "Ending");
         } else {
            list.add(this.start > longValue ? PitEventTracker.i(this.start - longValue) : "Starting");
         }

         return String.join(" · ", list);
      }
   }
}
