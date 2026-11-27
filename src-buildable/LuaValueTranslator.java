import org.luaj.vm2.LuaValue;

public abstract class LuaValueTranslator<T> {
   public abstract LuaValue translate(T object);
}
