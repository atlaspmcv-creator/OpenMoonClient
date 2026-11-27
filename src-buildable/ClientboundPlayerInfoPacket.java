import java.util.Optional;
import net.hypixel.data.rank.MonthlyPackageRank;
import net.hypixel.data.rank.PackageRank;
import net.hypixel.data.rank.PlayerRank;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.ApiStatus.Internal;

public class ClientboundPlayerInfoPacket extends VersionedClientboundPacket {
   private static final int M = 1;
   private PlayerRank N;
   private PackageRank O;
   private MonthlyPackageRank P;
   @Nullable
   private String prefix;

   @Internal
   public ClientboundPlayerInfoPacket(PlayerRank playerRank, PackageRank packageRank, MonthlyPackageRank monthlyPackageRank, @Nullable String text) {
      super(1);
      this.N = playerRank;
      this.O = packageRank;
      this.P = monthlyPackageRank;
      this.prefix = text;
   }

   @Internal
   public ClientboundPlayerInfoPacket(RewoundPacketBuffer rewoundPacketBuffer) {
      super(rewoundPacketBuffer);
   }

   @Override
   protected boolean read(RewoundPacketBuffer rewoundPacketBuffer) {
      if (!super.read(rewoundPacketBuffer)) {
         return false;
      }

      this.N = PlayerRank.getById(rewoundPacketBuffer.readVarInt()).orElse(PlayerRank.NORMAL);
      this.O = PackageRank.getById(rewoundPacketBuffer.readVarInt()).orElse(PackageRank.NONE);
      this.P = MonthlyPackageRank.getById(rewoundPacketBuffer.readVarInt()).orElse(MonthlyPackageRank.NONE);
      this.prefix = rewoundPacketBuffer.readNullable(RewoundPacketBuffer::readString);
      return true;
   }

   @Override
   public void write(RewoundPacketBuffer rewoundPacketBuffer) {
      super.write(rewoundPacketBuffer);
      rewoundPacketBuffer.writeVarInt(this.N.getId());
      rewoundPacketBuffer.writeVarInt(this.O.getId());
      rewoundPacketBuffer.writeVarInt(this.P.getId());
      rewoundPacketBuffer.writeNullable(this.prefix, RewoundPacketBuffer::writeString);
   }

   @Override
   protected int getProtocolVersion() {
      return 1;
   }

   public PlayerRank E() {
      return this.N;
   }

   public PackageRank F() {
      return this.O;
   }

   public MonthlyPackageRank G() {
      return this.P;
   }

   public Optional<String> H() {
      return Optional.ofNullable(this.prefix);
   }

   @Override
   public String toString() {
      return "ClientboundPlayerInfoPacket{playerRank="
         + this.N
         + ", packageRank="
         + this.O
         + ", monthlyPackageRank="
         + this.P
         + ", prefix='"
         + this.prefix
         + "'} "
         + super.toString();
   }
}
