import com.viaversion.viaversion.api.Via;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.platform.ViaPlatformLoader;
import com.viaversion.viaversion.api.protocol.version.VersionProvider;
import com.viaversion.viaversion.bungee.providers.BungeeMovementTransmitter;
import com.viaversion.viaversion.protocols.base.BaseVersionProvider;
import com.viaversion.viaversion.protocols.protocol1_9to1_8.providers.MovementTransmitterProvider;

public class MoonViaPlatformLoader implements ViaPlatformLoader {
   public void load() {
      Via.getManager().getProviders().use(MovementTransmitterProvider.class, new BungeeMovementTransmitter());
      Via.getManager().getProviders().use(VersionProvider.class, new BaseVersionProvider() {
         public int getClosestServerProtocol(UserConnection userConnection) throws Exception {
            return userConnection.isClientSide() ? MoonProtocolManager.getInstance().getProtocolVersion() : super.getClosestServerProtocol(userConnection);
         }
      });
   }

   public void unload() {
   }
}
