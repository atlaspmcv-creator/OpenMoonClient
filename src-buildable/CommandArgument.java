import lombok.Generated;

public abstract class CommandArgument<T> {
   private String name;
   private String description;
   private Class<T> type;
   private boolean required;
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
   public String getDescription() {
      return this.description;
   }

   @Generated
   public Class<T> getType() {
      return this.type;
   }

   @Generated
   public boolean isRequired() {
      return this.required;
   }

   @Generated
   public T getValue() {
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
   public CommandArgument<T> setType(Class<T> clazz) {
      this.type = clazz;
      return this;
   }

   @Generated
   public CommandArgument<T> setRequired(boolean flag) {
      this.required = flag;
      return this;
   }

   @Generated
   public CommandArgument<T> setValue(T object) {
      this.value = (T)object;
      return this;
   }
}
