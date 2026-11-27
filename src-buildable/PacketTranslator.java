import lombok.Generated;
import net.minecraft.client.Minecraft;
import net.minecraft.network.Packet;
import org.luaj.vm2.LuaTable;

public abstract class PacketTranslator<T extends Packet> {
   protected static final Minecraft OC = Minecraft.getMinecraft();
   private final Class<T> OD;

   public abstract LuaTable toLuaTable(T packet);

   public abstract void fromLuaTable(LuaTable luaTable, T packet);

   @Generated
   public PacketTranslator(Class<T> clazz) {
      this.OD = clazz;
   }
}
