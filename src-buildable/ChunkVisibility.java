import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.Map;
import net.minecraft.entity.Entity;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ClassInheritanceMultiMap;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.storage.ExtendedBlockStorage;

public class ChunkVisibility {
   public static final int MASK_FACINGS = 63;
   public static final EnumFacing[][] enumFacingArrays = makeEnumFacingArrays(false);
   public static final EnumFacing[][] enumFacingOppositeArrays = makeEnumFacingArrays(true);
   private static int counter = 0;
   private static int iMaxStatic = -1;
   private static int iMaxStaticFinal = 16;
   private static World worldLast = null;
   private static int pcxLast = Integer.MIN_VALUE;
   private static int pczLast = Integer.MIN_VALUE;

   public static int getMaxChunkY(World world, Entity entity, int value) {
      int value2 = MathHelper.floor_double(entity.posX) >> 4;
      int value3 = MathHelper.floor_double(entity.posY) >> 4;
      int value4 = MathHelper.floor_double(entity.posZ) >> 4;
      Chunk chunk = world.getChunkFromChunkCoords(value2, value4);
      int value5 = value2 - value;
      int value6 = value2 + value;
      int value7 = value4 - value;
      int value8 = value4 + value;
      if (world != worldLast || value2 != pcxLast || value4 != pczLast) {
         counter = 0;
         iMaxStaticFinal = 16;
         worldLast = world;
         pcxLast = value2;
         pczLast = value4;
      }

      if (counter == 0) {
         iMaxStatic = -1;
      }

      int value9 = iMaxStatic;
      switch (counter) {
         case 0:
            value6 = value2;
            value8 = value4;
            break;
         case 1:
            value5 = value2;
            value8 = value4;
            break;
         case 2:
            value6 = value2;
            value7 = value4;
            break;
         case 3:
            value5 = value2;
            value7 = value4;
      }

      for (int value10 = value5; value10 < value6; value10++) {
         for (int value11 = value7; value11 < value8; value11++) {
            Chunk chunk2 = world.getChunkFromChunkCoords(value10, value11);
            if (!chunk2.isEmpty()) {
               ExtendedBlockStorage[] extendedBlockStorageArray = chunk2.getBlockStorageArray();

               for (int value12 = extendedBlockStorageArray.length - 1; value12 > value9; value12--) {
                  ExtendedBlockStorage extendedBlockStorage = extendedBlockStorageArray[value12];
                  if (extendedBlockStorage != null && !extendedBlockStorage.isEmpty()) {
                     if (value12 > value9) {
                        value9 = value12;
                     }
                     break;
                  }
               }

               try {
                  Map map = chunk2.getTileEntityMap();
                  if (!map.isEmpty()) {
                     for (BlockPos pos : (Iterable<BlockPos>)map.keySet()) {
                        int value13 = pos.getY() >> 4;
                        if (value13 > value9) {
                           value9 = value13;
                        }
                     }
                  }
               } catch (ConcurrentModificationException concurrentModificationException) {
               }

               ClassInheritanceMultiMap[] classInheritanceMultiMapArray = chunk2.getEntityLists();

               for (int value14 = classInheritanceMultiMapArray.length - 1; value14 > value9; value14--) {
                  ClassInheritanceMultiMap classInheritanceMultiMap = classInheritanceMultiMapArray[value14];
                  if (!classInheritanceMultiMap.isEmpty() && (chunk2 != chunk || value14 != value3 || classInheritanceMultiMap.size() != 1)) {
                     if (value14 > value9) {
                        value9 = value14;
                     }
                     break;
                  }
               }
            }
         }
      }

      if (counter < 3) {
         iMaxStatic = value9;
         value9 = iMaxStaticFinal;
      } else {
         iMaxStaticFinal = value9;
         iMaxStatic = -1;
      }

      counter = (counter + 1) % 4;
      return value9 << 4;
   }

   public static boolean isFinished() {
      return counter == 0;
   }

   private static EnumFacing[][] makeEnumFacingArrays(boolean flag) {
      byte byteValue = 64;
      EnumFacing[][] facingArray = new EnumFacing[byteValue][];

      for (int value = 0; value < byteValue; value++) {
         ArrayList list = new ArrayList();

         for (int value2 = 0; value2 < EnumFacing.VALUES.length; value2++) {
            EnumFacing facing = EnumFacing.VALUES[value2];
            EnumFacing facing2 = flag ? facing.getOpposite() : facing;
            int value3 = 1 << facing2.ordinal();
            if ((value & value3) != 0) {
               list.add(facing);
            }
         }

         EnumFacing[] facingArray2 = (EnumFacing[])list.toArray(new EnumFacing[0]);
         facingArray[value] = facingArray2;
      }

      return facingArray;
   }

   public static EnumFacing[] getFacingsNotOpposite(int value) {
      int value2 = ~value & 63;
      return enumFacingOppositeArrays[value2];
   }

   public static void reset() {
      worldLast = null;
   }
}
