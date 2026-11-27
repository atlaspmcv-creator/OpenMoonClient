import java.util.Arrays;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public enum StandardErrorReason implements ErrorReason {
   INTERNAL_SERVER_ERROR(2),
   RATE_LIMITED(3),
   INVALID_PACKET_VERSION(4);

   private static final Map<Integer, StandardErrorReason> BY_ID = Arrays.stream(values())
      .collect(Collectors.toMap(StandardErrorReason::getId, Function.identity()));
   private final int id;

   static StandardErrorReason getById(int value) {
      return BY_ID.get(value);
   }

   StandardErrorReason(int value) {
      this.id = value;
   }

   @Override
   public int getId() {
      return this.id;
   }
}
