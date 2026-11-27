public class VillagerProfession {
   private final int profession;
   private int[] careers;

   public VillagerProfession(int value) {
      this(value, null);
   }

   public VillagerProfession(int value, int value2) {
      this(value, new int[]{value2});
   }

   public VillagerProfession(int value, int[] valueArray) {
      this.profession = value;
      this.careers = valueArray;
   }

   public boolean matches(int value, int value2) {
      return this.profession == value && (this.careers == null || OptiFineConfig.equalsOne(value2, this.careers));
   }

   private boolean hasCareer(int value) {
      return this.careers != null && OptiFineConfig.equalsOne(value, this.careers);
   }

   public boolean addCareer(int value) {
      if (this.careers == null) {
         this.careers = new int[]{value};
         return true;
      }

      if (this.hasCareer(value)) {
         return false;
      }

      this.careers = OptiFineConfig.addIntToArray(this.careers, value);
      return true;
   }

   public int ajk() {
      return this.profession;
   }

   public int[] getCareers() {
      return this.careers;
   }

   @Override
   public String toString() {
      return this.careers == null ? this.profession + "" : this.profession + ":" + OptiFineConfig.arrayToString(this.careers);
   }
}
