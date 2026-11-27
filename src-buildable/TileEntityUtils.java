import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityBeacon;
import net.minecraft.tileentity.TileEntityBrewingStand;
import net.minecraft.tileentity.TileEntityChest;
import net.minecraft.tileentity.TileEntityDispenser;
import net.minecraft.tileentity.TileEntityEnchantmentTable;
import net.minecraft.tileentity.TileEntityFurnace;
import net.minecraft.tileentity.TileEntityHopper;
import net.minecraft.util.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.IWorldNameable;

public class TileEntityUtils {
   public static String getTileEntityName(IBlockAccess iBlockAccess, BlockPos pos) {
      TileEntity tileEntity = iBlockAccess.getTileEntity(pos);
      return getTileEntityName(tileEntity);
   }

   public static String getTileEntityName(TileEntity tileEntity) {
      if (tileEntity instanceof IWorldNameable iWorldNameable) {
         updateTileEntityName(tileEntity);
         return !iWorldNameable.hasCustomName() ? null : iWorldNameable.getName();
      } else {
         return null;
      }
   }

   public static void updateTileEntityName(TileEntity tileEntity) {
      BlockPos pos = tileEntity.getPos();
      String text = getTileEntityRawName(tileEntity);
      if (text == null) {
         String text2 = getServerTileEntityRawName(pos);
         text2 = OptiFineConfig.normalize(text2);
         setTileEntityRawName(tileEntity, text2);
      }
   }

   public static String getServerTileEntityRawName(BlockPos pos) {
      TileEntity tileEntity = IntegratedServerUtils.getTileEntity(pos);
      return tileEntity == null ? null : getTileEntityRawName(tileEntity);
   }

   public static String getTileEntityRawName(TileEntity tileEntity) {
      if (tileEntity instanceof TileEntityBeacon) {
         return ((TileEntityBeacon)tileEntity).customName;
      } else if (tileEntity instanceof TileEntityBrewingStand) {
         return ((TileEntityBrewingStand)tileEntity).customName;
      } else if (tileEntity instanceof TileEntityEnchantmentTable) {
         return ((TileEntityEnchantmentTable)tileEntity).customName;
      } else if (tileEntity instanceof TileEntityFurnace) {
         return ((TileEntityFurnace)tileEntity).furnaceCustomName;
      } else {
         return tileEntity instanceof IWorldNameable iWorldNameable && iWorldNameable.hasCustomName() ? iWorldNameable.getName() : null;
      }
   }

   public static boolean setTileEntityRawName(TileEntity tileEntity, String text) {
      if (tileEntity instanceof TileEntityBeacon) {
         ((TileEntityBeacon)tileEntity).customName = text;
         return true;
      } else if (tileEntity instanceof TileEntityBrewingStand) {
         ((TileEntityBrewingStand)tileEntity).customName = text;
         return true;
      } else if (tileEntity instanceof TileEntityEnchantmentTable) {
         ((TileEntityEnchantmentTable)tileEntity).customName = text;
         return true;
      } else if (tileEntity instanceof TileEntityFurnace) {
         ((TileEntityFurnace)tileEntity).furnaceCustomName = text;
         return true;
      } else if (tileEntity instanceof TileEntityChest) {
         ((TileEntityChest)tileEntity).setCustomName(text);
         return true;
      } else if (tileEntity instanceof TileEntityDispenser) {
         ((TileEntityDispenser)tileEntity).setCustomName(text);
         return true;
      } else if (tileEntity instanceof TileEntityHopper) {
         ((TileEntityHopper)tileEntity).setCustomName(text);
         return true;
      } else {
         return false;
      }
   }
}
