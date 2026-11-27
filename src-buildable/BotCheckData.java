import lombok.Generated;

public class BotCheckData {
   private final long firstSeen;
   private final int entityId;
   private final double spawnDistance;
   private long ping;
   private int swingCount;
   private boolean heardSound;
   private boolean moved;

   public void setPing(long longValue) {
      this.ping = longValue;
   }

   public void recordSwing() {
      this.swingCount++;
   }

   public void recordSound() {
      this.heardSound = true;
   }

   public void recordMovement() {
      this.moved = true;
   }

   @Generated
   public long getFirstSeen() {
      return this.firstSeen;
   }

   @Generated
   public int getEntityId() {
      return this.entityId;
   }

   @Generated
   public double getSpawnDistance() {
      return this.spawnDistance;
   }

   @Generated
   public long getPing() {
      return this.ping;
   }

   @Generated
   public int getSwingCount() {
      return this.swingCount;
   }

   @Generated
   public boolean hasHeardSound() {
      return this.heardSound;
   }

   @Generated
   public boolean hasMoved() {
      return this.moved;
   }

   @Generated
   public BotCheckData(long longValue, int value, double doubleValue) {
      this.firstSeen = longValue;
      this.entityId = value;
      this.spawnDistance = doubleValue;
   }
}
