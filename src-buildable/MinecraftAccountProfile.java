import java.util.UUID;
import lombok.Generated;

public class MinecraftAccountProfile {
   private final UUID uuid;
   private final String username;
   private final AccountTokens tokens;

   @Generated
   public UUID getUuid() {
      return this.uuid;
   }

   @Generated
   public String getUsername() {
      return this.username;
   }

   @Generated
   public AccountTokens getTokens() {
      return this.tokens;
   }

   @Generated
   public MinecraftAccountProfile(UUID uUID, String text, AccountTokens accountTokens) {
      this.uuid = uUID;
      this.username = text;
      this.tokens = accountTokens;
   }
}
