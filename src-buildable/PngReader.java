import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.zip.CRC32;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

public class PngReader {
   private static final byte[] signature = new byte[]{-119, 80, 78, 71, 13, 10, 26, 10};
   private static final int ihdrChunk = 1229472850;
   private static final int plteChunk = 1347179589;
   private static final int trnsChunk = 1951551059;
   private static final int idatChunk = 1229209940;
   private static final int iendChunk = 1229278788;
   private static final byte colorTypeGray = 0;
   private static final byte colorTypeRgb = 2;
   private static final byte colorTypePalette = 3;
   private static final byte colorTypeGrayAlpha = 4;
   private static final byte colorTypeRgba = 6;
   private final InputStream input;
   private final CRC32 crc;
   private final byte[] buffer;
   private int chunkLength;
   private int chunkType;
   private int chunkRemaining;
   private int width;
   private int height;
   private int bitDepth;
   private int colorType;
   private int bytesPerPixel;
   private byte[] palette;
   private byte[] paletteAlpha;
   private byte[] transparentColor;

   public PngReader(InputStream inputStream) throws IOException {
      this.input = inputStream;
      this.crc = new CRC32();
      this.buffer = new byte[4096];
      this.readFully(this.buffer, 0, signature.length);
      if (!isPngSignature(this.buffer)) {
         throw new IOException("Not a valid PNG file");
      }

      this.expectChunkType(1229472850);
      this.readIhdr();
      this.finishChunk();

      while (true) {
         this.readChunkHeader();
         switch (this.chunkType) {
            case 1229209940:
               if (this.colorType == 3 && this.palette == null) {
                  throw new IOException("Missing PLTE chunk");
               }

               return;
            case 1347179589:
               this.readPlte();
               break;
            case 1951551059:
               this.readTrns();
         }

         this.finishChunk();
      }
   }

   public int getHeight() {
      return this.height;
   }

   public int getWidth() {
      return this.width;
   }

   public boolean hasAlpha() {
      return this.colorType == 6 || this.colorType == 4;
   }

   public boolean hasTransparency() {
      return this.hasAlpha() || this.paletteAlpha != null || this.transparentColor != null;
   }

   public boolean hasColor() {
      return this.colorType == 6 || this.colorType == 2 || this.colorType == 3;
   }

   public void setTransparentColor(byte byteValue, byte byteValue2, byte byteValue3) {
      if (this.hasAlpha()) {
         throw new UnsupportedOperationException("image has an alpha channel");
      }

      byte[] byteValueArray = this.palette;
      if (byteValueArray == null) {
         this.transparentColor = new byte[]{0, byteValue, 0, byteValue2, 0, byteValue3};
      } else {
         this.paletteAlpha = new byte[byteValueArray.length / 3];
         byte byteValue4 = 0;

         for (int value = 0; byteValue4 < byteValueArray.length; value++) {
            if (byteValueArray[byteValue4] != byteValue || byteValueArray[byteValue4 + 1] != byteValue2 || byteValueArray[byteValue4 + 2] != byteValue3) {
               this.paletteAlpha[value] = -1;
            }

            byteValue4 += 3;
         }
      }
   }

   public PngReader.ColorFormat getFormat(PngReader.ColorFormat colorFormat) {
      switch (this.colorType) {
         case 0:
            switch (colorFormat) {
               case ALPHA:
               case LUMINANCE:
                  return colorFormat;
               default:
                  return PngReader.ColorFormat.LUMINANCE;
            }
         case 1:
         case 5:
         default:
            throw new UnsupportedOperationException("Not yet implemented");
         case 2:
            switch (colorFormat) {
               case RGB:
               case RGBA:
               case BGRA:
               case ABGR:
                  return colorFormat;
               default:
                  return PngReader.ColorFormat.RGB;
            }
         case 3:
            switch (colorFormat) {
               case RGBA:
               case BGRA:
               case ABGR:
                  return colorFormat;
               default:
                  return PngReader.ColorFormat.RGBA;
            }
         case 4:
            return PngReader.ColorFormat.LUMINANCE_ALPHA;
         case 6:
            switch (colorFormat) {
               case RGB:
               case RGBA:
               case BGRA:
               case ABGR:
                  return colorFormat;
               default:
                  return PngReader.ColorFormat.RGBA;
            }
      }
   }

