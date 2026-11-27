import com.moon.events.priority.Priority;
import com.moon.events.subscription.Subscribe;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardOpenOption;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import net.minecraft.client.gui.GuiChat;
import net.minecraft.client.gui.ServerListEntryNormal;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.network.play.server.S02PacketChat;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.Tuple;
import org.lwjgl.input.e;
import org.lwjgl.opengl.g;

public class SessionInformation extends Module {
   private static final ProfilerSection nq = Profiler.av("Session information");
   private final Map<String, SessionMessageTemplates> nr = new HashMap<>();
   private final ModularListSetting servers = ModularListSetting.builder("servers")
      .defaultValue("Detection types", "hypixel.net")
      .tooltip("Make sure this equals the server you are on!")
      .d(text -> this.iN())
      .build();
   private final BooleanSetting autoDetectServer = BooleanSetting.builder("auto-detect-server").defaultValue("Auto detect server", true).build();
   private final FloatSetting renderScale = FloatSetting.builder("render-scale").range("Render scale", 1.0F, 0.25F, 4.0F, 0.1F).build();
   protected final BooleanSetting colorful = BooleanSetting.builder("colorful").defaultValue("Colorful background", false).build();
   protected final BooleanSetting lowAlphaText = BooleanSetting.builder("low-alpha-text").defaultValue("Low alpha text", false).build();
   private final BooleanSetting syncWithModuleList = BooleanSetting.builder("sync-with-module-list").defaultValue("Sync with module-list", true).build();
   private final ColorSetting color = ColorSetting.builder("color").defaultValue("Color", java.awt.Color.RED.getRGB()).build();
   private final ButtonSetting openServers = ButtonSetting.builder("open-servers")
      .displayName("Open server directory")
      .onChange(
         (voidValue, voidValue2) -> {
            File file = this.iN();

            try {
               FileDialogUtils.openFile(file);
            } catch (IOException iOException) {
               MoonClient.getInstance()
                  .getNotifications()
                  .a(Notification.rK().ar("Session Information").as("Failed to open session information directory").a(NotificationType.ERROR).j(2000L).rT());
            }
         }
      )
      .build();
   private final ButtonSetting reloadDetections = ButtonSetting.builder("reload-detections")
      .displayName("Reload detections")
      .onChange(
         (voidValue, voidValue2) -> {
            this.nr.forEach((text, var1xx) -> var1xx.reload());
            MoonClient.getInstance()
               .getNotifications()
               .a(Notification.rK().ar("Session Information").as("Reloaded all detection entries").a(NotificationType.SUCCESS).j(2000L).rT());
         }
      )
      .build();
   private final FloatSetting x = FloatSetting.builder("ClientboundLocationPacket").range("X", 0.0F, 0.0F, 100000.0F, 1.0F).visibility(() -> false).build();
   private final FloatSetting y = FloatSetting.builder("ClientboundPitEventsPacket").range("Y", 0.0F, 0.0F, 100000.0F, 1.0F).visibility(() -> false).build();
   private final ExecutorService nD = Executors.newSingleThreadExecutor();
   private final Map<ServerData, ServerIcon> nE = new HashMap<>();
   private RenderTask nF;
   private RenderTask nG;
   private RenderTask nH;
   private RenderTask nI;
   private RenderTask nJ;
   private final FrameLimiter nK = new FrameLimiter();
   private static final float nL = 7.75F;
   private static final float nM = 6.25F;
   private static final float nN = 6.0F;
   private ClickGUI nO;
   private EffectsManager nP;
   private HUD moduleHud;
   private float nQ;
   private float nR;
   private boolean dragging;
   private int kills;
   private int deaths;
   private int nS;
   private int nT;
   private long nU;
   private long playTime;
   private long nV;
   private String nW = "0s";
   private boolean nX = true;
   private float width;
   private float height;
   private final List<WrappedSessionMeta> nY = List.of(
      WrappedSessionMeta.builder().icon("\uf889").message(() -> this.kills + " kills").x(2.0F).build(),
      WrappedSessionMeta.builder().icon("\uf89a").message(() -> this.deaths + " deaths").x(2.0F).build(),
      WrappedSessionMeta.builder().icon("\ue8b5").message(() -> this.nW).x(2.0F).build()
   );

