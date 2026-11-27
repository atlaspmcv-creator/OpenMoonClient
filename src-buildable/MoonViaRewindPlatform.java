import de.gerrygames.viarewind.api.ViaRewindConfigImpl;
import de.gerrygames.viarewind.api.ViaRewindPlatform;
import java.io.File;
import java.util.logging.Logger;

public class MoonViaRewindPlatform implements ViaRewindPlatform {
   private static final String abG = "#Specifies how 1.8.x clients should see the cooldown indicator\n#You can choose between TITLE, ACTION_BAR, BOSS_BAR and DISABLED\n#ONLY DISABLE IF YOU HAVE 1.9 COOLDOWN DISABLED ON YOUR SERVER\n#1.8 PLAYERS MAY ASK WHY PVP IS NOT WORKING OTHERWISE\n\n#Specifies how 1.8.x clients should see the cooldown indicator\n#You can choose between TITLE, ACTION_BAR, BOSS_BAR and DISABLED\n#ONLY DISABLE IF YOU HAVE 1.9 COOLDOWN DISABLED ON YOUR SERVER\n#1.8 PLAYERS MAY ASK WHY PVP IS NOT WORKING OTHERWISE\ncooldown-indicator: TITLE\n#Replaces Adventure mode with Survival mode for 1.7.x clients\n#Enable this option if your server is using the 'CanDestroy'\n#or 'CanPlaceOn' flags on items\nreplace-adventure: false\n#Whether 1.9 particles should be replaced by similar ones in\n#1.8 and lower\nreplace-particles: false\n#Max amount of pages for written books before a client gets kicked\nmax-book-pages: 100\n#Max amount of characters in the json (!) string of a book page before a client gets kicked\nmax-book-page-length: 5000\n";

   public MoonViaRewindPlatform(File file) {
      ViaRewindConfigImpl viaRewindConfigImpl = new ViaRewindConfigImpl(file.toPath().resolve("Rewind").resolve("config.yml").toFile());
      viaRewindConfigImpl.reloadConfig();
      this.init(viaRewindConfigImpl);
   }

   public Logger getLogger() {
      return MoonProtocolManager.getInstance().getLogger();
   }
}
