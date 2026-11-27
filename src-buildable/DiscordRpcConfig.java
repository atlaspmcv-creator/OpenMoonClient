import lombok.Generated;

public class DiscordRpcConfig {
   private final long abg;
   private final DiscordRpcText abh;
   private final DiscordRpcText abi;
   private DiscordRpcImage abj;
   private DiscordRpcImage abk;
   private boolean abl;
   private int abm;

   @Generated
   DiscordRpcConfig(long longValue, DiscordRpcText discordRpcText, DiscordRpcText discordRpcText2, DiscordRpcImage discordRpcImage, DiscordRpcImage discordRpcImage2, boolean flag, int value) {
      this.abg = longValue;
      this.abh = discordRpcText;
      this.abi = discordRpcText2;
      this.abj = discordRpcImage;
      this.abk = discordRpcImage2;
      this.abl = flag;
      this.abm = value;
   }

   @Generated
   public static DiscordRpcConfig.Builder builder() {
      return new DiscordRpcConfig.Builder();
   }

   @Generated
   public long getApplicationId() {
      return this.abg;
   }

   @Generated
   public DiscordRpcText getState() {
      return this.abh;
   }

   @Generated
   public DiscordRpcText getDescription() {
      return this.abi;
   }

   @Generated
   public DiscordRpcImage getBigImage() {
      return this.abj;
   }

   @Generated
   public DiscordRpcImage getSmallImage() {
      return this.abk;
   }

   @Generated
   public boolean isAutoRefresh() {
      return this.abl;
   }

   @Generated
   public int getRefreshInterval() {
      return this.abm;
   }

   @Generated
   public static class Builder {
      @Generated
      private long abg;
      @Generated
      private DiscordRpcText abh;
      @Generated
      private DiscordRpcText abi;
      @Generated
      private DiscordRpcImage abj;
      @Generated
      private DiscordRpcImage abk;
      @Generated
      private boolean abl;
      @Generated
      private int abm;

      @Generated
      Builder() {
      }

      @Generated
      public DiscordRpcConfig.Builder y(long longValue) {
         this.abg = longValue;
         return this;
      }

      @Generated
      public DiscordRpcConfig.Builder state(DiscordRpcText discordRpcText) {
         this.abh = discordRpcText;
         return this;
      }

      @Generated
      public DiscordRpcConfig.Builder description(DiscordRpcText discordRpcText) {
         this.abi = discordRpcText;
         return this;
      }

      @Generated
      public DiscordRpcConfig.Builder bigImage(DiscordRpcImage discordRpcImage) {
         this.abj = discordRpcImage;
         return this;
      }

      @Generated
      public DiscordRpcConfig.Builder smallImage(DiscordRpcImage discordRpcImage) {
         this.abk = discordRpcImage;
         return this;
      }

      @Generated
      public DiscordRpcConfig.Builder autoRefresh(boolean flag) {
         this.abl = flag;
         return this;
      }

      @Generated
      public DiscordRpcConfig.Builder refreshInterval(int value) {
         this.abm = value;
         return this;
      }

      @Generated
      public DiscordRpcConfig build() {
         return new DiscordRpcConfig(this.abg, this.abh, this.abi, this.abj, this.abk, this.abl, this.abm);
      }

      @Generated
      @Override
      public String toString() {
         return "DiscordRpcConfig.DiscordRpcConfigBuilder(applicationId="
            + this.abg
            + ", state="
            + this.abh
            + ", description="
            + this.abi
            + ", bigImage="
            + this.abj
            + ", smallImage="
            + this.abk
            + ", autoRefresh="
            + this.abl
            + ", refreshInterval="
            + this.abm
            + ")";
      }
   }
}
