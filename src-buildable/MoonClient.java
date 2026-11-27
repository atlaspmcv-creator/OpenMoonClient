import com.moon.events.EventBus;
import java.io.File;
import java.util.concurrent.ExecutorService;
import lombok.Generated;
import org.tinylog.Logger;
import org.tinylog.TaggedLogger;

public class MoonClient {
   private static MoonClient instance;
   private static long startTime;
   private final TaggedLogger logger = Logger.tag("Moon Client");
   private EventBus<Event> eventBus;
   private ModuleManager moduleManager;
   private ModuleStorage moduleStorage;
   private CommandManager commandManager;
   private BindableManager bindableManager;
   private BitmapFontManager bitmapFonts;
   private FontManager msdfFonts;
   private RenderBounds renderBounds;
   private ConfigManager configManager;
   private FriendManager friendManager;
   private TargetManager targetManager;
   private File dataFolder;
   private ExecutorService executor;
   private ClientStats stats;
   private AccountList accountList;
   private AccountStorage accountStorage;
   private ScriptManager scriptManager;
   private DiscordRpcManager discordRpc;
   private AccountManagerScreen altManager;
   private NotificationManager notifications;
   private String username;
   private Account account;
   private EspRenderer espRenderer;
   private GlobalSettings globalSettings;
   private EffectsManager effectsManager;
   private RewoundChannel rewoundChannel;

   public MoonClient() {
      instance = this;
      startTime = System.currentTimeMillis();
   }

   public void startup() {
      this.logger.info("Starting up Moon client");
      this.bitmapFonts = new BitmapFontManager();
      this.msdfFonts = new FontManager();
      this.eventBus = new EventBusImpl<>();
      this.eventBus.subscribe(new ScaledResolutionManager());
      new ClientInitializer().init();
   }

   public void shutdown() {
      this.accountStorage.save(this.accountList.getAccounts());
      this.moduleStorage.save(this.moduleManager.getRegistry().getNameMap().values());
      this.friendManager.save(this.dataFolder);
      this.targetManager.save(this.dataFolder);
      this.scriptManager.saveEnabledScripts();
      this.globalSettings.save();
      File file = new File(this.getDataFolder(), "hud");
      if (!file.exists()) {
         file.mkdirs();
      }

      HUD hUD = this.moduleManager.getByClass(HUD.class);

      for (DraggableComponent draggableComponent : hUD.draggableComponents) {
         draggableComponent.save(file);
      }
   }

   @Generated
   public TaggedLogger getLogger() {
      return this.logger;
   }

   @Generated
   public EventBus<Event> getEventBus() {
      return this.eventBus;
   }

   @Generated
   public ModuleManager getModuleManager() {
      return this.moduleManager;
   }

   @Generated
   public ModuleStorage getModuleStorage() {
      return this.moduleStorage;
   }

   @Generated
   public CommandManager getCommandManager() {
      return this.commandManager;
   }

   @Generated
   public BindableManager getBindableManager() {
      return this.bindableManager;
   }

   @Generated
   public BitmapFontManager getBitmapFonts() {
      return this.bitmapFonts;
   }

   @Generated
   public FontManager getMsdfFonts() {
      return this.msdfFonts;
   }

   @Generated
   public RenderBounds getRenderBounds() {
      return this.renderBounds;
   }

   @Generated
   public ConfigManager getConfigManager() {
      return this.configManager;
   }

   @Generated
   public FriendManager getFriendManager() {
      return this.friendManager;
   }

   @Generated
   public TargetManager getTargetManager() {
      return this.targetManager;
   }

   @Generated
   public File getDataFolder() {
      return this.dataFolder;
   }

   @Generated
   public ExecutorService getExecutor() {
      return this.executor;
   }

   @Generated
   public ClientStats getStats() {
      return this.stats;
   }

   @Generated
   public AccountList getAccountList() {
      return this.accountList;
   }

   @Generated
   public AccountStorage getAccountStorage() {
      return this.accountStorage;
   }

   @Generated
   public ScriptManager getScriptManager() {
      return this.scriptManager;
   }

   @Generated
   public DiscordRpcManager getDiscordRpc() {
      return this.discordRpc;
   }

   @Generated
   public AccountManagerScreen getAltManager() {
      return this.altManager;
   }

   @Generated
   public NotificationManager getNotifications() {
      return this.notifications;
   }

   @Generated
   public String getUsername() {
      return this.username;
   }

