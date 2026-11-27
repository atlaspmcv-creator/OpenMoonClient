public interface VoxelOcclusionStore {
   void clear();

   void markClear(int value, int value2, int value3);

   void markOccluded(int value, int value2, int value3);

   int getState(int value, int value2, int value3);

   void markLastOccluded();

   void markLastClear();
}
