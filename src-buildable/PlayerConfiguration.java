import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.model.ModelBiped;

public class PlayerConfiguration {
   private PlayerItemModel[] bbw = new PlayerItemModel[0];
   private boolean initialized = false;

   public void renderPlayerItems(ModelBiped modelBiped, AbstractClientPlayer abstractClientPlayer, float floatValue, float floatValue2) {
      if (this.initialized) {
         for (PlayerItemModel playerItemModel : this.bbw) {
            playerItemModel.render(modelBiped, abstractClientPlayer, floatValue, floatValue2);
         }
      }
   }

   public boolean isInitialized() {
      return this.initialized;
   }

   public void setInitialized(boolean flag) {
      this.initialized = flag;
   }

   public PlayerItemModel[] getPlayerItemModels() {
      return this.bbw;
   }

   public void addPlayerItemModel(PlayerItemModel playerItemModel) {
      this.bbw = (PlayerItemModel[])OptiFineConfig.addObjectToArray(this.bbw, playerItemModel);
   }
}
