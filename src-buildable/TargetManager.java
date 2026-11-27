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

public class TargetManager {
   private static final Gson gson = new GsonBuilder().setPrettyPrinting().create();
   private final Map<String, Target> targetsByName = new HashMap<>();
   private final Map<EntityPlayer, Target> targetsByPlayer = new HashMap<>();

   public void load(File file) {
      File file2 = new File(file, "targets");
      if (!file2.exists()) {
         file2.mkdirs();
      }

      File file3 = new File(file2, "targets.json");
      if (!file3.exists()) {
         MoonClient.getInstance().getLogger().info("No targets file was detected, skipping");
      } else {
         try {
            TargetStore targetStore = (TargetStore)gson.fromJson(new FileReader(file3), TargetStore.class);

            for (Target target : targetStore.getTargets()) {
               this.targetsByName.put(target.name(), target);
            }
         } catch (Exception exception) {
            MoonClient.getInstance().getLogger().error("Failed to load targets", new Object[]{exception});
         }
      }
   }

   public void save(File file) {
      File file2 = new File(file, "targets");
      if (!file2.exists()) {
         file2.mkdirs();
      }

      File file3 = new File(file2, "targets.json");
      String text = gson.toJson(new TargetStore(this.targetsByName.values().toArray(new Target[0])));

      try {
         Files.writeString(file3.toPath(), text, StandardOpenOption.CREATE, StandardOpenOption.WRITE, StandardOpenOption.TRUNCATE_EXISTING);
      } catch (IOException iOException) {
         MoonClient.getInstance().getLogger().error("Failed to save targets", new Object[]{iOException});
      }
   }

   public void add(String text) {
      if (this.targetsByName.containsKey(text)) {
         ChatUtils.sendMessage("<red>A target with the given name already exists!");
      } else {
         Target target = new Target(text);
         this.targetsByName.put(text, target);
         this.targetsByPlayer.clear();
      }
   }

   public void remove(String text) {
      if (!this.targetsByName.containsKey(text)) {
         ChatUtils.sendMessage("<red>The provided target does not exist!");
      } else {
         this.targetsByName.remove(text);
         this.targetsByPlayer.clear();
      }
   }

   @Subscribe
   public void onTick(TickEvent tickEvent) {
      Minecraft mc = Minecraft.getMinecraft();
      if (tickEvent.getPhase() == TickEvent.a.POST && mc.thePlayer != null && mc.thePlayer.ticksExisted <= 1) {
         this.targetsByPlayer.clear();
      }
   }

   public Target getTarget(EntityPlayer player) {
      if (this.targetsByPlayer.containsKey(player)) {
         return this.targetsByPlayer.get(player);
      }

      for (Target target : this.targetsByName.values()) {
         if (player.getName().equals(target.name())) {
            this.targetsByPlayer.put(player, target);
            return target;
         }
      }

      this.targetsByPlayer.put(player, null);
      return null;
   }

   public boolean isTarget(EntityPlayer player) {
      if (this.targetsByPlayer.containsKey(player)) {
         return this.targetsByPlayer.get(player) != null;
      }

      for (Target target : this.targetsByName.values()) {
         if (player.getName().equals(target.name())) {
            this.targetsByPlayer.put(player, target);
            return true;
         }
      }

      this.targetsByPlayer.put(player, null);
      return false;
   }

   @Generated
   public Map<String, Target> getTargets() {
      return this.targetsByName;
   }

   @Generated
   public Map<EntityPlayer, Target> getCache() {
      return this.targetsByPlayer;
   }
}