   public void read(ByteBuffer byteBuffer, int value, PngReader.ColorFormat colorFormat) throws IOException {
      int value2 = byteBuffer.position();
      int value3 = (this.width * this.bitDepth + 7) / 8 * this.bytesPerPixel;
      byte[] byteValueArray = new byte[value3 + 1];
      byte[] byteValueArray2 = new byte[value3 + 1];
      byte[] byteValueArray3 = this.bitDepth < 8 ? new byte[this.width + 1] : null;
      Inflater inflater = new Inflater();

      try {
         for (int value4 = 0; value4 < this.height; value4++) {
            this.inflate(inflater, byteValueArray, 0, byteValueArray.length);
            this.applyFilter(byteValueArray, byteValueArray2);
            byteBuffer.position(value2 + value4 * value);
            label79:
            switch (this.colorType) {
               case 0:
                  switch (colorFormat) {
                     case ALPHA:
                     case LUMINANCE:
                        this.writeRaw(byteBuffer, byteValueArray);
                        break label79;
                     default:
                        throw new UnsupportedOperationException("Unsupported format for this image");
                  }
               case 1:
               case 5:
               default:
                  throw new UnsupportedOperationException("Not yet implemented");
               case 2:
                  switch (colorFormat) {
                     case RGB:
                        this.writeRaw(byteBuffer, byteValueArray);
                        break label79;
                     case RGBA:
                        this.writeRGBA(byteBuffer, byteValueArray);
                        break label79;
                     case BGRA:
                        this.writeBGRA(byteBuffer, byteValueArray);
                        break label79;
                     case ABGR:
                        this.writeABGR(byteBuffer, byteValueArray);
                        break label79;
                     default:
                        throw new UnsupportedOperationException("Unsupported format for this image");
                  }
               case 3:
                  switch (this.bitDepth) {
                     case 1:
                        this.expand1Bit(byteValueArray, byteValueArray3);
                        break;
                     case 2:
                        this.expand2Bit(byteValueArray, byteValueArray3);
                        break;
                     case 3:
                     case 5:
                     case 6:
                     case 7:
                     default:
                        throw new UnsupportedOperationException("Unsupported bitdepth for this image");
                     case 4:
                        this.expand4Bit(byteValueArray, byteValueArray3);
                        break;
                     case 8:
                        byteValueArray3 = byteValueArray;
                  }

                  switch (colorFormat) {
                     case RGBA:
                        this.writePaletteRGBA(byteBuffer, byteValueArray3);
                        break label79;
                     case BGRA:
                        this.writePaletteBGRA(byteBuffer, byteValueArray3);
                        break label79;
                     case ABGR:
                        this.writePaletteABGR(byteBuffer, byteValueArray3);
                        break label79;
                     default:
                        throw new UnsupportedOperationException("Unsupported format for this image");
                  }
               case 4:
                  switch (colorFormat) {
                     case LUMINANCE_ALPHA:
                        this.writeRaw(byteBuffer, byteValueArray);
                        break label79;
                     default:
                        throw new UnsupportedOperationException("Unsupported format for this image");
                  }
               case 6:
                  switch (colorFormat) {
                     case RGB:
                        this.writeRGBFromRGBA(byteBuffer, byteValueArray);
                        break;
                     case RGBA:
                        this.writeRaw(byteBuffer, byteValueArray);
                        break;
                     case BGRA:
                        this.writeBGRAFromRGBA(byteBuffer, byteValueArray);
                        break;
                     case ABGR:
                        this.writeABGRFromRGBA(byteBuffer, byteValueArray);
                        break;
                     default:
                        throw new UnsupportedOperationException("Unsupported format for this image");
                  }
            }

            byte[] byteValueArray4 = byteValueArray;
            byteValueArray = byteValueArray2;
            byteValueArray2 = byteValueArray4;
         }
      } finally {
         inflater.end();
      }
   }

   public void readFlipped(ByteBuffer byteBuffer, int value, PngReader.ColorFormat colorFormat) throws IOException {
      if (value <= 0) {
         throw new IllegalArgumentException("stride");
      }

      int value2 = byteBuffer.position();
      int value3 = (this.height - 1) * value;
      byteBuffer.position(value2 + value3);
      this.read(byteBuffer, -value, colorFormat);
      byteBuffer.position(byteBuffer.position() + value3);
   }

