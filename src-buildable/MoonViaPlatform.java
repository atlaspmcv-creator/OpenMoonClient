import com.viaversion.viaversion.api.ViaAPI;
import com.viaversion.viaversion.api.command.ViaCommandSender;
import com.viaversion.viaversion.api.configuration.ConfigurationProvider;
import com.viaversion.viaversion.api.configuration.ViaVersionConfig;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.platform.PlatformTask;
import com.viaversion.viaversion.api.platform.UnsupportedSoftware;
import com.viaversion.viaversion.api.platform.ViaPlatform;
import com.viaversion.viaversion.libs.gson.JsonObject;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.GenericFutureListener;
import java.io.File;
import java.nio.file.Path;
import java.util.Collection;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;
import org.apache.logging.log4j.LogManager;

public class MoonViaPlatform implements ViaPlatform<UUID> {
   private static final String abB = "# Thanks for downloading ViaVersion\n# Ensure you look through all these options\n# If you need help:\n# Discord - https://viaversion.com/discord\n# viaversion.com - Discussion tab\n# Docs - https://docs.viaversion.com/display/VIAVERSION/Configuration\n#\n#----------------------------------------------------------#\n#                     GLOBAL OPTIONS                       #\n#----------------------------------------------------------#\n#\n# Should ViaVersion check for updates?\ncheckforupdates: true\n# Send the supported versions with the Status (Ping) response packet\nsend-supported-versions: false\n# Easier to configure alternative to 'block-protocols'. Uses readable version strings with possible '<' and '>' prefixes.\n# An example to block 1.16.4, everything below 1.16, as well as everything above 1.17.1 would be: [\"<1.16\", \"1.16.4\", \">1.17.1\"]\n# You can use both this and the block-protocols option at the same time as well.\nblock-versions: []\n# Block specific Minecraft protocol version numbers.\n# List of all Minecraft protocol versions: http://wiki.vg/Protocol_version_numbers, or use a generator: https://via.krusic22.com\nblock-protocols: []\n# Change the blocked disconnect message\nblock-disconnect-msg: \"You are using an unsupported Minecraft version!\"\n# If you use ProtocolLib, we can't reload without kicking the players.\n# (We don't suggest using reload either, use a plugin manager)\n# You can customise the message we kick people with if you use ProtocolLib here.\nreload-disconnect-msg: \"Server reload, please rejoin!\"\n# We warn when there's a error converting item and block data over versions, should we suppress these? (Only suggested if spamming)\nsuppress-conversion-warnings: false\n#\n#----------------------------------------------------------#\n#                     BUNGEE OPTIONS                       #\n#----------------------------------------------------------#\n#\n# BungeeCord allows you to have different server versions inside.\n# Instead of you entering all the versions of these servers, we can ping them.\n#\n# What interval would you like us to ping at? (in seconds)\n# Use -1 to disable.\nbungee-ping-interval: 60\n# If the above is enabled, should we save the info to the config (in the section below)\nbungee-ping-save: true\n# To get a servers protocol, ViaVersion will do the following:\n# Look for the server in the following section, then look for the last ping if bungee-ping is enabled\n# otherwise use default.\n#\n# The format for the following is:\n#  servername: protocolversion\n# You can find protocol ids on http://wiki.vg/Protocol_version_numbers\n# It will fallback to the default option if none found.\nbungee-servers: {}\n#\n#----------------------------------------------------------#\n#                    VELOCITY OPTIONS                      #\n#----------------------------------------------------------#\n#\n# Velocity allows you to have different server versions inside.\n# Instead of you entering all the versions of these servers, we can ping them.\n#\n# What interval would you like us to ping at? (in seconds)\n# Use -1 to disable.\nvelocity-ping-interval: 60\n# If the above is enabled, should we save the info to the config (in the section below)\nvelocity-ping-save: true\n# To get a servers protocol, ViaVersion will do the following:\n# Look for the server in the following section, then look for the last ping if velocity-ping is enabled\n# otherwise use default.\n#\n# The format for the following is:\n#  servername: protocolversion\n# You can find protocol ids on http://wiki.vg/Protocol_version_numbers\n# It will fallback to the default option if none found.\nvelocity-servers: {}\n#\n#----------------------------------------------------------#\n#                  GLOBAL PACKET LIMITER                   #\n#----------------------------------------------------------#\n# THIS FEATURE IS DISABLED ON 1.17.1+ PAPER SERVERS, SINCE IT HAS A BETTER PACKET-LIMITER INBUILT\n#\n# Packets Per Second (PPS) limiter (Use -1 on max-pps and tracking-period to disable)\n# Clients by default send around 20-90 packets per second.\n#\n# What is the maximum per second a client can send (Use %pps to display their pps)\n# Use -1 to disable.\nmax-pps: 800\nmax-pps-kick-msg: \"You are sending too many packets!\"\n#\n# We can also kick them if over a period they send over a threshold a certain amount of times.\n#\n# Period to track (in seconds)\n# Use -1 to disable.\ntracking-period: 6\n# How many packets per second counts as a warning\ntracking-warning-pps: 120\n# How many warnings over the interval can we have\n# This can never be higher than \"tracking-period\"\ntracking-max-warnings: 4\ntracking-max-kick-msg: \"You are sending too many packets, :(\"\n#\n#----------------------------------------------------------#\n#                 MULTIPLE VERSIONS OPTIONS                #\n#----------------------------------------------------------#\n#\n# Should we enable our hologram patch?\n# If they're in the wrong place enable this\nhologram-patch: false\n# This is the offset, should work as default when enabled.\nhologram-y: -0.96\n# Should we disable piston animation for 1.11/1.11.1 clients?\n# In some cases when firing lots of pistons it crashes them.\npiston-animation-patch: false\n# Should we fix nbt for 1.12 and above clients in chat messages (causes invalid item)\nchat-nbt-fix: true\n# Experimental - Should we fix shift quick move action for 1.12 clients (causes shift + double click not to work when moving items) (only works on 1.8-1.11.2 bukkit based servers)\nquick-move-action-fix: false\n# Should we use prefix for team colour on 1.13 and above clients\nteam-colour-fix: true\n# 1.13 introduced new auto complete which can trigger \"Kicked for spamming\" for servers older than 1.13, the following option will disable it completely.\ndisable-1_13-auto-complete: false\n# The following option will delay the tab complete request in x ticks if greater than 0, if other tab-complete is received, the previous is cancelled\n1_13-tab-complete-delay: 0\n# For 1.13 clients the smallest (1 layer) snow doesn't have collision, this will send these as 2 snowlayers for 1.13+ clients to prevent them bugging through them\nfix-low-snow-collision: false\n# Infested blocks are instantly breakable for 1.13+ clients, resulting in them being unable to break them on sub 1.13 servers. This remaps them to their normal stone variants\nfix-infested-block-breaking: true\n# In 1.14 the client page limit has been upped to 100 (from 50). Some anti-exploit plugins ban when clients go higher than 50. This option cuts edited books to 50 pages.\ntruncate-1_14-books: false\n# This prevents clients using 1.9-1.13 on 1.8 servers from receiving no knockback/having velocity bugs whilst sneaking under a block.\nchange-1_9-hitbox: false\n# Similar to the above, but for 1.14+ players on 1.8-1.13 servers.\n# WARNING: This gives 1.14+ players the ability to sneak under blocks, that players under that version cannot (sneaking in places that are only 1.5 blocks high)!\n# Another thing to remember is that those players might be missed by projectiles and other hits directed at the very top of their head whilst sneaking.\nchange-1_14-hitbox: false\n# Fixes 1.14+ clients on sub 1.14 servers having a light value of 0 for non full blocks.\nfix-non-full-blocklight: true\n# Fixes walk animation not shown when health is set to Float.NaN\nfix-1_14-health-nan: true\n# Should 1.15+ clients respawn instantly / without showing a death screen?\nuse-1_15-instant-respawn: false\n#\n# Enable serverside block-connections for 1.13+ clients - all of the options in this section are built around this option\nserverside-blockconnections: true\n# Sets the method for the block connections (world for highly experimental (USE AT OWN RISK) world-level or packet for packet-level)\nblockconnection-method: packet\n# When activated, only the most important blocks are stored in the blockstorage. (fences, glass panes etc. won't connect to solid blocks)\nreduce-blockstorage-memory: false\n# When activated with serverside-blockconnections, flower parts with blocks above will be sent as stems\n# Useful for lobbyservers where users can't build and those stems are used decoratively\nflowerstem-when-block-above: false\n# Vines that are not connected to blocks will be mapped to air, else 1.13+ would still be able to climb up on them.\nvine-climb-fix: false\n#\n# Ignores incoming plugin channel messages of 1.16+ clients with channel names longer than 32 characters.\n# CraftBukkit had this limit hardcoded until 1.16, so we have to assume any server/proxy might have this arbitrary check present.\nignore-long-1_16-channel-names: true\n#\n# Force 1.17+ client to accept the server resource pack; they will automatically disconnect if they decline.\nforced-use-1_17-resource-pack: false\n# The message to be displayed at the prompt when the 1.17+ client receives the server resource pack.\nresource-pack-1_17-prompt: ''\n#\n# Caches light until chunks are unloaded to allow subsequent chunk update packets as opposed to instantly uncaching when the first chunk data is sent.\n# Only disable this if you know what you are doing.\ncache-1_17-light: true\n#\n# 1.19 chat type formats used for 1.19.1+ clients.\nchat-types-1_19:\n  chat.type.text: \"<%s> %s\"\n  chat.type.announcement: \"[%s] %s\"\n  commands.message.display.incoming: \"%s whispers to you: %s\"\n  chat.type.team.text: \"%s <%s> %s\"\n  chat.type.emote: \"* %s %s\"\n#\n#----------------------------------------------------------#\n#             1.9+ CLIENTS ON 1.8 SERVERS OPTIONS          #\n#----------------------------------------------------------#\n#\n# No collide options, these allow you to configure how collision works.\n# Do you want us to prevent collision?\nprevent-collision: true\n# If the above is true, should we automatically team players until you do?\nauto-team: true\n# When enabled if certain metadata can't be read we won't tell you about it\nsuppress-metadata-errors: false\n# When enabled 1.9+ will be able to block by using shields\nshield-blocking: true\n# If this setting is active, the main hand is used instead of the off hand to trigger the blocking of the player.\n# With the main hand the blocking starts way faster.\n# (Requires \"show-shield-when-sword-in-hand\" to be disabled)\nno-delay-shield-blocking: false\n# If this setting is active, the shield will appear immediately for 1.9+ when you hold a sword in your main hand.\n# The shield disappears when you switch to another item.\n# (Requires \"shield-blocking\" to be enabled)\nshow-shield-when-sword-in-hand: false\n# Enable player tick simulation, this fixes eating, drinking, nether portals.\nsimulate-pt: true\n# Should we use nms player to simulate packets, (may fix anti-cheat issues)\nnms-player-ticking: true\n# Should we patch boss bars so they work? (Default: true, disable if you're having issues)\nbossbar-patch: true\n# If your boss bar flickers on 1.9+, set this to 'true'. It will keep all boss bars on 100% (not recommended)\nbossbar-anti-flicker: false\n# This will show the new effect indicator in the top-right corner for 1.9+ players.\nuse-new-effect-indicator: true\n# Show the new death messages for 1.9+ on the death screen\nuse-new-deathmessages: true\n# Should we cache our items, this will prevent server from being lagged out, however the cost is a constant task caching items\nitem-cache: true\n# Patch the anti xray to work on 1.9+ (If your server is 1.8) This can cost more performance, so disable it if you don't use it.\nanti-xray-patch: true\n# Should we replace extended pistons to fix 1.10.1 (Only on chunk load)\nreplace-pistons: false\n# What id should we replace with, default is air. (careful of players getting stuck standing on them)\nreplacement-piston-id: 0\n# Fix 1.9+ clients not rendering the far away chunks and improve chunk rendering when moving fast (Increases network usage and decreases client fps slightly)\nchunk-border-fix: false\n# Force the string -> json transform\nforce-json-transform: false\n# Minimize the cooldown animation in 1.8 servers\nminimize-cooldown: true\n# Allows 1.9+ left-handedness (main hand) on 1.8 servers\nleft-handed-handling: true\n# Get the world names which should be returned for each vanilla dimension\nmap-1_16-world-names:\n  overworld: \"minecraft:overworld\"\n  nether: \"minecraft:the_nether\"\n  end: \"minecraft:the_end\"\n";
   private final Logger logger = new MoonProtocolLogger(LogManager.getLogger("ViaVersion"));
   private MoonViaConfig config;
   private final File dataFolder;
   private final MoonViaAPI api;

