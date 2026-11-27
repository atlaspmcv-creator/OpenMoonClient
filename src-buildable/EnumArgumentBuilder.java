public class EnumArgumentBuilder<T extends Enum<?>> extends CommandArgumentBuilder<EnumArgument<T>> {
   public EnumArgumentBuilder(Class<T> clazz) {
      this.cb = new EnumArgument<>();
      this.cb.c(clazz);
   }

   public EnumArgument<T> cm() {
      this.cb.co();
      return (EnumArgument<T>)super.ck();
   }
}