   private void writeRaw(ByteBuffer byteBuffer, byte[] byteValueArray) {
      byteBuffer.put(byteValueArray, 1, byteValueArray.length - 1);
   }

   private void writeABGR(ByteBuffer byteBuffer, byte[] byteValueArray) {
      if (this.transparentColor != null) {
         byte byteValue = this.transparentColor[1];
         byte byteValue2 = this.transparentColor[3];
         byte byteValue3 = this.transparentColor[5];
         byte byteValue4 = 1;

         for (int value = byteValueArray.length; byteValue4 < value; byteValue4 += 3) {
            byte byteValue5 = byteValueArray[byteValue4];
            byte byteValue6 = byteValueArray[byteValue4 + 1];
            byte byteValue7 = byteValueArray[byteValue4 + 2];
            byte byteValue8 = -1;
            if (byteValue5 == byteValue && byteValue6 == byteValue2 && byteValue7 == byteValue3) {
               byteValue8 = 0;
            }

            byteBuffer.put(byteValue8).put(byteValue7).put(byteValue6).put(byteValue5);
         }
      } else {
         byte byteValue9 = 1;

         for (int value2 = byteValueArray.length; byteValue9 < value2; byteValue9 += 3) {
            byteBuffer.put((byte)-1).put(byteValueArray[byteValue9 + 2]).put(byteValueArray[byteValue9 + 1]).put(byteValueArray[byteValue9]);
         }
      }
   }

   private void writeRGBA(ByteBuffer byteBuffer, byte[] byteValueArray) {
      if (this.transparentColor != null) {
         byte byteValue = this.transparentColor[1];
         byte byteValue2 = this.transparentColor[3];
         byte byteValue3 = this.transparentColor[5];
         byte byteValue4 = 1;

         for (int value = byteValueArray.length; byteValue4 < value; byteValue4 += 3) {
            byte byteValue5 = byteValueArray[byteValue4];
            byte byteValue6 = byteValueArray[byteValue4 + 1];
            byte byteValue7 = byteValueArray[byteValue4 + 2];
            byte byteValue8 = -1;
            if (byteValue5 == byteValue && byteValue6 == byteValue2 && byteValue7 == byteValue3) {
               byteValue8 = 0;
            }

            byteBuffer.put(byteValue5).put(byteValue6).put(byteValue7).put(byteValue8);
         }
      } else {
         byte byteValue9 = 1;

         for (int value2 = byteValueArray.length; byteValue9 < value2; byteValue9 += 3) {
            byteBuffer.put(byteValueArray[byteValue9]).put(byteValueArray[byteValue9 + 1]).put(byteValueArray[byteValue9 + 2]).put((byte)-1);
         }
      }
   }

   private void writeBGRA(ByteBuffer byteBuffer, byte[] byteValueArray) {
      if (this.transparentColor != null) {
         byte byteValue = this.transparentColor[1];
         byte byteValue2 = this.transparentColor[3];
         byte byteValue3 = this.transparentColor[5];
         byte byteValue4 = 1;

         for (int value = byteValueArray.length; byteValue4 < value; byteValue4 += 3) {
            byte byteValue5 = byteValueArray[byteValue4];
            byte byteValue6 = byteValueArray[byteValue4 + 1];
            byte byteValue7 = byteValueArray[byteValue4 + 2];
            byte byteValue8 = -1;
            if (byteValue5 == byteValue && byteValue6 == byteValue2 && byteValue7 == byteValue3) {
               byteValue8 = 0;
            }

            byteBuffer.put(byteValue7).put(byteValue6).put(byteValue5).put(byteValue8);
         }
      } else {
         byte byteValue9 = 1;

         for (int value2 = byteValueArray.length; byteValue9 < value2; byteValue9 += 3) {
            byteBuffer.put(byteValueArray[byteValue9 + 2]).put(byteValueArray[byteValue9 + 1]).put(byteValueArray[byteValue9]).put((byte)-1);
         }
      }
   }

