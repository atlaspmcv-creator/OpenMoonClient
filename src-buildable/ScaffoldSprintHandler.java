import lombok.Generated;
import net.minecraft.client.Minecraft;

public abstract class ScaffoldSprintHandler {
   protected static final Minecraft minecraft = Minecraft.getMinecraft();
   protected ScaffoldWalk scaffold;

   public abstract void onUpdate(UpdateEvent updateEvent);

   public abstract void onMove(MoveEvent moveEvent);

   public abstract void onPacket(PacketEvent packetEvent);

   public abstract void onJump();

   public abstract void disable();

   public abstract void reset();

   @Generated
   public ScaffoldSprintHandler setScaffold(ScaffoldWalk scaffoldWalk) {
      this.scaffold = scaffoldWalk;
      return this;
   }
}
