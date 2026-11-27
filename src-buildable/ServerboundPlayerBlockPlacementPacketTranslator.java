import net.minecraft.client.Minecraft;
import net.minecraft.item.ItemStack;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;
import net.minecraft.util.BlockPos;
import org.luaj.vm2.LuaTable;
import org.luaj.vm2.LuaValue;

public class ServerboundPlayerBlockPlacementPacketTranslator extends PacketTranslator<C08PacketPlayerBlockPlacement> {
   private final Minecraft minecraft = Minecraft.getMinecraft();

   public ServerboundPlayerBlockPlacementPacketTranslator(Class<C08PacketPlayerBlockPlacement> clazz) {
      super(clazz);
   }

   public LuaTable toLuaTable(C08PacketPlayerBlockPlacement c08PacketPlayerBlockPlacement) {
      LuaTable luaTable = new LuaTable();
      BlockPos pos = c08PacketPlayerBlockPlacement.getPosition();
      luaTable.set("ClientboundLocationPacket", LuaValue.valueOf(pos.getX()));
      luaTable.set("ClientboundPitEventsPacket", LuaValue.valueOf(pos.getY()));
      luaTable.set("ServerboundPartyInfoPacket", LuaValue.valueOf(pos.getZ()));
      luaTable.set("direction", LuaValue.valueOf(c08PacketPlayerBlockPlacement.getPlacedBlockDirection()));
      ItemStack stack = c08PacketPlayerBlockPlacement.anD();
      boolean flag = false;
      if (OC != null && OC.thePlayer != null) {
         ItemStack[] stackArray = Minecraft.getMinecraft().thePlayer.inventory.mainInventory;

         for (int value = 0; value < stackArray.length; value++) {
            ItemStack stack2 = stackArray[value];
            if (stack == stack2) {
               luaTable.set("slot", LuaValue.valueOf(value));
               flag = true;
               break;
            }
         }
      }

      if (!flag || stack == null) {
         luaTable.set("slot", LuaTable.valueOf(-1));
      }

      luaTable.set("facing_x", LuaValue.valueOf(c08PacketPlayerBlockPlacement.getPlacedBlockOffsetX()));
      luaTable.set("facing_y", LuaValue.valueOf(c08PacketPlayerBlockPlacement.getPlacedBlockOffsetY()));
      luaTable.set("facing_z", LuaValue.valueOf(c08PacketPlayerBlockPlacement.getPlacedBlockOffsetZ()));
      return luaTable;
   }

   public void fromLuaTable(LuaTable luaTable, C08PacketPlayerBlockPlacement c08PacketPlayerBlockPlacement) {
      int value = luaTable.get("ClientboundLocationPacket").toint();
      int value2 = luaTable.get("ClientboundPitEventsPacket").toint();
      int value3 = luaTable.get("ServerboundPartyInfoPacket").toint();
      c08PacketPlayerBlockPlacement.U(new BlockPos(value, value2, value3));
      c08PacketPlayerBlockPlacement.gy(luaTable.get("direction").toint());
      if (luaTable.get("slot").toint() != -1 && OC != null && OC.thePlayer != null) {
         c08PacketPlayerBlockPlacement.aN(this.minecraft.thePlayer.inventory.getStackInSlot(luaTable.get("slot").toint()));
      }

      c08PacketPlayerBlockPlacement.ex(luaTable.get("facing_x").tofloat());
      c08PacketPlayerBlockPlacement.ey(luaTable.get("facing_y").tofloat());
      c08PacketPlayerBlockPlacement.ez(luaTable.get("facing_z").tofloat());
   }
}