   private void writeABGRFromRGBA(ByteBuffer byteBuffer, byte[] byteValueArray) {
      byte byteValue = 1;

      for (int value = byteValueArray.length; byteValue < value; byteValue += 4) {
         byteBuffer.put(byteValueArray[byteValue + 3]).put(byteValueArray[byteValue + 2]).put(byteValueArray[byteValue + 1]).put(byteValueArray[byteValue]);
      }
   }

   private void writeBGRAFromRGBA(ByteBuffer byteBuffer, byte[] byteValueArray) {
      byte byteValue = 1;

      for (int value = byteValueArray.length; byteValue < value; byteValue += 4) {
         byteBuffer.put(byteValueArray[byteValue + 2]).put(byteValueArray[byteValue + 1]).put(byteValueArray[byteValue]).put(byteValueArray[byteValue + 3]);
      }
   }

   private void writeRGBFromRGBA(ByteBuffer byteBuffer, byte[] byteValueArray) {
      byte byteValue = 1;

      for (int value = byteValueArray.length; byteValue < value; byteValue += 4) {
         byteBuffer.put(byteValueArray[byteValue]).put(byteValueArray[byteValue + 1]).put(byteValueArray[byteValue + 2]);
      }
   }

   private void writePaletteABGR(ByteBuffer byteBuffer, byte[] byteValueArray) {
      if (this.paletteAlpha != null) {
         int value = 1;

         for (int value2 = byteValueArray.length; value < value2; value++) {
            int value3 = byteValueArray[value] & 255;
            byte byteValue = this.palette[value3 * 3 + 0];
            byte byteValue2 = this.palette[value3 * 3 + 1];
            byte byteValue3 = this.palette[value3 * 3 + 2];
            byte byteValue4 = this.paletteAlpha[value3];
            byteBuffer.put(byteValue4).put(byteValue3).put(byteValue2).put(byteValue);
         }
      } else {
         int value4 = 1;

         for (int value5 = byteValueArray.length; value4 < value5; value4++) {
            int value6 = byteValueArray[value4] & 255;
            byte byteValue5 = this.palette[value6 * 3 + 0];
            byte byteValue6 = this.palette[value6 * 3 + 1];
            byte byteValue7 = this.palette[value6 * 3 + 2];
            byte byteValue8 = -1;
            byteBuffer.put(byteValue8).put(byteValue7).put(byteValue6).put(byteValue5);
         }
      }
   }

   private void writePaletteRGBA(ByteBuffer byteBuffer, byte[] byteValueArray) {
      if (this.paletteAlpha != null) {
         int value = 1;

         for (int value2 = byteValueArray.length; value < value2; value++) {
            int value3 = byteValueArray[value] & 255;
            byte byteValue = this.palette[value3 * 3 + 0];
            byte byteValue2 = this.palette[value3 * 3 + 1];
            byte byteValue3 = this.palette[value3 * 3 + 2];
            byte byteValue4 = this.paletteAlpha[value3];
            byteBuffer.put(byteValue).put(byteValue2).put(byteValue3).put(byteValue4);
         }
      } else {
         int value4 = 1;

         for (int value5 = byteValueArray.length; value4 < value5; value4++) {
            int value6 = byteValueArray[value4] & 255;
            byte byteValue5 = this.palette[value6 * 3 + 0];
            byte byteValue6 = this.palette[value6 * 3 + 1];
            byte byteValue7 = this.palette[value6 * 3 + 2];
            byte byteValue8 = -1;
            byteBuffer.put(byteValue5).put(byteValue6).put(byteValue7).put(byteValue8);
         }
      }
   }

   private void writePaletteBGRA(ByteBuffer byteBuffer, byte[] byteValueArray) {
      if (this.paletteAlpha != null) {
         int value = 1;

         for (int value2 = byteValueArray.length; value < value2; value++) {
            int value3 = byteValueArray[value] & 255;
            byte byteValue = this.palette[value3 * 3 + 0];
            byte byteValue2 = this.palette[value3 * 3 + 1];
            byte byteValue3 = this.palette[value3 * 3 + 2];
            byte byteValue4 = this.paletteAlpha[value3];
            byteBuffer.put(byteValue3).put(byteValue2).put(byteValue).put(byteValue4);
         }
      } else {
         int value4 = 1;

         for (int value5 = byteValueArray.length; value4 < value5; value4++) {
            int value6 = byteValueArray[value4] & 255;
            byte byteValue5 = this.palette[value6 * 3 + 0];
            byte byteValue6 = this.palette[value6 * 3 + 1];
            byte byteValue7 = this.palette[value6 * 3 + 2];
            byte byteValue8 = -1;
            byteBuffer.put(byteValue7).put(byteValue6).put(byteValue5).put(byteValue8);
         }
      }
   }

