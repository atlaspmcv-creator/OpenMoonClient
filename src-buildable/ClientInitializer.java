import com.google.common.base.Splitter;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executors;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.PlayerControllerMP;
import net.minecraft.client.network.OldServerPinger;
import net.minecraft.client.particle.EffectRenderer;
import net.minecraft.client.renderer.RenderGlobal;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.g;
import org.tinylog.Logger;
import org.tinylog.TaggedLogger;

public class ClientInitializer {
   private final TaggedLogger logger = Logger.tag("client/init");

   public void init() {
      try {
         Minecraft.getMinecraft()
            .h(
               () -> {
                  MoonClient moonClient = MoonClient.getInstance();
                  String text = "usagi";
                  float floatValue = 4.5F;
                  float floatValue2 = 5.0F;
                  float floatValue3 = 0.42F;
                  BlockPos pos = new BlockPos(-1, -1, -1);
                  moonClient.getLogger().info("Welcome back, " + text);
                  MoonClient.getInstance().setUsername(text);

                  try {
                     moonClient.setDataFolder(new File("Moon 4.0"));
                     moonClient.setModuleManager(new ModuleManager());
                     moonClient.setCommandManager(new CommandManager());
                     moonClient.setBindableManager(new BindableManager());
                     moonClient.setRenderBounds(new RenderBounds());
                     moonClient.setAccountList(new AccountList());
                     moonClient.setAccountList(new AccountList());
                     AccountStorage accountStorage = new AccountStorage(moonClient.getDataFolder().toPath());
                     moonClient.setAccountStorage(accountStorage);
                     accountStorage.load();
                     GlobalSettings globalSettings = new GlobalSettings();
                     moonClient.setGlobalSettings(globalSettings);
                     globalSettings.load(moonClient.getDataFolder().toPath());
                     EffectsManager effectsManager = new EffectsManager(globalSettings.getEffects());
                     moonClient.setEffectsManager(effectsManager);
                     moonClient.getEventBus().subscribe(effectsManager);
                     ModuleManager moduleManager = moonClient.getModuleManager();
                     moduleManager.add(new Sprint("Sprint", "Sprint", "Description", ModuleCategory.MOVEMENT));
                     HUD hUD = new HUD("HUD", "HUD", "Draws a heads up display", ModuleCategory.VISUAL);
                     moduleManager.add(hUD);
                     moduleManager.add(new ClickGUI("ClickGUI", "Click Gui", "Displays an interface where you can change the modules settings", ModuleCategory.VISUAL));
                     moduleManager.add(new Camera("Camera", "Camera", "Applies multiple changes to your game visually and performance wise", ModuleCategory.VISUAL));
                     ESP eSP = new ESP("ESP", "ESP", "Draws an indicator to selected entity types", ModuleCategory.VISUAL);
                     moduleManager.add(eSP);
                     moduleManager.add(new KillAura("KillAura", "Kill Aura", "Attacks entities near you", ModuleCategory.COMBAT));
                     moduleManager.add(new Backtrack("Backtrack", "Backtrack", "Abuses minecraft networking to give you a reach advantage", ModuleCategory.EXPLOIT));
                     moduleManager.add(new Blink("Blink", "Blink", "Abuses minecraft networking to give you a positioning advantage", ModuleCategory.EXPLOIT));
                     moduleManager.add(new Tickbase("Tickbase", "Tickbase", "Abuses Timer balance checks to give you a reach advantage", ModuleCategory.EXPLOIT));
                     moduleManager.add(
                        new InventoryManager(
                           "InventoryManager", "Inventory Manager", "Manages your inventory, keeping in clean and organized", ModuleCategory.PLAYER
                        )
                     );
                     moduleManager.add(new ChestStealer("ChestStealer", "Chest Stealer", "Steals all important chest content for you", ModuleCategory.PLAYER));
                     moduleManager.add(new ChestAura());
                     moduleManager.add(new AutoPotion("AutoPotion", "Auto Potion", "Uses potions automatically", ModuleCategory.PLAYER));
                     moduleManager.add(new Flight("Flight", "Flight", "Lets you fly", ModuleCategory.MOVEMENT));
                     moduleManager.add(new Speed("Speed", "Speed", "Make you walk faster", ModuleCategory.MOVEMENT));
                     moduleManager.add(new Velocity("Velocity", "Velocity", "Prevents you from receiving Knockback", ModuleCategory.COMBAT));
                     moduleManager.add(new Disabler("Disabler", "Disabler", "Used to disable parts of servers anti-cheats", ModuleCategory.EXPLOIT));
                     moduleManager.add(new RewoundBlocks("RewoundBlocks", "Rewound Blocks", "Paces scaffold placements into NoCheatPlus's limits for ~2x bridging", ModuleCategory.EXPLOIT));
                     moduleManager.add(new ScaffoldWalk("ScaffoldWalk", "Scaffold Walk", "Adapt Advanced scaffold: rotations, tower/keep-Y and motion (Speed overrides speed)", ModuleCategory.PLAYER));
                     moduleManager.add(
                        new Jesus("Jesus", "Jesus", "Turns water into solid blocks you can walk and climb on (NCP 3.15.3 paced)", ModuleCategory.MOVEMENT)
                     );
                     moduleManager.add(new NoRotate("NoRotate", "No Rotate", "Prevents rotation sets on setback", ModuleCategory.PLAYER));
                     moduleManager.add(new PingSpoof("PingSpoof", "Ping Spoof", "Spoofs your ping by delaying packets", ModuleCategory.EXPLOIT));
                     moduleManager.add(
                        new PacketSniffer("PacketSniffer", "Packet Sniffer", "Allow you to print out packets sent by the server", ModuleCategory.EXPLOIT)
                     );
                     moduleManager.add(new CustomMinecraft("CustomMinecraft", "Custom Minecraft", "Customizes the minecraft hud", ModuleCategory.VISUAL));
                     moduleManager.add(new NoSlowDown("NoSlowDown", "No Slowdown", "Disables slowdown from items and blocks", ModuleCategory.MOVEMENT));
                     moduleManager.add(new GuiMove("GuiMove", "Gui Move", "Allows you to move in guis and inventories", ModuleCategory.PLAYER));
                     moduleManager.add(new NoFall("NoFall", "No Fall", "Reduces or prevents fall damage", ModuleCategory.PLAYER));
                     moduleManager.add(
                        new MiddleClickFriends(
                           "MiddleClickFriends", "Middle Click Friends", "Allows you to add friends by clicking the middle mouse button", ModuleCategory.PLAYER
                        )
                     );
                     moduleManager.add(new FastPlace("FastPlace", "Fast Place", "Places blocks faster", ModuleCategory.PLAYER));
                     moduleManager.add(new AutoClicker("AutoClicker", "Auto Clicker", "Automatically clicks for you", ModuleCategory.COMBAT));
                     moduleManager.add(new ThePit("ThePit", "The Pit", "Automatically use pit-items for you", ModuleCategory.PLAYER));
                     moduleManager.add(new Animations("Animations", "Animations", "Changes the minecraft item animation", ModuleCategory.VISUAL));
                     moduleManager.add(new TimeChanger("TimeChanger", "Time Changer", "Changes your local world time", ModuleCategory.VISUAL));
                     moduleManager.add(new AutoTool("AutoTool", "Auto Tool", "Automatically switch tools for you", ModuleCategory.PLAYER));
                     moduleManager.add(new AntiBot("AntiBot", "Anti Bot", "Automatically detect and ignore bots", ModuleCategory.COMBAT));
                     moduleManager.add(new RichPresence("RichPresence", "Rich Presence", "Displays a rich presence in discord", ModuleCategory.VISUAL));
                     moduleManager.add(new TargetHud("TargetHud", "Target HUD", "Displays a target hud for killaura targets", ModuleCategory.VISUAL));
                     moduleManager.add(
                        new RenderProfiler(
                           "RenderProfiler", "Render Profiler", "Profiles the custom rendering pipeline on the CPU and GPU", ModuleCategory.VISUAL
                        )
                     );
                     moduleManager.add(new Reach("Reach", "Reach", "Modifies the client attacking reach", ModuleCategory.COMBAT));
                     moduleManager.add(new HitBox("HitBox", "Hit Box", "Modifies the client hit-box expansion", ModuleCategory.COMBAT));
                     moduleManager.add(new Timer("Timer", "Timer", "Speeds up your game", ModuleCategory.PLAYER));
                     moduleManager.add(new TargetStrafe("TargetStrafe", "Target Strafe", "Strafes around the current kill aura target", ModuleCategory.MOVEMENT));
                     moduleManager.add(new AntiVoid("AntiVoid", "Anti Void", "Prevents you from falling into the void", ModuleCategory.MOVEMENT));
                     moduleManager.add(new Pointers("Pointers", "Pointers", "Draws out of fov pointers towards entities", ModuleCategory.VISUAL));
                     moduleManager.add(new LongJump("LongJump", "Long Jump", "Lets you jump further", ModuleCategory.MOVEMENT));
                     moduleManager.add(new Spider("Spider", "Spider", "Lets you climb walls", ModuleCategory.MOVEMENT));
                     moduleManager.add(new Criticals("Criticals", "Criticals", "Allows you to do critical hits on ground", ModuleCategory.COMBAT));
                     moduleManager.add(
                        new AntiResourceExploit(
                           "AntiResourceExploit", "Anti Resource Exploit", "Prevents the resource exploit fix from working", ModuleCategory.PLAYER
                        )
                     );
                     moduleManager.add(
                        new SessionInformation(
                           "SessionInformation", "Session Information", "Displays information about your current session", ModuleCategory.PLAYER
                        )
                     );
                     moduleManager.add(new WTap("WTap", "WTap", "Automatically sprints and un-sprints to give your target more knock-back", ModuleCategory.COMBAT));
                     moduleManager.add(new FullBright("FullBright", "Full Bright", "Adds a night vision effect to your player", ModuleCategory.VISUAL));
                     moduleManager.add(new Teams("Teams", "Teams", "Excludes team-mates from the KillAura", ModuleCategory.COMBAT));
                     moduleManager.add(new Capes("Capes", "Capes", "Allows you to have an own cape and one on other users", ModuleCategory.VISUAL));
                     moduleManager.add(new NoJumpDelay("NoJumpDelay", "No Jump Delay", "Removes the jump delay when holding space", ModuleCategory.MOVEMENT));
                     moduleManager.add(new SafeWalk("SafeWalk", "Safe Walk", "Makes sure you don't fall off while walking", ModuleCategory.MOVEMENT));
                     moduleManager.add(new AutoRespawn("AutoRespawn", "Auto Respawn", "Respawns you automatically", ModuleCategory.PLAYER));
                     moduleManager.add(new AntiBlind("AntiBlind", "Anti Blind", "Removes any blindness-effects", ModuleCategory.PLAYER));
                     moduleManager.add(new AutoPlay("AutoPlay", "Auto Play", "Automatically rejoins the gamemode you won/died in", ModuleCategory.PLAYER));
                     moduleManager.add(new Nametags("Nametags", "Nametags", "Renders information about an entity over the entity", ModuleCategory.VISUAL));
                     moduleManager.add(new Glint("Glint", "Glint", "Allows you to customize the glint colors", ModuleCategory.VISUAL));
                     moduleManager.add(
                        new ModelModifier("ModelModifier", "Model Modifier", "Allows you to customize your player model and others", ModuleCategory.VISUAL)
                     );
                     moduleManager.add(new Trajectories("Trajectories", "Trajectories", "Draws a path to where your projectile will go at", ModuleCategory.VISUAL));
                     moduleManager.add(new SpeedMine("SpeedMine", "Speed Mine", "Allows you to mine blocks faster", ModuleCategory.PLAYER));
                     moduleManager.add(new AntiFireball("AntiFireball", "Anti Fireball", "Automatically attacks nearby fireballs", ModuleCategory.PLAYER));
                     StorageEsp storageEsp = new StorageEsp("StorageEsp", "Storage ESP", "Displays storage blocks through walls", ModuleCategory.VISUAL);
                     moduleManager.add(storageEsp);
                     moduleManager.add(new Step("Step", "Step", "Allows you to move up blocks faster", ModuleCategory.MOVEMENT));
                     moduleManager.add(
                        new BedBreaker(
                           "BedBreaker", "Bed Breaker", "Breaks beds for you. Only for Watchdog and other bad anticheats right now!", ModuleCategory.PLAYER
                        )
                     );
                     moduleManager.add(new Phase("Phase", "Phase", "Allows you to phase through blocks", ModuleCategory.PLAYER));
                     EspRenderer espRenderer = new EspRenderer(eSP, storageEsp);
                     MoonClient.getInstance().getEventBus().subscribe(espRenderer);
                     MoonClient.getInstance().setEspRenderer(espRenderer);
                     List list = hUD.components;
                     HudModuleList hudModuleList = new HudModuleList();
                     hUD.setModuleListComponent(hudModuleList);
                     list.add(hudModuleList);
                     list.add(new HudWatermark());
                     list.add(new HudPotionEffects());
                     list.add(new HudInfo());

                     for (HudComponent hudComponent : (Iterable<HudComponent>)list) {
                        moonClient.getEventBus().subscribe(hudComponent);
                     }

                     File file = new File(moonClient.getDataFolder(), "hud");
                     if (!file.exists()) {
                        file.mkdirs();
                     }

                     List list2 = hUD.draggableComponents;
                     list2.add(new PitEventTracker("pit-event-tracker", hUD));

                     for (DraggableComponent draggableComponent : (Iterable<DraggableComponent>)list2) {
                        draggableComponent.load(file);
                        moonClient.getEventBus().subscribe(draggableComponent);
                     }

                     moonClient.getEventBus().subscribe(new HudElementDragger(list2, hUD));

                     for (Module module : moduleManager.getRegistry().values()) {
                        module.resolveSettings();
                        MoonClient.getInstance().getBindableManager().add(module);
                     }

                     for (Module module2 : moduleManager.getRegistry().values()) {
                        List list3 = module2.getSettings();
                        ColorSetting colorSetting = ColorSetting.builder("individual-module-color")
                           .defaultValue("Arraylist Color", -1)
                           .visibility(new IndividualModuleColorPredicate(hUD))
                           .onChange(new IndividualModuleColorResetListener(hUD, hudModuleList))
                           .build();
                        list3.add(colorSetting);
                     }

                     moonClient.setDiscordRpc(DiscordRpcManager.create(DiscordRpcConfig.builder().state(new DiscordStateSupplier()).description(new DiscordDescriptionSupplier()).bigImage(DiscordRpcImage.create("backdrop", new DiscordBackdropTextSupplier())).y(1148897201188249600L).autoRefresh(true).refreshInterval(2000).build()));
                     ScriptManager scriptManager = new ScriptManager();
                     moonClient.setScriptManager(scriptManager);
                     scriptManager.init(moonClient.getDataFolder(), true);
                     moonClient.setModuleStorage(new ModuleStorage(moonClient.getDataFolder().toPath()));
                     ClickGUI clickGUI = moduleManager.getByClass(ClickGUI.class);
                     if (!moonClient.getModuleStorage().load(moduleManager.getRegistry())) {
                        MoonClient.getInstance().getLogger().info("Applying default settings on first launch!");
                        clickGUI.setKey(54);
                        clickGUI.setInputSource(InputSource.KEYBOARD);
                        clickGUI.setPressType(PressType.PRESS);
                        Module module3 = moduleManager.getByClass(HUD.class);
                        module3.setEnabled(true);
                     }

                     if (clickGUI.getClickGuiScreen() == null) {
                        clickGUI.setClickGuiScreen(new ClickGuiScreen());
                        clickGUI.getClickGuiScreen().init();
                     }

                     Map map = moonClient.getCommandManager().getCommands();
                     moonClient.getEventBus().subscribe(new CommandHandler(map));
                     moonClient.getEventBus().subscribe(new CommandCompleter(map));
                     moonClient.getCommandManager()
                        .register(new BindCommand("bind", "Used to bind modules to a key on your keyboard or mouse.", new String[]{"RewoundMod"}));
                     moonClient.getCommandManager()
                        .register(new ToggleCommand("toggle", "Used to toggle a given module", new String[]{"ClientboundGameEventPacket"}));
                     moonClient.getCommandManager()
                        .register(new ConfigCommand("config", "Used to create and load configs.", new String[]{"StandardErrorReason", "conf"}));
                     moonClient.getCommandManager().register(new FriendCommand("friend", "Used to add and remove friends.", new String[]{"UnknownErrorReason"}));
                     moonClient.getCommandManager().register(new TargetCommand("target", "Used to add and remove targets.", new String[0]));
                     moonClient.getCommandManager().register(new HideCommand("hide", "Used to hide and un-hide modules", new String[0]));
                     moonClient.getCommandManager().register(new VClipCommand("vclip", "Vertically teleports you", new String[0]));
                     moonClient.getCommandManager().register(new HClipCommand("hclip", "Horizontally teleports you", new String[0]));
                     moonClient.getCommandManager()
                        .register(new ScriptCommand("script", "Used to load and enable scripts.", new String[]{"VersionedClientboundPacket"}));
                     moonClient.getCommandManager().register(new IgnCommand("ign", "Copies the current ign to your clipboard", new String[0]));
                     moonClient.getCommandManager().register(new ProfilerCommand("profiler", "Dumps or resets the render profiler", new String[]{"prof"}));

                     for (Command command : (Iterable<Command>)map.values()) {
                        command.initArguments();
                     }

                     for (Command command2 : new ArrayList<Command>(map.values())) {
                        for (String text2 : command2.getAliases()) {
                           map.put(text2, command2);
                        }
                     }

                     ConfigManager configManager = new ConfigManager();
                     moonClient.setConfigManager(configManager);
                     configManager.scan(moonClient.getDataFolder());
                     RenderGlobal.amy = new ResourceLocation("textures/environment/moon_phases.png");
                     FriendManager friendManager = new FriendManager();
                     moonClient.setFriendManager(friendManager);
                     moonClient.getEventBus().subscribe(friendManager);
                     friendManager.load(moonClient.getDataFolder());
                     RenderGlobal.amA = new ResourceLocation("textures/environment/clouds.png");
                     TargetManager targetManager = new TargetManager();
                     moonClient.setTargetManager(targetManager);
                     targetManager.load(moonClient.getDataFolder());
                     RenderGlobal.amB = new ResourceLocation("textures/environment/end_sky.png");
                     moonClient.setNotifications(new NotificationManager());
                     moonClient.getEventBus().subscribe(new NotificationRenderer());
                     RewoundChannel rewoundChannel = new RewoundChannel();
                     rewoundChannel.init();
                     moonClient.setRewoundChannel(rewoundChannel);
                     moonClient.getEventBus().subscribe(rewoundChannel);
                     moonClient.setExecutor(Executors.newFixedThreadPool(4));
                     EffectRenderer.particleTextures = new ResourceLocation("textures/particle/particles.png");
                     moonClient.getRenderBounds().init();
                     moonClient.getEventBus().subscribe(moonClient.getRenderBounds());
                     moonClient.getEventBus().subscribe(new TpsTracker());
                     moonClient.setStats(new ClientStats());
                     moonClient.getEventBus().subscribe(moonClient.getStats());
                     MoonProtocolManager.getInstance().init(Minecraft.getMinecraft().mcDataDir);
                     moonClient.getLogger().info("Finished initialization");
                     g.jU("Moon x Adapt");
                     moonClient.setAltManager(new AccountManagerScreen());
                     moonClient.getEventBus().subscribe(moonClient.getAltManager());
                     OldServerPinger.PING_RESPONSE_SPLITTER = Splitter.on('\u0000').limit(6);
                     OcclusionCuller occlusionCuller = new OcclusionCuller();
                     new Thread(new RepeatingTask(occlusionCuller), "Occlusion Culler").start();
                     EntityLivingBase.atP = floatValue3;
                     PlayerControllerMP.ajA = floatValue;
                     PlayerControllerMP.ajB = floatValue2;
                     C08PacketPlayerBlockPlacement.field_179726_a = pos;
                  } catch (Throwable throwable) {
                     this.logger.error(throwable);
                  }
               }
            );
      } catch (Throwable throwable2) {
         this.logger.error(throwable2);
      }
   }
}
