import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import lombok.Generated;
import net.minecraft.client.Minecraft;
import org.tinylog.Logger;
import org.tinylog.TaggedLogger;

public abstract class Command {
   protected static final Minecraft minecraft = Minecraft.getMinecraft();
   private static final TaggedLogger logger = Logger.tag("command");
   private final String name;
   private final String description;
   private final String[] aliases;
   private final List<CommandArgument<?>> arguments = new ArrayList<>();

   public abstract CommandExecutionResult execute();

   public void initArguments() {
      for (Field field : this.getClass().getDeclaredFields()) {
         try {
            field.setAccessible(true);
            if (field.get(this) instanceof CommandArgument commandArgument) {
               this.arguments.add(commandArgument);
            }
         } catch (IllegalAccessException illegalAccessException) {
            logger.error("Error while resolving arguments in object " + this, new Object[]{illegalAccessException});
         }
      }
   }

   public List<CommandArgument<?>> getRequiredArguments() {
      return this.arguments.stream().filter(CommandArgument::isRequired).collect(Collectors.toList());
   }

   @Generated
   public String name() {
      return this.name;
   }

   @Generated
   public String getDescription() {
      return this.description;
   }

   @Generated
   public String[] getAliases() {
      return this.aliases;
   }

   @Generated
   public Command(String text, String text2, String[] textArray) {
      this.name = text;
      this.description = text2;
      this.aliases = textArray;
   }

   @Generated
   public List<CommandArgument<?>> getArguments() {
      return this.arguments;
   }
}