   private void expand4Bit(byte[] byteValueArray, byte[] byteValueArray2) {
      byte byteValue = 1;

      for (int value = byteValueArray2.length; byteValue < value; byteValue += 2) {
         int value2 = byteValueArray[1 + (byteValue >> 1)] & 255;
         switch (value - byteValue) {
            default:
               byteValueArray2[byteValue + 1] = (byte)(value2 & 15);
            case 1:
               byteValueArray2[byteValue] = (byte)(value2 >> 4);
         }
      }
   }

   private void expand2Bit(byte[] byteValueArray, byte[] byteValueArray2) {
      byte byteValue = 1;

      for (int value = byteValueArray2.length; byteValue < value; byteValue += 4) {
         int value2 = byteValueArray[1 + (byteValue >> 2)] & 255;
         switch (value - byteValue) {
            default:
               byteValueArray2[byteValue + 3] = (byte)(value2 & 3);
            case 3:
               byteValueArray2[byteValue + 2] = (byte)(value2 >> 2 & 3);
            case 2:
               byteValueArray2[byteValue + 1] = (byte)(value2 >> 4 & 3);
            case 1:
               byteValueArray2[byteValue] = (byte)(value2 >> 6);
         }
      }
   }

   private void expand1Bit(byte[] byteValueArray, byte[] byteValueArray2) {
      byte byteValue = 1;

      for (int value = byteValueArray2.length; byteValue < value; byteValue += 8) {
         int value2 = byteValueArray[1 + (byteValue >> 3)] & 255;
         switch (value - byteValue) {
            default:
               byteValueArray2[byteValue + 7] = (byte)(value2 & 1);
            case 7:
               byteValueArray2[byteValue + 6] = (byte)(value2 >> 1 & 1);
            case 6:
               byteValueArray2[byteValue + 5] = (byte)(value2 >> 2 & 1);
            case 5:
               byteValueArray2[byteValue + 4] = (byte)(value2 >> 3 & 1);
            case 4:
               byteValueArray2[byteValue + 3] = (byte)(value2 >> 4 & 1);
            case 3:
               byteValueArray2[byteValue + 2] = (byte)(value2 >> 5 & 1);
            case 2:
               byteValueArray2[byteValue + 1] = (byte)(value2 >> 6 & 1);
            case 1:
               byteValueArray2[byteValue] = (byte)(value2 >> 7);
         }
      }
   }

   private void applyFilter(byte[] byteValueArray, byte[] byteValueArray2) throws IOException {
      switch (byteValueArray[0]) {
         case 0:
            break;
         case 1:
            this.filterSub(byteValueArray);
            break;
         case 2:
            this.filterUp(byteValueArray, byteValueArray2);
            break;
         case 3:
            this.filterAverage(byteValueArray, byteValueArray2);
            break;
         case 4:
            this.filterPaeth(byteValueArray, byteValueArray2);
            break;
         default:
            throw new IOException("invalide filter type in scanline: " + byteValueArray[0]);
      }
   }

   private void filterSub(byte[] byteValueArray) {
      int value = this.bytesPerPixel;
      int value2 = value + 1;

      for (int value3 = byteValueArray.length; value2 < value3; value2++) {
         byteValueArray[value2] += byteValueArray[value2 - value];
      }
   }

   private void filterUp(byte[] byteValueArray, byte[] byteValueArray2) {
      int value = this.bytesPerPixel;
      int value2 = 1;

      for (int value3 = byteValueArray.length; value2 < value3; value2++) {
         byteValueArray[value2] += byteValueArray2[value2];
      }
   }

   private void filterAverage(byte[] byteValueArray, byte[] byteValueArray2) {
      int value = this.bytesPerPixel;

      int value2;
      for (value2 = 1; value2 <= value; value2++) {
         byteValueArray[value2] += (byte)((byteValueArray2[value2] & 255) >>> 1);
      }

      for (int value3 = byteValueArray.length; value2 < value3; value2++) {
         byteValueArray[value2] += (byte)((byteValueArray2[value2] & 255) + (byteValueArray[value2 - value] & 255) >>> 1);
      }
   }

