public class EnumArgumentBuilder<T extends Enum<?>> extends CommandArgumentBuilder<EnumArgument<T>> {
   public EnumArgumentBuilder(Class<T> clazz) {
      this.argument = new EnumArgument<>();
      this.argument.setType(clazz);
   }

   public EnumArgument<T> build() {
      this.argument.loadAliases();
      return (EnumArgument<T>)super.build();
   }
}
