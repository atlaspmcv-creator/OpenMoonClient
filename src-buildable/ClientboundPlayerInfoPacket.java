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
   protected boolean b(RewoundPacketBuffer rewoundPacketBuffer) {
      if (!super.b(rewoundPacketBuffer)) {
         return false;
      }

      this.N = PlayerRank.getById(rewoundPacketBuffer.aa()).orElse(PlayerRank.NORMAL);
      this.O = PackageRank.getById(rewoundPacketBuffer.aa()).orElse(PackageRank.NONE);
      this.P = MonthlyPackageRank.getById(rewoundPacketBuffer.aa()).orElse(MonthlyPackageRank.NONE);
      this.prefix = rewoundPacketBuffer.b(RewoundPacketBuffer::ab);
      return true;
   }

   @Override
   public void a(RewoundPacketBuffer rewoundPacketBuffer) {
      super.a(rewoundPacketBuffer);
      rewoundPacketBuffer.b(this.N.getId());
      rewoundPacketBuffer.b(this.O.getId());
      rewoundPacketBuffer.b(this.P.getId());
      rewoundPacketBuffer.a(this.prefix, RewoundPacketBuffer::g);
   }

   @Override
   protected int t() {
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