   private void filterPaeth(byte[] byteValueArray, byte[] byteValueArray2) {
      int value = this.bytesPerPixel;

      int value2;
      for (value2 = 1; value2 <= value; value2++) {
         byteValueArray[value2] += byteValueArray2[value2];
      }

      for (int value3 = byteValueArray.length; value2 < value3; value2++) {
         int value4 = byteValueArray[value2 - value] & 255;
         int value5 = byteValueArray2[value2] & 255;
         int value6 = byteValueArray2[value2 - value] & 255;
         int value7 = value4 + value5 - value6;
         int value8 = value7 - value4;
         if (value8 < 0) {
            value8 = -value8;
         }

         int value9 = value7 - value5;
         if (value9 < 0) {
            value9 = -value9;
         }

         int value10 = value7 - value6;
         if (value10 < 0) {
            value10 = -value10;
         }

         if (value8 <= value9 && value8 <= value10) {
            value6 = value4;
         } else if (value9 <= value10) {
            value6 = value5;
         }

         byteValueArray[value2] += (byte)value6;
      }
   }

   private void readIhdr() throws IOException {
      this.expectChunkLength(13);
      this.readChunkBytes(this.buffer, 0, 13);
      this.width = this.readInt(this.buffer, 0);
      this.height = this.readInt(this.buffer, 4);
      this.bitDepth = this.buffer[8] & 255;
      this.colorType = this.buffer[9] & 255;
      label43:
      switch (this.colorType) {
         case 0:
            if (this.bitDepth != 8) {
               throw new IOException("Unsupported bit depth: " + this.bitDepth);
            }

            this.bytesPerPixel = 1;
            break;
         case 1:
         case 5:
         default:
            throw new IOException("unsupported color format: " + this.colorType);
         case 2:
            if (this.bitDepth != 8) {
               throw new IOException("Unsupported bit depth: " + this.bitDepth);
            }

            this.bytesPerPixel = 3;
            break;
         case 3:
            switch (this.bitDepth) {
               case 1:
               case 2:
               case 4:
               case 8:
                  this.bytesPerPixel = 1;
                  break label43;
               case 3:
               case 5:
               case 6:
               case 7:
               default:
                  throw new IOException("Unsupported bit depth: " + this.bitDepth);
            }
         case 4:
            if (this.bitDepth != 8) {
               throw new IOException("Unsupported bit depth: " + this.bitDepth);
            }

            this.bytesPerPixel = 2;
            break;
         case 6:
            if (this.bitDepth != 8) {
               throw new IOException("Unsupported bit depth: " + this.bitDepth);
            }

            this.bytesPerPixel = 4;
      }

      if (this.buffer[10] != 0) {
         throw new IOException("unsupported compression method");
      }

      if (this.buffer[11] != 0) {
         throw new IOException("unsupported filtering method");
      }

      if (this.buffer[12] != 0) {
         throw new IOException("unsupported interlace method");
      }
   }

   private void readPlte() throws IOException {
      int value = this.chunkLength / 3;
      if (value >= 1 && value <= 256 && this.chunkLength % 3 == 0) {
         this.palette = new byte[value * 3];
         this.readChunkBytes(this.palette, 0, this.palette.length);
      } else {
         throw new IOException("PLTE chunk has wrong length");
      }
   }

   private void readTrns() throws IOException {
      switch (this.colorType) {
         case 0:
            this.expectChunkLength(2);
            this.transparentColor = new byte[2];
            this.readChunkBytes(this.transparentColor, 0, 2);
         case 1:
         default:
            break;
         case 2:
            this.expectChunkLength(6);
            this.transparentColor = new byte[6];
            this.readChunkBytes(this.transparentColor, 0, 6);
            break;
         case 3:
            if (this.palette == null) {
               throw new IOException("tRNS chunk without PLTE chunk");
            }

            this.paletteAlpha = new byte[this.palette.length / 3];
            Arrays.fill(this.paletteAlpha, (byte)-1);
            this.readChunkBytes(this.paletteAlpha, 0, this.paletteAlpha.length);
      }
   }

