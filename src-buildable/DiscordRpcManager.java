import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import lombok.Generated;
import net.arikia.dev.drpc.DiscordEventHandlers;
import net.arikia.dev.drpc.DiscordRPC;
import net.arikia.dev.drpc.DiscordEventHandlers.Builder;
import org.tinylog.Logger;
import org.tinylog.TaggedLogger;

public class DiscordRpcManager {
   private static final TaggedLogger abd = Logger.tag("rpc");
   private final ScheduledExecutorService abe = Executors.newScheduledThreadPool(4);
   private final DiscordRpcConfig abf;
   private boolean initialized;
   private boolean visible;
   private long start;

   public void connect() {
      if (!this.visible) {
         abd.info("Connecting to discord...");
         DiscordEventHandlers discordEventHandlers = new Builder()
            .setReadyEventHandler(discordUser -> {
               abd.info("Discord RPC connected for " + discordUser.username + "#" + discordUser.discriminator + " (" + discordUser.userId + ")");
               if (this.abf.isAutoRefresh()) {
                  this.abe.scheduleAtFixedRate(this::updatePresence, this.abf.getRefreshInterval(), this.abf.getRefreshInterval(), TimeUnit.MILLISECONDS);
               }
            })
            .setDisconnectedEventHandler((value, text) -> abd.info("Discord RPC disconnected " + value + " (" + text + ")"))
            .setErroredEventHandler((value2, text2) -> abd.error("Discord RPC error " + value2 + " (" + text2 + ")"))
            .build();
         if (!this.initialized) {
            DiscordRPC.discordInitialize(String.valueOf(this.abf.getApplicationId()), discordEventHandlers, true);
            this.abe.scheduleAtFixedRate(() -> {
               abd.debug("Polling...");

               try {
                  DiscordRPC.discordRunCallbacks();
               } catch (Exception exception) {
                  abd.error(exception);
               }
            }, 50L, 50L, TimeUnit.MILLISECONDS);
            this.initialized = true;
         }

         this.visible = true;
         this.start = System.currentTimeMillis();
      }
   }

   public void updatePresence() {
      if (this.visible) {
         try {
            abd.debug("Updating rich presence...");
            DiscordRpcImage discordRpcImage = this.abf.getBigImage();
            DiscordRpcImage discordRpcImage2 = this.abf.getSmallImage();
            net.arikia.dev.drpc.DiscordRichPresence.Builder builder = new net.arikia.dev.drpc.DiscordRichPresence.Builder(this.abf.getState().content())
               .setDetails(this.abf.getDescription().content())
               .setStartTimestamps(this.start);
            if (discordRpcImage != null) {
               builder = builder.setBigImage(discordRpcImage.getImageKey(), discordRpcImage.getTextSupplier().get());
            }

            if (discordRpcImage2 != null) {
               builder = builder.setSmallImage(discordRpcImage2.getImageKey(), discordRpcImage2.getTextSupplier().get());
            }

            DiscordRPC.discordUpdatePresence(builder.build());
         } catch (Exception exception) {
            abd.error(exception);
         }
      }
   }

   public void disconnect() {
      if (this.visible) {
         abd.info("Stopping discord rpc...");
         DiscordRPC.discordClearPresence();
         this.visible = false;
      }
   }

   @Generated
   private DiscordRpcManager(DiscordRpcConfig discordRpcConfig) {
      this.abf = discordRpcConfig;
   }

   @Generated
   public static DiscordRpcManager create(DiscordRpcConfig discordRpcConfig) {
      return new DiscordRpcManager(discordRpcConfig);
   }
}
