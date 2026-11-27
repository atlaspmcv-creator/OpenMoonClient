import lombok.Generated;

public enum NotificationType {
   SUCCESS("\ue876"),
   ERROR("\ue5cd"),
   INFO("\ue7f4");

   private final String icon;

   @Generated
   public String icon() {
      return this.icon;
   }

   @Generated
   NotificationType(String text) {
      this.icon = text;
   }
}
