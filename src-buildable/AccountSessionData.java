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
   public int aT() {
      return this.kills;
   }

   @Generated
   public int aU() {
      return this.deaths;
   }

   @Generated
   public long aV() {
      return this.playTime;
   }

   @Generated
   public AccountSessionData e(int value) {
      this.kills = value;
      return this;
   }

   @Generated
   public AccountSessionData f(int value) {
      this.deaths = value;
      return this;
   }

   @Generated
   public AccountSessionData b(long longValue) {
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
