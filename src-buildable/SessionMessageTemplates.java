import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;
import lombok.Generated;

public class SessionMessageTemplates {
   private final List<String> killTemplates = new ArrayList<>();
   private final List<String> deathTemplates = new ArrayList<>();
   private File killsFile;
   private File deathsFile;

   public void loadKillTemplates(File file) {
      this.killTemplates.clear();
      this.killTemplates.addAll(this.readLines(file));
      this.killsFile = file;
   }

   public void loadDeathTemplates(File file) {
      this.deathTemplates.clear();
      this.deathTemplates.addAll(this.readLines(file));
      this.deathsFile = file;
   }

   public void reload() {
      if (this.killsFile != null && this.deathsFile != null && this.killsFile.exists() && this.deathsFile.exists()) {
         this.loadKillTemplates(this.killsFile);
         this.loadDeathTemplates(this.deathsFile);
      }
   }

   private List<String> readLines(File file) {
      try {
         return Files.lines(file.toPath()).toList();
      } catch (IOException iOException) {
         return List.of();
      }
   }

   @Generated
   public List<String> getKillTemplates() {
      return this.killTemplates;
   }

   @Generated
   public List<String> getDeathTemplates() {
      return this.deathTemplates;
   }

   @Generated
   public File getKillsFile() {
      return this.killsFile;
   }

   @Generated
   public File getDeathsFile() {
      return this.deathsFile;
   }
}
