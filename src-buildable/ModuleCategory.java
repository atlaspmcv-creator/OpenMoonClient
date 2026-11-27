import lombok.Generated;

public enum ModuleCategory implements DisplayNameProvider {
   COMBAT("Combat", "\uea2c"),
   MOVEMENT("Movement", "\ue566"),
   PLAYER("Player", "\ue7fd"),
   EXPLOIT("Exploit", "\ue868"),
   VISUAL("Visual", "\ue8f4"),
   SCRIPTS("Scripts", "\ue86f");

   private final String fancyName;
   private final String iconCode;

   @Override
   public String displayName() {
      return this.fancyName;
   }

   @Generated
   public String fancyName() {
      return this.fancyName;
   }

   @Generated
   public String iconCode() {
      return this.iconCode;
   }

   @Generated
   ModuleCategory(String text, String text2) {
      this.fancyName = text;
      this.iconCode = text2;
   }
}
