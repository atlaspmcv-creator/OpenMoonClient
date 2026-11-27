public enum ProgramType {
   NONE(""),
   SHADOW("shadow"),
   GBUFFERS("gbuffers"),
   DEFERRED("deferred"),
   COMPOSITE("composite");

   private final String name;

   ProgramType(String text) {
      this.name = text;
   }

   public String getName() {
      return this.name;
   }
}