   public SessionInformation(String text, String text2, String text3, ModuleCategory moduleCategory) {
      super(text, text2, text3, moduleCategory);
      this.iN();
      Thread thread = new Thread(() -> {
         while (true) {
            this.nK.C(g.awX().aTa());
            this.nX = true;
         }
      }, "Moon Notification Ticker");
      thread.start();
   }

   @Subscribe(priority = Priority.LOWEST)
   public void a(HudRenderEvent hudRenderEvent) {
      try (RenderProfiler$Scope renderProfiler$Scope = nq.sr()) {
         String text = "Singleplayer";
         boolean flag = true;
         ResourceLocation location = null;
         if (mc.getCurrentServerData() != null) {
            ServerIcon serverIcon = this.nE.computeIfAbsent(mc.getCurrentServerData(), ServerIcon::new);
            if (serverIcon.isValid()) {
               location = serverIcon.getLocation();
               flag = false;
            }

            text = mc.getCurrentServerData().serverIP;
         }

         if (flag) {
            location = ServerListEntryNormal.aiS;
         }

         Tuple tuple = this.iP();
         int value = (Integer)tuple.getFirst();
         int value2 = (Integer)tuple.getSecond();
         boolean flag2 = this.a(
            value, value2, this.x.getValue(), this.y.getValue(), this.width * this.renderScale.getValue(), this.height * this.renderScale.getValue()
         );
         if (!e.kU(0)) {
            this.dragging = false;
         }

         if ((flag2 || this.dragging) && e.kU(0) && mc.currentScreen instanceof GuiChat) {
            if (!this.dragging) {
               this.nQ = this.x.getValue() - value;
               this.nR = this.y.getValue() - value2;
               this.dragging = true;
            }

            this.x.setValue(value + this.nQ);
            this.y.setValue(value2 + this.nR);
            this.nP.pv().y(true);
            this.nP.pw().pJ();
            this.nX = true;
         }

         if (this.nF != null && this.nG != null && this.nH != null && this.nI != null) {
            RenderTransform.e(this.renderScale.getValue(), this.renderScale.getValue(), 1.0F);
            GlStateManager.RH();
            this.nF.render();
            this.nG.render();
            this.nH.render();
            mc.getTextureManager().f(location);
            this.nI.render();
            GlStateManager.bindTexture(0);
            RenderTransform.sI();
         }

         if (this.nX) {
            MsdfFont msdfFont = (MsdfFont)MoonClient.getInstance().getMsdfFonts().a(FontType.MATERIAL_SYMBOLS_OUTLINED_REGULAR);
            if (this.nO == null) {
               this.nO = MoonClient.getInstance().getModuleManager().getByClass(ClickGUI.class);
            }

            if (this.nP == null) {
               this.nP = MoonClient.getInstance().getEffectsManager();
            }

            float floatValue = this.renderScale.getValue();
            float floatValue2 = this.x.getValue() * 1.0F / floatValue;
            float floatValue3 = this.y.getValue() * 1.0F / floatValue;
            float floatValue4 = floatValue2 + 6.0F;
            float floatValue5 = floatValue3 + 6.0F;
            float floatValue6 = 16.566668F;
            float floatValue7 = NotificationRenderer.AM.a("§lSession Information", 7.75F);
            this.width = floatValue7 + 12.0F + 4.0F + floatValue6;
            this.height = floatValue6 * 4.0F + 12.0F + 6.0F;
            if (this.nF != null) {
               this.nF.tg().rV();
            }

            if (this.nG != null) {
               this.nG.tg().rV();
            }

            if (this.nH != null) {
               this.nH.tg().rV();
            }

            if (this.nI != null) {
               this.nI.tg().rV();
            }

            if (this.nJ != null) {
               this.nJ.tg().rV();
            }

            this.nF = RenderTask.tf().b(ShaderType.ROUNDED_RECTANGLE).tj().tl().tm();
            this.nJ = RenderTask.tf().b(ShaderType.ROUNDED_RECTANGLE).tj().tl().tm();
            this.nH = RenderTask.tf().b(ShaderType.MSDF).b(msdfFont).tj().tl().tm();
            this.nG = RenderTask.tf().b(ShaderType.MSDF).tj().tl().b(NotificationRenderer.AM).tm();
            this.nI = RenderTask.tf().b(ShaderType.TEXTURE_ROUND).tj().tl().tm();
            byte byteValue = -1;
            this.nF
               .a(
                  RoundedRect.a(floatValue2, floatValue3, this.width, this.height, 8.0F, new Color(java.awt.Color.BLACK.getRGB()).cs(this.nP.pr() ? 0.275F : 0.4F).getRGB())
               );
            this.nJ.a(RoundedRect.a(floatValue2 - 0.45F, floatValue3 - 0.45F, this.width + 0.9F, this.height + 0.9F, 8.5F, java.awt.Color.BLACK.getRGB()));
            NotificationRenderer.AM
               .a(
                  this.nG,
                  "Session Information",
                  7.75F,
                  floatValue2 + 6.0F + floatValue6 + 4.0F,
                  floatValue3 + 6.0F + floatValue6 / 2.0F - NotificationRenderer.AM.M(7.75F) / 2.0F + 0.5F,
                  byteValue,
                  true,
                  false,
                  0.0F
               );
            this.nI.a(RoundedTextureRect.create(floatValue4, floatValue5, floatValue4 + floatValue6, floatValue5 + floatValue6, 0.0F, 0.0F, 1.0F, 1.0F, 4.5F, -1));
            float floatValue8 = floatValue5 + floatValue6 + 2.0F;

            for (WrappedSessionMeta wrappedSessionMeta : this.nY) {
               String text2 = wrappedSessionMeta.getMessage().get();
               String text3 = wrappedSessionMeta.icon();
               float floatValue9 = wrappedSessionMeta.getOffset();
               Glyph glyph = msdfFont.wT().xn().b(text3.charAt(0));
               float floatValue10 = glyph.wO() * 9.0F;
               float floatValue11 = glyph.height() * 9.0F;
               NotificationRenderer.AM.c(this.nG, text2, 6.25F, floatValue2 + 6.0F + floatValue6 + 4.0F, floatValue8 + 5.5F, byteValue);
               msdfFont.c(this.nH, text3, 9.0F, floatValue2 + 6.0F + floatValue6 / 2.0F - floatValue10 / 2.0F, floatValue8 + floatValue6 / 2.0F - floatValue11 / 4.0F - floatValue9, -2236963);
               this.nF.a(RoundedRect.a(floatValue2 + 6.0F, floatValue8, floatValue6, floatValue6, 4.5F, 1073741824));
               floatValue8 += floatValue6 + 2.0F;
            }

            this.nX = false;
         }
      }
   }

