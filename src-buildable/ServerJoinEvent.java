import lombok.Generated;

public class ServerJoinEvent extends Event {
   private String name;
   private boolean firstJoin;

   @Generated
   public String name() {
      return this.name;
   }

   @Generated
   public boolean isFirstJoin() {
      return this.firstJoin;
   }

   @Generated
   public ServerJoinEvent(String text, boolean flag) {
      this.name = text;
      this.firstJoin = flag;
   }
}
