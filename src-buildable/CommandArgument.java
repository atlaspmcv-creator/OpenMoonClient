import lombok.Generated;

public abstract class CommandArgument<T> {
   private String name;
   private String description;
   private Class<T> ce;
   private boolean cf;
   protected T value;

   public abstract boolean parse(String text);

   public boolean parseAll(String[] textArray) {
      return false;
   }

   public abstract String getUsage(String text);

   public abstract ArgumentSeparator getSeparator();

   public abstract boolean isGreedy();

   @Generated
   public String name() {
      return this.name;
   }

   @Generated
   public String bV() {
      return this.description;
   }

   @Generated
   public Class<T> cg() {
      return this.ce;
   }

   @Generated
   public boolean ch() {
      return this.cf;
   }

   @Generated
   public T ci() {
      return this.value;
   }

   @Generated
   public CommandArgument<T> S(String text) {
      this.name = text;
      return this;
   }

   @Generated
   public CommandArgument<T> T(String text) {
      this.description = text;
      return this;
   }

   @Generated
   public CommandArgument<T> c(Class<T> clazz) {
      this.ce = clazz;
      return this;
   }

   @Generated
   public CommandArgument<T> e(boolean flag) {
      this.cf = flag;
      return this;
   }

   @Generated
   public CommandArgument<T> a(T object) {
      this.value = (T)object;
      return this;
   }
}
