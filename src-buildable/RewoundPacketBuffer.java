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
   private static final int at = (int)CharsetUtil.getEncoder(CharsetUtil.UTF_8).maxBytesPerChar();
   private static final int au = 32767;
   private final ByteBuf av;

   public RewoundPacketBuffer(ByteBuf byteBuf) {
      this.av = byteBuf;
   }

   public boolean readBoolean() {
      return this.av.readBoolean();
   }

   public RewoundPacketBuffer c(boolean flag) {
      this.av.writeBoolean(flag);
      return this;
   }

   public int aa() {
      int value = 0;
      int value2 = 0;

      byte byteValue;
      do {
         byteValue = this.av.readByte();
         value |= (byteValue & 127) << value2++ * 7;
         if (value2 > 5) {
            throw new RuntimeException("VarInt too big");
         }
      } while ((byteValue & 128) == 128);

      return value;
   }

   public RewoundPacketBuffer b(int value) {
      if ((value & -128) == 0) {
         this.av.writeByte(value);
      } else if ((value & -16384) == 0) {
         this.av.writeShort((value & 127 | 128) << 8 | value >>> 7 & 127);
      } else if ((value & -2097152) == 0) {
         this.av.writeMedium((value & 127 | 128) << 16 | (value >>> 7 & 127 | 128) << 8 | value >>> 14 & 127);
      } else if ((value & -268435456) == 0) {
         this.av.writeInt((value & 127 | 128) << 24 | (value >>> 7 & 127 | 128) << 16 | (value >>> 14 & 127 | 128) << 8 | value >>> 21 & 127);
      } else {
         this.av.writeInt((value & 127 | 128) << 24 | (value >>> 7 & 127 | 128) << 16 | (value >>> 14 & 127 | 128) << 8 | value >>> 21 & 127 | 128);
         this.av.writeByte(value >>> 28);
      }

      return this;
   }

   public long readLong() {
      return this.av.readLong();
   }

   public RewoundPacketBuffer a(long longValue) {
      this.av.writeLong(longValue);
      return this;
   }

   public double readDouble() {
      return this.av.readDouble();
   }

   public RewoundPacketBuffer a(double doubleValue) {
      this.av.writeDouble(doubleValue);
      return this;
   }

   public String ab() {
      return this.c(32767);
   }

   public String c(int value) {
      int value2 = value * at;
      int value3 = this.aa();
      if (value3 > value2) {
         throw new DecoderException("String too long (length " + value3 + ", max " + value2 + ")");
      } else if (value3 < 0) {
         throw new DecoderException("String length is less than zero!");
      } else {
         int value4 = this.av.readableBytes();
         if (value3 > value4) {
            throw new DecoderException("Not enough readable bytes - bytes: " + value4 + " length: " + value3);
         } else {
            String text = this.av.toString(this.av.readerIndex(), value3, CharsetUtil.UTF_8);
            this.av.readerIndex(this.av.readerIndex() + value3);
            if (text.length() > value) {
               throw new DecoderException("String length " + text.length() + " is longer than maximum allowed " + value);
            } else {
               return text;
            }
         }
      }
   }

   public RewoundPacketBuffer g(String text) {
      return this.a(text, 32767);
   }

   public RewoundPacketBuffer a(String text, int value) {
      if (text.length() > value) {
         throw new EncoderException("String too long (length " + text.length() + ", max " + value + ")");
      }

      int value2 = value * at;
      byte[] byteValueArray = text.getBytes(CharsetUtil.UTF_8);
      if (byteValueArray.length > value2) {
         throw new EncoderException("String too long (bytes " + byteValueArray.length + ", max " + value2 + ")");
      }

      this.b(byteValueArray.length);
      this.av.writeBytes(byteValueArray);
      return this;
   }

   public UUID ac() {
      return new UUID(this.av.readLong(), this.av.readLong());
   }

   public RewoundPacketBuffer a(UUID uUID) {
      this.av.writeLong(uUID.getMostSignificantBits());
      this.av.writeLong(uUID.getLeastSignificantBits());
      return this;
   }

   public <T> Optional<T> a(Function<RewoundPacketBuffer, T> function) {
      return this.readBoolean() ? Optional.of((T)function.apply(this)) : Optional.empty();
   }

   @Nullable
   public <T> T b(Function<RewoundPacketBuffer, T> function) {
      return (T)(this.readBoolean() ? function.apply(this) : null);
   }

   public <T> RewoundPacketBuffer a(Optional<T> optional, BiConsumer<RewoundPacketBuffer, T> biConsumer) {
      return this.a(optional.orElse(null), biConsumer);
   }

   public <T> RewoundPacketBuffer a(@Nullable T object, BiConsumer<RewoundPacketBuffer, T> biConsumer) {
      this.c(object != null);
      if (object != null) {
         biConsumer.accept(this, object);
      }

      return this;
   }

   public void ad() {
      this.av.readerIndex(this.av.writerIndex());
   }
}