   private void finishChunk() throws IOException {
      if (this.chunkRemaining > 0) {
         this.skipFully(this.chunkRemaining + 4);
      } else {
         this.readFully(this.buffer, 0, 4);
         int value = this.readInt(this.buffer, 0);
         int value2 = (int)this.crc.getValue();
         if (value2 != value) {
            throw new IOException("Invalid CRC");
         }
      }

      this.chunkRemaining = 0;
      this.chunkLength = 0;
      this.chunkType = 0;
   }

   private void readChunkHeader() throws IOException {
      this.readFully(this.buffer, 0, 8);
      this.chunkLength = this.readInt(this.buffer, 0);
      this.chunkType = this.readInt(this.buffer, 4);
      this.chunkRemaining = this.chunkLength;
      this.crc.reset();
      this.crc.update(this.buffer, 4, 4);
   }

   private void expectChunkType(int value) throws IOException {
      this.readChunkHeader();
      if (this.chunkType != value) {
         throw new IOException("Expected chunk: " + Integer.toHexString(value));
      }
   }

   private void expectChunkLength(int value) throws IOException {
      if (this.chunkLength != value) {
         throw new IOException("Chunk has wrong size");
      }
   }

   private int readChunkBytes(byte[] byteValueArray, int value, int value2) throws IOException {
      if (value2 > this.chunkRemaining) {
         value2 = this.chunkRemaining;
      }

      this.readFully(byteValueArray, value, value2);
      this.crc.update(byteValueArray, value, value2);
      this.chunkRemaining -= value2;
      return value2;
   }

   private void refillInflater(Inflater inflater) throws IOException {
      while (this.chunkRemaining == 0) {
         this.finishChunk();
         this.expectChunkType(1229209940);
      }

      int value = this.readChunkBytes(this.buffer, 0, this.buffer.length);
      inflater.setInput(this.buffer, 0, value);
   }

   private void inflate(Inflater inflater, byte[] byteValueArray, int value, int value2) throws IOException {
      assert byteValueArray != this.buffer;

      try {
         do {
            int value3 = inflater.inflate(byteValueArray, value, value2);
            if (value3 <= 0) {
               if (inflater.finished()) {
                  throw new EOFException();
               }

               if (!inflater.needsInput()) {
                  throw new IOException("Can't inflate " + value2 + " bytes");
               }

               this.refillInflater(inflater);
            } else {
               value += value3;
               value2 -= value3;
            }
         } while (value2 > 0);
      } catch (DataFormatException dataFormatException) {
         throw (IOException)new IOException("inflate error").initCause(dataFormatException);
      }
   }

   private void readFully(byte[] byteValueArray, int value, int value2) throws IOException {
      do {
         int value3 = this.input.read(byteValueArray, value, value2);
         if (value3 < 0) {
            throw new EOFException();
         }

         value += value3;
         value2 -= value3;
      } while (value2 > 0);
   }

   private int readInt(byte[] byteValueArray, int value) {
      return byteValueArray[value] << 24 | (byteValueArray[value + 1] & 0xFF) << 16 | (byteValueArray[value + 2] & 0xFF) << 8 | byteValueArray[value + 3] & 0xFF;
   }

   private void skipFully(long longValue) throws IOException {
      while (longValue > 0L) {
         long longValue2 = this.input.skip(longValue);
         if (longValue2 < 0L) {
            throw new EOFException();
         }

         longValue -= longValue2;
      }
   }

   private static boolean isPngSignature(byte[] byteValueArray) {
      for (int value = 0; value < signature.length; value++) {
         if (byteValueArray[value] != signature[value]) {
            return false;
         }
      }

      return true;
   }

   public enum ColorFormat {
      ALPHA(1, true),
      LUMINANCE(1, false),
      LUMINANCE_ALPHA(2, true),
      RGB(3, false),
      RGBA(4, true),
      BGRA(4, true),
      ABGR(4, true);

      final int numComponents;
      final boolean hasAlpha;

      ColorFormat(int value, boolean flag) {
         this.numComponents = value;
         this.hasAlpha = flag;
      }

      public int getNumComponents() {
         return this.numComponents;
      }

      public boolean isHasAlpha() {
         return this.hasAlpha;
      }
   }
}
