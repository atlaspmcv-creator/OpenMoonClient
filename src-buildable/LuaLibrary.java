import lombok.Generated;
import org.luaj.vm2.LuaTable;

public abstract class LuaLibrary {
   private final String NB;

   public abstract void compose(LuaTable luaTable);

   @Generated
   public String tableName() {
      return this.NB;
   }

   @Generated
   public LuaLibrary(String text) {
      this.NB = text;
   }
}
