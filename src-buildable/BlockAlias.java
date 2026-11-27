import java.util.ArrayList;
import java.util.HashSet;

public class BlockAlias {
   private final int blockAliasId;
   private final MatchBlock[] matchBlocks;

   public BlockAlias(int value, MatchBlock[] matchBlockArray) {
      this.blockAliasId = value;
      this.matchBlocks = matchBlockArray;
   }

   public int getBlockAliasId() {
      return this.blockAliasId;
   }

   public boolean matches(int value, int value2) {
      for (MatchBlock matchBlock : this.matchBlocks) {
         if (matchBlock.matches(value, value2)) {
            return true;
         }
      }

      return false;
   }

   public int[] getMatchBlockIds() {
      HashSet set = new HashSet();

      for (MatchBlock matchBlock : this.matchBlocks) {
         int value = matchBlock.getBlockId();
         set.add(value);
      }

      Integer[] integerValueArray = (Integer[])set.toArray(new Integer[0]);
      return OptiFineConfig.toPrimitive(integerValueArray);
   }

   public MatchBlock[] getMatchBlocks(int value) {
      ArrayList list = new ArrayList();

      for (MatchBlock matchBlock : this.matchBlocks) {
         if (matchBlock.getBlockId() == value) {
            list.add(matchBlock);
         }
      }

      return (MatchBlock[])list.toArray(new MatchBlock[0]);
   }

   @Override
   public String toString() {
      return "block." + this.blockAliasId + "=" + OptiFineConfig.arrayToString(this.matchBlocks);
   }
}
