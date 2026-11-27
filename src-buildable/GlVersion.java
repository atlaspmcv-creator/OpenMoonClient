public class GlVersion {
   private final int major;
   private final int minor;
   private final int release;
   private final String suffix;

   public GlVersion(int value, int value2) {
      this(value, value2, 0);
   }

   public GlVersion(int value, int value2, int value3) {
      this(value, value2, value3, null);
   }

   public GlVersion(int value, int value2, int value3, String text) {
      this.major = value;
      this.minor = value2;
      this.release = value3;
      this.suffix = text;
   }

   public int getMajor() {
      return this.major;
   }

   public int getMinor() {
      return this.minor;
   }

   public int getRelease() {
      return this.release;
   }

   public int toInt() {
      return this.minor > 9 ? this.major * 100 + this.minor : (this.release > 9 ? this.major * 100 + this.minor * 10 + 9 : this.major * 100 + this.minor * 10 + this.release);
   }

   @Override
   public String toString() {
      return this.suffix == null ? this.major + "." + this.minor + "." + this.release : this.major + "." + this.minor + "." + this.release + this.suffix;
   }
}
