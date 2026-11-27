package net.minecraft.server.integrated;

import com.google.common.collect.Lists;
import com.google.common.util.concurrent.Futures;
import java.io.File;
import java.io.IOException;
import net.minecraft.client.ClientBrandRetriever;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ThreadLanServerPing;
import net.minecraft.command.ServerCommandManager;
import net.minecraft.crash.CrashReport;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.PacketThreadUtil;
import net.minecraft.network.play.server.S2BPacketChangeGameState;
import net.minecraft.profiler.PlayerUsageSnooper;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.BlockPos;
import net.minecraft.util.CryptManager;
import net.minecraft.util.HttpUtil;
import net.minecraft.util.Util;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.world.World;
import net.minecraft.world.WorldManager;
import net.minecraft.world.WorldServer;
import net.minecraft.world.WorldServerMulti;
import net.minecraft.world.WorldSettings;
import net.minecraft.world.WorldType;
import net.minecraft.world.demo.DemoWorldServer;
import net.minecraft.world.storage.ISaveHandler;
import net.minecraft.world.storage.WorldInfo;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class IntegratedServer extends MinecraftServer {
   private static final Logger logger = LogManager.getLogger();
   private final Minecraft mc;
   private final WorldSettings theWorldSettings;
   private boolean isGamePaused;
   private boolean isPublic;
   private ThreadLanServerPing lanServerPing;
   private long ticksSaveLast = 0L;
   public World difficultyUpdateWorld = null;
   public BlockPos difficultyUpdatePos = null;
   public DifficultyInstance difficultyLast = null;

   public IntegratedServer(Minecraft var1) {
      super(var1.getProxy(), new File(var1.mcDataDir, USER_CACHE_FILE.getName()));
      this.mc = var1;
      this.theWorldSettings = null;
   }

   public IntegratedServer(Minecraft var1, String var2, String var3, WorldSettings var4) {
      super(new File(var1.mcDataDir, "saves"), var1.getProxy(), new File(var1.mcDataDir, USER_CACHE_FILE.getName()));
      this.setServerOwner(var1.getSession().getUsername());
      this.setFolderName(var2);
      this.setWorldName(var3);
      this.setDemo(var1.Jg());
      this.canCreateBonusChest(var4.isBonusChestEnabled());
      this.setBuildLimit(256);
      this.setConfigManager(new IntegratedPlayerList(this));
      this.mc = var1;
      this.theWorldSettings = this.isDemo() ? DemoWorldServer.demoWorldSettings : var4;
      ISaveHandler var5 = this.getActiveAnvilConverter().getSaveLoader(var2, false);
      WorldInfo var6 = var5.loadWorldInfo();
      if (var6 != null) {
         NBTTagCompound var7 = var6.getPlayerNBTTagCompound();
         if (var7 != null && var7.hasKey("Dimension")) {
            PacketThreadUtil.aDt = var7.getInteger("Dimension");
            this.mc.loadingScreen.setLoadingProgress(-1);
         }
      }
   }

   @Override
   protected ServerCommandManager createNewCommandManager() {
      return new IntegratedServerCommandManager();
   }

   @Override
   protected void loadAllWorlds(String var1, String var2, long var3, WorldType var5, String var6) {
      this.convertMapIfNeeded(var1);
      this.worldServers = new WorldServer[3];
      this.timeOfLastDimensionTick = new long[this.worldServers.length][100];
      ISaveHandler var7 = this.getActiveAnvilConverter().getSaveLoader(var1, true);
      this.setResourcePackFromWorld(this.getFolderName(), var7);
      WorldInfo var8 = var7.loadWorldInfo();
      if (var8 == null) {
         var8 = new WorldInfo(this.theWorldSettings, var2);
      } else {
         var8.setWorldName(var2);
      }

      for (int var9 = 0; var9 < this.worldServers.length; var9++) {
         byte var10 = 0;
         if (var9 == 1) {
            var10 = -1;
         }

         if (var9 == 2) {
            var10 = 1;
         }

         if (var9 == 0) {
            if (this.isDemo()) {
               this.worldServers[var9] = (WorldServer)new DemoWorldServer(this, var7, var8, var10, this.theProfiler).init();
            } else {
               this.worldServers[var9] = (WorldServer)new WorldServer(this, var7, var8, var10, this.theProfiler).init();
            }

            this.worldServers[var9].initialize(this.theWorldSettings);
         } else {
            this.worldServers[var9] = (WorldServer)new WorldServerMulti(this, var7, var10, this.worldServers[0], this.theProfiler).init();
         }

         this.worldServers[var9].addWorldAccess(new WorldManager(this, this.worldServers[var9]));
      }

      this.getConfigurationManager().setPlayerManager(this.worldServers);
      if (this.worldServers[0].getWorldInfo().getDifficulty() == null) {
         this.setDifficultyForAllWorlds(this.mc.gameSettings.difficulty);
      }

      this.initialWorldChunkLoad();
   }

   @Override
   protected boolean startServer() throws IOException {
      MoonClient.getInstance().getEventBus().publish(new ed("Singleplayer", true));
      logger.info("Starting integrated minecraft server version 1.9");
      this.setOnlineMode(true);
      this.setCanSpawnAnimals(true);
      this.setCanSpawnNPCs(true);
      this.setAllowPvp(true);
      this.setAllowFlight(true);
      logger.info("Generating keypair");
      this.setKeyPair(CryptManager.generateKeyPair());
      this.loadAllWorlds(
         this.getFolderName(),
         this.getWorldName(),
         this.theWorldSettings.getSeed(),
         this.theWorldSettings.getTerrainType(),
         this.theWorldSettings.getWorldName()
      );
      this.setMOTD(this.getServerOwner() + " - " + this.worldServers[0].getWorldInfo().getWorldName());
      return true;
   }

   @Override
   public void tick() {
      this.auN();
      boolean var1 = this.isGamePaused;
      this.isGamePaused = Minecraft.getMinecraft().getNetHandler() != null && Minecraft.getMinecraft().isGamePaused();
      if (!var1 && this.isGamePaused) {
         logger.info("Saving and pausing game...");
         this.getConfigurationManager().avd();
         this.dz(false);
      }

      if (this.isGamePaused) {
         synchronized (this.futureTaskQueue) {
            while (!this.futureTaskQueue.isEmpty()) {
               Util.runTask(this.futureTaskQueue.poll(), logger);
            }
         }
      } else {
         super.tick();
         if (this.mc.gameSettings.renderDistanceChunks != this.getConfigurationManager().getViewDistance()) {
            logger.info(
               "Changing view distance to {}, from {}",
               new Object[]{this.mc.gameSettings.renderDistanceChunks, this.getConfigurationManager().getViewDistance()}
            );
            this.getConfigurationManager().setViewDistance(this.mc.gameSettings.renderDistanceChunks);
         }

         if (this.mc.theWorld != null) {
            WorldInfo var9 = this.worldServers[0].getWorldInfo();
            WorldInfo var3 = this.mc.theWorld.getWorldInfo();
            if (!var9.isDifficultyLocked() && var3.getDifficulty() != var9.getDifficulty()) {
               logger.info("Changing difficulty to {}, from {}", new Object[]{var3.getDifficulty(), var9.getDifficulty()});
               this.setDifficultyForAllWorlds(var3.getDifficulty());
            } else if (var3.isDifficultyLocked() && !var9.isDifficultyLocked()) {
               logger.info("Locking difficulty to {}", new Object[]{var3.getDifficulty()});

               for (WorldServer var7 : this.worldServers) {
                  if (var7 != null) {
                     var7.getWorldInfo().setDifficultyLocked(true);
                  }
               }
            }
         }
      }
   }

   @Override
   public boolean canStructuresSpawn() {
      return false;
   }

   @Override
   public WorldSettings.GameType getGameType() {
      return this.theWorldSettings.getGameType();
   }

   @Override
   public EnumDifficulty getDifficulty() {
      return this.mc.theWorld == null ? this.mc.gameSettings.difficulty : this.mc.theWorld.getWorldInfo().getDifficulty();
   }

   @Override
   public boolean isHardcore() {
      return this.theWorldSettings.getHardcoreEnabled();
   }

   @Override
   public boolean shouldBroadcastRconToOps() {
      return true;
   }

   @Override
   public boolean shouldBroadcastConsoleToOps() {
      return true;
   }

   public void dz(boolean var1) {
      if (var1) {
         int var2 = this.getTickCounter();
         int var3 = this.mc.gameSettings.ofAutoSaveTicks;
         if (var2 < this.ticksSaveLast + var3) {
            return;
         }

         this.ticksSaveLast = var2;
      }

      super.saveAllWorlds(var1);
   }

   @Override
   public File getDataDirectory() {
      return this.mc.mcDataDir;
   }

   @Override
   public boolean isDedicatedServer() {
      return false;
   }

   @Override
   public boolean shouldUseNativeTransport() {
      return false;
   }

   @Override
   protected void finalTick(CrashReport var1) {
      this.mc.crashed(var1);
   }

   @Override
   public CrashReport addServerInfoToCrashReport(CrashReport var1) {
      var1 = super.addServerInfoToCrashReport(var1);
      var1.getCategory().addCrashSectionCallable("Type", () -> "Integrated Server (map_client.txt)");
      var1.getCategory()
         .addCrashSectionCallable(
            "Is Modded",
            () -> {
               String var1x = ClientBrandRetriever.getClientModName();
               if (!var1x.equals("vanilla")) {
                  return "Definitely; Client brand changed to '" + var1x + "'";
               }

               var1x = this.getServerModName();
               return !var1x.equals("vanilla")
                  ? "Definitely; Server brand changed to '" + var1x + "'"
                  : (
                     Minecraft.class.getSigners() == null
                        ? "Very likely; Jar signature invalidated"
                        : "Probably not. Jar signature remains and both client + server brands are untouched."
                  );
            }
         );
      return var1;
   }

   @Override
   public void setDifficultyForAllWorlds(EnumDifficulty var1) {
      super.setDifficultyForAllWorlds(var1);
      if (this.mc.theWorld != null) {
         this.mc.theWorld.getWorldInfo().setDifficulty(var1);
      }
   }

   @Override
   public void addServerStatsToSnooper(PlayerUsageSnooper var1) {
      super.addServerStatsToSnooper(var1);
      var1.addClientStat("snooper_partner", this.mc.getPlayerUsageSnooper().getUniqueID());
   }

   @Override
   public boolean isSnooperEnabled() {
      return Minecraft.getMinecraft().isSnooperEnabled();
   }

   @Override
   public String shareToLAN(WorldSettings.GameType var1, boolean var2) {
      try {
         int var3 = -1;

         try {
            var3 = HttpUtil.getSuitableLanPort();
         } catch (IOException var5) {
         }

         if (var3 <= 0) {
            var3 = 25564;
         }

         this.getNetworkSystem().addLanEndpoint(null, var3);
         logger.info("Started on " + var3);
         this.isPublic = true;
         this.lanServerPing = new ThreadLanServerPing(this.getMOTD(), var3 + "");
         this.lanServerPing.start();
         this.getConfigurationManager().setGameType(var1);
         this.getConfigurationManager().setCommandsAllowedForAll(var2);
         return var3 + "";
      } catch (IOException var6) {
         return null;
      }
   }

   @Override
   public void stopServer() {
      super.stopServer();
      if (this.lanServerPing != null) {
         this.lanServerPing.interrupt();
         this.lanServerPing = null;
      }
   }

   @Override
   public void initiateShutdown() {
      if (this.isServerRunning()) {
         Futures.getUnchecked(this.addScheduledTask(() -> {
            for (EntityPlayerMP var2 : Lists.newArrayList(this.getConfigurationManager().getPlayerList())) {
               this.getConfigurationManager().playerLoggedOut(var2);
            }
         }));
      }

      super.initiateShutdown();
      if (this.lanServerPing != null) {
         this.lanServerPing.interrupt();
         this.lanServerPing = null;
      }
   }

   public void setStaticInstance() {
      this.setInstance();
   }

   public boolean getPublic() {
      return this.isPublic;
   }

   @Override
   public void setGameType(WorldSettings.GameType var1) {
      this.getConfigurationManager().setGameType(var1);
   }

   @Override
   public boolean isCommandBlockEnabled() {
      return true;
   }

   @Override
   public int getOpPermissionLevel() {
      return 4;
   }

   private void auN() {
      for (WorldServer var4 : this.worldServers) {
         this.b(var4);
      }
   }

   public DifficultyInstance af(World var1, BlockPos var2) {
      this.difficultyUpdateWorld = var1;
      this.difficultyUpdatePos = var2;
      return this.difficultyLast;
   }

   private void b(WorldServer var1) {
      if (!cak.awM()) {
         this.d(var1);
      }

      if (!cak.awE()) {
         this.c(var1);
      }

      if (cak.aFX) {
         cak.aFX = false;
         cnb.a(cak.axq(), var1);
      }

      if (this.difficultyUpdateWorld == var1 && this.difficultyUpdatePos != null) {
         this.difficultyLast = var1.getDifficultyForLocation(this.difficultyUpdatePos);
         this.difficultyUpdateWorld = null;
         this.difficultyUpdatePos = null;
      }
   }

   private void c(WorldServer var1) {
      WorldInfo var2 = var1.getWorldInfo();
      if (var2.isRaining() || var2.isThundering()) {
         var2.setRainTime(0);
         var2.setRaining(false);
         var1.setRainStrength(0.0F);
         var2.setThunderTime(0);
         var2.setThundering(false);
         var1.setThunderStrength(0.0F);
         this.getConfigurationManager().sendPacketToAllPlayers(new S2BPacketChangeGameState(2, 0.0F));
         this.getConfigurationManager().sendPacketToAllPlayers(new S2BPacketChangeGameState(7, 0.0F));
         this.getConfigurationManager().sendPacketToAllPlayers(new S2BPacketChangeGameState(8, 0.0F));
      }
   }

   private void d(WorldServer var1) {
      WorldInfo var2 = var1.getWorldInfo();
      if (var2.getGameType().getID() == 1) {
         long var3 = var1.getWorldTime();
         long var5 = var3 % 24000L;
         if (cak.awL()) {
            if (var5 <= 1000L) {
               var1.setWorldTime(var3 - var5 + 1001L);
            }

            if (var5 >= 11000L) {
               var1.setWorldTime(var3 - var5 + 24001L);
            }
         }

         if (cak.awN()) {
            if (var5 <= 14000L) {
               var1.setWorldTime(var3 - var5 + 14001L);
            }

            if (var5 >= 22000L) {
               var1.setWorldTime(var3 - var5 + 24000L + 14001L);
            }
         }
      }
   }
}
