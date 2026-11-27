import net.minecraft.block.state.BlockStateBase;

public class MatchBlock {
   private int blockId = -1;
   private int[] metadatas = null;

   public MatchBlock(int value) {
      this.blockId = value;
   }

   public MatchBlock(int value, int value2) {
      this.blockId = value;
      if (value2 >= 0 && value2 <= 15) {
         this.metadatas = new int[]{value2};
      }
   }

   public MatchBlock(int value, int[] valueArray) {
      this.blockId = value;
      this.metadatas = valueArray;
   }

   public int getBlockId() {
      return this.blockId;
   }

   public int[] getMetadatas() {
      return this.metadatas;
   }

   public boolean matches(BlockStateBase blockStateBase) {
      return blockStateBase.Id() == this.blockId && Matches.metadata(blockStateBase.getMetadata(), this.metadatas);
   }

   public boolean matches(int value, int value2) {
      return value == this.blockId && Matches.metadata(value2, this.metadatas);
   }

   public void addMetadata(int value) {
      if (this.metadatas != null && value >= 0 && value <= 15) {
         for (int value2 : this.metadatas) {
            if (value2 == value) {
               return;
            }
         }

         this.metadatas = OptiFineConfig.addIntToArray(this.metadatas, value);
      }
   }

   @Override
   public String toString() {
      return this.blockId + ":" + OptiFineConfig.arrayToString(this.metadatas);
   }
}
