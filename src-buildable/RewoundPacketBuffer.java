import io.netty.buffer.ByteBuf;
import io.netty.handler.codec.DecoderException;
import io.netty.handler.codec.EncoderException;
import io.netty.util.CharsetUtil;
import java.util.Optional;
import java.util.UUID;
import java.util.function.BiConsumer;
import java.util.function.Function;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.ApiStatus.Internal;

@Internal
public class RewoundPacketBuffer {
   private static final int maxBytesPerChar = (int)CharsetUtil.getEncoder(CharsetUtil.UTF_8).maxBytesPerChar();
   private static final int maxStringLength = 32767;
   private final ByteBuf buffer;

   public RewoundPacketBuffer(ByteBuf byteBuf) {
      this.buffer = byteBuf;
   }

   public boolean readBoolean() {
      return this.buffer.readBoolean();
   }

   public RewoundPacketBuffer writeBoolean(boolean flag) {
      this.buffer.writeBoolean(flag);
      return this;
   }

   public int readVarInt() {
      int value = 0;
      int value2 = 0;

      byte byteValue;
      do {
         byteValue = this.buffer.readByte();
         value |= (byteValue & 127) << value2++ * 7;
         if (value2 > 5) {
            throw new RuntimeException("VarInt too big");
         }
      } while ((byteValue & 128) == 128);

      return value;
   }

   public RewoundPacketBuffer writeVarInt(int value) {
      if ((value & -128) == 0) {
         this.buffer.writeByte(value);
      } else if ((value & -16384) == 0) {
         this.buffer.writeShort((value & 127 | 128) << 8 | value >>> 7 & 127);
      } else if ((value & -2097152) == 0) {
         this.buffer.writeMedium((value & 127 | 128) << 16 | (value >>> 7 & 127 | 128) << 8 | value >>> 14 & 127);
      } else if ((value & -268435456) == 0) {
         this.buffer.writeInt((value & 127 | 128) << 24 | (value >>> 7 & 127 | 128) << 16 | (value >>> 14 & 127 | 128) << 8 | value >>> 21 & 127);
      } else {
         this.buffer.writeInt((value & 127 | 128) << 24 | (value >>> 7 & 127 | 128) << 16 | (value >>> 14 & 127 | 128) << 8 | value >>> 21 & 127 | 128);
         this.buffer.writeByte(value >>> 28);
      }

      return this;
   }

   public long readLong() {
      return this.buffer.readLong();
   }

   public RewoundPacketBuffer writeLong(long longValue) {
      this.buffer.writeLong(longValue);
      return this;
   }

   public double readDouble() {
      return this.buffer.readDouble();
   }

   public RewoundPacketBuffer writeDouble(double doubleValue) {
      this.buffer.writeDouble(doubleValue);
      return this;
   }

   public String readString() {
      return this.readString(32767);
   }

   public String readString(int value) {
      int value2 = value * maxBytesPerChar;
      int value3 = this.readVarInt();
      if (value3 > value2) {
         throw new DecoderException("String too long (length " + value3 + ", max " + value2 + ")");
      } else if (value3 < 0) {
         throw new DecoderException("String length is less than zero!");
      } else {
         int value4 = this.buffer.readableBytes();
         if (value3 > value4) {
            throw new DecoderException("Not enough readable bytes - bytes: " + value4 + " length: " + value3);
         } else {
            String text = this.buffer.toString(this.buffer.readerIndex(), value3, CharsetUtil.UTF_8);
            this.buffer.readerIndex(this.buffer.readerIndex() + value3);
            if (text.length() > value) {
               throw new DecoderException("String length " + text.length() + " is longer than maximum allowed " + value);
            } else {
               return text;
            }
         }
      }
   }

   public RewoundPacketBuffer writeString(String text) {
      return this.writeString(text, 32767);
   }

   public RewoundPacketBuffer writeString(String text, int value) {
      if (text.length() > value) {
         throw new EncoderException("String too long (length " + text.length() + ", max " + value + ")");
      }

      int value2 = value * maxBytesPerChar;
      byte[] byteValueArray = text.getBytes(CharsetUtil.UTF_8);
      if (byteValueArray.length > value2) {
         throw new EncoderException("String too long (bytes " + byteValueArray.length + ", max " + value2 + ")");
      }

      this.writeVarInt(byteValueArray.length);
      this.buffer.writeBytes(byteValueArray);
      return this;
   }

   public UUID readUUID() {
      return new UUID(this.buffer.readLong(), this.buffer.readLong());
   }

   public RewoundPacketBuffer writeUUID(UUID uUID) {
      this.buffer.writeLong(uUID.getMostSignificantBits());
      this.buffer.writeLong(uUID.getLeastSignificantBits());
      return this;
   }

   public <T> Optional<T> readOptional(Function<RewoundPacketBuffer, T> function) {
      return this.readBoolean() ? Optional.of((T)function.apply(this)) : Optional.empty();
   }

   @Nullable
   public <T> T readNullable(Function<RewoundPacketBuffer, T> function) {
      return (T)(this.readBoolean() ? function.apply(this) : null);
   }

   public <T> RewoundPacketBuffer writeOptional(Optional<T> optional, BiConsumer<RewoundPacketBuffer, T> biConsumer) {
      return this.writeNullable(optional.orElse(null), biConsumer);
   }

   public <T> RewoundPacketBuffer writeNullable(@Nullable T object, BiConsumer<RewoundPacketBuffer, T> biConsumer) {
      this.writeBoolean(object != null);
      if (object != null) {
         biConsumer.accept(this, object);
      }

      return this;
   }

   public void skipReadableBytes() {
      this.buffer.readerIndex(this.buffer.writerIndex());
   }
}
