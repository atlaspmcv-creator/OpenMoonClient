import lombok.Generated;
import net.minecraft.scoreboard.ScoreObjective;

public class ScoreboardRenderEvent extends CancellableEvent {
   private final ScoreObjective objective;

   @Generated
   public ScoreObjective getObjective() {
      return this.objective;
   }

   @Generated
   public ScoreboardRenderEvent(ScoreObjective scoreObjective) {
      this.objective = scoreObjective;
   }
}
