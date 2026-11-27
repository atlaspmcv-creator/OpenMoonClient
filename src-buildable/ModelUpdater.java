public class ModelUpdater {
   private final ModelVariableUpdater[] modelVariableUpdaters;

   public ModelUpdater(ModelVariableUpdater[] modelVariableUpdaterArray) {
      this.modelVariableUpdaters = modelVariableUpdaterArray;
   }

   public void update() {
      for (ModelVariableUpdater modelVariableUpdater : this.modelVariableUpdaters) {
         modelVariableUpdater.update();
      }
   }

   public boolean initialize(IModelResolver iModelResolver) {
      for (ModelVariableUpdater modelVariableUpdater : this.modelVariableUpdaters) {
         if (!modelVariableUpdater.initialize(iModelResolver)) {
            return false;
         }
      }

      return true;
   }
}
