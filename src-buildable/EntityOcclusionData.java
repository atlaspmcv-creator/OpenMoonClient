import java.util.UUID;
import lombok.Generated;

public class EntityOcclusionData {
   private final UUID uuid;
   private int queryId;
   private boolean queryReady = true;
   private boolean occluded;
   private long lastQueryTime = 0L;

   @Generated
   public UUID getUuid() {
      return this.uuid;
   }

   @Generated
   public int getQueryId() {
      return this.queryId;
   }

   @Generated
   public boolean isQueryReady() {
      return this.queryReady;
   }

   @Generated
   public boolean isOccluded() {
      return this.occluded;
   }

   @Generated
   public long getLastQueryTime() {
      return this.lastQueryTime;
   }

   @Generated
   public EntityOcclusionData setQueryId(int value) {
      this.queryId = value;
      return this;
   }

   @Generated
   public EntityOcclusionData setQueryReady(boolean flag) {
      this.queryReady = flag;
      return this;
   }

   @Generated
   public EntityOcclusionData setOccluded(boolean flag) {
      this.occluded = flag;
      return this;
   }

   @Generated
   public EntityOcclusionData x(long longValue) {
      this.lastQueryTime = longValue;
      return this;
   }

   @Generated
   public EntityOcclusionData(UUID uUID) {
      this.uuid = uUID;
   }
}
