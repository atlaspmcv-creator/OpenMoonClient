import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.moon.events.subscription.Subscribe;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardOpenOption;
import java.util.HashMap;
import java.util.Map;
import lombok.Generated;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.player.EntityPlayer;

public class FriendManager {
   private static final Gson gson = new GsonBuilder().setPrettyPrinting().create();
   private final Map<String, Friend> friendsByName = new HashMap<>();
   private final Map<EntityPlayer, Friend> friendsByPlayer = new HashMap<>();

   public void load(File file) {
      File file2 = new File(file, "friends");
      if (!file2.exists()) {
         file2.mkdirs();
      }

      File file3 = new File(file2, "friends.json");
      if (!file3.exists()) {
         MoonClient.getInstance().getLogger().info("No friends file was detected, skipping");
      } else {
         try (FileReader fileReader = new FileReader(file3)) {
            FriendStore friendStore = (FriendStore)gson.fromJson(fileReader, FriendStore.class);
            if (friendStore != null && friendStore.getFriends() != null) {
               for (Friend friend : friendStore.getFriends()) {
                  if (friend != null && friend.name() != null) {
                     this.friendsByName.put(friend.name(), friend);
                  }
               }
            } else {
               MoonClient.getInstance().getLogger().warn("Friends file contains no friends, skipping");
            }
         } catch (Exception exception) {
            MoonClient.getInstance().getLogger().error(exception, "Failed to load friends");
         }
      }
   }

   public void save(File file) {
      File file2 = new File(file, "friends");
      if (!file2.exists()) {
         file2.mkdirs();
      }

      File file3 = new File(file2, "friends.json");
      String text = gson.toJson(new FriendStore(this.friendsByName.values().toArray(new Friend[0])));

      try {
         Files.writeString(file3.toPath(), text, StandardOpenOption.CREATE, StandardOpenOption.WRITE, StandardOpenOption.TRUNCATE_EXISTING);
      } catch (IOException iOException) {
         MoonClient.getInstance().getLogger().error("Failed to save friends", new Object[]{iOException});
      }
   }

   public void add(String text, String text2) {
      if (this.friendsByName.containsKey(text)) {
         ChatUtils.sendMessage("<red>A friend with the given name already exists!");
      } else {
         Friend friend = new Friend(text);
         if (!text2.isEmpty()) {
            friend.setAlias(text2);
         }

         this.friendsByName.put(text, friend);
         this.friendsByPlayer.clear();
      }
   }

   public void remove(String text) {
      if (!this.friendsByName.containsKey(text)) {
         ChatUtils.sendMessage("<red>The provided friend does not exist!");
      } else {
         this.friendsByName.remove(text);
         this.friendsByPlayer.clear();
      }
   }

   @Subscribe
   public void onTick(TickEvent tickEvent) {
      Minecraft mc = Minecraft.getMinecraft();
      if (tickEvent.getPhase() == TickEvent.a.POST && mc.thePlayer != null && mc.thePlayer.ticksExisted <= 1) {
         this.friendsByPlayer.clear();
      }
   }

   public Friend getFriend(EntityPlayer player) {
      if (this.friendsByPlayer.containsKey(player)) {
         return this.friendsByPlayer.get(player);
      }

      for (Friend friend : this.friendsByName.values()) {
         if (player.getName().equals(friend.name())) {
            this.friendsByPlayer.put(player, friend);
            return friend;
         }
      }

      this.friendsByPlayer.put(player, null);
      return null;
   }

   public boolean isFriend(EntityPlayer player) {
      if (this.friendsByPlayer.containsKey(player)) {
         return this.friendsByPlayer.get(player) != null;
      }

      for (Friend friend : this.friendsByName.values()) {
         if (player.getName().equals(friend.name())) {
            this.friendsByPlayer.put(player, friend);
            return true;
         }
      }

      this.friendsByPlayer.put(player, null);
      return false;
   }

   @Generated
   public Map<String, Friend> getFriends() {
      return this.friendsByName;
   }

   @Generated
   public Map<EntityPlayer, Friend> getCache() {
      return this.friendsByPlayer;
   }
}
