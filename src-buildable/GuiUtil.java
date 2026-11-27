import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import net.minecraft.client.Minecraft;

public final class GuiUtil {
   public static void k(File file) {
      if (file != null) {
         Thread thread = new Thread(() -> {
            try {
               FileDialogUtils.openFile(file);
            } catch (Exception exception) {
               Minecraft.getMinecraft().addScheduledTask(() -> a("Files", "Unable to open " + file.getName(), NotificationType.ERROR));
            }
         }, "Moon File Opener");
         thread.setDaemon(true);
         thread.start();
      }
   }

   public static String r(long longValue) {
      if (longValue <= 0L) {
         return "Unknown";
      } else {
         long longValue2 = Math.max(0L, (System.currentTimeMillis() - longValue) / 1000L);
         if (longValue2 < 60L) {
            return "Just now";
         } else if (longValue2 < 3600L) {
            return longValue2 / 60L + " min ago";
         } else if (longValue2 < 86400L) {
            return longValue2 / 3600L + " h ago";
         } else if (longValue2 < 604800L) {
            long longValue3 = longValue2 / 86400L;
            return longValue3 + (longValue3 == 1L ? " day ago" : " days ago");
         } else {
            return new SimpleDateFormat("MMM d, yyyy", Locale.ENGLISH).format(new Date(longValue));
         }
      }
   }

   public static String s(long longValue) {
      if (longValue <= 0L) {
         return "?";
      } else {
         long longValue2 = Math.max(0L, (System.currentTimeMillis() - longValue) / 1000L);
         if (longValue2 < 60L) {
            return "now";
         } else if (longValue2 < 3600L) {
            return longValue2 / 60L + "m";
         } else if (longValue2 < 86400L) {
            return longValue2 / 3600L + "h";
         } else {
            return longValue2 < 604800L ? longValue2 / 86400L + "d" : new SimpleDateFormat("MMM d", Locale.ENGLISH).format(new Date(longValue));
         }
      }
   }

   public static void a(String text, String text2, NotificationType notificationType) {
      MoonClient.getInstance().getNotifications().a(Notification.rK().ar(text).as(text2).a(notificationType).j(3000L).rT());
   }

   public static List<String> a(Font font, String text, float floatValue, float floatValue2, int value) {
      ArrayList list = new ArrayList();
      if (text == null) {
         return list;
      }

      for (String text2 : text.replace("\t", " ").split("\n")) {
         StringBuilder stringBuilder = new StringBuilder();

         for (String text3 : text2.split(" ")) {
            String text4 = stringBuilder.length() == 0 ? text3 : stringBuilder + " " + text3;
            if (font.a(text4, floatValue) <= floatValue2) {
               stringBuilder = new StringBuilder(text4);
            } else {
               if (stringBuilder.length() > 0) {
                  list.add(stringBuilder.toString());
               }

               String text5 = text3;

               while (font.a(text5, floatValue) > floatValue2 && text5.length() > 1) {
                  String text6 = font.a(text5, (int)floatValue2, floatValue, false);
                  if (text6.isEmpty()) {
                     text6 = text5.substring(0, 1);
                  }

                  list.add(text6);
                  text5 = text5.substring(text6.length());
               }

               stringBuilder = new StringBuilder(text5);
            }
         }

         list.add(stringBuilder.toString());
      }

      if (list.size() > value) {
         ArrayList list2 = new ArrayList(list.subList(0, value));
         String text7 = (String)list2.get(value - 1);
         list2.set(value - 1, font.a(text7, (int)(floatValue2 - font.a("...", floatValue)), floatValue, false) + "...");
         return list2;
      } else {
         return list;
      }
   }

   public static void c(Font font, RenderTask task, String text, float floatValue, float floatValue2, float floatValue3, int value) {
      font.c(task, text, floatValue, floatValue2, TextUtil.a(font, floatValue, floatValue3), value);
   }

   public static void d(Font font, RenderTask task, String text, float floatValue, float floatValue2, float floatValue3, int value) {
      font.c(task, text, floatValue, floatValue2, TextUtil.a(font, text, floatValue, floatValue3), value);
   }
}