   public MoonViaPlatform(File file) {
      Path path = file.toPath().resolve("ViaVersion");
      this.config = new MoonViaConfig(path.resolve("viaversion.yml").toFile());
      this.dataFolder = path.toFile();
      this.api = new MoonViaAPI();
   }

   public Logger getLogger() {
      return this.logger;
   }

   public String getPlatformName() {
      return "MoonProtocol";
   }

   public String getPlatformVersion() {
      return String.valueOf(MoonProtocolManager.getInstance().getDefaultProtocolVersion());
   }

   public boolean isProxy() {
      return ViaPlatform.super.isProxy();
   }

   public String getPluginVersion() {
      return "4.1.1";
   }

   public ViaPlatformTask runAsync(Runnable runnable) {
      return new ViaPlatformTask(CompletableFuture.runAsync(runnable, MoonProtocolManager.getInstance().getExecutor()).exceptionally(throwable -> {
         if (!(throwable instanceof CancellationException)) {
            throwable.printStackTrace();
         }

         return null;
      }));
   }

   public ViaPlatformTask runSync(Runnable runnable) {
      return new ViaPlatformTask(MoonProtocolManager.getInstance().getEventLoop().submit(runnable).addListener(this.newExceptionListener()));
   }

   public PlatformTask runSync(Runnable runnable, long longValue) {
      return new ViaPlatformTask(MoonProtocolManager.getInstance().getEventLoop().schedule(() -> this.runSync(runnable), longValue * 50L, TimeUnit.MILLISECONDS).addListener(this.newExceptionListener()));
   }