   @Subscribe(priority = Priority.LOWEST)
   public void onEffectRender(EffectRenderEvent effectRenderEvent) {
      if (this.nJ != null) {
         RenderTransform.e(this.renderScale.getValue(), this.renderScale.getValue(), 1.0F);
         this.nJ.render();
         RenderTransform.sI();
      }
   }

   @Subscribe
   public void a(ServerJoinEvent serverJoinEvent) {
      this.kills = 0;
      this.deaths = 0;
      this.nV = 0L;
      this.playTime = 0L;
   }

   @Subscribe
   public void onTick(TickEvent tickEvent) {
      ServerData serverData = mc.getCurrentServerData();
      if (this.autoDetectServer.getValue()) {
         for (String text : this.servers.getAvailableValues()) {
            if (serverData != null && serverData.serverIP.contains(text)) {
               this.servers.setValue(text);
               break;
            }
         }
      }

      if (System.currentTimeMillis() - this.nU >= 1000L && mc.thePlayer != null) {
         this.nV += 1000L;
         Account account = MoonClient.getInstance().getAccount();
         if (account != null && serverData != null) {
            AccountData accountData = account.aP();
            Map<String, AccountSessionData> map = accountData.aS();
            AccountSessionData accountSessionData = map.computeIfAbsent(serverData.serverIP, text2 -> new AccountSessionData());
            this.kills = accountSessionData.aT();
            this.deaths = accountSessionData.aU();
            this.playTime = accountSessionData.aV();
            String text3 = this.servers.getValue();
            if (serverData.serverIP.contains(text3)) {
               this.kills = this.kills + this.nS;
               this.deaths = this.deaths + this.nT;
               this.playTime = this.playTime + this.nV;
            }

            accountSessionData.e(this.kills);
            accountSessionData.f(this.deaths);
            accountSessionData.b(this.playTime);
            this.nS = 0;
            this.nT = 0;
            this.nV = 0L;
            this.nD.submit(() -> MoonClient.getInstance().getAccountStorage().a(MoonClient.getInstance().getAccountList().aR()));
         } else if (serverData != null) {
            this.kills = this.kills + this.nS;
            this.deaths = this.deaths + this.nT;
            this.playTime = this.playTime + this.nV;
            this.nS = 0;
            this.nT = 0;
            this.nV = 0L;
         }

         LocalDateTime localDateTime = LocalDateTime.ofInstant(Instant.ofEpochMilli(this.playTime), ZoneId.systemDefault());
         LocalDateTime localDateTime2 = LocalDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneId.systemDefault());
         String text4 = "";
         long longValue = ChronoUnit.YEARS.between(localDateTime2, localDateTime);
         long longValue2 = ChronoUnit.MONTHS.between(localDateTime2, localDateTime) - longValue * 12L;
         long longValue3 = ChronoUnit.DAYS.between(localDateTime2, localDateTime) - longValue * 365L - longValue2 * 30L;
         long longValue4 = ChronoUnit.HOURS.between(localDateTime2, localDateTime) - longValue3 * 24L - longValue2 * 720L - longValue * 8760L;
         long longValue5 = ChronoUnit.MINUTES.between(localDateTime2, localDateTime) - longValue4 * 60L - longValue3 * 1440L - longValue2 * 43200L - longValue * 525600L;
         long longValue6 = ChronoUnit.SECONDS.between(localDateTime2, localDateTime) - longValue5 * 60L - longValue4 * 3600L - longValue3 * 86400L - longValue2 * 2592000L - longValue * 31536000L;
         if (longValue > 0L) {
            text4 = text4 + longValue + "y ";
         }

         if (longValue2 > 0L) {
            text4 = text4 + longValue2 + "mo ";
         }

         if (longValue3 > 0L) {
            text4 = text4 + longValue3 + "d ";
         }

         if (longValue4 > 0L) {
            text4 = text4 + longValue4 + "h ";
         }

         if (longValue5 > 0L) {
            text4 = text4 + longValue5 + "m ";
         }

         if (longValue6 > 0L) {
            text4 = text4 + longValue6 + "s";
         }

         if (text4.isEmpty()) {
            text4 = "0s";
         }

         this.nW = text4;
         this.nU = System.currentTimeMillis();
      }
   }

   @Subscribe
   public void onPacket(PacketEvent packetEvent) {
      if (packetEvent.getPacket() instanceof S02PacketChat s02PacketChat && (s02PacketChat.getType() == 0 || s02PacketChat.getType() == 1)) {
         this.ai(s02PacketChat.getChatComponent().azV());
      }
   }

   private void ai(String text) {
      String text2 = this.servers.getValue();
      SessionMessageTemplates sessionMessageTemplates = this.nr.get(text2);
      if (sessionMessageTemplates != null && mc.thePlayer != null) {
         String text3 = mc.thePlayer.getName();
         boolean flag = sessionMessageTemplates.getKillTemplates().stream().filter(text4 -> !text4.isEmpty()).map(text5 -> text5.replaceAll("%p", text3)).anyMatch(text::contains);
         boolean flag2 = sessionMessageTemplates.getDeathTemplates().stream().filter(text6 -> !text6.isEmpty()).map(text7 -> text7.replaceAll("%p", text3)).anyMatch(text::contains);
         if (flag) {
            this.nS++;
         }

         if (flag2) {
            this.nT++;
         }
      }
   }

   private File iN() {
      File file = MoonClient.getInstance().getDataFolder();
      File file2 = new File(file, "session");
      if (!file2.exists()) {
         file2.mkdirs();
      }

      for (String text : this.servers.getAvailableValues()) {
         File file3 = new File(file2, text);
         if (!file3.exists()) {
            file3.mkdirs();
         }

         File file4 = new File(file3, "kills.txt");
         File file5 = new File(file3, "deaths.txt");
         boolean flag = text.contains("hypixel.net");
         if (flag) {
            try {
               List list = List.of(
                  "%p was", "%p fell into", "%p lost a", "%p drank", "%p be shot", "%p be snowballed", "%p be sent to", "%p be killed", "%p be shot"
               );
               List list2 = List.of("by %p.", "by %p. FINAL KILL!");
               if (!file4.exists()) {
                  Files.write(
                     file4.toPath(),
                     String.join(System.lineSeparator(), list2).getBytes(),
                     StandardOpenOption.CREATE,
                     StandardOpenOption.WRITE,
                     StandardOpenOption.TRUNCATE_EXISTING
                  );
               }

               if (!file5.exists()) {
                  Files.write(
                     file5.toPath(),
                     String.join(System.lineSeparator(), list).getBytes(),
                     StandardOpenOption.CREATE,
                     StandardOpenOption.WRITE,
                     StandardOpenOption.TRUNCATE_EXISTING
                  );
               }
            } catch (IOException iOException) {
               MoonClient.getInstance()
                  .getNotifications()
                  .a(
                     Notification.rK()
                        .ar("Session Information")
                        .as("Failed to create kills and deaths templates for " + text)
                        .a(NotificationType.ERROR)
                        .j(2000L)
                        .rT()
                  );
            }
         } else {
            try {
               if (!file4.exists()) {
                  file4.createNewFile();
               }

               if (!file5.exists()) {
                  file5.createNewFile();
               }
            } catch (IOException iOException2) {
               MoonClient.getInstance()
                  .getNotifications()
                  .a(
                     Notification.rK()
                        .ar("Session Information")
                        .as("Failed to create kills and deaths templates for " + text)
                        .a(NotificationType.ERROR)
                        .j(2000L)
                        .rT()
                  );
            }
         }

         SessionMessageTemplates sessionMessageTemplates = this.nr.computeIfAbsent(text, text2 -> new SessionMessageTemplates());
         sessionMessageTemplates.loadKillTemplates(file4);
         sessionMessageTemplates.loadDeathTemplates(file5);
      }

      return file2;
   }

   private boolean a(int value, int value2, float floatValue, float floatValue2, float floatValue3, float floatValue4) {
      return value >= floatValue && value <= floatValue + floatValue3 && value2 >= floatValue2 && value2 <= floatValue2 + floatValue4;
   }

   private int color() {
      this.iO();
      return this.syncWithModuleList.getValue() ? this.a(0.0F, this.moduleHud, HUD.ColorMode.SYNC, HudColors.qV(), HudColors.qW()) : this.color.getValue();
   }

   private void iO() {
      if (this.moduleHud == null || this.nP == null) {
         this.moduleHud = MoonClient.getInstance().getModuleManager().getByClass(HUD.class);
         this.nP = MoonClient.getInstance().getEffectsManager();
      }
   }

   private Tuple<Integer, Integer> iP() {
      int value = e.aoW();
      int value2 = g.Ee() - e.aoX();
      float floatValue = ScaledResolutionManager.getScaledResolution().getScaleFactor();
      value = (int)(value / floatValue);
      value2 = (int)(value2 / floatValue);
      return new Tuple<>(value, value2);
   }

   private int a(float floatValue, HUD hUD, HUD.ColorMode colorMode, int value, int value2) {
      return this.a(floatValue, 4500.0, hUD, colorMode, value, value2);
   }

   private int a(float floatValue, double doubleValue, HUD hUD, HUD.ColorMode colorMode, int value, int value2) {
      int value3 = colorMode.ordinal();
      if (colorMode == HUD.ColorMode.SYNC) {
         value = HudColors.qV();
         value2 = HudColors.qW();
         value3 = HudColors.qX().ordinal() + 1;
      }

      int value4 = -1;
      long longValue = System.currentTimeMillis();
      switch (value3) {
         case 2:
            long longValue2 = (long)(1.5 * doubleValue);
            int[] valueArray = new int[]{value, value2, value, value2, value, value2, value};
            value4 = ColorUtils.getGradientColor(valueArray, (float)((longValue + (int)floatValue * -100L) % longValue2) / ((float)longValue2 / 2.0F));
            break;
         case 3:
            long longValue3 = (long)(1.5 * doubleValue);
            int value5 = new java.awt.Color(value).darker().darker().getRGB();
            int[] valueArray2 = new int[]{value, value5, value, value5, value, value5, value};
            value4 = ColorUtils.getGradientColor(valueArray2, (float)((longValue + (int)floatValue * -100L) % longValue3) / ((float)longValue3 / 2.0F));
            break;
         default:
            return value;
      }

      return value4;
   }
}