   @Generated
   public Account getAccount() {
      return this.account;
   }

   @Generated
   public EspRenderer getEspRenderer() {
      return this.espRenderer;
   }

   @Generated
   public GlobalSettings getGlobalSettings() {
      return this.globalSettings;
   }

   @Generated
   public EffectsManager getEffectsManager() {
      return this.effectsManager;
   }

   @Generated
   public RewoundChannel getRewoundChannel() {
      return this.rewoundChannel;
   }

   @Generated
   public MoonClient setEventBus(EventBus<Event> eventBus2) {
      this.eventBus = eventBus2;
      return this;
   }

   @Generated
   public MoonClient setModuleManager(ModuleManager moduleManager2) {
      this.moduleManager = moduleManager2;
      return this;
   }

   @Generated
   public MoonClient setModuleStorage(ModuleStorage moduleStorage2) {
      this.moduleStorage = moduleStorage2;
      return this;
   }

   @Generated
   public MoonClient setCommandManager(CommandManager commandManager2) {
      this.commandManager = commandManager2;
      return this;
   }

   @Generated
   public MoonClient setBindableManager(BindableManager bindableManager2) {
      this.bindableManager = bindableManager2;
      return this;
   }

   @Generated
   public MoonClient setBitmapFonts(BitmapFontManager bitmapFontManager) {
      this.bitmapFonts = bitmapFontManager;
      return this;
   }

   @Generated
   public MoonClient setMsdfFonts(FontManager fontManager) {
      this.msdfFonts = fontManager;
      return this;
   }

   @Generated
   public MoonClient setRenderBounds(RenderBounds renderBounds2) {
      this.renderBounds = renderBounds2;
      return this;
   }

   @Generated
   public MoonClient setConfigManager(ConfigManager configManager2) {
      this.configManager = configManager2;
      return this;
   }

   @Generated
   public MoonClient setFriendManager(FriendManager friendManager2) {
      this.friendManager = friendManager2;
      return this;
   }

   @Generated
   public MoonClient setTargetManager(TargetManager targetManager2) {
      this.targetManager = targetManager2;
      return this;
   }

   @Generated
   public MoonClient setDataFolder(File file) {
      this.dataFolder = file;
      return this;
   }

   @Generated
   public MoonClient setExecutor(ExecutorService executorService) {
      this.executor = executorService;
      return this;
   }

   @Generated
   public MoonClient setStats(ClientStats clientStats) {
      this.stats = clientStats;
      return this;
   }

   @Generated
   public MoonClient setAccountList(AccountList accountList2) {
      this.accountList = accountList2;
      return this;
   }

   @Generated
   public MoonClient setAccountStorage(AccountStorage accountStorage2) {
      this.accountStorage = accountStorage2;
      return this;
   }

   @Generated
   public MoonClient setScriptManager(ScriptManager scriptManager2) {
      this.scriptManager = scriptManager2;
      return this;
   }

   @Generated
   public MoonClient setDiscordRpc(DiscordRpcManager discordRpcManager) {
      this.discordRpc = discordRpcManager;
      return this;
   }

   @Generated
   public MoonClient setAltManager(AccountManagerScreen accountManagerScreen) {
      this.altManager = accountManagerScreen;
      return this;
   }

   @Generated
   public MoonClient setNotifications(NotificationManager notificationManager) {
      this.notifications = notificationManager;
      return this;
   }

   @Generated
   public MoonClient setUsername(String text) {
      this.username = text;
      return this;
   }

   @Generated
   public MoonClient setAccount(Account account2) {
      this.account = account2;
      return this;
   }

   @Generated
   public MoonClient setEspRenderer(EspRenderer espRenderer2) {
      this.espRenderer = espRenderer2;
      return this;
   }

   @Generated
   public MoonClient setGlobalSettings(GlobalSettings globalSettings2) {
      this.globalSettings = globalSettings2;
      return this;
   }

   @Generated
   public MoonClient setEffectsManager(EffectsManager effectsManager2) {
      this.effectsManager = effectsManager2;
      return this;
   }

   @Generated
   public MoonClient setRewoundChannel(RewoundChannel rewoundChannel2) {
      this.rewoundChannel = rewoundChannel2;
      return this;
   }

   @Generated
   public static MoonClient getInstance() {
      return instance;
   }

   @Generated
   public static long getStartTime() {
      return startTime;
   }
}