   public PlatformTask runRepeatingSync(Runnable runnable, long longValue) {
      return new ViaPlatformTask(MoonProtocolManager.getInstance().getEventLoop().scheduleAtFixedRate(() -> this.runSync(runnable), 0L, longValue * 50L, TimeUnit.MILLISECONDS).addListener(this.newExceptionListener()));
   }

   private <T extends Future<?>> GenericFutureListener<T> newExceptionListener() {
      return future -> {
         if (!future.isCancelled() && future.cause() != null) {
            future.cause().printStackTrace();
         }
      };
   }

   public ViaCommandSender[] getOnlinePlayers() {
      return new ViaCommandSender[10000];
   }

   public void sendMessage(UUID uUID, String text) {
   }

   public boolean kickPlayer(UUID uUID, String text) {
      return false;
   }

   public boolean disconnect(UserConnection userConnection, String text) {
      return ViaPlatform.super.disconnect(userConnection, text);
   }

   public boolean isPluginEnabled() {
      return true;
   }

   public ViaAPI<UUID> getApi() {
      return this.api;
   }

   public ViaVersionConfig getConf() {
      return this.config;
   }

   public ConfigurationProvider getConfigurationProvider() {
      return this.config;
   }

   public File getDataFolder() {
      return this.dataFolder;
   }

   public void onReload() {
   }

   public JsonObject getDump() {
      return new JsonObject();
   }

   public boolean isOldClientsAllowed() {
      return true;
   }

   public Collection<UnsupportedSoftware> getUnsupportedSoftwareClasses() {
      return ViaPlatform.super.getUnsupportedSoftwareClasses();
   }

   public boolean hasPlugin(String text) {
      return false;
   }
}
