import lombok.Generated;

public class RepeatingTask implements Runnable {
   private final OcclusionCuller occlusionCuller;

   @Override
   public void run() {
      while (true) {
         this.occlusionCuller.run();
      }
   }

   @Generated
   public RepeatingTask(OcclusionCuller occlusionCuller2) {
      this.occlusionCuller = occlusionCuller2;
   }
}
