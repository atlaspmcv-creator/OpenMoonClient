package org.lwjgl.util;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;
import java.nio.channels.ReadableByteChannel;
import java.nio.channels.SeekableByteChannel;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import org.lwjgl.BufferUtils;

public class e {
   public static ByteBuffer H(String var0, int var1) throws IOException {
      Path var3 = Paths.get(var0);
      ByteBuffer var2;
      if (Files.isReadable(var3)) {
         try (SeekableByteChannel var4 = Files.newByteChannel(var3)) {
            var2 = BufferUtils.createByteBuffer((int)var4.size() + 1);

            while (var4.read(var2) != -1) {
            }
         }
      } else {
         try (
            InputStream var14 = e.class.getClassLoader().getResourceAsStream(var0);
            ReadableByteChannel var5 = Channels.newChannel(var14);
         ) {
            var2 = BufferUtils.createByteBuffer(var1);

            while (true) {
               int var6 = var5.read(var2);
               if (var6 == -1) {
                  break;
               }

               if (var2.remaining() == 0) {
                  var2 = c(var2, var2.capacity() * 3 / 2);
               }
            }
         }
      }

      var2.flip();
      return var2;
   }

   private static ByteBuffer c(ByteBuffer var0, int var1) {
      ByteBuffer var2 = BufferUtils.createByteBuffer(var1);
      var0.flip();
      var2.put(var0);
      return var2;
   }
}
