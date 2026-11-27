import com.moon.scripting.api.types.Block;
import org.luaj.vm2.LuaTable;
import org.luaj.vm2.LuaValue;

public class BlockLuaTranslator extends LuaValueTranslator<Block> {
   public LuaValue translate(Block block) {
      if (block == null) {
         return LuaValue.NIL;
      }

      LuaTable luaTable = new LuaTable();
      luaTable.set("name", LuaValue.valueOf(block.name));
      luaTable.set("display_name", LuaValue.valueOf(block.display_name));
      luaTable.set("full_block", LuaValue.valueOf(block.full_block));
      luaTable.set("translucent", LuaValue.valueOf(block.translucent));
      luaTable.set("block_hardness", LuaValue.valueOf(block.block_hardness));
      luaTable.set("relative_hardness", LuaValue.valueOf(block.relative_hardness));
      luaTable.set("slipperiness", LuaValue.valueOf(block.slipperiness));
      return luaTable;
   }
}
