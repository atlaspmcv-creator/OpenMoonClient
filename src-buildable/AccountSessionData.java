import com.google.gson.annotations.SerializedName;
import lombok.Generated;

public class AccountSessionData {
   @SerializedName("kills")
   private int kills;
   @SerializedName("deaths")
   private int deaths;
   @SerializedName("playTime")
   private long playTime;

   @Generated
   public int getKills() {
      return this.kills;
   }

   @Generated
   public int getDeaths() {
      return this.deaths;
   }

   @Generated
   public long getPlayTime() {
      return this.playTime;
   }

   @Generated
   public AccountSessionData setKills(int value) {
      this.kills = value;
      return this;
   }

   @Generated
   public AccountSessionData setDeaths(int value) {
      this.deaths = value;
      return this;
   }

   @Generated
   public AccountSessionData setPlayTime(long longValue) {
      this.playTime = longValue;
      return this;
   }

   @Generated
   public AccountSessionData() {
   }

   @Generated
   public AccountSessionData(int value, int value2, long longValue) {
      this.kills = value;
      this.deaths = value2;
      this.playTime = longValue;
   }
}
