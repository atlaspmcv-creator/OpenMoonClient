import java.util.function.Supplier;
import lombok.Generated;

public class WrappedSessionMeta {
   private final Supplier<String> message;
   private final String iconName;
   private final float offset;

   @Generated
   WrappedSessionMeta(Supplier<String> supplier, String text, float floatValue) {
      this.message = supplier;
      this.iconName = text;
      this.offset = floatValue;
   }

   @Generated
   public static WrappedSessionMeta.Builder builder() {
      return new WrappedSessionMeta.Builder();
   }

   @Generated
   public Supplier<String> getMessage() {
      return this.message;
   }

   @Generated
   public String icon() {
      return this.iconName;
   }

   @Generated
   public float getOffset() {
      return this.offset;
   }

   @Generated
   public static class Builder {
      @Generated
      private Supplier<String> messageSupplier;
      @Generated
      private String iconName;
      @Generated
      private float offset;

      @Generated
      Builder() {
      }

      @Generated
      public WrappedSessionMeta.Builder message(Supplier<String> supplier) {
         this.messageSupplier = supplier;
         return this;
      }

      @Generated
      public WrappedSessionMeta.Builder icon(String text) {
         this.iconName = text;
         return this;
      }

      @Generated
      public WrappedSessionMeta.Builder x(float floatValue) {
         this.offset = floatValue;
         return this;
      }

      @Generated
      public WrappedSessionMeta build() {
         return new WrappedSessionMeta(this.messageSupplier, this.iconName, this.offset);
      }

      @Generated
      @Override
      public String toString() {
         return "WrappedSessionMeta.WrappedSessionMetaBuilder(message=" + this.messageSupplier + ", icon=" + this.iconName + ", offset=" + this.offset + ")";
      }
   }
}
